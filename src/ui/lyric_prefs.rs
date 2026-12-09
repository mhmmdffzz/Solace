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
    /// completeness, duration coverage, and cross-source text consensus.
    pub fn recommended(&self, set: &LyricsSet, track_dur_ms: Option<u32>) -> Option<Provider> {
        let available = self.available(set);
        if available.len() <= 1 {
            return available.first().copied();
        }
        let candidates: Vec<(usize, Provider, &Lyrics, std::collections::HashSet<String>)> = available
            .iter()
            .enumerate()
            .filter_map(|(idx, &p)| {
                let l = set.get(p)?;
                Some((idx, p, l, lyrics_tokens(l)))
            })
            .collect();

        // Check whether at least two distinct upstream families agree closely on the song text.
        let mut family_pair_agrees = false;
        for i in 0..candidates.len() {
            for j in (i + 1)..candidates.len() {
                if candidates[i].1.family() != candidates[j].1.family()
                    && token_jaccard(&candidates[i].3, &candidates[j].3) >= 0.38
                {
                    family_pair_agrees = true;
                    break;
                }
            }
            if family_pair_agrees {
                break;
            }
        }

        let total_n = candidates.len();
        candidates
            .iter()
            .map(|(idx, p, l, toks)| {
                let mut score: i32 = 0;
                let sung: Vec<&Line> = l.lines.iter().filter(|x| !x.instrumental && !x.text.trim().is_empty()).collect();
                // 1. Sync quality (word/syllable with real per-word timings > line > plain).
                score += match l.sync {
                    crate::lyrics::Sync::Word => {
                        let timed_words = sung.iter().filter(|x| x.parts.iter().any(|pt| pt.dur > 0)).count();
                        if timed_words * 2 >= sung.len().max(1) { 45 } else { 32 }
                    }
                    crate::lyrics::Sync::Line => 30,
                    crate::lyrics::Sync::None => 10,
                };
                // 2. Completeness.
                if sung.len() < 4 {
                    score -= 35;
                } else if sung.len() < 8 {
                    score -= 15;
                } else if sung.len() >= 12 {
                    score += 10;
                }
                // 3. Duration coverage when song length is known and lyrics are timed.
                if let Some(dur_ms) = track_dur_ms.filter(|&d| d >= 30_000)
                    && l.sync != crate::lyrics::Sync::None
                    && let Some(last) = sung.last()
                {
                    let last_ms = last.end().max(last.start).max(0) as f32;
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
                // 4. Cross-source consensus across distinct upstream families (catches wrong-song hits).
                if family_pair_agrees {
                    let mut best_other = 0.0f32;
                    for (_, op, _, otoks) in &candidates {
                        if op.family() != p.family() {
                            best_other = best_other.max(token_jaccard(toks, otoks));
                        }
                    }
                    if best_other >= 0.42 {
                        score += 35;
                    } else if best_other >= 0.24 {
                        score += 15;
                    } else if best_other < 0.14 {
                        score -= 80;
                    }
                }
                // 5. Gentle tie-breaker respecting the listener's configured provider order.
                score += (total_n.saturating_sub(*idx)) as i32;
                (*p, score)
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
}
