package com.music.bitchord.ui.player;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001d",
   d2 = {
         "Lcom/music/bitchord/ui/player/MeshMass;",
         "",
         "color",
         "Landroidx/compose/ui/graphics/Color;",
         "x",
         "",
         "y",
         "<init>",
         "(JFFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getColor-0d7_KjU",
         "()J",
         "J",
         "getX",
         "()F",
         "getY",
         "component1",
         "component1-0d7_KjU",
         "component2",
         "component3",
         "copy",
         "copy-ek8zF_U",
         "(JFF)Lcom/music/bitchord/ui/player/MeshMass;",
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
@Immutable
public final class MeshMass {
   private final long color;
   private final float x;
   private final float y;
   public static final int $stable;

   private MeshMass(long color, float x, float y) {
      this.color = color;
      this.x = x;
      this.y = y;
   }

   public final long getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */() {
      return this.color;
   }

   public final float getX() {
      return this.x;
   }

   public final float getY() {
      return this.y;
   }

   public final long component1_0d7_KjU/* $VF was: component1-0d7_KjU */() {
      return this.color;
   }

   public final float component2() {
      return this.x;
   }

   public final float component3() {
      return this.y;
   }

   @NotNull
   public final MeshMass copy_ek8zF_U/* $VF was: copy-ek8zF_U */(long color, float x, float y) {
      return new MeshMass(color, x, y, null);
   }

   @NotNull
   @Override
   public String toString() {
      return "MeshMass(color=" + Color.toString_impl/* $VF was: toString-impl */(this.color) + ", x=" + this.x + ", y=" + this.y + ")";
   }

   @Override
   public int hashCode() {
      int result = Color.hashCode_impl/* $VF was: hashCode-impl */(this.color);
      result = result * 31 + Float.hashCode(this.x);
      return result * 31 + Float.hashCode(this.y);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MeshMass var2)) {
         return false;
      } else if (!Color.equals_impl0/* $VF was: equals-impl0 */(this.color, var2.color)) {
         return false;
      } else {
         return Float.compare(this.x, var2.x) != 0 ? false : Float.compare(this.y, var2.y) == 0;
      }
   }
}
