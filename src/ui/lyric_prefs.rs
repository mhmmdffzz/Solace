//! The listener's lyrics settings, the same ones the better-lyrics extension keeps:
//! source order (some switched off) with a per-song pick, translation language, and
//! timing offsets. Also the smoothed clock the lyrics follow.

use std::collections::HashMap;

use crate::lyrics::{Line, Lyrics, LyricsSet, Provider};

/// Offsets are seconds taken off the lyrics clock: positive shows lyrics later.
pub struct Prefs {
    pub order: Vec<(Provider, bool)>,
    pub target: String,
    pub global_offset: f32,
    pub word_trim: f32,
    pub line_trim: f32,
    /// "videoId|source" → offset.
    pub song_offsets: HashMap<String, f32>,
    /// videoId → source picked for that song.
    pub pins: HashMap<String, Provider>,
    /// Lyrics text size, as a multiple of the theme's own size.
    pub text_scale: f32,
    /// Smart auto-selection: rank available sources by sync quality, duration coverage,
    /// and cross-source text consensus (demotes wrong-song mismatches automatically).
    pub smart_select: bool,
}

/// The range and step of the lyrics text size setting.
pub const TEXT_SCALE: (f32, f32, f32) = (0.6, 1.8, 0.1);

/// Languages offered for translation.
pub const LANGUAGES: &[(&str, &str)] = &[
    ("en", "English"),
    ("es", "Spanish"),
    ("pt", "Portuguese"),
    ("fr", "French"),
    ("de", "German"),
    ("it", "Italian"),
    ("nl", "Dutch"),
    ("ru", "Russian"),
    ("uk", "Ukrainian"),
    ("pl", "Polish"),
    ("tr", "Turkish"),
    ("ar", "Arabic"),
    ("hi", "Hindi"),
    ("id", "Indonesian"),
    ("vi", "Vietnamese"),
    ("th", "Thai"),
    ("ja", "Japanese"),
    ("ko", "Korean"),
    ("zh-CN", "Chinese (Simplified)"),
    ("zh-TW", "Chinese (Traditional)"),
];

impl Prefs {
    pub fn load(get: &dyn Fn(&str) -> Option<String>) -> Self {
        // Stored like the extension's `preferredProviderList`: keys in order, "d_" = off;
        // sources it doesn't list are merged in next to their default neighbours.
        let mut order: Vec<(Provider, bool)> = get("lyric_providers")
            .unwrap_or_default()
            .split(',')
            .filter_map(|k| {
                let (k, on) = match k.strip_prefix("d_") {
                    Some(k) => (k, false),
                    None => (k, true),
                };
                Provider::from_key(k).map(|p| (p, on))
            })
            .collect();
        for (di, p) in Provider::ALL.iter().enumerate() {
            if order.iter().any(|(q, _)| q == p) {
                continue;
            }
            let at = Provider::ALL[..di]
                .iter()
                .rev()
                .find_map(|prev| order.iter().position(|(q, _)| q == prev).map(|i| i + 1))
                .or_else(|| Provider::ALL[di + 1..].iter().find_map(|next| order.iter().position(|(q, _)| q == next)))
                .unwrap_or(order.len());
            order.insert(at, (*p, true));
        }
        let num = |k: &str| get(k).and_then(|v| v.parse::<f32>().ok()).unwrap_or(0.0);
        Self {
            order,
            target: get("lyric_lang").filter(|l| !l.is_empty()).unwrap_or_else(|| "en".into()),
            global_offset: num("lyric_offset"),
            word_trim: num("lyric_trim_word"),
            line_trim: num("lyric_trim_line"),
            text_scale: get("lyric_scale").and_then(|v| v.parse::<f32>().ok()).unwrap_or(1.0).clamp(TEXT_SCALE.0, TEXT_SCALE.1),
            song_offsets: get("lyric_song_offsets").and_then(|s| serde_json::from_str(&s).ok()).unwrap_or_default(),
            pins: get("lyric_pins")
                .and_then(|s| serde_json::from_str::<HashMap<String, String>>(&s).ok())
                .map(|m| m.into_iter().filter_map(|(k, v)| Provider::from_key(&v).map(|p| (k, p))).collect())
                .unwrap_or_default(),
            smart_select: get("lyric_smart_select").map_or(true, |v| v == "1"),
        }
    }

    pub fn save(&self, storage: &mut dyn eframe::Storage) {
        let order: Vec<String> = self.order.iter().map(|(p, on)| if *on { p.key().to_owned() } else { format!("d_{}", p.key()) }).collect();
        storage.set_string("lyric_providers", order.join(","));
        storage.set_string("lyric_lang", self.target.clone());
        storage.set_string("lyric_offset", format!("{:.1}", self.global_offset));
        storage.set_string("lyric_trim_word", format!("{:.1}", self.word_trim));
        storage.set_string("lyric_trim_line", format!("{:.1}", self.line_trim));
        storage.set_string("lyric_scale", format!("{:.2}", self.text_scale));
        storage.set_string("lyric_song_offsets", serde_json::to_string(&self.song_offsets).unwrap_or_default());
        let pins: HashMap<&String, &str> = self.pins.iter().map(|(k, p)| (k, p.key())).collect();
        storage.set_string("lyric_pins", serde_json::to_string(&pins).unwrap_or_default());
        storage.set_string("lyric_smart_select", if self.smart_select { "1" } else { "0" }.into());
    }

    /// Sources that have lyrics for this song, in the listener's order (switched-off ones
    /// left out). This is what the source counter counts through.
    pub fn available(&self, set: &LyricsSet) -> Vec<Provider> {
        self.order.iter().filter(|(p, on)| *on && set.get(*p).is_some_and(usable)).map(|(p, _)| *p).collect()
    }

    /// Best-scoring available lyrics source for this song based on sync richness, line
    /// completeness, duration coverage, majority-cluster text consensus, and timing-drift detection.
    pub fn recommended(&self, set: &LyricsSet, track_dur_ms: Option<u32>) -> Option<Provider> {
        let available = self.available(set);
        if available.len() <= 1 {
            return available.first().copied();
        }
        struct Cand<'a> {
            idx: usize,
            p: Provider,
            l: &'a Lyrics,
            toks: std::collections::HashSet<String>,
            sung_len: usize,
            timed_words: usize,
            first_ms: Option<i32>,
            last_start_ms: Option<i32>,
            last_end_ms: Option<i32>,
        }
        let candidates: Vec<Cand<'_>> = available
            .iter()
            .enumerate()
            .filter_map(|(idx, &p)| {
                let l = set.get(p)?;
                let sung: Vec<&Line> = l.lines.iter().filter(|x| !x.instrumental && !x.text.trim().is_empty()).collect();
                let timed = l.sync != crate::lyrics::Sync::None;
                let first_ms = timed.then(|| sung.first().map(|x| x.start)).flatten();
                let last_start_ms = timed.then(|| sung.last().map(|x| x.start)).flatten();
                let last_end_ms = timed.then(|| sung.last().map(|x| x.end().max(x.start))).flatten();
                let timed_words = sung.iter().filter(|x| x.parts.iter().any(|pt| pt.dur > 0)).count();
                Some(Cand {
                    idx,
                    p,
                    l,
                    toks: lyrics_tokens(l),
                    sung_len: sung.len(),
                    timed_words,
                    first_ms,
                    last_start_ms,
                    last_end_ms,
                })
            })
            .collect();

        // Count how many distinct upstream families agree on the text for each candidate.
        let cluster_sizes: Vec<usize> = candidates
            .iter()
            .map(|c| {
                let mut fams = std::collections::HashSet::new();
                fams.insert(c.p.family());
                for o in &candidates {
                    if o.p.family() != c.p.family() && token_jaccard(&c.toks, &o.toks) >= 0.30 {
                        fams.insert(o.p.family());
                    }
                }
                fams.len()
            })
            .collect();
        let max_cluster = cluster_sizes.iter().copied().max().unwrap_or(1);

        let total_n = candidates.len();
        candidates
            .iter()
            .enumerate()
            .map(|(ci, c)| {
                let mut score: i32 = 0;
                // 1. Sync quality (word/syllable with real per-word timings > line > plain).
                score += match c.l.sync {
                    crate::lyrics::Sync::Word => {
                        if c.timed_words * 2 >= c.sung_len.max(1) { 45 } else { 32 }
                    }
                    crate::lyrics::Sync::Line => 30,
                    crate::lyrics::Sync::None => 10,
                };
                // 2. Completeness.
                if c.sung_len < 4 {
                    score -= 35;
                } else if c.sung_len < 8 {
                    score -= 15;
                } else if c.sung_len >= 12 {
                    score += 10;
                }
                // 3. Duration coverage when song length is known and lyrics are timed.
                if let Some(dur_ms) = track_dur_ms.filter(|&d| d >= 30_000)
                    && let Some(last) = c.last_end_ms
                {
                    let last_ms = last.max(0) as f32;
                    let dur_f = dur_ms as f32;
                    let cov = last_ms / dur_f;
                    if (0.55..=1.10).contains(&cov) {
                        score += 25;
                    } else if cov < 0.35 {
                        score -= 30;
                    } else if cov > 1.22 || last_ms > dur_f + 35_000.0 {
                        score -= 55;
                    }
                }
                // 4. Majority-cluster consensus across distinct upstream families (catches wrong-song
                // matches even when 2 providers share the same wrong hit while 3-4 agree on the real song).
                if max_cluster >= 2 {
                    let cluster = cluster_sizes[ci];
                    if cluster == max_cluster {
                        score += 30 + 18 * ((cluster - 1).min(4) as i32);
                    } else {
                        score -= 50 * ((max_cluster - cluster) as i32);
                    }
                }
                // 5. Cross-source timing consensus across >= 3 agreeing timed families:
                // compares vocal line START times (first_ms & last_start_ms) rather than last_end_ms,
                // because line-synced LRC files pad the final line's end to the full track duration.
                if let (Some(f0), Some(l0)) = (c.first_ms, c.last_start_ms) {
                    let mut by_fam: std::collections::HashMap<&'static str, (i32, i32)> = std::collections::HashMap::new();
                    by_fam.insert(c.p.family(), (f0, l0));
                    for o in &candidates {
                        if let (Some(of), Some(ol)) = (o.first_ms, o.last_start_ms)
                            && token_jaccard(&c.toks, &o.toks) >= 0.30
                        {
                            by_fam.entry(o.p.family()).or_insert((of, ol));
                        }
                    }
                    if by_fam.len() >= 3 {
                        let mut firsts: Vec<i32> = by_fam.values().map(|&(f, _)| f).collect();
                        let mut lasts: Vec<i32> = by_fam.values().map(|&(_, l)| l).collect();
                        firsts.sort_unstable();
                        lasts.sort_unstable();
                        let med_f = firsts[firsts.len() / 2];
                        let med_l = lasts[lasts.len() / 2];
                        let df = (f0 - med_f).abs();
                        let dl = (l0 - med_l).abs();
                        if df > 3_500 || dl > 5_000 {
                            score -= 35;
                        } else if df <= 1_500 && dl <= 2_000 {
                            score += 12;
                        }
                    }
                }
                // 6. Gentle tie-breaker respecting the listener's configured provider order.
                score += (total_n.saturating_sub(c.idx)) as i32;
                (c.p, score)
            })
            .max_by_key(|&(_, s)| s)
            .map(|(p, _)| p)
    }

    /// The source to show, considering song duration for smart recommendation when enabled.
    pub fn choose_for(&self, video_id: &str, set: &LyricsSet, track_dur_ms: Option<u32>) -> Option<Provider> {
        let available = self.available(set);
        if let Some(&pinned) = self.pins.get(video_id).filter(|p| available.contains(p)) {
            return Some(pinned);
        }
        if self.smart_select {
            self.recommended(set, track_dur_ms)
        } else {
            available.first().copied()
        }
    }

    /// The source to show: the song's pick when it has lyrics, else the smart recommendation
    /// (or first in the listener's order when smart auto-select is off).
    pub fn choose(&self, video_id: &str, set: &LyricsSet) -> Option<Provider> {
        self.choose_for(video_id, set, None)
    }

    /// Pick a source for one song (`pinForPick`: picking the default choice clears any pin).
    pub fn pick(&mut self, video_id: &str, set: &LyricsSet, p: Provider) {
        self.pick_for(video_id, set, None, p);
    }

    pub fn pick_for(&mut self, video_id: &str, set: &LyricsSet, track_dur_ms: Option<u32>, p: Provider) {
        let auto = if self.smart_select {
            self.recommended(set, track_dur_ms)
        } else {
            self.available(set).first().copied()
        };
        if auto == Some(p) {
            self.pins.remove(video_id);
        } else {
            self.pins.insert(video_id.to_owned(), p);
        }
    }

    pub fn song_offset(&self, video_id: &str, source: Provider) -> f32 {
        self.song_offsets.get(&format!("{video_id}|{}", source.key())).copied().unwrap_or(0.0)
    }

    pub fn set_song_offset(&mut self, video_id: &str, source: Provider, v: f32) {
        let k = format!("{video_id}|{}", source.key());
        let v = (v * 10.0).round() / 10.0;
        if v == 0.0 {
            self.song_offsets.remove(&k);
        } else {
            self.song_offsets.insert(k, v);
        }
    }

    /// Seconds to take off the clock for this song and source, as the extension does
    /// (`globalLyricOffset + lyricOffset` and the per-sync-type trim).
    pub fn offset(&self, video_id: &str, source: Provider, richsync: bool) -> f64 {
        (self.global_offset + self.song_offset(video_id, source) + if richsync { self.word_trim } else { self.line_trim }) as f64
    }
}

/// Lyrics worth showing: some line is sung (the extension's `hideInstrumentalOnly`).
pub fn usable(l: &Lyrics) -> bool {
    l.lines.iter().any(|x| !x.instrumental && !x.text.trim().is_empty())
}

/// Extract normalized words (plus individual CJK characters) for cross-source text consensus.
fn lyrics_tokens(l: &Lyrics) -> std::collections::HashSet<String> {
    let mut set = std::collections::HashSet::new();
    for line in &l.lines {
        if line.instrumental {
            continue;
        }
        let mut word = String::new();
        for c in line.text.chars() {
            if c.is_ascii_alphanumeric() {
                word.push(c.to_ascii_lowercase());
            } else {
                if word.len() >= 3 {
                    set.insert(std::mem::take(&mut word));
                } else {
                    word.clear();
                }
                if !c.is_whitespace() && c.is_alphabetic() && !c.is_ascii() {
                    set.insert(c.to_lowercase().to_string());
                }
            }
        }
        if word.len() >= 3 {
            set.insert(word);
        }
    }
    set
}

fn token_jaccard(a: &std::collections::HashSet<String>, b: &std::collections::HashSet<String>) -> f32 {
    if a.is_empty() || b.is_empty() {
        return 0.0;
    }
    let inter = a.intersection(b).count() as f32;
    let union = a.union(b).count() as f32;
    inter / union
}

/// `findBestLanguageMatch`: a translation shipped with the lyrics in the listener's language.
pub fn shipped_translation<'a>(l: &'a Line, target: &str) -> Option<&'a str> {
    let base = |s: &str| s.split(['-', '_']).next().unwrap_or_default().to_ascii_lowercase();
    l.translations
        .iter()
        .find(|(lang, _)| lang.eq_ignore_ascii_case(target))
        .or_else(|| l.translations.iter().find(|(lang, _)| base(lang) == base(target)))
        .map(|(_, t)| t.as_str())
}

/// The lyrics clock: the audio position smoothed so it never steps backwards while
/// playing (the output device takes audio in ~40 ms blocks, so the raw position jumps).
#[derive(Default)]
pub struct Clock {
    shown: f64,
    wall: f64,
    playing: bool,
}

impl Clock {
    pub fn tick(&mut self, pos: f64, playing: bool, now: f64) -> f64 {
        if !playing || !self.playing || self.wall == 0.0 {
            self.shown = pos;
        } else {
            let dt = (now - self.wall).max(0.0);
            let predicted = self.shown + dt;
            let err = pos - predicted;
            if err.abs() > 0.25 {
                self.shown = pos;
            } else {
                // Ease toward the audio, never backwards.
                self.shown = (predicted + err * (dt * 6.0).min(1.0)).max(self.shown);
            }
        }
        self.wall = now;
        self.playing = playing;
        self.shown
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn stored_order_merges_new_sources_and_keeps_disabled() {
        let get = |k: &str| (k == "lyric_providers").then(|| "lrclib-synced,d_bLyrics-richsynced".to_owned());
        let p = Prefs::load(&get);
        assert_eq!(p.order.len(), Provider::ALL.len());
        let i = |q: Provider| p.order.iter().position(|(x, _)| *x == q).unwrap();
        assert!(i(Provider::LrclibSynced) < i(Provider::BLyricsRich));
        assert!(!p.order[i(Provider::BLyricsRich)].1);
    }

    fn set(of: &[Provider]) -> LyricsSet {
        use crate::lyrics::Sync;
        let line = Line { start: 1000, dur: 1000, text: "la".into(), ..Default::default() };
        LyricsSet { sources: of.iter().map(|p| Lyrics { lines: vec![line.clone()], sync: Sync::Line, provider: *p, language: None, songwriters: vec![] }).collect() }
    }

    #[test]
    fn falls_back_through_the_order() {
        let p = Prefs::load(&|_| None);
        // The best source failed: the next one in order shows.
        let s = set(&[Provider::MusixmatchRich, Provider::LrclibSynced]);
        assert_eq!(p.choose("v", &s), Some(Provider::MusixmatchRich));
        // A source switched off is skipped.
        let mut p2 = Prefs::load(&|_| None);
        p2.order.iter_mut().find(|(x, _)| *x == Provider::MusixmatchRich).unwrap().1 = false;
        assert_eq!(p2.choose("v", &s), Some(Provider::LrclibSynced));
        // Lyrics with nothing sung don't count.
        let mut s2 = set(&[Provider::BLyricsRich, Provider::LrclibSynced]);
        s2.sources[0].lines[0].instrumental = true;
        assert_eq!(p.choose("v", &s2), Some(Provider::LrclibSynced));
        assert_eq!(p.choose("v", &LyricsSet::default()), None);
    }

    #[test]
    fn a_pick_wins_while_it_has_lyrics() {
        let mut p = Prefs::load(&|_| None);
        let s = set(&[Provider::BLyricsRich, Provider::LrclibSynced, Provider::MusixmatchSynced]);
        p.pick("v", &s, Provider::MusixmatchSynced);
        assert_eq!(p.choose("v", &s), Some(Provider::MusixmatchSynced));
        // Picking the first choice again needs no pin.
        p.pick("v", &s, Provider::BLyricsRich);
        assert!(p.pins.is_empty());
        // A pick whose lyrics failed this time falls back.
        p.pick("v", &s, Provider::MusixmatchSynced);
        let without = set(&[Provider::BLyricsRich, Provider::LrclibSynced]);
        assert_eq!(p.choose("v", &without), Some(Provider::BLyricsRich));
    }

    #[test]
    fn counter_counts_the_shown_source() {
        let mut p = Prefs::load(&|_| None);
        let s = set(&[Provider::BLyricsRich, Provider::PortatoRich, Provider::LrclibSynced]);
        let at = |p: &Prefs| {
            let a = p.available(&s);
            (a.iter().position(|x| Some(*x) == p.choose("v", &s)).unwrap() + 1, a.len())
        };
        assert_eq!(at(&p), (1, 3));
        p.pick("v", &s, Provider::PortatoRich);
        assert_eq!(at(&p), (2, 3));
        p.pick("v", &s, Provider::LrclibSynced);
        assert_eq!(at(&p), (3, 3));
    }

    #[test]
    fn clock_never_steps_back_while_playing() {
        let mut c = Clock::default();
        let a = c.tick(10.0, true, 100.0);
        let b = c.tick(10.0, true, 100.016);
        let d = c.tick(9.99, true, 100.032);
        assert!(b >= a && d >= b);
        // A seek snaps.
        assert_eq!(c.tick(50.0, true, 100.05), 50.0);
    }

    #[test]
    fn smart_recommendation_demotes_wrong_song_outlier_and_picks_unison() {
        use crate::lyrics::{Part, Sync};
        let make = |p: Provider, sync: Sync, texts: &[&str], last_ms: i32| {
            let step = (last_ms / texts.len().max(1) as i32).max(1000);
            let lines = texts
                .iter()
                .enumerate()
                .map(|(i, t)| Line {
                    start: i as i32 * step,
                    dur: step - 100,
                    text: (*t).to_owned(),
                    parts: if sync == Sync::Word {
                        vec![Part { start: i as i32 * step, dur: step - 100, text: (*t).to_owned(), bg: false }]
                    } else {
                        vec![]
                    },
                    ..Default::default()
                })
                .collect();
            Lyrics { lines, sync, provider: p, language: None, songwriters: vec![] }
        };
        let real = &[
            "There was something in the air",
            "I knew that in that moment",
            "I would burn the world to keep you warm",
            "But my life won't let me stay",
            "At least we still have soul",
            "And only God could separate us",
            "In the morning we turned to strangers",
            "I'm posted in Hong Kong",
            "Still remember when we met",
            "We barely knew each other",
            "Now you're sleeping in my bed",
            "I'm waiting in Hong Kong",
        ];
        let wrong = &[
            "Completely unrelated lyrics from another song",
            "Driving down the neon highway tonight",
            "Shadows falling across the empty desert road",
            "Nobody remembers yesterday anymore",
            "Chasing static across midnight radio",
            "Broken glass under silver moonlight",
            "Walking alone through quiet rain",
            "Until tomorrow brings another sky",
        ];
        let s = LyricsSet {
            sources: vec![
                make(Provider::BLyricsRich, Sync::Word, wrong, 310_000),
                make(Provider::UnisonRich, Sync::Word, real, 175_000),
                make(Provider::LrclibDirectSynced, Sync::Line, real, 175_000),
            ],
        };
        let p = Prefs::load(&|_| None);
        // Better Lyrics is first in static order, but it's an outlier + way past 182s song duration.
        assert_eq!(p.recommended(&s, Some(182_000)), Some(Provider::UnisonRich));
        assert_eq!(p.choose_for("hongkong", &s, Some(182_000)), Some(Provider::UnisonRich));
    }

    #[test]
    fn smart_recommendation_prefers_majority_cluster_over_two_source_wrong_song() {
        use crate::lyrics::{Part, Sync};
        let make = |p: Provider, sync: Sync, texts: &[&str], first_ms: i32, last_ms: i32| {
            let span = (last_ms - first_ms).max(1000);
            let step = (span / texts.len().max(1) as i32).max(500);
            let lines = texts
                .iter()
                .enumerate()
                .map(|(i, t)| {
                    let st = first_ms + i as i32 * step;
                    Line {
                        start: st,
                        dur: step - 50,
                        text: (*t).to_owned(),
                        parts: if sync == Sync::Word {
                            vec![Part { start: st, dur: step - 50, text: (*t).to_owned(), bg: false }]
                        } else {
                            vec![]
                        },
                        ..Default::default()
                    }
                })
                .collect();
            Lyrics { lines, sync, provider: p, language: None, songwriters: vec![] }
        };
        let real = &[
            "There was something in the air",
            "So if we never speak again",
            "At least we still have soul",
            "In the morning we turned to strangers",
            "I'm posted in Hong Kong",
            "Still remember when we met",
            "We barely knew each other",
            "Now you're sleeping in my bed",
            "I'm waiting in Hong Kong",
            "Then it all becomes empty",
            "Adding to this undying heartache",
            "Waiting until the morning comes",
        ];
        let wrong = &[
            "I been tryna call",
            "I been on my own for long enough",
            "Maybe you can show me how to love",
            "I'm going through withdrawals",
            "You don't even have to do too much",
            "You can turn me on with just a touch",
            "I look around and Sin City's cold and empty",
            "No one's around to judge me",
            "I can't see clearly when you're gone",
            "I said ooh I'm blinded by the lights",
            "No I can't sleep until I feel your touch",
            "I'm drowning in the night",
        ];
        // Reproduces real-world Hong Kong case: Better Lyrics + its LRCLib proxy both returned
        // Blinding Lights (~190s), while 4 independent families agree on Hong Kong (~188s),
        // AND line-synced LRC files pad their final line's end to the full 217s track length!
        let mut lrc_direct = make(Provider::LrclibDirectSynced, Sync::Line, real, 15_560, 188_350);
        if let Some(last) = lrc_direct.lines.last_mut() {
            last.dur = 217_000 - last.start;
        }
        let mut legato = make(Provider::LegatoSynced, Sync::Line, real, 15_950, 188_240);
        if let Some(last) = legato.lines.last_mut() {
            last.dur = 217_000 - last.start;
        }
        let s = LyricsSet {
            sources: vec![
                make(Provider::BLyricsRich, Sync::Word, wrong, 27_395, 190_387),
                make(Provider::LrclibSynced, Sync::Line, wrong, 13_560, 190_300),
                make(Provider::UnisonRich, Sync::Word, real, 15_650, 188_364),
                make(Provider::PortatoRich, Sync::Word, real, 15_958, 188_240),
                lrc_direct,
                legato,
            ],
        };
        let p = Prefs::load(&|_| None);
        assert_eq!(p.recommended(&s, Some(217_000)), Some(Provider::UnisonRich));
    }

    #[test]
    fn smart_recommendation_detects_timing_drift_outlier() {
        use crate::lyrics::{Part, Sync};
        let make = |p: Provider, sync: Sync, texts: &[&str], first_ms: i32, last_ms: i32| {
            let span = (last_ms - first_ms).max(1000);
            let step = (span / texts.len().max(1) as i32).max(500);
            let lines = texts
                .iter()
                .enumerate()
                .map(|(i, t)| {
                    let st = first_ms + i as i32 * step;
                    Line {
                        start: st,
                        dur: step - 50,
                        text: (*t).to_owned(),
                        parts: if sync == Sync::Word {
                            vec![Part { start: st, dur: step - 50, text: (*t).to_owned(), bg: false }]
                        } else {
                            vec![]
                        },
                        ..Default::default()
                    }
                })
                .collect();
            Lyrics { lines, sync, provider: p, language: None, songwriters: vec![] }
        };
        let real = &[
            "There was something in the air",
            "So if we never speak again",
            "At least we still have soul",
            "In the morning we turned to strangers",
            "I'm posted in Hong Kong",
            "Still remember when we met",
            "We barely knew each other",
            "Now you're sleeping in my bed",
            "I'm waiting in Hong Kong",
            "Then it all becomes empty",
            "Adding to this undying heartache",
            "Waiting until the morning comes",
        ];
        // Same lyrics text everywhere, but Better Lyrics is shifted +9s out of sync compared to 3 agreeing peers.
        let s = LyricsSet {
            sources: vec![
                make(Provider::BLyricsRich, Sync::Word, real, 24_800, 197_000),
                make(Provider::UnisonRich, Sync::Word, real, 15_650, 188_364),
                make(Provider::PortatoRich, Sync::Word, real, 15_958, 188_240),
                make(Provider::LrclibDirectSynced, Sync::Line, real, 15_560, 188_350),
            ],
        };
        let p = Prefs::load(&|_| None);
        assert_eq!(p.recommended(&s, Some(192_000)), Some(Provider::UnisonRich));
    }
}
