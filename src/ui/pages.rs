//! Page bodies. Every page fades and slides in when navigated to.

use std::collections::HashSet;
use std::sync::atomic::Ordering;

use egui::{Align2, Color32, Rect, RichText, Sense, Ui, Vec2, pos2, vec2};

use super::widgets::{self, RowOpts, card, chip, h_scroll, named, paint_cover, pill, shelf_header, track_row};
use super::{Action, App, LibTab, Page, Selection};
use crate::backend::compact;
use crate::model::{Card, ShelfKind, Target, Track};
use crate::theme::{self, icon};

const CARD: f32 = 180.0;

/// How many tiles Apple fits across a feed row at this content width. The site
/// measures from its own viewport, which includes the navigation column this page
/// already sits past.
fn feed_columns(width: f32, square: bool) -> usize {
    let viewport = width + 260.0;
    match square {
        true if viewport < 1260.0 => 4,
        true if viewport < 1580.0 => 5,
        true => 6,
        false if viewport < 1260.0 => 2,
        false if viewport < 1580.0 => 3,
        false => 4,
    }
}

/// One tile of an Apple feed row: a share of the content on wide windows, the site's
/// own narrow width below its breakpoint.
fn feed_tile(ui: &Ui, square: bool) -> f32 {
    let width = ui.available_width();
    let min = if square { 144.0 } else { 270.0 };
    if width < 1024.0 {
        return min;
    }
    let cols = feed_columns(width, square);
    ((width - 20.0 * (cols - 1) as f32) / cols as f32).max(min)
}

pub fn page(app: &mut App, ui: &mut Ui, now: f64) {
    let t = theme::ease_out(((now - app.page_changed) / 0.32) as f32);
    if t < 1.0 {
        // The fade-in finishes even when nothing else is drawing frames.
        ui.ctx().request_repaint();
    }
    ui.set_opacity(0.15 + 0.85 * t);
    let page = app.page.clone();
    // Each page (each album, each search) keeps its own scroll position.
    let mut area = egui::ScrollArea::vertical().id_salt(("page", &page)).auto_shrink(false);
    // Dev hook: YTM_SCROLL=<px> pins the page scroll, for screenshots of lower sections.
    if let Some(y) = super::dev_var("YTM_SCROLL").and_then(|v| v.parse::<f32>().ok()) {
        area = area.vertical_scroll_offset(y);
    }
    let out = area.show(ui, |ui| {
        // The panel reaches the window's side so egui's own bar sits flush with it; the
        // content keeps its measured right edge instead of following the panel.
        ui.set_max_width((ui.available_width() - 48.0).max(0.0));
        ui.add_space(18.0 * (1.0 - t));
        match &page {
            Page::Home => home(app, ui, now),
            Page::RecentlyPlayed => recently_played(app, ui, now),
            Page::Recap => recap_page(app, ui, now),
            Page::New => new(app, ui, now),
            Page::Search(q) => search(app, ui, q, now),
            Page::Album(id) | Page::Playlist(id) => collection(app, ui, id, now),
            Page::Artist(id) => artist(app, ui, id, now),
            Page::Library(tab) => library(app, ui, *tab, now),
            Page::Downloads => downloads(app, ui, now),
            Page::Settings => settings(app, ui),
            Page::Transfer => super::transfer::page(app, ui, now),
        }
        // Room to scroll the last rows clear of the player's frosted strip.
        ui.add_space(96.0);
    });
    selection_bar(app, ui.ctx(), &page, out.inner_rect);
    // Infinite scroll on home: fetch the next shelves when nearing the bottom.
    if page == Page::Home {
        let remaining = out.content_size.y - (out.state.clamped_offset().y + out.inner_rect.height());
        if let Some(h) = &mut app.home {
            // A failed fetch reports nothing (it's a quiet request): allow a retry later.
            if h.loading_more.is_some_and(|t| now - t > 20.0) {
                h.loading_more = None;
            }
            if remaining < 700.0 && h.loading_more.is_none()
                && let Some(token) = h.continuation.clone()
            {
                h.loading_more = Some(now);
                app.backend.request(crate::backend::Req::HomeMore(token));
            }
        }
    }
}

/// What every song row needs from the app, gathered once per frame.
pub(super) struct Rows {
    current: Option<String>,
    playing: bool,
    accent: Color32,
    now: f64,
}

impl Rows {
    pub(super) fn new(app: &App, now: f64) -> Self {
        Self {
            current: app.current_id().map(str::to_owned),
            playing: app.audio.status.playing.load(Ordering::Relaxed),
            accent: app.accent_color(),
            now,
        }
    }

    pub(super) fn opts(&self, liked: &HashSet<String>, t: &Track, number: Option<usize>, show_album: bool) -> RowOpts {
        RowOpts {
            number,
            show_album,
            current: self.current.as_deref() == Some(t.id.as_str()),
            playing: self.playing,
            accent: self.accent,
            time: self.now,
            liked: liked.contains(&t.id),
            added_by: None,
            pick: false,
            selected: None,
            remove: None,
            queue_remove: None,
            queue_move: None,
        }
    }
}

/// A page's data hasn't arrived: shimmering placeholders while it loads, a retry if the
/// request failed.
fn placeholder(app: &mut App, ui: &mut Ui, now: f64, rows: usize, card: f32) {
    if app.load_failed {
        ui.add_space(40.0);
        ui.label(RichText::new("Couldn't load this page").color(theme::text_dim()));
        ui.add_space(12.0);
        if pill(ui, "Try again", None, false).clicked() {
            app.refresh();
        }
    } else {
        widgets::skeleton(ui, now, rows, card);
    }
}

/// What a collection header's round buttons draw: a font glyph, or the three dots.
enum CircleGlyph {
    Char(char),
    More,
}

/// A round glass action on a collection header (shuffle, search, more).
fn circle_action(ui: &mut Ui, glyph: CircleGlyph, name: &str, active: bool) -> egui::Response {
    // Same 38 px height as the Play pill beside it, so the row shares one centre line.
    let (rect, resp) = ui.allocate_exact_size(Vec2::splat(38.0), Sense::click());
    let resp = named(resp, name).on_hover_text(name).on_hover_cursor(egui::CursorIcon::PointingHand);
    let open = egui::Popup::is_id_open(ui.ctx(), egui::Popup::default_response_id(&resp));
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered() || open, 0.15);
    let press = if resp.is_pointer_button_down_on() { 18.3 } else { 19.0 };
    ui.painter().circle_filled(rect.center(), press, theme::glass(0.10 + 0.09 * h));
    let color = theme::lerp_color(theme::text_dim(), theme::text(), h.max(active as u8 as f32));
    match glyph {
        CircleGlyph::Char(g) => widgets::icon_at(ui, rect.center(), g, 16.0, color),
        CircleGlyph::More => {
            for i in -1..=1 {
                ui.painter().circle_filled(rect.center() + vec2(i as f32 * 5.2, 0.0), 1.8, color);
            }
        }
    }
    resp
}

/// A page's main Play button. Shows Pause while this page's album / playlist / artist
/// is playing, and toggles instead of restarting when it's already loaded.
fn play_pill(ui: &mut Ui, acts: &mut Vec<Action>, target: &Target, tracks: &[Track]) {
    let active = widgets::active_state(ui, target);
    let (label, glyph) = if active == Some(true) { ("Pause", icon::PAUSE) } else { ("Play", icon::PLAY) };
    if pill(ui, label, Some(glyph), true).clicked() {
        if active.is_some() {
            acts.push(Action::TogglePlay);
        } else if !tracks.is_empty() {
            acts.push(Action::Play(tracks.to_vec(), 0));
        }
    }
}

fn card_row(app: &mut App, ui: &mut Ui, id: &str, title: &str, cards: &[Card]) {
    if cards.is_empty() {
        return;
    }
    let (l, r) = shelf_header(ui, title, None, None, true);
    let nudge = r as i32 - l as i32;
    let tile = feed_tile(ui, true);
    h_scroll(ui, id, nudge, cards.len(), tile, 20.0, |ui| {
        ui.spacing_mut().item_spacing.x = 20.0;
        for c in cards {
            // Like Apple's shelves, the tile under the pointer animates; one decoder
            // at a time keeps the whole page's motion a few MB.
            let img = Rect::from_min_size(ui.cursor().min, Vec2::splat(tile));
            let sprite = if ui.rect_contains_pointer(img) { card_motion(app, ui, c, tile) } else { None };
            card(ui, c, tile, false, &mut app.actions, sprite.as_ref());
        }
    });
}

/// The motion sleeve of a hovered shelf tile, asked of Apple by the card's own names.
/// Albums only: playlist covers stay still.
fn card_motion(app: &mut App, ui: &Ui, c: &Card, tile: f32) -> Option<widgets::MotionSprite> {
    let Target::Album(_) = &c.target else { return None };
    // The subtitle carries a kind prefix ("EP • …"); the artist link is the plain name.
    let name = c.title.as_str();
    let artist = c.links.first().map(|l| l.name.as_str()).unwrap_or_else(|| c.subtitle.rsplit('•').next().unwrap_or("").trim());
    app.apple_cover(name, artist, None);
    let px = (tile * ui.ctx().pixels_per_point()).round().max(128.0) as u32;
    app.apple_sprite(ui.ctx(), name, artist, None, px)
}

/// A shelf of still tiles, for pages whose results are borrowed while they draw.
fn card_row_plain(ui: &mut Ui, id: &str, title: &str, cards: &[Card], acts: &mut Vec<Action>) {
    if cards.is_empty() {
        return;
    }
    let (l, r) = shelf_header(ui, title, None, None, true);
    let nudge = r as i32 - l as i32;
    let tile = feed_tile(ui, true);
    h_scroll(ui, id, nudge, cards.len(), tile, 20.0, |ui| {
        ui.spacing_mut().item_spacing.x = 20.0;
        for c in cards {
            card(ui, c, tile, false, acts, None);
        }
    });
}

/// Wrapped grid of square/round cards (used by Library and filtered Search tabs).
fn card_grid(ui: &mut Ui, cards: &[Card], acts: &mut Vec<Action>) {
    ui.horizontal_wrapped(|ui| {
        ui.spacing_mut().item_spacing = vec2(20.0, 22.0);
        for c in cards {
            card(ui, c, CARD, false, acts, None);
        }
    });
}

/// Songs laid out in columns of `rows`, scrolling sideways (Quick picks). Clicking a
/// song starts its radio. Returns whether the arrows reached the end.
#[allow(clippy::too_many_arguments)]
fn song_grid(ui: &mut Ui, rows_ctx: &Rows, liked: &HashSet<String>, acts: &mut Vec<Action>, id: &str, title: &str, strap: Option<&str>, tracks: &[Track], rows: usize) -> bool {
    let (l, r) = shelf_header(ui, title, strap, None, true);
    let nudge = r as i32 - l as i32;
    let col_w = feed_tile(ui, false);
    let mut picked = None;
    let (_, reached_end) = h_scroll(ui, id, nudge, tracks.len().div_ceil(rows.max(1)), col_w, 20.0, |ui| {
        ui.spacing_mut().item_spacing.x = 20.0;
        for (c, col) in tracks.chunks(rows.max(1)).enumerate() {
            ui.allocate_ui(vec2(col_w, rows as f32 * 60.0), |ui| {
                ui.set_width(col_w);
                ui.vertical(|ui| {
                    for (i, t) in col.iter().enumerate() {
                        let o = rows_ctx.opts(liked, t, None, false);
                        if track_row(ui, t, &o, acts).clicked() {
                            picked = Some(c * rows + i);
                        }
                    }
                });
            });
        }
    });
    if let Some(i) = picked {
        acts.push(Action::Radio(tracks[i].clone()));
    }
    reached_end
}

/// Where a song list lives: the page its selection belongs to, and whether it's your own
/// playlist (so songs can be taken out of it).
struct ListCtx<'a> {
    sel: &'a mut Selection,
    page: &'a Page,
    own: bool,
}

/// A long song list; only the rows on screen are built. Clicking one plays `tracks` from it,
/// or picks it while selecting: Ctrl-click picks one song, Shift-click a run of them.
#[allow(clippy::too_many_arguments)]
fn list(ui: &mut Ui, rows: &Rows, liked: &HashSet<String>, tracks: &[Track], show_album: bool, number: impl Fn(usize, &Track) -> Option<usize>, cx: ListCtx, acts: &mut Vec<Action>) {
    let ListCtx { sel, page, own } = cx;
    let selecting = sel.on(page);
    let mods = ui.input(|i| i.modifiers);
    widgets::visible_rows(ui, tracks.len(), |ui, i| {
        let t = &tracks[i];
        let o = RowOpts {
            selected: selecting.then(|| sel.rows.contains(&i)),
            remove: own.then_some(i),
            ..rows.opts(liked, t, number(i, t), show_album)
        };
        if track_row(ui, t, &o, acts).clicked() {
            if selecting || mods.command || mods.shift {
                sel.pick(page, i, mods.shift);
            } else {
                acts.push(Action::Play(tracks.to_vec(), i));
            }
        }
    });
}

/// A list page's "Select" button: turns select mode on and off.
fn select_pill(ui: &mut Ui, sel: &mut Selection, page: &Page) {
    let on = sel.on(page);
    if pill(ui, if on { "Done" } else { "Select" }, Some(icon::LIST_CHECKS), false).clicked() {
        if on { sel.clear() } else { sel.start(page) }
    }
}

/// The songs a page lists, and whether they're your own playlist's.
fn selectable<'a>(app: &'a App, page: &Page) -> Option<(&'a [Track], bool)> {
    match page {
        Page::Album(id) | Page::Playlist(id) => {
            app.opened(id).map(|o| &o.c).map(|c| (c.tracks.as_slice(), app.logged_in && c.owned && !c.is_album))
        }
        Page::Library(LibTab::Songs) => app.opened(super::LIKED_MUSIC).map(|o| (o.c.tracks.as_slice(), false)),
        Page::Library(LibTab::History) => app.history.as_deref().map(|h| (h, false)),
        Page::Library(LibTab::Uploads) => app.uploads.as_deref().map(|u| (u, false)),
        _ => None,
    }
}

/// While selecting: a bar floating over the bottom of the page with what to do with the picks.
fn selection_bar(app: &mut App, ctx: &egui::Context, page: &Page, area: Rect) {
    if !app.selection.on(page) {
        return;
    }
    let Some((tracks, own)) = selectable(app, page) else { return };
    let n = tracks.len();
    let picked: Vec<Track> = app.selection.rows.iter().filter_map(|&i| tracks.get(i).cloned()).collect();
    let all = !picked.is_empty() && picked.len() == n;
    let all_liked = !picked.is_empty() && picked.iter().all(|t| app.liked.contains(&t.id));
    // Labelled buttons when there's room, icons with tooltips when the window is narrow.
    let wide = area.width() > 820.0;
    let button = |ui: &mut Ui, label: &str, glyph: char, primary: bool| {
        if wide { pill(ui, label, Some(glyph), primary) } else { widgets::icon_button(ui, glyph, 18.0, label, false) }
    };
    let mut acts = Vec::new();
    let mut toggle_all = false;
    let mut done = ctx.input(|i| i.key_pressed(egui::Key::Escape));
    egui::Area::new(egui::Id::unique("selection-bar"))
        .order(egui::Order::Foreground)
        .pivot(Align2::CENTER_BOTTOM)
        .fixed_pos(pos2(area.center().x, area.bottom() - 18.0))
        .show(ctx, |ui| {
            egui::Frame::new()
                .fill(theme::menu_fill())
                .corner_radius(14)
                .inner_margin(egui::Margin { left: 20, right: 10, top: 8, bottom: 8 })
                .shadow(egui::epaint::Shadow { offset: [0, 8], blur: 24, spread: 0, color: theme::shade(0.45) })
                .show(ui, |ui| {
                    ui.with_layout(egui::Layout::left_to_right(egui::Align::Center), |ui| {
                        ui.spacing_mut().item_spacing.x = 8.0;
                        let count = if picked.is_empty() { "Select songs".to_owned() } else { format!("{} selected", picked.len()) };
                        ui.label(RichText::new(count).font(theme::semibold(14.0)).color(theme::text()));
                        ui.add_space(10.0);
                        if !picked.is_empty() {
                            if button(ui, "Add to playlist", icon::LIST_PLUS, true).clicked() {
                                acts.push(Action::AddToPlaylist(picked.clone()));
                            }
                            if own && button(ui, "Remove from playlist", icon::LIST_MINUS, false).clicked() {
                                acts.push(Action::RemoveFromPlaylist(app.selection.rows.iter().copied().collect()));
                            }
                            if button(ui, if all_liked { "Remove like" } else { "Like" }, icon::HEART, false).clicked() {
                                acts.push(Action::LikeMany(picked.clone(), !all_liked));
                            }
                            if button(ui, "Add to queue", icon::LIST_MUSIC, false).clicked() {
                                acts.extend(picked.iter().cloned().map(Action::Enqueue));
                            }
                        }
                        toggle_all = button(ui, if all { "Select none" } else { "Select all" }, icon::LIST_CHECKS, false).clicked();
                        done |= widgets::icon_button(ui, icon::X, 18.0, "Done selecting", false).clicked();
                    });
                });
        });
    if toggle_all {
        let page = page.clone();
        app.selection.start(&page);
        if !all {
            app.selection.rows = (0..n).collect();
        }
    }
    if done || !acts.is_empty() {
        app.selection.clear();
    }
    app.actions.extend(acts);
}

// ------------------------------------------------------------------ home

fn home(app: &mut App, ui: &mut Ui, now: f64) {
    page_title(ui, "Home");
    // Local Recently Played renders immediately at 0 ms, even before the online feed loads.
    if !app.recent_tracks.is_empty() {
        let recent_cards: Vec<Card> = {
            let mut seen: HashSet<&str> = HashSet::new();
            app.recent_tracks
                .iter()
                .filter(|e| seen.insert(e.track.id.as_str()))
                .take(15)
                .map(|e| {
                    let t = &e.track;
                    Card {
                        title: t.title.clone(),
                        subtitle: t.artist_line(),
                        thumbs: t.thumbs.clone(),
                        target: Target::Song(t.clone()),
                        round: false,
                        links: t.artists.clone(),
                    }
                })
                .collect()
        };
        let (mut l, mut r, mut show_more, mut open_recap) = (false, false, false, false);
        ui.add_space(34.0);
        ui.horizontal(|ui| {
            ui.label(RichText::new("Recently played").font(theme::bold(21.0)).color(theme::text()));
            ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                r = widgets::icon_button(ui, icon::CHEVRON_RIGHT, 18.0, "Scroll Recently played right", false).clicked();
                l = widgets::icon_button(ui, icon::CHEVRON_LEFT, 18.0, "Scroll Recently played left", false).clicked();
                ui.add_space(6.0);
                if pill(ui, "Show more", Some(icon::CHEVRON_RIGHT), false).clicked() {
                    show_more = true;
                }
                ui.add_space(6.0);
                if pill(ui, "Recap", Some(icon::SPARKLES), false).clicked() {
                    open_recap = true;
                }
            });
        });
        ui.add_space(14.0);
        if show_more {
            app.actions.push(Action::Go(Page::RecentlyPlayed));
        } else if open_recap {
            app.actions.push(Action::Go(Page::Recap));
        }
        let nudge = r as i32 - l as i32;
        let tile = feed_tile(ui, true);
        {
            let acts = &mut app.actions;
            let liked = &app.liked;
            h_scroll(ui, "home-recent-local", nudge, recent_cards.len(), tile, 20.0, |ui| {
                ui.spacing_mut().item_spacing.x = 20.0;
                for c in &recent_cards {
                    let is_liked = matches!(&c.target, Target::Song(t) if liked.contains(&t.id));
                    card(ui, c, tile, is_liked, acts, None);
                }
            });
        }
    }
    // A refresh keeps showing the current feed; the skeleton is only for an empty one.
    if app.home.as_ref().is_none_or(|h| app.home_loading && h.shelves.is_empty()) {
        placeholder(app, ui, now, 3, CARD);
        return;
    }
    let rows = Rows::new(app, now);
    let Some(h) = &app.home else { return };
    if h.shelves.is_empty() {
        ui.add_space(40.0);
        ui.label(RichText::new("Nothing here yet").color(theme::text_dim()));
    }
    // Songs first: promote the first song shelf (Quick picks) above generic playlist shelves
    // so both new and returning listeners see playable songs immediately at the top of Home.
    let first_songs = h.shelves.iter().position(|s| matches!(s.kind, ShelfKind::Songs { .. }));
    let order: Vec<usize> = first_songs
        .into_iter()
        .chain((0..h.shelves.len()).filter(|&i| Some(i) != first_songs))
        .collect();
    let mut more_picks = None;
    for i in order {
        let s = &h.shelves[i];
        let id = format!("home-{i}-{}", s.title);
        match &s.kind {
            ShelfKind::Cards(cards) => {
                let (strap, thumb) = if s.title == "Listen again" { (None, None) } else { (s.strapline.as_deref(), s.strap_thumb.as_deref()) };
                let (l, r) = shelf_header(ui, &s.title, strap, thumb, true);
                let nudge = r as i32 - l as i32;
                let tile = feed_tile(ui, true);
                let acts = &mut app.actions;
                let liked = &app.liked;
                h_scroll(ui, &id, nudge, cards.len(), tile, 20.0, |ui| {
                    ui.spacing_mut().item_spacing.x = 20.0;
                    for c in cards {
                        let is_liked = matches!(&c.target, Target::Song(t) if liked.contains(&t.id));
                        card(ui, c, tile, is_liked, acts, None);
                    }
                });
            }
            ShelfKind::Songs { tracks, rows: n } => {
                let reached_end = song_grid(ui, &rows, &app.liked, &mut app.actions, &id, &s.title, s.strapline.as_deref(), tracks, *n);
                if s.title == "Quick picks" && reached_end && !h.picks_loading && !h.picks_expanded {
                    more_picks = tracks.last().map(|t| t.id.clone());
                }
            }
        }
    }
    let loading_more = h.loading_more.is_some();
    if let Some(seed) = more_picks
        && let Some(h) = &mut app.home
    {
        h.picks_loading = true;
        app.backend.request(crate::backend::Req::MoreQuickPicks(seed));
    }
    if loading_more {
        widgets::skeleton(ui, now, 1, CARD);
    }
}

// ------------------------------------------------------------------ recently played

fn recently_played(app: &mut App, ui: &mut Ui, now: f64) {
    page_title(ui, "Recently played");
    if app.recent_tracks.is_empty() {
        ui.add_space(20.0);
        ui.label(RichText::new("No recently played songs yet.").color(theme::text_dim()));
        ui.add_space(12.0);
        if pill(ui, "Back to Home", Some(icon::CHEVRON_LEFT), false).clicked() {
            app.actions.push(Action::Go(Page::Home));
        }
        return;
    }
    let all_tracks: Vec<Track> = app.recent_tracks.iter().map(|e| e.track.clone()).collect();
    let mut clear = false;
    ui.add_space(10.0);
    ui.horizontal(|ui| {
        ui.spacing_mut().item_spacing.x = 10.0;
        if pill(ui, "Play", Some(icon::PLAY), true).clicked() {
            app.actions.push(Action::Play(all_tracks.clone(), 0));
        }
        if pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() {
            app.actions.push(Action::PlayShuffled(all_tracks.clone()));
        }
        if pill(ui, "Recap", Some(icon::SPARKLES), false).clicked() {
            app.actions.push(Action::Go(Page::Recap));
        }
        ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
            if pill(ui, "Clear history", Some(icon::TRASH_2), false).clicked() {
                clear = true;
            }
        });
    });
    if clear {
        app.clear_recent();
        return;
    }
    let now_secs = super::now_unix_secs();
    let offset = crate::ytmapi::utc_offset_minutes();
    let mut groups: Vec<(String, Vec<(usize, u64, u32)>)> = Vec::new();
    for (idx, entry) in app.recent_tracks.iter().enumerate() {
        let label = super::recent_day_label(entry.played_at, now_secs, offset);
        if let Some((last_label, items)) = groups.last_mut()
            && *last_label == label
        {
            items.push((idx, entry.played_at, entry.plays));
        } else {
            groups.push((label, vec![(idx, entry.played_at, entry.plays)]));
        }
    }
    let rows = Rows::new(app, now);
    for (day_label, items) in groups {
        ui.add_space(22.0);
        ui.horizontal(|ui| {
            ui.label(RichText::new(&day_label).font(theme::bold(17.5)).color(theme::text()));
            ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                let count = if items.len() == 1 {
                    "1 song".to_owned()
                } else {
                    format!("{} songs", thousands(items.len() as u64))
                };
                ui.label(RichText::new(count).font(theme::regular(12.5)).color(theme::text_faint()));
            });
        });
        ui.add_space(6.0);
        let (line, _) = ui.allocate_exact_size(vec2(ui.available_width(), 1.0), Sense::hover());
        ui.painter().rect_filled(line, 0.0, theme::glass(0.08));
        ui.add_space(6.0);
        let exp_key = egui::Id::new(("recent-day-exp", &day_label));
        let expanded = ui.ctx().data(|d| d.get_temp::<bool>(exp_key).unwrap_or(false));
        let show_len = if expanded || items.len() <= 30 { items.len() } else { 30 };
        for &(flat_idx, played_at, plays) in &items[..show_len] {
            ui.push_id(("recent-row", flat_idx), |ui| {
                let t = &all_tracks[flat_idx];
                let o = rows.opts(&app.liked, t, None, true);
                let mut resp = track_row(ui, t, &o, &mut app.actions);
                if played_at > 0 {
                    let (h, m) = super::local_hm(played_at, offset);
                    let tip = if plays > 1 {
                        format!("Played {plays}x · last at {h:02}:{m:02}")
                    } else {
                        format!("Played at {h:02}:{m:02}")
                    };
                    resp = resp.on_hover_text(tip);
                }
                if resp.clicked() {
                    app.actions.push(Action::Play(all_tracks.clone(), flat_idx));
                }
            });
        }
        if items.len() > 30 {
            ui.add_space(4.0);
            let label = if expanded {
                "Show less".to_owned()
            } else {
                format!("Show all {} songs ({} more)", thousands(items.len() as u64), items.len() - 30)
            };
            if ui
                .add(egui::Button::new(RichText::new(label).font(theme::regular(12.5)).color(theme::text_dim())).frame(false))
                .on_hover_cursor(egui::CursorIcon::PointingHand)
                .clicked()
            {
                ui.ctx().data_mut(|d| d.insert_temp(exp_key, !expanded));
            }
        }
    }
}

// ------------------------------------------------------------------ recap

fn fmt_duration_human(secs: u64) -> String {
    let mins = secs / 60;
    let hours = mins / 60;
    let rem_mins = mins % 60;
    if hours > 0 {
        format!("{hours}h {rem_mins}m")
    } else if mins > 0 {
        format!("{mins}m")
    } else {
        format!("{secs}s")
    }
}

fn recap_page(app: &mut App, ui: &mut Ui, now: f64) {
    page_title(ui, "Recap");
    recap_body(app, ui, now);
}

fn recap_stat_card(ui: &mut Ui, width: f32, title: &str, value: &str, sub: &str, accent: Option<Color32>) {
    let (rect, _) = ui.allocate_exact_size(vec2(width, 96.0), Sense::hover());
    let fill = match accent {
        Some(a) => theme::with_alpha(a, 0.14),
        None => theme::glass(0.05),
    };
    let border = match accent {
        Some(a) => theme::with_alpha(a, 0.35),
        None => theme::glass(0.08),
    };
    ui.painter().rect(rect, 12.0, fill, egui::Stroke::new(1.0, border), egui::StrokeKind::Inside);
    let x = rect.left() + 16.0;
    let w = (rect.width() - 32.0).max(40.0);
    widgets::text_at(ui, pos2(x, rect.top() + 14.0), title, theme::semibold(12.0), theme::text_dim(), w);
    let val_col = accent.unwrap_or_else(theme::text);
    widgets::text_at(ui, pos2(x, rect.top() + 36.0), value, theme::bold(24.0), val_col, w);
    widgets::text_at(ui, pos2(x, rect.top() + 68.0), sub, theme::regular(12.0), theme::text_faint(), w);
}

fn recap_body(app: &mut App, ui: &mut Ui, now: f64) {
    ui.add_space(8.0);
    ui.horizontal(|ui| {
        ui.spacing_mut().item_spacing.x = 8.0;
        for r in super::RecapRange::ALL {
            if chip(ui, r.label(), app.recap_range == r).clicked() {
                app.recap_range = r;
            }
        }
    });
    let now_secs = super::now_unix_secs();
    let offset = crate::ytmapi::utc_offset_minutes();
    let stats = super::compute_recap(&app.recent_tracks, app.recap_range, now_secs, offset);
    if stats.total_plays == 0 {
        ui.add_space(28.0);
        ui.label(RichText::new("No listening stats for this period yet.").font(theme::semibold(15.0)).color(theme::text_dim()));
        ui.add_space(6.0);
        ui.label(RichText::new("Play a few songs and your local Recap cards, top artists, and daily chart will appear here.").color(theme::text_faint()));
        ui.add_space(12.0);
        ui.horizontal(|ui| {
            ui.spacing_mut().item_spacing.x = 8.0;
            if app.recap_range != super::RecapRange::All && pill(ui, "View all time", Some(icon::SPARKLES), true).clicked() {
                app.recap_range = super::RecapRange::All;
            }
            if pill(ui, "Back to Home", Some(icon::CHEVRON_LEFT), false).clicked() {
                app.actions.push(Action::Go(Page::Home));
            }
        });
        return;
    }

    let accent = app.accent_color();
    let top_artist_sub = stats
        .top_artists
        .first()
        .map_or_else(|| "Diverse picks".to_owned(), |a| format!("Top: {}", a.name));
    let song_sub = format!("{} plays", thousands(stats.total_plays));
    let time_sub = if stats.unique_tracks == 1 {
        "1 unique song".to_owned()
    } else {
        format!("{} unique songs", thousands(stats.unique_tracks as u64))
    };

    ui.add_space(18.0);
    let avail = ui.available_width();
    let gap = 12.0;
    let cards_data = [
        ("Listening time", fmt_duration_human(stats.total_secs), time_sub, Some(accent)),
        ("Songs played", thousands(stats.total_plays), song_sub, None),
        ("Artists", thousands(stats.unique_artists as u64), top_artist_sub, None),
        ("Peak activity", stats.peak_label.clone(), stats.peak_sub.clone(), None),
    ];
    if avail >= 680.0 {
        let cw = (avail - gap * 3.0) / 4.0;
        ui.horizontal(|ui| {
            ui.spacing_mut().item_spacing.x = gap;
            for (title, val, sub, col) in &cards_data {
                recap_stat_card(ui, cw, title, val, sub, *col);
            }
        });
    } else {
        let cw = ((avail - gap) / 2.0).max(120.0);
        for pair in cards_data.chunks(2) {
            ui.horizontal(|ui| {
                ui.spacing_mut().item_spacing.x = gap;
                for (title, val, sub, col) in pair {
                    recap_stat_card(ui, cw, title, val, sub, *col);
                }
            });
            ui.add_space(gap);
        }
    }

    // Listening Activity bar chart card.
    ui.add_space(18.0);
    let chart_h = 164.0;
    let (chart_rect, _) = ui.allocate_exact_size(vec2(avail, chart_h), Sense::hover());
    ui.painter().rect(
        chart_rect,
        12.0,
        theme::glass(0.05),
        egui::Stroke::new(1.0, theme::glass(0.08)),
        egui::StrokeKind::Inside,
    );
    widgets::text_at(
        ui,
        pos2(chart_rect.left() + 18.0, chart_rect.top() + 14.0),
        if app.recap_range == super::RecapRange::Today { "Activity by hour" } else { "Last 7 days" },
        theme::semibold(14.5),
        theme::text(),
        chart_rect.width() - 36.0,
    );
    let max_plays = stats.bars.iter().map(|b| b.1).max().unwrap_or(0).max(1);
    let plot = Rect::from_min_max(
        pos2(chart_rect.left() + 22.0, chart_rect.top() + 46.0),
        pos2(chart_rect.right() - 22.0, chart_rect.bottom() - 32.0),
    );
    let n = stats.bars.len().max(1);
    let slot_w = plot.width() / n as f32;
    let bar_w = (slot_w * 0.44).clamp(14.0, 44.0);
    for (i, (label, plays, secs)) in stats.bars.iter().enumerate() {
        let cx = plot.left() + slot_w * (i as f32 + 0.5);
        let frac = (*plays as f32) / (max_plays as f32);
        let h = if *plays == 0 { 4.0 } else { (plot.height() * frac).max(8.0) };
        let bar_rect = Rect::from_min_max(pos2(cx - bar_w * 0.5, plot.bottom() - h), pos2(cx + bar_w * 0.5, plot.bottom()));
        let hit = Rect::from_min_max(pos2(cx - slot_w * 0.45, plot.top()), pos2(cx + slot_w * 0.45, chart_rect.bottom() - 8.0));
        let resp = ui.interact(hit, ui.scope_id().with(("recap-bar", i)), Sense::hover());
        let tip = if *plays == 0 {
            format!("{label}: no plays")
        } else {
            format!("{label}: {} plays · {}", thousands(u64::from(*plays)), fmt_duration_human(*secs))
        };
        let hovered = resp.on_hover_text(tip).hovered();
        let fill = if *plays == 0 {
            theme::glass(0.08)
        } else if hovered {
            theme::lerp_color(accent, Color32::WHITE, 0.25)
        } else {
            theme::with_alpha(accent, 0.82)
        };
        ui.painter().rect_filled(bar_rect, (bar_w * 0.35).min(8.0), fill);
        let lbl_col = if hovered { theme::text() } else { theme::text_faint() };
        ui.painter().text(pos2(cx, chart_rect.bottom() - 16.0), Align2::CENTER_CENTER, label, theme::regular(11.5), lbl_col);
    }

    // Top Artists shelf.
    if !stats.top_artists.is_empty() {
        let artist_cards: Vec<Card> = stats
            .top_artists
            .iter()
            .map(|a| Card {
                title: a.name.clone(),
                subtitle: format!("{} plays · {}", thousands(u64::from(a.plays)), fmt_duration_human(a.secs)),
                thumbs: a.thumbs.clone(),
                target: match &a.id {
                    Some(id) => Target::Artist(id.clone()),
                    None => Target::Song(a.sample_track.clone()),
                },
                round: true,
                links: vec![],
            })
            .collect();
        let (l, r) = shelf_header(ui, "Top artists", None, None, true);
        let nudge = r as i32 - l as i32;
        let tile = feed_tile(ui, true);
        let acts = &mut app.actions;
        let liked = &app.liked;
        h_scroll(ui, "recap-top-artists", nudge, artist_cards.len(), tile, 20.0, |ui| {
            ui.spacing_mut().item_spacing.x = 20.0;
            for c in &artist_cards {
                let is_liked = matches!(&c.target, Target::Song(t) if liked.contains(&t.id));
                card(ui, c, tile, is_liked, acts, None);
            }
        });
    }

    // Top Songs ranked list.
    if !stats.top_songs.is_empty() {
        let top_tracks: Vec<Track> = stats.top_songs.iter().map(|(t, _, _)| t.clone()).collect();
        ui.add_space(30.0);
        ui.horizontal(|ui| {
            ui.label(RichText::new("Top songs").font(theme::bold(21.0)).color(theme::text()));
            ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                if pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() {
                    app.actions.push(Action::PlayShuffled(top_tracks.clone()));
                }
                ui.add_space(6.0);
                if pill(ui, "Play", Some(icon::PLAY), true).clicked() {
                    app.actions.push(Action::Play(top_tracks.clone(), 0));
                }
            });
        });
        ui.add_space(10.0);
        let rows = Rows::new(app, now);
        for (i, (t, plays, secs)) in stats.top_songs.iter().enumerate() {
            ui.push_id(("recap-song", i), |ui| {
                let o = rows.opts(&app.liked, t, Some(i + 1), true);
                let mut resp = track_row(ui, t, &o, &mut app.actions);
                resp = resp.on_hover_text(format!("{} plays · {}", thousands(u64::from(*plays)), fmt_duration_human(*secs)));
                if resp.clicked() {
                    app.actions.push(Action::Play(top_tracks.clone(), i));
                }
            });
        }
    }

    // Top Albums shelf.
    if !stats.top_albums.is_empty() {
        let album_cards: Vec<Card> = stats
            .top_albums
            .iter()
            .map(|a| Card {
                title: a.name.clone(),
                subtitle: format!("{} · {} plays", a.artist, thousands(u64::from(a.plays))),
                thumbs: a.thumbs.clone(),
                target: match &a.id {
                    Some(id) => Target::Album(id.clone()),
                    None => Target::Song(a.sample_track.clone()),
                },
                round: false,
                links: vec![],
            })
            .collect();
        let (l, r) = shelf_header(ui, "Top albums", None, None, true);
        let nudge = r as i32 - l as i32;
        let tile = feed_tile(ui, true);
        let acts = &mut app.actions;
        let liked = &app.liked;
        h_scroll(ui, "recap-top-albums", nudge, album_cards.len(), tile, 20.0, |ui| {
            ui.spacing_mut().item_spacing.x = 20.0;
            for c in &album_cards {
                let is_liked = matches!(&c.target, Target::Song(t) if liked.contains(&t.id));
                card(ui, c, tile, is_liked, acts, None);
            }
        });
    }
}

// ------------------------------------------------------------------ new

fn new(app: &mut App, ui: &mut Ui, now: f64) {
    page_title(ui, "New");
    if app.explore.is_none() {
        placeholder(app, ui, now, 2, CARD);
        return;
    }
    let rows = Rows::new(app, now);
    // The card rows need the whole app (motion lookups), so take the shelves out first.
    let (albums, charts) = {
        let Some(e) = &app.explore else { return };
        (e.new_albums.clone(), e.charts.clone())
    };
    let heading = if app.logged_in { "New releases for you" } else { "Popular new releases" };
    card_row(app, ui, "ex-new", heading, &albums);
    if let Some(e) = &app.explore
        && !e.top.is_empty()
    {
        song_grid(ui, &rows, &app.liked, &mut app.actions, "ex-top", "Top songs", None, &e.top, 4);
    }
    card_row(app, ui, "ex-charts", "Charts", &charts);
}

pub(super) fn page_title(ui: &mut Ui, title: &str) {
    // Left-aligned with the page's content, a little below the top edge.
    ui.add_space(18.0);
    let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width(), 42.0), Sense::hover());
    ui.painter().text(pos2(rect.left(), rect.center().y), Align2::LEFT_CENTER, title, theme::bold(34.0), theme::text());
}

// ------------------------------------------------------------------ search

fn search(app: &mut App, ui: &mut Ui, q: &str, now: f64) {
    let pick = super::transfer::pick_banner(app, ui);
    page_title(ui, "Search");
    ui.add_space(10.0);
    // Coming from a suggestion, the sidebar or a link, the field says what's shown.
    // Only when the route changed: clearing the box leaves the route alone until Enter.
    if app.search_synced != q {
        app.search_synced = q.to_owned();
        app.search_text = q.trim().to_owned();
        app.search_tab = super::SearchTab::All;
        app.search_sort = super::search_rank::SearchSort::BestMatch;
        app.search_podcasts_loading = false;
    }
    super::shell::search_field(app, ui, ui.available_width().min(560.0));
    if q.trim().is_empty() {
        ui.add_space(26.0);
        recent_searches(ui, app);
        return;
    }
    // Spotify / Apple Music-style filter pills: default `All` is pure music; `Podcasts` loads on-demand.
    ui.add_space(12.0);
    ui.horizontal_wrapped(|ui| {
        ui.spacing_mut().item_spacing = vec2(8.0, 8.0);
        for tab in super::SearchTab::ALL {
            if chip(ui, tab.label(), app.search_tab == tab).clicked() {
                app.search_tab = tab;
            }
        }
    });
    if app.search_tab == super::SearchTab::Podcasts {
        ui.add_space(14.0);
        let have = app.search_podcasts.as_ref().is_some_and(|(pq, _)| pq == q);
        if !have && !app.search_podcasts_loading {
            app.search_podcasts_loading = true;
            app.backend.request(crate::backend::Req::SearchPodcasts(q.to_owned()));
        }
        if !have {
            widgets::skeleton_rows(ui, now, 6);
            return;
        }
        let rows = Rows::new(app, now);
        let Some((_, episodes)) = &app.search_podcasts else { return };
        if episodes.is_empty() {
            ui.label(RichText::new("No podcast episodes found").font(theme::bold(20.0)).color(theme::text()));
            return;
        }
        ui.label(RichText::new("Podcasts").font(theme::bold(24.0)).color(theme::text()));
        ui.add_space(4.0);
        ui.label(RichText::new("Playing an episode stays isolated and won't mix podcasts into music autoplay.").font(theme::regular(12.5)).color(theme::text_dim()));
        ui.add_space(10.0);
        let acts = &mut app.actions;
        let liked = &app.liked;
        for t in episodes {
            let o = RowOpts { pick, ..rows.opts(liked, t, None, true) };
            if track_row(ui, t, &o, acts).clicked() {
                acts.push(if pick { Action::TransferPick(t.clone()) } else { Action::PlayPodcast(t.clone()) });
            }
        }
        return;
    }
    if app.search.as_ref().is_none_or(|r| r.query != q) {
        ui.add_space(14.0);
        placeholder(app, ui, now, 2, CARD);
        return;
    }
    let rows = Rows::new(app, now);
    let accent = app.accent_color();
    let tab = app.search_tab;
    let sort = app.search_sort;
    let mut switch_tab: Option<super::SearchTab> = None;
    let mut next_sort: Option<super::search_rank::SearchSort> = None;
    {
        let Some(r) = &app.search else { return };
        let acts = &mut app.actions;
        let liked = &app.liked;
        if r.tracks.is_empty() && r.artists.is_empty() && r.albums.is_empty() && r.playlists.is_empty() {
            ui.add_space(18.0);
            ui.label(RichText::new("No results").font(theme::bold(20.0)).color(theme::text()));
            return;
        }
        ui.add_space(14.0);
        match tab {
            super::SearchTab::All => {
                let top_pick = super::search_rank::pick_top_result(r, q);
                let avail_w = ui.available_width();
                let stacked = avail_w < 760.0;
                let card_w = if stacked { avail_w.min(460.0) } else { (avail_w * 0.40).clamp(320.0, 420.0) };
                let draw_songs = |ui: &mut Ui, acts: &mut Vec<Action>, switch_tab: &mut Option<super::SearchTab>| {
                    ui.horizontal(|ui| {
                        ui.label(RichText::new("Songs").font(theme::bold(24.0)));
                        if r.tracks.len() > 4 {
                            ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                                if pill(ui, "See all", Some(icon::CHEVRON_RIGHT), false).clicked() {
                                    *switch_tab = Some(super::SearchTab::Songs);
                                }
                            });
                        }
                    });
                    ui.add_space(8.0);
                    for t in r.tracks.iter().take(4) {
                        let o = RowOpts { pick, ..rows.opts(liked, t, None, true) };
                        if track_row(ui, t, &o, acts).clicked() {
                            acts.push(if pick { Action::TransferPick(t.clone()) } else { Action::Radio(t.clone()) });
                        }
                    }
                };
                if stacked {
                    if let Some(tp) = &top_pick {
                        let liked_it = tp.track_id.as_ref().is_some_and(|id| liked.contains(id));
                        top_result(ui, &tp.card, tp.kind_badge, card_w, accent, pick, liked_it, acts);
                        ui.add_space(20.0);
                    }
                    if !r.tracks.is_empty() {
                        draw_songs(ui, acts, &mut switch_tab);
                    }
                } else {
                    ui.horizontal_top(|ui| {
                        if let Some(tp) = &top_pick {
                            let liked_it = tp.track_id.as_ref().is_some_and(|id| liked.contains(id));
                            top_result(ui, &tp.card, tp.kind_badge, card_w, accent, pick, liked_it, acts);
                            ui.add_space(24.0);
                        }
                        if !r.tracks.is_empty() {
                            ui.vertical(|ui| draw_songs(ui, acts, &mut switch_tab));
                        }
                    });
                }
                card_row_plain(ui, "s-artists", "Artists", &r.artists, acts);
                card_row_plain(ui, "s-albums", "Albums", &r.albums, acts);
                card_row_plain(ui, "s-pl", "Playlists", &r.playlists, acts);
            }
            super::SearchTab::Songs => {
                ui.horizontal(|ui| {
                    ui.label(RichText::new("Songs").font(theme::bold(24.0)));
                    ui.add_space(6.0);
                    ui.label(RichText::new(format!("{} results", r.tracks.len())).font(theme::regular(13.0)).color(theme::text_dim()));
                    ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                        if pill(ui, "All results", Some(icon::CHEVRON_LEFT), false).clicked() {
                            switch_tab = Some(super::SearchTab::All);
                        }
                        ui.add_space(8.0);
                        for mode in super::search_rank::SearchSort::ALL.into_iter().rev() {
                            if chip(ui, mode.label(), sort == mode).clicked() {
                                next_sort = Some(mode);
                            }
                        }
                    });
                });
                ui.add_space(10.0);
                if r.tracks.is_empty() {
                    ui.label(RichText::new("No songs found").color(theme::text_dim()));
                } else {
                    for idx in super::search_rank::sorted_indices(&r.tracks, sort) {
                        let t = &r.tracks[idx];
                        let o = RowOpts { pick, ..rows.opts(liked, t, None, true) };
                        if track_row(ui, t, &o, acts).clicked() {
                            acts.push(if pick { Action::TransferPick(t.clone()) } else { Action::Radio(t.clone()) });
                        }
                    }
                }
            }
            super::SearchTab::Artists => {
                if r.artists.is_empty() {
                    ui.label(RichText::new("No artists found").color(theme::text_dim()));
                } else {
                    card_grid(ui, &r.artists, acts);
                }
            }
            super::SearchTab::Albums => {
                if r.albums.is_empty() {
                    ui.label(RichText::new("No albums found").color(theme::text_dim()));
                } else {
                    card_grid(ui, &r.albums, acts);
                }
            }
            super::SearchTab::Playlists => {
                if r.playlists.is_empty() {
                    ui.label(RichText::new("No playlists found").color(theme::text_dim()));
                } else {
                    card_grid(ui, &r.playlists, acts);
                }
            }
            super::SearchTab::Podcasts => unreachable!(),
        }
    }
    if let Some(next) = switch_tab {
        app.search_tab = next;
    }
    if let Some(s) = next_sort {
        app.search_sort = s;
    }
}

/// Apple's search landing: what was opened from the last few searches, with its artwork.
fn recent_searches(ui: &mut Ui, app: &mut App) {
    if app.recent_searches.is_empty() {
        ui.label(RichText::new("Search for artists, songs, albums and playlists.").font(theme::regular(15.0)).color(theme::text_dim()));
        return;
    }
    ui.label(RichText::new("Recently Searched").font(theme::bold(22.0)).color(theme::text()));
    ui.add_space(12.0);
    let w = ui.available_width().min(620.0);
    // The rows are cloned so a removal can be applied after the list is drawn.
    let recents = app.recent_searches.clone();
    let mut remove = None;
    for (i, r) in recents.iter().enumerate() {
        let (rect, resp) = ui.allocate_exact_size(vec2(w, 64.0), Sense::click());
        let resp = named(resp, &r.title).on_hover_cursor(egui::CursorIcon::PointingHand);
        let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.contains_pointer(), 0.12);
        ui.painter().rect_filled(rect, 10.0, theme::glass(0.05 + 0.06 * h));
        let art = Rect::from_min_size(rect.left_top() + vec2(8.0, 8.0), Vec2::splat(48.0));
        let radius = if r.round { 24.0 } else { 6.0 };
        match r.thumb.as_deref().filter(|u| !u.is_empty()) {
            Some(url) => {
                let thumbs = [crate::model::Thumb { url: url.to_owned(), width: 300, height: 300 }];
                paint_cover(ui, art, &thumbs, radius, 1.0);
            }
            None => {
                ui.painter().rect_filled(art, radius, theme::glass(0.1));
            }
        }
        let x = art.right() + 14.0;
        widgets::text_at(ui, pos2(x, rect.center().y - 17.0), &r.title, theme::semibold(15.0), theme::text(), rect.right() - x - 12.0);
        widgets::text_at(ui, pos2(x, rect.center().y + 4.0), &r.subtitle, theme::regular(13.0), theme::text_dim(), rect.right() - x - 12.0);
        egui::Popup::context_menu(&resp).show(|ui| {
            ui.set_min_width(200.0);
            if ui.button("Remove from Recently Searched").clicked() {
                remove = Some(i);
                ui.close();
            }
        });
        if resp.clicked() {
            app.actions.push(match &r.target {
                Some(t) => Action::Open(t.clone()),
                // An entry from an earlier version kept only the search.
                None => Action::Go(Page::Search(r.query.clone())),
            });
        }
        ui.add_space(6.0);
    }
    if let Some(i) = remove {
        app.recent_searches.remove(i);
    }
}

/// `pick`: choosing a transfer match, so clicking a song picks it.
#[allow(clippy::too_many_arguments)]
fn top_result(ui: &mut Ui, c: &Card, kind_badge: &str, width: f32, accent: Color32, pick: bool, liked: bool, acts: &mut Vec<Action>) {
    ui.vertical(|ui| {
        ui.label(RichText::new("Top result").font(theme::bold(24.0)));
        ui.add_space(8.0);
        let (rect, resp) = ui.allocate_exact_size(vec2(width, 236.0), Sense::click());
        let resp = named(resp, &c.title).on_hover_cursor(egui::CursorIcon::PointingHand);
        let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.contains_pointer(), 0.2);
        ui.painter().rect_filled(rect, 14.0, theme::glass(0.07 + 0.05 * h));
        ui.painter().rect_stroke(rect, 14.0, egui::Stroke::new(1.0, theme::glass(0.06 + 0.06 * h)), egui::StrokeKind::Inside);
        let img = Rect::from_min_size(rect.min + vec2(20.0, 20.0), Vec2::splat(104.0));
        paint_cover(ui, img, &c.thumbs, if c.round { 52.0 } else { theme::card_radius() }, 1.0);
        let x = rect.left() + 20.0;
        let max_text_w = (rect.width() - 96.0).max(140.0);
        widgets::text_at(ui, pos2(x, img.bottom() + 14.0), &c.title, theme::bold(25.0), theme::text(), rect.width() - 40.0);
        // Subtle Spotify-style kind pill ("Artist" / "Song" / "Album") + linked subtitle beside it.
        let badge_g = widgets::galley(ui, kind_badge, theme::semibold(11.5), theme::text(), 80.0);
        let badge_w = badge_g.size().x + 16.0;
        let badge_rect = Rect::from_min_size(pos2(x, img.bottom() + 50.0), vec2(badge_w, 22.0));
        ui.painter().rect_filled(badge_rect, 11.0, theme::glass(0.14));
        ui.painter().galley(badge_rect.center() - badge_g.size() / 2.0, badge_g, theme::text());
        if !c.subtitle.is_empty() {
            let sub_x = badge_rect.right() + 8.0;
            let sub_w = (x + max_text_w - sub_x).max(60.0);
            widgets::linked_text(ui, pos2(sub_x, badge_rect.top() + 2.0), &c.subtitle, &c.links, theme::regular(13.5), theme::text_dim(), sub_w, acts);
        }
        // Floating play button tinted with accent color on hover.
        let pc = rect.right_bottom() + vec2(-42.0, -42.0 + 5.0 * (1.0 - h));
        let pr = Rect::from_center_size(pc, Vec2::splat(52.0));
        let active = widgets::active_state(ui, &c.target);
        let playing = active == Some(true);
        let label = format!("{} {}", if playing { "Pause" } else { "Play" }, c.title);
        let p = named(ui.interact(pr, resp.id.with("play"), Sense::click()), &label).on_hover_cursor(egui::CursorIcon::PointingHand);
        let btn_col = theme::lerp_color(theme::with_alpha(accent, 0.85), accent, h);
        ui.painter().circle_filled(pc + vec2(0.0, 2.0), 26.0, theme::shade(0.28 * (0.4 + 0.6 * h)));
        ui.painter().circle_filled(pc, 26.0, btn_col);
        let nudge = if playing { 0.0 } else { 1.5 };
        let lum = 0.299 * accent.r() as f32 + 0.587 * accent.g() as f32 + 0.114 * accent.b() as f32;
        let fg = if lum > 150.0 { Color32::from_gray(15) } else { Color32::WHITE };
        widgets::play_pause_glyph(ui, pc + vec2(nudge, 0.0), 10.0, fg, playing);
        if p.clicked() {
            acts.push(match &c.target {
                _ if active.is_some() => Action::TogglePlay,
                Target::Song(t) => Action::Radio(t.clone()),
                t => Action::PlayCollection(t.clone(), false),
            });
        } else if resp.clicked() {
            acts.push(match &c.target {
                Target::Song(t) if pick => Action::TransferPick(t.clone()),
                t => Action::Open(t.clone()),
            });
        }
        // Right-click the box for the same menu the tile's ⋮ carries.
        egui::Popup::context_menu(&resp).show(|ui| widgets::card_menu_contents(ui, c, liked, acts));
    });
}

// ------------------------------------------------------------------ album / playlist

fn collection(app: &mut App, ui: &mut Ui, id: &str, now: f64) {
    if app.opened(id).is_none() {
        placeholder(app, ui, now, 1, 232.0);
        return;
    }
    let rows = Rows::new(app, now);
    // The header's motion sleeve, asked for before the release is borrowed below.
    // Albums only: playlist covers stay still.
    let (release, artist) = match app.opened(id) {
        Some(o) => (o.c.title.clone(), o.c.artists.first().map(|a| a.name.clone()).unwrap_or_else(|| o.c.byline())),
        None => (String::new(), String::new()),
    };
    let animated = app.opened(id).is_some_and(|o| o.c.is_album);
    if animated {
        app.apple_cover(&release, &artist, None);
    }
    let px = (232.0 * ui.ctx().pixels_per_point()).round().max(256.0) as u32;
    let sprite = if animated { app.apple_sprite(ui.ctx(), &release, &artist, None, px) } else { None };
    let Some(o) = app.lists.get(id) else { return };
    let (c, more) = (&o.c, app.receiving(id));
    let acts = &mut app.actions;
    let tracks = &c.tracks;
    let is_album = c.is_album;
    let filter_on = app.coll_search.as_ref().is_some_and(|(fid, _)| fid == id);
    let selecting = app.selection.on(&app.page);
    let mut toggle_search = false;
    let mut start_select = false;
    let mut stop_select = false;
    ui.add_space(18.0);
    ui.horizontal_top(|ui| {
        let (img, _) = ui.allocate_exact_size(Vec2::splat(232.0), Sense::hover());
        widgets::soft_shadow(ui, img, 10.0, 40.0, 0.5);
        paint_cover(ui, img, &c.thumbs, theme::card_radius() + 2.0, 1.0);
        if let Some(s) = &sprite {
            widgets::paint_motion(ui, img, theme::card_radius() + 2.0, s);
        }
        ui.add_space(26.0);
        ui.vertical(|ui| {
            ui.set_max_width(ui.available_width().min(760.0));
            ui.add_space(24.0);
            ui.label(RichText::new(if is_album { "ALBUM" } else { "PLAYLIST" }).font(theme::semibold(12.0)).color(theme::text_dim()));
            ui.label(RichText::new(&c.title).font(theme::bold(40.0)).color(theme::text()));
            ui.add_space(2.0);
            let (r, _) = ui.allocate_exact_size(vec2(ui.available_width(), 20.0), Sense::hover());
            widgets::linked_text(ui, r.min, &c.byline(), &c.artists, theme::regular(15.0), theme::text_dim(), r.width(), acts);
            let total: u32 = tracks.iter().filter_map(|t| t.duration).sum();
            if total > 0 {
                ui.label(
                    RichText::new(format!("{} songs • {} min", tracks.len(), total / 60)).font(theme::regular(13.5)).color(theme::text_faint()),
                );
            }
            if let Some(d) = c.description.as_deref().filter(|d| !d.trim().is_empty()) {
                ui.add_space(6.0);
                let g = widgets::galley_wrapped(ui, d.trim(), theme::regular(13.5), theme::text_dim(), ui.available_width(), 2);
                ui.label(g);
            }
            ui.add_space(16.0);
            let target = if is_album { Target::Album(id.to_owned()) } else { Target::Playlist(id.to_owned()) };
            // Liked Music and Episodes for later are the account's own lists: they can't be
            // saved, removed, edited or deleted.
            let auto = matches!(id, "LM" | "SE");
            let saved = app.library.as_ref().is_some_and(|l| {
                let cards = if is_album { &l.albums } else { &l.playlists };
                cards.iter().any(|card| card.target == target)
            });
            // Saving only applies to someone else's playlist or an album.
            let save_id = if is_album { c.save_id.clone() } else { (!c.owned).then(|| id.to_owned()) };
            let owned = !is_album && c.owned;
            ui.horizontal(|ui| {
                ui.spacing_mut().item_spacing = vec2(10.0, 0.0);
                play_pill(ui, acts, &target, tracks);
                if circle_action(ui, CircleGlyph::Char(icon::SHUFFLE), "Shuffle", false).clicked() && !tracks.is_empty() {
                    acts.push(Action::PlayShuffled(tracks.clone()));
                }
                if circle_action(ui, CircleGlyph::Char(icon::SEARCH), "Search in this list", filter_on).clicked() {
                    toggle_search = true;
                }
                let more = circle_action(ui, CircleGlyph::More, "More", false);
                egui::Popup::menu(&more).show(|ui| {
                    ui.set_width(226.0);
                    ui.add_space(3.0);
                    if let Some(first) = tracks.first()
                        && widgets::menu_action(ui, Some(icon::RADIO), "Start radio")
                    {
                        acts.push(Action::Radio(first.clone()));
                    }
                    if let Some(save_id) = save_id.clone()
                        && widgets::menu_action(ui, Some(icon::LIBRARY), if saved { "Remove from library" } else { "Save to library" })
                    {
                        acts.push(Action::SaveCollection(save_id, !saved));
                    }
                    if app.logged_in && !auto && !tracks.is_empty() {
                        if widgets::menu_action(ui, Some(icon::LIST_CHECKS), if selecting { "Done selecting" } else { "Select" }) {
                            if selecting { stop_select = true } else { start_select = true }
                        }
                    }
                    if app.logged_in && !auto && (save_id.is_some() || owned) {
                        ui.separator();
                    }
                    if owned {
                        if widgets::menu_action(ui, Some(icon::MUSIC), "Edit playlist") {
                            acts.push(Action::EditPlaylist);
                        }
                        if widgets::menu_action(ui, Some(icon::USERS), "Collaborate") {
                            acts.push(Action::Collaborate);
                        }
                        if widgets::menu_action(ui, Some(icon::TRASH_2), "Delete playlist") {
                            acts.push(Action::DeletePlaylist);
                        }
                    }
                    if app.logged_in && !auto && !owned && save_id.is_none() {
                        ui.separator();
                    }
                    if widgets::menu_action(ui, Some(icon::LINK), "Share") {
                        acts.push(Action::Share(target.clone()));
                    }
                    ui.add_space(3.0);
                });
            });
            if toggle_search {
                let closing = app.coll_search.as_ref().is_some_and(|(fid, _)| fid == id);
                app.coll_search = (!closing).then(|| (id.to_owned(), String::new()));
            }
            if start_select {
                app.selection.start(&app.page);
            }
            if stop_select {
                app.selection.clear();
            }

        });
    });
    let mut dismiss_search = false;
    if let Some((fid, query)) = &mut app.coll_search
        && fid == id
    {
        ui.add_space(14.0);
        let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width().min(420.0), 40.0), Sense::hover());
        ui.painter().rect_filled(rect, 20.0, theme::glass(0.09));
        widgets::icon_at(ui, pos2(rect.left() + 20.0, rect.center().y), icon::SEARCH, 16.0, theme::text_dim());
        let clearable = !query.is_empty();
        let inner = Rect::from_min_max(pos2(rect.left() + 40.0, rect.top() + 4.0), pos2(rect.right() - if clearable { 40.0 } else { 16.0 }, rect.bottom() - 4.0));
        let edit = ui.put(
            inner,
            egui::TextEdit::singleline(query)
                .hint_text(egui::RichText::new("Search in this list").color(theme::text_faint()))
                .font(theme::regular(14.0))
                .vertical_align(egui::Align::Center)
                .frame(egui::Frame::NONE)
                .desired_width(inner.width()),
        );
        if toggle_search {
            edit.request_focus();
        } else if !edit.has_focus() && query.is_empty() {
            // Left alone empty, the field goes away instead of sitting over the list.
            dismiss_search = true;
        }
        if clearable {
            let x = Rect::from_center_size(pos2(rect.right() - 20.0, rect.center().y), Vec2::splat(26.0));
            let resp = named(ui.interact(x, ui.scope_id().with("coll-clear"), Sense::click()), "Clear search").on_hover_cursor(egui::CursorIcon::PointingHand);
            widgets::icon_at(ui, x.center(), icon::X, 14.0, theme::text_dim());
            if resp.clicked() {
                query.clear();
            }
        }
        ui.add_space(18.0);
    } else {
        ui.add_space(26.0);
    }
    if dismiss_search {
        app.coll_search = None;
    }
    let needle = app.coll_search.as_ref().filter(|(fid, _)| fid == id).map(|(_, q)| q.trim().to_lowercase()).unwrap_or_default();
    let filtered: Vec<Track> = if needle.is_empty() {
        Vec::new()
    } else {
        c.tracks
            .iter()
            .filter(|t| {
                t.title.to_lowercase().contains(&needle)
                    || t.artist_line().to_lowercase().contains(&needle)
                    || t.album.as_ref().is_some_and(|a| a.name.to_lowercase().contains(&needle))
            })
            .cloned()
            .collect()
    };
    let shown: &[Track] = if needle.is_empty() { tracks } else { &filtered };
    let number = |i: usize, t: &Track| is_album.then(|| t.track_nr.map_or(i + 1, |n| n as usize));
    let own = app.logged_in && c.owned && !is_album;
    list(ui, &rows, &app.liked, shown, !is_album, number, ListCtx { sel: &mut app.selection, page: &app.page, own }, acts);
    if more {
        widgets::skeleton_rows(ui, now, 3);
    }
}

// ------------------------------------------------------------------ artist

/// Apple's wordmark for the artist, bottom-left at `base`, no wider than `max_w`.
/// False until the image is ready, so the caller can draw the name instead.
fn wordmark(ui: &Ui, base: egui::Pos2, logo: &crate::apple::LogoSrc, max_w: f32) -> bool {
    let aspect = logo.w.max(1) as f32 / logo.h.max(1) as f32;
    let mut size = vec2(72.0 * aspect, 72.0);
    if size.x > max_w {
        size = vec2(max_w, max_w / aspect);
    }
    let url = logo.at_height((size.y * 2.0) as u32);
    let ready = matches!(egui::Image::new(url.as_str()).load_for_size(ui.ctx(), size), Ok(egui::load::TexturePoll::Ready { .. }));
    if ready {
        let rect = Rect::from_min_size(pos2(base.x, base.y - 40.0 - size.y), size);
        let uv = Rect::from_min_max(pos2(0.0, 0.0), pos2(1.0, 1.0));
        widgets::paint_remote(ui, &url, rect, 0.0, uv, Color32::WHITE);
    }
    ready
}

fn artist(app: &mut App, ui: &mut Ui, id: &str, now: f64) {
    if app.artist.as_ref().is_none_or(|a| a.id != id) {
        placeholder(app, ui, now, 2, CARD);
        return;
    }
    let rows = Rows::new(app, now);
    let accent = app.accent_color();
    // Apple's own page for this artist: their display name and the hero clip. Artists
    // Apple has no clip for (Charli xcx) keep the still banner.
    let apple = app.apple_artists.get(id).and_then(|o| o.clone());
    let name = apple.as_ref().map(|x| x.name.clone()).unwrap_or_else(|| app.artist.as_ref().map(|a| a.name.clone()).unwrap_or_default());
    // Apple's search misses once now and then. While the page is open, ask again after
    // the cooldown rather than waiting for the listener to come back to it.
    if apple.is_none() {
        let key = format!("artist:{id}");
        let cooling = app.apple_missed.get(&key).is_some_and(|t| t.elapsed() < std::time::Duration::from_secs(120));
        if !cooling && app.apple_waiting.insert(key) {
            app.backend.request(crate::backend::Req::AppleArtist { id: id.to_owned(), name: name.clone() });
        }
    }
    // Apple's wordmark wins the hero; failing one, the listener's signature service;
    // failing that, the name in type. A lettered artist still has their signature
    // asked for, because it signs the About section below instead of the hero.
    let signature = app.signature_texture(ui.ctx(), &name);
    let Some(a) = &app.artist else { return };
    let acts = &mut app.actions;
    let top = &a.top;
    // Hero banner fading into the page.
    let w = ui.available_width();
    let hero_h = (w * 0.34).clamp(240.0, 380.0);
    let (hero, _) = ui.allocate_exact_size(vec2(w, hero_h), Sense::hover());
    if let Some(t) = a.banner.iter().max_by_key(|t| t.width) {
        let img_ratio = if t.height > 0 { t.width as f32 / t.height as f32 } else { 16.0 / 9.0 };
        // Cover-fit: crop the image's top band to the hero's aspect.
        let vis_h = (img_ratio / (w / hero_h)).min(1.0);
        let uv = Rect::from_min_max(pos2(0.0, 0.0), pos2(1.0, vis_h));
        ui.painter().rect_filled(hero, 14.0, theme::glass(0.07));
        widgets::paint_remote(ui, &t.url, hero, 14.0, uv, Color32::WHITE);
    } else {
        ui.painter().rect_filled(hero, 14.0, theme::with_alpha(accent, 0.25));
    }
    super::shell::vgradient(ui.painter(), Rect::from_min_max(pos2(hero.left(), hero.center().y - 40.0), hero.max), Color32::TRANSPARENT, theme::shade(0.85));
    let base = hero.left_bottom() + vec2(28.0, -30.0);
    // Apple letters some artists a wordmark image instead of setting their name in type.
    // Until it downloads (or when there's none) the typed name stands in.
    let drawn = apple.as_ref().and_then(|x| x.logo.as_ref()).is_some_and(|logo| wordmark(ui, base, logo, w * 0.62));
    if !drawn {
        match &signature {
            // The artist's own hand, credited above it the way a page signs itself off.
            Some(tex) => {
                let tex_size = tex.size_vec2();
                let aspect = tex_size.x / tex_size.y.max(1.0);
                let mut size = vec2(96.0 * aspect, 96.0);
                let max_w = (w * 0.42).min(340.0);
                if size.x > max_w {
                    size = vec2(max_w, max_w / aspect);
                }
                let rect = Rect::from_min_size(pos2(base.x, base.y - 40.0 - size.y), size);
                ui.painter().text(pos2(base.x, rect.top() - 8.0), Align2::LEFT_BOTTOM, format!("Signed by {name}"), theme::regular(12.0), Color32::from_white_alpha(199));
                let tex = egui::load::SizedTexture::from_handle(tex);
                egui::Image::from_texture(tex).uv(Rect::from_min_max(pos2(0.0, 0.0), pos2(1.0, 1.0))).paint_at(ui, rect);
            }
            None => {
                ui.painter().text(base - vec2(0.0, 44.0), Align2::LEFT_BOTTOM, &name, theme::bold(58.0), Color32::WHITE);
            }
        }
    }
    if let Some(s) = a.subscribers {
        ui.painter().text(base - vec2(0.0, 18.0), Align2::LEFT_BOTTOM, format!("{} subscribers", compact(s)), theme::regular(14.0), theme::text_dim());
    }
    ui.add_space(18.0);
    ui.horizontal(|ui| {
        ui.spacing_mut().item_spacing.x = 10.0;
        play_pill(ui, acts, &Target::Artist(id.to_owned()), top);
        if pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() && !top.is_empty() {
            acts.push(Action::PlayShuffled(top.clone()));
        }
        if let Some(first) = top.first()
            && pill(ui, "Radio", Some(icon::RADIO), false).clicked() {
                acts.push(Action::Radio(first.clone()));
            }
    });
    if !top.is_empty() {
        ui.add_space(26.0);
        ui.horizontal(|ui| {
            ui.label(RichText::new("Top songs").font(theme::bold(24.0)).color(theme::text()));
            if let Some(pl) = &a.top_playlist {
                ui.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                    if pill(ui, "Show all", None, false).clicked() {
                        acts.push(Action::Open(Target::Playlist(pl.clone())));
                    }
                });
            }
        });
        ui.add_space(12.0);
        for (i, t) in top.iter().enumerate().take(5) {
            let o = rows.opts(&app.liked, t, None, true);
            if track_row(ui, t, &o, acts).clicked() {
                acts.push(Action::Play(top.clone(), i));
            }
        }
    }
    card_row_plain(ui, "a-albums", "Albums & singles", &a.albums, acts);
    card_row_plain(ui, "a-pl", "Featured on", &a.playlists, acts);
    card_row_plain(ui, "a-sim", "Fans might also like", &a.similar, acts);
    if let Some(d) = a.description.as_deref().filter(|d| !d.trim().is_empty()) {
        shelf_header(ui, "About", None, None, false);
        let full = ui.available_width().min(820.0);
        // A lettered artist's signature can't be the hero, so it signs the About
        // section beside the prose the way a page signs itself off.
        let beside = drawn.then_some(signature.as_ref()).flatten();
        if let Some(tex) = beside {
            ui.horizontal_top(|ui| {
                let sig_w = (full * 0.28).clamp(120.0, 210.0);
                let text_w = (full - sig_w - 32.0).max(220.0);
                let g = widgets::galley_wrapped(ui, d.trim(), theme::regular(14.5), theme::text_dim(), text_w, 8);
                ui.label(g);
                ui.add_space(32.0);
                let tex_size = tex.size_vec2();
                let aspect = tex_size.x / tex_size.y.max(1.0);
                let mut size = vec2(sig_w, sig_w / aspect);
                if size.y > 140.0 {
                    size = vec2(140.0 * aspect, 140.0);
                }
                let (rect, _) = ui.allocate_exact_size(vec2(size.x, size.y + 22.0), Sense::hover());
                ui.painter().text(rect.left_top(), Align2::LEFT_TOP, format!("Signed by {name}"), theme::regular(12.0), Color32::from_white_alpha(199));
                let img = Rect::from_min_size(pos2(rect.left(), rect.top() + 22.0), size);
                let tex = egui::load::SizedTexture::from_handle(tex);
                egui::Image::from_texture(tex).uv(Rect::from_min_max(pos2(0.0, 0.0), pos2(1.0, 1.0))).paint_at(ui, img);
            });
        } else {
            let g = widgets::galley_wrapped(ui, d.trim(), theme::regular(14.5), theme::text_dim(), full, 8);
            ui.label(g);
        }
    }
}

// ------------------------------------------------------------------ library

fn library(app: &mut App, ui: &mut Ui, tab: LibTab, now: f64) {
    page_title(ui, "Library");
    if !app.logged_in {
        ui.add_space(10.0);
        ui.label(RichText::new("Sign in to see your playlists, liked songs and history.").color(theme::text_dim()));
        ui.add_space(12.0);
        if pill(ui, "Sign in with Google", Some(icon::CIRCLE_USER), true).clicked() {
            app.start_sign_in(ui.ctx());
        }
        return;
    }
    ui.add_space(12.0);
    ui.horizontal(|ui| {
        ui.spacing_mut().item_spacing.x = 10.0;
        for (t, label) in [(LibTab::Playlists, "Playlists"), (LibTab::Songs, "Liked songs"), (LibTab::Albums, "Albums"), (LibTab::History, "History"), (LibTab::Recap, "Recap"), (LibTab::Uploads, "Uploads")] {
            if chip(ui, label, tab == t).clicked() {
                // Tabs swap in place (no history entry); the current one refreshes.
                if tab == t {
                    app.refresh();
                } else {
                    app.page = Page::Library(t);
                    app.page_loaded();
                }
            }
        }
    });
    ui.add_space(12.0);
    let rows = Rows::new(app, now);
    let plain = |_: usize, _: &Track| None;
    match tab {
        LibTab::History => {
            if app.history.is_none() {
                placeholder(app, ui, now, 1, 48.0);
                return;
            }
            let Some(h) = &app.history else { return };
            list(ui, &rows, &app.liked, h, true, plain, ListCtx { sel: &mut app.selection, page: &app.page, own: false }, &mut app.actions);
        }
        LibTab::Recap => recap_body(app, ui, now),
        LibTab::Uploads => {
            ui.horizontal(|ui| {
                if pill(ui, "Upload music", Some(icon::UPLOAD), true).clicked() {
                    app.pick_uploads(ui.ctx());
                }
                if app.uploads.as_ref().is_some_and(|u| !u.is_empty()) && pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() {
                    app.actions.push(Action::PlayShuffled(app.uploads.clone().unwrap_or_default()));
                }
            });
            ui.add_space(6.0);
            ui.label(RichText::new("Or drop audio files anywhere on the window. MP3, M4A, FLAC, OGG and WMA.").font(theme::regular(13.0)).color(theme::text_dim()));
            ui.add_space(12.0);
            if app.uploads.is_none() {
                placeholder(app, ui, now, 1, 48.0);
                return;
            }
            let Some(up) = &app.uploads else { return };
            if up.is_empty() {
                ui.add_space(20.0);
                ui.label(RichText::new("No uploads yet").color(theme::text_dim()));
            }
            list(ui, &rows, &app.liked, up, true, plain, ListCtx { sel: &mut app.selection, page: &app.page, own: false }, &mut app.actions);
        }
        // Liked Music, kept like any playlist.
        LibTab::Songs => {
            if app.opened(super::LIKED_MUSIC).is_none() {
                placeholder(app, ui, now, 1, 48.0);
                return;
            }
            let more = app.receiving(super::LIKED_MUSIC);
            let Some(o) = app.lists.get(super::LIKED_MUSIC) else { return };
            let liked = &o.c.tracks;
            if !liked.is_empty() {
                ui.horizontal(|ui| {
                    if pill(ui, "Play", Some(icon::PLAY), true).clicked() {
                        app.actions.push(Action::Play(liked.clone(), 0));
                    }
                    if pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() {
                        app.actions.push(Action::PlayShuffled(liked.clone()));
                    }
                    select_pill(ui, &mut app.selection, &app.page);
                });
                ui.add_space(10.0);
            }
            list(ui, &rows, &app.liked, liked, true, plain, ListCtx { sel: &mut app.selection, page: &app.page, own: false }, &mut app.actions);
            if more {
                widgets::skeleton_rows(ui, now, 3);
            }
        }
        _ => {
            if app.library.is_none() {
                placeholder(app, ui, now, 2, CARD);
                return;
            }
            let Some(lib) = &app.library else { return };
            match tab {
                LibTab::Playlists => {
                    if pill(ui, "New playlist", None, false).clicked() {
                        app.actions.push(Action::NewPlaylist(Vec::new()));
                    }
                    ui.add_space(14.0);
                    card_grid(ui, &lib.playlists, &mut app.actions)
                }
                LibTab::Albums => card_grid(ui, &lib.albums, &mut app.actions),
                LibTab::Songs | LibTab::History | LibTab::Recap | LibTab::Uploads => unreachable!(),
            }
        }
    }
}

// ------------------------------------------------------------------ downloads

fn downloads(app: &mut App, ui: &mut Ui, now: f64) {
    page_title(ui, "Downloads");
    let songs = crate::downloads::list();
    ui.add_space(4.0);
    ui.label(
        RichText::new(format!("{} songs \u{2022} {}", songs.len(), crate::downloads::folder().display()))
            .font(theme::regular(13.0))
            .color(theme::text_dim()),
    );
    ui.add_space(12.0);
    if songs.is_empty() {
        ui.label(RichText::new("No downloads yet").font(theme::semibold(16.0)).color(theme::text()));
        ui.add_space(4.0);
        ui.label(
            RichText::new("Right-click a song and choose Download to keep it on this computer, playable offline.")
                .font(theme::regular(13.0))
                .color(theme::text_dim()),
        );
        ui.add_space(10.0);
        if pill(ui, "Open folder", Some(icon::FOLDER_OPEN), false).clicked() {
            crate::downloads::open_folder();
        }
        return;
    }
    ui.horizontal(|ui| {
        if pill(ui, "Play", Some(icon::PLAY), true).clicked() {
            app.actions.push(Action::Play(songs.clone(), 0));
        }
        if pill(ui, "Shuffle", Some(icon::SHUFFLE), false).clicked() {
            app.actions.push(Action::PlayShuffled(songs.clone()));
        }
        if pill(ui, "Open folder", Some(icon::FOLDER_OPEN), false).clicked() {
            crate::downloads::open_folder();
        }
    });
    ui.add_space(12.0);
    let rows = Rows::new(app, now);
    list(ui, &rows, &app.liked, &songs, true, |_, _| None, ListCtx { sel: &mut app.selection, page: &app.page, own: false }, &mut app.actions);
}

// ------------------------------------------------------------------ settings

/// What the box above Settings is looking for: the words typed in it, the group being
/// drawn and whether any of the page was left standing.
#[derive(Clone, Default)]
struct SettingsSearch {
    /// Lowercased words; a row is in when every one of them is in it.
    words: Vec<String>,
    /// The heading of the group whose rows are being drawn.
    section: String,
    /// Draw the group's heading and card at all.
    shown: bool,
    /// Draw every row of the group: nothing is being looked for, or its heading matched.
    all: bool,
    /// Some group survived, so the page isn't empty.
    matched: bool,
}

/// Every row Settings drew while the box was empty — the list the box searches, since a
/// filtered page no longer draws the rows it hides.
#[derive(Clone, Default)]
struct SettingsRows(Vec<(String, String, String)>);

fn search_key() -> egui::Id {
    egui::Id::new("bitchord-settings-search")
}

fn rows_key() -> egui::Id {
    egui::Id::new("bitchord-settings-rows")
}

fn search_of(ui: &Ui) -> SettingsSearch {
    ui.data(|d| d.get_temp::<SettingsSearch>(search_key())).unwrap_or_default()
}

fn put_search(ui: &Ui, s: &SettingsSearch) {
    ui.data_mut(|d| d.insert_temp(search_key(), s.clone()));
}

/// Every word has to be in the text, in any order.
pub(super) fn settings_hit(text: &str, words: &[String]) -> bool {
    let text = text.to_lowercase();
    words.iter().all(|w| text.contains(w))
}

/// Whether the group being drawn survives the box at all — for the few notes Settings
/// draws that aren't rows.
fn settings_group_shown(ui: &Ui) -> bool {
    let s = search_of(ui);
    s.words.is_empty() || s.shown
}

/// Called by every row of Settings, `setting_row` and the hand-drawn ones alike: whether
/// to draw it, and what the box has to search through while the page is drawn whole.
pub(super) fn settings_row_shown(ui: &mut Ui, title: &str, desc: &str) -> bool {
    let s = search_of(ui);
    if s.words.is_empty() {
        let section = s.section.clone();
        ui.data_mut(|d| {
            let mut rows = d.get_temp::<SettingsRows>(rows_key()).unwrap_or_default();
            rows.0.push((section, title.to_owned(), desc.to_owned()));
            d.insert_temp(rows_key(), rows);
        });
        return true;
    }
    s.all || settings_hit(&format!("{title} {desc}"), &s.words)
}

fn settings(app: &mut App, ui: &mut Ui) {
    let words: Vec<String> = app.settings_search.split_whitespace().map(str::to_lowercase).collect();
    // The page drawn whole is what the box searches; a filtered one leaves that list alone.
    if words.is_empty() {
        ui.data_mut(|d| d.insert_temp(rows_key(), SettingsRows::default()));
    }
    put_search(ui, &SettingsSearch { words, ..Default::default() });
    // One centred column; every section shares its width.
    let avail = ui.available_width();
    let w = avail.min(920.0);
    ui.horizontal(|ui| {
        ui.add_space(((avail - w) / 2.0).max(0.0));
        ui.vertical(|ui| {
            ui.set_width(w);
            settings_body(app, ui);
            let s = search_of(ui);
            if !s.words.is_empty() && !s.matched {
                ui.add_space(14.0);
                ui.label(egui::RichText::new(format!("Nothing in Settings matches “{}”.", app.settings_search.trim())).color(theme::text_dim()));
            }
            ui.add_space(40.0);
        });
    });
    // Only Settings is filtered; the rest of the app draws every row it has.
    put_search(ui, &SettingsSearch::default());
}

fn settings_body(app: &mut App, ui: &mut Ui) {
    // A section opened from Account takes the column to itself, the way the site's
    // settings drill in.
    if app.jam_open {
        if super::jam::subpage(app, ui) {
            app.jam_open = false;
        }
        ui.add_space(40.0);
        return;
    }
    page_title(ui, "Settings");
    settings_search_bar(ui, &mut app.settings_search);
    ui.add_space(6.0);
    settings_account(app, ui);
    settings_playback(app, ui);
    settings_lyrics(app, ui);
    settings_appearance(app, ui);
    settings_downloads(app, ui);
    settings_window(app, ui);
    settings_network(app, ui);
    super::transfer::settings_section(app, ui);
    settings_shortcuts(app, ui);
    settings_about(app, ui);
}

/// The box above Settings: what's typed in it leaves only the sections and rows that say
/// it, and the page keeps its shape while it does.
fn settings_search_bar(ui: &mut Ui, query: &mut String) {
    ui.add_space(10.0);
    let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width().min(420.0), 40.0), Sense::hover());
    ui.painter().rect_filled(rect, 20.0, theme::glass(0.09));
    widgets::icon_at(ui, pos2(rect.left() + 20.0, rect.center().y), icon::SEARCH, 16.0, theme::text_dim());
    let clearable = !query.is_empty();
    let inner = Rect::from_min_max(pos2(rect.left() + 40.0, rect.top() + 4.0), pos2(rect.right() - if clearable { 40.0 } else { 16.0 }, rect.bottom() - 4.0));
    ui.put(
        inner,
        egui::TextEdit::singleline(query)
            .hint_text(egui::RichText::new("Search settings").color(theme::text_faint()))
            .font(theme::regular(14.0))
            .vertical_align(egui::Align::Center)
            .frame(egui::Frame::NONE)
            .desired_width(inner.width()),
    );
    if clearable {
        let x = Rect::from_center_size(pos2(rect.right() - 20.0, rect.center().y), Vec2::splat(26.0));
        let resp = ui.interact(x, ui.id().with("settings-search-clear"), Sense::click());
        widgets::icon_at(ui, x.center(), icon::X, 14.0, theme::text_dim());
        if resp.clicked() {
            query.clear();
        }
    }
    ui.add_space(4.0);
}

/// Settings › Account: signing in and out, and which channel to use.
fn settings_account(app: &mut App, ui: &mut Ui) {
    let who = if app.logged_in {
        app.account_name.clone().unwrap_or_else(|| "Signed in".to_owned())
    } else {
        "Not signed in".to_owned()
    };
    let dc = if app.discord_enabled { "Discord On" } else { "Discord Off" };
    let lfm = if app.lastfm_user.is_some() { "Last.fm Connected" } else { "Last.fm Off" };
    let summary = format!("{who} · {dc} · {lfm}");
    let keywords = "account google sign in sign out channel listen together jam connections discord card rich presence lead with the song show audio quality customize activity name last.fm scrobble";
    settings_collapsible(ui, "account", "Account & Connections", &summary, keywords, |ui| {
        let busy = app.signing_in.load(Ordering::Relaxed);
        let (mut sign_in, mut sign_out) = (false, false);
        // Asked again now and then while Settings shows: a failed ask, or a channel made since.
        let now = ui.input(|i| i.time);
        if app.logged_in && app.channels_asked.is_none_or(|at| now - at > 60.0) {
            app.channels_asked = Some(now);
            app.backend.request(crate::backend::Req::Channels);
        }
        let mut discord_enabled = app.discord_enabled;
        let prefs_before = app.discord_prefs.clone();
        settings_card(ui, |ui| {
            if app.logged_in {
                let name = app.account_name.clone().unwrap_or_else(|| "YouTube Music".to_owned());
                setting_row(ui, &name, Some("Signed in with Google. Your home feed, library and likes come from this account. Saved encrypted in Windows Credential Manager."), |ui| {
                    sign_out = pill(ui, "Sign out", Some(icon::LOG_OUT), false).clicked();
                });
                // Also with one, when the one in use isn't it (a brand channel since deleted).
                if app.channels.as_ref().is_some_and(|c| c.list.len() > 1 || !c.list.iter().any(|l| l.page_id == c.current)) {
                    divider(ui);
                    setting_row(ui, "Channel", Some("Your Google account and each YouTube channel it manages have their own library, likes, history and recommendations."), |ui| {
                        channel_picker(app, ui);
                    });
                }
            } else {
                setting_row(ui, "Not signed in", Some("Sign in to get your home feed, library and likes."), |ui| {
                    if busy {
                        ui.spinner();
                    } else {
                        sign_in = pill(ui, "Sign in with Google", Some(icon::CIRCLE_USER), true).clicked();
                    }
                });
            }
            divider(ui);
            // Listen together opens as its own section, under the account it borrows its name from.
            if open_row(ui, "Listen together", &format!("Play the same music at the same moment, on up to {} devices.", crate::jam::DEFAULT_MEMBERS)) {
                app.jam_open = true;
            }
            divider(ui);
            setting_row(ui, "Discord", Some("Show what you're playing on your Discord profile."), |ui| {
                toggle(ui, &mut discord_enabled, "Discord");
            });
            if app.discord_enabled {
                divider(ui);
                egui::Frame::new()
                    .fill(theme::glass(0.04))
                    .stroke(egui::Stroke::new(1.0, theme::glass(0.06)))
                    .corner_radius(10.0)
                    .inner_margin(egui::Margin::symmetric(14, 4))
                    .outer_margin(egui::Margin::symmetric(0, 8))
                    .show(ui, |ui| {
                        ui.set_width(ui.available_width());
                        ui.add_space(4.0);
                        ui.label(RichText::new("Discord card").font(theme::semibold(12.5)).color(theme::text_dim()));
                        setting_row(ui, "Lead with the song", Some("Discord repeats the song, not the artist, beside your name in a channel."), |ui| {
                            toggle(ui, &mut app.discord_prefs.lead_with_song, "Lead with the song");
                        });
                        divider(ui);
                        setting_row(ui, "Show audio quality", Some("Hi-Res, lossless and Dolby specs on the card's last line."), |ui| {
                            toggle(ui, &mut app.discord_prefs.show_quality, "Show audio quality");
                        });
                        divider(ui);
                        setting_row(ui, "Customize the card", Some("The activity and its name."), |ui| {
                            if toggle(ui, &mut app.discord_prefs.advanced, "Customize the card").changed() && !app.discord_prefs.advanced {
                                app.discord_prefs.reset_card();
                            }
                        });
                        if app.discord_prefs.advanced {
                            divider(ui);
                            setting_row(ui, "Activity", Some("The verb shown above the card."), |ui| {
                                let btn = dropdown_button(ui, app.discord_prefs.activity.label(), 220.0, "Activity");
                                egui::Popup::menu(&btn).show(|ui| {
                                    ui.set_width(220.0);
                                    ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                                    ui.add_space(4.0);
                                    for k in [crate::discord::ActivityKind::Listening, crate::discord::ActivityKind::Playing, crate::discord::ActivityKind::Watching, crate::discord::ActivityKind::Competing] {
                                        if option_row(ui, k.label(), k == app.discord_prefs.activity).clicked() {
                                            app.discord_prefs.activity = k;
                                            ui.close();
                                        }
                                    }
                                    ui.add_space(4.0);
                                });
                            });
                            divider(ui);
                            setting_row(ui, "Name", Some("What follows the verb. Empty shows Solace."), |ui| {
                                settings_field(ui, &mut app.discord_prefs.name, "Solace", 128);
                            });
                        }
                    });
            }
            divider(ui);
            let lfm_busy = app.lastfm_busy.load(Ordering::Relaxed);
            let desc = match &app.lastfm_user {
                Some(name) => format!("Scrobbling what you play to {name}'s profile."),
                None if lfm_busy => "Allow Solace on the Last.fm page that opened in your browser.".to_owned(),
                None => "Scrobble what you play to your Last.fm profile.".to_owned(),
            };
            let (mut connect, mut disconnect) = (false, false);
            setting_row(ui, "Last.fm", Some(&desc), |ui| {
                if app.lastfm_user.is_some() {
                    disconnect = pill(ui, "Disconnect", None, false).clicked();
                } else if lfm_busy {
                    ui.spinner();
                } else {
                    connect = pill(ui, "Connect", None, false).clicked();
                }
            });
            if connect {
                app.lastfm_sign_in();
            }
            if disconnect {
                app.lastfm_sign_out();
            }
        });
        if discord_enabled != app.discord_enabled {
            app.set_discord_enabled(discord_enabled);
        }
        if app.discord_prefs != prefs_before
            && let Some(d) = &app.discord
        {
            d.set_prefs(app.discord_prefs.clone());
        }
        if busy {
            ui.add_space(6.0);
            ui.label(RichText::new("Finish signing in in the window that opened.").font(theme::regular(12.5)).color(theme::text_dim()));
        }
        if sign_in {
            app.start_sign_in(ui.ctx());
        }
        if sign_out {
            app.backend.request(crate::backend::Req::Logout);
        }
    });
}

fn channel_picker(app: &mut App, ui: &mut Ui) {
    let Some(crate::backend::Channels { list, current, epoch }) = &app.channels else { return };
    // A brand channel often has the account's name: the handle, or "No channel" (as
    // YouTube's switcher says), tells them apart.
    let label = |c: &crate::ytm::Channel| match (&c.handle, c.has_channel) {
        (Some(h), _) => format!("{} ({h})", c.name),
        (None, false) => format!("{} (No channel)", c.name),
        (None, true) => c.name.clone(),
    };
    // The button is narrower: a handle alone is enough there.
    let shown = match list.iter().find(|c| c.page_id == *current) {
        Some(c) => c.handle.clone().unwrap_or_else(|| label(c)),
        None => "Another channel".to_owned(),
    };
    // A transfer would go on as the new channel.
    if app.transfer.running() {
        ui.label(RichText::new("Not while a transfer runs").font(theme::regular(13.0)).color(theme::text_dim()));
        return;
    }
    let switching = app.switching_to.is_some();
    let btn = dropdown_button(ui, if switching { "Switching…" } else { &shown }, 220.0, "Channel");
    let mut pick = None;
    egui::Popup::menu(&btn).show(|ui| {
        ui.set_width(300.0);
        ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
        egui::ScrollArea::vertical().max_height(320.0).show(ui, |ui| {
            ui.add_space(4.0);
            for c in list {
                if option_row(ui, &label(c), c.page_id == *current).clicked() {
                    pick = Some(c.clone());
                    ui.close();
                }
            }
            ui.add_space(4.0);
        });
    });
    if let Some(c) = pick.filter(|c| c.page_id != *current && !switching) {
        app.switching_to = Some(label(&c));
        app.backend.request(crate::backend::Req::SwitchChannel { page_id: c.page_id, epoch: *epoch });
    }
}

/// Settings › Playback.
fn settings_playback(app: &mut App, ui: &mut Ui) {
    let now = ui.input(|i| i.time);
    let timer = app.sleep_timer_label(now);
    let hires_count = app.hires_sources.iter().filter(|s| !s.trim().is_empty()).count();
    let hires = if hires_count > 0 { format!("Hi-Res ({hires_count})") } else { "Hi-Res Off".to_owned() };
    let summary = format!(
        "{} · Autoplay {} · Sleep timer {timer} · {hires}",
        app.audio_quality.short_label(),
        if app.autoplay { "On" } else { "Off" }
    );
    let keywords = "playback audio quality bitrate low data saver normal high lossless codec opus aac autoplay volume normalization logarithmic play songs not music videos output device headphones pause disconnect sleep timer custom manual automix crossfade length skip non-music sponsorblock hi-res audio addon dolby atmos direct source stream";
    settings_collapsible(ui, "playback", "Playback", &summary, keywords, |ui| {
    settings_card(ui, |ui| {
        let cur_q = app.audio_quality;
        let mut pick_q: Option<crate::backend::AudioQuality> = None;
        setting_row(
            ui,
            "Audio quality",
            Some("Streaming quality tier. Low saves data (~48-70 kbps), Normal uses ~128 kbps, High uses the highest standard stream (~160 kbps Opus or 256 kbps AAC), and Lossless prioritizes configured Hi-Res addons."),
            |ui| {
                let btn = dropdown_button(ui, cur_q.label(), 210.0, "Audio quality");
                egui::Popup::menu(&btn).show(|ui| {
                    ui.set_width(210.0);
                    ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                    ui.add_space(4.0);
                    for q in crate::backend::AudioQuality::ALL {
                        if option_row(ui, q.label(), q == cur_q).clicked() {
                            pick_q = Some(q);
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            },
        );
        if let Some(q) = pick_q {
            app.audio_quality = q;
            app.high_quality = matches!(q, crate::backend::AudioQuality::High | crate::backend::AudioQuality::Lossless);
            app.backend.set_audio_quality(q);
            app.toast(format!("Audio quality: {} (applies on next track)", q.short_label()));
        }
        divider(ui);
        let cur_codec = app.codec_pref;
        let mut pick_codec: Option<crate::backend::CodecPref> = None;
        setting_row(
            ui,
            "Preferred codec",
            Some("Auto picks Opus for best efficiency; switch to AAC if you prefer M4A/AAC playback."),
            |ui| {
                let btn = dropdown_button(ui, cur_codec.label(), 210.0, "Preferred codec");
                egui::Popup::menu(&btn).show(|ui| {
                    ui.set_width(210.0);
                    ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                    ui.add_space(4.0);
                    for c in crate::backend::CodecPref::ALL {
                        if option_row(ui, c.label(), c == cur_codec).clicked() {
                            pick_codec = Some(c);
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            },
        );
        if let Some(c) = pick_codec {
            app.codec_pref = c;
            app.backend.set_codec_pref(c);
        }
        divider(ui);
        setting_row(ui, "Autoplay", Some("Keep playing similar songs when the queue ends."), |ui| {
            toggle(ui, &mut app.autoplay, "Autoplay");
        });
        divider(ui);
        setting_row(ui, "Volume normalization", Some("Turn loud songs down to the same level, like YouTube Music does."), |ui| {
            if toggle(ui, &mut app.normalize, "Volume normalization").changed() {
                app.audio.set_normalize(app.normalize);
            }
        });
        divider(ui);
        setting_row(ui, "Logarithmic volume", Some("Space the volume slider out the way ears hear loudness, so quiet levels aren't squeezed into its first few pixels."), |ui| {
            if toggle(ui, &mut app.log_volume, "Logarithmic volume").changed() {
                app.audio.set_log_volume(app.log_volume);
            }
        });
        divider(ui);
        setting_row(ui, "Play songs, not music videos", Some("An official music video plays as its song, the album recording, when YouTube Music has one: no intros, skits or video-only edits. Lists still show what they hold."), |ui| {
            toggle(ui, &mut app.play_songs, "Play songs, not music videos");
        });
        divider(ui);
        setting_row(ui, "Output device", Some("Where the music plays. A picked device that isn't connected leaves it to Windows' default until it's back."), |ui| {
            output_device_picker(app, ui);
        });
        divider(ui);
        setting_row(ui, "Pause when audio device disconnects", Some("Automatically pause playback if headphones or the active audio device unplugs, instead of switching straight to speakers."), |ui| {
            if toggle(ui, &mut app.pause_on_disconnect, "Pause when audio device disconnects").changed() {
                app.audio.set_pause_on_disconnect(app.pause_on_disconnect);
            }
        });
        divider(ui);
        let now = ui.input(|i| i.time);
        let sleep_label = app.sleep_timer_label(now);
        let has_countdown = matches!(app.sleep_timer, Some(super::SleepTimer::At { .. }));
        let is_off = app.sleep_timer.is_none();
        let is_eos = matches!(app.sleep_timer, Some(super::SleepTimer::EndOfSong));
        let mut sleep_pick: Option<Option<super::SleepTimer>> = None;
        let mut sleep_extend = false;
        let mut sleep_custom: Option<u32> = None;
        setting_row(ui, "Sleep timer", Some("Gently fade out volume and pause playback after a timer or at the end of the current song."), |ui| {
            let btn = dropdown_button(ui, &sleep_label, 180.0, "Sleep timer");
            egui::Popup::menu(&btn).close_behavior(egui::PopupCloseBehavior::CloseOnClickOutside).show(|ui| {
                ui.set_width(220.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                if has_countdown {
                    if option_row(ui, "+5 minutes", false).clicked() {
                        sleep_extend = true;
                        ui.close();
                    }
                    divider(ui);
                }
                let choices: &[(&str, Option<super::SleepTimer>, bool)] = &[
                    ("Off", None, is_off),
                    ("15 minutes", Some(super::SleepTimer::At { end_at: now + 15.0 * 60.0, base_vol: None }), false),
                    ("30 minutes", Some(super::SleepTimer::At { end_at: now + 30.0 * 60.0, base_vol: None }), false),
                    ("45 minutes", Some(super::SleepTimer::At { end_at: now + 45.0 * 60.0, base_vol: None }), false),
                    ("60 minutes", Some(super::SleepTimer::At { end_at: now + 60.0 * 60.0, base_vol: None }), false),
                    ("End of this song", Some(super::SleepTimer::EndOfSong), is_eos),
                ];
                for (title, val, selected) in choices {
                    if option_row(ui, title, *selected).clicked() {
                        sleep_pick = Some(*val);
                        ui.close();
                    }
                }
                ui.add_space(4.0);
                divider(ui);
                ui.add_space(6.0);
                let (row, _) = ui.allocate_exact_size(vec2(ui.available_width(), 32.0), Sense::hover());
                let field_r = Rect::from_min_max(pos2(row.left() + 8.0, row.top()), pos2(row.right() - 56.0, row.bottom()));
                ui.painter().rect_filled(field_r, 8.0, theme::glass(0.08));
                let edit = ui.put(
                    field_r.shrink2(vec2(8.0, 3.0)),
                    egui::TextEdit::singleline(&mut app.sleep_custom_input)
                        .hint_text(RichText::new("Custom min").color(theme::text_faint()))
                        .font(theme::regular(13.0))
                        .char_limit(3)
                        .frame(egui::Frame::NONE)
                        .align(egui::Align2::LEFT_CENTER),
                );
                app.sleep_custom_input.retain(|c| c.is_ascii_digit());
                let parsed = app.sleep_custom_input.parse::<u32>().ok().filter(|&m| (1..=720).contains(&m));
                let btn_r = Rect::from_min_max(pos2(row.right() - 48.0, row.top()), pos2(row.right() - 8.0, row.bottom()));
                let set_resp = ui.interact(btn_r, ui.scope_id().with("settings-sleep-set"), if parsed.is_some() { Sense::click() } else { Sense::hover() });
                let set_resp = if parsed.is_some() { set_resp.on_hover_cursor(egui::CursorIcon::PointingHand) } else { set_resp };
                let fill = if parsed.is_some() { app.accent_color() } else { theme::glass(0.08) };
                let fg = if parsed.is_some() { Color32::from_gray(15) } else { theme::text_faint() };
                ui.painter().rect_filled(btn_r, 8.0, fill);
                ui.painter().text(btn_r.center(), Align2::CENTER_CENTER, "Set", theme::semibold(12.5), fg);
                let enter = edit.lost_focus() && ui.input(|i| i.key_pressed(egui::Key::Enter));
                if let Some(m) = parsed.filter(|_| set_resp.clicked() || enter) {
                    sleep_custom = Some(m);
                    app.sleep_custom_input.clear();
                    ui.close();
                }
                ui.add_space(6.0);
            });
        });
        if sleep_extend {
            app.extend_sleep_timer(now, 5);
        } else if let Some(mins) = sleep_custom {
            app.set_custom_sleep_timer(now, mins);
        } else if let Some(pick) = sleep_pick {
            app.set_sleep_timer(pick);
        }
        divider(ui);
        setting_row(ui, "Automix", Some("Slide from one song into the next the way a DJ would: both hold their level for a moment, then swap in one smooth move, instead of a straight fade. The mix picks its own length, in phrases of 8 or 16 bars (16 on long songs), following the beat it hears."), |ui| {
            if toggle(ui, &mut app.automix, "Automix").changed() {
                app.set_crossfade();
            }
        });
        if !app.automix {
            divider(ui);
            setting_row(ui, "Crossfade songs", Some("Blend the end of each song into the start of the next."), |ui| {
                if toggle(ui, &mut app.crossfade, "Crossfade songs").changed() {
                    app.set_crossfade();
                }
            });
            if app.crossfade {
                divider(ui);
                setting_row(ui, "Crossfade length", None, |ui| {
                    if seconds_slider(ui, &mut app.crossfade_secs, 1..=super::CROSSFADE_MAX, "Crossfade length").changed() {
                        app.set_crossfade();
                    }
                });
            }
        }
        divider(ui);
        setting_row(ui, "Skip non-music parts", Some("Jump over talking, skits and sponsor breaks in music videos, as marked by the SponsorBlock community. Album songs don't have any."), |ui| {
            if toggle(ui, &mut app.sponsorblock, "Skip non-music parts").changed() {
                app.request_segments();
            }
        });
        divider(ui);
        setting_row(ui, "Hi-Res audio", Some("Addon servers that serve hi-res copies of songs. When one has the song, its copy plays instead of YouTube's, and its quality shows in the player."), |_| {});
        ui.add_space(12.0);
        hires_sources_editor(app, ui);
        ui.add_space(10.0);
        setting_row(ui, "Prefer Dolby Atmos", Some("Ask the hi-res sources for a Dolby Atmos copy when they offer one. Falls back to the best stereo copy when the stream's codec can't be decoded."), |ui| {
            if toggle(ui, &mut app.prefer_atmos, "Prefer Dolby Atmos").changed() {
                app.backend.set_prefer_atmos(app.prefer_atmos);
            }
        });
        setting_row(ui, "Disable direct source stream", Some("Play YouTube audio immediately and upgrade to hi-res in the background, instead of waiting for the addon to answer first."), |ui| {
            if toggle(ui, &mut app.disable_direct_stream, "Disable direct source stream").changed() {
                app.backend.set_disable_direct_stream(app.disable_direct_stream);
            }
        });
    });
    });
}

/// The hi-res source list: one line per addon, and "+ Add a source" below it that
/// opens a fresh line for the next one. Each settled link is tested against the addon
/// and its verdict shown underneath, the way the old BitChord did.
fn hires_sources_editor(app: &mut App, ui: &mut Ui) {
    let mut edited = false;
    let mut remove = None;
    for i in 0..app.hires_sources.len() {
        let link = app.hires_sources[i].trim().to_owned();
        // Asked once the field is settled: testing on every keystroke would fire a
        // search and a stream at the addon for each character typed.
        let verdict = if link.is_empty() { None } else { app.hires_check(&link).cloned() };
        // Fixed-height row so the × sits at the same height on every line, whatever
        // verdict text appears; the verdict goes below the row, not inside it.
        ui.allocate_ui_with_layout(vec2(ui.available_width(), 42.0), egui::Layout::right_to_left(egui::Align::Center), |ui| {
            if widgets::icon_button(ui, icon::X, 14.0, "Remove source", false).clicked() {
                remove = Some(i);
            }
            ui.add_space(8.0);
            if super::text_field(ui, "", &mut app.hires_sources[i], false, "https://your-addon.example").changed() {
                edited = true;
            }
        });
        let text = match &verdict {
            Some(Ok(summary)) => Some((summary.clone(), theme::text_dim())),
            Some(Err(reason)) => Some((reason.clone(), theme::RED)),
            None if !link.is_empty() => Some(("Testing the link…".to_owned(), theme::text_faint())),
            None => None,
        };
        if let Some((text, colour)) = text {
            ui.add_space(4.0);
            ui.label(egui::RichText::new(text).font(theme::regular(11.5)).color(colour));
        }
        ui.add_space(6.0);
    }
    if let Some(i) = remove {
        app.hires_sources.remove(i);
        edited = true;
    }
    if edited {
        app.hires_sources = super::dedupe_hires(app.hires_sources.iter().map(String::as_str));
        app.backend.set_hires_source(&live_sources(app));
    }
    if app.hires_adding {
        let resp = super::text_field(ui, "", &mut app.hires_draft, false, "https://your-addon.example");
        if app.hires_focus {
            resp.request_focus();
            app.hires_focus = false;
        }
        // Enter commits without needing to click away; clicking elsewhere does too.
        let enter = resp.has_focus() && ui.input(|i| i.key_pressed(egui::Key::Enter));
        if resp.lost_focus() || enter {
            let link = app.hires_draft.trim().to_owned();
            if !link.is_empty() {
                app.hires_sources.push(link);
                app.hires_sources = super::dedupe_hires(app.hires_sources.iter().map(String::as_str));
                app.backend.set_hires_source(&live_sources(app));
                if app.audio_quality != crate::backend::AudioQuality::Lossless {
                    app.audio_quality = crate::backend::AudioQuality::Lossless;
                    app.high_quality = true;
                    app.backend.set_audio_quality(crate::backend::AudioQuality::Lossless);
                }
            }
            app.hires_draft.clear();
            app.hires_adding = false;
        }
        ui.add_space(6.0);
    } else if pill(ui, "+  Add a source", None, false).clicked() {
        app.hires_adding = true;
        app.hires_focus = true;
        app.hires_draft.clear();
    }
}

/// The non-empty links as one newline-separated list, the way the backend reads them.
fn live_sources(app: &App) -> String {
    app.hires_sources.iter().map(|s| s.trim()).filter(|s| !s.is_empty()).collect::<Vec<_>>().join("\n")
}

/// Settings › Downloads.
fn settings_downloads(app: &mut App, ui: &mut Ui) {
    if !app.cache_checked {
        app.cache_checked = true;
        super::backup::refresh_cache_size(
            app.backend.data_dir().to_path_buf(),
            app.cache_bytes.clone(),
            app.audio_cache_usage.clone(),
            ui.ctx().clone(),
        );
    }
    let cached = *app.cache_bytes.lock().unwrap();
    let song_cache = crate::backend::song_cache_label(app.song_cache_mb);
    let summary = match cached {
        Some(bytes) => format!("Song cache {song_cache} · Cache {}", super::backup::format_bytes(bytes)),
        None => format!("Song cache {song_cache} · Offline folder"),
    };
    let keywords = "downloads download folder offline cache audio song cache limit lru disk clear cache storage artwork lyrics metadata 128 mb 10 gb";
    settings_collapsible(ui, "downloads", "Downloads", &summary, keywords, |ui| {
        if settings_group_shown(ui) {
            ui.label(
                RichText::new("Download songs from their menu. They're saved at the best quality your account gets, tagged with their cover art, and play from the file, even offline.")
                    .font(theme::regular(13.0))
                    .color(theme::text_dim()),
            );
            ui.add_space(10.0);
        }
        settings_card(ui, |ui| {
            let folder = crate::downloads::folder().display().to_string();
            setting_row(ui, "Download folder", Some(&folder), |ui| {
                if pill(ui, "Change", None, false).clicked() {
                    crate::downloads::pick_folder(ui.ctx());
                }
                ui.add_space(6.0);
                if pill(ui, "Open", Some(icon::FOLDER_OPEN), false).clicked() {
                    crate::downloads::open_folder();
                }
            });
            divider(ui);
            song_cache_limit_row(app, ui);
            divider(ui);
            let cached = *app.cache_bytes.lock().unwrap();
            let cache_desc = match cached {
                Some(bytes) => format!("{} used by cached artwork, lyrics, and song metadata. Clearing keeps your settings, sign-ins and downloads.", super::backup::format_bytes(bytes)),
                None => "Calculating cache size…".to_owned(),
            };
            let mut clear_clicked = false;
            setting_row(ui, "Cache", Some(&cache_desc), |ui| {
                clear_clicked = pill(ui, "Clear cache", Some(icon::TRASH_2), false).clicked();
            });
            if clear_clicked {
                let freed = super::backup::clear_cache(app.backend.data_dir());
                app.backend.clear_caches();
                ui.ctx().forget_all_images();
                *app.cache_bytes.lock().unwrap() = Some(0);
                *app.audio_cache_usage.lock().unwrap() = Some(Default::default());
                app.toast(format!("Cleared {} of cache", super::backup::format_bytes(freed)));
            }
        });
    });
}

/// Full-width stepped slider for Settings › Downloads › Song cache limit (Off, 128 MB - 10 GB).
fn song_cache_limit_row(app: &mut App, ui: &mut Ui) {
    let search_desc = "Holds up to 128 MB 10 GB of audio song cache limit lru disk storage";
    if !settings_row_shown(ui, "Song cache limit", search_desc) {
        return;
    }
    let choices = crate::backend::SONG_CACHE_CHOICES_MB;
    let max_idx = choices.len().saturating_sub(1).max(1);
    let accent = app.accent_color();
    let w = ui.available_width();

    ui.add_space(14.0);

    // Header: icon badge + "Song cache limit" + dynamic subtitle.
    let (hdr, _) = ui.allocate_exact_size(vec2(w, 40.0), Sense::hover());
    let icon_rect = Rect::from_min_size(pos2(hdr.left(), hdr.center().y - 18.0), vec2(36.0, 36.0));
    ui.painter().rect_filled(icon_rect, 10.0, theme::glass(0.08));
    ui.painter().rect_stroke(icon_rect, 10.0, egui::Stroke::new(1.0, theme::glass(0.08)), egui::StrokeKind::Inside);
    // Crisp minimalist storage drive outline icon in the accent color.
    let c = icon_rect.center();
    let drive_stroke = egui::Stroke::new(1.5, accent);
    let bay = Rect::from_min_max(pos2(c.x - 8.0, c.y + 0.5), pos2(c.x + 8.0, c.y + 7.0));
    ui.painter().rect_stroke(bay, 2.0, drive_stroke, egui::StrokeKind::Middle);
    let top_l = pos2(c.x - 5.2, c.y - 6.2);
    let top_r = pos2(c.x + 5.2, c.y - 6.2);
    ui.painter().line_segment([pos2(bay.left() + 0.5, bay.top()), top_l], drive_stroke);
    ui.painter().line_segment([top_l, top_r], drive_stroke);
    ui.painter().line_segment([top_r, pos2(bay.right() - 0.5, bay.top())], drive_stroke);
    ui.painter().circle_filled(pos2(c.x - 4.0, c.y + 3.8), 1.0, accent);
    ui.painter().circle_filled(pos2(c.x - 0.8, c.y + 3.8), 1.0, accent);

    let usage = *app.audio_cache_usage.lock().unwrap();
    let has_audio_cache = usage.is_some_and(|u| u.bytes > 0 || u.songs > 0);
    let mut clear_audio_clicked = false;
    let right_reserve = if has_audio_cache { 118.0 } else { 0.0 };

    let text_x = icon_rect.right() + 14.0;
    let text_w = (hdr.right() - text_x - right_reserve).max(120.0);
    let cur_label = crate::backend::song_cache_label(app.song_cache_mb);
    let sub = if app.song_cache_mb == 0 {
        "Off · Songs stream without disk caching".to_owned()
    } else {
        format!("Holds up to {cur_label} of audio")
    };
    let title_g = widgets::galley(ui, "Song cache limit", theme::semibold(14.5), theme::text(), text_w);
    let sub_g = widgets::galley(ui, &sub, theme::regular(12.5), theme::text_dim(), text_w);
    let text_h = title_g.size().y + sub_g.size().y + 3.0;
    let text_top = hdr.center().y - text_h / 2.0;
    let title_h = title_g.size().y;
    ui.painter().galley(pos2(text_x, text_top), title_g, theme::text());
    ui.painter().galley(pos2(text_x, text_top + title_h + 3.0), sub_g, theme::text_dim());

    if has_audio_cache {
        let ctl = Rect::from_min_max(pos2(hdr.right() - right_reserve, hdr.top()), hdr.max);
        let mut cui = ui.new_child(egui::UiBuilder::new().max_rect(ctl).layout(egui::Layout::right_to_left(egui::Align::Center)));
        clear_audio_clicked = pill(&mut cui, "Clear audio", Some(icon::TRASH_2), false).clicked();
    }

    ui.add_space(10.0);

    // Full-width stepped slider with rounded pill track and vertical bar thumb.
    let (rect, mut resp) = ui.allocate_exact_size(vec2(w, 30.0), Sense::click_and_drag());
    let track_left = rect.left() + 3.0;
    let track_right = (rect.right() - 3.0).max(track_left + 1.0);
    let mut idx = crate::backend::song_cache_step_index(app.song_cache_mb);
    if let Some(p) = resp.interact_pointer_pos()
        && (resp.dragged() || resp.clicked())
    {
        let t = ((p.x - track_left) / (track_right - track_left)).clamp(0.0, 1.0);
        idx = (t * max_idx as f32).round() as usize;
        let picked = choices[idx];
        if picked != app.song_cache_mb {
            app.song_cache_mb = picked;
            resp.mark_changed();
        }
    }
    let committed = resp.drag_stopped() || resp.clicked();
    let cur_mb = choices[idx];
    resp.widget_info(|| egui::WidgetInfo::slider(ui.is_enabled(), cur_mb as f64, "Song cache limit"));
    let resp = resp.on_hover_cursor(egui::CursorIcon::PointingHand);

    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered() || resp.dragged(), 0.12);
    let t = idx as f32 / max_idx as f32;
    let thumb_x = egui::lerp(track_left..=track_right, t);
    let bar_h = 14.0;
    let bar_top = rect.center().y - bar_h / 2.0;
    let bar_bot = bar_top + bar_h;
    let gap = 6.0;
    let fg = theme::text();

    // Active filled pill (left of thumb).
    let active_right = thumb_x - gap;
    if active_right > track_left + 4.0 {
        let active_rect = Rect::from_min_max(pos2(track_left, bar_top), pos2(active_right, bar_bot));
        ui.painter().rect_filled(active_rect, egui::CornerRadius { nw: 7, sw: 7, ne: 3, se: 3 }, fg);
    }

    // Inactive track pill (right of thumb) + subtle discrete stop dots.
    let inactive_left = thumb_x + gap;
    if track_right > inactive_left + 4.0 {
        let inactive_rect = Rect::from_min_max(pos2(inactive_left, bar_top), pos2(track_right, bar_bot));
        ui.painter().rect_filled(inactive_rect, egui::CornerRadius { nw: 3, sw: 3, ne: 7, se: 7 }, theme::glass(0.14 + 0.04 * h));
        for i in (idx + 1)..choices.len() {
            let sx = egui::lerp(track_left..=track_right, i as f32 / max_idx as f32);
            if sx > inactive_left + 5.0 && sx < track_right - 5.0 {
                ui.painter().circle_filled(pos2(sx, rect.center().y), 1.5, theme::glass(0.32));
            }
        }
    }

    // Vertical pill thumb bar.
    let thumb_w = 4.0 + 0.6 * h;
    let thumb_h = 26.0 + 2.0 * h;
    let thumb_rect = Rect::from_center_size(pos2(thumb_x, rect.center().y), vec2(thumb_w, thumb_h));
    ui.painter().rect_filled(thumb_rect, thumb_w / 2.0, fg);

    ui.add_space(4.0);

    // Value caption directly below the left edge of the slider, with live audio cache usage on the right.
    let (cap, _) = ui.allocate_exact_size(vec2(w, 18.0), Sense::hover());
    let val_label = crate::backend::song_cache_label(app.song_cache_mb);
    ui.painter().text(pos2(cap.left() + 2.0, cap.center().y), Align2::LEFT_CENTER, &val_label, theme::regular(12.5), theme::text_dim());
    if let Some(u) = usage {
        let usage_text = if u.songs > 0 {
            format!("{} used · {} {}", super::backup::format_bytes(u.bytes), u.songs, if u.songs == 1 { "song" } else { "songs" })
        } else if app.song_cache_mb > 0 {
            "0 KB used · 0 songs".to_owned()
        } else {
            String::new()
        };
        if !usage_text.is_empty() {
            ui.painter().text(pos2(cap.right() - 2.0, cap.center().y), Align2::RIGHT_CENTER, &usage_text, theme::regular(12.0), theme::text_dim());
        }
    }

    ui.add_space(10.0);

    if clear_audio_clicked {
        let freed = super::backup::clear_audio_cache(app.backend.data_dir());
        *app.audio_cache_usage.lock().unwrap() = Some(Default::default());
        app.cache_checked = false;
        app.toast(format!("Cleared {} of audio cache", super::backup::format_bytes(freed)));
    }
    if committed {
        app.backend.set_song_cache_mb(app.song_cache_mb);
        app.cache_checked = false;
        app.toast(format!("Song cache limit: {val_label}"));
    }
}

/// Settings › Lyrics: the better-lyrics extension's options.
fn settings_lyrics(app: &mut App, ui: &mut Ui) {
    let lang = super::lyric_prefs::LANGUAGES
        .iter()
        .find(|(c, _)| *c == app.lyric_prefs.target)
        .map_or(app.lyric_prefs.target.as_str(), |(_, n)| n);
    let trans = if app.show_trans { format!("Translate {lang}") } else { "Translation Off".to_owned() };
    let summary = format!("{} · {trans} · Romanization {}", app.lyric_accent.label(), if app.show_roman { "On" } else { "Off" });
    let keywords = "lyrics smart recommended auto select romanization translation translate into language lyric accent glow neon text size timing offset word-synced line-synced trim sources providers";
    settings_collapsible(ui, "lyrics", "Lyrics", &summary, keywords, |ui| {
    settings_card(ui, |ui| {
        setting_row(
            ui,
            "Smart recommended source",
            Some("Automatically pick the best-matching lyrics source for each song using sync quality, duration fit, and cross-source consensus (avoids wrong-song matches). Manual picks per song still take priority."),
            |ui| {
                toggle(ui, &mut app.lyric_prefs.smart_select, "Smart recommended source");
            },
        );
        divider(ui);
        setting_row(ui, "Romanization", Some("Japanese, Korean, Chinese, Cyrillic and other scripts in Latin letters. Timed with the lyrics when the source has it."), |ui| {
            toggle(ui, &mut app.show_roman, "Romanization");
        });
        divider(ui);
        setting_row(ui, "Translation", Some("Translated by Unison, or Google when it can't. Lyrics that ship their own translation use it."), |ui| {
            toggle(ui, &mut app.show_trans, "Translation");
        });
        divider(ui);
        setting_row(ui, "Translate into", None, |ui| {
            let current = super::lyric_prefs::LANGUAGES.iter().find(|(c, _)| *c == app.lyric_prefs.target).map_or(app.lyric_prefs.target.as_str(), |(_, n)| n);
            let btn = dropdown_button(ui, current, 200.0, "Translate into");
            let just_opened = btn.clicked();
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(200.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                egui::ScrollArea::vertical().max_height(320.0).show(ui, |ui| {
                    ui.add_space(4.0);
                    for (code, name) in super::lyric_prefs::LANGUAGES {
                        let on = app.lyric_prefs.target == *code;
                        let row = option_row(ui, name, on);
                        if on && just_opened {
                            row.scroll_to_me(Some(egui::Align::Center));
                        }
                        if row.clicked() {
                            app.lyric_prefs.target = (*code).to_owned();
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            });
        });
        divider(ui);
        let current_lyric_accent = app.lyric_accent;
        let mut lyric_accent_pick: Option<theme::LyricAccent> = None;
        setting_row(ui, "Lyric accent", Some("Active synced lyric highlight and neon glow across every theme (including reCover)."), |ui| {
            let btn = dropdown_button(ui, current_lyric_accent.label(), 200.0, "Lyric accent");
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(200.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                for mode in theme::LyricAccent::ALL {
                    if option_row(ui, mode.label(), mode == current_lyric_accent).clicked() {
                        lyric_accent_pick = Some(mode);
                        ui.close();
                    }
                }
                ui.add_space(4.0);
            });
        });
        if let Some(mode) = lyric_accent_pick {
            app.lyric_accent = mode;
        }
        divider(ui);
        setting_row(ui, "Text size", Some("Make the lyrics larger or smaller. Works on top of the theme's own size."), |ui| {
            let (min, max, step) = super::lyric_prefs::TEXT_SCALE;
            let v = &mut app.lyric_prefs.text_scale;
            if ui.add_enabled(*v < max - 0.01, egui::Button::new("+").min_size(vec2(28.0, 26.0))).on_hover_text("Larger").clicked() {
                *v = ((*v + step) * 10.0).round() / 10.0;
            }
            ui.label(egui::RichText::new(format!("{:.0}%", *v * 100.0)).font(theme::semibold(13.0)));
            if ui.add_enabled(*v > min + 0.01, egui::Button::new("−").min_size(vec2(28.0, 26.0))).on_hover_text("Smaller").clicked() {
                *v = ((*v - step) * 10.0).round() / 10.0;
            }
        });
        divider(ui);
        // Offsets: seconds taken off the lyrics clock, as the extension's dock sets them.
        for (title, desc, which) in [
            ("Timing offset", "Shift all lyrics later (+) or earlier (−).", 0),
            ("Word-synced trim", "Extra shift for syllable and word-synced lyrics.", 1),
            ("Line-synced trim", "Extra shift for line-synced lyrics.", 2),
        ] {
            setting_row(ui, title, Some(desc), |ui| {
                let v = match which {
                    0 => &mut app.lyric_prefs.global_offset,
                    1 => &mut app.lyric_prefs.word_trim,
                    _ => &mut app.lyric_prefs.line_trim,
                };
                if ui.add(egui::Button::new("+").min_size(vec2(28.0, 26.0))).on_hover_text("Later").clicked() {
                    *v = ((*v + 0.1) * 10.0).round() / 10.0;
                }
                ui.label(egui::RichText::new(format!("{:+.1} s", *v).replace("+0.0", "0.0")).font(theme::semibold(13.0)));
                if ui.add(egui::Button::new("−").min_size(vec2(28.0, 26.0))).on_hover_text("Earlier").clicked() {
                    *v = ((*v - 0.1) * 10.0).round() / 10.0;
                }
            });
            divider(ui);
        }
        // Source order: collapsed into 1 row by default so Settings stays short and clean.
        let n = app.lyric_prefs.order.len();
        let enabled_count = app.lyric_prefs.order.iter().filter(|(_, on)| *on).count();
        let open_id = egui::Id::new("settings-lyrics-sources-open");
        let mut sources_open = ui.ctx().data(|d| d.get_temp::<bool>(open_id).unwrap_or(false));
        let desc = format!("{enabled_count} of {n} sources enabled. Open to toggle providers or adjust priority order.");
        setting_row(ui, "Lyrics sources", Some(&desc), |ui| {
            let label = if sources_open { "Hide sources" } else { "Manage sources" };
            let glyph = if sources_open { icon::CHEVRON_UP } else { icon::CHEVRON_DOWN };
            if pill(ui, label, Some(glyph), false).clicked() {
                sources_open = !sources_open;
                ui.ctx().data_mut(|d| d.insert_temp(open_id, sources_open));
            }
        });
        if sources_open {
            ui.add_space(4.0);
            let mut swap: Option<(usize, usize)> = None;
            for i in 0..n {
                let (p, on) = app.lyric_prefs.order[i];
                let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width(), 34.0), Sense::hover());
                let mut row = ui.new_child(egui::UiBuilder::new().max_rect(rect).layout(egui::Layout::left_to_right(egui::Align::Center)));
                let mut enabled = on;
                if toggle(&mut row, &mut enabled, p.name()).changed() {
                    app.lyric_prefs.order[i].1 = enabled;
                }
                row.add_space(10.0);
                let kind = match p.sync() {
                    crate::lyrics::SyncKind::Syllable => "syllable",
                    crate::lyrics::SyncKind::Word => "word",
                    crate::lyrics::SyncKind::Line => "line",
                    crate::lyrics::SyncKind::Unsynced => "plain",
                };
                row.label(egui::RichText::new(p.name()).font(theme::semibold(13.5)).color(if on { theme::text() } else { theme::text_dim() }));
                row.label(egui::RichText::new(kind).font(theme::regular(12.0)).color(theme::text_dim()));
                row.with_layout(egui::Layout::right_to_left(egui::Align::Center), |ui| {
                    if ui.add_enabled(i + 1 < n, egui::Button::new("↓").min_size(vec2(28.0, 24.0))).on_hover_text("Lower").clicked() {
                        swap = Some((i, i + 1));
                    }
                    if ui.add_enabled(i > 0, egui::Button::new("↑").min_size(vec2(28.0, 24.0))).on_hover_text("Higher").clicked() {
                        swap = Some((i, i - 1));
                    }
                });
            }
            if let Some((a, b)) = swap {
                app.lyric_prefs.order.swap(a, b);
            }
            ui.add_space(6.0);
        }
    });
    });
}

/// Settings › Appearance (includes Artist signature service).
fn settings_appearance(app: &mut App, ui: &mut Ui) {
    let preset_name = crate::preset::get(&app.theme_id).name.clone();
    let accent_label = theme::ACCENT_CHOICES
        .iter()
        .find(|(k, _)| *k == app.accent_mode)
        .map_or("Song color", |(_, l)| *l);
    let summary = if app.np_stage == theme::NowPlayingStage::Theme {
        format!("{preset_name} · {accent_label}")
    } else {
        format!("{preset_name} · {} · {accent_label}", app.np_stage.short_label())
    };
    let keywords = "appearance theme solace glass midnight apple music stage now playing recover burn vinyl spinning record hero modern player youtube tv eblp even better lyrics plus focus opacity karaoke accent color pure white animated background pulse music mini player transparency frosted glass acrylic solid hover mini lyrics lines position alignment height animated artwork font hidden playlists stats for nerds artist pages signature service";
    settings_collapsible(ui, "appearance", "Appearance", &summary, keywords, |ui| {
    settings_card(ui, |ui| {
        let current_preset = crate::preset::get(&app.theme_id);
        let mut theme_pick: Option<String> = None;
        setting_row(ui, "Theme", Some(current_preset.blurb.as_str()), |ui| {
            let btn = dropdown_button(ui, current_preset.name.as_str(), 200.0, "Theme");
            let just_opened = btn.clicked();
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(220.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                egui::ScrollArea::vertical().max_height(340.0).show(ui, |ui| {
                    ui.add_space(4.0);
                    for preset in crate::preset::all() {
                        if theme::is_hidden_app_theme(&preset.id) && preset.id != app.theme_id {
                            continue;
                        }
                        let on = preset.id == app.theme_id;
                        let r = option_row(ui, &preset.name, on).on_hover_text(&preset.blurb);
                        if on && just_opened {
                            r.scroll_to_me(Some(egui::Align::Center));
                        }
                        if r.clicked() {
                            theme_pick = Some(preset.id.clone());
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            });
        });
        if let Some(id) = theme_pick {
            app.theme_id = id;
            app.chrome_applied = None;
        }
        divider(ui);
        let current_stage = app.np_stage;
        let mut stage_pick: Option<theme::NowPlayingStage> = None;
        setting_row(ui, "Now Playing stage", Some(current_stage.blurb()), |ui| {
            let btn = dropdown_button(ui, current_stage.label(), 200.0, "Now Playing stage");
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(220.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                for stage in theme::NowPlayingStage::ALL {
                    if option_row(ui, stage.label(), stage == current_stage).on_hover_text(stage.blurb()).clicked() {
                        stage_pick = Some(stage);
                        ui.close();
                    }
                }
                ui.add_space(4.0);
            });
        });
        if let Some(stage) = stage_pick {
            app.np_stage = stage;
        }
        divider(ui);
        let current_accent = theme::ACCENT_CHOICES
            .iter()
            .find(|(k, _)| *k == app.accent_mode)
            .map_or("Song color", |(_, l)| *l);
        let swatch_for = |key: &str| -> Color32 {
            match key {
                "song" => app.accent,
                "system" => theme::system_accent().unwrap_or(app.accent),
                "theme" | "" => app.look().accent(app.accent),
                hex => crate::preset::hex(hex).unwrap_or(app.accent),
            }
        };
        let active_swatch = app.accent_color();
        let mut accent_pick: Option<String> = None;
        setting_row(ui, "Accent color", Some("Choose your accent independently from your theme: follow the playing song's cover art, the theme's default, system accent, or a calm static colour."), |ui| {
            let btn = accent_dropdown_button(ui, current_accent, active_swatch, 200.0, "Accent color");
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(210.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                for (key, label) in theme::ACCENT_CHOICES {
                    let on = app.accent_mode == *key || (app.accent_mode.is_empty() && *key == "song");
                    if accent_option_row(ui, label, swatch_for(key), on).clicked() {
                        accent_pick = Some((*key).to_owned());
                        ui.close();
                    }
                }
                ui.add_space(4.0);
            });
        });
        if let Some(mode) = accent_pick {
            app.accent_mode = mode;
        }
        divider(ui);
        setting_row(ui, "Animated background", Some("The album art slowly drifts behind everything."), |ui| {
            toggle(ui, &mut app.anim_bg, "Animated background");
        });
        divider(ui);
        setting_row(ui, "Pulse with the music", Some("The background swells with the beat."), |ui| {
            toggle(ui, &mut app.reactive_bg, "Pulse with the music");
        });
        divider(ui);
        let cur_glass = app.mini.glass;
        let mut pick_glass: Option<super::mini::MiniGlass> = None;
        setting_row(
            ui,
            "Mini player transparency",
            Some("Choose Window Opacity (lightweight translucent strip) or Frosted Glass (Windows 11 DWM Acrylic blur with crisp text and cover). Full window always stays 100% solid."),
            |ui| {
                let btn = dropdown_button(ui, cur_glass.label(), 200.0, "Mini player transparency");
                egui::Popup::menu(&btn).show(|ui| {
                    ui.set_width(200.0);
                    ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                    ui.add_space(4.0);
                    for mode in super::mini::MiniGlass::ALL {
                        if option_row(ui, mode.label(), mode == cur_glass).clicked() {
                            pick_glass = Some(mode);
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            },
        );
        if let Some(mode) = pick_glass {
            app.mini.glass = mode;
        }
        if app.mini.glass != super::mini::MiniGlass::Off {
            divider(ui);
            setting_row(ui, "Mini player opacity", Some("Base transparency level when the mini player is idle (30% - 100%)."), |ui| {
                let v = &mut app.mini.opacity;
                if ui.add_enabled(*v < super::mini::OPACITY_MAX - 0.01, egui::Button::new("+").min_size(vec2(28.0, 26.0))).clicked() {
                    *v = ((*v + 0.05) * 20.0).round() / 20.0;
                }
                ui.label(egui::RichText::new(format!("{:.0}%", *v * 100.0)).font(theme::semibold(13.0)));
                if ui.add_enabled(*v > super::mini::OPACITY_MIN + 0.01, egui::Button::new("−").min_size(vec2(28.0, 26.0))).clicked() {
                    *v = ((*v - 0.05) * 20.0).round() / 20.0;
                }
            });
            divider(ui);
            setting_row(ui, "Mini player solid on hover", Some("Automatically brighten the mini player to 100% when your cursor moves over it."), |ui| {
                toggle(ui, &mut app.mini.solid_on_hover, "Mini player solid on hover");
            });
        }
        divider(ui);
        let cur_lines = app.mini.lyric_lines;
        let mut pick_lines: Option<u8> = None;
        setting_row(
            ui,
            "Mini player lyrics layout",
            Some("Adjust how many lyric lines show in the mini player. You can also drag its top/bottom edge to resize height, Ctrl+Scroll for font size, or right-click for quick controls."),
            |ui| {
                let lbl = match cur_lines {
                    2 => "2 lines (active + next)",
                    3 => "3 lines (prev / active / next)",
                    _ => "1 line (active only)",
                };
                let btn = dropdown_button(ui, lbl, 210.0, "Mini player lyrics layout");
                egui::Popup::menu(&btn).show(|ui| {
                    ui.set_width(210.0);
                    ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                    ui.add_space(4.0);
                    for (n, name) in [(1u8, "1 line (active only)"), (2, "2 lines (active + next)"), (3, "3 lines (prev / active / next)")] {
                        if option_row(ui, name, n == cur_lines).clicked() {
                            pick_lines = Some(n);
                            ui.close();
                        }
                    }
                    ui.add_space(4.0);
                });
            },
        );
        if let Some(n) = pick_lines {
            app.mini.lyric_lines = n;
        }
        divider(ui);
        let cur_pos = app.mini.lyric_pos;
        let mut pick_pos: Option<super::mini::MiniLyricPos> = None;
        setting_row(ui, "Mini lyrics position", Some("Place the mini player lyric band above or below the controls strip."), |ui| {
            let btn = dropdown_button(ui, cur_pos.label(), 160.0, "Mini lyrics position");
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(160.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                for pos in [super::mini::MiniLyricPos::Top, super::mini::MiniLyricPos::Bottom] {
                    if option_row(ui, pos.label(), pos == cur_pos).clicked() {
                        pick_pos = Some(pos);
                        ui.close();
                    }
                }
                ui.add_space(4.0);
            });
        });
        if let Some(pos) = pick_pos {
            app.mini.lyric_pos = pos;
        }
        divider(ui);
        let cur_align = app.mini.lyric_align;
        let mut pick_align: Option<super::mini::MiniLyricAlign> = None;
        setting_row(ui, "Mini lyrics alignment", Some("Center or left-align lyrics inside the mini player band."), |ui| {
            let btn = dropdown_button(ui, cur_align.label(), 160.0, "Mini lyrics alignment");
            egui::Popup::menu(&btn).show(|ui| {
                ui.set_width(160.0);
                ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
                ui.add_space(4.0);
                for a in [super::mini::MiniLyricAlign::Center, super::mini::MiniLyricAlign::Left] {
                    if option_row(ui, a.label(), a == cur_align).clicked() {
                        pick_align = Some(a);
                        ui.close();
                    }
                }
                ui.add_space(4.0);
            });
        });
        if let Some(a) = pick_align {
            app.mini.lyric_align = a;
        }
        divider(ui);
        setting_row(ui, "Mini lyrics text size", Some("Independent lyric font scale for the mini player (70% - 150%)."), |ui| {
            let v = &mut app.mini.lyric_scale;
            if ui.add_enabled(*v < super::mini::LYR_SCALE_MAX - 0.01, egui::Button::new("+").min_size(vec2(28.0, 26.0))).clicked() {
                *v = ((*v + 0.1) * 10.0).round() / 10.0;
            }
            ui.label(egui::RichText::new(format!("{:.0}%", *v * 100.0)).font(theme::semibold(13.0)));
            if ui.add_enabled(*v > super::mini::LYR_SCALE_MIN + 0.01, egui::Button::new("−").min_size(vec2(28.0, 26.0))).clicked() {
                *v = ((*v - 0.1) * 10.0).round() / 10.0;
            }
        });
        divider(ui);
        let mut new_band_h: Option<f32> = None;
        setting_row(ui, "Mini lyrics height", Some("Band height in points when mini player lyrics are open (68 - 220 pt)."), |ui| {
            let h = app.mini.lyric_height;
            if ui.add_enabled(h < super::mini::LYR_MAX_H - 1.0, egui::Button::new("+").min_size(vec2(28.0, 26.0))).clicked() {
                new_band_h = Some((h + 16.0).min(super::mini::LYR_MAX_H));
            }
            ui.label(egui::RichText::new(format!("{:.0} px", h)).font(theme::semibold(13.0)));
            if ui.add_enabled(h > super::mini::LYR_MIN_H + 1.0, egui::Button::new("−").min_size(vec2(28.0, 26.0))).clicked() {
                new_band_h = Some((h - 16.0).max(super::mini::LYR_MIN_H));
            }
        });
        if let Some(h) = new_band_h {
            app.mini.set_lyric_height(ui.ctx(), h);
        }
        divider(ui);
        setting_row(ui, "Animated artwork", Some("Apple's moving album covers in Now Playing, the player and the tiles you hover. Costs memory while a song plays, and gives it back when the song ends."), |ui| {
            if toggle(ui, &mut app.animated_artwork, "Animated artwork").changed() && !app.animated_artwork {
                app.deload_motion();
            }
        });
        divider(ui);
        setting_row(ui, "Font", Some("For the whole app and the lyrics. Any font installed on this PC works, e.g. one made for your language."), |ui| {
            if let Some(name) = font_picker(ui) {
                theme::set_font_choice(&name);
                app.chrome_applied = None;
            }
        });
        divider(ui);
        let hidden = app.hidden_playlists.len();
        let desc = match hidden {
            0 => "Nothing hidden. Right-click a playlist in the sidebar to hide it from there.".to_owned(),
            1 => "1 playlist is hidden from the sidebar. Right-click a playlist there to hide or show it.".to_owned(),
            n => format!("{} playlists are hidden from the sidebar. Right-click a playlist there to hide or show it.", thousands(n as u64)),
        };
        setting_row(ui, "Hidden playlists", Some(&desc), |ui| {
            if hidden > 0 && pill(ui, "Show all", None, false).clicked() {
                app.hidden_playlists.clear();
            }
        });
        divider(ui);
        setting_row(ui, "Stats for nerds", Some("Show the codec, sample rate and bitrate of what's playing at the foot of the cover in Now Playing, whatever the source."), |ui| {
            toggle(ui, &mut app.show_nerd_stats, "Stats for nerds");
        });
        divider(ui);
        setting_row(ui, "Artist signature service", Some("A link to your own signature API. Artists get their handwritten signature above their name on artist pages."), |_| {});
        if settings_row_shown(ui, "Artist signature service", "signature API link") {
            ui.add_space(8.0);
            if super::text_field(ui, "Link", &mut app.signature_api, false, "https://your-signature-service.example").changed() {
                app.signature_reset();
            }
            ui.add_space(10.0);
        }
    });
    });
}

/// Settings › Window & Performance.
fn settings_window(app: &mut App, ui: &mut Ui) {
    let summary = format!(
        "Low-spec {} · Close to tray {}",
        if app.low_spec { "On" } else { "Off" },
        if app.close_to_tray { "On" } else { "Off" }
    );
    let keywords = "window performance low-spec minimum delay close to tray launch startup minimized settings backup export import collapse sidebar renderer wgpu opengl restart";
    settings_collapsible(ui, "window", "Window & Performance", &summary, keywords, |ui| {
    settings_card(ui, |ui| {
        setting_row(ui, "Close to tray", Some("Clicking × hides the window and keeps the music playing. Click the tray icon to bring it back, or right-click it to quit."), |ui| {
            toggle(ui, &mut app.close_to_tray, "Close to tray");
        });
        #[cfg(windows)]
        {
            divider(ui);
            let mut sync_startup = false;
            setting_row(ui, "Launch on Windows startup", Some("Start Solace automatically when you sign in to Windows (per-user, no administrator rights needed)."), |ui| {
                if toggle(ui, &mut app.startup_enabled, "Launch on Windows startup").changed() {
                    sync_startup = true;
                }
            });
            if app.startup_enabled {
                divider(ui);
                setting_row(ui, "Start minimized to tray", Some("Keep Solace quietly in the system tray when launched at Windows startup."), |ui| {
                    if toggle(ui, &mut app.startup_minimized, "Start minimized to tray").changed() {
                        sync_startup = true;
                    }
                });
            }
            if sync_startup {
                if let Err(e) = crate::startup::set(app.startup_enabled, app.startup_minimized) {
                    app.toast(format!("Startup setting failed: {e}"));
                    let (en, min) = crate::startup::read_state();
                    app.startup_enabled = en;
                    app.startup_minimized = min;
                }
            }
        }
        divider(ui);
        setting_row(ui, "Settings backup", Some("Export or import your Solace preferences, theme, accent, shortcuts, and hi-res sources as a JSON file. Sign-in cookies are never exported."), |ui| {
            if pill(ui, "Import", None, false).clicked() {
                app.import_settings_dialog(ui.ctx());
            }
            ui.add_space(6.0);
            if pill(ui, "Export", None, false).clicked() {
                app.export_settings_dialog(ui.ctx());
            }
        });
        divider(ui);
        setting_row(ui, "Low-spec / Minimum delay", Some("Snappy near-instant transitions, direct wheel scrolling, static backdrop, lighter lyrics rendering, and lower RAM/VRAM usage for older laptops."), |ui| {
            if toggle(ui, &mut app.low_spec, "Low-spec / Minimum delay").changed() {
                theme::set_low_spec(app.low_spec);
                app.chrome_applied = None;
                if app.low_spec {
                    app.deload_motion();
                }
            }
        });
        divider(ui);
        setting_row(ui, "Collapse sidebar", Some("Show only icons in the sidebar, for narrow windows. The menu button at its top does the same."), |ui| {
            toggle(ui, &mut app.sidebar_collapsed, "Collapse sidebar");
        });
        divider(ui);
        let api = crate::renderer::api_name();
        let title = format!("Draw with {api}");
        let desc = format!(
            "Use {api} (wgpu) instead of OpenGL. It isn't faster for this app and takes about three times the memory; try it if OpenGL draws wrong on this PC. If {api} won't start, the app goes back to OpenGL."
        );
        setting_row(ui, &title, Some(&desc), |ui| {
            if toggle(ui, &mut app.wgpu_renderer, &title).changed() {
                use crate::renderer::Renderer;
                let r = if app.wgpu_renderer { Renderer::Wgpu } else { Renderer::OpenGl };
                if let Err(e) = crate::renderer::save(app.backend.data_dir(), r) {
                    log::warn!("renderer: couldn't save the setting: {e}");
                }
            }
        });
        if app.wgpu_renderer != (crate::renderer::active() == crate::renderer::Renderer::Wgpu) {
            divider(ui);
            let mut restart = false;
            setting_row(ui, "Restart to apply", Some("The app draws with the new renderer from the next start."), |ui| {
                restart = pill(ui, "Restart now", None, true).clicked();
            });
            if restart {
                app.restart(ui.ctx());
            }
        }
    });
    });
}

/// Settings › Network.
fn settings_network(app: &mut App, ui: &mut Ui) {
    let summary = app.proxy_mode.label().to_owned();
    let keywords = "network proxy http socks5 address system proxy test connection";
    settings_collapsible(ui, "network", "Network", &summary, keywords, |ui| {
        settings_card(ui, |ui| network(app, ui));
    });
}

/// A one-line text field in a settings row's control slot.
pub(super) fn settings_field(ui: &mut Ui, text: &mut String, hint: &str, limit: usize) {
    let (rect, _) = ui.allocate_exact_size(vec2(200.0, 36.0), Sense::hover());
    ui.painter().rect_filled(rect, 10.0, theme::glass(0.08));
    let inner = rect.shrink2(vec2(12.0, 4.0));
    ui.put(
        inner,
        egui::TextEdit::singleline(text)
            .hint_text(egui::RichText::new(hint).color(theme::text_faint()))
            .font(theme::regular(14.0))
            .char_limit(limit)
            .frame(egui::Frame::NONE)
            .align(egui::Align2::LEFT_CENTER)
            .desired_width(inner.width()),
    );
}

/// Settings › Keyboard shortcuts. The bindings the app answers to, and the way to change
/// them: click a row and press a key. `⌘` is the Mac's command key and `Ctrl` everyone
/// else's, so the same row means the right thing on each machine.
fn settings_shortcuts(app: &mut App, ui: &mut Ui) {
    let keywords = "keyboard shortcuts hotkeys play pause next previous search mini player shuffle sidebar fullscreen volume mute like";
    let expanded = settings_collapsible(ui, "shortcuts", "Keyboard shortcuts", "Click any shortcut to rebind keys", keywords, |ui| {
    let armed = app.keys_edit;
    // The recorder listens only while a row waits for a key.
    let typed = if armed.is_some() { super::keys::typed(ui.ctx()) } else { super::keys::Typed::Nothing };
    settings_card(ui, |ui| {
        for (i, info) in super::keys::INFOS.iter().enumerate() {
            let caps = app.keys.get(info.cmd).caps();
            if !settings_row_shown(ui, info.label, &caps.join(" ")) {
                continue;
            }
            if i > 0 {
                divider(ui);
            }
            let waiting = armed == Some(info.cmd);
            let (rect, resp) = ui.allocate_exact_size(vec2(ui.available_width(), 44.0), Sense::click());
            let resp = named(resp, info.label)
                .on_hover_cursor(egui::CursorIcon::PointingHand)
                .on_hover_text(if app.keys.is_default(info.cmd) { "Click it, then press the keys" } else { "Click it, then press the keys · right-click for the default" });
            ui.painter().text(pos2(rect.left(), rect.center().y), Align2::LEFT_CENTER, info.label, theme::regular(14.0), theme::text());
            if waiting {
                let accent = app.accent_color();
                ui.painter().rect_stroke(rect.shrink(2.0), 8.0, egui::Stroke::new(1.5, accent), egui::StrokeKind::Inside);
                ui.painter().text(pos2(rect.right(), rect.center().y), Align2::RIGHT_CENTER, "Press a key…", theme::regular(13.5), accent);
            } else {
                let mut x = rect.right();
                for (j, k) in caps.iter().enumerate().rev() {
                    x = keycap(ui, pos2(x, rect.center().y), k) - 6.0;
                    if j > 0 {
                        let plus = ui.painter().text(pos2(x, rect.center().y), Align2::RIGHT_CENTER, "+", theme::regular(13.0), theme::text_dim());
                        x = plus.left() - 6.0;
                    }
                }
            }
            if resp.clicked() {
                app.keys_edit = if waiting { None } else { Some(info.cmd) };
                if !waiting {
                    // The keys are for the row now, not for a text box that still has them.
                    if let Some(id) = ui.ctx().memory(|m| m.focused()) {
                        ui.ctx().memory_mut(|m| m.surrender_focus(id));
                    }
                }
            }
            if resp.secondary_clicked() && !app.keys.is_default(info.cmd) {
                app.keys.reset(info.cmd);
            }
        }
    });
    let Some(cmd) = armed else { return };
    match typed {
        super::keys::Typed::Nothing => {}
        super::keys::Typed::Cancel => app.keys_edit = None,
        super::keys::Typed::Combo(combo) => {
            match app.keys.clash(cmd, combo) {
                Some(other) => app.toast(format!("{} already has those keys", other.info().label)),
                None => {
                    app.toast(format!("{} now uses {}", cmd.info().label, combo.caps().join(" + ")));
                    app.keys.set(cmd, combo);
                }
            }
            app.keys_edit = None;
        }
    }
    });
    if !expanded && app.keys_edit.is_some() {
        app.keys_edit = None;
    }
}

/// Settings › About: version, manual update check, and release notes.
fn settings_about(app: &mut App, ui: &mut Ui) {
    use crate::update::State;
    let current = crate::update::current_version();
    let state = app.updater.as_ref().map_or(State::Idle, |u| u.state());
    let summary = match &state {
        State::Ready { version, .. } => format!("Solace v{current} · Update v{version} ready"),
        State::Downloading { version, percent } => format!("Solace v{current} · Downloading v{version} ({percent}%)"),
        _ => format!("Solace v{current} · Updates & release notes"),
    };
    let keywords = "about solace version update check release notes what's new";
    settings_collapsible(ui, "about", "About", &summary, keywords, |ui| {
    settings_card(ui, |ui| {
        let (desc, ready_ver) = match &state {
            State::Idle => ("Checks mhmmdffzz/Solace automatically for new releases.".to_owned(), None),
            State::Checking => ("Checking GitHub releases...".to_owned(), None),
            State::UpToDate => (format!("Solace v{current} is up to date."), None),
            State::Downloading { version, percent } => (format!("Downloading Solace v{version} ({percent}%)..."), None),
            State::Ready { version, .. } => (format!("Solace v{version} is ready to install."), Some(version.clone())),
            State::Failed(err) => (format!("Update check failed: {err}"), None),
        };
        let mut check_now = false;
        let mut restart_now = false;
        let mut open_notes = false;
        setting_row(ui, &format!("Solace v{current}"), Some(&desc), |ui| {
            if ready_ver.is_some() {
                restart_now = pill(ui, "Restart to update", Some(icon::SPARKLES), true).clicked();
            } else if matches!(state, State::Checking | State::Downloading { .. }) {
                ui.spinner();
            } else {
                check_now = pill(ui, "Check for updates", None, false).clicked();
            }
        });
        divider(ui);
        setting_row(ui, "What's new", Some("Read the release notes for this version."), |ui| {
            open_notes = pill(ui, "See notes", None, false).clicked();
        });
        if check_now {
            if let Some(u) = &app.updater {
                app.update_announced = false;
                u.check();
            }
        }
        if restart_now {
            app.restart_to_update(ui.ctx());
        }
        if open_notes {
            app.notes_dialog = Some(super::notes::NotesDialog { version: current, ready: false });
        }
    });
    });
}

/// Settings › Network: the proxy everything goes through, a connection test, and a
/// restart when the setting changed.
fn network(app: &mut App, ui: &mut Ui) {
    use crate::proxy::{self, Setting};
    let same = |a: &Setting, b: &Setting| std::mem::discriminant(a) == std::mem::discriminant(b);
    let mut pick = None;
    setting_row(ui, "Proxy", Some("Send everything Solace fetches through a proxy: songs, lyrics, sign-in and Listen together."), |ui| {
        let btn = dropdown_button(ui, app.proxy_mode.label(), 220.0, "Proxy");
        egui::Popup::menu(&btn).show(|ui| {
            ui.set_width(220.0);
            ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
            ui.add_space(4.0);
            for s in [Setting::System, Setting::Off, Setting::Custom(String::new())] {
                if option_row(ui, s.label(), same(&s, &app.proxy_mode)).clicked() {
                    pick = Some(s);
                    ui.close();
                }
            }
            ui.add_space(4.0);
        });
    });
    if let Some(s) = pick {
        app.proxy_error = None;
        *app.proxy_test.lock().unwrap() = None;
        app.proxy_mode = s.clone();
        // System and Off take effect as picked; a custom address once it's saved.
        if !matches!(s, Setting::Custom(_)) {
            match proxy::save(app.backend.data_dir(), &s) {
                Ok(()) => app.proxy_saved = s,
                Err(e) => app.proxy_error = Some(format!("{e:#}")),
            }
        }
    }
    match &app.proxy_mode {
        Setting::System => {
            divider(ui);
            let desc = match proxy::system() {
                Some(p) => format!("Windows is set to use {}.", proxy::redact(&p)),
                None => "Windows isn't set to use a proxy, so Solace connects directly.".to_owned(),
            };
            setting_row(ui, "Windows proxy", Some(&desc), |_| {});
        }
        Setting::Custom(_) => {
            divider(ui);
            ui.add_space(12.0);
            super::text_field(ui, "Address", &mut app.proxy_url, false, "http://127.0.0.1:8080 or socks5://user:pass@host:1080");
            ui.add_space(10.0);
            let custom = Setting::Custom(app.proxy_url.trim().to_owned());
            let saved = app.proxy_saved == custom;
            let mut save = false;
            ui.horizontal(|ui| {
                save = pill(ui, if saved { "Saved" } else { "Save" }, None, !saved).clicked() && !saved;
                ui.add_space(8.0);
                ui.label(RichText::new("A password in the address is kept in Windows Credential Manager.").font(theme::regular(12.5)).color(theme::text_dim()));
            });
            if save {
                match proxy::save(app.backend.data_dir(), &custom) {
                    Ok(()) => {
                        app.proxy_saved = custom;
                        app.proxy_error = None;
                    }
                    Err(e) => app.proxy_error = Some(format!("{e:#}")),
                }
            }
            ui.add_space(12.0);
        }
        Setting::Off => {}
    }
    if let Some(e) = &app.proxy_error {
        ui.label(RichText::new(e).font(theme::regular(12.5)).color(theme::RED));
        ui.add_space(8.0);
    }
    divider(ui);
    let result = app.proxy_test.lock().unwrap().clone();
    let desc = match &result {
        Some(Some((_, msg))) => msg.clone(),
        Some(None) => "Checking…".to_owned(),
        None => "Checks that YouTube Music answers through this setting.".to_owned(),
    };
    setting_row(ui, "Test connection", Some(&desc), |ui| {
        if matches!(result, Some(None)) {
            ui.spinner();
        } else if pill(ui, "Test", None, false).clicked() {
            let s = match &app.proxy_mode {
                Setting::Custom(_) => Setting::Custom(app.proxy_url.trim().to_owned()),
                other => other.clone(),
            };
            let (slot, b) = (app.proxy_test.clone(), app.backend.clone());
            *slot.lock().unwrap() = Some(None);
            app.backend.spawn(async move {
                let out = match proxy::test(&s).await {
                    Ok(t) => (true, format!("Working: YouTube Music answered in {} ms.", t.as_millis())),
                    Err(e) => (false, format!("Didn't connect: {e:#}")),
                };
                *slot.lock().unwrap() = Some(Some(out));
                b.wake();
            });
        }
    });
    if app.proxy_saved != *proxy::active() {
        divider(ui);
        let mut restart = false;
        setting_row(ui, "Restart to apply", Some("The new proxy setting is used from the next start."), |ui| {
            restart = pill(ui, "Restart now", None, true).clicked();
        });
        if restart {
            app.restart(ui.ctx());
        }
    }
}

/// Paint `v` into `rect`, from the ICO entry that fits its size in physical pixels.
pub(super) fn paint_app_icon(ui: &Ui, v: &crate::appicon::Variant, rect: Rect) {
    let px = (rect.width() * ui.ctx().pixels_per_point()).ceil() as u32;
    let png = v.png(px);
    egui::Image::from_bytes(format!("bytes://app-icon/{}-{}.png", v.id, png.len()), png).paint_at(ui, rect);
}

/// The font setting: the theme's own, a bundled face, or one installed on this PC.
/// Returns the new choice ("" for the theme's).
fn font_picker(ui: &mut Ui) -> Option<String> {
    let current = theme::font_choice();
    let btn = dropdown_button(ui, if current.is_empty() { "Theme's font" } else { &current }, 220.0, "Font");
    let just_opened = btn.clicked();
    let mut picked = None;
    egui::Popup::menu(&btn).show(|ui| {
        ui.set_width(220.0);
        ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
        egui::ScrollArea::vertical().max_height(360.0).show(ui, |ui| {
            ui.add_space(4.0);
            let mut row = |ui: &mut Ui, label: &str, value: &str| {
                let on = current.eq_ignore_ascii_case(value);
                let r = option_row(ui, label, on);
                if on && just_opened {
                    r.scroll_to_me(Some(egui::Align::Center));
                }
                if r.clicked() {
                    picked = Some(value.to_owned());
                    ui.close();
                }
            };
            row(ui, "Theme's font", "");
            for name in theme::BUNDLED_FONTS {
                row(ui, name, name);
            }
            ui.add_space(8.0);
            ui.horizontal(|ui| {
                ui.add_space(12.0);
                ui.label(RichText::new("Installed on this PC").font(theme::semibold(12.0)).color(theme::text_faint()));
            });
            ui.add_space(4.0);
            let ctx = ui.ctx().clone();
            match theme::installed_fonts(move || ctx.request_repaint()) {
                Some(fonts) => {
                    for f in fonts {
                        row(ui, &f.name, &f.name);
                    }
                }
                None => {
                    ui.horizontal(|ui| {
                        ui.add_space(12.0);
                        ui.label(RichText::new("Looking for fonts…").font(theme::regular(13.0)).color(theme::text_dim()));
                    });
                }
            }
            ui.add_space(4.0);
        });
    });
    picked.filter(|p| *p != current)
}

const SYSTEM_DEFAULT: &str = "Windows default";

fn output_device_picker(app: &mut App, ui: &mut Ui) {
    let current = match &app.output_device {
        None => SYSTEM_DEFAULT.to_owned(),
        Some((id, name)) => match app.output_devices.iter().find(|d| d.id == *id) {
            Some(d) => d.name.clone(),
            None if app.output_devices.is_empty() => name.clone(),
            None => format!("{name} (not connected)"),
        },
    };
    let btn = dropdown_button(ui, &current, 210.0, "Output device");
    // Listed when opened, so a device that just connected shows up.
    if btn.clicked() || app.output_devices.is_empty() {
        app.output_devices = crate::audio::output_devices();
    }
    let mut pick: Option<Option<(String, String)>> = None;
    egui::Popup::menu(&btn).show(|ui| {
        ui.set_width(340.0);
        ui.spacing_mut().item_spacing = vec2(0.0, 0.0);
        egui::ScrollArea::vertical().max_height(320.0).show(ui, |ui| {
            ui.add_space(4.0);
            if option_row(ui, SYSTEM_DEFAULT, app.output_device.is_none()).clicked() {
                pick = Some(None);
                ui.close();
            }
            for d in &app.output_devices {
                if option_row(ui, &d.name, app.output_device.as_ref().is_some_and(|(id, _)| *id == d.id)).clicked() {
                    pick = Some(Some((d.id.clone(), d.name.clone())));
                    ui.close();
                }
            }
            ui.add_space(4.0);
        });
    });
    if let Some(pick) = pick {
        app.audio.send(crate::audio::AudioCmd::SetDevice(pick.as_ref().map(|(id, _)| id.clone())));
        app.output_device = pick;
    }
}

/// A dropdown's closed state with a leading colour dot for Accent color.
fn accent_dropdown_button(ui: &mut Ui, value: &str, swatch: Color32, width: f32, name: &str) -> egui::Response {
    let (rect, resp) = ui.allocate_exact_size(vec2(width, 36.0), Sense::click());
    let resp = widgets::named(resp, name).on_hover_cursor(egui::CursorIcon::PointingHand);
    let open = egui::Popup::is_id_open(ui.ctx(), egui::Popup::default_response_id(&resp));
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered() || open, 0.12);
    ui.painter().rect_filled(rect, 10.0, theme::glass(0.08 + 0.05 * h));
    ui.painter().circle_filled(pos2(rect.left() + 18.0, rect.center().y), 5.0, swatch);
    ui.painter().circle_stroke(pos2(rect.left() + 18.0, rect.center().y), 5.0, egui::Stroke::new(1.0, theme::glass(0.25)));
    widgets::text_at(ui, pos2(rect.left() + 32.0, rect.center().y - 9.0), value, theme::regular(14.0), theme::text(), rect.width() - 62.0);
    let glyph = if open { theme::icon::CHEVRON_UP } else { theme::icon::CHEVRON_DOWN };
    widgets::icon_at(ui, pos2(rect.right() - 18.0, rect.center().y), glyph, 15.0, theme::lerp_color(theme::text_dim(), theme::text(), h));
    resp
}

/// A dropdown option with a leading colour preview dot.
fn accent_option_row(ui: &mut Ui, label: &str, swatch: Color32, selected: bool) -> egui::Response {
    let (rect, resp) = ui.allocate_exact_size(vec2(ui.available_width(), 34.0), Sense::click());
    let resp = widgets::named(resp, label).on_hover_cursor(egui::CursorIcon::PointingHand);
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.12);
    if h > 0.0 || selected {
        ui.painter().rect_filled(rect, 8.0, theme::glass(0.05 * selected as u8 as f32 + 0.08 * h));
    }
    ui.painter().circle_filled(pos2(rect.left() + 18.0, rect.center().y), 5.0, swatch);
    ui.painter().circle_stroke(pos2(rect.left() + 18.0, rect.center().y), 5.0, egui::Stroke::new(1.0, theme::glass(0.25)));
    let font = if selected { theme::semibold(14.0) } else { theme::regular(14.0) };
    widgets::text_at(ui, pos2(rect.left() + 32.0, rect.center().y - 9.0), label, font, theme::text(), rect.width() - 62.0);
    if selected {
        widgets::icon_at(ui, pos2(rect.right() - 16.0, rect.center().y), theme::icon::CHECK, 15.0, theme::text());
    }
    resp
}

/// A dropdown's closed state: the chosen value and a chevron on a glass pill.
fn dropdown_button(ui: &mut Ui, value: &str, width: f32, name: &str) -> egui::Response {
    let (rect, resp) = ui.allocate_exact_size(vec2(width, 36.0), Sense::click());
    let resp = widgets::named(resp, name).on_hover_cursor(egui::CursorIcon::PointingHand);
    let open = egui::Popup::is_id_open(ui.ctx(), egui::Popup::default_response_id(&resp));
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered() || open, 0.12);
    ui.painter().rect_filled(rect, 10.0, theme::glass(0.08 + 0.05 * h));
    widgets::text_at(ui, pos2(rect.left() + 14.0, rect.center().y - 9.0), value, theme::regular(14.0), theme::text(), rect.width() - 44.0);
    let glyph = if open { theme::icon::CHEVRON_UP } else { theme::icon::CHEVRON_DOWN };
    widgets::icon_at(ui, pos2(rect.right() - 18.0, rect.center().y), glyph, 15.0, theme::lerp_color(theme::text_dim(), theme::text(), h));
    resp
}

/// A dropdown option: hover glass, and a check on the chosen one.
fn option_row(ui: &mut Ui, label: &str, selected: bool) -> egui::Response {
    let (rect, resp) = ui.allocate_exact_size(vec2(ui.available_width(), 34.0), Sense::click());
    let resp = widgets::named(resp, label).on_hover_cursor(egui::CursorIcon::PointingHand);
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.12);
    if h > 0.0 || selected {
        ui.painter().rect_filled(rect, 8.0, theme::glass(0.05 * selected as u8 as f32 + 0.08 * h));
    }
    let font = if selected { theme::semibold(14.0) } else { theme::regular(14.0) };
    widgets::text_at(ui, pos2(rect.left() + 12.0, rect.center().y - 9.0), label, font, theme::text(), rect.width() - 44.0);
    if selected {
        widgets::icon_at(ui, pos2(rect.right() - 16.0, rect.center().y), theme::icon::CHECK, 15.0, theme::text());
    }
    resp
}

/// 12345 -> "12,345".
pub(super) fn thousands(n: u64) -> String {
    let s = n.to_string();
    let mut out = String::new();
    for (i, c) in s.chars().enumerate() {
        if i > 0 && (s.len() - i).is_multiple_of(3) {
            out.push(',');
        }
        out.push(c);
    }
    out
}

/// Small heading above a settings card, with an optional value on the right.
pub(super) fn section_label(ui: &mut Ui, title: &str, value: Option<&str>) {
    let mut s = search_of(ui);
    if !s.words.is_empty() {
        let on_name = settings_hit(title, &s.words);
        let any_row = ui
            .data(|d| d.get_temp::<SettingsRows>(rows_key()))
            .unwrap_or_default()
            .0
            .iter()
            .any(|(sec, row, desc)| sec == title && (on_name || settings_hit(&format!("{row} {desc}"), &s.words)));
        s.shown = on_name || any_row;
        s.all = on_name;
        s.matched |= s.shown;
    } else {
        s.shown = true;
        s.all = true;
    }
    s.section = title.to_owned();
    put_search(ui, &s);
    if !s.shown {
        return;
    }
    ui.add_space(30.0);
    let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width(), 20.0), Sense::hover());
    ui.painter().text(pos2(rect.left() + 2.0, rect.center().y), Align2::LEFT_CENTER, title, theme::bold(17.0), theme::text());
    if let Some(v) = value {
        ui.painter().text(pos2(rect.right() - 2.0, rect.center().y), Align2::RIGHT_CENTER, v, theme::semibold(13.0), theme::text_dim());
    }
    ui.add_space(10.0);
}

/// Collapsible Settings section header with a live summary subtitle and Search auto-expand.
pub(super) fn settings_collapsible(
    ui: &mut Ui,
    id_key: &str,
    title: &str,
    summary: &str,
    keywords: &str,
    body: impl FnOnce(&mut Ui),
) -> bool {
    let mut s = search_of(ui);
    let searching = !s.words.is_empty();
    if searching {
        let on_name = settings_hit(title, &s.words);
        let on_kw = settings_hit(&format!("{title} {summary} {keywords}"), &s.words);
        let any_row = ui
            .data(|d| d.get_temp::<SettingsRows>(rows_key()))
            .unwrap_or_default()
            .0
            .iter()
            .any(|(sec, row, desc)| sec == title && (on_name || settings_hit(&format!("{row} {desc}"), &s.words)));
        s.shown = on_name || on_kw || any_row;
        s.all = on_name;
        s.matched |= s.shown;
    } else {
        s.shown = true;
        s.all = true;
    }
    s.section = title.to_owned();
    put_search(ui, &s);
    if !s.shown {
        return false;
    }
    let open_id = egui::Id::unique(("settings-sec-open", id_key));
    let mut open = ui.ctx().data(|d| d.get_temp::<bool>(open_id).unwrap_or(false));
    let expanded = searching || open;
    ui.add_space(10.0);
    let w = ui.available_width();
    let (rect, resp) = ui.allocate_exact_size(vec2(w, 58.0), Sense::click());
    let resp = named(resp, title).on_hover_cursor(egui::CursorIcon::PointingHand);
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.14);
    let fill_a = (if expanded { 0.085 } else { 0.055 }) + 0.03 * h;
    ui.painter().rect_filled(rect, theme::panel_radius(), theme::glass(fill_a));
    ui.painter().rect_stroke(rect, theme::panel_radius(), egui::Stroke::new(1.0, theme::glass(if expanded { 0.11 } else { 0.06 })), egui::StrokeKind::Inside);
    let text_w = (w - 64.0).max(120.0);
    let title_g = widgets::galley(ui, title, theme::semibold(15.5), theme::text(), text_w);
    let sub_g = widgets::galley(ui, summary, theme::regular(12.5), theme::text_dim(), text_w);
    let th = title_g.size().y + sub_g.size().y + 3.0;
    let top = rect.center().y - th / 2.0;
    let title_h = title_g.size().y;
    ui.painter().galley(pos2(rect.left() + 18.0, top), title_g, theme::text());
    ui.painter().galley(pos2(rect.left() + 18.0, top + title_h + 3.0), sub_g, theme::text_dim());
    let chev = if expanded { icon::CHEVRON_DOWN } else { icon::CHEVRON_RIGHT };
    widgets::icon_at(ui, pos2(rect.right() - 22.0, rect.center().y), chev, 16.0, theme::lerp_color(theme::text_dim(), theme::text(), (h + if expanded { 0.4 } else { 0.0 }).min(1.0)));
    if resp.clicked() && !searching {
        open = !open;
        ui.ctx().data_mut(|d| d.insert_temp(open_id, open));
    }
    if expanded {
        ui.add_space(6.0);
        body(ui);
    }
    expanded
}

pub(super) fn settings_card(ui: &mut Ui, body: impl FnOnce(&mut Ui)) {
    if !settings_group_shown(ui) {
        return;
    }
    egui::Frame::new()
        .fill(theme::glass(0.06))
        .stroke(egui::Stroke::new(1.0, theme::glass(0.05)))
        .corner_radius(theme::panel_radius())
        .inner_margin(egui::Margin::symmetric(20, 6))
        .show(ui, |ui| {
            ui.set_width(ui.available_width());
            body(ui);
        });
}

/// A settings row: title and description on the left, the control on the right.
pub(super) fn setting_row(ui: &mut Ui, title: &str, desc: Option<&str>, control: impl FnOnce(&mut Ui)) {
    if !settings_row_shown(ui, title, desc.unwrap_or("")) {
        return;
    }
    let w = ui.available_width();
    let text_w = (w - 230.0).max(200.0);
    let title_g = widgets::galley(ui, title, theme::semibold(14.5), theme::text(), text_w);
    let desc_g = desc.map(|d| widgets::galley_wrapped(ui, d, theme::regular(12.5), theme::text_dim(), text_w, 3));
    let text_h = title_g.size().y + desc_g.as_ref().map_or(0.0, |g| g.size().y + 3.0);
    let h = (text_h + 26.0).max(58.0);
    let (rect, _) = ui.allocate_exact_size(vec2(w, h), Sense::hover());
    let fade = if ui.is_enabled() { 1.0 } else { 0.45 };
    let top = rect.center().y - text_h / 2.0;
    ui.painter().galley(pos2(rect.left(), top), title_g.clone(), theme::with_alpha(theme::text(), fade));
    if let Some(g) = desc_g {
        ui.painter().galley(pos2(rect.left(), top + title_g.size().y + 3.0), g, theme::with_alpha(theme::text_dim(), fade));
    }
    let ctl = Rect::from_min_max(pos2(rect.left() + text_w + 20.0, rect.top()), rect.max);
    let mut cui = ui.new_child(egui::UiBuilder::new().max_rect(ctl).layout(egui::Layout::right_to_left(egui::Align::Center)));
    control(&mut cui);
}

/// A settings row that opens a section of its own: the same text as `setting_row`, but
/// the whole row is clickable and a chevron stands where the control would.
pub(super) fn open_row(ui: &mut Ui, title: &str, desc: &str) -> bool {
    if !settings_row_shown(ui, title, desc) {
        return false;
    }
    let w = ui.available_width();
    let text_w = (w - 230.0).max(200.0);
    let title_g = widgets::galley(ui, title, theme::semibold(14.5), theme::text(), text_w);
    let desc_g = widgets::galley_wrapped(ui, desc, theme::regular(12.5), theme::text_dim(), text_w, 3);
    let text_h = title_g.size().y + desc_g.size().y + 3.0;
    let (rect, resp) = ui.allocate_exact_size(vec2(w, (text_h + 26.0).max(58.0)), Sense::click());
    let resp = named(resp, title).on_hover_cursor(egui::CursorIcon::PointingHand);
    let top = rect.center().y - text_h / 2.0;
    let title_h = title_g.size().y;
    ui.painter().galley(pos2(rect.left(), top), title_g, theme::text());
    ui.painter().galley(pos2(rect.left(), top + title_h + 3.0), desc_g, theme::text_dim());
    widgets::icon_at(ui, pos2(rect.right() - 8.0, rect.center().y), icon::CHEVRON_RIGHT, 16.0, theme::text_faint());
    resp.clicked()
}

pub(super) fn divider(ui: &mut Ui) {
    // Rows the box kept read as one block, so a filtered group draws no lines between them.
    let s = search_of(ui);
    if !s.words.is_empty() && !s.all {
        return;
    }
    let (rect, _) = ui.allocate_exact_size(vec2(ui.available_width(), 1.0), Sense::hover());
    ui.painter().rect_filled(rect, 0.0, theme::glass(0.07));
}

/// On/off switch tinted with the accent.
pub(super) fn toggle(ui: &mut Ui, on: &mut bool, name: &str) -> egui::Response {
    let (rect, mut resp) = ui.allocate_exact_size(vec2(44.0, 26.0), Sense::click());
    if resp.clicked() {
        *on = !*on;
        resp.mark_changed();
    }
    let value = *on;
    resp.widget_info(|| egui::WidgetInfo::selected(egui::Role::CheckBox, ui.is_enabled(), value, name));
    let resp = resp.on_hover_cursor(egui::CursorIcon::PointingHand);
    let t = theme::anim_bool(ui.ctx(), resp.id.with("t"), value, 0.16);
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered(), 0.12);
    let accent = ui.ctx().data(|d| d.get_temp::<Color32>(egui::Id::unique("accent"))).unwrap_or(theme::SOLACE_ACCENT);
    let fade = if ui.is_enabled() { 1.0 } else { 0.4 };
    let off = theme::glass(0.16 + 0.06 * h);
    ui.painter().rect_filled(rect, 13.0, theme::with_alpha(theme::lerp_color(off, accent, t), fade));
    let knob = pos2(egui::lerp(rect.left() + 13.0..=rect.right() - 13.0, t), rect.center().y);
    ui.painter().circle_filled(knob + vec2(0.0, 1.0), 10.0, theme::shade(0.25 * fade));
    ui.painter().circle_filled(knob, 10.0, theme::with_alpha(Color32::WHITE, fade));
    resp
}

/// Whole seconds on a track like the volume slider's, with the ends labelled and the
/// value beside it: click or drag to set (scrolling over it scrolls the page).
fn seconds_slider(ui: &mut Ui, v: &mut u32, range: std::ops::RangeInclusive<u32>, name: &str) -> egui::Response {
    let (lo, hi) = (*range.start(), *range.end());
    let label = |ui: &mut Ui, text: String, w: f32, font: egui::FontId, color: Color32| {
        let (rect, _) = ui.allocate_exact_size(vec2(w, 26.0), Sense::hover());
        let g = widgets::galley(ui, &text, font, color, w);
        ui.painter().galley(pos2(rect.right() - g.size().x, rect.center().y - g.size().y / 2.0), g, color);
    };
    label(ui, format!("{v} s"), 34.0, theme::semibold(13.0), theme::text());
    ui.add_space(6.0);
    label(ui, format!("{hi} s"), 26.0, theme::regular(12.0), theme::text_dim());
    let (rect, mut resp) = ui.allocate_exact_size(vec2(170.0, 26.0), Sense::click_and_drag());
    label(ui, format!("{lo} s"), 22.0, theme::regular(12.0), theme::text_dim());
    let track = Rect::from_center_size(rect.center(), vec2(rect.width() - 16.0, 4.0));
    let old = *v;
    if let Some(p) = resp.interact_pointer_pos()
        && (resp.dragged() || resp.clicked())
    {
        let t = ((p.x - track.left()) / track.width()).clamp(0.0, 1.0);
        *v = (lo as f32 + t * (hi - lo) as f32).round() as u32;
    }
    if *v != old {
        resp.mark_changed();
    }
    let value = *v;
    resp.widget_info(|| egui::WidgetInfo::slider(ui.is_enabled(), value as f64, name));
    let resp = resp.on_hover_cursor(egui::CursorIcon::PointingHand);
    let h = theme::anim_bool(ui.ctx(), resp.id.with("h"), resp.hovered() || resp.dragged(), 0.12);
    let accent = ui.ctx().data(|d| d.get_temp::<Color32>(egui::Id::unique("accent"))).unwrap_or(theme::SOLACE_ACCENT);
    let t = (value - lo) as f32 / (hi - lo) as f32;
    let knob = pos2(egui::lerp(track.left()..=track.right(), t), track.center().y);
    ui.painter().rect_filled(track, 2.0, theme::glass(0.15));
    ui.painter().rect_filled(Rect::from_min_max(track.min, pos2(knob.x, track.max.y)), 2.0, accent);
    ui.painter().circle_filled(knob + vec2(0.0, 1.0), 7.0 + h, theme::shade(0.25));
    ui.painter().circle_filled(knob, 7.0 + h, Color32::WHITE);
    resp
}

/// Draw a key cap whose right edge is at `right`; returns its left edge.
fn keycap(ui: &Ui, right: egui::Pos2, key: &str) -> f32 {
    let g = widgets::galley(ui, key, theme::semibold(12.5), theme::text(), 200.0);
    let size = vec2((g.size().x + 18.0).max(30.0), 26.0);
    let rect = Rect::from_min_size(pos2(right.x - size.x, right.y - size.y / 2.0), size);
    ui.painter().rect_filled(rect, 7.0, theme::glass(0.08));
    ui.painter().rect_stroke(rect, 7.0, egui::Stroke::new(1.0, theme::glass(0.12)), egui::StrokeKind::Inside);
    ui.painter().rect_filled(Rect::from_min_max(pos2(rect.left() + 2.0, rect.bottom() - 2.0), pos2(rect.right() - 2.0, rect.bottom())), 2.0, theme::shade(0.25));
    ui.painter().galley(rect.center() - g.size() / 2.0, g, theme::text());
    rect.left()
}

