package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.settings.AudioQuality;
import com.music.bitchord.data.settings.LastPlayerScreen;
import com.music.bitchord.data.settings.MixBlend;
import com.music.bitchord.data.settings.SmartAnalysis;
import com.music.bitchord.data.settings.TransitionWindow;
import com.music.bitchord.ui.player.PlayerSettingsSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u001fH\u0016J\u0010\u0010W\u001a\u00020U2\u0006\u0010V\u001a\u00020*H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000eR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000eR \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000eR\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000eR\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000eR\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000eR\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u000eR\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u000eR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u000eR\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u000eR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u000eR\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u000eR\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u000eR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u000eR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u000eR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u000eR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\f0\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u001dR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u000eR\u000e\u0010X\u001a\u00020NX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020NX\u0082T¢\u0006\u0002\n\u0000¨\u0006Z",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPlayerSettings;",
         "Lcom/music/bitchord/ui/player/PlayerSettingsSource;",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "getPersistence",
         "()Lcom/music/bitchord/desktop/DesktopPersistence;",
         "persistence$delegate",
         "Lkotlin/Lazy;",
         "animatedCanvas",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "getAnimatedCanvas",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "audioQualityCellular",
         "Lcom/music/bitchord/data/settings/AudioQuality;",
         "getAudioQualityCellular",
         "audioQualityWifi",
         "getAudioQualityWifi",
         "canvasOverCellular",
         "getCanvasOverCellular",
         "fullBleedArtwork",
         "getFullBleedArtwork",
         "hideSongStatus",
         "getHideSongStatus",
         "hideVolumeBar",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getHideVolumeBar",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "lastPlayerScreen",
         "Lcom/music/bitchord/data/settings/LastPlayerScreen;",
         "getLastPlayerScreen",
         "legacyMeshGradient",
         "getLegacyMeshGradient",
         "lyricsBlur",
         "getLyricsBlur",
         "lyricsInBackground",
         "getLyricsInBackground",
         "lyricsClassic",
         "getLyricsClassic",
         "lyricsOffsetMs",
         "",
         "getLyricsOffsetMs",
         "lyricsSourceOrder",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "getLyricsSourceOrder",
         "meteredConnection",
         "getMeteredConnection",
         "preferUsbDac",
         "getPreferUsbDac",
         "prioritizeSpotifyCanvas",
         "getPrioritizeSpotifyCanvas",
         "reduceAnimation",
         "getReduceAnimation",
         "reduceDynamicBlur",
         "getReduceDynamicBlur",
         "showNerdStats",
         "getShowNerdStats",
         "smartAnalysis",
         "Lcom/music/bitchord/data/settings/SmartAnalysis;",
         "getSmartAnalysis",
         "smartFadeEnabled",
         "getSmartFadeEnabled",
         "smartMixInProgress",
         "getSmartMixInProgress",
         "smartMixBlend",
         "Lcom/music/bitchord/data/settings/MixBlend;",
         "getSmartMixBlend",
         "smartTransitionWindow",
         "Lcom/music/bitchord/data/settings/TransitionWindow;",
         "getSmartTransitionWindow",
         "spotifyCanvasAutoHide",
         "getSpotifyCanvasAutoHide",
         "syncedLyrics",
         "getSyncedLyrics",
         "translationLanguage",
         "",
         "getTranslationLanguage",
         "turntableArt",
         "getTurntableArt",
         "versionAlignmentInProgress",
         "getVersionAlignmentInProgress",
         "setLastPlayerScreen",
         "",
         "value",
         "setLyricsOffsetMs",
         "KEY_LAST_SCREEN",
         "KEY_LYRICS_OFFSET",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopPlayerHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerHost.kt\ncom/music/bitchord/desktop/DesktopPlayerSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"
)
public final class DesktopPlayerSettings implements PlayerSettingsSource {
   @NotNull
   public static final DesktopPlayerSettings INSTANCE = new DesktopPlayerSettings();
   @NotNull
   private static final Lazy persistence$delegate = LazyKt.lazy(DesktopPlayerSettings::persistence_delegate$lambda$0);
   @NotNull
   private static final MutableStateFlow<Boolean> animatedCanvas = StateFlowKt.MutableStateFlow(true);
   @NotNull
   private static final MutableStateFlow<AudioQuality> audioQualityCellular = StateFlowKt.MutableStateFlow(AudioQuality.LOSSLESS);
   @NotNull
   private static final MutableStateFlow<AudioQuality> audioQualityWifi = StateFlowKt.MutableStateFlow(AudioQuality.LOSSLESS);
   @NotNull
   private static final MutableStateFlow<Boolean> canvasOverCellular = StateFlowKt.MutableStateFlow(true);
   @NotNull
   private static final MutableStateFlow<Boolean> fullBleedArtwork = StateFlowKt.MutableStateFlow(false);
   @NotNull
   private static final MutableStateFlow<Boolean> hideSongStatus = StateFlowKt.MutableStateFlow(false);
   @NotNull
   private static final StateFlow<Boolean> hideVolumeBar = DesktopAppearanceSettings.INSTANCE.getHideVolumeBar();
   @NotNull
   private static final MutableStateFlow<LastPlayerScreen> lastPlayerScreen;
   @NotNull
   private static final MutableStateFlow<Boolean> legacyMeshGradient;
   @NotNull
   private static final MutableStateFlow<Boolean> lyricsBlur;
   @NotNull
   private static final MutableStateFlow<Boolean> lyricsInBackground;
   @NotNull
   private static final StateFlow<Boolean> lyricsClassic;
   @NotNull
   private static final MutableStateFlow<Integer> lyricsOffsetMs;
   @NotNull
   private static final MutableStateFlow<List<LyricsSource>> lyricsSourceOrder;
   @NotNull
   private static final MutableStateFlow<Boolean> meteredConnection;
   @NotNull
   private static final MutableStateFlow<Boolean> preferUsbDac;
   @NotNull
   private static final MutableStateFlow<Boolean> prioritizeSpotifyCanvas;
   @NotNull
   private static final MutableStateFlow<Boolean> reduceAnimation;
   @NotNull
   private static final MutableStateFlow<Boolean> reduceDynamicBlur;
   @NotNull
   private static final MutableStateFlow<Boolean> showNerdStats;
   @NotNull
   private static final MutableStateFlow<SmartAnalysis> smartAnalysis;
   @NotNull
   private static final MutableStateFlow<Boolean> smartFadeEnabled;
   @NotNull
   private static final MutableStateFlow<Boolean> smartMixInProgress;
   @NotNull
   private static final MutableStateFlow<MixBlend> smartMixBlend;
   @NotNull
   private static final MutableStateFlow<TransitionWindow> smartTransitionWindow;
   @NotNull
   private static final MutableStateFlow<Boolean> spotifyCanvasAutoHide;
   @NotNull
   private static final MutableStateFlow<Boolean> syncedLyrics;
   @NotNull
   private static final MutableStateFlow<String> translationLanguage;
   @NotNull
   private static final StateFlow<Boolean> turntableArt;
   @NotNull
   private static final MutableStateFlow<Boolean> versionAlignmentInProgress;
   @NotNull
   private static final String KEY_LAST_SCREEN = "last_player_screen";
   @NotNull
   private static final String KEY_LYRICS_OFFSET = "lyrics_offset_ms";
   public static final int $stable;

   private DesktopPlayerSettings() {
   }

   private final DesktopPersistence getPersistence() {
      Lazy var1 = persistence$delegate;
      return (DesktopPersistence)var1.getValue();
   }

   @NotNull
   public MutableStateFlow<Boolean> getAnimatedCanvas() {
      return animatedCanvas;
   }

   @NotNull
   public MutableStateFlow<AudioQuality> getAudioQualityCellular() {
      return audioQualityCellular;
   }

   @NotNull
   public MutableStateFlow<AudioQuality> getAudioQualityWifi() {
      return audioQualityWifi;
   }

   @NotNull
   public MutableStateFlow<Boolean> getCanvasOverCellular() {
      return canvasOverCellular;
   }

   @NotNull
   public MutableStateFlow<Boolean> getFullBleedArtwork() {
      return fullBleedArtwork;
   }

   @NotNull
   public MutableStateFlow<Boolean> getHideSongStatus() {
      return hideSongStatus;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getHideVolumeBar() {
      return hideVolumeBar;
   }

   @NotNull
   public MutableStateFlow<LastPlayerScreen> getLastPlayerScreen() {
      return lastPlayerScreen;
   }

   @NotNull
   public MutableStateFlow<Boolean> getLegacyMeshGradient() {
      return legacyMeshGradient;
   }

   @NotNull
   public MutableStateFlow<Boolean> getLyricsBlur() {
      return lyricsBlur;
   }

   @NotNull
   public MutableStateFlow<Boolean> getLyricsInBackground() {
      return lyricsInBackground;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getLyricsClassic() {
      return lyricsClassic;
   }

   @NotNull
   public MutableStateFlow<Integer> getLyricsOffsetMs() {
      return lyricsOffsetMs;
   }

   @NotNull
   public MutableStateFlow<List<LyricsSource>> getLyricsSourceOrder() {
      return lyricsSourceOrder;
   }

   @NotNull
   public MutableStateFlow<Boolean> getMeteredConnection() {
      return meteredConnection;
   }

   @NotNull
   public MutableStateFlow<Boolean> getPreferUsbDac() {
      return preferUsbDac;
   }

   @NotNull
   public MutableStateFlow<Boolean> getPrioritizeSpotifyCanvas() {
      return prioritizeSpotifyCanvas;
   }

   @NotNull
   public MutableStateFlow<Boolean> getReduceAnimation() {
      return reduceAnimation;
   }

   @NotNull
   public MutableStateFlow<Boolean> getReduceDynamicBlur() {
      return reduceDynamicBlur;
   }

   @NotNull
   public MutableStateFlow<Boolean> getShowNerdStats() {
      return showNerdStats;
   }

   @NotNull
   public MutableStateFlow<SmartAnalysis> getSmartAnalysis() {
      return smartAnalysis;
   }

   @NotNull
   public MutableStateFlow<Boolean> getSmartFadeEnabled() {
      return smartFadeEnabled;
   }

   @NotNull
   public MutableStateFlow<Boolean> getSmartMixInProgress() {
      return smartMixInProgress;
   }

   @NotNull
   public MutableStateFlow<MixBlend> getSmartMixBlend() {
      return smartMixBlend;
   }

   @NotNull
   public MutableStateFlow<TransitionWindow> getSmartTransitionWindow() {
      return smartTransitionWindow;
   }

   @NotNull
   public MutableStateFlow<Boolean> getSpotifyCanvasAutoHide() {
      return spotifyCanvasAutoHide;
   }

   @NotNull
   public MutableStateFlow<Boolean> getSyncedLyrics() {
      return syncedLyrics;
   }

   @NotNull
   public MutableStateFlow<String> getTranslationLanguage() {
      return translationLanguage;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getTurntableArt() {
      return turntableArt;
   }

   @NotNull
   public MutableStateFlow<Boolean> getVersionAlignmentInProgress() {
      return versionAlignmentInProgress;
   }

   @Override
   public void setLastPlayerScreen(@NotNull LastPlayerScreen value) {
      Intrinsics.checkNotNullParameter(value, "value");
      this.getLastPlayerScreen().setValue(value);
      this.getPersistence().saveString("last_player_screen", value.name());
   }

   @Override
   public void setLyricsOffsetMs(int value) {
      int clamped = RangesKt.coerceIn(value, -5000, 5000);
      this.getLyricsOffsetMs().setValue(clamped);
      this.getPersistence().saveInt("lyrics_offset_ms", clamped);
   }

   private static final DesktopPersistence persistence_delegate$lambda$0() {
      return new DesktopPersistence();
   }

   static {
      DesktopPlayerSettings var0 = INSTANCE;

      DesktopPlayerSettings $this$lastPlayerScreen_u24lambda_u240;
      try {
         $this$lastPlayerScreen_u24lambda_u240 = var0;
         int var2/* $VF was: $i$a$-runCatching-DesktopPlayerSettings$lastPlayerScreen$1 */ = 0;
         $this$lastPlayerScreen_u24lambda_u240 = (DesktopPlayerSettings)Result.constructor_impl/* $VF was: constructor-impl */(
            LastPlayerScreen.valueOf($this$lastPlayerScreen_u24lambda_u240.getPersistence().string("last_player_screen", "MAIN"))
         );
      } catch (Throwable var3) {
         $this$lastPlayerScreen_u24lambda_u240 = (DesktopPlayerSettings)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var3));
      }

      Object var4 = $this$lastPlayerScreen_u24lambda_u240;
      LastPlayerScreen var6 = LastPlayerScreen.MAIN;
      lastPlayerScreen = StateFlowKt.MutableStateFlow((LastPlayerScreen)(Result.isFailure_impl/* $VF was: isFailure-impl */(var4) ? var6 : var4));
      legacyMeshGradient = StateFlowKt.MutableStateFlow(false);
      lyricsBlur = StateFlowKt.MutableStateFlow(true);
      lyricsInBackground = DesktopLyricsBackgroundSetting.INSTANCE.getEnabled();
      lyricsClassic = DesktopAppearanceSettings.INSTANCE.getLyricsClassic();
      lyricsOffsetMs = StateFlowKt.MutableStateFlow(RangesKt.coerceIn(INSTANCE.getPersistence().int("lyrics_offset_ms", 0), -5000, 5000));
      lyricsSourceOrder = StateFlowKt.MutableStateFlow(LyricsSource.Companion.getOffered());
      meteredConnection = StateFlowKt.MutableStateFlow(false);
      preferUsbDac = StateFlowKt.MutableStateFlow(false);
      prioritizeSpotifyCanvas = StateFlowKt.MutableStateFlow(false);
      reduceAnimation = StateFlowKt.MutableStateFlow(false);
      reduceDynamicBlur = StateFlowKt.MutableStateFlow(false);
      showNerdStats = StateFlowKt.MutableStateFlow(false);
      smartAnalysis = StateFlowKt.MutableStateFlow(new SmartAnalysis(null, null, 3, null));
      smartFadeEnabled = StateFlowKt.MutableStateFlow(false);
      smartMixInProgress = StateFlowKt.MutableStateFlow(false);
      smartMixBlend = StateFlowKt.MutableStateFlow(null);
      smartTransitionWindow = StateFlowKt.MutableStateFlow(null);
      spotifyCanvasAutoHide = StateFlowKt.MutableStateFlow(true);
      syncedLyrics = StateFlowKt.MutableStateFlow(true);
      translationLanguage = StateFlowKt.MutableStateFlow("");
      turntableArt = DesktopAppearanceSettings.INSTANCE.getTurntableArt();
      versionAlignmentInProgress = StateFlowKt.MutableStateFlow(false);
      $stable = 8;
   }
}
