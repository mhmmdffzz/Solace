<div align="center">
  <h1>Solace (Uncontinued)</h1>
  <p><strong>A fast, native YouTube Music desktop app - rebuilt in Rust.</strong></p>
  <p>Built with egui and rodio. No Electron, no embedded browser player, and light on memory while playing.</p>

  <p>
    <a href="https://github.com/mhmmdffzz/Solace/releases/latest"><img src="https://img.shields.io/github/v/release/mhmmdffzz/Solace?style=flat-square&color=a5b4fc&labelColor=0d1117" alt="Latest release"></a>
    <a href="https://github.com/mhmmdffzz/Solace/releases"><img src="https://img.shields.io/github/downloads/mhmmdffzz/Solace/total?style=flat-square&color=a5b4fc&labelColor=0d1117" alt="Downloads"></a>
    <img src="https://img.shields.io/badge/platform-Windows%20%7C%20Linux-333?style=flat-square&labelColor=0d1117" alt="Platforms">
    <a href="LICENSE"><img src="https://img.shields.io/github/license/mhmmdffzz/Solace?style=flat-square&color=333&labelColor=0d1117" alt="License: GPL-3.0"></a>
  </p>

  <p>
    <a href="https://github.com/mhmmdffzz/Solace/releases/latest">Download</a> ·
    <a href="#features">Features</a> ·
    <a href="#installation">Installation</a>
  </p>
</div>

> [!IMPORTANT]
> Solace is not affiliated with, endorsed by, or connected to YouTube, Google or Apple.
> Use it at your own discretion.

## Screenshots

<table>
  <tr>
    <td width="50%"><img src="docs/readme/screenshot-1.png" alt="Full player with artwork, lyrics and controls"></td>
    <td width="50%"><img src="docs/readme/screenshot-2.png" alt="Browse view with shelves and playback controls"></td>
  </tr>
  <tr>
    <td align="center"><b>Player</b> - artwork, lyrics, queue and playback in one view</td>
    <td align="center"><b>Browse</b> - your music, shelves and navigation</td>
  </tr>
  <tr>
    <td colspan="2"><img src="docs/readme/screenshot-3.png" alt="Solace interface and playback" width="100%"></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><b>Desktop experience</b> - native UI, fast playback, and quality controls</td>
  </tr>
</table>

## Features

**Playback**
- **YouTube Music, natively** - search, browse, albums, playlists, artist pages, radio, mixes, charts and your library.
- **Lossless / Hi-Res Lossless / Dolby Atmos** - play higher-quality copies from configured hi-res addon sources when a matching copy is available, with YouTube audio as the fallback.
- **Quality controls in the player** - see the active audio quality, prefer Dolby Atmos when available, and revert or upgrade quality from the player menu.
- **Automix and crossfade** - DJ-style transitions between songs, with a mixing state shown in the player during transitions.
- **Sleep timer with smooth fade-out** - automatically fades audio gently before pausing after 15/30/45/60 minutes or at the end of the current song.
- **Queue and playback controls** - shuffle, repeat, autoplay, song radio, next-track prefetch, volume normalization, output device selection, and auto-pause on headphone disconnect.
- **Downloads** - save songs for offline playback.

**Lyrics and interface**
- **Synced lyrics** - timed lyrics with provider fallbacks, timing controls, romanization and translation options.
- **Themes & independent Accent Color** - choose any theme preset (including *Solace Midnight*) while picking *Song color*, *Theme default*, *System*, or a calm static accent separately.
- **Native Rust desktop UI** - fast egui/rodio interface with mini player, system media controls, tray integration, Windows startup toggle, and customizable shortcuts.
- **Discord Rich Presence** - native "Listening to Solace" presence card.
- **Last.fm scrobbling** - connect your Last.fm account in Settings.
- **Built-in auto-updater** - automatically checks `mhmmdffzz/Solace` releases and shows what changed on launch.

**Accounts and library**
- **Google sign-in** - unlock your YouTube Music feed, likes, playlists, history and recommendations.
- **Library and uploads** - access saved music and uploaded tracks where available.
- **Listen Together / jams** - start or join a shared listening session.
- **Spotify transfer** - bring playlists and liked music over from Spotify.

## Installation

Download the latest build from [Releases](https://github.com/mhmmdffzz/Solace/releases/latest).

- **Windows** - download `solace-uncontinued-setup-<version>.exe` (or portable ZIP) and run `Solace.exe`.
- **Linux** - download the `.tar.gz` tarball and run `./install.sh` (or run `solace` from the portable archive).

If Windows SmartScreen appears for an unsigned build, choose **More info -> Run anyway**.

## Building from source

You need the [Rust toolchain](https://rustup.rs/).

```sh
git clone -b v2 https://github.com/mhmmdffzz/Solace.git
cd Solace
cargo build --release --locked
```

## Notes

- Audio and the main interface are native (Rust + egui + rodio). Sign-in and some web flows may open a system webview window.
- Hi-res/Lossless/Atmos playback depends on configured addon sources and whether a matching, playable copy exists for the selected track.
- Solace does not bypass subscriptions, DRM, or regional restrictions. Availability depends on the services and sources you use.

## License

Solace is licensed under [GPL-3.0](LICENSE).

## Acknowledgements

- [egui](https://github.com/emilk/egui) for the interface.
- [rodio](https://github.com/RustAudio/rodio) and Symphonia for audio playback and decoding.
- [ytm-rs](https://github.com/grapedjuice/ytm-rs) and [BitChord](https://github.com/kushagrasinghx/BitChord) as upstream foundations.
