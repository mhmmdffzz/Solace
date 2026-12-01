package com.music.bitchord.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/ui/components/LibraryGridSpec;",
         "",
         "columns",
         "",
         "cardWidth",
         "Landroidx/compose/ui/unit/Dp;",
         "<init>",
         "(IFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getColumns",
         "()I",
         "getCardWidth-D9Ej5fM",
         "()F",
         "F",
         "component1",
         "component2",
         "component2-D9Ej5fM",
         "copy",
         "copy-3ABfNKs",
         "(IF)Lcom/music/bitchord/ui/components/LibraryGridSpec;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 1)
public final class LibraryGridSpec {
   private final int columns;
   private final float cardWidth;
   public static final int $stable;

   private LibraryGridSpec(int columns, float cardWidth) {
      this.columns = columns;
      this.cardWidth = cardWidth;
   }

   public final int getColumns() {
      return this.columns;
   }

   public final float getCardWidth_D9Ej5fM/* $VF was: getCardWidth-D9Ej5fM */() {
      return this.cardWidth;
   }

   public final int component1() {
      return this.columns;
   }

   public final float component2_D9Ej5fM/* $VF was: component2-D9Ej5fM */() {
      return this.cardWidth;
   }

   @NotNull
   public final LibraryGridSpec copy_3ABfNKs/* $VF was: copy-3ABfNKs */(int columns, float cardWidth) {
      return new LibraryGridSpec(columns, cardWidth, null);
   }

   @NotNull
   @Override
   public String toString() {
      return "LibraryGridSpec(columns=" + this.columns + ", cardWidth=" + Dp.toString_impl/* $VF was: toString-impl */(this.cardWidth) + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.columns);
      return result * 31 + Dp.hashCode_impl/* $VF was: hashCode-impl */(this.cardWidth);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LibraryGridSpec var2)) {
         return false;
      } else {
         return this.columns != var2.columns ? false : Dp.equals_impl0/* $VF was: equals-impl0 */(this.cardWidth, var2.cardWidth);
      }
   }
}
