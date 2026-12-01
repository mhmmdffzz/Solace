package com.music.bitchord.ui.player;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000e",
   d2 = {
         "Lcom/music/bitchord/ui/player/PlayerAudioPulse;",
         "",
         "<init>",
         "()V",
         "value",
         "",
         "level",
         "getLevel",
         "()F",
         "bass",
         "getBass",
         "publish",
         "",
         "silence",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 0)
public final class PlayerAudioPulse {
   @NotNull
   public static final PlayerAudioPulse INSTANCE = new PlayerAudioPulse();
   private static volatile float level;
   private static volatile float bass;
   public static final int $stable = 8;

   private PlayerAudioPulse() {
   }

   public final float getLevel() {
      return level;
   }

   public final float getBass() {
      return bass;
   }

   public final void publish(float level, float bass) {
      PlayerAudioPulse.level = RangesKt.coerceIn(level, 0.0F, 1.0F);
      PlayerAudioPulse.bass = RangesKt.coerceIn(bass, 0.0F, 1.0F);
   }

   public final void silence() {
      this.publish(0.0F, 0.0F);
   }
}
