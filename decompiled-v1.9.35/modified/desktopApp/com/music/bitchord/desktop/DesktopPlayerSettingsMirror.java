package com.music.bitchord.desktop;

import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.settings.SmartAnalysis;
import com.music.bitchord.data.settings.TransitionWindow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003J\u0089\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0014\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006:",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPlayerSettingsMirror;",
         "",
         "animatedCanvas",
         "",
         "fullBleedArtwork",
         "legacyMeshGradient",
         "lyricsBlur",
         "syncedLyrics",
         "showNerdStats",
         "smartFadeEnabled",
         "smartAnalysis",
         "Lcom/music/bitchord/data/settings/SmartAnalysis;",
         "smartMixInProgress",
         "smartTransitionWindow",
         "Lcom/music/bitchord/data/settings/TransitionWindow;",
         "lyricsSourceOrder",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "volume",
         "",
         "<init>",
         "(ZZZZZZZLcom/music/bitchord/data/settings/SmartAnalysis;ZLcom/music/bitchord/data/settings/TransitionWindow;Ljava/util/List;F)V",
         "getAnimatedCanvas",
         "()Z",
         "getFullBleedArtwork",
         "getLegacyMeshGradient",
         "getLyricsBlur",
         "getSyncedLyrics",
         "getShowNerdStats",
         "getSmartFadeEnabled",
         "getSmartAnalysis",
         "()Lcom/music/bitchord/data/settings/SmartAnalysis;",
         "getSmartMixInProgress",
         "getSmartTransitionWindow",
         "()Lcom/music/bitchord/data/settings/TransitionWindow;",
         "getLyricsSourceOrder",
         "()Ljava/util/List;",
         "getVolume",
         "()F",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "component10",
         "component11",
         "component12",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "desktopApp"
   }
)
final class DesktopPlayerSettingsMirror {
   private final boolean animatedCanvas;
   private final boolean fullBleedArtwork;
   private final boolean legacyMeshGradient;
   private final boolean lyricsBlur;
   private final boolean syncedLyrics;
   private final boolean showNerdStats;
   private final boolean smartFadeEnabled;
   @NotNull
   private final SmartAnalysis smartAnalysis;
   private final boolean smartMixInProgress;
   @Nullable
   private final TransitionWindow smartTransitionWindow;
   @NotNull
   private final List<LyricsSource> lyricsSourceOrder;
   private final float volume;

   public DesktopPlayerSettingsMirror(
      boolean animatedCanvas,
      boolean fullBleedArtwork,
      boolean legacyMeshGradient,
      boolean lyricsBlur,
      boolean syncedLyrics,
      boolean showNerdStats,
      boolean smartFadeEnabled,
      @NotNull SmartAnalysis smartAnalysis,
      boolean smartMixInProgress,
      @Nullable TransitionWindow smartTransitionWindow,
      @NotNull List<? extends LyricsSource> lyricsSourceOrder,
      float volume
   ) {
      Intrinsics.checkNotNullParameter(smartAnalysis, "smartAnalysis");
      Intrinsics.checkNotNullParameter(lyricsSourceOrder, "lyricsSourceOrder");
      super();
      this.animatedCanvas = animatedCanvas;
      this.fullBleedArtwork = fullBleedArtwork;
      this.legacyMeshGradient = legacyMeshGradient;
      this.lyricsBlur = lyricsBlur;
      this.syncedLyrics = syncedLyrics;
      this.showNerdStats = showNerdStats;
      this.smartFadeEnabled = smartFadeEnabled;
      this.smartAnalysis = smartAnalysis;
      this.smartMixInProgress = smartMixInProgress;
      this.smartTransitionWindow = smartTransitionWindow;
      this.lyricsSourceOrder = lyricsSourceOrder;
      this.volume = volume;
   }

   public final boolean getAnimatedCanvas() {
      return this.animatedCanvas;
   }

   public final boolean getFullBleedArtwork() {
      return this.fullBleedArtwork;
   }

   public final boolean getLegacyMeshGradient() {
      return this.legacyMeshGradient;
   }

   public final boolean getLyricsBlur() {
      return this.lyricsBlur;
   }

   public final boolean getSyncedLyrics() {
      return this.syncedLyrics;
   }

   public final boolean getShowNerdStats() {
      return this.showNerdStats;
   }

   public final boolean getSmartFadeEnabled() {
      return this.smartFadeEnabled;
   }

   @NotNull
   public final SmartAnalysis getSmartAnalysis() {
      return this.smartAnalysis;
   }

   public final boolean getSmartMixInProgress() {
      return this.smartMixInProgress;
   }

   @Nullable
   public final TransitionWindow getSmartTransitionWindow() {
      return this.smartTransitionWindow;
   }

   @NotNull
   public final List<LyricsSource> getLyricsSourceOrder() {
      return this.lyricsSourceOrder;
   }

   public final float getVolume() {
      return this.volume;
   }

   public final boolean component1() {
      return this.animatedCanvas;
   }

   public final boolean component2() {
      return this.fullBleedArtwork;
   }

   public final boolean component3() {
      return this.legacyMeshGradient;
   }

   public final boolean component4() {
      return this.lyricsBlur;
   }

   public final boolean component5() {
      return this.syncedLyrics;
   }

   public final boolean component6() {
      return this.showNerdStats;
   }

   public final boolean component7() {
      return this.smartFadeEnabled;
   }

   @NotNull
   public final SmartAnalysis component8() {
      return this.smartAnalysis;
   }

   public final boolean component9() {
      return this.smartMixInProgress;
   }

   @Nullable
   public final TransitionWindow component10() {
      return this.smartTransitionWindow;
   }

   @NotNull
   public final List<LyricsSource> component11() {
      return this.lyricsSourceOrder;
   }

   public final float component12() {
      return this.volume;
   }

   @NotNull
   public final DesktopPlayerSettingsMirror copy(
      boolean animatedCanvas,
      boolean fullBleedArtwork,
      boolean legacyMeshGradient,
      boolean lyricsBlur,
      boolean syncedLyrics,
      boolean showNerdStats,
      boolean smartFadeEnabled,
      @NotNull SmartAnalysis smartAnalysis,
      boolean smartMixInProgress,
      @Nullable TransitionWindow smartTransitionWindow,
      @NotNull List<? extends LyricsSource> lyricsSourceOrder,
      float volume
   ) {
      Intrinsics.checkNotNullParameter(smartAnalysis, "smartAnalysis");
      Intrinsics.checkNotNullParameter(lyricsSourceOrder, "lyricsSourceOrder");
      return new DesktopPlayerSettingsMirror(
         animatedCanvas,
         fullBleedArtwork,
         legacyMeshGradient,
         lyricsBlur,
         syncedLyrics,
         showNerdStats,
         smartFadeEnabled,
         smartAnalysis,
         smartMixInProgress,
         smartTransitionWindow,
         lyricsSourceOrder,
         volume
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopPlayerSettingsMirror(animatedCanvas="
         + this.animatedCanvas
         + ", fullBleedArtwork="
         + this.fullBleedArtwork
         + ", legacyMeshGradient="
         + this.legacyMeshGradient
         + ", lyricsBlur="
         + this.lyricsBlur
         + ", syncedLyrics="
         + this.syncedLyrics
         + ", showNerdStats="
         + this.showNerdStats
         + ", smartFadeEnabled="
         + this.smartFadeEnabled
         + ", smartAnalysis="
         + this.smartAnalysis
         + ", smartMixInProgress="
         + this.smartMixInProgress
         + ", smartTransitionWindow="
         + this.smartTransitionWindow
         + ", lyricsSourceOrder="
         + this.lyricsSourceOrder
         + ", volume="
         + this.volume
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Boolean.hashCode(this.animatedCanvas);
      result = result * 31 + Boolean.hashCode(this.fullBleedArtwork);
      result = result * 31 + Boolean.hashCode(this.legacyMeshGradient);
      result = result * 31 + Boolean.hashCode(this.lyricsBlur);
      result = result * 31 + Boolean.hashCode(this.syncedLyrics);
      result = result * 31 + Boolean.hashCode(this.showNerdStats);
      result = result * 31 + Boolean.hashCode(this.smartFadeEnabled);
      result = result * 31 + this.smartAnalysis.hashCode();
      result = result * 31 + Boolean.hashCode(this.smartMixInProgress);
      result = result * 31 + (this.smartTransitionWindow == null ? 0 : this.smartTransitionWindow.hashCode());
      result = result * 31 + this.lyricsSourceOrder.hashCode();
      return result * 31 + Float.hashCode(this.volume);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopPlayerSettingsMirror var2)) {
         return false;
      } else if (this.animatedCanvas != var2.animatedCanvas) {
         return false;
      } else if (this.fullBleedArtwork != var2.fullBleedArtwork) {
         return false;
      } else if (this.legacyMeshGradient != var2.legacyMeshGradient) {
         return false;
      } else if (this.lyricsBlur != var2.lyricsBlur) {
         return false;
      } else if (this.syncedLyrics != var2.syncedLyrics) {
         return false;
      } else if (this.showNerdStats != var2.showNerdStats) {
         return false;
      } else if (this.smartFadeEnabled != var2.smartFadeEnabled) {
         return false;
      } else if (!Intrinsics.areEqual(this.smartAnalysis, var2.smartAnalysis)) {
         return false;
      } else if (this.smartMixInProgress != var2.smartMixInProgress) {
         return false;
      } else if (!Intrinsics.areEqual(this.smartTransitionWindow, var2.smartTransitionWindow)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lyricsSourceOrder, var2.lyricsSourceOrder) ? false : Float.compare(this.volume, var2.volume) == 0;
      }
   }
}
