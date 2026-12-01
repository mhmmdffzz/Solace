package com.music.bitchord.ui.player;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\f¨\u0006\u0015",
   d2 = {
         "Lcom/music/bitchord/ui/player/ScrollRun;",
         "",
         "id",
         "",
         "delta",
         "",
         "anchor",
         "<init>",
         "(IFI)V",
         "getId",
         "()I",
         "getDelta",
         "()F",
         "getAnchor",
         "durationMs",
         "getDurationMs",
         "spanMs",
         "getSpanMs",
         "shift",
         "index",
         "sinceMs",
         "sharedUi"
   }
)
final class ScrollRun {
   private final int id;
   private final float delta;
   private final int anchor;

   public ScrollRun(int id, float delta, int anchor) {
      this.id = id;
      this.delta = delta;
      this.anchor = anchor;
   }

   public final int getId() {
      return this.id;
   }

   public final float getDelta() {
      return this.delta;
   }

   public final int getAnchor() {
      return this.anchor;
   }

   public final int getDurationMs() {
      return 120;
   }

   public final float getSpanMs() {
      return 1120.0F;
   }

   public final float shift(int index, float sinceMs) {
      if (this.id != 0 && this.delta != 0.0F) {
         int rows = this.delta > 0.0F ? index - this.anchor : this.anchor - index;
         float t = sinceMs - RangesKt.coerceIn(rows, 0, 4) * 30.0F;
         return this.delta * PlayerLyricsKt.access$lineSpringRemaining(t);
      } else {
         return 0.0F;
      }
   }
}
