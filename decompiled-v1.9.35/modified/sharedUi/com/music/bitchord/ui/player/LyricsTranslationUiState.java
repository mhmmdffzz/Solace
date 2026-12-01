package com.music.bitchord.ui.player;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.LyricLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003",
   d2 = {
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
         "",
         "Idle",
         "Loading",
         "Ready",
         "SameLanguage",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Idle;",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Loading;",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Ready;",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$SameLanguage;",
         "sharedUi"
   }
)
public sealed interface LyricsTranslationUiState
   permits LyricsTranslationUiState.Idle,
   LyricsTranslationUiState.Loading,
   LyricsTranslationUiState.Ready,
   LyricsTranslationUiState.SameLanguage {
   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f",
      d2 = {
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Idle;",
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
            "<init>",
            "()V",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "sharedUi"
      }
   )
   @StabilityInferred(parameters = 1)
   final class Idle implements LyricsTranslationUiState {
      @NotNull
      public static final LyricsTranslationUiState.Idle INSTANCE = new LyricsTranslationUiState.Idle();
      public static final int $stable;

      private Idle() {
      }

      @NotNull
      @Override
      public String toString() {
         return "Idle";
      }

      @Override
      public int hashCode() {
         return -1344581498;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         return this == other ? true : other instanceof LyricsTranslationUiState.Idle;
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f",
      d2 = {
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Loading;",
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
            "<init>",
            "()V",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "sharedUi"
      }
   )
   @StabilityInferred(parameters = 1)
   final class Loading implements LyricsTranslationUiState {
      @NotNull
      public static final LyricsTranslationUiState.Loading INSTANCE = new LyricsTranslationUiState.Loading();
      public static final int $stable;

      private Loading() {
      }

      @NotNull
      @Override
      public String toString() {
         return "Loading";
      }

      @Override
      public int hashCode() {
         return 1404943178;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         return this == other ? true : other instanceof LyricsTranslationUiState.Loading;
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013",
      d2 = {
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$Ready;",
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
            "lines",
            "",
            "Lcom/music/bitchord/data/lyrics/LyricLine;",
            "<init>",
            "(Ljava/util/List;)V",
            "getLines",
            "()Ljava/util/List;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "sharedUi"
      }
   )
   @StabilityInferred(parameters = 0)
   final class Ready implements LyricsTranslationUiState {
      @NotNull
      private final List<LyricLine> lines;
      public static final int $stable = 8;

      public Ready(@NotNull List<LyricLine> lines) {
         Intrinsics.checkNotNullParameter(lines, "lines");
         super();
         this.lines = lines;
      }

      @NotNull
      public final List<LyricLine> getLines() {
         return this.lines;
      }

      @NotNull
      public final List<LyricLine> component1() {
         return this.lines;
      }

      @NotNull
      public final LyricsTranslationUiState.Ready copy(@NotNull List<LyricLine> lines) {
         Intrinsics.checkNotNullParameter(lines, "lines");
         return new LyricsTranslationUiState.Ready(lines);
      }

      @NotNull
      @Override
      public String toString() {
         return "Ready(lines=" + this.lines + ")";
      }

      @Override
      public int hashCode() {
         return this.lines.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof LyricsTranslationUiState.Ready var2) ? false : Intrinsics.areEqual(this.lines, var2.lines);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f",
      d2 = {
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState$SameLanguage;",
            "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
            "<init>",
            "()V",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "sharedUi"
      }
   )
   @StabilityInferred(parameters = 1)
   final class SameLanguage implements LyricsTranslationUiState {
      @NotNull
      public static final LyricsTranslationUiState.SameLanguage INSTANCE = new LyricsTranslationUiState.SameLanguage();
      public static final int $stable;

      private SameLanguage() {
      }

      @NotNull
      @Override
      public String toString() {
         return "SameLanguage";
      }

      @Override
      public int hashCode() {
         return -912904048;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         return this == other ? true : other instanceof LyricsTranslationUiState.SameLanguage;
      }
   }
}
