package com.music.bitchord.ui.player;

import kotlin.Metadata;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f",
   d2 = {
         "Lcom/music/bitchord/ui/player/LandscapeDockPose;",
         "",
         "left",
         "",
         "top",
         "scale",
         "<init>",
         "(FFF)V",
         "getLeft",
         "()F",
         "getTop",
         "getScale",
         "sharedUi"
   }
)
final class LandscapeDockPose {
   private final float left;
   private final float top;
   private final float scale;

   public LandscapeDockPose(float left, float top, float scale) {
      this.left = left;
      this.top = top;
      this.scale = scale;
   }

   public final float getLeft() {
      return this.left;
   }

   public final float getTop() {
      return this.top;
   }

   public final float getScale() {
      return this.scale;
   }
}
