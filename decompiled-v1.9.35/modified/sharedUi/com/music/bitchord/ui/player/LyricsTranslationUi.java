package com.music.bitchord.ui.player;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.LyricLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001By\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&¨\u0006(",
   d2 = {
         "Lcom/music/bitchord/ui/player/LyricsTranslationUi;",
         "",
         "displayedLyrics",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "subLines",
         "translationState",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
         "romanizationState",
         "showingTranslation",
         "",
         "showingRomanization",
         "transition",
         "",
         "reduceMotion",
         "status",
         "",
         "toggleTranslation",
         "Lkotlin/Function0;",
         "",
         "toggleRomanization",
         "<init>",
         "(Ljava/util/List;Ljava/util/List;Lcom/music/bitchord/ui/player/LyricsTranslationUiState;Lcom/music/bitchord/ui/player/LyricsTranslationUiState;ZZIZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
         "getDisplayedLyrics",
         "()Ljava/util/List;",
         "getSubLines",
         "getTranslationState",
         "()Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
         "getRomanizationState",
         "getShowingTranslation",
         "()Z",
         "getShowingRomanization",
         "getTransition",
         "()I",
         "getReduceMotion",
         "getStatus",
         "()Ljava/lang/String;",
         "getToggleTranslation",
         "()Lkotlin/jvm/functions/Function0;",
         "getToggleRomanization",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 0)
public final class LyricsTranslationUi {
   @NotNull
   private final List<LyricLine> displayedLyrics;
   @Nullable
   private final List<LyricLine> subLines;
   @NotNull
   private final LyricsTranslationUiState translationState;
   @NotNull
   private final LyricsTranslationUiState romanizationState;
   private final boolean showingTranslation;
   private final boolean showingRomanization;
   private final int transition;
   private final boolean reduceMotion;
   @NotNull
   private final String status;
   @NotNull
   private final Function0<Unit> toggleTranslation;
   @NotNull
   private final Function0<Unit> toggleRomanization;
   public static final int $stable = 8;

   public LyricsTranslationUi(
      @NotNull List<LyricLine> displayedLyrics,
      @Nullable List<LyricLine> subLines,
      @NotNull LyricsTranslationUiState translationState,
      @NotNull LyricsTranslationUiState romanizationState,
      boolean showingTranslation,
      boolean showingRomanization,
      int transition,
      boolean reduceMotion,
      @NotNull String status,
      @NotNull Function0<Unit> toggleTranslation,
      @NotNull Function0<Unit> toggleRomanization
   ) {
      Intrinsics.checkNotNullParameter(displayedLyrics, "displayedLyrics");
      Intrinsics.checkNotNullParameter(translationState, "translationState");
      Intrinsics.checkNotNullParameter(romanizationState, "romanizationState");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(toggleTranslation, "toggleTranslation");
      Intrinsics.checkNotNullParameter(toggleRomanization, "toggleRomanization");
      super();
      this.displayedLyrics = displayedLyrics;
      this.subLines = subLines;
      this.translationState = translationState;
      this.romanizationState = romanizationState;
      this.showingTranslation = showingTranslation;
      this.showingRomanization = showingRomanization;
      this.transition = transition;
      this.reduceMotion = reduceMotion;
      this.status = status;
      this.toggleTranslation = toggleTranslation;
      this.toggleRomanization = toggleRomanization;
   }

   @NotNull
   public final List<LyricLine> getDisplayedLyrics() {
      return this.displayedLyrics;
   }

   @Nullable
   public final List<LyricLine> getSubLines() {
      return this.subLines;
   }

   @NotNull
   public final LyricsTranslationUiState getTranslationState() {
      return this.translationState;
   }

   @NotNull
   public final LyricsTranslationUiState getRomanizationState() {
      return this.romanizationState;
   }

   public final boolean getShowingTranslation() {
      return this.showingTranslation;
   }

   public final boolean getShowingRomanization() {
      return this.showingRomanization;
   }

   public final int getTransition() {
      return this.transition;
   }

   public final boolean getReduceMotion() {
      return this.reduceMotion;
   }

   @NotNull
   public final String getStatus() {
      return this.status;
   }

   @NotNull
   public final Function0<Unit> getToggleTranslation() {
      return this.toggleTranslation;
   }

   @NotNull
   public final Function0<Unit> getToggleRomanization() {
      return this.toggleRomanization;
   }
}
