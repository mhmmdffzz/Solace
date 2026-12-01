package com.music.bitchord.ui.player;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006!",
   d2 = {
         "Lcom/music/bitchord/ui/player/TranslationParticle;",
         "",
         "anchor",
         "Landroidx/compose/ui/geometry/Offset;",
         "drift",
         "radius",
         "",
         "delay",
         "<init>",
         "(JJFFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getAnchor-F1C5BW0",
         "()J",
         "J",
         "getDrift-F1C5BW0",
         "getRadius",
         "()F",
         "getDelay",
         "component1",
         "component1-F1C5BW0",
         "component2",
         "component2-F1C5BW0",
         "component3",
         "component4",
         "copy",
         "copy-jyLRC_s",
         "(JJFF)Lcom/music/bitchord/ui/player/TranslationParticle;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "sharedUi"
   }
)
final class TranslationParticle {
   private final long anchor;
   private final long drift;
   private final float radius;
   private final float delay;

   private TranslationParticle(long anchor, long drift, float radius, float delay) {
      this.anchor = anchor;
      this.drift = drift;
      this.radius = radius;
      this.delay = delay;
   }

   public final long getAnchor_F1C5BW0/* $VF was: getAnchor-F1C5BW0 */() {
      return this.anchor;
   }

   public final long getDrift_F1C5BW0/* $VF was: getDrift-F1C5BW0 */() {
      return this.drift;
   }

   public final float getRadius() {
      return this.radius;
   }

   public final float getDelay() {
      return this.delay;
   }

   public final long component1_F1C5BW0/* $VF was: component1-F1C5BW0 */() {
      return this.anchor;
   }

   public final long component2_F1C5BW0/* $VF was: component2-F1C5BW0 */() {
      return this.drift;
   }

   public final float component3() {
      return this.radius;
   }

   public final float component4() {
      return this.delay;
   }

   @NotNull
   public final TranslationParticle copy_jyLRC_s/* $VF was: copy-jyLRC_s */(long anchor, long drift, float radius, float delay) {
      return new TranslationParticle(anchor, drift, radius, delay, null);
   }

   @NotNull
   @Override
   public String toString() {
      return "TranslationParticle(anchor="
         + Offset.toString_impl/* $VF was: toString-impl */(this.anchor)
         + ", drift="
         + Offset.toString_impl/* $VF was: toString-impl */(this.drift)
         + ", radius="
         + this.radius
         + ", delay="
         + this.delay
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Offset.hashCode_impl/* $VF was: hashCode-impl */(this.anchor);
      result = result * 31 + Offset.hashCode_impl/* $VF was: hashCode-impl */(this.drift);
      result = result * 31 + Float.hashCode(this.radius);
      return result * 31 + Float.hashCode(this.delay);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TranslationParticle var2)) {
         return false;
      } else if (!Offset.equals_impl0/* $VF was: equals-impl0 */(this.anchor, var2.anchor)) {
         return false;
      } else if (!Offset.equals_impl0/* $VF was: equals-impl0 */(this.drift, var2.drift)) {
         return false;
      } else {
         return Float.compare(this.radius, var2.radius) != 0 ? false : Float.compare(this.delay, var2.delay) == 0;
      }
   }
}
