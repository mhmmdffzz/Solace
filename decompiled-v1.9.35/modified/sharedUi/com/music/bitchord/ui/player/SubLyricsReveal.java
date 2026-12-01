package com.music.bitchord.ui.player;

import androidx.compose.runtime.State;
import com.music.bitchord.data.lyrics.LyricLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010",
   d2 = {
         "Lcom/music/bitchord/ui/player/SubLyricsReveal;",
         "",
         "progress",
         "Landroidx/compose/runtime/State;",
         "",
         "lines",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "<init>",
         "(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V",
         "getProgress",
         "()Landroidx/compose/runtime/State;",
         "getLines",
         "()Ljava/util/List;",
         "lines$delegate",
         "Landroidx/compose/runtime/State;",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerLyrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerLyrics.kt\ncom/music/bitchord/ui/player/SubLyricsReveal\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3547:1\n85#2:3548\n*S KotlinDebug\n*F\n+ 1 PlayerLyrics.kt\ncom/music/bitchord/ui/player/SubLyricsReveal\n*L\n3008#1:3548\n*E\n"
)
final class SubLyricsReveal {
   @NotNull
   private final State<Float> progress;
   @NotNull
   private final State lines$delegate;

   public SubLyricsReveal(@NotNull State<Float> progress, @NotNull State<? extends List<LyricLine>> lines) {
      Intrinsics.checkNotNullParameter(progress, "progress");
      Intrinsics.checkNotNullParameter(lines, "lines");
      super();
      this.progress = progress;
      this.lines$delegate = lines;
   }

   @NotNull
   public final State<Float> getProgress() {
      return this.progress;
   }

   @Nullable
   public final List<LyricLine> getLines() {
      State $this$getValue$iv = this.lines$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<LyricLine>)$this$getValue$iv.getValue();
   }
}
