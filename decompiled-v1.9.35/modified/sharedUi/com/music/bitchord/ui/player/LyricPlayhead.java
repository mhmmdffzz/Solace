package com.music.bitchord.ui.player;

import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.music.bitchord.playback.PlaybackPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011",
   d2 = {
         "Lcom/music/bitchord/ui/player/LyricPlayhead;",
         "",
         "position",
         "Lcom/music/bitchord/playback/PlaybackPosition;",
         "offsetMs",
         "Landroidx/compose/runtime/State;",
         "",
         "<init>",
         "(Lcom/music/bitchord/playback/PlaybackPosition;Landroidx/compose/runtime/State;)V",
         "positionMs",
         "",
         "getPositionMs",
         "()J",
         "sampledAtNanos",
         "getSampledAtNanos",
         "discontinuity",
         "getDiscontinuity",
         "sharedUi"
   }
)
@Stable
public final class LyricPlayhead {
   @NotNull
   private final PlaybackPosition position;
   @NotNull
   private final State<Integer> offsetMs;
   public static final int $stable;

   public LyricPlayhead(@NotNull PlaybackPosition position, @NotNull State<Integer> offsetMs) {
      Intrinsics.checkNotNullParameter(position, "position");
      Intrinsics.checkNotNullParameter(offsetMs, "offsetMs");
      super();
      this.position = position;
      this.offsetMs = offsetMs;
   }

   public final long getPositionMs() {
      return PlayerLyricsKt.adjustedLyricsPosition(this.position.getPositionMs(), this.offsetMs.getValue().intValue());
   }

   public final long getSampledAtNanos() {
      return this.position.getSampledAtNanos();
   }

   public final long getDiscontinuity() {
      return (long)this.position.getSeeks() << 32 | this.offsetMs.getValue().intValue() & 4294967295L;
   }
}
