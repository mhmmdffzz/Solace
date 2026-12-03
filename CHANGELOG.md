# Changelog

## v2.0.4

### Highlights
- **Spotify-Style Balanced Shuffle & Toggle**: upgraded shuffle to a persistent ON/OFF mode (highlighted in your accent color in the player bar and Now Playing, plus `S` keyboard shortcut) powered by Martin Fiedler's artist-spreading algorithm - songs by the same artist are evenly distributed across the queue without back-to-back clusters, turning Shuffle on from anywhere in a playlist shuffles the entire playlist behind the current track, turning Shuffle off restores the original playlist order, and `Repeat All` automatically re-shuffles on loop wrap.
- **Smarter Radio & Fewer Music Videos**: Autoplay / Song Radio now uses your signed-in YouTube Music account for personalized recommendations, respects Repeat mode (no longer appends Radio tracks when Repeat All or Repeat One is active), unwraps official audio counterparts when YouTube pairs a music video with its album song, and detects `OFFICIAL_SOURCE_MUSIC` tracks for *Play songs, not music videos*.
- **Solace Glass Theme & Dynamic Theme Descriptions**: added the new iOS-inspired **Solace Glass** preset (floating glass sidebar with specular rim and luminous pill player bar, supporting both Dark and Light Glass modes) plus live one-line preset descriptions and hover tooltips in Settings -> Appearance -> Theme.
- **Lyric Accent & Live Now Playing Controls**: added a dedicated **Lyric accent** setting (*Theme default*, *White glow*, *Accent glow*, *Neon accent*) across every theme (including `reCover`), collapsible **Look & lyrics** live switcher inside Now Playing `⋯`, live **Translate into** language picker (20 languages without restarting playback), 1-click **Copy lyrics**, manual **Sleep timer** input (`1-720` min + quick `+5 minutes` extend while active), and a **Clear** button in Up Next.
- **Low-Spec / Minimum Delay Optimizations**: skips UI layout and rendering while minimized or in the system tray, throttles background FPS when unfocused, adds a **Low-spec / Minimum delay** mode in Settings -> Window (near-instant transitions, direct wheel scrolling, static backdrop, CPU-blur-free lyrics, 32 MB texture budget, and 544px cover cap), starts next-track prefetch as soon as initial head blocks buffer, caches in-session stream URLs and pre-warms upcoming song versions, moves cache trimming and thumbnail disk I/O off blocking threads, and persists lyrics and music-video-to-song caches locally (included in *Clear cache*).
- **Clean Release Filenames**: removed the legacy `uncontinued` suffix from all Windows and Linux installers, portable archives, and updater assets (`solace-setup-2.0.4.exe`, `solace-portable-2.0.4.zip`).

## v2.0.3

### Highlights
- **Accent Color Polish**: Now Playing seek bar, active sidebar navigation items, and subtle top ambient glow on solid dark themes (*Apple Music*, *Solace Midnight*) now follow your chosen `Accent color`, plus colour preview dots inside the Accent color dropdown.
- **Quick Sidebar Collapse (Apple Music Style)**: added a single minimal sidebar toggle icon at the top of the sidebar (and `Ctrl+B` shortcut) to shrink/expand between icon rail and full view in one click.
- **Compact Lyrics Sources in Settings**: collapsed the 16-item *Lyrics sources* list under Settings -> Lyrics behind a *Manage sources* button so Settings scrolls cleanly.
- **Now Playing Enhancements**: added a 1-row *Listen together* shortcut inside the `⋯` menu and a subtle top-left *Sleep timer* countdown pill (only visible while a timer is active).
- **System Tray Media Controls**: right-clicking the Solace tray icon now includes **Play / Pause**, **Next**, and **Previous** alongside *Show Solace* and *Quit*.
- **Settings About & Updates Card**: added an *About* section at the bottom of Settings with version info, manual **Check for updates**, and **What's new** notes viewer.

## v2.0.2

### Highlights
- **Solace Auto-Updater & What's New**: automatic update checks and in-app release notes now point directly to `mhmmdffzz/Solace`, so future patches update in place with one click.
- **Independent Accent Color & Solace Midnight Theme**: choose any theme preset (including the new **Solace Midnight** look) while picking **Song color**, **Theme default**, **System**, or calm static accents independently in Settings -> Appearance.
- **Sleep Timer with Smooth Fade-Out**: set a 15 / 30 / 45 / 60 minute timer or *End of this song* from Settings -> Playback or the Now Playing `⋯` menu; volume fades smoothly over the final 8 seconds before pausing.
- **Compact Lyrics Source Submenu**: collapsed the long *Lyrics Source* list inside the Now Playing `⋯` menu into a single expandable row so the menu stays compact and balanced.
- **Launch on Windows Startup**: toggle per-user Windows startup (with optional *Start minimized to tray*) directly inside Settings -> Window without administrator rights.
- **Native Discord Rich Presence & Windows Metadata**: switched to the dedicated **Solace** Discord Application ID and added proper `Solace` executable metadata for Task Manager and File Properties.
- **Quality of Life**: added an opt-in/out toggle for *Pause when audio device disconnects*, live artwork **Clear cache** size & cleanup in Settings -> Downloads, and JSON **Settings backup** (Export / Import) in Settings -> Window.
