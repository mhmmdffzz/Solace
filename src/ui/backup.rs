//! Settings backup (Export / Import JSON) and safe artwork cache cleanup.

use std::path::Path;
use std::sync::{Arc, Mutex};

use crate::theme;

use super::{App, CROSSFADE_MAX, keys};

/// Portable user preferences exported to / imported from `solace-settings.json`.
/// Never contains sign-in cookies, tokens, or credentials.
#[derive(Clone, Debug, serde::Serialize, serde::Deserialize)]
#[serde(default)]
pub struct SettingsBackup {
    pub theme_id: String,
    pub np_stage: String,
    pub accent_mode: String,
    pub lyric_accent: String,
    pub low_spec: bool,
    pub appearance: String,
    pub anim_bg: bool,
    pub reactive_bg: bool,
    pub animated_artwork: bool,
    pub show_nerd_stats: bool,
    pub font: String,
    pub shuffle: bool,
    pub autoplay: bool,
    pub normalize: bool,
    pub log_volume: bool,
    pub high_quality: bool,
    pub audio_quality: String,
    pub codec_pref: String,
    pub song_cache_mb: u32,
    pub lyric_smart_select: bool,
    pub mini_glass: String,
    pub mini_opacity: f32,
    pub mini_solid_hover: bool,
    pub mini_lyric_scale: f32,
    pub mini_lyric_height: f32,
    pub mini_lyric_lines: u8,
    pub mini_lyric_pos: String,
    pub mini_lyric_align: String,
    pub play_songs: bool,
    pub pause_on_disconnect: bool,
    pub crossfade: bool,
    pub automix: bool,
    pub crossfade_secs: u32,
    pub sponsorblock: bool,
    pub hires_sources: Vec<String>,
    pub prefer_atmos: bool,
    pub disable_direct_stream: bool,
    pub show_roman: bool,
    pub show_trans: bool,
    pub close_to_tray: bool,
    pub sidebar_collapsed: bool,
    pub discord_enabled: bool,
    pub signature_api: String,
    pub jam_server: String,
    pub shortcuts_json: String,
}

impl Default for SettingsBackup {
    fn default() -> Self {
        Self {
            theme_id: crate::preset::DEFAULT_ID.to_owned(),
            np_stage: "theme".to_owned(),
            accent_mode: "song".to_owned(),
            lyric_accent: "theme".to_owned(),
            low_spec: false,
            appearance: "system".to_owned(),
            anim_bg: true,
            reactive_bg: true,
            animated_artwork: false,
            show_nerd_stats: false,
            font: String::new(),
            shuffle: false,
            autoplay: true,
            normalize: true,
            log_volume: true,
            high_quality: true,
            audio_quality: "high".to_owned(),
            codec_pref: "auto".to_owned(),
            song_cache_mb: 0,
            lyric_smart_select: true,
            mini_glass: "off".to_owned(),
            mini_opacity: 0.78,
            mini_solid_hover: true,
            mini_lyric_scale: 1.0,
            mini_lyric_height: 112.0,
            mini_lyric_lines: 1,
            mini_lyric_pos: "top".to_owned(),
            mini_lyric_align: "center".to_owned(),
            play_songs: true,
            pause_on_disconnect: true,
            crossfade: false,
            automix: false,
            crossfade_secs: 5,
            sponsorblock: false,
            hires_sources: Vec::new(),
            prefer_atmos: false,
            disable_direct_stream: false,
            show_roman: true,
            show_trans: true,
            close_to_tray: true,
            sidebar_collapsed: false,
            discord_enabled: true,
            signature_api: String::new(),
            jam_server: String::new(),
            shortcuts_json: String::new(),
        }
    }
}

pub enum BackupResult {
    Exported(Result<String, String>),
    Imported(Result<SettingsBackup, String>),
}

impl App {
    pub(super) fn snapshot_settings(&self) -> SettingsBackup {
        SettingsBackup {
            theme_id: self.theme_id.clone(),
            np_stage: self.np_stage.key().to_owned(),
            accent_mode: self.accent_mode.clone(),
            lyric_accent: self.lyric_accent.key().to_owned(),
            low_spec: self.low_spec,
            appearance: self.appearance.key().to_owned(),
            anim_bg: self.anim_bg,
            reactive_bg: self.reactive_bg,
            animated_artwork: self.animated_artwork,
            show_nerd_stats: self.show_nerd_stats,
            font: theme::font_choice(),
            shuffle: self.queue.shuffle,
            autoplay: self.autoplay,
            normalize: self.normalize,
            log_volume: self.log_volume,
            high_quality: self.high_quality,
            audio_quality: self.audio_quality.key().to_owned(),
            codec_pref: self.codec_pref.key().to_owned(),
            song_cache_mb: self.song_cache_mb,
            lyric_smart_select: self.lyric_prefs.smart_select,
            mini_glass: self.mini.glass.key().to_owned(),
            mini_opacity: self.mini.opacity,
            mini_solid_hover: self.mini.solid_on_hover,
            mini_lyric_scale: self.mini.lyric_scale,
            mini_lyric_height: self.mini.lyric_height,
            mini_lyric_lines: self.mini.lyric_lines,
            mini_lyric_pos: self.mini.lyric_pos.key().to_owned(),
            mini_lyric_align: self.mini.lyric_align.key().to_owned(),
            play_songs: self.play_songs,
            pause_on_disconnect: self.pause_on_disconnect,
            crossfade: self.crossfade,
            automix: self.automix,
            crossfade_secs: self.crossfade_secs,
            sponsorblock: self.sponsorblock,
            hires_sources: self.hires_sources.clone(),
            prefer_atmos: self.prefer_atmos,
            disable_direct_stream: self.disable_direct_stream,
            show_roman: self.show_roman,
            show_trans: self.show_trans,
            close_to_tray: self.close_to_tray,
            sidebar_collapsed: self.sidebar_collapsed,
            discord_enabled: self.discord_enabled,
            signature_api: self.signature_api.clone(),
            jam_server: self.jam_server.clone(),
            shortcuts_json: self.keys.json(),
        }
    }

    pub(super) fn apply_settings_backup(&mut self, b: SettingsBackup) {
        let raw_theme = if crate::preset::all().iter().any(|p| p.id == b.theme_id) {
            b.theme_id
        } else {
            crate::preset::DEFAULT_ID.to_owned()
        };
        let stage = theme::NowPlayingStage::from_key(&b.np_stage);
        if stage == theme::NowPlayingStage::Theme
            && let Some(migrated) = theme::migrate_stage_theme(&raw_theme)
        {
            self.theme_id = crate::preset::DEFAULT_ID.to_owned();
            self.np_stage = migrated;
        } else {
            self.theme_id = raw_theme;
            self.np_stage = stage;
        }
        self.chrome_applied = None;
        self.accent_mode = b.accent_mode;
        self.lyric_accent = theme::LyricAccent::from_key(&b.lyric_accent);
        self.low_spec = b.low_spec;
        theme::set_low_spec(self.low_spec);
        if self.low_spec {
            self.deload_motion();
        }
        self.appearance = theme::Appearance::from_key(&b.appearance);
        self.anim_bg = b.anim_bg;
        self.reactive_bg = b.reactive_bg;
        self.animated_artwork = b.animated_artwork;
        if !self.animated_artwork {
            self.deload_motion();
        }
        self.show_nerd_stats = b.show_nerd_stats;
        theme::set_font_choice(&b.font);
        self.queue.shuffle = b.shuffle;
        self.autoplay = b.autoplay;
        self.normalize = b.normalize;
        self.audio.set_normalize(self.normalize);
        self.log_volume = b.log_volume;
        self.audio.set_log_volume(self.log_volume);
        self.high_quality = b.high_quality;
        self.audio_quality = crate::backend::AudioQuality::from_key(&b.audio_quality);
        self.codec_pref = crate::backend::CodecPref::from_key(&b.codec_pref);
        self.song_cache_mb = b.song_cache_mb;
        self.backend.set_audio_quality(self.audio_quality);
        self.backend.set_codec_pref(self.codec_pref);
        self.backend.set_song_cache_mb(self.song_cache_mb);
        self.lyric_prefs.smart_select = b.lyric_smart_select;
        self.mini.glass = super::mini::MiniGlass::from_key(&b.mini_glass);
        self.mini.opacity = b.mini_opacity.clamp(super::mini::OPACITY_MIN, super::mini::OPACITY_MAX);
        self.mini.solid_on_hover = b.mini_solid_hover;
        self.mini.lyric_scale = b.mini_lyric_scale.clamp(super::mini::LYR_SCALE_MIN, super::mini::LYR_SCALE_MAX);
        self.mini.lyric_height = b.mini_lyric_height.clamp(super::mini::LYR_MIN_H, super::mini::LYR_MAX_H);
        self.mini.lyric_lines = b.mini_lyric_lines.clamp(1, 3);
        self.mini.lyric_pos = super::mini::MiniLyricPos::from_key(&b.mini_lyric_pos);
        self.mini.lyric_align = super::mini::MiniLyricAlign::from_key(&b.mini_lyric_align);
        self.play_songs = b.play_songs;
        self.pause_on_disconnect = b.pause_on_disconnect;
        self.audio.set_pause_on_disconnect(self.pause_on_disconnect);
        self.crossfade = b.crossfade;
        self.automix = b.automix;
        self.crossfade_secs = b.crossfade_secs.clamp(1, CROSSFADE_MAX);
        self.set_crossfade();
        self.sponsorblock = b.sponsorblock;
        self.hires_sources = super::dedupe_hires(b.hires_sources.iter().map(String::as_str));
        self.backend.set_hires_source(&self.hires_sources.join("\n"));
        self.prefer_atmos = b.prefer_atmos;
        self.backend.set_prefer_atmos(self.prefer_atmos);
        self.disable_direct_stream = b.disable_direct_stream;
        self.backend.set_disable_direct_stream(self.disable_direct_stream);
        self.show_roman = b.show_roman;
        self.show_trans = b.show_trans;
        self.close_to_tray = b.close_to_tray;
        self.sidebar_collapsed = b.sidebar_collapsed;
        self.set_discord_enabled(b.discord_enabled);
        self.signature_api = b.signature_api;
        self.signature_reset();
        self.jam_server = b.jam_server;
        if !b.shortcuts_json.trim().is_empty() {
            self.keys = keys::Map::load(Some(b.shortcuts_json));
        }
    }

    pub(super) fn export_settings_dialog(&self, ctx: &egui::Context) {
        let json = match serde_json::to_string_pretty(&self.snapshot_settings()) {
            Ok(s) => s,
            Err(e) => {
                *self.backup_result.lock().unwrap() = Some(BackupResult::Exported(Err(e.to_string())));
                return;
            }
        };
        let (slot, ctx) = (self.backup_result.clone(), ctx.clone());
        std::thread::spawn(move || {
            let Some(path) = rfd::FileDialog::new()
                .set_title("Export Solace settings")
                .set_file_name("solace-settings.json")
                .add_filter("JSON", &["json"])
                .save_file()
            else {
                return;
            };
            let res = std::fs::write(&path, json)
                .map(|_| path.file_name().map(|n| n.to_string_lossy().into_owned()).unwrap_or_else(|| "solace-settings.json".to_owned()))
                .map_err(|e| e.to_string());
            *slot.lock().unwrap() = Some(BackupResult::Exported(res));
            ctx.request_repaint();
        });
    }

    pub(super) fn import_settings_dialog(&self, ctx: &egui::Context) {
        let (slot, ctx) = (self.backup_result.clone(), ctx.clone());
        std::thread::spawn(move || {
            let Some(path) = rfd::FileDialog::new()
                .set_title("Import Solace settings")
                .add_filter("JSON", &["json"])
                .pick_file()
            else {
                return;
            };
            let res = std::fs::read_to_string(&path)
                .map_err(|e| e.to_string())
                .and_then(|s| serde_json::from_str::<SettingsBackup>(&s).map_err(|e| e.to_string()));
            *slot.lock().unwrap() = Some(BackupResult::Imported(res));
            ctx.request_repaint();
        });
    }

    pub(super) fn poll_backup(&mut self) {
        let Some(res) = self.backup_result.lock().unwrap().take() else { return };
        match res {
            BackupResult::Exported(Ok(name)) => self.toast(format!("Settings exported to {name}")),
            BackupResult::Exported(Err(e)) => self.toast(format!("Export failed: {e}")),
            BackupResult::Imported(Ok(b)) => {
                self.apply_settings_backup(b);
                self.toast("Settings imported");
            }
            BackupResult::Imported(Err(e)) => self.toast(format!("Import failed: {e}")),
        }
    }
}

/// Safe artwork / media / metadata cache subdirectories under `data_dir`.
const CACHE_DIRS: &[&str] = &["thumbs", "motion", "media-cover", "lyrics-cache", "song-cache"];

fn dir_size(path: &Path) -> u64 {
    let Ok(rd) = std::fs::read_dir(path) else { return 0 };
    let mut total = 0u64;
    for entry in rd.flatten() {
        let p = entry.path();
        if p.is_dir() {
            total += dir_size(&p);
        } else if let Ok(m) = entry.metadata() {
            total += m.len();
        }
    }
    total
}

/// Total size (in bytes) of safe artwork/motion cache directories.
pub fn cache_size(data_dir: &Path) -> u64 {
    CACHE_DIRS.iter().map(|sub| dir_size(&data_dir.join(sub))).sum()
}

/// Delete all files inside safe cache directories (leaves settings, credentials, downloads untouched).
pub fn clear_cache(data_dir: &Path) -> u64 {
    let before = cache_size(data_dir);
    for sub in CACHE_DIRS {
        let dir = data_dir.join(sub);
        if dir.exists() {
            let _ = std::fs::remove_dir_all(&dir);
        }
        if *sub == "thumbs" {
            let _ = std::fs::create_dir_all(&dir);
        }
    }
    before
}

pub fn format_bytes(bytes: u64) -> String {
    const KB: f64 = 1024.0;
    const MB: f64 = 1024.0 * 1024.0;
    const GB: f64 = 1024.0 * 1024.0 * 1024.0;
    let b = bytes as f64;
    if b >= GB {
        format!("{:.2} GB", b / GB)
    } else if b >= MB {
        format!("{:.1} MB", b / MB)
    } else {
        format!("{:.0} KB", (b / KB).ceil())
    }
}

/// Current disk usage of the automatic LRU audio song cache (`song-cache/audio`).
#[derive(Clone, Copy, Debug, Default)]
pub struct AudioCacheUsage {
    pub bytes: u64,
    pub songs: usize,
}

pub fn audio_cache_usage(data_dir: &Path) -> AudioCacheUsage {
    let dir = data_dir.join("song-cache").join("audio");
    let Ok(rd) = std::fs::read_dir(&dir) else { return AudioCacheUsage::default() };
    let mut out = AudioCacheUsage::default();
    for entry in rd.flatten() {
        let p = entry.path();
        if let Ok(m) = entry.metadata()
            && m.is_file()
        {
            out.bytes = out.bytes.saturating_add(m.len());
            if p.extension().and_then(|e| e.to_str()) == Some("bin") {
                out.songs += 1;
            }
        }
    }
    out
}

/// Delete only cached audio song streams (`song-cache/audio`), keeping artwork/lyrics/metadata intact.
pub fn clear_audio_cache(data_dir: &Path) -> u64 {
    let dir = data_dir.join("song-cache").join("audio");
    let before = dir_size(&dir);
    if dir.exists() {
        let _ = std::fs::remove_dir_all(&dir);
    }
    before
}

/// Spawn a lightweight background check for total and audio cache size so Settings never blocks the UI thread.
pub fn refresh_cache_size(
    data_dir: std::path::PathBuf,
    slot: Arc<Mutex<Option<u64>>>,
    audio_slot: Arc<Mutex<Option<AudioCacheUsage>>>,
    ctx: egui::Context,
) {
    std::thread::spawn(move || {
        let total = cache_size(&data_dir);
        let audio = audio_cache_usage(&data_dir);
        *slot.lock().unwrap() = Some(total);
        *audio_slot.lock().unwrap() = Some(audio);
        ctx.request_repaint();
    });
}
