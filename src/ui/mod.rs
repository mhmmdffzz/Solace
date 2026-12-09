//! The application UI: state, playback logic and the per-frame layout.
//!
//! Layout: animated album-art background (shader.rs) → sidebar, top bar and page
//! content → player bar → now-playing overlay (slides up) → toasts.

mod account;
mod actions;
mod backup;
mod collections;
mod dev;
mod dialogs;
mod glyphs;
mod integrations;
mod jam;
mod karaoke;
mod keys;
mod lists;
mod lyric_prefs;
mod mini;
mod notes;
mod nowplaying;
mod pages;
mod playback;
mod queue;
mod responses;
mod shell;
mod titlebar;
pub use titlebar::{custom as custom_titlebar, set_hwnd as set_titlebar_hwnd};
mod transfer;
mod widgets;

use std::collections::{HashMap, HashSet, VecDeque};
use std::sync::Arc;
use std::sync::atomic::AtomicBool;
use std::time::Duration;

use crossbeam_channel::Receiver;
use egui::{Color32, Ui};
use souvlaki::MediaControlEvent;

use crate::audio::{AudioCmd, AudioEvent, AudioHandle};
use crate::backend::{ArtistPage, Backend, Explore, Library, Req, Resp, SearchResults};
use crate::lyrics::LyricsSet;
use crate::media::Media;
use crate::model::{Card, Chip, Shelf, Target, Track};
use crate::shader::Background;
use crate::theme;
use lists::{LIKED_MUSIC, Lists};
use queue::Queue;
use dev::{dev_pace, dev_screenshot, dev_var};
use dialogs::text_field;
pub use queue::Repeat;

/// How many motion sleeves are decoded at once. A view's frames and texture are
/// sized by the drawn tile, so this caps what the feature can hold.
const MOTION_VIEWS: usize = 4;

#[derive(Clone, PartialEq, Hash, Debug)]
pub enum Page {
    Home,
    RecentlyPlayed,
    Recap,
    New,
    Library(LibTab),
    Search(String),
    Downloads,
    Album(String),
    Playlist(String),
    Artist(String),
    Settings,
    /// Transfer from Spotify.
    Transfer,
}

#[derive(Clone, Copy, PartialEq, Hash, Debug)]
pub enum LibTab {
    Playlists,
    Songs,
    Albums,
    History,
    Recap,
    Uploads,
}

#[derive(Clone, Copy, PartialEq)]
pub enum NpTab {
    Lyrics,
    UpNext,
    /// Neither panel: just the artwork.
    Art,
}

/// Filter tabs under the Search box: default `All` is pure music, `Podcasts` loads on-demand.
#[derive(Clone, Copy, PartialEq, Eq, Default)]
pub enum SearchTab {
    #[default]
    All,
    Songs,
    Artists,
    Albums,
    Playlists,
    Podcasts,
}

impl SearchTab {
    pub const ALL: [Self; 6] = [Self::All, Self::Songs, Self::Artists, Self::Albums, Self::Playlists, Self::Podcasts];

    pub fn label(self) -> &'static str {
        match self {
            Self::All => "All",
            Self::Songs => "Songs",
            Self::Artists => "Artists",
            Self::Albums => "Albums",
            Self::Playlists => "Playlists",
            Self::Podcasts => "Podcasts",
        }
    }
}

/// Maximum local `Recently played` entries stored in `recent.json` (never truncates a busy `Today` at 100).
const RECENT_MAX: usize = 5_000;

fn default_plays() -> u32 {
    1
}

/// Time range filter for local Recap statistics.
#[derive(Clone, Copy, PartialEq, Eq, Default)]
pub enum RecapRange {
    Today,
    #[default]
    Week,
    Month,
    All,
}

impl RecapRange {
    pub const ALL: [Self; 4] = [Self::Today, Self::Week, Self::Month, Self::All];

    pub fn label(self) -> &'static str {
        match self {
            Self::Today => "Today",
            Self::Week => "7 Days",
            Self::Month => "30 Days",
            Self::All => "All time",
        }
    }
}

/// One locally played music entry with its Unix UTC timestamp (`played_at`, seconds),
/// per-day play count, and accumulated listened seconds.
#[derive(Clone, Debug, serde::Serialize, serde::Deserialize)]
pub struct RecentEntry {
    pub track: Track,
    #[serde(default)]
    pub played_at: u64,
    #[serde(default = "default_plays")]
    pub plays: u32,
    #[serde(default)]
    pub listened_secs: u64,
}

/// Parse `recent.json`, transparently migrating older `Vec<Track>` history files.
fn parse_recent_json(raw: &str) -> Vec<RecentEntry> {
    if let Ok(entries) = serde_json::from_str::<Vec<RecentEntry>>(raw) {
        return entries;
    }
    serde_json::from_str::<Vec<Track>>(raw)
        .map(|tracks| {
            tracks
                .into_iter()
                .map(|track| RecentEntry { track, played_at: 0, plays: 1, listened_secs: 0 })
                .collect()
        })
        .unwrap_or_default()
}

pub(super) fn now_unix_secs() -> u64 {
    std::time::SystemTime::now()
        .duration_since(std::time::UNIX_EPOCH)
        .map_or(0, |d| d.as_secs())
}

pub(super) fn local_day_number(unix_secs: u64, offset_mins: i32) -> i64 {
    (unix_secs as i64 + i64::from(offset_mins) * 60).div_euclid(86_400)
}

pub(super) fn local_hm(unix_secs: u64, offset_mins: i32) -> (u32, u32) {
    let sec_of_day = (unix_secs as i64 + i64::from(offset_mins) * 60).rem_euclid(86_400) as u32;
    (sec_of_day / 3600, (sec_of_day % 3600) / 60)
}

/// Howard Hinnant's civil-from-days algorithm: days since 1970-01-01 -> `(year, month, day)`.
fn civil_from_days(z: i64) -> (i32, u32, u32) {
    let z = z + 719_468;
    let era = z.div_euclid(146_097);
    let doe = (z - era * 146_097) as u64;
    let yoe = (doe - doe / 1460 + doe / 36_524 - doe / 146_096) / 365;
    let y = yoe as i64 + era * 400;
    let doy = doe - (365 * yoe + yoe / 4 - yoe / 100);
    let mp = (5 * doy + 2) / 153;
    let d = doy - (153 * mp + 2) / 5 + 1;
    let m = if mp < 10 { mp + 3 } else { mp - 9 };
    let y = if m <= 2 { y + 1 } else { y };
    (y as i32, m as u32, d as u32)
}

/// Spotify-style day group heading in the listener's local timezone.
pub(super) fn recent_day_label(played_at: u64, now_secs: u64, offset_mins: i32) -> String {
    if played_at == 0 {
        return "Earlier".to_owned();
    }
    let today = local_day_number(now_secs, offset_mins);
    let day = local_day_number(played_at, offset_mins);
    let diff = today - day;
    if diff <= 0 {
        return "Today".to_owned();
    }
    if diff == 1 {
        return "Yesterday".to_owned();
    }
    const DAYS: [&str; 7] = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
    const MONTHS: [&str; 12] = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
    let (y, m, d) = civil_from_days(day);
    let (today_y, _, _) = civil_from_days(today);
    let month = MONTHS[(m.saturating_sub(1) as usize).min(11)];
    if diff <= 6 {
        let wd = DAYS[(day + 4).rem_euclid(7) as usize];
        format!("{wd}, {month} {d}")
    } else if y == today_y {
        format!("{month} {d}")
    } else {
        format!("{month} {d}, {y}")
    }
}

pub(super) struct RecapArtist {
    pub name: String,
    pub id: Option<String>,
    pub thumbs: Vec<crate::model::Thumb>,
    pub sample_track: Track,
    pub plays: u32,
    pub secs: u64,
}

pub(super) struct RecapAlbum {
    pub name: String,
    pub id: Option<String>,
    pub artist: String,
    pub thumbs: Vec<crate::model::Thumb>,
    pub sample_track: Track,
    pub plays: u32,
}

pub(super) struct RecapStats {
    pub total_plays: u64,
    pub total_secs: u64,
    pub unique_tracks: usize,
    pub unique_artists: usize,
    pub top_songs: Vec<(Track, u32, u64)>,
    pub top_artists: Vec<RecapArtist>,
    pub top_albums: Vec<RecapAlbum>,
    pub bars: Vec<(String, u32, u64)>,
    pub peak_label: String,
    pub peak_sub: String,
}

/// Aggregate local `recent.json` history into mobile-style Recap listening statistics.
pub(super) fn compute_recap(entries: &[RecentEntry], range: RecapRange, now_secs: u64, offset_mins: i32) -> RecapStats {
    let today = local_day_number(now_secs, offset_mins);
    let filtered: Vec<&RecentEntry> = entries
        .iter()
        .filter(|e| match range {
            RecapRange::Today => e.played_at > 0 && local_day_number(e.played_at, offset_mins) == today,
            RecapRange::Week => e.played_at > 0 && (today - local_day_number(e.played_at, offset_mins)) <= 6,
            RecapRange::Month => e.played_at > 0 && (today - local_day_number(e.played_at, offset_mins)) <= 29,
            RecapRange::All => true,
        })
        .collect();

    let mut total_plays = 0u64;
    let mut total_secs = 0u64;
    let mut song_map: HashMap<String, (Track, u32, u64)> = HashMap::new();
    let mut artist_map: HashMap<String, RecapArtist> = HashMap::new();
    let mut album_map: HashMap<String, RecapAlbum> = HashMap::new();
    let mut day_buckets: HashMap<i64, (u32, u64)> = HashMap::new();
    let mut hour_buckets = [(0u32, 0u64); 6];

    for e in &filtered {
        let plays = e.plays.max(1);
        let secs = if e.listened_secs >= 10 {
            e.listened_secs
        } else {
            u64::from(e.track.duration.unwrap_or(180)) * u64::from(plays)
        };
        total_plays += u64::from(plays);
        total_secs += secs;

        let s_entry = song_map
            .entry(e.track.id.clone())
            .or_insert_with(|| (e.track.clone(), 0, 0));
        s_entry.1 = s_entry.1.saturating_add(plays);
        s_entry.2 += secs;

        if let Some(first_artist) = e.track.artists.first().filter(|a| !a.name.trim().is_empty()) {
            let key = first_artist.name.trim().to_lowercase();
            let a_entry = artist_map.entry(key).or_insert_with(|| RecapArtist {
                name: first_artist.name.clone(),
                id: first_artist.id.clone(),
                thumbs: e.track.thumbs.clone(),
                sample_track: e.track.clone(),
                plays: 0,
                secs: 0,
            });
            if a_entry.id.is_none() && first_artist.id.is_some() {
                a_entry.id = first_artist.id.clone();
            }
            a_entry.plays = a_entry.plays.saturating_add(plays);
            a_entry.secs += secs;
        }

        if let Some(album) = e.track.album.as_ref().filter(|a| !a.name.trim().is_empty()) {
            let key = album.id.clone().unwrap_or_else(|| album.name.trim().to_lowercase());
            let al_entry = album_map.entry(key).or_insert_with(|| RecapAlbum {
                name: album.name.clone(),
                id: album.id.clone(),
                artist: e.track.artist_line(),
                thumbs: e.track.thumbs.clone(),
                sample_track: e.track.clone(),
                plays: 0,
            });
            if al_entry.id.is_none() && album.id.is_some() {
                al_entry.id = album.id.clone();
            }
            al_entry.plays = al_entry.plays.saturating_add(plays);
        }

        if e.played_at > 0 {
            let d = local_day_number(e.played_at, offset_mins);
            let b = day_buckets.entry(d).or_insert((0, 0));
            b.0 = b.0.saturating_add(plays);
            b.1 += secs;
            let (h, _) = local_hm(e.played_at, offset_mins);
            let bi = ((h as usize) / 4).min(5);
            hour_buckets[bi].0 = hour_buckets[bi].0.saturating_add(plays);
            hour_buckets[bi].1 += secs;
        }
    }

    let unique_tracks = song_map.len();
    let unique_artists = artist_map.len();

    let mut top_songs: Vec<(Track, u32, u64)> = song_map.into_values().collect();
    top_songs.sort_by(|a, b| b.1.cmp(&a.1).then_with(|| b.2.cmp(&a.2)).then_with(|| a.0.title.cmp(&b.0.title)));
    top_songs.truncate(10);

    let mut top_artists: Vec<RecapArtist> = artist_map.into_values().collect();
    top_artists.sort_by(|a, b| b.plays.cmp(&a.plays).then_with(|| b.secs.cmp(&a.secs)).then_with(|| a.name.cmp(&b.name)));
    top_artists.truncate(8);

    let mut top_albums: Vec<RecapAlbum> = album_map.into_values().collect();
    top_albums.sort_by(|a, b| b.plays.cmp(&a.plays).then_with(|| a.name.cmp(&b.name)));
    top_albums.truncate(8);

    const DAYS_SHORT: [&str; 7] = ["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"];
    const DAYS_FULL: [&str; 7] = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
    const HOUR_LABELS: [&str; 6] = ["00-04", "04-08", "08-12", "12-16", "16-20", "20-24"];

    let (bars, peak_label, peak_sub) = if range == RecapRange::Today {
        let bars: Vec<(String, u32, u64)> = HOUR_LABELS
            .iter()
            .zip(hour_buckets.iter())
            .map(|(lbl, &(p, s))| ((*lbl).to_owned(), p, s))
            .collect();
        let best = bars.iter().enumerate().max_by_key(|(_, b)| (b.1, b.2)).map(|(i, _)| i);
        match best.filter(|&i| bars[i].1 > 0) {
            Some(i) => (
                bars.clone(),
                format!("{}:00 - {}:00", i * 4, (i + 1) * 4),
                format!("{} plays", bars[i].1),
            ),
            None => (bars, "-".to_owned(), "No plays yet".to_owned()),
        }
    } else {
        let mut bars = Vec::with_capacity(7);
        let mut best: Option<(usize, i64, u32, u64)> = None;
        for (i, d) in ((today - 6)..=today).enumerate() {
            let wd_idx = (d + 4).rem_euclid(7) as usize;
            let (p, s) = day_buckets.get(&d).copied().unwrap_or((0, 0));
            if best.is_none_or(|(_, _, bp, bs)| (p, s) > (bp, bs)) {
                best = Some((i, d, p, s));
            }
            bars.push((DAYS_SHORT[wd_idx].to_owned(), p, s));
        }
        match best.filter(|b| b.2 > 0) {
            Some((_, d, p, _)) => {
                let wd_idx = (d + 4).rem_euclid(7) as usize;
                (bars, DAYS_FULL[wd_idx].to_owned(), format!("{p} plays"))
            }
            None => (bars, "-".to_owned(), "No plays yet".to_owned()),
        }
    };

    RecapStats {
        total_plays,
        total_secs,
        unique_tracks,
        unique_artists,
        top_songs,
        top_artists,
        top_albums,
        bars,
        peak_label,
        peak_sub,
    }
}

/// User intents collected while drawing; applied after the frame's UI pass.
pub enum Action {
    Play(Vec<Track>, usize),
    /// Start a list in Spotify-style balanced shuffle mode, keeping original order for un-shuffling.
    PlayShuffled(Vec<Track>),
    PlayCollection(Target, bool),
    /// Click on a card: songs start a radio, everything else opens its page.
    Open(Target),
    PlayNext(Track),
    Enqueue(Track),
    Radio(Track),
    /// Play a podcast episode on its own without triggering music radio autoplay.
    PlayPodcast(Track),
    Go(Page),
    QueueJump(usize),
    QueueRemove(usize),
    /// Drop all upcoming songs after the currently playing track.
    QueueClear,
    /// A queue row one place up (`dir` negative) or down.
    QueueMove(usize, isize),
    /// Open up next (the player's) or the queue drawer (the bar's).
    ViewQueue,
    Seek(f32),
    Like(Track, bool),
    /// Like (or unlike) a selection of songs.
    LikeMany(Vec<Track>, bool),
    Dislike(Track),
    Share(Target),
    AddToPlaylist(Vec<Track>),
    /// Rows (indices into the open playlist) to take out of it.
    RemoveFromPlaylist(Vec<usize>),
    Download(Track),
    NewPlaylist(Vec<Track>),
    EditPlaylist,
    /// The open playlist's collaboration settings.
    Collaborate,
    DeletePlaylist,
    SaveCollection(String, bool),
    HomeChip(Option<String>),
    OpenNowPlaying(bool),
    /// Into the mini player (true) or back to the full window.
    Mini(bool),
    /// Force re-fetch lyrics for the currently playing song, bypassing cache.
    RefreshLyrics,
    /// Play/pause what's already loaded (a card's button on the playing item).
    TogglePlay,
    /// Drop the hi-res stream and replay the current song from YouTube at the same spot.
    RevertQuality,
    /// Clear a quality revert and replay, asking hi-res sources again.
    UpgradeQuality,
    /// A song chosen on the search page as the Spotify transfer's match.
    TransferPick(Track),
    /// Jump straight into Settings -> Listen together (e.g. from Now Playing menu).
    OpenJam,
}

enum Dialog {
    PickPlaylist(Vec<Track>),
    NewPlaylist { title: String, tracks: Vec<Track> },
    EditPlaylist { id: String, title: String, description: String, privacy: Option<String> },
    ConfirmDelete { id: String, title: String },
    /// `info` until it loads; `busy` while a change is on its way; `confirm_off` asks
    /// before turning collaboration off (that removes the collaborators).
    Collaborate { id: String, info: Option<crate::ytm::Collaboration>, busy: bool, confirm_off: bool },
}

/// Songs picked in a list for a batch action: Ctrl-click toggles one, Shift-click a range,
/// or the Select button makes every click pick.
#[derive(Default)]
pub struct Selection {
    /// The page the picks belong to; on any other page there are none.
    pub page: Option<Page>,
    /// Row indices into that page's list.
    pub rows: std::collections::BTreeSet<usize>,
    pub anchor: Option<usize>,
    /// Select mode: a plain click picks instead of playing.
    pub active: bool,
}

impl Selection {
    pub fn on(&self, page: &Page) -> bool {
        self.page.as_ref() == Some(page) && (self.active || !self.rows.is_empty())
    }

    pub fn clear(&mut self) {
        *self = Self::default();
    }

    /// Start select mode on `page` with nothing picked yet.
    pub fn start(&mut self, page: &Page) {
        *self = Self { page: Some(page.clone()), active: true, ..Self::default() };
    }

    /// Toggle row `i`, or with `range` pick every row from the last one toggled to it.
    pub fn pick(&mut self, page: &Page, i: usize, range: bool) {
        if self.page.as_ref() != Some(page) {
            *self = Self { page: Some(page.clone()), ..Self::default() };
        }
        match self.anchor.filter(|_| range) {
            Some(a) => self.rows.extend(a.min(i)..=a.max(i)),
            None => {
                if !self.rows.remove(&i) {
                    self.rows.insert(i);
                }
                self.anchor = Some(i);
            }
        }
    }
}

pub struct HomeState {
    pub chips: Vec<Chip>,
    pub shelves: Vec<Shelf>,
    pub continuation: Option<String>,
    /// When the next shelves were requested (app time, s), while they load.
    pub loading_more: Option<f64>,
    pub picks_loading: bool,
    pub picks_expanded: bool,
}

pub struct Channels {
    pub resp_rx: Receiver<Resp>,
    pub audio_rx: Receiver<AudioEvent>,
    pub media_rx: Receiver<MediaControlEvent>,
}

/// Settings › Network's connection test: not run (`None`), running (`Some(None)`), or
/// its answer (works, message).
type ProxyTest = Option<Option<(bool, String)>>;

/// A thing opened from a search, shown on the search landing with its artwork.
#[derive(Clone, serde::Serialize, serde::Deserialize)]
pub struct RecentSearch {
    /// The search it was clicked from.
    pub query: String,
    /// What was opened; `None` for entries saved by an earlier version, which only kept
    /// the query and open the search again.
    #[serde(default)]
    pub target: Option<Target>,
    pub title: String,
    pub subtitle: String,
    pub thumb: Option<String>,
    /// An artist, whose picture is round.
    pub round: bool,
}

/// A decoded motion sleeve, uploaded to a texture as frames arrive.
pub struct MotionView {
    motion: std::sync::Arc<crate::motion::Motion>,
    tex: Option<egui::TextureHandle>,
    seen: u64,
    /// The width this decoder was started at: a larger view replaces it once.
    width: u32,
    /// When a view last asked for a frame; idle ones are dropped, decoder and all.
    last_used: std::time::Instant,
}

impl MotionView {
    fn new(motion: std::sync::Arc<crate::motion::Motion>, width: u32) -> Self {
        Self { motion, tex: None, seen: 0, width, last_used: std::time::Instant::now() }
    }

    /// The newest frame as a texture, once one has been decoded.
    fn texture(&mut self, ctx: &egui::Context) -> Option<&egui::TextureHandle> {
        if let Some((version, frame)) = self.motion.latest()
            && version != self.seen
        {
            self.seen = version;
            let image = egui::ColorImage::from_rgba_unmultiplied([frame.w, frame.h], &frame.rgba);
            match &mut self.tex {
                Some(tex) => tex.set(image, egui::TextureOptions::LINEAR),
                None => self.tex = Some(ctx.load_texture("apple-motion", image, egui::TextureOptions::LINEAR)),
            }
        }
        self.tex.as_ref()
    }
}

impl Drop for MotionView {
    fn drop(&mut self) {
        // Off screen: the decoder stops at its next frame instead of looping on.
        self.motion.stop();
    }
}

pub struct App {
    backend: Backend,
    audio: AudioHandle,
    ch: Channels,
    media: Option<Media>,
    discord: Option<crate::discord::Discord>,
    discord_enabled: bool,
    /// Last state sent to Discord, to send only real changes.
    discord_sent: Option<crate::discord::Presence>,
    /// How the Discord card is worded and what it carries.
    discord_prefs: crate::discord::Prefs,
    /// The Last.fm account scrobbles go to; a sign-in in progress and its outcome.
    lastfm_user: Option<String>,
    lastfm_busy: Arc<AtomicBool>,
    lastfm_result: Arc<std::sync::Mutex<Option<Result<String, String>>>>,
    /// The play generation Last.fm last heard about, and whether it was scrobbled.
    scrobble: Option<(u64, bool)>,
    /// Last session's song, restored paused: Play starts it from here.
    resume_at: Option<Duration>,
    /// That song came from another device's queue, so playing it here is a new play.
    resume_counts: bool,
    /// When something last played here (unix seconds), to tell whether another
    /// device has played since. When the cross-device queue was last asked for (`now`).
    listened_at: u64,
    queue_checked: Option<f64>,
    was_focused: bool,
    /// Album / playlist / artist the queue was started from, so its card shows pause.
    queue_source: Option<Target>,
    /// Asked to play (shuffled?) before its songs are here: a playlist's first page, or
    /// an album's or artist's songs (`Req::PlayCollection`).
    play_pending: Option<(Target, bool)>,
    bg: Option<Background>,

    // navigation
    page: Page,
    back: Vec<Page>,
    forward: Vec<Page>,
    page_changed: f64,
    loading: bool,
    /// The current page's request failed with nothing cached: show a retry, not a skeleton.
    load_failed: bool,
    search_text: String,
    /// The route query the box was last filled from, so clearing it isn't undone.
    search_synced: String,
    /// Past searches, newest first, for the search landing.
    recent_searches: Vec<RecentSearch>,
    /// A search whose results are on screen, waiting for the first result to be opened.
    search_pending: bool,
    suggestions: (String, Vec<crate::ytm::Suggestion>),
    /// Up to 32 query results, oldest first, scoped to the current suggestion round.
    suggest_cache: VecDeque<(String, Vec<crate::ytm::Suggestion>)>,
    /// The suggestion picked with the arrow keys, which Enter searches.
    suggest_sel: Option<usize>,
    /// Bumped when a past search is removed or the account changes: suggestions
    /// requested before that are dropped when they arrive, rather than bring it back.
    suggest_round: u64,
    /// Removals sent and not yet confirmed: the list is asked for again once they're done.
    forgets_pending: u32,
    suggest_due: Option<f64>,

    // page data
    home: Option<HomeState>,
    home_loading: bool,
    explore: Option<Explore>,
    search: Option<SearchResults>,
    search_tab: SearchTab,
    /// On-demand podcast episode search results for `(query, episodes)`.
    search_podcasts: Option<(String, Vec<Track>)>,
    search_podcasts_loading: bool,
    /// Local recently played music entries (newest first, persisted to `recent.json`).
    recent_tracks: Vec<RecentEntry>,
    /// Selected range chip on the Recap view.
    recap_range: RecapRange,
    /// Active song tracked for elapsed listening-seconds accumulation into `recent_tracks`.
    recent_active_id: Option<String>,
    recent_accum_secs: f64,
    recent_last_tick: f64,
    /// True while playing an isolated podcast episode so music radio autoplay stays off.
    suppress_autoplay: bool,
    /// Albums and playlists opened lately, so going back to one shows it at once (and
    /// refreshes it quietly), and their loads under way.
    lists: Lists,
    artist: Option<ArtistPage>,
    library: Option<Library>,
    /// When the library was last requested; the sidebar spinner gives up after a while.
    library_requested: std::time::Instant,
    history: Option<Vec<Track>>,
    uploads: Option<Vec<Track>>,
    /// Files chosen in the upload dialog, handed over from its thread.
    picked_uploads: Arc<std::sync::Mutex<Option<Vec<std::path::PathBuf>>>>,
    liked: HashSet<String>,
    /// Songs whose unlike is queued and hasn't gone through yet.
    unliking: HashMap<String, Track>,
    selection: Selection,
    account_name: Option<String>,
    account_avatar: Option<String>,
    /// The signed-in account's channels and which one is used, once Settings asked.
    channels: Option<crate::backend::Channels>,
    /// When they were last asked for (`ui.input` time).
    channels_asked: Option<f64>,
    /// The channel being switched to, named for the toast once it's done.
    switching_to: Option<String>,
    /// Last launch's playlists, shown in the sidebar until the library arrives.
    sidebar_cache: Option<Vec<Card>>,

    // playback
    queue: Queue,
    generation: u64,
    buffering: bool,
    /// Unplayable songs skipped in a row; a run of them stops playback instead of
    /// racing through the queue.
    skip_streak: u32,
    /// Times the current song was reopened after its download failed.
    recoveries: u32,
    autoplay: bool,
    /// Turn loud tracks down to YouTube's loudness target.
    normalize: bool,
    log_volume: bool,
    high_quality: bool,
    audio_quality: crate::backend::AudioQuality,
    codec_pref: crate::backend::CodecPref,
    song_cache_mb: u32,
    /// Play an official music video as its song version when one is found.
    play_songs: bool,
    /// The song version playing in place of the current music video.
    playing_as: Option<PlayingAs>,
    /// The output device picked in settings (cpal's id and its name, for when it's not
    /// connected), and the devices last listed there.
    output_device: Option<(String, String)>,
    output_devices: Vec<crate::audio::OutputDevice>,
    radio_pending: bool,
    seek_drag: Option<f32>,

    // visuals
    art_key: Option<String>,
    art_changed: f64,
    /// Apple's page for each artist visited (their display name and hero clips).
    apple_artists: std::collections::HashMap<String, Option<crate::apple::Artwork>>,
    /// Motion sleeve master playlist per release key (`None`: Apple has none).
    apple_covers: std::collections::HashMap<String, Option<String>>,
    /// Releases Apple had nothing for when last asked, and when: asked again after a
    /// while, since a lookup can fail on a network hiccup rather than for good.
    apple_missed: std::collections::HashMap<String, std::time::Instant>,
    /// Decoders for the motion sleeves on screen.
    apple_motion: std::collections::HashMap<String, MotionView>,
    /// Apple lookups already in flight.
    apple_waiting: std::collections::HashSet<String>,
    /// Settings › Artist pages: the listener's own signature service, or empty.
    signature_api: String,
    /// Signatures already uploaded, by name key (`artist_signature::key`).
    signature_tex: std::collections::HashMap<String, egui::TextureHandle>,
    /// Signatures fetched but not yet uploaded, keyed the same way.
    signature_images: std::collections::HashMap<String, (usize, usize, Vec<u8>)>,
    /// Names the service had nothing for, and when: asked again after a minute.
    signature_missed: std::collections::HashMap<String, std::time::Instant>,
    /// Signature lookups already in flight.
    signature_waiting: std::collections::HashSet<String>,
    /// Settings › Playback: the listener's hi-res addon links, in the order given.
    hires_sources: Vec<String>,
    /// The "+ Add a source" row is open.
    hires_adding: bool,
    /// What's typed in that row, before it's added.
    hires_draft: String,
    /// Focus the draft row as soon as it opens.
    hires_focus: bool,
    /// What each link was found to serve (or why it can't be used), keyed by the link.
    hires_checks: std::collections::HashMap<String, Result<String, String>>,
    /// Links whose test is still running.
    hires_checking: std::collections::HashSet<String>,
    /// Ask the addons for Dolby Atmos renditions.
    prefer_atmos: bool,
    /// What the playing stream is (codec, rate, depth, size), when a hi-res source
    /// supplied it, with the generation it belongs to.
    audio_info: Option<(u64, crate::hires::Info)>,
    show_nerd_stats: bool,
    stream_stats: Option<(u64, crate::stream::Stats)>,
    upgrading_quality: bool,
    /// The player's "Upgrade quality" was pressed and no hi-res stream has answered yet:
    /// the difference between a search that ran and found nothing and one never started.
    upgrade_asked: bool,
    disable_direct_stream: bool,
    accent: Color32,
    /// Selected theme preset (see `preset.rs`).
    theme_id: String,
    /// Independent Now Playing stage (background/cover/lyrics override).
    np_stage: theme::NowPlayingStage,
    /// Independent accent override: "song", "theme", "system", or "#rrggbb".
    accent_mode: String,
    /// Active synced lyric highlight and glow mode independent from the theme preset.
    lyric_accent: theme::LyricAccent,
    /// Low-spec / Minimum delay mode for older laptops and instant zero-lag feel.
    low_spec: bool,
    /// Pause automatically when the active output device disconnects.
    pause_on_disconnect: bool,
    /// Active sleep timer (smooth fade-out before pausing, or pause at end of current song).
    sleep_timer: Option<SleepTimer>,
    /// Draft custom minutes typed in the Sleep timer manual input row.
    sleep_custom_input: String,
    /// Launch on Windows startup (`HKCU\...\Run`) and start minimized to tray.
    startup_enabled: bool,
    startup_minimized: bool,
    start_minimized_pending: bool,
    /// Cached artwork/motion cache size (bytes) and settings backup worker slot.
    cache_bytes: Arc<std::sync::Mutex<Option<u64>>>,
    cache_checked: bool,
    backup_result: Arc<std::sync::Mutex<Option<backup::BackupResult>>>,
    /// Preset whose chrome (glass, corner radius) is installed in the egui style.
    chrome_applied: Option<String>,
    /// Light or dark pages (the ytm-rs theme's; see `light_pages`).
    appearance: theme::Appearance,
    anim_bg: bool,
    reactive_bg: bool,
    /// Gentle beat/bass pulse + floating drift on Now Playing album artwork.
    beat_cover: bool,
    /// Apple's moving album art. Off unless asked for: a sleeve needs a decoder, a
    /// frame and a texture each, and they add up while the music plays.
    animated_artwork: bool,
    /// Skip the parts of music videos SponsorBlock marks as not music.
    sponsorblock: bool,
    /// Crossfade between songs, and over how many seconds.
    crossfade: bool,
    /// DJ-style handoff: the next song eases in under the last one (see `audio::Ramp`).
    automix: bool,
    crossfade_secs: u32,
    /// The next song starts because this one is ending: crossfade into it.
    handoff: bool,
    /// The handoff just begun, for the play that starts the next song to pick up.
    pending_mix: Option<MixFrom>,
    /// The song an Automix handoff came from, shown until the next one is louder.
    mix_from: Option<MixFrom>,
    /// SponsorBlock segments for a video, and when one was last skipped.
    segments: Option<(String, Vec<crate::sponsorblock::Segment>)>,
    segment_skipped: f64,
    /// Background animation clock: advances only while music plays, so pausing
    /// freezes the motion instead of jumping when resumed.
    bg_time: f64,
    last_frame: f64,
    search_rect: Option<egui::Rect>,
    search_focused: bool,
    /// Give the search box its focus back (removing a past search takes it away).
    search_refocus: bool,
    /// A past search was removed during the current press: the rows below slide up
    /// under the held pointer, and must not go too.
    forget_held: bool,
    /// The past search being removed (its token) and when: it folds away first.
    forgetting: Option<(String, f64)>,
    /// Mouse-wheel distance still to be scrolled (smooth scrolling).
    wheel_pending: egui::Vec2,
    wheel_mods: egui::Modifiers,

    // now playing
    np_open: bool,
    np_tab: NpTab,
    queue_open: bool,
    fullscreen: bool,
    /// The mini player: the window shrunk to a strip.
    mini: mini::Mini,
    /// Every source's lyrics for the current song (by video ID).
    lyrics: Option<(String, LyricsSet)>,
    /// Romanization/translation for one source's lines: (video ID, source key, language, extras).
    lyrics_extras: Option<(String, String, String, crate::translate::Extras)>,
    /// The extras last asked for, so each is requested once.
    extras_asked: Option<(String, String, String)>,
    show_roman: bool,
    show_trans: bool,
    lyric_prefs: lyric_prefs::Prefs,
    lyric_view: karaoke::View,
    lyric_clock: lyric_prefs::Clock,
    /// Rotation of a "record" cover (radians); advances only while playing.
    record_angle: f64,
    /// Smoothed beat pulse & slow drift phase for LastWave-style Now Playing cover motion.
    cover_beat: f32,
    cover_phase: f64,

    // account / misc
    logged_in: bool,
    /// The Spotify transfer, running on the network runtime.
    transfer: Arc<crate::transfer::Transfer>,
    xfer: transfer::Setup,
    /// Listen together: the room we're in, if any.
    jam: jam::Session,
    signing_in: Arc<AtomicBool>,
    toast: Option<(String, f64)>,

    // updates
    updater: Option<crate::update::Updater>,
    /// When the last automatic update check ran (app time, s).
    update_checked: Option<f64>,
    update_announced: bool,
    /// Release notes dialog (update ready, or "See all notes").
    notes_dialog: Option<notes::NotesDialog>,
    /// Version whose "Updated to" card is showing, on the first launch after an update.
    whats_new: Option<String>,
    /// The user picked "Restart to update": install on exit, then relaunch.
    restart_for_update: bool,
    /// Settings › Network: the saved proxy setting (`proxy::active()` is this run's),
    /// the mode picked on the page, the custom address being typed, its error, and
    /// the last connection test (`Some(None)` while one runs).
    proxy_saved: crate::proxy::Setting,
    proxy_mode: crate::proxy::Setting,
    proxy_url: String,
    proxy_error: Option<String>,
    proxy_test: Arc<std::sync::Mutex<ProxyTest>>,
    /// Close and start again (the proxy changed).
    restart_app: bool,
    /// The media controls' cover as a local file (video id, `file://` path), fetched
    /// through the proxy: Windows would otherwise download the URL itself, directly.
    media_cover: Arc<std::sync::Mutex<Option<(String, String)>>>,

    // window
    /// Clicking × hides the window to the tray instead of quitting.
    close_to_tray: bool,
    /// Settings › Window: draw with wgpu (Vulkan) from the next start (renderer.rs).
    pub(super) wgpu_renderer: bool,
    /// The app icon (`appicon::ALL` id) shown on the window and in the tray.
    app_icon: &'static str,
    /// The tray icon, while the window is hidden.
    tray: Option<crate::tray::Tray>,
    /// Closing for real (Quit from the tray, restart to update): don't hide.
    exiting: bool,
    /// Minimized, or hidden in the tray: the window's geometry isn't worth saving.
    window_hidden: bool,
    /// eframe's saved window geometry ("window") from the last time it was visible.
    good_window: Option<String>,
    /// The sidebar is a narrow icon rail.
    sidebar_collapsed: bool,
    /// The sidebar playlists' order (by id), and the ones hidden from it.
    playlist_order: Vec<String>,
    hidden_playlists: HashSet<String>,
    /// The collection page whose inline search is open, and what's typed in it.
    coll_search: Option<(String, String)>,
    /// What's typed in the box above Settings; the page keeps only what it matches.
    settings_search: String,
    /// The keyboard shortcuts, with what the user changed over the defaults.
    keys: keys::Map,
    /// The shortcut row waiting for a key, if one is being recorded.
    keys_edit: Option<keys::Cmd>,
    /// Listen together: the relay to use; empty for the app's own.
    jam_server: String,
    /// This device's ids on the relay. They are derived from the data directory the first
    /// time and kept, so a reconnect joins as the same member rather than a stranger.
    jam_user: String,
    jam_device: String,
    /// Settings shows the Listen together section rather than its list of sections.
    jam_open: bool,
    actions: Vec<Action>,
    dialog: Option<Dialog>,
    share_pending: Option<String>,
    smoke: Option<String>,
}

/// Longest crossfade offered, in seconds.
pub(super) const CROSSFADE_MAX: u32 = 12;

/// Sleep timer mode: fade out gently over 8 s before pausing, or stop after the current song.
#[derive(Clone, Copy, PartialEq)]
pub(super) enum SleepTimer {
    At { end_at: f64, base_vol: Option<f32> },
    EndOfSong,
}

/// The song an Automix handoff came from. Its last stretch is still what you hear
/// while the next one eases in, so the player keeps showing it (with its art and
/// lyrics) until the next song is the louder of the two rather than switching at
/// the first beat of the blend.
pub(super) struct MixFrom {
    pub(super) track: Track,
    /// Its length and the handoff's length, in seconds.
    pub(super) total: f32,
    pub(super) mix: f32,
    /// The audio thread has taken the handoff: the position reads the next song's again.
    pub(super) started: bool,
    /// The player has handed the screen to the next song. The mix keeps running after
    /// that, with this song's tail under it, so the "Mixing" caption stays until its end.
    pub(super) released: bool,
}

impl App {
    pub fn new(
        backend: Backend,
        audio: AudioHandle,
        ch: Channels,
        media: Option<Media>,
        bg: Option<Background>,
        storage: Option<&dyn eframe::Storage>,
    ) -> Self {
        let get = |k: &str| storage.and_then(|s| s.get_string(k));
        // Dev hook: YTM_FONT=<font name> tries a font without saving it.
        theme::set_font_choice(&dev_var("YTM_FONT").map(str::to_owned).or_else(|| get("font")).unwrap_or_default());
        let discord_enabled = get("discord_enabled").is_none_or(|v| v == "1");
        let app_icon = crate::appicon::load(backend.data_dir());
        let wgpu_renderer = crate::renderer::load(backend.data_dir()) == crate::renderer::Renderer::Wgpu;
        // Updates reinstall the shortcuts with the classic icon: always put ours back,
        // and keep the Start menu link pointing at this exe.
        crate::appicon::sync_shortcuts(app_icon, backend.data_dir());
        crate::downloads::init(backend.data_dir(), &get("download_dir").unwrap_or_default());
        crate::lastfm::init(backend.data_dir());
        let logged_in = backend.is_logged_in();
        // Before any request: a song started at launch must see the hi-res source & audio quality.
        let hires_source = get("hires_source").unwrap_or_default();
        let hires_sources: Vec<String> = dedupe_hires(hires_source.lines().map(str::trim).filter(|l| !l.is_empty()));
        backend.set_hires_source(&hires_sources.join("\n"));
        let high_quality = get("high_quality").is_none_or(|v| v == "1");
        let audio_quality = match get("audio_quality") {
            Some(ref k) if !k.is_empty() => crate::backend::AudioQuality::from_key(k),
            _ if !hires_sources.is_empty() => crate::backend::AudioQuality::Lossless,
            _ if high_quality => crate::backend::AudioQuality::High,
            _ => crate::backend::AudioQuality::Normal,
        };
        let codec_pref = get("codec_pref").as_deref().map(crate::backend::CodecPref::from_key).unwrap_or_default();
        let song_cache_mb = get("song_cache_mb").and_then(|v| v.parse::<u32>().ok()).unwrap_or(0);
        backend.set_audio_quality(audio_quality);
        backend.set_codec_pref(codec_pref);
        backend.set_song_cache_mb(song_cache_mb);
        let prefer_atmos = get("prefer_atmos").is_some_and(|v| v == "1");
        backend.set_prefer_atmos(prefer_atmos);
        let show_nerd_stats = get("show_nerd_stats").is_some_and(|v| v == "1");
        let disable_direct_stream = get("disable_direct_stream").is_some_and(|v| v == "1");
        backend.set_disable_direct_stream(disable_direct_stream);
        backend.request(Req::Home(None));
        if logged_in {
            backend.request(Req::Library);
            backend.request(Req::Account);
            backend.warm_signed_in();
        }
        let transfer_handle = {
            let b = backend.clone();
            crate::transfer::Transfer::new(backend.data_dir(), Arc::new(move || b.wake()))
        };
        let discord_prefs = crate::discord::Prefs::load(&get);
        let discord = discord_enabled.then(crate::discord::Discord::spawn).flatten();
        if let Some(d) = &discord {
            d.set_prefs(discord_prefs.clone());
        }
        let recent_tracks: Vec<RecentEntry> = std::fs::read_to_string(backend.data_dir().join("recent.json"))
            .ok()
            .map(|s| parse_recent_json(&s))
            .unwrap_or_default();
        let raw_theme = std::env::var("YTM_THEME")
            .ok()
            .or_else(|| get("theme"))
            .filter(|id| crate::preset::all().iter().any(|p| p.id == *id))
            .unwrap_or_else(|| crate::preset::DEFAULT_ID.to_owned());
        let (theme_id, np_stage) = match get("np_stage") {
            Some(saved) => (raw_theme, theme::NowPlayingStage::from_key(&saved)),
            None if std::env::var_os("YTM_THEME").is_none() => match theme::migrate_stage_theme(&raw_theme) {
                Some(migrated) => (crate::preset::DEFAULT_ID.to_owned(), migrated),
                None => (raw_theme, theme::NowPlayingStage::Theme),
            },
            None => (raw_theme, theme::NowPlayingStage::Theme),
        };
        let mut app = Self {
            backend,
            audio,
            ch,
            media,
            discord,
            discord_enabled,
            discord_sent: None,
            discord_prefs,
            lastfm_user: crate::lastfm::user(),
            lastfm_busy: Default::default(),
            lastfm_result: Default::default(),
            scrobble: None,
            resume_at: None,
            resume_counts: false,
            listened_at: 0,
            queue_checked: None,
            was_focused: false,
            queue_source: None,
            play_pending: None,
            bg,
            page: Page::Home,
            back: Vec::new(),
            forward: Vec::new(),
            page_changed: 0.0,
            loading: false,
            load_failed: false,
            search_text: String::new(),
            search_synced: String::new(),
            recent_searches: get("recent_searches").and_then(|s| serde_json::from_str(&s).ok()).unwrap_or_default(),
            search_pending: false,
            suggestions: Default::default(),
            suggest_cache: VecDeque::new(),
            suggest_sel: None,
            suggest_round: 0,
            forgets_pending: 0,
            suggest_due: None,
            home: None,
            home_loading: true,
            explore: None,
            search: None,
            search_tab: SearchTab::All,
            search_podcasts: None,
            search_podcasts_loading: false,
            recent_tracks,
            recap_range: RecapRange::default(),
            recent_active_id: None,
            recent_accum_secs: 0.0,
            recent_last_tick: 0.0,
            suppress_autoplay: false,
            lists: Lists::default(),
            artist: None,
            library: None,
            library_requested: std::time::Instant::now(),
            history: None,
            uploads: None,
            picked_uploads: Default::default(),
            liked: HashSet::new(),
            unliking: HashMap::new(),
            selection: Selection::default(),
            account_name: None,
            account_avatar: None,
            channels: None,
            channels_asked: None,
            switching_to: None,
            sidebar_cache: None,
            queue: {
                let mut q = Queue::new(match get("repeat").as_deref() {
                    Some("all") => Repeat::All,
                    Some("one") => Repeat::One,
                    _ => Repeat::Off,
                });
                q.shuffle = get("shuffle").is_some_and(|v| v == "1");
                q
            },
            generation: 0,
            buffering: false,
            skip_streak: 0,
            recoveries: 0,
            autoplay: get("autoplay").is_none_or(|v| v == "1"),
            normalize: get("normalize").is_none_or(|v| v == "1"),
            log_volume: get("log_volume").is_none_or(|v| v == "1"),
            high_quality,
            audio_quality,
            codec_pref,
            song_cache_mb,
            play_songs: get("play_songs").is_none_or(|v| v == "1"),
            playing_as: None,
            output_device: get("output_device").filter(|d| !d.is_empty()).map(|id| (id, get("output_device_name").unwrap_or_default())),
            output_devices: Vec::new(),
            updater: None,
            close_to_tray: get("close_to_tray").is_some_and(|v| v == "1"),
            wgpu_renderer,
            app_icon,
            tray: None,
            exiting: false,
            window_hidden: false,
            good_window: get("window"),
            sidebar_collapsed: get("sidebar_collapsed").is_some_and(|v| v == "1"),
            playlist_order: get("playlist_order").map(|v| v.lines().filter(|l| !l.is_empty()).map(str::to_owned).collect()).unwrap_or_default(),
            hidden_playlists: get("hidden_playlists").map(|v| v.lines().filter(|l| !l.is_empty()).map(str::to_owned).collect()).unwrap_or_default(),
            coll_search: None,
            settings_search: String::new(),
            keys: keys::Map::default(),
            keys_edit: None,
            jam_server: String::new(),
            jam_user: String::new(),
            jam_device: String::new(),
            jam_open: false,
            update_checked: None,
            update_announced: false,
            notes_dialog: None,
            // First launch of a newer version than last time: show what changed.
            // YTM_WHATS_NEW=1 shows the card for this version regardless.
            whats_new: {
                let current = crate::update::current_version();
                let last = get("last_version");
                (std::env::var_os("YTM_WHATS_NEW").is_some() || last.is_some_and(|v| crate::update::newer(&current, &v))).then_some(current)
            },
            restart_for_update: false,
            proxy_saved: crate::proxy::active().clone(),
            proxy_mode: crate::proxy::active().clone(),
            proxy_url: match crate::proxy::active() {
                crate::proxy::Setting::Custom(u) => u.clone(),
                _ => String::new(),
            },
            proxy_error: None,
            proxy_test: Default::default(),
            restart_app: false,
            media_cover: Default::default(),
            radio_pending: false,
            seek_drag: None,
            art_key: None,
            apple_artists: Default::default(),
            apple_covers: Default::default(),
            apple_missed: Default::default(),
            apple_motion: Default::default(),
            apple_waiting: Default::default(),
            signature_api: get("signature_api").unwrap_or_default(),
            signature_tex: Default::default(),
            signature_images: Default::default(),
            signature_missed: Default::default(),
            signature_waiting: Default::default(),
            hires_sources,
            hires_adding: false,
            hires_draft: String::new(),
            hires_focus: false,
            hires_checks: Default::default(),
            hires_checking: Default::default(),
            prefer_atmos,
            audio_info: None,
            show_nerd_stats,
            stream_stats: None,
            upgrading_quality: false,
            upgrade_asked: false,
            disable_direct_stream,
            art_changed: -10.0,
            accent: theme::SOLACE_ACCENT,
            theme_id,
            np_stage,
            accent_mode: get("accent_mode").filter(|s| !s.is_empty()).unwrap_or_else(|| "song".to_owned()),
            lyric_accent: theme::LyricAccent::from_key(&get("lyric_accent").unwrap_or_default()),
            low_spec: get("low_spec").is_some_and(|v| v == "1"),
            pause_on_disconnect: get("pause_on_disconnect").is_none_or(|v| v == "1"),
            sleep_timer: None,
            sleep_custom_input: String::new(),
            startup_enabled: crate::startup::read_state().0,
            startup_minimized: crate::startup::read_state().1,
            start_minimized_pending: crate::startup::launched_minimized(),
            cache_bytes: Default::default(),
            cache_checked: false,
            backup_result: Default::default(),
            chrome_applied: None,
            // Dev hook: YTM_APPEARANCE=light|dark|system tries a mode without saving it.
            appearance: theme::Appearance::from_key(&dev_var("YTM_APPEARANCE").map(str::to_owned).or_else(|| get("appearance")).unwrap_or_default()),
            anim_bg: get("anim_bg").is_none_or(|v| v == "1"),
            reactive_bg: get("reactive_bg").is_none_or(|v| v == "1"),
            beat_cover: get("beat_cover").is_none_or(|v| v == "1"),
            animated_artwork: get("animated_artwork").is_some_and(|v| v == "1"),
            sponsorblock: get("sponsorblock").is_some_and(|v| v == "1"),
            crossfade: get("crossfade").is_some_and(|v| v == "1"),
            automix: get("automix").is_some_and(|v| v == "1"),
            handoff: false,
            pending_mix: None,
            mix_from: None,
            crossfade_secs: get("crossfade_secs").and_then(|v| v.parse().ok()).unwrap_or(5).clamp(1, CROSSFADE_MAX),
            segments: None,
            segment_skipped: f64::NEG_INFINITY,
            bg_time: 0.0,
            last_frame: 0.0,
            search_rect: None,
            search_focused: false,
            search_refocus: false,
            forget_held: false,
            forgetting: None,
            wheel_pending: egui::Vec2::ZERO,
            wheel_mods: egui::Modifiers::NONE,
            np_open: false,
            np_tab: if get("np_art").is_some_and(|v| v == "1") { NpTab::Art } else { NpTab::Lyrics },
            queue_open: false,
            fullscreen: false,
            mini: mini::Mini::load(get),
            lyrics: None,
            lyrics_extras: None,
            extras_asked: None,
            show_roman: get("show_roman").is_none_or(|v| v == "1"),
            show_trans: get("show_trans").is_none_or(|v| v == "1"),
            lyric_prefs: lyric_prefs::Prefs::load(&get),
            lyric_view: Default::default(),
            lyric_clock: Default::default(),
            record_angle: 0.0,
            cover_beat: 0.0,
            cover_phase: 0.0,
            logged_in,
            signing_in: Default::default(),
            transfer: transfer_handle,
            xfer: Default::default(),
            jam: Default::default(),
            toast: None,
            actions: Vec::new(),
            dialog: None,
            share_pending: None,
            smoke: None,
        };
        app.request_liked(false);
        // Dev hooks: YTM_SMOKE="query" searches and plays the first song ("id:<videoId>[,<videoId>…]"
        // plays that video); YTM_SEARCH
        // only searches; YTM_PAGE opens a page; YTM_NOWPLAYING opens the overlay.
        if let Some(s) = get(SESSION_KEY).filter(|_| std::env::var_os("YTM_SMOKE").is_none()) {
            app.restore_session(&s);
        }
        let smoke = std::env::var("YTM_SMOKE").ok().filter(|q| !q.is_empty());
        if let Some(ids) = smoke.as_deref().and_then(|q| q.strip_prefix("id:")) {
            // "id:a,b,c" queues several.
            let track = |id: &str| Track { id: id.to_owned(), title: id.to_owned(), artists: vec![], album: None, duration: None, thumbs: vec![], track_nr: None, plays: None, music_video: false };
            app.play_list(ids.split(',').map(track).collect(), 0);
        } else if let Some(q) = smoke {
            app.go(Page::Search(q.clone()));
            app.smoke = Some(q);
        } else if let Some(q) = std::env::var("YTM_SEARCH").ok().filter(|q| !q.is_empty()) {
            app.go(Page::Search(q));
        }
        match std::env::var("YTM_PAGE").as_deref() {
            Ok("home") => app.go(Page::Home),
            Ok("recent") => app.go(Page::RecentlyPlayed),
            Ok("recap") => app.go(Page::Recap),
            Ok("new") | Ok("explore") => app.go(Page::New),
            Ok("library") => app.go(Page::Library(LibTab::Playlists)),
            Ok("uploads") => app.go(Page::Library(LibTab::Uploads)),
            Ok("liked") => app.go(Page::Library(LibTab::Songs)),
            Ok("history") => app.go(Page::Library(LibTab::History)),
            Ok("settings") => app.go(Page::Settings),
            Ok("transfer") => app.go(Page::Transfer),
            Ok("jam") => app.go(Page::Settings),
            Ok(p) if p.starts_with("album:") => app.go(Page::Album(p[6..].to_owned())),
            Ok(p) if p.starts_with("artist:") => app.go(Page::Artist(p[7..].to_owned())),
            Ok(p) if p.starts_with("playlist:") => app.go(Page::Playlist(p[9..].to_owned())),
            _ => {}
        }
        // YTM_UPLOAD=<file> uploads that file as if it had been picked.
        if let Some(f) = std::env::var_os("YTM_UPLOAD") {
            *app.picked_uploads.lock().unwrap() = Some(vec![f.into()]);
        }
        // Dev hook: YTM_PROXY_INPUT=<address> opens Settings › Network on Custom with it typed in.
        if let Some(v) = dev_var("YTM_PROXY_INPUT") {
            app.proxy_mode = crate::proxy::Setting::Custom(String::new());
            app.proxy_url = v.to_owned();
        }
        if std::env::var("YTM_NOWPLAYING").is_ok() {
            app.np_open = true;
        }
        app.jam.name = get("jam_name").unwrap_or_default();
        app.jam_server = get("jam_server").unwrap_or_default();
        app.jam_user = get("jam_user").unwrap_or_default();
        app.jam_device = get("jam_device").unwrap_or_default();
        app.keys = keys::Map::load(get("shortcuts"));
        // Last launch's name, picture and playlists, so they show at once; the account
        // menu and the library replace them when they arrive.
        if app.logged_in
            && let Some(c) = get("account_cache").and_then(|j| serde_json::from_str::<AccountCache>(&j).ok())
        {
            app.account_name = c.name;
            app.account_avatar = c.avatar;
            app.sidebar_cache = Some(c.playlists).filter(|p| !p.is_empty());
        }
        // Dev hook: YTM_QUEUE opens the queue drawer.
        if std::env::var_os("YTM_QUEUE").is_some() {
            app.queue_open = true;
        }
        jam::dev_hooks(&mut app);
        theme::set_low_spec(app.low_spec);
        app.audio.set_normalize(app.normalize);
        app.audio.set_pause_on_disconnect(app.pause_on_disconnect);
        app.set_crossfade();
        app
    }

    // ---------------------------------------------------------------- navigation

    fn go(&mut self, page: Page) {
        self.np_open = false;
        if page == self.page {
            // Clicking the page you're on refreshes it.
            self.refresh();
            return;
        }
        // Leaving a page deloads its motion clips: no decoder keeps running unseen.
        self.apple_motion.clear();
        let prev = std::mem::replace(&mut self.page, page);
        self.back.push(prev);
        self.forward.clear();
        self.page_loaded();
    }

    fn nav_back(&mut self) {
        if self.np_open {
            self.np_open = false;
        } else if let Some(p) = self.back.pop() {
            self.apple_motion.clear();
            self.forward.push(std::mem::replace(&mut self.page, p));
            self.page_loaded();
        }
    }

    fn nav_forward(&mut self) {
        if let Some(p) = self.forward.pop() {
            self.apple_motion.clear();
            self.back.push(std::mem::replace(&mut self.page, p));
            self.page_loaded();
        }
    }

    /// Reload the current page's data in place: no page transition, the page stays as
    /// it is until the new data arrives.
    fn refresh(&mut self) {
        let changed = self.page_changed;
        self.page_loaded();
        self.page_changed = changed;
    }

    /// Start the page transition and (re)load the page's data. Every page refreshes on
    /// each visit (things change outside the app: likes, other devices, new releases),
    /// showing the cached copy meanwhile.
    fn page_loaded(&mut self) {
        self.page_changed = -1.0; // stamped with the frame time on the next pass
        // Any section opened inside Settings is left behind with the page.
        self.jam_open = false;
        // The search box holds the query of the search page you're on, and is empty elsewhere.
        self.search_synced = match &self.page {
            Page::Search(q) => q.clone(),
            _ => String::new(),
        };
        self.search_text = self.search_synced.clone();
        self.suggestions = Default::default();
        self.suggest_sel = None;
        // Choosing a transfer match lasts while searching; any other page ends it.
        if !matches!(self.page, Page::Search(_)) {
            self.xfer.picking = None;
        }
        if let Some(id) = self.page_list().map(str::to_owned) {
            self.lists.move_to_front(&id);
        }
        let req = match &self.page.clone() {
            Page::Home if !self.home_loading => {
                self.home_loading = true;
                Some(Req::Home(None))
            }
            Page::New => Some(Req::Explore(self.preferred_artist_ids())),
            // The empty search is the page's landing state: nothing to ask for.
            Page::Search(q) if !q.trim().is_empty() && self.search.as_ref().is_none_or(|s| &s.query != q) => Some(Req::Search(q.clone())),
            Page::Album(id) | Page::Playlist(id) => {
                self.visit_list(id, matches!(self.page, Page::Album(_)));
                None
            }
            Page::Artist(id) => Some(Req::Artist(id.clone())),
            Page::Library(LibTab::History) if self.logged_in => Some(Req::History),
            Page::Library(LibTab::Recap) => None,
            Page::Library(LibTab::Uploads) if self.logged_in => Some(Req::Uploads),
            Page::Library(LibTab::Songs) => {
                if self.logged_in {
                    self.visit_list(LIKED_MUSIC, false);
                }
                None
            }
            Page::Library(_) if self.logged_in => Some(Req::Library),
            _ => None,
        };
        // The spinner is only for a page with nothing to show yet.
        let cached = match &self.page {
            Page::Home => self.home.is_some(),
            Page::New => self.explore.is_some(),
            Page::Album(id) | Page::Playlist(id) => self.opened(id).is_some(),
            Page::Artist(id) => self.artist.as_ref().is_some_and(|a| &a.id == id),
            Page::Library(LibTab::History) => self.history.is_some(),
            Page::Library(LibTab::Recap) => true,
            Page::Library(LibTab::Uploads) => self.uploads.is_some(),
            Page::Library(LibTab::Songs) => self.opened(LIKED_MUSIC).is_some(),
            Page::Library(_) => self.library.is_some(),
            _ => false,
        };
        let coming = self.page_list().is_some_and(|id| self.lists.loading(id));
        self.loading = (req.is_some() || coming) && !cached;
        self.load_failed = false;
        match req {
            Some(Req::Library) => self.request_library(),
            Some(r) => self.backend.request(r),
            None => {}
        }
    }

    /// The album or playlist the page shows (the Library's liked songs are Liked Music).
    fn page_list(&self) -> Option<&str> {
        match &self.page {
            Page::Album(id) | Page::Playlist(id) => Some(id),
            Page::Library(LibTab::Songs) => Some(LIKED_MUSIC),
            _ => None,
        }
    }

    /// Ask Apple, once, for the motion sleeve of a release: `title` names the song whose
    /// sleeve is wanted, `None` asks for the release `album` itself.
    fn apple_cover(&mut self, album: &str, artist: &str, title: Option<&str>) {
        if self.low_spec || !self.animated_artwork || album.is_empty() || artist.is_empty() {
            return;
        }
        let key = apple_key(album, artist, title);
        if self.apple_covers.contains_key(&key) {
            return;
        }
        if self.apple_missed.get(&key).is_some_and(|t| t.elapsed() < std::time::Duration::from_secs(300)) {
            return;
        }
        if !self.apple_waiting.insert(key.clone()) {
            return;
        }
        self.backend.request(Req::AppleCover {
            key,
            album: album.to_owned(),
            artist: artist.to_owned(),
            title: title.map(str::to_owned),
        });
    }

    /// The newest frame of that sleeve, started the first time it's seen.
    /// `None` until Apple has answered (or if it has no clip for the release).
    fn apple_sprite(&mut self, ctx: &egui::Context, album: &str, artist: &str, title: Option<&str>, max_width: u32) -> Option<widgets::MotionSprite> {
        if self.low_spec || !self.animated_artwork {
            return None;
        }
        let key = apple_key(album, artist, title);
        let url = self.apple_covers.get(&key)?.clone()?;
        self.motion_sprite(ctx, &url, max_width)
    }

    /// Put the motion sleeves down: decoders stopped, their frames and textures released.
    /// What a song costs while it plays is worth handing back once it has ended, or as
    /// soon as the setting says the art shouldn't move.
    fn deload_motion(&mut self) {
        self.apple_motion.clear();
    }

    /// The artist's handwritten signature, from the service in Settings: asked for once
    /// per name, uploaded the frame it arrives. `None` while it's on its way or when
    /// the service has none for them.
    fn signature_texture(&mut self, ctx: &egui::Context, name: &str) -> Option<egui::TextureHandle> {
        let endpoint = crate::artist_signature::endpoint(&self.signature_api);
        let name = crate::artist_signature::canonical(name);
        let canon = crate::artist_signature::key(&name);
        if endpoint.is_empty() || canon.is_empty() {
            return None;
        }
        // The link is part of the key: an answer from a service the field no longer
        // holds is not this artist's signature.
        let key = format!("{endpoint}\u{1}{canon}");
        if let Some(tex) = self.signature_tex.get(&key) {
            return Some(tex.clone());
        }
        if let Some((w, h, rgba)) = self.signature_images.remove(&key) {
            let image = egui::ColorImage::from_rgba_unmultiplied([w, h], &rgba);
            let tex = ctx.load_texture("artist-signature", image, egui::TextureOptions::LINEAR);
            // A few artists' marks at most: the header never shows two at once.
            if self.signature_tex.len() >= 8 {
                self.signature_tex.clear();
            }
            self.signature_tex.insert(key, tex.clone());
            return Some(tex);
        }
        if self.signature_missed.get(&key).is_some_and(|t| t.elapsed() < std::time::Duration::from_secs(60)) {
            return None;
        }
        if self.signature_waiting.insert(key.clone()) {
            self.backend.request(Req::ArtistSignature { key, endpoint, name });
        }
        None
    }

    /// A new link is a different service: what was read from the old one is no longer
    /// evidence.
    pub(super) fn signature_reset(&mut self) {
        self.signature_tex.clear();
        self.signature_images.clear();
        self.signature_missed.clear();
        self.signature_waiting.clear();
    }

    /// What a pasted hi-res link actually serves, asked once and then remembered. `None`
    /// while the test runs. The link is the key, so a retyped link is tested afresh.
    pub(super) fn hires_check(&mut self, link: &str) -> Option<&Result<String, String>> {
        if let Some(verdict) = self.hires_checks.get(link) {
            return Some(verdict);
        }
        if !self.hires_checking.contains(link) {
            self.hires_checking.insert(link.to_owned());
            self.backend.request(Req::CheckHiResSource { key: link.to_owned(), link: link.to_owned() });
        }
        None
    }

    /// The newest frame of a motion clip, started the first time it's seen. The decoders
    /// on screen are capped so old pages don't leave threads behind.
    fn motion_sprite(&mut self, ctx: &egui::Context, url: &str, max_width: u32) -> Option<widgets::MotionSprite> {
        // Never decode wider than the player's sleeve needs; frames and textures are
        // sized by this, so it bounds the whole feature's memory.
        let max_width = max_width.clamp(64, 640);
        // A tile that scrolled away stops being asked for; its decoder goes soon after.
        self.apple_motion.retain(|_, v| v.last_used.elapsed() < Duration::from_secs(6));
        // One decoder per clip, keyed by its address: the songs of an album share its
        // sleeve, and a view that restarted for each of them would never show a frame.
        // The strip and the player ask for different sizes, and replacing it per caller
        // would restart the clip every frame: a bigger view takes over only when it
        // needs a wider decode.
        let key = url.to_owned();
        let stale = self.apple_motion.get(&key).map_or(true, |v| v.width < max_width);
        if stale {
            // At the cap, the least recently used view makes way for the new one.
            if self.apple_motion.len() >= MOTION_VIEWS
                && let Some(oldest) = self.apple_motion.iter().min_by_key(|(_, v)| v.last_used).map(|(k, _)| k.clone())
            {
                self.apple_motion.remove(&oldest);
            }
            self.apple_motion.insert(key.clone(), MotionView::new(crate::motion::play(ctx, url, max_width), max_width));
        }
        let view = self.apple_motion.get_mut(&key)?;
        view.last_used = std::time::Instant::now();
        let tex = view.texture(ctx)?;
        Some(widgets::MotionSprite { id: tex.id(), size: tex.size_vec2() })
    }

    fn accent_color(&self) -> Color32 {
        let c = match self.accent_mode.as_str() {
            "song" => self.accent,
            "system" => theme::system_accent().unwrap_or(self.accent),
            "theme" | "" => self.look().accent(self.accent),
            hex => crate::preset::hex(hex).unwrap_or_else(|| self.look().accent(self.accent)),
        };
        if theme::light() {
            // A pale cover colour would barely show on light pages: deepen it.
            let luma = 0.299 * c.r() as f32 + 0.587 * c.g() as f32 + 0.114 * c.b() as f32;
            if luma > 150.0 {
                return theme::lerp_color(c, Color32::BLACK, ((luma - 150.0) / 105.0 * 0.45).min(0.45));
            }
        }
        c
    }

    pub(super) fn set_sleep_timer(&mut self, timer: Option<SleepTimer>) {
        if let Some(SleepTimer::At { base_vol: Some(v), .. }) = self.sleep_timer {
            self.audio.set_volume(v);
        }
        self.sleep_timer = timer;
    }

    /// Set a manual sleep timer in minutes (clamped to 1..=720).
    pub(super) fn set_custom_sleep_timer(&mut self, now: f64, mins: u32) {
        let mins = mins.clamp(1, 720);
        self.set_sleep_timer(Some(SleepTimer::At { end_at: now + f64::from(mins) * 60.0, base_vol: None }));
        self.toast(format!("Sleep timer: {mins} minute{}", if mins == 1 { "" } else { "s" }));
    }

    /// Extend an active countdown sleep timer by `add_mins` without resetting it.
    pub(super) fn extend_sleep_timer(&mut self, now: f64, add_mins: u32) {
        let add = f64::from(add_mins.clamp(1, 720)) * 60.0;
        let next_end = match self.sleep_timer {
            Some(SleepTimer::At { end_at, .. }) => end_at.max(now) + add,
            _ => now + add,
        };
        // Restores base_vol automatically if currently mid-fade.
        self.set_sleep_timer(Some(SleepTimer::At { end_at: next_end, base_vol: None }));
        self.toast(format!("Sleep timer: +{add_mins} min"));
    }

    pub(super) fn sleep_timer_label(&self, now: f64) -> String {
        match self.sleep_timer {
            None => "Off".to_owned(),
            Some(SleepTimer::EndOfSong) => "End of song".to_owned(),
            Some(SleepTimer::At { end_at, .. }) => {
                let rem = (end_at - now).max(0.0).ceil() as u32;
                let mins = rem / 60;
                let secs = rem % 60;
                if mins >= 1 {
                    format!("{mins}:{secs:02} left")
                } else {
                    format!("{secs}s left")
                }
            }
        }
    }

    fn tick_sleep_timer(&mut self, ctx: &egui::Context, now: f64) {
        const FADE_SECS: f64 = 8.0;
        let Some(SleepTimer::At { end_at, mut base_vol }) = self.sleep_timer else {
            return;
        };
        let rem = end_at - now;
        if rem <= 0.0 {
            self.sleep_timer = None;
            if self.playing() {
                self.audio.send(AudioCmd::Pause);
            }
            if let Some(v) = base_vol {
                self.audio.set_volume(v);
            }
            self.toast("Sleep timer finished");
            return;
        }
        if rem <= FADE_SECS && self.playing() {
            let base = *base_vol.get_or_insert_with(|| self.audio.volume());
            let gain = (rem / FADE_SECS).clamp(0.0, 1.0) as f32;
            self.audio.set_volume(base * gain);
            self.sleep_timer = Some(SleepTimer::At { end_at, base_vol });
            ctx.request_repaint_after(Duration::from_millis(50));
        } else {
            ctx.request_repaint_after(Duration::from_secs(1));
        }
    }

    /// Solace stays consistently dark across all themes so album art and frosted glass
    /// always keep crisp contrast without harsh glare.
    fn light_pages(&self, _ctx: &egui::Context) -> bool {
        false
    }

    fn save_recent(&self) {
        let path = self.backend.data_dir().join("recent.json");
        if let Ok(json) = serde_json::to_string(&self.recent_tracks) {
            std::thread::spawn(move || {
                let _ = std::fs::write(path, json);
            });
        }
    }

    fn flush_recent_time(&mut self) {
        let secs = self.recent_accum_secs.floor() as u64;
        if secs == 0 {
            return;
        }
        self.recent_accum_secs -= secs as f64;
        let Some(id) = self.recent_active_id.as_deref() else { return };
        let now_secs = now_unix_secs();
        let offset = crate::ytmapi::utc_offset_minutes();
        let today = local_day_number(now_secs, offset);
        if let Some(entry) = self.recent_tracks.iter_mut().find(|e| {
            e.track.id == id && (e.played_at == 0 || local_day_number(e.played_at, offset) == today)
        }) {
            entry.listened_secs = entry.listened_secs.saturating_add(secs);
            self.save_recent();
        }
    }

    fn tick_recent_time(&mut self, now: f64) {
        let dt = if self.recent_last_tick > 0.0 {
            (now - self.recent_last_tick).clamp(0.0, 1.0)
        } else {
            0.0
        };
        self.recent_last_tick = now;
        if self.playing() && !self.suppress_autoplay && self.recent_active_id.is_some() {
            self.recent_accum_secs += dt;
            if self.recent_accum_secs >= 10.0 {
                self.flush_recent_time();
            }
        }
    }

    /// Record a played music track into local Recently Played (`recent.json`, max 5,000 entries).
    /// Keeps all distinct calendar days (so `Today` is never capped at 100) and tracks per-day
    /// play counts + listening duration for Recap.
    pub(super) fn record_recent(&mut self, track: &Track) {
        if self.suppress_autoplay || track.id.is_empty() {
            return;
        }
        self.flush_recent_time();
        let now_secs = now_unix_secs();
        let offset = crate::ytmapi::utc_offset_minutes();
        let today = local_day_number(now_secs, offset);
        let mut plays = 1u32;
        let mut listened_secs = 0u64;
        if let Some(idx) = self.recent_tracks.iter().position(|e| {
            e.track.id == track.id && (e.played_at == 0 || local_day_number(e.played_at, offset) == today)
        }) {
            let prev = self.recent_tracks.remove(idx);
            plays = if prev.played_at == 0 || now_secs.saturating_sub(prev.played_at) >= 15 {
                prev.plays.saturating_add(1)
            } else {
                prev.plays.max(1)
            };
            listened_secs = prev.listened_secs;
        }
        self.recent_tracks.insert(
            0,
            RecentEntry { track: track.clone(), played_at: now_secs, plays, listened_secs },
        );
        self.recent_tracks.truncate(RECENT_MAX);
        self.recent_active_id = Some(track.id.clone());
        self.recent_accum_secs = 0.0;
        self.save_recent();
    }

    /// Clear local Recently Played history.
    pub(super) fn clear_recent(&mut self) {
        self.recent_tracks.clear();
        self.recent_active_id = None;
        self.recent_accum_secs = 0.0;
        let path = self.backend.data_dir().join("recent.json");
        std::thread::spawn(move || {
            let _ = std::fs::remove_file(path);
        });
        self.toast("Cleared recently played");
    }

    /// The active theme preset. Synced once per frame (`sync_look`), so this is a plain
    /// index, not a search.
    fn look(&self) -> &'static crate::preset::Preset {
        crate::preset::active()
    }

    fn np_bg(&self) -> &'static crate::preset::Background {
        match self.np_stage.bg_preset_id() {
            Some(id) => &crate::preset::get(id).background,
            None => &self.look().background,
        }
    }

    fn np_solid(&self) -> Color32 {
        match self.np_stage.bg_preset_id() {
            Some(id) => crate::preset::get(id).solid(),
            None => self.look().solid(),
        }
    }

    fn np_cover(&self) -> &'static crate::preset::CoverStyle {
        match self.np_stage.cover_preset_id() {
            Some(id) => &crate::preset::get(id).cover,
            None => &self.look().cover,
        }
    }

    fn np_lyrics(&self) -> &'static crate::preset::LyricStyle {
        match self.np_stage.lyrics_preset_id() {
            Some(id) => &crate::preset::get(id).lyrics,
            None => &self.look().lyrics,
        }
    }

    fn sync_look(&self) {
        let id = self.theme_id.as_str();
        if crate::preset::active().id != id {
            crate::preset::set_active(id);
        }
    }

    /// Height of the bottom player area: the capsule's 56 points plus the margin it
    /// floats on.
    fn bar_height(&self) -> f32 {
        86.0
    }

    fn toast(&mut self, msg: impl Into<String>) {
        self.toast = Some((msg.into(), -1.0));
    }


}



impl eframe::App for App {
    fn clear_color(&self, _visuals: &egui::Visuals) -> [f32; 4] {
        if self.mini.frosted_active() {
            return [0.0, 0.0, 0.0, 0.0];
        }
        let c = shell::base_color(self);
        [c.r() as f32 / 255.0, c.g() as f32 / 255.0, c.b() as f32 / 255.0, 1.0]
    }

    fn logic(&mut self, ctx: &egui::Context, _frame: &mut eframe::Frame) {
        dev_pace();
        self.lyric_view.release_hidden(ctx.cumulative_pass_nr());
        let now = ctx.input(|i| i.time);
        self.sync_look();
        self.pump(now);
        self.tick_recent_time(now);
        self.skip_segments(ctx, now);
        // System media controls and taskbar buttons follow the player however it changed.
        let playing = self.playing() || self.buffering;
        if let Some(m) = &mut self.media {
            m.set_playing(playing);
        }
        self.request_lyric_extras();
        // Upload: files from the picker, or dropped onto the window.
        let mut files = self.picked_uploads.lock().unwrap().take().unwrap_or_default();
        files.extend(ctx.input(|i| i.raw.dropped_files.iter().map(|f| f.path().to_owned()).filter(|p| !p.as_os_str().is_empty()).collect::<Vec<_>>()));
        if !files.is_empty() {
            self.upload_files(files);
        }
        transfer::poll(self, ctx, now);
        if crate::deeplink::take_show() {
            self.show_window(ctx);
        }
        for link in crate::deeplink::take() {
            self.show_window(ctx);
            jam::open_link(self, link.code, link.server);
        }
        for a in std::mem::take(&mut self.actions) {
            self.apply(a);
        }
        jam::tick(self, ctx);
        jam::dev_script(self, ctx, now);
        if self.page_changed < 0.0 {
            self.page_changed = now;
        }
        // Dev hook: YTM_NP_TOGGLE_AT=<secs>[,<secs>…] clicks the Lyrics chip at those times.
        if let Some(v) = dev_var("YTM_NP_TOGGLE_AT") {
            let times: Vec<f64> = v.split(',').filter_map(|t| t.parse().ok()).collect();
            let id = egui::Id::unique("dev-np-toggles");
            let done: usize = ctx.data(|d| d.get_temp(id)).unwrap_or(0);
            if let Some(&t) = times.get(done) {
                if now >= t {
                    ctx.data_mut(|d| d.insert_temp(id, done + 1));
                    self.np_tab = if self.np_tab == NpTab::Lyrics { NpTab::Art } else { NpTab::Lyrics };
                } else {
                    ctx.request_repaint_after(Duration::from_secs_f64(t - now));
                }
            }
        }
        fit_window_to_monitor(ctx);
        // Dev hook: YTM_MINI=<secs>[,<secs>…] switches between the mini player and the
        // full window at those times (YTM_MINI=1: the mini player after a second).
        if let Some(v) = dev_var("YTM_MINI") {
            let times: Vec<f64> = v.split(',').filter_map(|t| t.parse().ok()).collect();
            let id = egui::Id::unique("dev-mini");
            let done: usize = ctx.data(|d| d.get_temp(id)).unwrap_or(0);
            if let Some(&t) = times.get(done) {
                if now >= t {
                    ctx.data_mut(|d| d.insert_temp(id, done + 1));
                    self.mini.request(done.is_multiple_of(2));
                } else {
                    ctx.request_repaint_after(Duration::from_secs_f64((t - now).min(0.2)));
                }
            }
        }
        if let Some(on) = self.mini.take_request() {
            self.set_mini(ctx, on, now);
        }
        self.mini.tick(ctx, now);
        self.tray_window(ctx);
        self.window_hidden = self.tray.is_some() || ctx.input(|i| i.viewport().minimized == Some(true));
        self.sync_discord();
        self.sync_lastfm();
        self.sync_server_queue(ctx, now);
        self.tick_updates(ctx, now);
        self.tick_sleep_timer(ctx, now);
        self.poll_backup();
        let np = widgets::NowPlaying {
            song: self.current_id().map(str::to_owned),
            source: self.queue_source.clone(),
            playing: self.playing() || self.buffering,
        };
        ctx.data_mut(|d| d.insert_temp(widgets::NowPlaying::id(), np));
        if let Some((_, t)) = &mut self.toast {
            if *t < 0.0 {
                *t = now;
            } else if now - *t > 4.5 {
                self.toast = None;
            }
        }
        // Frame pacing: idle costs nothing. The background drifts slowly, so ~15 fps
        // reads as smooth on pages; the now-playing view runs at 30 fps (25 on a page
        // showing the playing row's bars), and the synced
        // lyrics ask for every frame while they animate (the karaoke sweep must be
        // smooth). Each egui frame re-lays-out the UI, so frame rate is the main CPU cost.
        let playing = self.playing();
        let focused = ctx.input(|i| i.focused);
        if self.window_hidden {
            // In the tray or minimized: nothing to draw, only the player bookkeeping.
            if playing || self.buffering {
                ctx.request_repaint_after(Duration::from_millis(250));
            }
        } else if !focused && !self.mini.showing() {
            // Behind other windows: throttle background animations and 60 fps equalizer
            // so CPU/iGPU stay cool while multitasking or gaming.
            if playing || self.buffering {
                ctx.request_repaint_after(Duration::from_millis(if self.low_spec { 400 } else { 200 }));
            }
        } else if self.np_open && playing && !self.mini.busy() {
            ctx.request_repaint_after(Duration::from_millis(33));
        } else if playing && self.mini.showing() && self.mini.lyrics {
            // The band's line lights word by word; keep smooth even in low-spec mode.
            ctx.request_repaint_after(Duration::from_millis(33));
        } else if playing && widgets::equalizer_shown(ctx) {
            // The playing row's bars need a steady rate to read as smooth (lighter in low-spec).
            ctx.request_repaint_after(Duration::from_millis(if self.low_spec { 50 } else { 16 }));
        } else if playing && !self.low_spec && self.anim_bg && shell::pages_bg_moves(self.look()) {
            ctx.request_repaint_after(Duration::from_millis(66));
        } else if playing || self.buffering {
            ctx.request_repaint_after(Duration::from_millis(250));
        }
    }

    fn ui(&mut self, ui: &mut Ui, _frame: &mut eframe::Frame) {
        let ctx = ui.ctx().clone();
        // In the tray or minimized: skip full egui layout, cover painting, and shaders.
        if self.window_hidden && std::env::var_os("YTM_BACKGROUND").is_none() {
            if let Some(url) = self.share_pending.take() {
                ctx.copy_text(url);
            }
            return;
        }
        self.shortcuts(&ctx);
        let now = ctx.input(|i| i.time);
        let screen = ctx.content_rect();

        self.sync_look();
        let look = self.look();
        // Now playing is dark; once it's most of the way up, so is the player bar under it.
        let np = theme::anim_bool(&ctx, "np-open", self.np_open && self.current().is_some(), 0.42);
        let light = self.light_pages(&ctx) && np < 0.5 && !self.fullscreen;
        theme::set_mode(&ctx, light);
        if self.chrome_applied.as_deref() != Some(look.id.as_str()) {
            if self.chrome_applied.is_none() {
                ctx.add_texture_loader(Arc::new(crate::images::Textures::default()));
            }
            theme::apply_chrome(&ctx, look);
            self.chrome_applied = Some(look.id.clone());
        }
        let accent = self.accent_color();
        ctx.data_mut(|d| d.insert_temp(egui::Id::unique("accent"), accent));
        let app_style = &look.app;
        // Once now playing has slid all the way up it hides everything but the player
        // bar, so the pages and the full-screen background under it aren't drawn.
        let covered = !self.fullscreen && np >= 1.0;
        let bar_strip = egui::Rect::from_min_max(egui::pos2(screen.left(), screen.bottom() - self.bar_height()), screen.max);
        titlebar::set_fullscreen(&ctx, self.fullscreen);
        // The mini player, or nothing but the background while the window changes size.
        let layout = self.mini.layout(&ctx);
        // Apply mini player transparency / frosted glass (always restores solid 100% on full window).
        self.mini.apply_glass(&ctx, layout == mini::Layout::Mini, self.low_spec);
        // The strip's window is cut to the same corner as the artwork it frames; the
        // full window keeps its corners.
        crate::fullscreen::set_rounded((layout == mini::Layout::Mini).then(|| (theme::thumb_radius() + 1.0) * ctx.pixels_per_point()));
        if layout != mini::Layout::Full {
            if !self.mini.frosted_active() {
                shell::background(self, ui, screen, now, None);
            }
            if layout == mini::Layout::Mini {
                mini::strip(self, ui, now);
                if self.mini.lyrics {
                    titlebar::resize_edges(&ctx);
                } else {
                    titlebar::resize_sides(&ctx);
                }
                // "Sign in to like songs" and such: shown here too, not timed out unseen.
                shell::toast(self, &ctx, now);
                if !self.mini.frosted_active() {
                    self.mini.fade_in(&ctx, now, shell::base_color(self));
                }
            }
            dev_screenshot(&ctx, now);
            return;
        }
        shell::background(self, ui, screen, now, covered.then_some(bar_strip));
        if !self.fullscreen && !covered {
            // The top of the window, down to the search box's row: what's on it comes after.
            titlebar::drag_area(ui, egui::Rect::from_min_size(screen.min, egui::vec2(screen.width(), titlebar::HEIGHT)), "main");
        }
        if !self.fullscreen && covered {
            // Now playing hides the pages: the player bar keeps its full-width place.
            egui::Panel::bottom("player").resizable(false)
                .exact_size(self.bar_height())
                .frame(egui::Frame::new())
                .show_separator_line(false)
                .show(ui, |ui| shell::player_bar(self, ui, now, false));
        }
        if !self.fullscreen && !covered {
            use crate::preset::SidebarStyle;
            let side_alpha = app_style.sidebar_alpha.clamp(0.0, 1.0);
            // The logo's row is 32 points tall.
            let side_margin = egui::Margin { left: 14, right: 14, top: titlebar::top_margin(16, 32.0), bottom: 16 };
            let side_frame = match app_style.sidebar {
                SidebarStyle::Glass => egui::Frame::new().fill(theme::panel(side_alpha)).inner_margin(side_margin),
                SidebarStyle::Transparent => egui::Frame::new().inner_margin(side_margin),
                SidebarStyle::Solid => egui::Frame::new().fill(look.solid()).inner_margin(side_margin),
                SidebarStyle::Floating => {
                    let is_solace_glass = look.id == "solace-glass";
                    let mut frame = egui::Frame::new()
                        .fill(theme::panel(if is_solace_glass { if light { 0.62 } else { 0.44 } } else { side_alpha.max(0.3) }))
                        .stroke(egui::Stroke::new(1.0, theme::glass(if is_solace_glass { if light { 0.16 } else { 0.18 } } else { 0.08 })))
                        .corner_radius(egui::CornerRadius::same(theme::panel_radius().max(12)))
                        .outer_margin(egui::Margin { left: 10, right: 4, top: 10, bottom: 10 })
                        .inner_margin(egui::Margin::symmetric(12, 14));
                    if is_solace_glass {
                        frame = frame.shadow(egui::epaint::Shadow {
                            offset: [0, 8],
                            blur: 24,
                            spread: 0,
                            color: theme::shade(if light { 0.12 } else { 0.36 }),
                        });
                    }
                    frame
                }
            };
            // The sidebar first, so it runs the window's full height: the player floats
            // over the main section only, and the page content scrolls under it.
            // Floating cards add outer margin (10+4) + inner margin (12+12) = 38 vs normal 28,
            // so widen the floating panel by +10 pt to keep the inner rail exactly 48 pt wide
            // and icons (ICON_X = 24 pt) dead-centred.
            let float_extra = if matches!(app_style.sidebar, SidebarStyle::Floating) { 10.0 } else { 0.0 };
            egui::Panel::left("nav").resizable(false)
                .exact_size(shell::SIDEBAR_W + float_extra - (shell::SIDEBAR_W - shell::RAIL_W) * shell::sidebar_collapse(self, &ctx))
                .frame(side_frame)
                .show_separator_line(false)
                .show(ui, |ui| shell::sidebar(self, ui));
            let section = ui.available_rect_before_wrap();
            let q = theme::anim_bool(&ctx, "queue-drawer", self.queue_open && !self.np_open, 0.25);
            if q > 0.01 {
                egui::Panel::right("queue").resizable(false)
                    .exact_size(340.0 * q)
                    .frame(egui::Frame::new().fill(theme::panel(0.42)).inner_margin(egui::Margin::symmetric(14, 16)))
                    .show_separator_line(false)
                    .show(ui, |ui| shell::queue_drawer(self, ui));
            }
            let main_right = ui.available_rect_before_wrap().right();
            egui::CentralPanel::default()
                .frame(egui::Frame::new().inner_margin(egui::Margin {
                    left: 28,
                    // The page's floating scrollbar rides the panel's right edge: the panel
                    // reaches the window side so the bar sits flush with it.
                    right: 0,
                    top: titlebar::top_margin(14, 42.0),
                    bottom: 0,
                }))
                .show(ui, |ui| {
                    shell::top_bar(self, ui);
                    ui.add_space(2.0);
                    pages::page(self, ui, now);
                });
            // The player: a frosted strip over the bottom of the main section, above the
            // pages, so their last rows fade under it instead of stopping at a seam.
            let strip = egui::Rect::from_min_max(egui::pos2(section.left(), screen.bottom() - self.bar_height()), egui::pos2(main_right, screen.bottom()));
            egui::Area::new(egui::Id::new("player-bar"))
                .fixed_pos(strip.min)
                .order(egui::Order::Middle)
                .show(&ctx, |ui| {
                    ui.scope_builder(egui::UiBuilder::new().max_rect(strip).layout(egui::Layout::top_down(egui::Align::Min)), |ui| {
                        shell::player_bar(self, ui, now, true);
                    });
                });
        }
        if np > 0.001 {
            let pages = theme::set_mode(&ctx, false);
            nowplaying::overlay(self, &ctx, now);
            theme::set_mode(&ctx, pages);
        }
        self.draw_dialog(&ctx);
        notes::card(self, &ctx);
        notes::dialog(self, &ctx);
        if let Some(url) = self.share_pending.take() { ctx.copy_text(url); }
        shell::suggestions(self, &ctx);
        shell::toast(self, &ctx, now);

        // The player keeps the window buttons too: the top right stays the window's.
        titlebar::window_buttons(&ctx);
        titlebar::resize_edges(&ctx);
        // Back from the mini player.
        self.mini.fade_in(&ctx, now, shell::base_color(self));

        if dev_var("YTM_THEME_TOUR").is_some() {
            self.theme_tour(&ctx, now);
        } else {
            dev_screenshot(&ctx, now);
        }
    }

    /// Dev hook: `YTM_FAKE_POINTER=x,y` parks a synthetic pointer there, for testing
    /// hover behaviour without touching the real mouse.
    fn raw_input_hook(&mut self, ctx: &egui::Context, raw: &mut egui::RawInput) {
        // Dev hook: YTM_FAKE_WHEEL="secs,notches" injects one wheel event, for testing.
        if let Some((at, n)) = dev_var("YTM_FAKE_WHEEL").and_then(|v| {
            let (a, n) = v.split_once(',')?;
            Some((a.parse::<f64>().ok()?, n.parse::<f32>().ok()?))
        }) {
            let fired = egui::Id::unique("dev-wheel-fired");
            let t = raw.time.unwrap_or(0.0);
            if t >= at && !ctx.data(|d| d.get_temp::<bool>(fired).unwrap_or(false)) {
                ctx.data_mut(|d| d.insert_temp(fired, true));
                raw.events.push(egui::Event::MouseWheel {
                    unit: egui::MouseWheelUnit::Line,
                    delta: egui::vec2(0.0, -n),
                    phase: egui::TouchPhase::Move,
                    modifiers: egui::Modifiers::NONE,
                    source: egui::MouseWheelSource::Wheel,
                });
            } else if t < at {
                ctx.request_repaint_after(Duration::from_millis(100));
            }
        }
        smooth_wheel(self, ctx, raw);
        if let Some((x, y)) = dev_var("YTM_FAKE_POINTER").and_then(|v| {
            let (x, y) = v.split_once(',')?;
            Some((x.trim().parse::<f32>().ok()?, y.trim().parse::<f32>().ok()?))
        }) {
            raw.events.retain(|e| !matches!(e, egui::Event::PointerMoved(_) | egui::Event::PointerGone));
            raw.events.push(egui::Event::PointerMoved(egui::pos2(x, y)));
        }
    }

    fn save(&mut self, storage: &mut dyn eframe::Storage) {
        self.flush_recent_time();
        if std::env::var_os("YTM_MUTE").is_none() {
            storage.set_string("volume", self.audio.volume().to_string());
        }
        let repeat = match self.queue.repeat {
            Repeat::Off => "off",
            Repeat::All => "all",
            Repeat::One => "one",
        };
        storage.set_string("repeat", repeat.into());
        let b = |v: bool| if v { "1" } else { "0" }.to_owned();
        storage.set_string("shuffle", b(self.queue.shuffle));
        storage.set_string("autoplay", b(self.autoplay));
        storage.set_string("recent_searches", serde_json::to_string(&self.recent_searches).unwrap_or_default());
        storage.set_string("jam_name", self.jam.name.clone());
        storage.set_string("jam_server", self.jam_server.clone());
        storage.set_string("jam_user", self.jam_user.clone());
        storage.set_string("jam_device", self.jam_device.clone());
        storage.set_string("shortcuts", self.keys.json());
        let cache = self.logged_in.then(|| AccountCache {
            name: self.account_name.clone(),
            avatar: self.account_avatar.clone(),
            playlists: self.library.as_ref().map(|l| l.playlists.clone()).or_else(|| self.sidebar_cache.clone()).unwrap_or_default(),
        });
        storage.set_string("account_cache", cache.and_then(|c| serde_json::to_string(&c).ok()).unwrap_or_default());
        storage.set_string("normalize", b(self.normalize));
        storage.set_string("pause_on_disconnect", b(self.pause_on_disconnect));
        storage.set_string("log_volume", b(self.log_volume));
        storage.set_string("high_quality", b(self.high_quality));
        storage.set_string("audio_quality", self.audio_quality.key().into());
        storage.set_string("codec_pref", self.codec_pref.key().into());
        storage.set_string("song_cache_mb", self.song_cache_mb.to_string());
        storage.set_string("play_songs", b(self.play_songs));
        let folder = crate::downloads::folder();
        storage.set_string("download_dir", if folder == crate::downloads::default_folder() { String::new() } else { folder.display().to_string() });
        let (device, device_name) = self.output_device.clone().unzip();
        storage.set_string("output_device", device.unwrap_or_default());
        storage.set_string("output_device_name", device_name.unwrap_or_default());
        // eframe has just saved the window's geometry. Minimized or in the tray that's
        // 0×0 at -32000, which would reopen as a speck: keep the last real one instead.
        if self.window_hidden {
            if let Some(w) = &self.good_window {
                storage.set_string("window", w.clone());
            }
        } else {
            self.good_window = storage.get_string("window");
        }
        // In the mini player, the full window's place is the one to reopen at.
        self.mini.save(storage);
        if let Some(w) = self.mini.full_window() {
            storage.set_string("window", w.clone());
            self.good_window = Some(w);
        }
        storage.set_string("close_to_tray", b(self.close_to_tray));
        storage.set_string("sidebar_collapsed", b(self.sidebar_collapsed));
        // The sidebar's playlist order, completed with any playlist that appeared since
        // it was last changed (so a drag can place them all).
        if let Some(l) = &self.library {
            for c in &l.playlists {
                if let Target::Playlist(id) = &c.target
                    && !self.playlist_order.contains(id)
                {
                    self.playlist_order.push(id.clone());
                }
            }
        }
        storage.set_string("playlist_order", self.playlist_order.join("\n"));
        storage.set_string("hidden_playlists", self.hidden_playlists.iter().cloned().collect::<Vec<_>>().join("\n"));
        // Pretend versions (dev hook) mustn't decide the real "what's new".
        if std::env::var_os("YTM_UPDATE_AS").is_none() {
            storage.set_string("last_version", crate::update::current_version());
        }
        storage.set_string("discord_enabled", b(self.discord_enabled));
        self.discord_prefs.save(storage);
        if dev_var("YTM_APPEARANCE").is_none() {
            storage.set_string("appearance", self.appearance.key().to_owned());
        }
        if std::env::var_os("YTM_THEME").is_none() {
            storage.set_string("theme", self.theme_id.clone());
        }
        storage.set_string("np_stage", self.np_stage.key().to_owned());
        storage.set_string("accent_mode", self.accent_mode.clone());
        storage.set_string("lyric_accent", self.lyric_accent.key().to_owned());
        storage.set_string("low_spec", b(self.low_spec));
        if dev_var("YTM_FONT").is_none() {
            storage.set_string("font", theme::font_choice());
        }
        storage.set_string("anim_bg", b(self.anim_bg));
        storage.set_string("reactive_bg", b(self.reactive_bg));
        storage.set_string("beat_cover", b(self.beat_cover));
        storage.set_string("animated_artwork", b(self.animated_artwork));
        storage.set_string("signature_api", self.signature_api.clone());
        storage.set_string("hires_source", self.hires_sources.join("\n"));
        storage.set_string("prefer_atmos", b(self.prefer_atmos));
        storage.set_string("show_nerd_stats", b(self.show_nerd_stats));
        storage.set_string("disable_direct_stream", b(self.disable_direct_stream));
        storage.set_string("sponsorblock", b(self.sponsorblock));
        storage.set_string("crossfade", b(self.crossfade));
        storage.set_string("automix", b(self.automix));
        storage.set_string("crossfade_secs", self.crossfade_secs.to_string());
        storage.set_string("show_roman", b(self.show_roman));
        storage.set_string("show_trans", b(self.show_trans));
        // Background test runs mustn't change the listener's sources or per-song picks.
        if std::env::var_os("YTM_BACKGROUND").is_none() || std::env::var_os("YTM_SAVE_SESSION").is_some() {
            self.lyric_prefs.save(storage);
        }
        storage.set_string("np_art", b(self.np_tab == NpTab::Art));
        // Background test runs leave the user's real "last song" alone unless asked.
        let test_run = std::env::var_os("YTM_BACKGROUND").is_some() && std::env::var_os("YTM_SAVE_SESSION").is_none();
        if let Some(s) = self.session_json().filter(|_| !test_run) {
            storage.set_string(SESSION_KEY, s);
        }
    }

    fn on_exit(&mut self, gl: Option<&eframe::glow::Context>) {
        if let (Some(bg), Some(gl)) = (&self.bg, gl) {
            bg.destroy(gl);
        }
        // A downloaded update installs only when the user restarted for it; nothing is
        // installed behind their back as the app closes.
        let update_ready = self.updater.as_ref().is_some_and(|u| matches!(u.state(), crate::update::State::Ready { .. }));
        if let Some(u) = &self.updater
            && self.restart_for_update
        {
            u.install(true);
        }
        if self.restart_app && !update_ready {
            relaunch();
        }
    }
}

const SESSION_KEY: &str = "session";

/// The cache slot of a release's motion sleeve: a song's sleeve is kept apart from its
/// album's, since Apple answers one and not the other.
fn apple_key(album: &str, artist: &str, title: Option<&str>) -> String {
    match title {
        Some(t) => format!("{album}\u{1}{artist}\u{1}{t}"),
        None => format!("{album}\u{1}{artist}"),
    }
}

/// Start this exe again once this process has saved and exited.
/// One entry per distinct link. Only an exact repeat is dropped: a second link on the
/// same addon host (a refreshed token, or another addon served from there) is a source
/// the user asked for and stays. The backend still talks to each exact link once, so a
/// link pasted twice can't fire duplicate searches and streams at one server.
fn dedupe_hires<'a>(links: impl Iterator<Item = &'a str>) -> Vec<String> {
    let mut seen = std::collections::HashSet::new();
    let mut out = Vec::new();
    for link in links {
        let link = link.trim();
        if !link.is_empty() && seen.insert(link.to_owned()) {
            out.push(link.to_owned());
        }
    }
    out
}

fn relaunch() {
    let Ok(exe) = std::env::current_exe() else { return };
    log::info!("restarting");
    #[cfg(windows)]
    {
        use std::os::windows::process::CommandExt;
        const CREATE_NO_WINDOW: u32 = 0x0800_0000;
        const DETACHED_PROCESS: u32 = 0x0000_0008;
        let script = format!("ping -n 3 127.0.0.1 >NUL & start \"\" \"{}\"", exe.display());
        let _ = std::process::Command::new("cmd").arg("/C").raw_arg(&script).creation_flags(CREATE_NO_WINDOW | DETACHED_PROCESS).spawn();
    }
    #[cfg(not(windows))]
    {
        let _ = std::process::Command::new(exe).spawn();
    }
}

/// What the sidebar and the account button show, kept for the next launch.
#[derive(serde::Serialize, serde::Deserialize)]
struct AccountCache {
    name: Option<String>,
    avatar: Option<String>,
    playlists: Vec<Card>,
}

/// What's saved between launches so the player picks up where it left off.
#[derive(serde::Serialize, serde::Deserialize)]
struct Session {
    queue: Vec<Track>,
    index: usize,
    position_ms: u64,
    duration_ms: u64,
    #[serde(default)]
    listened_at: u64,
    /// The song version that was playing for the current music video: the position is its.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    playing_as: Option<Track>,
}

/// The song version playing in place of the music video `listed`, in play `generation`.
struct PlayingAs {
    generation: u64,
    listed: String,
    song: Track,
}


/// A restored window size can exceed the monitor (e.g. saved after maximizing),
/// leaving the player bar partly off-screen. Once at startup, maximize instead.
fn fit_window_to_monitor(ctx: &egui::Context) {
    let done = egui::Id::unique("fit-window-checked");
    if ctx.data(|d| d.get_temp::<bool>(done).unwrap_or(false)) {
        return;
    }
    if std::env::var_os("YTM_BACKGROUND").is_some() {
        // eframe re-applies the saved (often maximized) window state regardless of the
        // builder, so push the test window off-screen here, before it's ever shown.
        ctx.data_mut(|d| d.insert_temp(done, true));
        ctx.send_viewport_cmd(egui::ViewportCommand::Maximized(false));
        ctx.send_viewport_cmd(egui::ViewportCommand::OuterPosition(egui::pos2(-4000.0, 0.0)));
        // YTM_SIZE=WxH tests other window sizes (e.g. the narrow layout).
        let size = std::env::var("YTM_SIZE").ok().and_then(|v| {
            let (w, h) = v.split_once('x')?;
            Some(egui::vec2(w.parse().ok()?, h.parse().ok()?))
        });
        ctx.send_viewport_cmd(egui::ViewportCommand::InnerSize(size.unwrap_or(egui::vec2(1920.0, 1057.0))));
        return;
    }
    let (outer, monitor, maximized) = ctx.input(|i| (i.viewport().outer_rect, i.viewport().monitor_size, i.viewport().maximized));
    let (Some(outer), Some(monitor)) = (outer, monitor) else { return };
    ctx.data_mut(|d| d.insert_temp(done, true));
    let screen = egui::Rect::from_min_size(egui::Pos2::ZERO, monitor);
    // A saved size below the minimum (closed while minimized saves a tiny one, which
    // eframe restores as-is) would open a window too small to see: start over centred.
    let min = egui::Vec2::from(crate::MIN_SIZE);
    if maximized != Some(true) && (outer.width() < min.x || outer.height() < min.y) {
        let size = egui::Vec2::from(crate::DEFAULT_SIZE).min(monitor * 0.9).max(min);
        log::info!("window {outer:?} is below the minimum size; resetting to {size:?}");
        ctx.send_viewport_cmd(egui::ViewportCommand::InnerSize(size));
        ctx.send_viewport_cmd(egui::ViewportCommand::OuterPosition(((monitor - size) / 2.0).max(egui::Vec2::ZERO).to_pos2()));
        return;
    }
    // A little slack for the invisible resize borders Windows adds around the frame.
    if maximized != Some(true) && !screen.expand(12.0).contains_rect(outer) {
        log::info!("window {outer:?} exceeds monitor {monitor:?}; maximizing");
        ctx.send_viewport_cmd(egui::ViewportCommand::Maximized(true));
    }
}

/// Smooth scrolling: mouse-wheel notches (line units) are collected and replayed as
/// small pixel steps with an exponential ease-out (~0.3 s glide), like browsers do.
/// Touchpads already report smooth pixel deltas and pass through untouched, as does
/// Ctrl+wheel zoom.
fn smooth_wheel(app: &mut App, ctx: &egui::Context, raw: &mut egui::RawInput) {
    const NOTCH_PX: f32 = 70.0;
    const GLIDE: f32 = 0.06; // time constant, seconds (settles in ~0.18 s)
    let viewport_h = raw.screen_rect.map_or(800.0, |r| r.height());
    // Low-spec / Minimum delay: apply wheel deltas immediately with zero glide frames.
    if app.low_spec {
        app.wheel_pending = egui::Vec2::ZERO;
        for e in &mut raw.events {
            if let egui::Event::MouseWheel { unit, delta, modifiers, .. } = e
                && !modifiers.command
                && !modifiers.ctrl
            {
                match unit {
                    egui::MouseWheelUnit::Line => {
                        *delta *= NOTCH_PX;
                        *unit = egui::MouseWheelUnit::Point;
                    }
                    egui::MouseWheelUnit::Page => {
                        *delta *= viewport_h * 0.8;
                        *unit = egui::MouseWheelUnit::Point;
                    }
                    egui::MouseWheelUnit::Point => {}
                }
            }
        }
        return;
    }
    raw.events.retain(|e| match e {
        egui::Event::MouseWheel { unit, delta, modifiers, .. } if !modifiers.command && !modifiers.ctrl => {
            let px = match unit {
                egui::MouseWheelUnit::Line => *delta * NOTCH_PX,
                egui::MouseWheelUnit::Page => *delta * viewport_h * 0.8,
                egui::MouseWheelUnit::Point => return true,
            };
            // Reversing direction cancels the remaining glide instead of fighting it.
            if app.wheel_pending.y * px.y < 0.0 || app.wheel_pending.x * px.x < 0.0 {
                app.wheel_pending = egui::Vec2::ZERO;
            }
            app.wheel_pending += px;
            app.wheel_mods = *modifiers;
            false
        }
        _ => true,
    });
    if app.wheel_pending.length() < 0.5 {
        app.wheel_pending = egui::Vec2::ZERO;
        return;
    }
    let dt = raw.predicted_dt.clamp(0.001, 0.05);
    let step = app.wheel_pending * (1.0 - (-dt / GLIDE).exp());
    app.wheel_pending -= step;
    raw.events.push(egui::Event::MouseWheel {
        unit: egui::MouseWheelUnit::Point,
        delta: step,
        phase: egui::TouchPhase::Move,
        modifiers: app.wheel_mods,
        source: egui::MouseWheelSource::Wheel,
    });
    ctx.request_repaint();
}

fn rng_seed() -> u64 {
    static COUNTER: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(1);
    let nanos = std::time::SystemTime::now()
        .duration_since(std::time::UNIX_EPOCH)
        .map_or(0x9e37_79b9_7f4a_7c15, |d| d.as_nanos() as u64);
    let n = COUNTER.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
    let mut z = nanos.wrapping_add(n.wrapping_mul(0x9e37_79b9_7f4a_7c15));
    z = (z ^ (z >> 30)).wrapping_mul(0xbf58_476d_1ce4_e5b9);
    z = (z ^ (z >> 27)).wrapping_mul(0x94d0_49bb_1331_11eb);
    (z ^ (z >> 31)) | 1
}

fn rng_next(x: &mut u64) -> u64 {
    *x ^= *x << 13;
    *x ^= *x >> 7;
    *x ^= *x << 17;
    *x
}

fn rng_f64(x: &mut u64) -> f64 {
    (rng_next(x) >> 11) as f64 * (1.0 / ((1u64 << 53) as f64))
}

fn shuffle_with<T>(v: &mut [T], x: &mut u64) {
    for i in (1..v.len()).rev() {
        let j = (rng_next(x) % (i as u64 + 1)) as usize;
        v.swap(i, j);
    }
}

/// Primary artist key (normalized lowercase) used by balanced shuffle to spread
/// songs by the same artist evenly across the queue.
pub fn primary_artist(t: &Track) -> Option<String> {
    t.artists
        .first()
        .map(|a| a.name.trim().to_ascii_lowercase())
        .filter(|s| !s.is_empty())
}

fn shuffle_group_key(t: &Track) -> String {
    if let Some(a) = primary_artist(t) {
        return format!("a:{a}");
    }
    if let Some(alb) = &t.album {
        let n = alb.name.trim().to_ascii_lowercase();
        if !n.is_empty() {
            return format!("alb:{n}");
        }
    }
    format!("id:{}", t.id)
}

/// Spotify-style balanced shuffle (Martin Fiedler's algorithm): groups songs by
/// primary artist, shuffles within each artist, spaces each artist's songs evenly
/// across [0, 1) with a random phase offset and organic jitter, then breaks any
/// accidental same-artist adjacency (and avoids repeating `avoid_artist` first).
pub fn shuffle_tracks(tracks: &mut [Track], avoid_artist: Option<&str>) {
    let n = tracks.len();
    if n <= 1 {
        return;
    }
    let mut rng = rng_seed();
    let keys: Vec<String> = tracks.iter().map(shuffle_group_key).collect();
    let mut by_key: HashMap<&str, usize> = HashMap::new();
    let mut groups: Vec<Vec<usize>> = Vec::new();
    for (idx, k) in keys.iter().enumerate() {
        if let Some(&g) = by_key.get(k.as_str()) {
            groups[g].push(idx);
        } else {
            by_key.insert(k.as_str(), groups.len());
            groups.push(vec![idx]);
        }
    }
    if groups.len() == 1 {
        shuffle_with(tracks, &mut rng);
        return;
    }

    let mut scored: Vec<(f64, usize)> = Vec::with_capacity(n);
    for mut group in groups {
        shuffle_with(&mut group, &mut rng);
        let k = group.len();
        if k == 1 {
            scored.push((rng_f64(&mut rng), group[0]));
        } else {
            let step = 1.0 / k as f64;
            let offset = rng_f64(&mut rng) * step;
            for (j, idx) in group.into_iter().enumerate() {
                let jitter = (rng_f64(&mut rng) - 0.5) * 0.4 * step;
                let pos = (j as f64 * step + offset + jitter).rem_euclid(1.0);
                scored.push((pos, idx));
            }
        }
    }
    scored.sort_by(|a, b| a.0.total_cmp(&b.0));
    let mut order: Vec<usize> = scored.into_iter().map(|(_, idx)| idx).collect();

    let avoid_key = avoid_artist.map(|a| format!("a:{}", a.trim().to_ascii_lowercase()));

    if let Some(ref avoid) = avoid_key
        && keys[order[0]] == *avoid
    {
        let pick = (1..n)
            .find(|&j| {
                keys[order[j]] != *avoid
                    && (j + 1 >= n || keys[order[j + 1]] != *avoid)
                    && (j == 1 || keys[order[j - 1]] != *avoid)
            })
            .or_else(|| (1..n).find(|&j| keys[order[j]] != *avoid));
        if let Some(j) = pick {
            order.swap(0, j);
        }
    }

    for i in 1..n {
        if keys[order[i]] != keys[order[i - 1]] {
            continue;
        }
        let dup = keys[order[i]].as_str();
        let next_i = (i + 1 < n).then(|| keys[order[i + 1]].as_str());
        let swap_ok = |j: usize, ord: &[usize]| -> bool {
            let kj = keys[ord[j]].as_str();
            if kj == dup {
                return false;
            }
            if j == i + 1 {
                return j + 1 >= n || keys[ord[j + 1]] != dup;
            }
            if j == 0 && avoid_key.as_deref() == Some(dup) {
                return false;
            }
            if next_i.is_some_and(|nk| kj == nk) {
                return false;
            }
            let left_ok = j == 0 || keys[ord[j - 1]] != dup;
            let right_ok = j + 1 >= n || keys[ord[j + 1]] != dup;
            left_ok && right_ok
        };
        if let Some(j) = ((i + 1)..n).find(|&j| swap_ok(j, &order)).or_else(|| (0..i.saturating_sub(1)).find(|&j| swap_ok(j, &order))) {
            order.swap(i, j);
        }
    }

    let mut at: Vec<usize> = (0..n).collect();
    let mut loc: Vec<usize> = (0..n).collect();
    for i in 0..n {
        let want = order[i];
        let j = loc[want];
        if j != i {
            tracks.swap(i, j);
            let displaced = at[i];
            at[i] = want;
            at[j] = displaced;
            loc[want] = i;
            loc[displaced] = j;
        }
    }
}

/// Whether this is the installed or the portable app (updates only apply there). It
/// can't change while running, and the check touches the disk, so it runs once.
fn updatable() -> bool {
    static UPDATABLE: std::sync::OnceLock<bool> = std::sync::OnceLock::new();
    *UPDATABLE.get_or_init(|| crate::update::installed() || crate::update::portable_dir().is_some())
}

pub fn fmt_time(secs: u32) -> String {
    format!("{}:{:02}", secs / 60, secs % 60)
}

#[cfg(test)]
mod session_tests {
    use super::*;

    #[test]
    fn sessions_saved_before_song_versions_still_load() {
        let old = r#"{"queue":[{"id":"a","title":"A","artists":[],"album":null,"duration":null,"thumbs":[],"track_nr":null,"plays":null}],"index":0,"position_ms":5000,"duration_ms":0}"#;
        let s: Session = serde_json::from_str(old).unwrap();
        assert!(!s.queue[0].music_video && s.playing_as.is_none());
        // A song (or a session without a song version) saves as before, so an older
        // version, or a jam guest on one, reads it too.
        let saved = serde_json::to_string(&s).unwrap();
        assert!(!saved.contains("music_video") && !saved.contains("playing_as"), "{saved}");
        let video = Track { music_video: true, ..s.queue[0].clone() };
        let back: Track = serde_json::from_str(&serde_json::to_string(&video).unwrap()).unwrap();
        assert!(back.music_video);
    }

    #[test]
    fn the_settings_box_wants_every_word_it_was_given() {
        let words = |q: &str| q.split_whitespace().map(str::to_lowercase).collect::<Vec<_>>();
        let row = "Crossfade length Blend the end of one song into the start of the next";
        assert!(pages::settings_hit(row, &words("crossfade")));
        assert!(pages::settings_hit(row, &words("length crossfade")));
        assert!(pages::settings_hit(row, &words("CROSSFADE")));
        assert!(!pages::settings_hit(row, &words("crossfade atmos")));
        assert!(pages::settings_hit(row, &words("")));
    }

    #[test]
    fn recent_history_parses_legacy_tracks_and_groups_days_accurately() {
        // Legacy Vec<Track> recent.json migrates with played_at = 0 -> "Earlier".
        let legacy = r#"[{"id":"t1","title":"Song","artists":[],"album":null,"duration":null,"thumbs":[],"track_nr":null,"plays":null}]"#;
        let parsed = parse_recent_json(legacy);
        assert_eq!(parsed.len(), 1);
        assert_eq!(parsed[0].track.id, "t1");
        assert_eq!(parsed[0].played_at, 0);

        // Exact Gregorian calendar checks.
        assert_eq!(civil_from_days(0), (1970, 1, 1));
        assert_eq!(civil_from_days(20_791), (2026, 12, 4));

        // 2026-12-04 04:12:00 WIB (UTC+7) == 2026-12-03 21:12:00 UTC.
        let wib = 420;
        let fri_utc = 20_790 * 86_400 + 21 * 3600 + 12 * 60;
        assert_eq!(local_day_number(fri_utc, wib), 20_791);
        assert_eq!(local_hm(fri_utc, wib), (4, 12));
        assert_eq!(recent_day_label(0, fri_utc, wib), "Earlier");
        assert_eq!(recent_day_label(fri_utc - 3600, fri_utc, wib), "Today");
        assert_eq!(recent_day_label(fri_utc - 86_400, fri_utc, wib), "Yesterday");
        assert_eq!(recent_day_label(fri_utc - 2 * 86_400, fri_utc, wib), "Wednesday, Dec 2");
        assert_eq!(recent_day_label(fri_utc - 10 * 86_400, fri_utc, wib), "Nov 24");
        assert_eq!(recent_day_label(fri_utc - 375 * 86_400, fri_utc, wib), "Nov 24, 2025");

        // v2.0.4 RecentEntry JSON without plays/listened_secs migrates cleanly.
        let v204 = r#"[{"track":{"id":"s1","title":"Song 1","artists":[{"name":"Artist A","id":"UCa"}],"album":{"name":"Album X","id":"MPRE1"},"duration":200,"thumbs":[],"track_nr":null,"plays":null},"played_at":1796390000}]"#;
        let entries = parse_recent_json(v204);
        assert_eq!(entries.len(), 1);
        assert_eq!(entries[0].plays, 1);
        assert_eq!(entries[0].listened_secs, 0);

        // Recap stats aggregation & 7-day bars.
        let sample = vec![
            RecentEntry {
                track: Track {
                    id: "a".into(),
                    title: "Alpha".into(),
                    artists: vec![crate::model::Link { name: "Artist 1".into(), id: Some("A1".into()) }],
                    album: Some(crate::model::Link { name: "Album 1".into(), id: Some("AL1".into()) }),
                    duration: Some(180),
                    thumbs: vec![],
                    track_nr: None,
                    plays: None,
                    music_video: false,
                },
                played_at: fri_utc - 600,
                plays: 3,
                listened_secs: 540,
            },
            RecentEntry {
                track: Track {
                    id: "b".into(),
                    title: "Beta".into(),
                    artists: vec![crate::model::Link { name: "Artist 2".into(), id: None }],
                    album: None,
                    duration: Some(120),
                    thumbs: vec![],
                    track_nr: None,
                    plays: None,
                    music_video: false,
                },
                played_at: fri_utc - 86_400,
                plays: 1,
                listened_secs: 0,
            },
        ];
        let stats = compute_recap(&sample, RecapRange::Week, fri_utc, wib);
        assert_eq!(stats.total_plays, 4);
        assert_eq!(stats.total_secs, 660);
        assert_eq!(stats.unique_tracks, 2);
        assert_eq!(stats.unique_artists, 2);
        assert_eq!(stats.top_songs[0].0.id, "a");
        assert_eq!(stats.top_artists[0].name, "Artist 1");
        assert_eq!(stats.bars.len(), 7);
        assert_eq!(stats.bars[6].1, 3);
        assert_eq!(stats.bars[5].1, 1);
    }
}
