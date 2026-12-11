//! The mini player: the same window, shrunk to a strip with the song, the transport and a
//! seek line, kept above other windows unless unpinned. Ctrl+M or the player bar's
//! button switches; the strip's expand button, its × (which closes the strip, not the app)
//! or a double-click switch back. With lyrics on, the window grows upward by a band the
//! strip's own height and shows the line being sung in it.
//!
//! Each mode keeps its own place: the full window goes back to exactly where it was
//! (maximized again if it was), and the strip reopens where it was last moved. Places
//! are kept in physical pixels with the monitor's scale, so they survive moving between
//! monitors with different scaling. Launching always opens the full window: closed in
//! the mini player, the app saves the full window's place for next time.
//!
//! On Windows the app draws the strip's window buttons itself (see `titlebar`). Elsewhere
//! the system's frame stays, with its own close button, so the strip leaves its out.
//! Keeping on top is up to the window manager (Wayland has no way to ask).

use std::time::Duration;

use egui::{Color32, Pos2, Rect, Sense, Ui, Vec2, ViewportCommand, WindowLevel, pos2, vec2};
use serde::{Deserialize, Serialize};

use super::widgets::{self, icon_at, named, paint_cover, text_at};
use super::{Action, App, fmt_time, glyphs, titlebar};
use crate::theme::{self, icon};

// Decisions that are easy to change.

/// The strip when first opened. It's as tall as its contents; the width goes from
/// `MIN_W` to `MAX_W` by its sides.
pub const SIZE: Vec2 = vec2(400.0, 112.0);
/// The line being sung, when lyrics are on: default band height above/below the strip.
pub const LYR_H: f32 = SIZE.y;
pub const LYR_MIN_H: f32 = 68.0;
pub const LYR_MAX_H: f32 = 220.0;
pub const LYR_SCALE_MIN: f32 = 0.70;
pub const LYR_SCALE_MAX: f32 = 1.50;
pub const OPACITY_MIN: f32 = 0.30;
pub const OPACITY_MAX: f32 = 1.00;
const MIN_W: f32 = 330.0;
const MAX_W: f32 = 720.0;
/// Kept above other windows until unpinned.
const PINNED_BY_DEFAULT: bool = true;
/// From the work area's corner, the first time.
const MARGIN: f32 = 16.0;

/// Transparency mode for the mini player (full window always stays 100% opaque).
#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Serialize, Deserialize)]
pub enum MiniGlass {
    #[default]
    Off,
    /// Whole-window alpha (`WS_EX_LAYERED` on Windows) with optional hover-to-solid.
    Opacity,
    /// Windows 11 DWM Acrylic blur behind translucent glass; falls back to Opacity on Win10 / Low-spec.
    Frosted,
}

impl MiniGlass {
    pub const ALL: [Self; 3] = [Self::Off, Self::Opacity, Self::Frosted];

    pub fn label(self) -> &'static str {
        match self {
            Self::Off => "Off (Solid)",
            Self::Opacity => "Window Opacity",
            Self::Frosted => "Frosted Glass",
        }
    }

    pub fn key(self) -> &'static str {
        match self {
            Self::Off => "off",
            Self::Opacity => "opacity",
            Self::Frosted => "frosted",
        }
    }

    pub fn from_key(s: &str) -> Self {
        match s {
            "opacity" => Self::Opacity,
            "frosted" => Self::Frosted,
            _ => Self::Off,
        }
    }
}

/// Where the mini player lyric band attaches relative to the controls strip.
#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Serialize, Deserialize)]
pub enum MiniLyricPos {
    #[default]
    Top,
    Bottom,
}

impl MiniLyricPos {
    pub fn label(self) -> &'static str {
        match self {
            Self::Top => "Above strip",
            Self::Bottom => "Below strip",
        }
    }

    pub fn key(self) -> &'static str {
        match self {
            Self::Top => "top",
            Self::Bottom => "bottom",
        }
    }

    pub fn from_key(s: &str) -> Self {
        match s {
            "bottom" => Self::Bottom,
            _ => Self::Top,
        }
    }
}

/// Horizontal alignment of lyrics inside the mini player band.
#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Serialize, Deserialize)]
pub enum MiniLyricAlign {
    #[default]
    Center,
    Left,
}

impl MiniLyricAlign {
    pub fn label(self) -> &'static str {
        match self {
            Self::Center => "Center",
            Self::Left => "Left",
        }
    }

    pub fn key(self) -> &'static str {
        match self {
            Self::Center => "center",
            Self::Left => "left",
        }
    }

    pub fn from_key(s: &str) -> Self {
        match s {
            "left" => Self::Left,
            _ => Self::Center,
        }
    }
}

/// The window's height: the strip, with the lyric band over/under it when lyrics are on.
fn height_with(lyrics: bool, band_h: f32) -> f32 {
    if lyrics { SIZE.y + band_h.clamp(LYR_MIN_H, LYR_MAX_H) } else { SIZE.y }
}

/// A strip button's glyph: from the icon font, or one of Apple's own drawn ones.
enum Btn {
    Font(char),
    Raster(&'static [u8]),
}

/// Where a window was: its outer corner in physical pixels, its inner size in points,
/// and the monitor's scale and the app's zoom then (points are that big).
#[derive(Clone, Copy, Debug, PartialEq, Serialize, Deserialize)]
pub struct Place {
    pub x: f32,
    pub y: f32,
    pub w: f32,
    pub h: f32,
    pub scale: f32,
    #[serde(default = "unzoomed")]
    pub zoom: f32,
}

fn unzoomed() -> f32 {
    1.0
}

impl Place {
    /// The window's place now, once the platform has said. Wayland never tells apps
    /// where their windows are (nor lets them move them): there only the size counts.
    fn current(ctx: &egui::Context) -> Option<Place> {
        let ppp = ctx.pixels_per_point();
        let size = ctx.content_rect().size();
        let zoom = ctx.zoom_factor();
        ctx.input(|i| {
            let vp = i.viewport();
            let pos = vp.outer_rect.map_or(Pos2::ZERO, |r| r.min * ppp);
            Some(Place { x: pos.x, y: pos.y, w: size.x, h: size.y, scale: vp.native_pixels_per_point?, zoom })
        })
    }

    fn size(&self) -> Vec2 {
        vec2(self.w, self.h)
    }

    /// Its size in points at the app's zoom now (it may have changed since).
    fn size_at(&self, zoom: f32) -> Vec2 {
        self.size() * (self.zoom / zoom)
    }

    /// The outer rectangle in physical pixels, given the frame around the inside (points).
    fn rect_px(&self, frame: Vec2) -> Rect {
        Rect::from_min_size(pos2(self.x, self.y), (self.size() + frame) * self.scale * self.zoom)
    }

    /// eframe's saved-window format, so a launch after closing in the mini player opens
    /// the full window where it was.
    fn eframe_window(&self, maximized: bool) -> String {
        format!(
            "(normal_geometry:(outer_position_pixels:Some((x:{:?},y:{:?})),scale_factor:{:?},inner_size_points:(x:{:?},y:{:?})),fullscreen:false,maximized:{maximized})",
            self.x, self.y, self.scale, self.w, self.h
        )
    }
}

/// The strip's first place: the bottom right of `area` (physical pixels), clear of its
/// edges, for a window with `frame` (points) around its inside. A point is `scale`
/// times `zoom` pixels.
fn corner_place(area: Rect, frame: Vec2, scale: f32, zoom: f32) -> Place {
    let outer = (SIZE + frame) * scale * zoom;
    let p = area.max - outer - Vec2::splat(MARGIN * scale);
    let p = p.max(area.min);
    Place { x: p.x.round(), y: p.y.round(), w: SIZE.x, h: SIZE.y, scale, zoom }
}

/// A window `size` (points) in the middle of `area` (physical pixels), kept inside it.
fn centered(area: Rect, size: Vec2, frame: Vec2, scale: f32, zoom: f32) -> Place {
    let outer = (size + frame) * scale * zoom;
    let p = (area.center() - outer / 2.0).max(area.min);
    Place { x: p.x.round(), y: p.y.round(), w: size.x, h: size.y, scale, zoom }
}

/// The frame around the window's inside (points): what the platform drew outside the
/// content. Nothing on Windows, where the app draws its own buttons.
fn frame_size(ctx: &egui::Context) -> Vec2 {
    ctx.input(|i| {
        let vp = i.viewport();
        vp.outer_rect.zip(vp.inner_rect).map_or(Vec2::ZERO, |(o, n)| o.size() - n.size())
    })
}

/// What the app can ask about the monitors (the system's; made up in tests).
#[derive(Clone, Copy)]
struct Screens {
    /// Whether some of a rectangle (physical pixels) is on a connected monitor.
    on_a_monitor: fn(Rect) -> bool,
    /// The window's monitor less the taskbar, in physical pixels.
    work_area: fn() -> Option<Rect>,
}

const SYSTEM: Screens = Screens { on_a_monitor: crate::fullscreen::on_a_monitor, work_area: crate::fullscreen::work_area };

/// A remembered strip size, within the limits (they may have changed since). The strip
/// has one height; with lyrics it carries the adjustable lyric band height.
fn clamp_size(p: Place, lyrics: bool) -> Place {
    clamp_size_with(p, lyrics, LYR_H)
}

fn clamp_size_with(p: Place, lyrics: bool, band_h: f32) -> Place {
    Place { w: p.w.clamp(MIN_W, MAX_W), h: height_with(lyrics, band_h), ..p }
}

#[derive(Clone, Copy, Debug, PartialEq)]
enum Step {
    /// Waiting for a maximized full window to come down, so its normal place is known.
    Unmaximize,
    /// Move and resize now.
    Resize,
    /// Moved onto a monitor with another scale: size it once the window has that scale.
    Rescale(Place),
    /// Waiting for the window to reach its new size (None: to be maximized) before the
    /// new layout shows.
    Settle(Option<Vec2>),
}

struct Switch {
    to_mini: bool,
    step: Step,
    since: f64,
    /// The window's size when it began.
    from: Vec2,
}

/// What to draw this frame.
#[derive(Clone, Copy, PartialEq)]
pub enum Layout {
    Full,
    Mini,
    /// Just the background: mid-switch, the window no longer fits the old layout and
    /// doesn't have the new one's size yet.
    Blank,
}

/// The band's page of the lyric: the line it shows, the one it came from, and how far
/// through it the singing is.
#[derive(Default)]
struct Band {
    /// The song these belong to. A new one takes the band without a hand-over.
    id: String,
    /// Where in the lyric the shown line is.
    index: usize,
    cur: Option<Shot>,
    /// Dimmed neighbor lines for 2-line and 3-line mini lyric layouts.
    prev_line: Option<String>,
    next_line: Option<String>,
    /// The line before `cur`, when it started to leave, and how far the singing had got it.
    out: Option<(Shot, f64, f32)>,
    /// When `cur` came in.
    at: f64,
    /// Where the singing is, in milliseconds with the line's offset applied.
    t: f64,
}

/// One lyric line as the band draws it.
struct Shot {
    text: String,
    /// `(first char, chars, start ms, dur ms)` for each timed word. A source that only
    /// times lines gets one entry over the whole line, which then lights whole.
    words: Vec<(usize, usize, f64, f64)>,
}

/// The line being sung, with its place in the lyric and the time it is sung at.
struct Cue {
    id: String,
    index: usize,
    shot: Shot,
    prev_line: Option<String>,
    next_line: Option<String>,
    t: f64,
}

/// How long a line takes to rise away and its successor to rise in.
const RISE: f64 = 0.36;

pub struct Mini {
    /// The strip is showing.
    on: bool,
    pub pinned: bool,
    /// The strip's last place.
    place: Option<Place>,
    /// The full window's, from before it shrank, and whether it was maximized.
    full: Option<(Place, bool)>,
    was_maximized: bool,
    switch: Option<Switch>,
    /// A switch asked for, started once the window is ready.
    wanted: Option<bool>,
    /// When the current layout appeared, for its fade-in.
    shown_at: f64,
    /// The scale the size limits were last sent at: winit keeps them in pixels.
    limits_scale: Option<f32>,
    /// The window level last sent, and when: a topmost strip is re-stamped now and
    /// then, since another window's z-order change can knock it down.
    level: Option<WindowLevel>,
    level_at: f64,
    screens: Screens,
    /// The full window's normal place after coming back maximized, until it's restored down.
    restored_max: Option<Place>,
    /// The strip has the lyric band above it. Session only; it moves the strip, it
    /// doesn't switch to the full window.
    pub lyrics: bool,
    /// What the band button was last asked for. The band itself only shows when the song
    /// has lyrics to fill it, so an ask for a song without any waits for the next one.
    pub lyrics_want: bool,
    /// The band's line, the one it came from, and where in the line the singer is.
    band: Band,
    /// Transparency mode: Off, Window Opacity, or Frosted Glass (Windows 11 Acrylic).
    pub glass: MiniGlass,
    /// Opacity for mini player (`0.30..=1.00`).
    pub opacity: f32,
    /// Gently fade to 100% solid while the pointer hovers the mini player.
    pub solid_on_hover: bool,
    /// Whether native DWM frosted glass is active this frame.
    frosted_on: bool,
    /// Whether the mini player context menu is currently open.
    ctx_menu_open: bool,
    /// Adjustable mini player lyric text scale (`0.70..=1.50`).
    pub lyric_scale: f32,
    /// Adjustable mini player lyric band height in points (`68.0..=220.0`).
    pub lyric_height: f32,
    /// Number of visible lines in mini player lyrics (`1`, `2`, or `3`).
    pub lyric_lines: u8,
    /// Whether the lyric band sits above or below the controls strip.
    pub lyric_pos: MiniLyricPos,
    /// Text alignment inside the mini player lyric band.
    pub lyric_align: MiniLyricAlign,
}

impl Mini {
    pub fn load(get: impl Fn(&str) -> Option<String>) -> Self {
        let lyric_height = get("mini_lyric_height").and_then(|v| v.parse::<f32>().ok()).unwrap_or(LYR_H).clamp(LYR_MIN_H, LYR_MAX_H);
        Mini {
            on: false,
            pinned: get("mini_pinned").map_or(PINNED_BY_DEFAULT, |v| v == "1"),
            place: get("mini_window").and_then(|v| serde_json::from_str(&v).ok()).map(|p| clamp_size_with(p, false, lyric_height)),
            full: None,
            was_maximized: false,
            switch: None,
            wanted: None,
            shown_at: f64::NEG_INFINITY,
            limits_scale: None,
            level: None,
            level_at: f64::NEG_INFINITY,
            screens: SYSTEM,
            restored_max: None,
            lyrics: false,
            lyrics_want: false,
            band: Band::default(),
            glass: get("mini_glass").as_deref().map(MiniGlass::from_key).unwrap_or_default(),
            opacity: get("mini_opacity").and_then(|v| v.parse::<f32>().ok()).unwrap_or(0.78).clamp(OPACITY_MIN, OPACITY_MAX),
            solid_on_hover: get("mini_solid_hover").map_or(true, |v| v == "1"),
            frosted_on: false,
            ctx_menu_open: false,
            lyric_scale: get("mini_lyric_scale").and_then(|v| v.parse::<f32>().ok()).unwrap_or(1.0).clamp(LYR_SCALE_MIN, LYR_SCALE_MAX),
            lyric_height,
            lyric_lines: get("mini_lyric_lines").and_then(|v| v.parse::<u8>().ok()).unwrap_or(1).clamp(1, 3),
            lyric_pos: get("mini_lyric_pos").as_deref().map(MiniLyricPos::from_key).unwrap_or_default(),
            lyric_align: get("mini_lyric_align").as_deref().map(MiniLyricAlign::from_key).unwrap_or_default(),
        }
    }

    pub fn save(&self, storage: &mut dyn eframe::Storage) {
        storage.set_string("mini_pinned", if self.pinned { "1" } else { "0" }.into());
        storage.set_string("mini_glass", self.glass.key().into());
        storage.set_string("mini_opacity", format!("{:.2}", self.opacity.clamp(OPACITY_MIN, OPACITY_MAX)));
        storage.set_string("mini_solid_hover", if self.solid_on_hover { "1" } else { "0" }.into());
        storage.set_string("mini_lyric_scale", format!("{:.2}", self.lyric_scale.clamp(LYR_SCALE_MIN, LYR_SCALE_MAX)));
        storage.set_string("mini_lyric_height", format!("{:.1}", self.lyric_height.clamp(LYR_MIN_H, LYR_MAX_H)));
        storage.set_string("mini_lyric_lines", self.lyric_lines.clamp(1, 3).to_string());
        storage.set_string("mini_lyric_pos", self.lyric_pos.key().into());
        storage.set_string("mini_lyric_align", self.lyric_align.key().into());
        if let Some(p) = &self.place {
            storage.set_string("mini_window", serde_json::to_string(p).unwrap_or_default());
        }
    }

    /// Whether native DWM frosted glass is active this frame (transparent swapchain clear).
    pub fn frosted_active(&self) -> bool {
        self.frosted_on
    }

    /// Apply mini player window transparency / frosted glass; restores 100% opaque on full window.
    pub fn apply_glass(&mut self, ctx: &egui::Context, mini_layout: bool, low_spec: bool) {
        let dark = !theme::light();
        if !mini_layout || self.glass == MiniGlass::Off {
            crate::fullscreen::set_frosted(false, dark);
            crate::fullscreen::set_opacity(None);
            self.frosted_on = false;
            return;
        }
        let over = ctx.input(|i| i.pointer.hover_pos()).is_some_and(|p| ctx.content_rect().contains(p)) || self.ctx_menu_open;
        let hover_t = theme::anim_bool(ctx, "mini-glass-hover", over, 0.16);
        let base = self.opacity.clamp(OPACITY_MIN, OPACITY_MAX);
        let eff = if self.solid_on_hover { base + (1.0 - base) * hover_t } else { base };
        match self.glass {
            MiniGlass::Off => {
                crate::fullscreen::set_frosted(false, dark);
                crate::fullscreen::set_opacity(None);
                self.frosted_on = false;
            }
            MiniGlass::Opacity => {
                crate::fullscreen::set_frosted(false, dark);
                self.frosted_on = false;
                crate::fullscreen::set_opacity(Some((eff * 255.0).round() as u8));
            }
            MiniGlass::Frosted => {
                if !low_spec && crate::fullscreen::set_frosted(true, dark) {
                    crate::fullscreen::set_opacity(None);
                    self.frosted_on = true;
                } else {
                    // Graceful fallback on Windows 10, Linux/macOS, or Low-spec mode.
                    crate::fullscreen::set_frosted(false, dark);
                    self.frosted_on = false;
                    crate::fullscreen::set_opacity(Some((eff * 255.0).round() as u8));
                }
            }
        }
    }

    /// Update the lyric band height (clamped) and resize the mini window if lyrics are open.
    pub fn set_lyric_height(&mut self, ctx: &egui::Context, new_h: f32) {
        let clamped = new_h.clamp(LYR_MIN_H, LYR_MAX_H);
        let delta = clamped - self.lyric_height;
        self.lyric_height = clamped;
        if self.showing() && self.lyrics && delta.abs() >= 0.5 {
            let frame = frame_size(ctx);
            if let Some(here) = Place::current(ctx).or(self.place) {
                let shift_y = if self.lyric_pos == MiniLyricPos::Top { -delta * here.scale * here.zoom } else { 0.0 };
                let mut target = clamp_size_with(Place { y: here.y + shift_y, ..here }, true, clamped);
                if let Some(area) = (self.screens.work_area)() {
                    let outer = (target.size() + frame) * target.scale * target.zoom;
                    let keep = |p: f32, size: f32, a: f32, b: f32| p.clamp(a.max(b - size), b.max(a));
                    target.x = keep(target.x, outer.x, area.min.x, area.max.x);
                    target.y = keep(target.y, outer.y, area.min.y, area.max.y);
                }
                self.place = Some(target);
                self.limits(ctx, true);
                ctx.send_viewport_cmd(ViewportCommand::OuterPosition(pos2(target.x, target.y) / ctx.pixels_per_point()));
                ctx.send_viewport_cmd(ViewportCommand::InnerSize(target.size_at(ctx.zoom_factor())));
                ctx.request_repaint();
            }
        }
    }

    /// Ask for the strip (true) or the full window; started by [`Mini::take_request`].
    pub fn request(&mut self, on: bool) {
        self.wanted = Some(on);
    }

    /// The switch to start now, if any (not while one runs).
    pub fn take_request(&mut self) -> Option<bool> {
        if self.switch.is_some() {
            return None;
        }
        self.wanted.take()
    }

    /// Where it's headed once queued switches are done: what Ctrl+M flips.
    pub fn target(&self) -> bool {
        self.wanted.unwrap_or_else(|| self.active())
    }

    /// The strip is showing or on its way.
    pub fn active(&self) -> bool {
        self.switch.as_ref().map_or(self.on, |s| s.to_mini)
    }

    /// The strip is showing, or the window is switching either way: the full window's
    /// pages and now playing aren't up.
    pub fn busy(&self) -> bool {
        self.on || self.switch.is_some()
    }

    /// The strip is showing (not mid-switch).
    pub fn showing(&self) -> bool {
        self.on && self.switch.is_none()
    }

    /// The old layout stays until the window starts changing size.
    pub fn layout(&self, ctx: &egui::Context) -> Layout {
        match &self.switch {
            Some(sw) if (ctx.content_rect().size() - sw.from).length() > 1.0 => Layout::Blank,
            _ if self.on => Layout::Mini,
            _ => Layout::Full,
        }
    }

    /// The full window's place in eframe's format, while eframe's own would be wrong: with
    /// the strip up or on its way back (eframe's is the strip's), and while the full window
    /// is still maximized after it (eframe took the strip's as its normal size).
    pub fn full_window(&self) -> Option<String> {
        if self.active() || self.switch.is_some() {
            return self.full.map(|(p, max)| p.eframe_window(max));
        }
        self.restored_max.map(|p| p.eframe_window(true))
    }

    /// The new layout fades in from `base` (the background's own colour): drawn over
    /// everything, since pages and popups paint on layers of their own.
    pub fn fade_in(&self, ctx: &egui::Context, now: f64, base: Color32) {
        let t = ((now - self.shown_at) / 0.18).clamp(0.0, 1.0) as f32;
        if t >= 1.0 {
            return;
        }
        ctx.request_repaint();
        let layer = egui::LayerId::new(egui::Order::Tooltip, egui::Id::unique("mini-fade"));
        ctx.layer_painter(layer).rect_filled(ctx.content_rect(), 0.0, base.gamma_multiply(1.0 - theme::ease_out(t)));
    }

    /// Switch to the strip or back. The full window leaves full screen first (the caller's).
    pub fn toggle(&mut self, ctx: &egui::Context, now: f64) {
        if self.switch.is_some() {
            return;
        }
        let to_mini = !self.on;
        let mut step = Step::Resize;
        if to_mini {
            self.was_maximized = ctx.input(|i| i.viewport().maximized == Some(true));
            if self.was_maximized {
                ctx.send_viewport_cmd(ViewportCommand::Maximized(false));
                step = Step::Unmaximize;
            }
        }
        self.switch = Some(Switch { to_mini, step, since: now, from: ctx.content_rect().size() });
        ctx.request_repaint();
    }

    pub fn set_pinned(&mut self, ctx: &egui::Context, on: bool) {
        self.pinned = on;
        self.apply_level(ctx);
    }

    /// Push the level the current mode asks for. A pinned strip is re-stamped every
    /// couple of seconds: raising another window can drop it out of the topmost band.
    fn apply_level(&mut self, ctx: &egui::Context) {
        let want = if self.active() && self.pinned { WindowLevel::AlwaysOnTop } else { WindowLevel::Normal };
        let now = ctx.input(|i| i.time);
        let since = now - self.level_at;
        let stale = want == WindowLevel::AlwaysOnTop && since > 2.0;
        if self.level == Some(want) && !stale {
            // Wake for the next re-stamp even when nothing else is animating.
            if want == WindowLevel::AlwaysOnTop {
                ctx.request_repaint_after(Duration::from_secs_f64((2.0 - since).max(0.2)));
            }
            return;
        }
        self.level = Some(want);
        self.level_at = now;
        // Windows stamps the style itself: winit posts its change to the window's thread
        // (`SWP_ASYNCWINDOWPOS`) and can lose it, which is what made the pin look dead.
        // Elsewhere that is the only way.
        if !crate::fullscreen::set_topmost(want == WindowLevel::AlwaysOnTop) {
            ctx.send_viewport_cmd(ViewportCommand::WindowLevel(want));
        }
    }

    /// Once a frame: drive a switch, note the strip's place, keep the size limits right.
    pub fn tick(&mut self, ctx: &egui::Context, now: f64) {
        let scale = ctx.input(|i| i.viewport().native_pixels_per_point);
        // winit keeps the limits in pixels: again after a move to another scale or a zoom.
        if self.limits_scale.is_some_and(|s| s != ctx.pixels_per_point()) && self.switch.is_none() {
            self.limits(ctx, self.on);
        }
        if self.restored_max.is_some() && self.switch.is_none() && ctx.input(|i| i.viewport().maximized == Some(false)) {
            self.restored_max = None;
        }
        // The strip keeps the level its pin asks for; the full window never stays on top.
        self.apply_level(ctx);
        let (minimized, maximized) = ctx.input(|i| (i.viewport().minimized == Some(true), i.viewport().maximized == Some(true)));
        // Win+Up or a drag onto the screen's top edge: the strip has one height.
        if self.showing() && maximized && !minimized {
            ctx.send_viewport_cmd(ViewportCommand::Maximized(false));
        }
        // Minimized, the platform says no place (and the strip's isn't one maximized).
        if self.showing()
            && !minimized
            && !maximized
            && let Some(p) = Place::current(ctx).filter(|p| p.w >= MIN_W - 1.0)
        {
            if self.lyrics {
                let band_h = (p.h - SIZE.y).clamp(LYR_MIN_H, LYR_MAX_H);
                if (band_h - self.lyric_height).abs() >= 1.0 {
                    self.lyric_height = band_h;
                }
            }
            self.place = Some(clamp_size_with(p, self.lyrics, self.lyric_height));
        }
        let Some(sw) = &mut self.switch else { return };
        ctx.request_repaint_after(Duration::from_millis(16));
        let waited = now - sw.since;
        let to_mini = sw.to_mini;
        let next = match sw.step {
            Step::Unmaximize => {
                let down = ctx.input(|i| i.viewport().maximized != Some(true));
                // Its normal place, at once: closing before the next step still saves it.
                if down {
                    self.full = Place::current(ctx).map(|p| (p, true));
                }
                (down || waited > 0.5).then_some(Step::Resize)
            }
            Step::Resize => Some(self.resize(ctx, to_mini)),
            Step::Rescale(target) => (scale.is_some_and(|s| (s - target.scale).abs() < 0.01) || waited > 0.6).then(|| {
                self.limits(ctx, to_mini);
                let size = target.size_at(ctx.zoom_factor());
                ctx.send_viewport_cmd(ViewportCommand::InnerSize(size));
                Step::Settle(Some(size))
            }),
            Step::Settle(size) => {
                let done = match size {
                    Some(size) => (ctx.content_rect().size() - size).length() < 2.0,
                    None => ctx.input(|i| i.viewport().maximized == Some(true)),
                };
                if done || waited > 0.4 {
                    log::info!("{}: {:?}{}", if to_mini { "mini player" } else { "full window" }, Place::current(ctx), if done { "" } else { " (timed out)" });
                    self.on = to_mini;
                    if !to_mini {
                        self.restored_max = self.full.take().filter(|(_, max)| *max).map(|(p, _)| p);
                    }
                    self.switch = None;
                    self.shown_at = now;
                    return;
                }
                None
            }
        };
        if let (Some(step), Some(sw)) = (next, &mut self.switch) {
            sw.step = step;
            sw.since = now;
        }
    }

    /// Whether a place is (at least partly) on a connected monitor. Test runs live off-screen.
    fn visible(&self, p: Place, frame: Vec2) -> bool {
        // Its top middle, where it can be grabbed: a sliver on screen isn't enough.
        let r = p.rect_px(frame);
        let grip = Rect::from_center_size(pos2(r.center().x, r.top() + 12.0 * p.scale), vec2(r.width().min(120.0 * p.scale), 16.0 * p.scale));
        std::env::var_os("YTM_BACKGROUND").is_some() || (self.screens.on_a_monitor)(grip)
    }

    /// Move and size the window for the new mode; the step to wait in after.
    fn resize(&mut self, ctx: &egui::Context, to_mini: bool) -> Step {
        let now_place = Place::current(ctx);
        let frame = ctx.input(|i| {
            let vp = i.viewport();
            vp.outer_rect.zip(vp.inner_rect).map_or(Vec2::ZERO, |(o, i)| o.size() - i.size())
        });
        if to_mini {
            self.full = now_place.map(|p| (p, self.was_maximized));
            let target = match (self.place, now_place) {
                // Test runs stay off-screen, where they are; YTM_MINI_W tries other widths.
                (_, Some(here)) if std::env::var_os("YTM_BACKGROUND").is_some() => {
                    let w = std::env::var("YTM_MINI_W").ok().and_then(|w| w.parse().ok()).unwrap_or(SIZE.x);
                    clamp_size_with(Place { w, ..here }, self.lyrics, self.lyric_height)
                }
                (Some(p), _) if self.visible(p, frame) => clamp_size_with(p, self.lyrics, self.lyric_height),
                (_, here) => {
                    let scale = here.map_or(1.0, |h| h.scale);
                    // Not Windows: the bottom right of the full window, where the player bar was.
                    let area = (self.screens.work_area)()
                        .or_else(|| here.map(|h| h.rect_px(frame)))
                        .unwrap_or(Rect::from_min_size(Pos2::ZERO, SIZE * scale));
                    clamp_size_with(corner_place(area, frame, scale, ctx.zoom_factor()), self.lyrics, self.lyric_height)
                }
            };
            self.apply_level(ctx);
            self.go(ctx, target, false, true)
        } else {
            if let Some(p) = now_place {
                self.place = Some(clamp_size_with(p, self.lyrics, self.lyric_height));
            }
            self.apply_level(ctx);
            // Kept until the window has settled: a save meanwhile still writes it.
            match self.full {
                Some((p, max)) if self.visible(p, frame) => self.go(ctx, p, max, false),
                // Its monitor is gone: its size, in the middle of the strip's monitor.
                full => {
                    let zoom = ctx.zoom_factor();
                    let size = full.map_or(Vec2::from(crate::DEFAULT_SIZE), |(p, _)| p.size_at(zoom));
                    let max = full.is_some_and(|(_, max)| max);
                    match ((self.screens.work_area)(), now_place) {
                        (Some(area), Some(here)) => {
                            // Its new place is the one to save (and restore down to).
                            let target = centered(area, size, frame, here.scale, zoom);
                            self.full = Some((target, max));
                            self.go(ctx, target, max, false)
                        }
                        _ => {
                            self.limits(ctx, false);
                            ctx.send_viewport_cmd(ViewportCommand::InnerSize(size));
                            Step::Settle(Some(size))
                        }
                    }
                }
            }
        }
    }

    /// Move first, then the limits (changing them can resize the window at once, which
    /// could carry it onto another monitor before the move), then the size.
    fn go(&mut self, ctx: &egui::Context, target: Place, maximize: bool, mini: bool) -> Step {
        let ppp = ctx.pixels_per_point();
        ctx.send_viewport_cmd(ViewportCommand::OuterPosition(pos2(target.x, target.y) / ppp));
        self.limits(ctx, mini);
        let scale = ctx.input(|i| i.viewport().native_pixels_per_point);
        if scale.is_some_and(|s| (s - target.scale).abs() >= 0.01) && !maximize {
            // Points mean another size there: wait for the move to land.
            return Step::Rescale(target);
        }
        let size = target.size_at(ctx.zoom_factor());
        ctx.send_viewport_cmd(ViewportCommand::InnerSize(size));
        if maximize {
            ctx.send_viewport_cmd(ViewportCommand::Maximized(true));
            return Step::Settle(None);
        }
        Step::Settle(Some(size))
    }

    /// The window's size limits for a mode. Shrinking sets them first, so the full
    /// window's minimum doesn't hold the strip up. With lyrics the band height is resizable
    /// between `LYR_MIN_H` and `LYR_MAX_H`.
    fn limits(&mut self, ctx: &egui::Context, mini: bool) {
        if mini {
            if self.lyrics {
                ctx.send_viewport_cmd(ViewportCommand::MinInnerSize(vec2(MIN_W, SIZE.y + LYR_MIN_H)));
                ctx.send_viewport_cmd(ViewportCommand::MaxInnerSize(vec2(MAX_W, SIZE.y + LYR_MAX_H)));
            } else {
                ctx.send_viewport_cmd(ViewportCommand::MinInnerSize(vec2(MIN_W, SIZE.y)));
                ctx.send_viewport_cmd(ViewportCommand::MaxInnerSize(vec2(MAX_W, SIZE.y)));
            }
        } else {
            ctx.send_viewport_cmd(ViewportCommand::MaxInnerSize(Vec2::INFINITY));
            ctx.send_viewport_cmd(ViewportCommand::MinInnerSize(Vec2::from(crate::MIN_SIZE)));
        }
        self.limits_scale = Some(ctx.pixels_per_point());
    }

    /// Open or close the lyric band. When positioned on top, the window grows upward and
    /// shrinks back; when positioned on the bottom, it grows downward.
    pub fn set_lyrics(&mut self, ctx: &egui::Context, on: bool) {
        if self.lyrics == on || self.switch.is_some() {
            return;
        }
        self.lyrics = on;
        let frame = frame_size(ctx);
        let here = Place::current(ctx).or(self.place).unwrap_or_else(|| {
            let area = (self.screens.work_area)().unwrap_or(Rect::from_min_size(Pos2::ZERO, SIZE * ctx.pixels_per_point()));
            corner_place(area, frame, ctx.pixels_per_point(), ctx.zoom_factor())
        });
        let band_pt = self.lyric_height.clamp(LYR_MIN_H, LYR_MAX_H);
        let band = band_pt * here.scale * here.zoom;
        let dy = if self.lyric_pos == MiniLyricPos::Top {
            if on { -band } else { band }
        } else {
            0.0
        };
        let mut target = clamp_size_with(Place { y: here.y + dy, ..here }, on, band_pt);
        if let Some(area) = (self.screens.work_area)() {
            // Taller or shorter than before: keep its grip on the monitor.
            let outer = (target.size() + frame) * target.scale * target.zoom;
            let keep = |p: f32, size: f32, a: f32, b: f32| p.clamp(a.max(b - size), b.max(a));
            target.x = keep(target.x, outer.x, area.min.x, area.max.x);
            target.y = keep(target.y, outer.y, area.min.y, area.max.y);
        }
        self.place = Some(target);
        self.limits(ctx, true);
        ctx.send_viewport_cmd(ViewportCommand::OuterPosition(pos2(target.x, target.y) / ctx.pixels_per_point()));
        ctx.send_viewport_cmd(ViewportCommand::InnerSize(target.size_at(ctx.zoom_factor())));
        ctx.request_repaint();
    }

    /// The band's button: asks for the band, or takes the ask back. Whether the window
    /// actually grows is [`Mini::sync_lyrics`]'s call — a song with nothing timed has no
    /// band to show, and the ask carries over to the next one that does.
    pub fn toggle_lyrics(&mut self) {
        self.lyrics_want = !self.lyrics_want;
    }

    /// Keep the window's shape in step with what the song can fill the band with: a song
    /// without lyrics drops back to the plain strip, and the band returns by itself for
    /// the next song that has them.
    pub fn sync_lyrics(&mut self, ctx: &egui::Context, available: bool) {
        let on = self.lyrics_want && available;
        if on != self.lyrics {
            self.set_lyrics(ctx, on);
        }
    }
}

/// The strip: cover, title and artists, like / previous / play / next / volume, a seek
/// line along the bottom, full window / lyrics / close at the top right, and the pin alone
/// at the top left.
pub fn strip(app: &mut App, ui: &mut Ui, now: f64) {
    let ctx = ui.ctx().clone();
    let r = ctx.content_rect();
    // The corners the buttons live in: a press there is the button's, never the window's.
    // A strip that slid away under the pointer turns the click into a drag and loses it,
    // which is how the pin came to look like a button that moves the player.
    let count = if titlebar::custom() { 3.0 } else { 2.0 };
    let corners = [
        Rect::from_min_max(r.min + vec2(2.0, 2.0), r.min + vec2(38.0, 38.0)),
        Rect::from_min_max(pos2(r.right() - 8.0 - 30.0 * count, r.top()), pos2(r.right(), r.top() + 40.0)),
    ];
    // Its background moves the window; a double-click goes back to the full window;
    // right-click opens quick transparency & lyrics adjustments.
    let drag = titlebar::drag_strip(ui, r, "mini", &corners);
    if drag.double_clicked() {
        app.actions.push(Action::Mini(false));
    }
    app.mini.ctx_menu_open = egui::Popup::is_id_open(&ctx, egui::Popup::default_response_id(&drag));
    egui::Popup::context_menu(&drag).show(|ui| {
        mini_context_menu(app, ui, &ctx);
    });
    let over_strip = ctx.input(|i| i.pointer.hover_pos()).is_some_and(|p| r.contains(p));
    let radius = theme::thumb_radius() + 1.0;
    if app.mini.frosted_on {
        let hover_t = theme::anim_bool(&ctx, "mini-glass-hover", over_strip, 0.16);
        let tint = (app.mini.opacity * 0.56).clamp(0.18, 0.72) + if app.mini.solid_on_hover { 0.18 * hover_t } else { 0.0 };
        ui.painter().rect_filled(r, radius, theme::panel(tint.min(0.86)));
        ui.painter().rect_stroke(r.shrink(0.5), radius, egui::Stroke::new(1.0, theme::glass(0.22)), egui::StrokeKind::Inside);
    } else {
        ui.painter().rect_filled(r, radius, theme::panel(0.62));
    }

    // An Automix handoff keeps the outgoing song here until the next one is louder.
    let hold = app.mix_hold().is_some();
    let track = if hold { app.shown().cloned() } else { app.current().cloned() };
    let pad = 12.0;
    // With lyrics on, the window shows a resizable lyric band above or below the strip.
    // A song with nothing timed has no band to show, so the ask waits for the next one that does.
    let timed = !app.no_lyrics();
    app.mini.sync_lyrics(&ctx, timed);
    let side = app.mini.lyrics;
    let want = app.mini.lyrics_want;
    let band_h = (r.height() - SIZE.y).clamp(LYR_MIN_H, LYR_MAX_H);
    let (band, col) = if side {
        match app.mini.lyric_pos {
            MiniLyricPos::Top => (
                Rect::from_min_max(r.min, pos2(r.right(), r.top() + band_h)),
                Rect::from_min_max(pos2(r.left(), r.top() + band_h), r.max),
            ),
            MiniLyricPos::Bottom => (
                Rect::from_min_max(pos2(r.left(), r.top() + SIZE.y), r.max),
                Rect::from_min_max(r.min, pos2(r.right(), r.top() + SIZE.y)),
            ),
        }
    } else {
        (r, r)
    };
    let art = Rect::from_min_size(col.min + Vec2::splat(pad), Vec2::splat(col.height() - 2.0 * pad - 4.0));
    match &track {
        Some(t) => paint_cover(ui, art, &t.thumbs, theme::thumb_radius() + 1.0, 1.0),
        None => {
            ui.painter().rect_filled(art, theme::thumb_radius() + 1.0, theme::glass(0.08));
            icon_at(ui, art.center(), icon::MUSIC, 28.0, theme::text_faint());
        }
    }
    // Apple's motion sleeve, over the still until its first frame arrives.
    if let Some(t) = &track
        && let Some(album) = t.album.as_ref().map(|a| a.name.clone()).filter(|a| !a.is_empty())
    {
        let artist = t.artists.first().map(|a| a.name.clone()).unwrap_or_else(|| t.artist_line());
        let px = (art.width() * ctx.pixels_per_point()).round().max(256.0) as u32;
        app.apple_cover(&album, &artist, Some(&t.title));
        if let Some(s) = app.apple_sprite(&ctx, &album, &artist, Some(&t.title), px) {
            widgets::paint_motion(ui, art, theme::thumb_radius() + 1.0, &s);
        }
    }

    // Title and artists.
    let x0 = art.right() + 12.0;
    let x1 = col.right() - 10.0;
    let text_w = (x1 - x0).max(20.0);
    let ty = art.top() + 1.0;
    let (title, artists) = match &track {
        Some(t) => (t.title.clone(), t.artists.iter().map(|a| a.name.as_str()).collect::<Vec<_>>().join(", ")),
        None => ("Nothing playing".to_owned(), String::new()),
    };
    let tr = text_at(ui, pos2(x0, ty), &title, theme::semibold(14.5), theme::text(), text_w);
    if let Some(t) = &track {
        named(ui.interact(tr, ui.scope_id().with("mini-title"), Sense::hover()), &t.title).on_hover_text(&t.title);
    }
    let ar = text_at(ui, pos2(x0, ty + 21.0), &artists, theme::regular(12.5), theme::text_dim(), text_w);
    // The quality glyph follows the artists, centred on their line, when there's room.
    let bw = super::nowplaying::audio_badge_icon_width(app, true);
    if bw > 0.0 && ar.right() + 8.0 + bw <= x1 {
        super::nowplaying::audio_badge_icon(app, ui, pos2(ar.right() + 8.0 + bw / 2.0, ar.center().y), true);
    }

    // Top right: full window, lyrics and close. They show while the pointer is on the strip
    // (or one of them has the keyboard), over a backdrop, so the title has the whole width.
    // The pin has its own corner — see below.
    let scope = ui.scope_id();
    // By a key, not the label: the pin's changes, and its focus has to stay.
    let btn_id = move |key: &str| scope.with(("mini-btn", key));
    let focused = ctx.memory(|m| m.focused()).is_some_and(|f| ["close", "full", "pin", "lyrics"].iter().any(|k| btn_id(k) == f));
    let over = ctx.input(|i| i.pointer.hover_pos()).is_some_and(|p| r.contains(p));
    let reveal = theme::anim_bool(&ctx, "mini-btns", over || focused, 0.15);
    let backdrop = Rect::from_min_max(pos2(r.right() - 6.0 - 30.0 * count - 2.0, r.top() + 2.0), pos2(r.right() - 2.0, r.top() + 38.0));
    // Opaque, so the title under it fades out instead of showing through.
    let pill = theme::lerp_color(super::shell::base_color(app), if theme::light() { Color32::WHITE } else { Color32::BLACK }, 0.55);
    ui.painter().rect_filled(backdrop, 9.0, pill.gamma_multiply(reveal));
    let mut bx = r.right() - 6.0;
    let mut top_btn = |ui: &mut Ui, glyph: Btn, key: &str, name: &str, close: bool, on: bool| -> bool {
        let b = Rect::from_min_size(pos2(bx - 28.0, r.top() + 6.0), Vec2::splat(28.0));
        bx -= 30.0;
        let resp = ui.interact(b, btn_id(key), Sense::click());
        let resp = named(resp, name).on_hover_text(name).on_hover_cursor(egui::CursorIcon::PointingHand);
        let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.12);
        let down = resp.is_pointer_button_down_on();
        if h > 0.0 {
            let fill = if close { Color32::from_rgb(0xC4, 0x2B, 0x1C).gamma_multiply(h) } else { theme::glass(if down { 0.16 } else { 0.10 } * h) };
            ui.painter().rect_filled(b, 6.0, fill.gamma_multiply(reveal));
        }
        // Everything fades with the pointer, whether or not the button is engaged: an
        // engaged one says so by its colour while the pointer is on it.
        let show = reveal;
        let idle = if on { theme::text() } else { theme::text_dim() };
        let fg = theme::lerp_color(idle, if close { Color32::WHITE } else { theme::text() }, h);
        let size = if down { 13.0 } else { 14.0 };
        match glyph {
            Btn::Font(c) => {
                icon_at(ui, b.center(), c, size, fg.gamma_multiply(show));
            }
            Btn::Raster(p) => glyphs::draw(ui, b.center(), 1.2 * size, p, fg.gamma_multiply(show)),
        }
        if resp.has_focus() {
            ui.painter().rect_stroke(b.shrink(1.0), 6.0, egui::Stroke::new(1.5, theme::text()), egui::StrokeKind::Inside);
        }
        // A click that landed on the button counts even before the reveal finishes;
        // only a press the drag area already claimed stays a window move.
        resp.clicked() && (show > 0.5 || resp.has_focus() || resp.hovered())
    };
    // The system's frame has its own close button. The strip's × closes the strip: back to
    // the full window, never the app.
    if titlebar::custom() && top_btn(ui, Btn::Font(icon::X), "close", "Close mini player", true, false) {
        app.actions.push(Action::Mini(false));
    }
    if top_btn(ui, Btn::Font(icon::MAXIMIZE_2), "full", "Full window (Ctrl+M)", false, false) {
        app.actions.push(Action::Mini(false));
    }
    if top_btn(ui, Btn::Raster(glyphs::LYRICS), "lyrics", if want { "Hide lyrics" } else { "Lyrics" }, false, want) {
        app.mini.toggle_lyrics();
    }

    // The pin, alone in the strip's top-left corner and on a layer above it: the whole strip
    // is a drag area that moves the window, and a press it takes never reaches the button.
    // A layer of its own takes the press first, so clicking the pin only pins.
    let pinned = app.mini.pinned;
    let at = r.min + vec2(6.0, 6.0);
    let mut pin_clicked = false;
    egui::Area::new(scope.with("mini-pin")).order(egui::Order::Middle).fixed_pos(at).show(&ctx, |ui| {
        let back = Rect::from_min_max(at - Vec2::splat(4.0), at + vec2(32.0, 32.0));
        ui.painter().rect_filled(back, 9.0, pill.gamma_multiply(reveal));
        let b = Rect::from_min_size(at, Vec2::splat(28.0));
        let resp = ui.interact(b, btn_id("pin"), Sense::click());
        let name = if pinned { "Stop keeping on top" } else { "Keep on top" };
        let resp = named(resp, name).on_hover_text(name).on_hover_cursor(egui::CursorIcon::PointingHand);
        let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.12);
        if h > 0.0 {
            ui.painter().rect_filled(b, 6.0, theme::glass(0.10 * h).gamma_multiply(reveal));
        }
        let fg = theme::lerp_color(theme::text_dim(), theme::text(), if pinned { 1.0 } else { h });
        // The glyph is what the click does: pinned, it offers to come off the top.
        icon_at(ui, b.center(), if pinned { icon::PIN_OFF } else { icon::PIN }, 14.0, fg.gamma_multiply(reveal));
        if resp.has_focus() {
            ui.painter().rect_stroke(b.shrink(1.0), 6.0, egui::Stroke::new(1.5, theme::text()), egui::StrokeKind::Inside);
        }
        pin_clicked = resp.clicked() && (reveal > 0.5 || resp.has_focus() || resp.hovered());
    });
    if pin_clicked {
        app.mini.set_pinned(&ctx, !pinned);
    }

    // One group, centred under the text: like, previous, play, next, volume. Hovering
    // the volume slides a volume track over the group, as the player bar's does.
    let cy = art.bottom() - 17.0;
    let cx = (x0 + x1) / 2.0;
    let enabled = track.is_some();
    let vol = app.audio.volume();
    let vpos = pos2(cx + 88.0, cy);
    let vhit = Rect::from_center_size(vpos, Vec2::splat(32.0));
    let slider = Rect::from_min_max(pos2(cx - 88.0, cy - 10.0), pos2(cx + 58.0, cy + 10.0));
    let open_id = ui.scope_id().with("mini-vol-open");
    let was_open = ui.data(|d| d.get_temp::<bool>(open_id).unwrap_or(false));
    // Pointer position, not `rect_contains_pointer`: layers above the mini player's own
    // (window chrome, the drag regions) would otherwise hide the pointer from it.
    let hover = |r: Rect| ui.input(|i| i.pointer.hover_pos()).is_some_and(|p| r.contains(p));
    let vol_band = Rect::from_min_max(pos2(slider.left() - 4.0, cy - 14.0), pos2(vhit.right(), cy + 14.0));
    let open = hover(vhit) || ui.rect_contains_pointer(vhit) || (was_open && (hover(vol_band) || ui.input(|i| i.pointer.any_down())));
    ui.data_mut(|d| d.insert_temp(open_id, open));
    if open != was_open {
        ctx.request_repaint();
    }
    let reveal = theme::anim_bool(&ctx, "mini-vol-reveal", open, 0.15);
    if reveal < 0.5 {
        // The same glyphs the player bar draws, a size down.
        let small = |ui: &mut Ui, c: Pos2, key: &str, glyph: &'static [u8], name: &str| -> bool {
            let b = Rect::from_center_size(c, Vec2::splat(34.0));
            let resp = ui.interact(b, ui.scope_id().with(("mini-t", key)), Sense::click());
            let resp = named(resp, name).on_hover_text(name).on_hover_cursor(egui::CursorIcon::PointingHand);
            let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.15);
            glyphs::draw(ui, c, 20.0, glyph, theme::lerp_color(theme::text_dim(), theme::text(), h));
            resp.clicked()
        };
        if small(ui, pos2(cx - 44.0, cy), "prev", glyphs::PREVIOUS, "Previous") && enabled {
            app.prev();
        }
        if small(ui, pos2(cx + 44.0, cy), "next", glyphs::NEXT, "Next") && enabled {
            app.next();
        }
        let playing = app.playing();
        let pr = Rect::from_center_size(pos2(cx, cy), Vec2::splat(40.0));
        let presp = named(ui.interact(pr, ui.scope_id().with("mini-play"), Sense::click()), if playing { "Pause" } else { "Play" }).on_hover_cursor(egui::CursorIcon::PointingHand);
        let ph = theme::anim_bool(&ctx, presp.id.with("h"), presp.hovered(), 0.15);
        let c = pr.center();
        let morph = theme::anim_bool(&ctx, "mini-play-morph", playing || app.buffering, 0.18);
        let fg = theme::lerp_color(theme::text_dim(), theme::text(), 0.55 + 0.45 * ph);
        if app.buffering {
            let a = now as f32 * 6.0;
            let pts = (0..20).map(|i| c + vec2((a + i as f32 * 0.22).cos(), (a + i as f32 * 0.22).sin()) * 7.0).collect();
            ui.painter().add(egui::Shape::Path(egui::epaint::PathShape::line(pts, egui::epaint::PathStroke::new(2.0, fg))));
            ctx.request_repaint_after(Duration::from_millis(33));
        } else {
            if morph < 1.0 {
                glyphs::draw(ui, c, 26.0, glyphs::PLAY, theme::with_alpha(fg, 1.0 - morph));
            }
            if morph > 0.0 {
                glyphs::draw(ui, c, 26.0, glyphs::PAUSE, theme::with_alpha(fg, morph));
            }
        }
        if presp.clicked() && enabled {
            app.toggle();
        }

        if let Some(t) = &track {
            // What's heard, like Now playing's menu: a song version standing in for the music video.
            let t = if hold { t.clone() } else { app.playing_track().cloned().unwrap_or_else(|| t.clone()) };
            let liked = app.liked.contains(&t.id);
            let lpos = pos2(cx - 88.0, cy);
            let lresp = ui.interact(Rect::from_center_size(lpos, Vec2::splat(32.0)), ui.scope_id().with("mini-like"), Sense::click());
            let name = if liked { "Remove like" } else { "Like" };
            let lresp = named(lresp, name).on_hover_text(name).on_hover_cursor(egui::CursorIcon::PointingHand);
            let lh = theme::anim_bool(&ctx, lresp.id.with("h"), lresp.hovered(), 0.15);
            let pop = theme::anim_bool(&ctx, ("liked", &t.id), liked, 0.3);
            // A liked song keeps a soft disc behind its star, as the player bar's does.
            let disc = (0.17 * pop + 0.10 * lh).min(0.30);
            if disc > 0.0 {
                ui.painter().circle_filled(lpos, 16.0, theme::glass(disc));
            }
            let size = 18.0 * (1.0 + 0.25 * (pop * std::f32::consts::PI).sin());
            let tint = theme::lerp_color(theme::lerp_color(theme::text_dim(), theme::text(), lh), app.accent_color(), pop);
            glyphs::draw(ui, lpos, size, glyphs::STAR, tint);
            if pop > 0.0 {
                glyphs::draw(ui, lpos, size, glyphs::STAR_FILLED, theme::with_alpha(app.accent_color(), pop));
            }
            if lresp.clicked() {
                app.actions.push(Action::Like(t.clone(), !liked));
            }
        }
    } else {
        let track_r = Rect::from_center_size(slider.center(), vec2(slider.width(), 4.0));
        ui.painter().rect_filled(track_r, 2.0, theme::glass(0.16));
        let fill = Rect::from_min_size(track_r.min, vec2(track_r.width() * vol, 4.0));
        ui.painter().rect_filled(fill, 2.0, theme::text());
        ui.painter().circle_filled(pos2(fill.right(), track_r.center().y), 6.0, theme::text());
        let sresp = ui.interact(slider.expand2(vec2(0.0, 8.0)), ui.scope_id().with("mini-vol-slider"), Sense::click_and_drag());
        let sresp = sresp.on_hover_cursor(egui::CursorIcon::PointingHand);
        sresp.widget_info(|| egui::WidgetInfo::slider(true, vol as f64, "Volume"));
        if let Some(p) = sresp.interact_pointer_pos()
            && (sresp.clicked() || sresp.dragged())
        {
            app.audio.set_volume(((p.x - track_r.left()) / track_r.width()).clamp(0.0, 1.0));
        }
    }

    // Volume: hover slides the track out, click mutes, scroll to change.
    let vol = app.audio.volume();
    let vresp = ui.interact(vhit, ui.scope_id().with("mini-vol"), Sense::click());
    let pct = format!("Volume {}%", (vol * 100.0).round());
    let vresp = named(vresp, "Mute").on_hover_text(pct).on_hover_cursor(egui::CursorIcon::PointingHand);
    let vh = theme::anim_bool(&ctx, vresp.id.with("h"), vresp.hovered(), 0.15);
    ui.painter().circle_filled(vpos, 16.0, theme::glass(0.1 * vh));
    let vglyph = glyphs::VOLUME[glyphs::volume_step(vol)];
    glyphs::draw(ui, vpos, 18.0, vglyph, theme::lerp_color(theme::text_dim(), theme::text(), vh));
    if vresp.hovered() {
        let scroll = ui.input(|i| i.smooth_scroll_delta.y);
        if scroll != 0.0 {
            app.audio.set_volume((vol + scroll / 600.0).clamp(0.0, 1.0));
        }
    }
    if vresp.clicked() {
        super::shell::toggle_mute(app, &ctx);
    }

    // The line being sung, over or under the strip: a hairline between them and the band
    // supporting Ctrl+Scroll font sizing and 1/2/3-line adjustable layout.
    if side {
        let div_y = match app.mini.lyric_pos {
            MiniLyricPos::Top => band.bottom(),
            MiniLyricPos::Bottom => col.bottom(),
        };
        ui.painter().line_segment([pos2(col.left() + pad, div_y), pos2(col.right() - pad, div_y)], egui::Stroke::new(1.0, theme::glass(0.16)));
        if ctx.input(|i| i.modifiers.ctrl && i.pointer.hover_pos().is_some_and(|p| band.contains(p))) {
            let dy = ctx.input(|i| i.smooth_scroll_delta.y);
            if dy.abs() > 0.1 {
                app.mini.lyric_scale = (app.mini.lyric_scale + dy * 0.0015).clamp(LYR_SCALE_MIN, LYR_SCALE_MAX);
                ctx.request_repaint();
            }
        }
        lyric_band(app, ui, band, now);
    }

    seek_line(app, ui, col, track.as_ref());
}

/// Quick context menu on the mini player for transparency and lyrics adjustments.
fn mini_context_menu(app: &mut App, ui: &mut Ui, ctx: &egui::Context) {
    ui.set_min_width(220.0);
    ui.spacing_mut().item_spacing = vec2(4.0, 4.0);
    ui.label(egui::RichText::new("Mini Player").font(theme::semibold(12.5)).color(theme::text_dim()));
    ui.horizontal(|ui| {
        for mode in MiniGlass::ALL {
            let on = app.mini.glass == mode;
            let label = match mode {
                MiniGlass::Off => "Solid",
                MiniGlass::Opacity => "Opacity",
                MiniGlass::Frosted => "Frosted",
            };
            if ui.selectable_label(on, label).clicked() {
                app.mini.glass = mode;
            }
        }
    });
    if app.mini.glass != MiniGlass::Off {
        ui.horizontal(|ui| {
            for pct in [50u32, 70, 85, 100] {
                let v = pct as f32 / 100.0;
                let on = (app.mini.opacity - v).abs() < 0.04;
                if ui.selectable_label(on, format!("{pct}%")).clicked() {
                    app.mini.opacity = v;
                }
            }
        });
        ui.checkbox(&mut app.mini.solid_on_hover, "Solid on hover");
    }
    ui.separator();
    ui.label(egui::RichText::new("Mini Lyrics").font(theme::semibold(12.5)).color(theme::text_dim()));
    ui.horizontal(|ui| {
        for n in [1u8, 2, 3] {
            let on = app.mini.lyric_lines == n;
            if ui.selectable_label(on, format!("{n}L")).clicked() {
                app.mini.lyric_lines = n;
            }
        }
        ui.separator();
        for pos in [MiniLyricPos::Top, MiniLyricPos::Bottom] {
            let on = app.mini.lyric_pos == pos;
            let lbl = if pos == MiniLyricPos::Top { "Top" } else { "Bottom" };
            if ui.selectable_label(on, lbl).clicked() {
                app.mini.lyric_pos = pos;
                if app.mini.lyrics {
                    app.mini.set_lyrics(ctx, false);
                    app.mini.set_lyrics(ctx, true);
                }
            }
        }
    });
    ui.horizontal(|ui| {
        for align in [MiniLyricAlign::Center, MiniLyricAlign::Left] {
            if ui.selectable_label(app.mini.lyric_align == align, align.label()).clicked() {
                app.mini.lyric_align = align;
            }
        }
        ui.separator();
        if ui.small_button("A-").clicked() {
            app.mini.lyric_scale = (app.mini.lyric_scale - 0.1).clamp(LYR_SCALE_MIN, LYR_SCALE_MAX);
        }
        if ui.small_button(format!("{}%", (app.mini.lyric_scale * 100.0).round())).clicked() {
            app.mini.lyric_scale = 1.0;
        }
        if ui.small_button("A+").clicked() {
            app.mini.lyric_scale = (app.mini.lyric_scale + 0.1).clamp(LYR_SCALE_MIN, LYR_SCALE_MAX);
        }
    });
    // Quick timing offset & source switch for the currently playing song.
    let lyric_info = app.lyrics.as_ref().and_then(|(id, set)| {
        let dur_ms = app.current().and_then(|t| t.duration).map(|d| d * 1000);
        let shown = app.lyric_prefs.choose_for(id, set, dur_ms)?;
        let avail = app.lyric_prefs.available(set);
        Some((id.clone(), shown, avail))
    });
    if let Some((id, shown, avail)) = lyric_info {
        ui.separator();
        let off = app.lyric_prefs.song_offset(&id, shown);
        ui.horizontal(|ui| {
            ui.label(egui::RichText::new("Timing:").font(theme::regular(12.0)).color(theme::text_dim()));
            if ui.small_button("-0.25s").clicked() {
                app.lyric_prefs.set_song_offset(&id, shown, off - 0.25);
            }
            if ui.small_button(format!("{off:+.2}s")).clicked() {
                app.lyric_prefs.set_song_offset(&id, shown, 0.0);
            }
            if ui.small_button("+0.25s").clicked() {
                app.lyric_prefs.set_song_offset(&id, shown, off + 0.25);
            }
        });
        if avail.len() > 1 {
            ui.label(egui::RichText::new("Source:").font(theme::regular(12.0)).color(theme::text_dim()));
            ui.horizontal_wrapped(|ui| {
                for p in &avail {
                    if ui.selectable_label(*p == shown, p.name()).clicked() {
                        if let Some((_, set)) = app.lyrics.as_ref() {
                            let dur_ms = app.current().and_then(|t| t.duration).map(|d| d * 1000);
                            app.lyric_prefs.pick_for(&id, set, dur_ms, *p);
                            app.lyric_view.reset();
                        }
                        ui.close();
                    }
                }
            });
        }
        if ui.button("Refresh lyrics").clicked() {
            app.actions.push(Action::RefreshLyrics);
            ui.close();
        }
    }
}

/// The line the singer is on: the last one that has started, and where in it they are. The
/// same audible position the full player's lyrics follow — what the device plays lags the
/// player by its buffer, and a handoff is still the outgoing song's tail.
fn cue(app: &mut App, now: f64) -> Option<Cue> {
    let (id, set) = app.lyrics.take()?;
    let cue = timed(app, &id, &set, now);
    app.lyrics = Some((id.clone(), set));
    cue.map(|(index, shot, prev_line, next_line, t)| Cue { id, index, shot, prev_line, next_line, t })
}

fn timed(app: &mut App, id: &str, set: &crate::lyrics::LyricsSet, now: f64) -> Option<(usize, Shot, Option<String>, Option<String>, f64)> {
    use crate::lyrics::Sync;
    let dur_ms = app.current().and_then(|t| t.duration).map(|d| d * 1000);
    let p = app.lyric_prefs.choose_for(id, set, dur_ms)?;
    let lyrics = set.get(p)?;
    if lyrics.sync == Sync::None {
        return None;
    }
    let rich = lyrics.sync == Sync::Word;
    let playing = if app.mix_hold().is_some() { app.audio.status.outgoing_playing() } else { app.playing() };
    let pos = match app.mix_hold() {
        Some(h) => app.mix_hold_pos(h) as f64 - app.audio.status.latency().as_secs_f64(),
        None => app.audio.status.position_smooth().as_secs_f64() - app.audio.status.latency().as_secs_f64(),
    };
    let pos = app.lyric_clock.tick(pos, playing, now);
    let t = 1000.0 * (pos - app.lyric_prefs.offset(id, p, rich));
    // Collect sung lines so 2-line and 3-line modes can show clean prev/next previews.
    let sung: Vec<(usize, &crate::lyrics::Line)> =
        lyrics.lines.iter().enumerate().filter(|(_, l)| !l.instrumental && !l.text.trim().is_empty()).collect();
    let pos_idx = sung.iter().rposition(|(_, l)| l.start as f64 <= t)?;
    let (index, l) = sung[pos_idx];
    let prev_line = pos_idx.checked_sub(1).map(|i| sung[i].1.text.clone());
    let next_line = sung.get(pos_idx + 1).map(|(_, nl)| nl.text.clone());
    Some((index, shot(l, rich), prev_line, next_line, t))
}

/// The line's words with their times, counted in characters from its start — which is what
/// a swept highlight needs. Parts that don't add up to the text can't place one, and a
/// source that only times lines gets the whole line at once.
fn shot(l: &crate::lyrics::Line, words: bool) -> Shot {
    let chars = l.text.chars().count();
    let mut out = Vec::new();
    if words {
        let mut at = 0usize;
        for p in &l.parts {
            let n = p.text.chars().count();
            if !p.text.trim().is_empty() {
                out.push((at, n, p.start as f64, p.dur as f64));
            }
            at += n;
        }
        if at != chars {
            out.clear();
        }
    }
    if out.is_empty() {
        out.push((0, chars, l.start as f64, 0.0));
    }
    Shot { text: l.text.clone(), words: out }
}

/// The band's line, centred and in the lyrics font the player's settings choose: dim, with
/// the words already sung lit up to the singer, rising in as the line before it rises out.
fn lyric_band(app: &mut App, ui: &mut Ui, band: Rect, now: f64) {
    let style = &app.look().lyrics;
    match cue(app, now) {
        Some(c) => {
            let b = &mut app.mini.band;
            if b.id != c.id || b.cur.is_none() {
                // A song of its own, or the band's first line: it arrives, nothing leaves.
                b.id = c.id;
                b.index = c.index;
                b.cur = Some(c.shot);
                b.prev_line = c.prev_line;
                b.next_line = c.next_line;
                b.out = None;
                b.at = now;
            } else if c.index != b.index {
                // The line on its way out keeps the highlight the singing had reached: it
                // would otherwise dim the moment its successor starts rising in.
                let lit_to = b.cur.as_ref().map(|s| sung_chars(s, b.t)).unwrap_or_default();
                b.out = b.cur.take().map(|s| (s, now, lit_to));
                b.index = c.index;
                b.cur = Some(c.shot);
                b.prev_line = c.prev_line;
                b.next_line = c.next_line;
                b.at = now;
            } else {
                b.prev_line = c.prev_line;
                b.next_line = c.next_line;
            }
            b.t = c.t;
        }
        None => {
            let b = &mut app.mini.band;
            b.id.clear();
            b.cur = None;
            b.prev_line = None;
            b.next_line = None;
            b.out = None;
        }
    }
    let b = &app.mini.band;
    let lines_mode = app.mini.lyric_lines.clamp(1, 3);
    let align = app.mini.lyric_align;
    let user_scale = app.mini.lyric_scale.clamp(LYR_SCALE_MIN, LYR_SCALE_MAX);
    let lit = crate::preset::paint(&style.sung_color, app.accent_color());
    let mode_factor = match lines_mode {
        1 => 1.0,
        2 => 0.80,
        _ => 0.68,
    };
    let base_size = (30.0 * style.size.clamp(0.6, 1.6) * user_scale * mode_factor)
        .min(band.width() / 12.0)
        .min(band.height() * match lines_mode { 1 => 0.42, 2 => 0.30, _ => 0.24 })
        .max(12.0);
    let Some(cur) = &b.cur else {
        // Nothing to time: say the lyric is still coming only when it actually is.
        if app.lyrics.is_some() {
            return;
        }
        let font = theme::lyric_font_for(&style.font, style.weight, 17.0, "Loading lyrics…");
        let color = theme::text_faint();
        let g = widgets::galley_wrapped(ui, "Loading lyrics…", font, color, band.width() - 32.0, 1);
        ui.painter().galley(band.center() - g.size() / 2.0, g, color);
        return;
    };
    let (active_rect, prev_rect, next_rect) = match lines_mode {
        1 => (band, None, None),
        2 => {
            let split = band.top() + band.height() * 0.58;
            (
                Rect::from_min_max(band.min, pos2(band.right(), split)),
                None,
                Some(Rect::from_min_max(pos2(band.left(), split), band.max)),
            )
        }
        _ => {
            let top_split = band.top() + band.height() * 0.27;
            let bot_split = band.top() + band.height() * 0.73;
            (
                Rect::from_min_max(pos2(band.left(), top_split), pos2(band.right(), bot_split)),
                Some(Rect::from_min_max(band.min, pos2(band.right(), top_split))),
                Some(Rect::from_min_max(pos2(band.left(), bot_split), band.max)),
            )
        }
    };
    let sub_size = (base_size * 0.78).max(11.0);
    if let (Some(pr), Some(prev_txt)) = (prev_rect, b.prev_line.as_deref()) {
        draw_plain_neighbor(ui, pr, band, prev_txt, style, sub_size, theme::with_alpha(lit, 0.30), align);
    }
    if let (Some(nr), Some(next_txt)) = (next_rect, b.next_line.as_deref()) {
        draw_plain_neighbor(ui, nr, band, next_txt, style, sub_size, theme::with_alpha(lit, 0.42), align);
    }
    let rise = (base_size * 0.75).min(active_rect.height() * 0.35);
    let mut moving = false;
    if let Some((out, since, lit_to)) = &b.out {
        let q = ((now - since) / RISE).clamp(0.0, 1.0) as f32;
        moving |= q < 1.0;
        draw_shot(ui, active_rect, band, out, style, base_size, lit, Some(*lit_to), -ease(q) * rise, 1.0 - q, align, lines_mode == 1);
    }
    let e = ((now - b.at) / RISE).clamp(0.0, 1.0) as f32;
    moving |= e < 1.0;
    draw_shot(ui, active_rect, band, cur, style, base_size, lit, Some(sung_chars(cur, b.t)), (1.0 - ease(e)) * rise, e, align, lines_mode == 1);
    if moving {
        ui.ctx().request_repaint_after(Duration::from_millis(16));
    }
}

fn layout_lyric_job(
    ui: &Ui,
    text: &str,
    style: &crate::preset::LyricStyle,
    size: f32,
    width: f32,
    align: MiniLyricAlign,
    color: Color32,
) -> std::sync::Arc<egui::Galley> {
    let font = theme::lyric_font_for(&style.font, style.weight, size, text);
    let halign = match align {
        MiniLyricAlign::Center => egui::Align::Center,
        MiniLyricAlign::Left => egui::Align::Min,
    };
    let mut job = egui::text::LayoutJob::simple(text.to_owned(), font.clone(), color, width.max(40.0));
    job.wrap.max_rows = usize::MAX;
    job.wrap.break_anywhere = false;
    job.wrap.overflow_character = None;
    job.halign = halign;
    let g = ui.fonts_mut(|f| f.layout_job(job));
    if !crate::bidi::has_rtl(text) {
        return g;
    }
    let mut rows_text = Vec::with_capacity(g.rows.len());
    let mut chars = text.chars();
    for row in &g.rows {
        let mut s: String = chars.by_ref().take(row.char_count_including_newline().0).collect();
        if s.ends_with('\n') {
            s.pop();
        }
        rows_text.push(s.trim_end().to_owned());
    }
    let mut bjob = crate::bidi::job(&rows_text.join("\n"), font, color);
    bjob.halign = halign;
    ui.fonts_mut(|f| f.layout_job(bjob))
}

/// Fit a mini-player lyric line into `width` x `max_h` without ever truncating with `…`:
/// shrinks font size smoothly when a line would overflow `max_rows` or `max_h`.
#[allow(clippy::too_many_arguments)]
fn fit_lyric_galley(
    ui: &Ui,
    text: &str,
    style: &crate::preset::LyricStyle,
    start_size: f32,
    min_size: f32,
    width: f32,
    max_h: f32,
    max_rows: usize,
    align: MiniLyricAlign,
    color: Color32,
) -> (std::sync::Arc<egui::Galley>, f32) {
    let mut size = start_size.max(min_size);
    let mut g = layout_lyric_job(ui, text, style, size, width, align, color);
    for _ in 0..10 {
        let fits = g.rows.len() <= max_rows && g.size().y <= max_h + 1.0 && g.size().x <= width + 1.0;
        if fits || size <= min_size + 0.05 {
            break;
        }
        size = (size * 0.88).max(min_size);
        g = layout_lyric_job(ui, text, style, size, width, align, color);
    }
    (g, size)
}

fn draw_plain_neighbor(ui: &Ui, slot: Rect, clip_band: Rect, text: &str, style: &crate::preset::LyricStyle, size: f32, color: Color32, align: MiniLyricAlign) {
    let width = (slot.width() - 24.0).max(40.0);
    let max_rows = if slot.height() >= 34.0 { 2 } else { 1 };
    let (g, _) = fit_lyric_galley(ui, text, style, size, 9.0, width, (slot.height() - 2.0).max(12.0), max_rows, align, color);
    let x = match align {
        MiniLyricAlign::Center => slot.center().x - g.rect.center().x,
        MiniLyricAlign::Left => slot.left() + 12.0 - g.rect.min.x,
    };
    let at = pos2(x, slot.center().y - g.rect.center().y);
    ui.painter().with_clip_rect(clip_band).galley(at, g, color);
}

/// One line of the band at `dy` below its place, faded to `a`: the whole line dim and, up to
/// character `lit_to`, the same line lit. A row's worth of clip each, so a wrapped line
/// lights the rows the singing has left behind whole.
#[allow(clippy::too_many_arguments)]
fn draw_shot(ui: &Ui, slot: Rect, clip_band: Rect, sh: &Shot, style: &crate::preset::LyricStyle, size: f32, lit: Color32, lit_to: Option<f32>, dy: f32, a: f32, align: MiniLyricAlign, allow_two_rows: bool) {
    if a <= 0.01 {
        return;
    }
    let width = (slot.width() - 24.0).max(40.0);
    let max_rows = if allow_two_rows || slot.height() >= 36.0 { 2 } else { 1 };
    let dim = theme::with_alpha(lit, 0.34 * a);
    let (g, fitted_size) = fit_lyric_galley(ui, &sh.text, style, size, 10.0, width, (slot.height() - 2.0).max(14.0), max_rows, align, dim);
    let x = match align {
        MiniLyricAlign::Center => slot.center().x - g.rect.center().x,
        MiniLyricAlign::Left => slot.left() + 12.0 - g.rect.min.x,
    };
    let at = pos2(x, slot.center().y - g.rect.center().y + dy);
    // A line on its way in or out is partly outside the band; the strip under it isn't
    // the line's to write on.
    let p = ui.painter().with_clip_rect(clip_band);
    p.galley(at, g.clone(), dim);
    let Some(chars) = lit_to else {
        return;
    };
    let color = theme::with_alpha(lit, a);
    let said = layout_lyric_job(ui, &sh.text, style, fitted_size, width, align, color);
    let (row, edge) = lit_edge(&g, chars);
    for (ri, r) in said.rows.iter().enumerate().take(row + 1) {
        let right = if ri == row { at.x + edge } else { clip_band.right() };
        let top = at.y + r.pos.y;
        let clip = Rect::from_min_max(pos2(clip_band.left(), top - 1.0), pos2(right + 1.0, top + r.row.size.y + 1.0));
        p.with_clip_rect(clip.intersect(clip_band)).galley(at, said.clone(), color);
    }
}

/// How far into the line the singing is, in characters: through the words it has left
/// behind and partway into the one it is on.
fn sung_chars(sh: &Shot, t: f64) -> f32 {
    let mut done = 0.0f32;
    for &(i, n, start, dur) in &sh.words {
        let e = if dur <= 0.0 {
            if t >= start { 1.0 } else { 0.0 }
        } else {
            ((t - start) / dur).clamp(0.0, 1.0) as f32
        };
        if e < 1.0 {
            return i as f32 + e * n as f32;
        }
        done = (i + n) as f32;
    }
    done
}

/// The galley's row that character `ci` falls on, and the x within the galley where it is.
fn lit_edge(g: &egui::Galley, ci: f32) -> (usize, f32) {
    let mut before = 0usize;
    for (ri, r) in g.rows.iter().enumerate() {
        let n = r.glyphs.len();
        let k = (ci - before as f32).clamp(0.0, n as f32);
        if k < n as f32 || ri + 1 == g.rows.len() {
            let i = k as usize;
            let x = match (n == 0, r.glyphs.get(i)) {
                (true, _) => r.pos.x,
                (_, Some(gl)) => {
                    let x0 = r.pos.x + gl.pos.x;
                    let x1 = r.glyphs.get(i + 1).map_or(x0 + gl.advance_width, |next| r.pos.x + next.pos.x);
                    x0 + (x1 - x0) * (k - i as f32)
                }
                (_, None) => r.pos.x + r.size.x,
            };
            return (ri, x);
        }
        before += n;
    }
    (0, 0.0)
}

/// Ease-out: the quick part first, settling into place.
fn ease(x: f32) -> f32 {
    1.0 - (1.0 - x).powi(3)
}


/// A line along the bottom; thicker on hover, with the time under the pointer.
fn seek_line(app: &mut App, ui: &mut Ui, r: Rect, track: Option<&crate::model::Track>) {
    let status = app.audio.status.clone();
    let hold = app.mix_hold().map(|h| (h.total, app.mix_hold_pos(h)));
    let total = match &hold {
        Some((total, _)) => *total,
        None => status.duration().map(|d| d.as_secs_f32()).or(track.and_then(|t| t.duration).map(|d| d as f32)).unwrap_or(0.0),
    };
    let smooth = match &hold {
        Some((_, pos)) => *pos,
        None => status.position_smooth().as_secs_f32(),
    };
    let held = hold.is_some();
    let pos = app.seek_drag.unwrap_or(smooth).min(total.max(0.0));
    // Runs the window's full width, like Apple's strip; the corner radius is small
    // enough that the bottom edge rounds it off on its own.
    let (l, rr) = (r.left(), r.right());
    let hit = Rect::from_min_max(pos2(l, r.bottom() - 10.0), pos2(rr, r.bottom()));
    let resp = ui.interact(hit, ui.scope_id().with("mini-seek"), if held { Sense::hover() } else { Sense::click_and_drag() });
    let resp = if total > 0.0 && !held { resp.on_hover_cursor(egui::CursorIcon::PointingHand) } else { resp };
    resp.widget_info(|| egui::WidgetInfo::slider(total > 0.0 && !held, pos as f64, "Seek"));
    let h = theme::anim_bool(ui.ctx(), "mini-seek-h", total > 0.0 && !held && (resp.hovered() || resp.dragged()), 0.15);
    let thick = 4.0 + 2.0 * h;
    let line = Rect::from_min_max(pos2(l, r.bottom() - thick), pos2(rr, r.bottom()));
    ui.painter().rect_filled(line, 0.0, theme::glass(0.2));
    let frac = if total > 0.0 { pos / total } else { 0.0 };
    ui.painter().rect_filled(Rect::from_min_size(line.min, vec2(line.width() * frac, thick)), 0.0, app.accent_color());
    let at = |p: Pos2| ((p.x - l) / (rr - l).max(1.0)).clamp(0.0, 1.0) * total;
    if h > 0.0
        && let Some(p) = resp.hover_pos().or(resp.interact_pointer_pos())
    {
        let txt = format!("{} / {}", fmt_time(at(p) as u32), fmt_time(total as u32));
        let g = widgets::galley(ui, &txt, theme::semibold(11.5), Color32::WHITE, 120.0);
        let half = g.size().x / 2.0 + 6.0;
        let x = p.x.clamp(r.left() + half + 2.0, r.right() - half - 2.0);
        let bg = Rect::from_center_size(pos2(x, line.top() - 13.0), g.size() + vec2(12.0, 5.0));
        ui.painter().rect_filled(bg, 5.0, theme::shade(0.8).gamma_multiply(h));
        ui.painter().galley(bg.min + vec2(6.0, 2.5), g, Color32::WHITE.gamma_multiply(h));
    }
    if total > 0.0
        && let Some(p) = resp.interact_pointer_pos()
    {
        if resp.dragged() {
            app.seek_drag = Some(at(p));
        }
        if resp.drag_stopped() || resp.clicked() {
            app.seek_drag = None;
            app.actions.push(Action::Seek(at(p)));
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn first_place_is_the_work_areas_corner() {
        let area = Rect::from_min_max(pos2(0.0, 0.0), pos2(2560.0, 1400.0));
        let p = corner_place(area, Vec2::ZERO, 1.0, 1.0);
        assert_eq!((p.x, p.y, p.w, p.h), (2560.0 - 400.0 - 16.0, 1400.0 - 112.0 - 16.0, SIZE.x, SIZE.y));
        // Scaled: pixels grow with the scale, points don't.
        let p = corner_place(area, vec2(0.0, 0.0), 1.5, 1.0);
        assert_eq!((p.x, p.y, p.w), (2560.0 - 600.0 - 24.0, 1400.0 - 168.0 - 24.0, SIZE.x));
        // A second monitor left of the main one has negative coordinates.
        let left = Rect::from_min_max(pos2(-1920.0, 100.0), pos2(0.0, 1140.0));
        let p = corner_place(left, vec2(2.0, 2.0), 1.0, 1.0);
        assert_eq!((p.x, p.y), (-402.0 - 16.0, 1140.0 - 114.0 - 16.0));
        // Never past the area's top left, however small it is.
        let tiny = Rect::from_min_max(pos2(10.0, 20.0), pos2(200.0, 50.0));
        let p = corner_place(tiny, Vec2::ZERO, 1.0, 1.0);
        assert_eq!((p.x, p.y), (10.0, 20.0));
        // Zoomed in, a point is bigger: the strip still ends at the margin.
        let p = corner_place(area, Vec2::ZERO, 1.0, 2.0);
        assert_eq!((p.x, p.y, p.zoom), (2560.0 - 800.0 - 16.0, 1400.0 - 224.0 - 16.0, 2.0));
    }

    #[test]
    fn a_lost_full_window_is_centred() {
        let area = Rect::from_min_max(pos2(1920.0, 0.0), pos2(3840.0, 1040.0));
        let p = centered(area, vec2(1200.0, 780.0), Vec2::ZERO, 1.0, 1.0);
        assert_eq!((p.x, p.y, p.w, p.h), (1920.0 + 360.0, 130.0, 1200.0, 780.0));
        // Bigger than the area: its top left stays on it.
        let p = centered(area, vec2(1000.0, 800.0), Vec2::ZERO, 2.0, 1.0);
        assert_eq!((p.x, p.y), (1920.0, 0.0));
    }

    #[test]
    fn remembered_sizes_stay_in_limits() {
        let p = Place { x: 5.0, y: 6.0, w: 2000.0, h: 300.0, scale: 1.25, zoom: 1.0 };
        assert_eq!(clamp_size(p, false), Place { w: MAX_W, h: SIZE.y, ..p });
        assert_eq!(clamp_size(Place { w: 10.0, ..p }, false).w, MIN_W);
        // With lyrics the window is the strip plus the band over it, and no wider.
        assert_eq!(clamp_size(Place { w: 10.0, ..p }, true), Place { w: MIN_W, h: SIZE.y + LYR_H, ..p });
        assert_eq!(clamp_size(p, true).w, MAX_W);
    }

    #[test]
    fn full_window_is_saved_in_eframes_format() {
        let p = Place { x: 814.0, y: -183.0, w: 1200.0, h: 812.0, scale: 1.0, zoom: 1.0 };
        assert_eq!(
            p.eframe_window(false),
            "(normal_geometry:(outer_position_pixels:Some((x:814.0,y:-183.0)),scale_factor:1.0,inner_size_points:(x:1200.0,y:812.0)),fullscreen:false,maximized:false)"
        );
        let s = p.eframe_window(true);
        assert!(s.ends_with("maximized:true)"));
    }

    #[test]
    fn places_round_trip_through_settings() {
        let p = Place { x: -1500.0, y: 900.0, w: 420.0, h: SIZE.y, scale: 1.5, zoom: 1.25 };
        let back: Place = serde_json::from_str(&serde_json::to_string(&p).unwrap()).unwrap();
        assert_eq!(back, p);
        // Saved before places had a zoom: unzoomed.
        let old: Place = serde_json::from_str(r#"{"x":1.0,"y":2.0,"w":400.0,"h":112.0,"scale":1.0}"#).unwrap();
        assert_eq!(old.zoom, 1.0);
        // A full window kept at 100% comes back the same size in pixels at 125%.
        assert_eq!(Place { w: 1250.0, h: 1000.0, zoom: 1.0, ..p }.size_at(1.25), vec2(1000.0, 800.0));
        let m = Mini::load(|k| (k == "mini_window").then(|| serde_json::to_string(&p).unwrap()));
        assert_eq!(m.place, Some(p));
        assert_eq!(m.pinned, PINNED_BY_DEFAULT);
        let m = Mini::load(|k| (k == "mini_pinned").then(|| "0".to_owned()));
        assert!(!m.pinned && m.place.is_none() && !m.active());
    }

    #[test]
    fn the_band_lights_where_the_singing_is() {
        let line = |start: i32, text: &str, parts: &[(i32, i32, &str)]| crate::lyrics::Line {
            start,
            dur: 4000,
            text: text.to_owned(),
            parts: parts.iter().map(|(s, d, t)| crate::lyrics::Part { start: *s, dur: *d, text: t.to_string(), bg: false }).collect(),
            ..Default::default()
        };
        // Word times counted in characters from the line's start; spaces count, and light
        // nothing of their own.
        let sh = shot(&line(1000, "ah bu", &[(1000, 500, "ah"), (1500, 100, " "), (2000, 1000, "bu")]), true);
        assert_eq!(sh.words, vec![(0, 2, 1000.0, 500.0), (3, 2, 2000.0, 1000.0)]);
        assert_eq!(sung_chars(&sh, 1250.0), 1.0);
        assert_eq!(sung_chars(&sh, 2500.0), 4.0);
        assert_eq!(sung_chars(&sh, 9000.0), 5.0);
        // Parts that don't add up to the text, and a source that only times lines, light
        // the line whole when it starts.
        for (words, l) in [(true, line(1000, "ah bu", &[(1000, 500, "ah")])), (false, line(1000, "ah bu", &[]))] {
            let sh = shot(&l, words);
            assert_eq!(sh.words, vec![(0, 5, 1000.0, 0.0)]);
            assert_eq!((sung_chars(&sh, 999.0), sung_chars(&sh, 1000.0)), (0.0, 5.0));
        }
    }
}
