package com.music.bitchord.ui.player;

import kotlin.Metadata;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016",
   d2 = {
         "Lcom/music/bitchord/ui/player/SleeveLayer;",
         "",
         "scale",
         "",
         "cx",
         "cy",
         "opacity",
         "spin",
         "orbit",
         "track",
         "start",
         "<init>",
         "(FFFFFFFF)V",
         "getScale",
         "()F",
         "getCx",
         "getCy",
         "getOpacity",
         "getSpin",
         "getOrbit",
         "getTrack",
         "getStart",
         "sharedUi"
   }
)
final class SleeveLayer {
   private final float scale;
   private final float cx;
   private final float cy;
   private final float opacity;
   private final float spin;
   private final float orbit;
   private final float track;
   private final float start;

   public SleeveLayer(float scale, float cx, float cy, float opacity, float spin, float orbit, float track, float start) {
      this.scale = scale;
      this.cx = cx;
      this.cy = cy;
      this.opacity = opacity;
      this.spin = spin;
      this.orbit = orbit;
      this.track = track;
      this.start = start;
   }

   public final float getScale() {
      return this.scale;
   }

   public final float getCx() {
      return this.cx;
   }

   public final float getCy() {
      return this.cy;
   }

   public final float getOpacity() {
      return this.opacity;
   }

   public final float getSpin() {
      return this.spin;
   }

   public final float getOrbit() {
      return this.orbit;
   }

   public final float getTrack() {
      return this.track;
   }

   public final float getStart() {
      return this.start;
   }
}
