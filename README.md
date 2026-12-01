<div align="center">
  <img src="assets/banner.svg" alt="Solace Banner" width="760" />

  <p>
    <a href="https://github.com/mhmmdffzz/Solace/releases/latest"><img src="https://img.shields.io/github/v/release/mhmmdffzz/Solace?style=flat-square&color=818cf8&labelColor=0d1117" alt="Latest release"></a>
    <a href="https://github.com/mhmmdffzz/Solace/releases"><img src="https://img.shields.io/github/downloads/mhmmdffzz/Solace/total?style=flat-square&color=818cf8&labelColor=0d1117" alt="Downloads"></a>
    <img src="https://img.shields.io/badge/platform-Windows%20%7C%20macOS%20%7C%20Linux-333?style=flat-square&labelColor=0d1117" alt="Platforms">
    <a href="LICENSE"><img src="https://img.shields.io/github/license/mhmmdffzz/Solace?style=flat-square&color=333&labelColor=0d1117" alt="License: GPL-3.0"></a>
  </p>

  <p>
    <a href="https://github.com/mhmmdffzz/Solace/releases/latest"><strong>Download Latest Release</strong></a> ·
    <a href="#installation">Installation</a> ·
    <a href="#features">Features</a> ·
    <a href="#building-from-source">Building from Source</a>
  </p>
</div>

> [!IMPORTANT]
> Solace is not affiliated with, endorsed by, or connected to YouTube, Google, or Apple. Use it at your own discretion.

## Installation

Download the ready-to-run installer or portable archive from **[Releases](https://github.com/mhmmdffzz/Solace/releases/latest)** - no Java installation or codec pack required (the JRE, FFmpeg, and ONNX Automix models are bundled):

| Download | Description |
|---|---|
| **`Solace-1.9.35-windows-x64-setup.exe`** | Standard Windows installer (per-user by default, creates Start Menu / optional Desktop shortcut and uninstaller). |
| **`Solace-1.9.35-windows-x64-portable.zip`** | Portable Windows build - unzip anywhere and launch. |

If Windows SmartScreen appears for an unsigned build, choose **More info -> Run anyway**.

For Linux (`.deb`, `.rpm`) and macOS (`.dmg`, `.pkg`) packaging details, see [`DESKTOP.md`](DESKTOP.md).

## Features

- **Native YouTube Music client** - Home, Explore, Library, Search, Albums, Playlists, Artist pages, Radio, and Queue.
- **High-quality audio engine** - Native FFmpeg decoding, audio output device selection, equalizer, volume normalization, and offline downloads.
- **Automix transitions** - Beat-matched DJ-style transitions powered by native C++ analysis and bundled ONNX models (`beat_this_int8.onnx`, `vocals_umxhq_int8.onnx`).
- **Synchronized lyrics** - Timed lyrics from multiple providers with timing offset, romanization, and translation support.
- **Desktop integrations** - Windows SMTC media controls & DWM window styling, Linux MPRIS, Discord Rich Presence, Last.fm scrobbling, and Listen Together sessions.

## Repository Structure

| Path | Description |
|---|---|
| `shared/` | Pure-JVM Kotlin Multiplatform core: InnerTube/YouTube Music client, lyrics providers, stream resolution (InnerTubeX + NewPipe), Automix planner, ONNX model runners |
| `sharedUi/` | Compose Multiplatform desktop UI: Now Playing player, synchronized lyrics, mesh gradients, Home / Explore / Library / Search views |
| `desktopApp/` | Compose Desktop JVM 21 application (`com.music.bitchord.desktop.MainKt`), FFmpeg audio engine, Windows SMTC & DWM bridge, Linux MPRIS, Discord RPC, Last.fm, 33 multi-language string catalogues, SF Pro & DM Sans fonts |
| `native/analyzer/` & `app/src/main/cpp/jni/` | C++ Automix audio analyzer & JNI bridge built via `desktopApp/native/CMakeLists.txt` |
| `app/src/main/assets/` | Bundled ONNX Automix models (`beat_this_int8.onnx`, `vocals_umxhq_int8.onnx`) |
| `installer/solace.iss` | Inno Setup 6 script to build `Solace-<version>-windows-x64-setup.exe` |
| `decompiled-v1.9.35/` | Clean Vineflower 1.12.0 Java decompilation of the v1.9.35 desktop delta (excluded from Gradle source sets - see [`decompiled-v1.9.35/MANIFEST.md`](decompiled-v1.9.35/MANIFEST.md)) |
| `.github/workflows/` | GitHub Actions workflows for CI ([`desktop-build.yml`](.github/workflows/desktop-build.yml)) and cross-platform Releases ([`release.yml`](.github/workflows/release.yml)) |

## Building from Source

### Requirements

- **JDK 21** (e.g., Eclipse Temurin 21) - no Android SDK required
- *(Optional, for Automix / Windows DWM / SMTC native DLLs)* **CMake**, **Ninja**, and **MinGW-w64 `g++`** (or MSVC on Windows)
- *(Optional, for Windows setup `.exe`)* **Inno Setup 6** (`iscc`)

### Run & Test

```bash
# Run directly in dev mode (Windows)
.\gradlew.bat :desktopApp:run

# Run unit tests
.\gradlew.bat :shared:jvmTest :sharedUi:jvmTest :desktopApp:test
```

### Build Installer & Portable Package

```powershell
# 1. Build standalone app image (bundles JRE 21 via jpackage)
.\gradlew.bat :desktopApp:createDistributable

# 2. Build Windows setup installer with Inno Setup 6
iscc /DAppVersion=1.9.35 /DAppExe=Solace.exe /DRepoUrl="https://github.com/mhmmdffzz/Solace" installer\solace.iss

# Or build a lightweight portable ZIP (requires Java 21 on target machine)
.\gradlew.bat :desktopApp:windowsPortable
```

### Optional `local.properties`

Never commit `local.properties`. To enable Last.fm scrobbling or a custom Listen Together server locally:

```properties
LASTFM_API_KEY=your_api_key
LASTFM_SECRET=your_api_secret
LISTEN_TOGETHER_SERVER=https://your-server.example.com
```

## Privacy & Binary Hygiene

Personal browser sessions (`Browser Sign In/`), local secrets (`local.properties`, keystores), and compiled runtime binaries are strictly excluded from version control in [`.gitignore`](.gitignore) and are never included in release packages.

## License & Attribution

This project is licensed under the **GNU General Public License v3.0** - see [`LICENSE`](LICENSE).

Based on [kushagrasinghx/BitChord](https://github.com/kushagrasinghx/BitChord) and contributors. All upstream copyright notices and GPLv3 license terms are preserved.
