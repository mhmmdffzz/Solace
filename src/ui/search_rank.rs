//! Spotify-style hybrid search reranking and Top Result intent selection.
//!
//! Combines query relevance (exact / prefix / token match), logarithmic play-count
//! popularity (`log10(plays)`), original-studio-version priority (demoting slowed,
//! sped up, remix, karaoke, cover, live unless explicitly requested), and gentle
//! personal artist affinity from local `recent.json` listening history.

use std::collections::{HashMap, HashSet};

use crate::backend::SearchResults;
use crate::model::{Card, Target, Track};

use super::RecentEntry;

/// Sort mode for the Search -> Songs tab.
#[derive(Clone, Copy, Debug, PartialEq, Eq, Default)]
pub enum SearchSort {
    #[default]
    BestMatch,
    MostPlayed,
}

impl SearchSort {
    pub const ALL: [Self; 2] = [Self::BestMatch, Self::MostPlayed];

    pub fn label(self) -> &'static str {
        match self {
            Self::BestMatch => "Best match",
            Self::MostPlayed => "Most played",
        }
    }
}

/// Derivative / non-studio keywords demoted when the listener didn't ask for them.
const DERIVATIVE_TAGS: &[&str] = &[
    "slowed",
    "sped up",
    "speed up",
    "nightcore",
    "reverb",
    "8d",
    "remix",
    "karaoke",
    "instrumental",
    "cover",
    "live",
    "acoustic",
    "lo-fi",
    "lofi",
    "mashup",
    "tribute",
    "piano version",
    "violin version",
];

/// Lowercase, strip punctuation to spaces, collapse whitespace.
fn norm(s: &str) -> String {
    let mut out = String::with_capacity(s.len());
    let mut prev_space = true;
    for c in s.chars() {
        if c.is_alphanumeric() {
            for lc in c.to_lowercase() {
                out.push(lc);
            }
            prev_space = false;
        } else if !prev_space {
            out.push(' ');
            prev_space = true;
        }
    }
    if out.ends_with(' ') {
        out.pop();
    }
    out
}

/// Strip parenthetical / bracketed suffixes like `(Official Audio)` or `[Remastered]`
/// for exact title comparisons while keeping core title intact.
fn base_title(s: &str) -> String {
    let mut out = String::with_capacity(s.len());
    let mut depth_p = 0u32;
    let mut depth_b = 0u32;
    for c in s.chars() {
        match c {
            '(' => depth_p += 1,
            ')' => depth_p = depth_p.saturating_sub(1),
            '[' => depth_b += 1,
            ']' => depth_b = depth_b.saturating_sub(1),
            _ if depth_p == 0 && depth_b == 0 => out.push(c),
            _ => {}
        }
    }
    let cleaned = norm(&out);
    if cleaned.is_empty() { norm(s) } else { cleaned }
}

fn words_set(s: &str) -> HashSet<String> {
    norm(s).split_whitespace().map(str::to_owned).collect()
}

fn strip_leading_the(s: &str) -> &str {
    s.strip_prefix("the ").unwrap_or(s)
}

fn contains_tag(haystack_norm: &str, tag: &str) -> bool {
    let t = norm(tag);
    if t.is_empty() {
        return false;
    }
    if t.contains(' ') {
        haystack_norm.contains(&t)
    } else {
        haystack_norm.split_whitespace().any(|w| w == t)
    }
}

/// Build artist affinity map (`normalized artist name -> total local play count`).
fn artist_affinity(recent: &[RecentEntry]) -> HashMap<String, u32> {
    let mut map: HashMap<String, u32> = HashMap::new();
    for entry in recent {
        let w = entry.plays.max(1);
        for a in &entry.track.artists {
            let k = norm(&a.name);
            if !k.is_empty() {
                let slot = map.entry(k).or_insert(0);
                *slot = slot.saturating_add(w).min(200);
            }
        }
    }
    map
}

/// Rerank YouTube Music song search hits using Spotify-style hybrid scoring:
/// query relevance + logarithmic plays (`log10(plays)`) + original-studio-first +
/// gentle personal artist affinity from local listening history.
pub fn rank_tracks(query: &str, tracks: &[Track], recent: &[RecentEntry]) -> Vec<Track> {
    if tracks.len() <= 1 || query.trim().is_empty() {
        return tracks.to_vec();
    }
    let q_norm = norm(query);
    let q_words = words_set(query);
    let affinity = artist_affinity(recent);

    let mut scored: Vec<(f32, usize, &Track)> = tracks
        .iter()
        .enumerate()
        .map(|(idx, t)| {
            let mut score = 0.0f32;
            let title_full = norm(&t.title);
            let title_base = base_title(&t.title);
            let artists_str = t.artist_line();
            let artists_norm = norm(&artists_str);

            // 1. Query relevance (dominant signal).
            if !q_norm.is_empty() {
                if title_base == q_norm || title_full == q_norm {
                    score += 55.0;
                } else if title_base.starts_with(&q_norm)
                    || (title_base.len() >= 4 && q_norm.starts_with(&title_base))
                {
                    score += 30.0;
                } else if title_full.contains(&q_norm) {
                    score += 18.0;
                }

                // Token coverage across title + artists (catches "weeknd hong kong" queries).
                if !q_words.is_empty() {
                    let combined = words_set(&format!("{} {}", t.title, artists_str));
                    let hit = q_words.iter().filter(|w| combined.contains(*w)).count();
                    let ratio = hit as f32 / q_words.len() as f32;
                    if hit == q_words.len() {
                        score += 35.0;
                    } else {
                        score += 22.0 * ratio;
                    }
                }

                // Artist-name query match (e.g. searching "the weeknd" or "weeknd").
                let q_nt = strip_leading_the(&q_norm);
                if t.artists.iter().any(|a| {
                    let an = norm(&a.name);
                    an == q_norm || (!q_nt.is_empty() && strip_leading_the(&an) == q_nt)
                }) {
                    score += 20.0;
                }
            }

            // 2. Preserve YouTube Music baseline ranking signal (handles typos/synonyms).
            score += (16.0 - (idx as f32).min(16.0)) * 0.9;

            // 3. Logarithmic popularity boost (`log10(plays)`): lets official 100M+ hits
            // beat 5K covers when titles agree, without overriding relevance.
            if let Some(plays) = t.plays.filter(|&p| p > 0) {
                score += ((plays as f64).log10() as f32) * 3.8;
            }

            // 4. Original studio version priority unless user asked for a derivative tag.
            let hay = match &t.album {
                Some(al) => norm(&format!("{} {}", t.title, al.name)),
                None => title_full.clone(),
            };
            let mut unwanted_deriv = false;
            let mut wanted_deriv = false;
            for &tag in DERIVATIVE_TAGS {
                if contains_tag(&hay, tag) {
                    if contains_tag(&q_norm, tag) {
                        wanted_deriv = true;
                    } else {
                        unwanted_deriv = true;
                    }
                }
            }
            if wanted_deriv {
                score += 18.0;
            } else if unwanted_deriv {
                score -= 24.0;
            }

            // 5. Gentle personal affinity bonus for artists the user listens to locally.
            if !affinity.is_empty() && !artists_norm.is_empty() {
                let best_plays = t
                    .artists
                    .iter()
                    .filter_map(|a| affinity.get(&norm(&a.name)).copied())
                    .max()
                    .unwrap_or(0);
                if best_plays > 0 {
                    score += ((best_plays as f32).ln_1p() * 2.4).min(10.0);
                }
            }

            (score, idx, t)
        })
        .collect();

    scored.sort_by(|a, b| b.0.total_cmp(&a.0).then_with(|| a.1.cmp(&b.1)));
    scored.into_iter().map(|(_, _, t)| t.clone()).collect()
}

/// Produce indices into `tracks` according to the active `SearchSort` mode.
pub fn sorted_indices(tracks: &[Track], sort: SearchSort) -> Vec<usize> {
    let mut idxs: Vec<usize> = (0..tracks.len()).collect();
    if sort == SearchSort::MostPlayed {
        idxs.sort_by(|&a, &b| {
            tracks[b]
                .plays
                .unwrap_or(0)
                .cmp(&tracks[a].plays.unwrap_or(0))
                .then_with(|| a.cmp(&b))
        });
    }
    idxs
}

/// What the Spotify-style `Top result` card should spotlight on Search -> All.
pub struct TopPick {
    pub card: Card,
    pub kind_badge: &'static str,
    pub track_id: Option<String>,
}

/// Choose the most appropriate Top Result (Artist, Album, or Song) for `query`.
pub fn pick_top_result(r: &SearchResults, query: &str) -> Option<TopPick> {
    let q_norm = norm(query);
    let q_nt = strip_leading_the(&q_norm);
    let q_words = words_set(query);

    // 1. Strong Artist intent: query names the top artist (exact, without leading "the",
    // or clean prefix with no extra words outside the artist's name).
    if let Some(artist) = r.artists.first() {
        let an = norm(&artist.title);
        let a_nt = strip_leading_the(&an);
        let a_words = words_set(&artist.title);
        let all_q_in_artist = !q_words.is_empty() && q_words.iter().all(|w| a_words.contains(w));
        let exact_artist = !q_norm.is_empty() && (an == q_norm || (!q_nt.is_empty() && a_nt == q_nt));
        let strong_prefix = q_nt.len() >= 4 && a_nt.starts_with(q_nt) && all_q_in_artist;
        // Don't pick Artist over a Song if the query itself is an exact title of the #1 song
        // while only partially matching the artist.
        let top_song_exact = r.tracks.first().is_some_and(|t| base_title(&t.title) == q_norm);
        if exact_artist || (strong_prefix && !top_song_exact) {
            return Some(TopPick {
                card: artist.clone(),
                kind_badge: "Artist",
                track_id: None,
            });
        }
    }

    // 2. Strong Album intent: query explicitly asks for an album or matches the #1 album
    // title exactly when the #1 song doesn't share that exact title.
    if let Some(album) = r.albums.first() {
        let al_base = base_title(&album.title);
        let top_song_exact = r.tracks.first().is_some_and(|t| base_title(&t.title) == q_norm);
        let asks_album = contains_tag(&q_norm, "album") || contains_tag(&q_norm, "deluxe") || contains_tag(&q_norm, "ep");
        let exact_album = !q_norm.is_empty() && al_base == q_norm;
        let album_words = words_set(&album.title);
        let strong_album = asks_album
            && !album_words.is_empty()
            && q_words
                .iter()
                .filter(|w| !matches!(w.as_str(), "album" | "deluxe" | "ep"))
                .all(|w| album_words.contains(*w));
        if (exact_album && !top_song_exact) || strong_album {
            return Some(TopPick {
                card: album.clone(),
                kind_badge: "Album",
                track_id: None,
            });
        }
    }

    // 3. Otherwise spotlight the #1 Spotify-ranked Song (falling back to Artist / Album).
    if let Some(t) = r.tracks.first() {
        let mut sub = t.artist_line();
        if let Some(plays) = t.plays.filter(|&p| p > 0) {
            let p = crate::backend::compact(plays);
            if sub.is_empty() {
                sub = format!("{p} plays");
            } else {
                sub = format!("{sub} · {p} plays");
            }
        }
        let card = Card {
            title: t.title.clone(),
            subtitle: sub,
            thumbs: t.thumbs.clone(),
            target: Target::Song(t.clone()),
            round: false,
            links: t.artists.clone(),
        };
        return Some(TopPick {
            card,
            kind_badge: "Song",
            track_id: Some(t.id.clone()),
        });
    }

    if let Some(a) = r.artists.first() {
        return Some(TopPick { card: a.clone(), kind_badge: "Artist", track_id: None });
    }
    r.albums.first().map(|al| TopPick { card: al.clone(), kind_badge: "Album", track_id: None })
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::model::Link;

    fn mk_track(id: &str, title: &str, artist: &str, plays: Option<u64>) -> Track {
        Track {
            id: id.into(),
            title: title.into(),
            artists: vec![Link { name: artist.into(), id: None }],
            album: None,
            duration: Some(200),
            thumbs: vec![],
            track_nr: None,
            plays,
            music_video: false,
        }
    }

    fn mk_card(title: &str, target: Target, round: bool) -> Card {
        Card { title: title.into(), subtitle: String::new(), thumbs: vec![], target, round, links: vec![] }
    }

    #[test]
    fn original_studio_and_popular_hit_beats_slowed_and_low_play_cover() {
        let tracks = vec![
            mk_track("slow", "Blinding Lights (Slowed + Reverb)", "Random User", Some(5_000_000)),
            mk_track("cov", "Blinding Lights", "Acoustic Cover Band", Some(12_000)),
            mk_track("orig", "Blinding Lights", "The Weeknd", Some(1_800_000_000)),
        ];
        let ranked = rank_tracks("blinding lights", &tracks, &[]);
        assert_eq!(ranked[0].id, "orig");
        assert_eq!(ranked[2].id, "slow");
    }

    #[test]
    fn explicit_derivative_query_promotes_requested_version() {
        let tracks = vec![
            mk_track("orig", "Blinding Lights", "The Weeknd", Some(1_800_000_000)),
            mk_track("slow", "Blinding Lights (Slowed + Reverb)", "Night Vibes", Some(2_000_000)),
        ];
        let ranked = rank_tracks("blinding lights slowed", &tracks, &[]);
        assert_eq!(ranked[0].id, "slow");
    }

    #[test]
    fn local_listening_affinity_breaks_ties_for_favorite_artist() {
        let tracks = vec![
            mk_track("other", "Heartless", "Kanye West", Some(300_000_000)),
            mk_track("fav", "Heartless", "The Weeknd", Some(300_000_000)),
        ];
        let recent = vec![RecentEntry {
            track: mk_track("prev", "After Hours", "The Weeknd", None),
            played_at: 100,
            plays: 25,
            listened_secs: 5000,
        }];
        let ranked = rank_tracks("heartless", &tracks, &recent);
        assert_eq!(ranked[0].id, "fav");
    }

    #[test]
    fn top_result_detects_artist_album_and_song_intent() {
        let r = SearchResults {
            query: "weeknd".into(),
            tracks: vec![mk_track("t1", "Blinding Lights", "The Weeknd", Some(1_000_000_000))],
            artists: vec![mk_card("The Weeknd", Target::Artist("UC1".into()), true)],
            albums: vec![mk_card("After Hours", Target::Album("MP1".into()), false)],
            playlists: vec![],
        };
        let pick_artist = pick_top_result(&r, "weeknd").unwrap();
        assert_eq!(pick_artist.kind_badge, "Artist");

        let pick_album = pick_top_result(&r, "after hours").unwrap();
        assert_eq!(pick_album.kind_badge, "Album");

        let pick_song = pick_top_result(&r, "blinding lights").unwrap();
        assert_eq!(pick_song.kind_badge, "Song");
    }

    #[test]
    fn most_played_sort_orders_by_plays_descending() {
        let tracks = vec![
            mk_track("a", "A", "X", Some(100)),
            mk_track("b", "B", "X", Some(50_000)),
            mk_track("c", "C", "X", None),
        ];
        assert_eq!(sorted_indices(&tracks, SearchSort::MostPlayed), vec![1, 0, 2]);
        assert_eq!(sorted_indices(&tracks, SearchSort::BestMatch), vec![0, 1, 2]);
    }
}
