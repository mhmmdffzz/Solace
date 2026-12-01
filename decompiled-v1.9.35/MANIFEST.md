# BitChord Desktop v1.9.35 - Decompiled Delta Manifest

This directory preserves the clean Java decompilation (produced with **Vineflower 1.12.0** using `--no-kt-enable`) of every source file in the local `BitChord` v1.9.35 binary distribution (`jpackage.app-version=1.9.35`, `bitchord.version=1.9`) that was **added** or **modified** relative to the upstream GPLv3 Kotlin source base (`kushagrasinghx/BitChord@fea57eba6c1c`).

> **Why is this kept outside the Gradle source sets?**
> The root Gradle project (`:shared`, `:sharedUi`, `:desktopApp`) contains authentic, coherent Kotlin + C++ source that builds cleanly with JDK 21. The v1.9.35 binary came from a downstream fork (`BitChord-PC-Continued`) whose repository is no longer online. Keeping the exact decompiled v1.9.35 delta under `decompiled-v1.9.35/` preserves 100% of the fork's custom features (Apple Music browse/artist UI, Radio, Browser Sign-In, SponsorBlock, Genius/extra lyrics, yt-dlp resolver, Backup, Turntable/AudioPulse player modes, etc.) for porting into Kotlin without introducing broken or uncompiled bytecode edits into the main Gradle modules.

## Summary

| Module | Total Source Files in v1.9.35 | Matched in Main Kotlin Source | Modified in v1.9.35 (`modified/`) | Custom in v1.9.35 (`custom/`) |
|---|---:|---:|---:|---:|
| `shared` | 103 | 98 | 5 | 0 |
| `sharedUi` | 56 | 35 | 18 | 3 |
| `desktopApp` | 152 | 91 | 37 | 24 |
| **Total** | **311** | **224** | **60** | **27** |

## Custom Files Only in v1.9.35 (`custom/`)

| Module | Original Kotlin File | Classes | Decompiled Java Files |
|---|---|---:|---|
| `desktopApp` | `com/music/bitchord/desktop/DesktopAccent.kt` | 4 | [`DesktopAccentColour.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAccentColour.java), [`DesktopAccentKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAccentKt.java), [`DesktopAccentSettings.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAccentSettings.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleArtistArt.kt` | 7 | [`DesktopAppleArtistArt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleArtistArt.java), [`DesktopAppleArtistArtKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleArtistArtKt.java), [`DesktopAppleArtistArtRepository.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleArtistArtRepository.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleArtistUi.kt` | 9 | [`AppleSongLine.java`](custom/desktopApp/com/music/bitchord/desktop/AppleSongLine.java), [`DesktopAppleArtistUiKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleArtistUiKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleBrowseClient.kt` | 12 | [`DesktopAppleBrowseClient.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleBrowseClient.java), [`DesktopAppleBrowseClientKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleBrowseClientKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleBrowsePages.kt` | 13 | [`AppleFeedLayout.java`](custom/desktopApp/com/music/bitchord/desktop/AppleFeedLayout.java), [`DesktopAppleBrowsePagesKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleBrowsePagesKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleChrome.kt` | 10 | [`DesktopAppleChromeKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleChromeKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopApplePageSearch.kt` | 3 | [`DesktopApplePageSearch.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopApplePageSearch.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopApplePersonalFeed.kt` | 13 | [`DesktopApplePersonalFeed.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopApplePersonalFeed.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppleSearchUi.kt` | 7 | [`DesktopAppleSearchUiKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopAppleSearchUiKt.java), [`DesktopSearchTermHistory.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopSearchTermHistory.java), [`Quad.java`](custom/desktopApp/com/music/bitchord/desktop/Quad.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopArtistSignatures.kt` | 7 | [`DesktopArtistSignatures.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopArtistSignatures.java), [`DesktopArtistSignaturesKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopArtistSignaturesKt.java), [`DesktopSignatureSettings.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopSignatureSettings.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopBackup.kt` | 3 | [`DesktopBackup.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopBackup.java), [`DesktopBackupKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopBackupKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopBrowserSignIn.kt` | 5 | [`DesktopBrowserSignIn.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopBrowserSignIn.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopExtraLyrics.kt` | 18 | [`DesktopExtraLyrics.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopExtraLyrics.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopGenius.kt` | 11 | [`DesktopGenius.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopGenius.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopLyricMeaning.kt` | 4 | [`DesktopLyricMeaningKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopLyricMeaningKt.java), [`DesktopLyricMeaningRequest.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopLyricMeaningRequest.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopQuickSearch.kt` | 14 | [`DesktopQuickSearchKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopQuickSearchKt.java), [`QuickSearchRow.java`](custom/desktopApp/com/music/bitchord/desktop/QuickSearchRow.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRadioClient.kt` | 2 | [`DesktopRadioClient.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioClient.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRadioNowPlaying.kt` | 8 | [`DesktopRadioNowPlaying.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioNowPlaying.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRadioPlayer.kt` | 4 | [`DesktopRadioPlaybackState.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioPlaybackState.java), [`DesktopRadioPlayer.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioPlayer.java), [`DesktopRadioStation.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioStation.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRadioUi.kt` | 5 | [`DesktopRadioTile.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioTile.java), [`DesktopRadioUiKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopRadioUiKt.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSourcePins.kt` | 1 | [`DesktopSourcePins.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopSourcePins.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSponsorBlock.kt` | 5 | [`DesktopSponsorBlock.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopSponsorBlock.java), [`SponsorSegment.java`](custom/desktopApp/com/music/bitchord/desktop/SponsorSegment.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWebPlayer.kt` | 16 | [`DesktopWebPlayerKt.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopWebPlayerKt.java), [`WebPanel.java`](custom/desktopApp/com/music/bitchord/desktop/WebPanel.java) |
| `desktopApp` | `com/music/bitchord/desktop/DesktopYtDlpResolver.kt` | 3 | [`DesktopYtDlpResolver.java`](custom/desktopApp/com/music/bitchord/desktop/DesktopYtDlpResolver.java) |
| `sharedUi` | `com/music/bitchord/ui/components/AppleScrollbar.jvm.kt` | 1 | [`AppleScrollbar_jvmKt.java`](custom/sharedUi/com/music/bitchord/ui/components/AppleScrollbar_jvmKt.java) |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerAudioPulse.kt` | 1 | [`PlayerAudioPulse.java`](custom/sharedUi/com/music/bitchord/ui/player/PlayerAudioPulse.java) |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerTurntable.kt` | 1 | [`PlayerTurntableKt.java`](custom/sharedUi/com/music/bitchord/ui/player/PlayerTurntableKt.java) |

## Modified Files in v1.9.35 (`modified/`)

| Module | Main Repo File | Detected v1.9.35 Delta | Decompiled Java Files |
|---|---|---|---|
| `shared` | [`shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/InnerTubeXResolver.kt`](../shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/InnerTubeXResolver.kt) | 1 extra/changed methods (e.g. invalidateAttestation) | [`InnerTubeXResolver.java`](modified/shared/com/music/bitchord/data/innertube/InnerTubeXResolver.java) |
| `shared` | [`shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/PoTokenGenerator.kt`](../shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/PoTokenGenerator.kt) | 2 extra/changed methods (e.g. invalidateAttestation, prewarm) | [`PoTokenGenerator.java`](modified/shared/com/music/bitchord/data/innertube/potoken/PoTokenGenerator.java), [`PoTokenMinter.java`](modified/shared/com/music/bitchord/data/innertube/potoken/PoTokenMinter.java) |
| `shared` | [`shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsRepository.kt`](../shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsRepository.kt) | 1 extra/changed methods (e.g. bestAnswered) | [`LyricsRepository.java`](modified/shared/com/music/bitchord/data/lyrics/LyricsRepository.java) |
| `shared` | [`shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/TransitionPlanner.kt`](../shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/TransitionPlanner.kt) | 6 extra/changed methods (e.g. autoPhraseBars, contextualStart, fallbackVariantFor, nextBeatOnGrid) | [`CrossfadeMode.java`](modified/shared/com/music/bitchord/playback/smart/CrossfadeMode.java), [`FilterTransitionVariant.java`](modified/shared/com/music/bitchord/playback/smart/FilterTransitionVariant.java), [`Overlap.java`](modified/shared/com/music/bitchord/playback/smart/Overlap.java), [`PairTraits.java`](modified/shared/com/music/bitchord/playback/smart/PairTraits.java), [`TransitionPlan.java`](modified/shared/com/music/bitchord/playback/smart/TransitionPlan.java), [`TransitionPlannerKt.java`](modified/shared/com/music/bitchord/playback/smart/TransitionPlannerKt.java), [`TransitionStyle.java`](modified/shared/com/music/bitchord/playback/smart/TransitionStyle.java), [`TransitionTrackInfo.java`](modified/shared/com/music/bitchord/playback/smart/TransitionTrackInfo.java), [`WsolaPlanResult.java`](modified/shared/com/music/bitchord/playback/smart/WsolaPlanResult.java) |
| `shared` | [`shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/TransitionPolicy.kt`](../shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/TransitionPolicy.kt) | 4 extra/changed methods (e.g. audibleTailEnd, incomingRateBetween, stretchReachable, vocalGapOpening) | [`TransitionPolicyKt.java`](modified/shared/com/music/bitchord/playback/smart/TransitionPolicyKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/Common.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/Common.kt) | 4 extra/changed methods (e.g. lambda_1382898549, lambda__753501394, landscapeCardWidth, madeForYouCardWidth) | [`CommonKt.java`](modified/sharedUi/com/music/bitchord/ui/components/CommonKt.java), [`LibraryGridSpec.java`](modified/sharedUi/com/music/bitchord/ui/components/LibraryGridSpec.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/Skeletons.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/Skeletons.kt) | 23 extra/changed methods (e.g. LandscapeShelfSkeleton, MadeForYouShelfSkeleton, homeFeedSkeleton, lambda) | [`SkeletonsKt.java`](modified/sharedUi/com/music/bitchord/ui/components/SkeletonsKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/SongText.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/SongText.kt) | 1 extra/changed methods (e.g. thumbnailPlaceholder) | [`SongTextKt.java`](modified/sharedUi/com/music/bitchord/ui/components/SongTextKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/icons/BitChordIcons.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/icons/BitChordIcons.kt) | 86 extra/changed methods (e.g. Activity, Album, Archive, ArrowDown) | [`BitChordIcons.java`](modified/sharedUi/com/music/bitchord/ui/icons/BitChordIcons.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LandscapePlayer.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LandscapePlayer.kt) | new types: LandscapePlayerColumns; 7 extra/changed methods (e.g. LandscapeChromeButton, LandscapeTransportRow, TransportButton, lambda_1977171462) | [`LandscapePlayerColumns.java`](modified/sharedUi/com/music/bitchord/ui/player/LandscapePlayerColumns.java), [`LandscapePlayerKt.java`](modified/sharedUi/com/music/bitchord/ui/player/LandscapePlayerKt.java), [`PlayerPane.java`](modified/sharedUi/com/music/bitchord/ui/player/PlayerPane.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricClock.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricClock.kt) | new types: LyricTrace; 2 extra/changed methods (e.g. runFrame, trace) | [`LyricClock.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricClock.java), [`LyricClockKt.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricClockKt.java), [`LyricTrace.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricTrace.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricsControlsGesture.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricsControlsGesture.kt) | 1 extra/changed methods (e.g. browseLyricsOnWheel) | [`LyricsControlsGestureKt.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricsControlsGestureKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/MeshGradient.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/MeshGradient.kt) | new types: MassCandidate, MeshMass, SleeveLayer; 14 extra/changed methods (e.g. asMass, deepened, displayLuma, drawSleeveStack) | [`MassCandidate.java`](modified/sharedUi/com/music/bitchord/ui/player/MassCandidate.java), [`MeshGradientKt.java`](modified/sharedUi/com/music/bitchord/ui/player/MeshGradientKt.java), [`MeshMass.java`](modified/sharedUi/com/music/bitchord/ui/player/MeshMass.java), [`MeshPalette.java`](modified/sharedUi/com/music/bitchord/ui/player/MeshPalette.java), [`SleeveLayer.java`](modified/sharedUi/com/music/bitchord/ui/player/SleeveLayer.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt) | 1 extra/changed methods (e.g. lambda__969166139) | [`DockFrame.java`](modified/sharedUi/com/music/bitchord/ui/player/DockFrame.java), [`LandscapeDockPose.java`](modified/sharedUi/com/music/bitchord/ui/player/LandscapeDockPose.java), [`NowPlayingScreenKt.java`](modified/sharedUi/com/music/bitchord/ui/player/NowPlayingScreenKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerControls.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerControls.kt) | 5 extra/changed methods (e.g. DolbyAtmosLabel, ExplicitBadge, artworkBadgeColor, lambda_1067603557) | [`PartyBadge.java`](modified/sharedUi/com/music/bitchord/ui/player/PartyBadge.java), [`PlayerControlsKt.java`](modified/sharedUi/com/music/bitchord/ui/player/PlayerControlsKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerLyrics.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerLyrics.kt) | 6 extra/changed methods (e.g. LocalLyricsFontFamily, appleLyricPitch, lineSpringRemaining, onPostFling) | [`LyricPlayhead.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricPlayhead.java), [`LyricsDisplayMode.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricsDisplayMode.java), [`LyricsTranslationUi.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricsTranslationUi.java), [`LyricsTranslationUiState.java`](modified/sharedUi/com/music/bitchord/ui/player/LyricsTranslationUiState.java), [`PlayerLyricsKt.java`](modified/sharedUi/com/music/bitchord/ui/player/PlayerLyricsKt.java), [`ScrollRun.java`](modified/sharedUi/com/music/bitchord/ui/player/ScrollRun.java), [`SubLyricsReveal.java`](modified/sharedUi/com/music/bitchord/ui/player/SubLyricsReveal.java), [`TranslationParticle.java`](modified/sharedUi/com/music/bitchord/ui/player/TranslationParticle.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerQueue.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerQueue.kt) | 4 extra/changed methods (e.g. lambda_1197170140, lambda_2097718260, lambda__1153851285, onPreScroll) | [`PlayerQueueKt.java`](modified/sharedUi/com/music/bitchord/ui/player/PlayerQueueKt.java), [`QueueDrag.java`](modified/sharedUi/com/music/bitchord/ui/player/QueueDrag.java), [`QueueSection.java`](modified/sharedUi/com/music/bitchord/ui/player/QueueSection.java), [`QueueTrack.java`](modified/sharedUi/com/music/bitchord/ui/player/QueueTrack.java), [`QueueTracks.java`](modified/sharedUi/com/music/bitchord/ui/player/QueueTracks.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerSidePanels.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerSidePanels.kt) | 1 extra/changed methods (e.g. PlayerEscapeLayer) | [`PlayerSidePanelsKt.java`](modified/sharedUi/com/music/bitchord/ui/player/PlayerSidePanelsKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/ExploreScreen.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/ExploreScreen.kt) | 1 extra/changed methods (e.g. lambda__926817801) | [`ExploreScreenKt.java`](modified/sharedUi/com/music/bitchord/ui/screens/ExploreScreenKt.java), [`MoodTone.java`](modified/sharedUi/com/music/bitchord/ui/screens/MoodTone.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/HomeScreen.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/HomeScreen.kt) | 6 extra/changed methods (e.g. LandscapeCard, LandscapeShelf, MadeForYouCard, PortraitShelf) | [`HomeScreenKt.java`](modified/sharedUi/com/music/bitchord/ui/screens/HomeScreenKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/LibraryScreen.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/LibraryScreen.kt) | 10 extra/changed methods (e.g. AutoPlaylistLinkList, LibraryNewCard, LibraryPlaylistsContent, LibraryShelfCard) | [`LibraryLink.java`](modified/sharedUi/com/music/bitchord/ui/screens/LibraryLink.java), [`LibraryScreenKt.java`](modified/sharedUi/com/music/bitchord/ui/screens/LibraryScreenKt.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/SearchScreen.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/screens/SearchScreen.kt) | 6 extra/changed methods (e.g. lambda_911313037, lambda__1160046083, lambda__220908511, lambda__422090891) | [`SearchScreenKt.java`](modified/sharedUi/com/music/bitchord/ui/screens/SearchScreenKt.java), [`SearchSection.java`](modified/sharedUi/com/music/bitchord/ui/screens/SearchSection.java) |
| `sharedUi` | [`sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/utils/SheetGestureGuard.kt`](../sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/utils/SheetGestureGuard.kt) | 2 extra/changed methods (e.g. onPreFling, onPreScroll) | [`SheetGestureGuardKt.java`](modified/sharedUi/com/music/bitchord/ui/utils/SheetGestureGuardKt.java), [`SwallowNestedScroll.java`](modified/sharedUi/com/music/bitchord/ui/utils/SwallowNestedScroll.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAccountUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAccountUi.kt) | 5 extra/changed methods (e.g. lambda_235247787, lambda_703721859, lambda__1386769394, lambda__640571829) | [`DesktopAccountUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAccountUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopApp.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopApp.kt) | new types: DesktopPlayerSettingsMirror, DesktopSettingsEntry, DesktopSettingsGroup; 53 extra/changed methods (e.g. CollectionNameLink, DesktopAccentSetting, DesktopCollectionHeading, DesktopCollectionTableHead) | [`DesktopAppKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAppKt.java), [`DesktopArtistTarget.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopArtistTarget.java), [`DesktopChromeEdge.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopChromeEdge.java), [`DesktopDestination.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopDestination.java), [`DesktopNavEntry.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopNavEntry.java), [`DesktopPlayerSettingsMirror.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlayerSettingsMirror.java), [`DesktopQueueSource.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopQueueSource.java), [`DesktopRepeatMode.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopRepeatMode.java), [`DesktopSettingsEntry.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSettingsEntry.java), [`DesktopSettingsGroup.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSettingsGroup.java), [`DesktopShelfRowChrome.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopShelfRowChrome.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopArtwork.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopArtwork.kt) | 6 extra/changed methods (e.g. desktopArtworkAt, directory, fileFor, readDisk) | [`DesktopArtworkCache.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopArtworkCache.java), [`DesktopArtworkKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopArtworkKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopArtworkPalette.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopArtworkPalette.kt) | 2 extra/changed methods (e.g. legible, rememberDesktopArtworkTint) | [`DesktopArtworkPalette.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopArtworkPalette.java), [`DesktopArtworkPaletteKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopArtworkPaletteKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioDecoder.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioDecoder.kt) | 1 extra/changed methods (e.g. applyDownmixMakeup) | [`DesktopAudioDecoder.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAudioDecoder.java), [`DesktopAudioDecoderKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAudioDecoderKt.java), [`DesktopPcmFormat.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPcmFormat.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioEngine.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioEngine.kt) | 19 extra/changed methods (e.g. armSkipMixWait, awaitMixEnd, chooseTextures, clearWarmDecks) | [`DesktopAudioEngineKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAudioEngineKt.java), [`DesktopPlaybackEngine.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlaybackEngine.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioOutputUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioOutputUi.kt) | 1 extra/changed methods (e.g. outputGlyph) | [`DesktopAudioOutputUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAudioOutputUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioPipelineUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioPipelineUi.kt) | 4 extra/changed methods (e.g. AboutTrackStage, ChoiceRow, OutputChooser, TrackHeader) | [`DesktopAudioPipelineUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAudioPipelineUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasDecoder.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasDecoder.kt) | 1 extra/changed methods (e.g. selectCanvasVariant) | [`DesktopCanvasDecoder.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCanvasDecoder.java), [`DesktopCanvasDecoderKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCanvasDecoderKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasSources.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasSources.kt) | 4 extra/changed methods (e.g. canvasFetch, fromGzip, moodStations, searchPages) | [`DesktopAppleMusicCanvas.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAppleMusicCanvas.java), [`DesktopCanvasSource.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCanvasSource.java), [`DesktopCanvasSourcesKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCanvasSourcesKt.java), [`DesktopCommunityCanvas.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCommunityCanvas.java), [`DesktopTidalCanvas.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopTidalCanvas.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordAudioQuality.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordAudioQuality.kt) | 1 extra/changed methods (e.g. desktopDiscordAudioQualityLine) | [`DesktopDiscordAudioQualityKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopDiscordAudioQualityKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordRpc.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordRpc.kt) | updated endpoints (e.g. https://raw.githubusercontent.com/kushagrasinghx/BitChord/main/app/src/main/ic_launcher-playstore.png) | [`DesktopDiscordRpc.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopDiscordRpc.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDownloadManagerUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDownloadManagerUi.kt) | 5 extra/changed methods (e.g. lambda_233903244, lambda__1100465040, lambda__1506440595, lambda__1801208078) | [`DesktopDownloadManagerUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopDownloadManagerUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEqualizerSettings.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEqualizerSettings.kt) | 1 extra/changed methods (e.g. audioCurve) | [`DesktopEqualizerMode.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopEqualizerMode.java), [`DesktopEqualizerSettings.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopEqualizerSettings.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEqualizerUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEqualizerUi.kt) | 2 extra/changed methods (e.g. lambda__1658352846, lambda__2073214138) | [`DesktopEqualizerUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopEqualizerUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopHover.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopHover.kt) | 3 extra/changed methods (e.g. desktopArtHoverShade, desktopArtShade, desktopQuietClick) | [`DesktopHoverKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopHoverKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopIntegrationsDialog.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopIntegrationsDialog.kt) | 2 extra/changed methods (e.g. lambda__1741731277, lambda__1984170155) | [`DesktopIntegrationsDialogKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopIntegrationsDialogKt.java), [`DiscordChoice.java`](modified/desktopApp/com/music/bitchord/desktop/DiscordChoice.java), [`DiscordField.java`](modified/desktopApp/com/music/bitchord/desktop/DiscordField.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopIntegrationsUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopIntegrationsUi.kt) | 3 extra/changed methods (e.g. lambda_2003066530, lambda__1149990218, lambda__252371775) | [`DesktopIntegrationsUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopIntegrationsUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopJioSaavn.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopJioSaavn.kt) | 1 extra/changed methods (e.g. wantsAtmos) | [`DesktopJioSaavn.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopJioSaavn.java), [`DesktopMusicSources.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopMusicSources.java), [`DesktopSaavnArtist.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSaavnArtist.java), [`DesktopSaavnArtistMap.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSaavnArtistMap.java), [`DesktopSaavnMoreInfo.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSaavnMoreInfo.java), [`DesktopSaavnSearchResponse.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSaavnSearchResponse.java), [`DesktopSaavnSong.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSaavnSong.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopListenTogetherUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopListenTogetherUi.kt) | 12 extra/changed methods (e.g. lambda_1275645096, lambda_1313437948, lambda_1376813785, lambda_260580056) | [`DesktopListenTogetherUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopListenTogetherUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLyricsClient.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLyricsClient.kt) | 1 extra/changed methods (e.g. orderFor) | [`DesktopLyrics.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLyrics.java), [`DesktopLyricsClient.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLyricsClient.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLyricsSourcesUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLyricsSourcesUi.kt) | 2 extra/changed methods (e.g. lambda_1913496040, lambda__328491951) | [`DesktopLyricsSourcesUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLyricsSourcesUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPersistence.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPersistence.kt) | 2 extra/changed methods (e.g. saveSourcePins, sourcePins) | [`DesktopPersistence.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPersistence.java), [`DesktopPersistenceKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPersistenceKt.java), [`DesktopPlaylist.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlaylist.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlayerHost.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlayerHost.kt) | new types: DesktopLyricsBackgroundSetting; 2 extra/changed methods (e.g. CastDialog, LyricsShareSheet) | [`DesktopLyricsBackgroundSetting.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLyricsBackgroundSetting.java), [`DesktopPlayerHost.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlayerHost.java), [`DesktopPlayerHostKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlayerHostKt.java), [`DesktopPlayerSettings.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlayerSettings.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlaylistUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlaylistUi.kt) | 4 extra/changed methods (e.g. lambda_1654450994, lambda__1210683437, lambda__1878952821, lambda__673863916) | [`DesktopPlaylistUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopPlaylistUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopQueue.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopQueue.kt) | 1 extra/changed methods (e.g. followingManyFor) | [`DesktopQueue.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopQueue.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopReplayUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopReplayUi.kt) | 2 extra/changed methods (e.g. lambda_1208594795, lambda_729263083) | [`DesktopReplayHeroCard.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopReplayHeroCard.java), [`DesktopReplayRow.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopReplayRow.java), [`DesktopReplayUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopReplayUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSharedPages.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSharedPages.kt) | new types: DesktopRadioVisibility; 2 extra/changed methods (e.g. lambda_89914602, lambda__1489231081) | [`DesktopAppUiHost.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopAppUiHost.java), [`DesktopRadioVisibility.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopRadioVisibility.java), [`DesktopSearchHistory.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSearchHistory.java), [`DesktopSharedPagesKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSharedPagesKt.java), [`DesktopSidebarVisibility.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSidebarVisibility.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSidePanel.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSidePanel.kt) | 1 extra/changed methods (e.g. lambda_217407013) | [`DesktopSidePanel.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSidePanel.java), [`DesktopSidePanelKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSidePanelKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSongMenuUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSongMenuUi.kt) | new types: DesktopMenuSlot; 8 extra/changed methods (e.g. DesktopAppleCollectionMenu, DesktopMenuOverlay, LocalDesktopMenuSlot, lambda_1009698754) | [`DesktopLyricsProviderRow.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLyricsProviderRow.java), [`DesktopMenuSlot.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopMenuSlot.java), [`DesktopSongActions.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSongActions.java), [`DesktopSongMenuUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSongMenuUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSourceRegistry.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSourceRegistry.kt) | 3 extra/changed methods (e.g. askedOf, runResolve, wantsAtmos) | [`DesktopLiveResolution.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopLiveResolution.java), [`DesktopSourceDescriptor.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSourceDescriptor.java), [`DesktopSourceRegistry.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSourceRegistry.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSpotifyCanvas.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSpotifyCanvas.kt) | new types: DesktopCanvasTokenState, DesktopSpotifyTotp; 4 extra/changed methods (e.g. entries, entry, folded, unquote); updated endpoints (e.g. https://api-partner.spotify.com/pathfinder/v2/query) | [`DesktopCanvasTokenState.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopCanvasTokenState.java), [`DesktopSpotifyCanvas.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSpotifyCanvas.java), [`DesktopSpotifyCanvasKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSpotifyCanvasKt.java), [`DesktopSpotifyToken.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSpotifyToken.java), [`DesktopSpotifyTotp.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSpotifyTotp.java), [`ProtoReader.java`](modified/desktopApp/com/music/bitchord/desktop/ProtoReader.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSurfaces.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSurfaces.kt) | 1 extra/changed methods (e.g. DesktopDropdownMenu) | [`DesktopSurfacesKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopSurfacesKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTranslationLanguageUi.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTranslationLanguageUi.kt) | 1 extra/changed methods (e.g. lambda__1585153907) | [`DesktopTranslationLanguageUiKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopTranslationLanguageUiKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopUpdateChecker.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopUpdateChecker.kt) | updated endpoints (e.g. https://api.github.com/repos/jackychan4891/BitChord-PC-Continued/releases/latest) | [`DesktopUpdateChecker.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopUpdateChecker.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowChrome.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowChrome.kt) | 1 extra/changed methods (e.g. lambda_704212412) | [`DesktopWindowActions.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopWindowActions.java), [`DesktopWindowChromeKt.java`](modified/desktopApp/com/music/bitchord/desktop/DesktopWindowChromeKt.java) |
| `desktopApp` | [`desktopApp/src/main/kotlin/com/music/bitchord/desktop/Main.kt`](../desktopApp/src/main/kotlin/com/music/bitchord/desktop/Main.kt) | 3 extra/changed methods (e.g. lambda_1184952265, lambda_867522999, newImageLoader) | [`MainKt.java`](modified/desktopApp/com/music/bitchord/desktop/MainKt.java) |

## Matched Files in Main Kotlin Source

<details>
<summary>All 224 matched source files across <code>shared</code>, <code>sharedUi</code>, and <code>desktopApp</code></summary>

| Module | Source File | Main Repo Path |
|---|---|---|
| `shared` | `com/music/bitchord/auth/DataSyncId.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/auth/DataSyncId.kt` |
| `shared` | `com/music/bitchord/data/DebugLog.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/DebugLog.kt` |
| `shared` | `com/music/bitchord/data/Http.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/Http.kt` |
| `shared` | `com/music/bitchord/data/LikeState.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/LikeState.kt` |
| `shared` | `com/music/bitchord/data/MonotonicClock.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/MonotonicClock.kt` |
| `shared` | `com/music/bitchord/data/NerdStats.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/NerdStats.kt` |
| `shared` | `com/music/bitchord/data/TrackLog.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/TrackLog.kt` |
| `shared` | `com/music/bitchord/data/YtMusicRepository.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/YtMusicRepository.kt` |
| `shared` | `com/music/bitchord/data/canvas/CanvasArtwork.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/canvas/CanvasArtwork.kt` |
| `shared` | `com/music/bitchord/data/canvas/SpotifyCanvasQuery.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/canvas/SpotifyCanvasQuery.kt` |
| `shared` | `com/music/bitchord/data/innertube/Innertube.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/Innertube.kt` |
| `shared` | `com/music/bitchord/data/innertube/InnertubeParser.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/InnertubeParser.kt` |
| `shared` | `com/music/bitchord/data/innertube/PlayerClient.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/PlayerClient.kt` |
| `shared` | `com/music/bitchord/data/innertube/StreamResolver.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/StreamResolver.kt` |
| `shared` | `com/music/bitchord/data/innertube/potoken/JavaScriptUtil.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/JavaScriptUtil.kt` |
| `shared` | `com/music/bitchord/data/innertube/potoken/PoTokenException.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/PoTokenException.kt` |
| `shared` | `com/music/bitchord/data/innertube/potoken/PoTokenPage.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/PoTokenPage.kt` |
| `shared` | `com/music/bitchord/data/innertube/potoken/PoTokenResult.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/innertube/potoken/PoTokenResult.kt` |
| `shared` | `com/music/bitchord/data/listentogether/JamInvite.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/listentogether/JamInvite.kt` |
| `shared` | `com/music/bitchord/data/listentogether/PartyModels.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/listentogether/PartyModels.kt` |
| `shared` | `com/music/bitchord/data/listentogether/PartyQueueReading.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/listentogether/PartyQueueReading.kt` |
| `shared` | `com/music/bitchord/data/listentogether/ServerClock.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/listentogether/ServerClock.kt` |
| `shared` | `com/music/bitchord/data/lyrics/BackgroundVocals.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/BackgroundVocals.kt` |
| `shared` | `com/music/bitchord/data/lyrics/BetterLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/BetterLyrics.kt` |
| `shared` | `com/music/bitchord/data/lyrics/BiniLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/BiniLyrics.kt` |
| `shared` | `com/music/bitchord/data/lyrics/EnhancedLrc.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/EnhancedLrc.kt` |
| `shared` | `com/music/bitchord/data/lyrics/Genius.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/Genius.kt` |
| `shared` | `com/music/bitchord/data/lyrics/KuGou.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/KuGou.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LrcLib.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LrcLib.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LrcRed.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LrcRed.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LrcWriter.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LrcWriter.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricAlignments.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricAlignments.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricGaps.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricGaps.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricLine.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricLine.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricSections.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricSections.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricsHttp.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsHttp.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricsPlus.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsPlus.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricsQuery.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsQuery.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricsSource.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsSource.kt` |
| `shared` | `com/music/bitchord/data/lyrics/LyricsTranslation.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/LyricsTranslation.kt` |
| `shared` | `com/music/bitchord/data/lyrics/Megalobiz.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/Megalobiz.kt` |
| `shared` | `com/music/bitchord/data/lyrics/Musixmatch.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/Musixmatch.kt` |
| `shared` | `com/music/bitchord/data/lyrics/PaxSenix.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/PaxSenix.kt` |
| `shared` | `com/music/bitchord/data/lyrics/ProviderLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/ProviderLyrics.kt` |
| `shared` | `com/music/bitchord/data/lyrics/SimpMusicLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/SimpMusicLyrics.kt` |
| `shared` | `com/music/bitchord/data/lyrics/SyllableRuns.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/SyllableRuns.kt` |
| `shared` | `com/music/bitchord/data/lyrics/TranslationLanguages.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/TranslationLanguages.kt` |
| `shared` | `com/music/bitchord/data/lyrics/TtmlLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/TtmlLyrics.kt` |
| `shared` | `com/music/bitchord/data/lyrics/Unison.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/Unison.kt` |
| `shared` | `com/music/bitchord/data/lyrics/YouTubeLyrics.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/lyrics/YouTubeLyrics.kt` |
| `shared` | `com/music/bitchord/data/model/ArtistCredits.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/model/ArtistCredits.kt` |
| `shared` | `com/music/bitchord/data/model/Models.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/model/Models.kt` |
| `shared` | `com/music/bitchord/data/model/PlaylistOrder.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/model/PlaylistOrder.kt` |
| `shared` | `com/music/bitchord/data/model/SearchHistoryEntity.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/model/SearchHistoryEntity.kt` |
| `shared` | `com/music/bitchord/data/model/SpotifyMatch.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/model/SpotifyMatch.kt` |
| `shared` | `com/music/bitchord/data/presence/Presence.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/presence/Presence.kt` |
| `shared` | `com/music/bitchord/data/settings/AutomixPerformanceMode.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/settings/AutomixPerformanceMode.kt` |
| `shared` | `com/music/bitchord/data/settings/LibraryEnums.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/settings/LibraryEnums.kt` |
| `shared` | `com/music/bitchord/data/settings/PlayerEnums.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/settings/PlayerEnums.kt` |
| `shared` | `com/music/bitchord/data/settings/TrackAnalysisState.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/data/settings/TrackAnalysisState.kt` |
| `shared` | `com/music/bitchord/data/sources/SourceTrackKeys.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/sources/SourceTrackKeys.kt` |
| `shared` | `com/music/bitchord/data/sources/StreamFormat.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/sources/StreamFormat.kt` |
| `shared` | `com/music/bitchord/data/sources/TrackMatcher.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/sources/TrackMatcher.kt` |
| `shared` | `com/music/bitchord/data/webdav/WebDavAuth.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/data/webdav/WebDavAuth.kt` |
| `shared` | `com/music/bitchord/playback/EqualizerCurve.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/playback/EqualizerCurve.kt` |
| `shared` | `com/music/bitchord/playback/EqualizerPreset.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/playback/EqualizerPreset.kt` |
| `shared` | `com/music/bitchord/playback/QueueBuilder.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/QueueBuilder.kt` |
| `shared` | `com/music/bitchord/playback/QueueSections.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/QueueSections.kt` |
| `shared` | `com/music/bitchord/playback/QueueTimeline.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/QueueTimeline.kt` |
| `shared` | `com/music/bitchord/playback/TransitionFilter.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/TransitionFilter.kt` |
| `shared` | `com/music/bitchord/playback/smart/AnalysisLog.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/AnalysisLog.kt` |
| `shared` | `com/music/bitchord/playback/smart/AnalysisStore.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/AnalysisStore.kt` |
| `shared` | `com/music/bitchord/playback/smart/AutomixAnalysisSource.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/AutomixAnalysisSource.kt` |
| `shared` | `com/music/bitchord/playback/smart/BeatTracker.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/BeatTracker.kt` |
| `shared` | `com/music/bitchord/playback/smart/MelSpectrogram.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/MelSpectrogram.kt` |
| `shared` | `com/music/bitchord/playback/smart/NativeAnalysisLibrary.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/NativeAnalysisLibrary.kt` |
| `shared` | `com/music/bitchord/playback/smart/TrackAnalysis.kt` | `shared/src/commonMain/kotlin/com/music/bitchord/playback/smart/TrackAnalysis.kt` |
| `shared` | `com/music/bitchord/playback/smart/TrackFeatures.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/TrackFeatures.kt` |
| `shared` | `com/music/bitchord/playback/smart/VocalTracker.kt` | `shared/src/jvmSharedMain/kotlin/com/music/bitchord/playback/smart/VocalTracker.kt` |
| `shared` | `com/my/kizzy/gateway/DiscordWebSocket.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/DiscordWebSocket.kt` |
| `shared` | `com/my/kizzy/gateway/entities/HeartBeat.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/HeartBeat.kt` |
| `shared` | `com/my/kizzy/gateway/entities/Identify.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/Identify.kt` |
| `shared` | `com/my/kizzy/gateway/entities/Payload.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/Payload.kt` |
| `shared` | `com/my/kizzy/gateway/entities/Ready.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/Ready.kt` |
| `shared` | `com/my/kizzy/gateway/entities/Resume.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/Resume.kt` |
| `shared` | `com/my/kizzy/gateway/entities/op/OpCode.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/op/OpCode.kt` |
| `shared` | `com/my/kizzy/gateway/entities/op/OpCodesSerializer.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/op/OpCodesSerializer.kt` |
| `shared` | `com/my/kizzy/gateway/entities/presence/Activity.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/presence/Activity.kt` |
| `shared` | `com/my/kizzy/gateway/entities/presence/Assets.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/presence/Assets.kt` |
| `shared` | `com/my/kizzy/gateway/entities/presence/Metadata.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/presence/Metadata.kt` |
| `shared` | `com/my/kizzy/gateway/entities/presence/Presence.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/presence/Presence.kt` |
| `shared` | `com/my/kizzy/gateway/entities/presence/Timestamps.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/gateway/entities/presence/Timestamps.kt` |
| `shared` | `com/my/kizzy/rpc/ArtworkCache.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/rpc/ArtworkCache.kt` |
| `shared` | `com/my/kizzy/rpc/ExternalAssets.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/rpc/ExternalAssets.kt` |
| `shared` | `com/my/kizzy/rpc/KizzyRPC.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/rpc/KizzyRPC.kt` |
| `shared` | `com/my/kizzy/rpc/RpcImage.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/rpc/RpcImage.kt` |
| `shared` | `com/my/kizzy/rpc/UserInfo.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/rpc/UserInfo.kt` |
| `shared` | `com/my/kizzy/utils/Ext.kt` | `shared/src/jvmSharedMain/kotlin/com/my/kizzy/utils/Ext.kt` |
| `sharedUi` | `com/music/bitchord/playback/PlaybackPosition.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/playback/PlaybackPosition.kt` |
| `sharedUi` | `com/music/bitchord/ui/AppUi.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/AppUi.kt` |
| `sharedUi` | `com/music/bitchord/ui/ForegroundState.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/ForegroundState.kt` |
| `sharedUi` | `com/music/bitchord/ui/LyricsProviderState.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/LyricsProviderState.kt` |
| `sharedUi` | `com/music/bitchord/ui/components/ContextClick.jvm.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/components/ContextClick.jvm.kt` |
| `sharedUi` | `com/music/bitchord/ui/components/LongPressOrigin.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/LongPressOrigin.kt` |
| `sharedUi` | `com/music/bitchord/ui/components/OptimizedHaze.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/OptimizedHaze.kt` |
| `sharedUi` | `com/music/bitchord/ui/components/SearchField.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/SearchField.kt` |
| `sharedUi` | `com/music/bitchord/ui/components/ShelfRow.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/components/ShelfRow.kt` |
| `sharedUi` | `com/music/bitchord/ui/graphics/ArtworkPixels.jvm.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/graphics/ArtworkPixels.jvm.kt` |
| `sharedUi` | `com/music/bitchord/ui/graphics/ArtworkPixels.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/graphics/ArtworkPixels.kt` |
| `sharedUi` | `com/music/bitchord/ui/graphics/ColorUtils.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/graphics/ColorUtils.kt` |
| `sharedUi` | `com/music/bitchord/ui/graphics/PaletteQuantizer.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/graphics/PaletteQuantizer.kt` |
| `sharedUi` | `com/music/bitchord/ui/haptics/Haptics.jvm.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/haptics/Haptics.jvm.kt` |
| `sharedUi` | `com/music/bitchord/ui/haptics/Haptics.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/haptics/Haptics.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/ArtistCredits.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/ArtistCredits.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/ArtworkMeshBackdrop.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/ArtworkMeshBackdrop.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/AudioOutputLabels.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/AudioOutputLabels.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/AudioOutputSheet.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/AudioOutputSheet.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/FrameHeuristics.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/FrameHeuristics.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/ListenTogetherMembersSheet.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/ListenTogetherMembersSheet.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/LyricFocus.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricFocus.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/LyricsOffsetSheet.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricsOffsetSheet.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/LyricsProviderSheet.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricsProviderSheet.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/LyricsShare.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/LyricsShare.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerDock.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerDock.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerDrawer.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerDrawer.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerHost.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerHost.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerHover.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerHover.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerPlatformUi.jvm.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/player/PlayerPlatformUi.jvm.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/PlayerState.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/PlayerState.kt` |
| `sharedUi` | `com/music/bitchord/ui/player/ThinSlider.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/ThinSlider.kt` |
| `sharedUi` | `com/music/bitchord/ui/replay/ReplayCard.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/replay/ReplayCard.kt` |
| `sharedUi` | `com/music/bitchord/ui/theme/ArtworkPalette.kt` | `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/theme/ArtworkPalette.kt` |
| `sharedUi` | `com/music/bitchord/ui/theme/StatusBarIcons.jvm.kt` | `sharedUi/src/jvmMain/kotlin/com/music/bitchord/ui/theme/StatusBarIcons.jvm.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAccounts.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAccounts.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAddon.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAddon.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAnalysisRuntime.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAnalysisRuntime.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAppearanceSettings.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAppearanceSettings.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopArtworkMesh.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopArtworkMesh.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAudioDevices.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioDevices.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAudioPipeline.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioPipeline.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAudioProcessors.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioProcessors.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAudioSink.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioSink.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAudioSpeed.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAudioSpeed.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAutoplay.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAutoplay.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopAwtTray.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopAwtTray.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopBrowserCookies.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopBrowserCookies.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopByteBudgetLru.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopByteBudgetLru.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopCanvas.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvas.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopCanvasBackdrop.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasBackdrop.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopCanvasVideo.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCanvasVideo.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopCodecs.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopCodecs.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopDecodeAhead.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDecodeAhead.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopDiscordIpc.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordIpc.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopDiscordSettings.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDiscordSettings.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopDownloadManager.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDownloadManager.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopDownloadQueue.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopDownloadQueue.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopEmbeddedLyrics.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEmbeddedLyrics.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopEqualizer.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopEqualizer.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopExternalLinks.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopExternalLinks.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopHorizontalScroll.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopHorizontalScroll.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopInnerTubeXStore.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopInnerTubeXStore.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopLicenses.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLicenses.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopLinuxAudioWatcher.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLinuxAudioWatcher.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopListenTogether.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopListenTogether.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopListeningStats.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopListeningStats.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopLocalMusic.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLocalMusic.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopLocalMusicWatcher.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopLocalMusicWatcher.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopMacFrame.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopMacFrame.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopManifestDownload.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopManifestDownload.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopMediaCache.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopMediaCache.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopModules.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopModules.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopMpris.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopMpris.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopOriginalVersion.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopOriginalVersion.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopOverlays.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopOverlays.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPartySync.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPartySync.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPlatform.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlatform.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPlayback.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlayback.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPlaybackTracker.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlaybackTracker.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPlayerSheet.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlayerSheet.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPlayhead.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPlayhead.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPoTokenWebView.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPoTokenWebView.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPreferenceChunks.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPreferenceChunks.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopPresence.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopPresence.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopQrCode.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopQrCode.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRangeStream.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopRangeStream.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopRateConverter.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopRateConverter.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopScrobbleSettings.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopScrobbleSettings.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopScrobbling.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopScrobbling.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSearchClient.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSearchClient.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSecretStore.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSecretStore.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSharedCalls.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSharedCalls.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSleepTimer.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSleepTimer.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopSourceConfig.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopSourceConfig.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopStatusNotifier.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopStatusNotifier.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopStrings.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopStrings.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTempoBuffer.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTempoBuffer.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopThinSlider.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopThinSlider.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTrackAnalyzer.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTrackAnalyzer.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTrackLog.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTrackLog.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTrackMatcher.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTrackMatcher.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionBeatRepeat.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionBeatRepeat.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionEcho.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionEcho.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionFlanger.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionFlanger.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionReverb.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionReverb.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionRide.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionRide.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTransitionTextures.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTransitionTextures.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTranslationSetting.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTranslationSetting.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopTrayMenu.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopTrayMenu.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowBackdrop.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowBackdrop.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowMode.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowMode.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowVisibility.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowVisibility.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowsAudio.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowsAudio.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowsCrypto.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowsCrypto.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowsFrame.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowsFrame.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopWindowsMedia.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopWindowsMedia.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopYouTubeAuth.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopYouTubeAuth.kt` |
| `desktopApp` | `com/music/bitchord/desktop/DesktopYouTubeSession.kt` | `desktopApp/src/main/kotlin/com/music/bitchord/desktop/DesktopYouTubeSession.kt` |
| `desktopApp` | `com/music/bitchord/desktop/secrets/SecretServiceApi.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/secrets/SecretServiceApi.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenu.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenu.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenuEvent.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenuEvent.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenuItem.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenuItem.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenuLayout.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenuLayout.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenuProperties.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenuProperties.java` |
| `desktopApp` | `com/music/bitchord/desktop/tray/DBusMenuShowGroup.java` | `desktopApp/src/main/java/com/music/bitchord/desktop/tray/DBusMenuShowGroup.java` |

</details>

## Runtime Metadata (from `BitChord.cfg`)

- **Main Class**: `com.music.bitchord.desktop.MainKt`
- **Runtime**: JDK 21.0.12.1 (`jpackage.app-version=1.9.35`, `bitchord.version=1.9`)
- **Kotlin Metadata**: `2.3.0` (Kotlin 2.3.20 / stdlib 2.4.10), Compose Multiplatform `1.10.3`, Skiko `0.9.37.4`
- **JVM Options**:
  ```text
  -Djpackage.app-version=1.9.35
  -Dcompose.application.resources.dir=$APPDIR\resources
  -Dcompose.application.configure.swing.globals=true
  -Xms64m
  -Xmx288m
  -XX:+UseG1GC
  -XX:MaxGCPauseMillis=200
  -XX:+ParallelRefProcEnabled
  -XX:MaxMetaspaceSize=192m
  -XX:CompressedClassSpaceSize=48m
  -Xss512k
  -XX:ReservedCodeCacheSize=88m
  -XX:InitialCodeCacheSize=4m
  -XX:MaxDirectMemorySize=96m
  -XX:CICompilerCount=2
  -Dbitchord.version=1.9
  -Dbitchord.listentogether.server=https://api.bitchord.kushagrasingh.in
  -Dskiko.library.path=$APPDIR
  ```
- **Classpath JAR Count**: 136 JARs
