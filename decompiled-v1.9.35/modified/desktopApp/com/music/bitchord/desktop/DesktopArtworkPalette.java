package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u001a",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
         "",
         "primary",
         "Landroidx/compose/ui/graphics/Color;",
         "secondary",
         "<init>",
         "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getPrimary-0d7_KjU",
         "()J",
         "J",
         "getSecondary-0d7_KjU",
         "component1",
         "component1-0d7_KjU",
         "component2",
         "component2-0d7_KjU",
         "copy",
         "copy--OWjLjI",
         "(JJ)Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Companion",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopArtworkPalette {
   @NotNull
   public static final DesktopArtworkPalette.Companion Companion = new DesktopArtworkPalette.Companion(null);
   private final long primary;
   private final long secondary;
   public static final int $stable;
   @NotNull
   private static final DesktopArtworkPalette Default = new DesktopArtworkPalette(ColorKt.Color(4287532691L), ColorKt.Color(4288782758L), null);

   private DesktopArtworkPalette(long primary, long secondary) {
      this.primary = primary;
      this.secondary = secondary;
   }

   public final long getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */() {
      return this.primary;
   }

   public final long getSecondary_0d7_KjU/* $VF was: getSecondary-0d7_KjU */() {
      return this.secondary;
   }

   public final long component1_0d7_KjU/* $VF was: component1-0d7_KjU */() {
      return this.primary;
   }

   public final long component2_0d7_KjU/* $VF was: component2-0d7_KjU */() {
      return this.secondary;
   }

   @NotNull
   public final DesktopArtworkPalette copy__OWjLjI/* $VF was: copy--OWjLjI */(long primary, long secondary) {
      return new DesktopArtworkPalette(primary, secondary, null);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopArtworkPalette(primary="
         + Color.toString_impl/* $VF was: toString-impl */(this.primary)
         + ", secondary="
         + Color.toString_impl/* $VF was: toString-impl */(this.secondary)
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Color.hashCode_impl/* $VF was: hashCode-impl */(this.primary);
      return result * 31 + Color.hashCode_impl/* $VF was: hashCode-impl */(this.secondary);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopArtworkPalette var2)) {
         return false;
      } else {
         return !Color.equals_impl0/* $VF was: equals-impl0 */(this.primary, var2.primary)
            ? false
            : Color.equals_impl0/* $VF was: equals-impl0 */(this.secondary, var2.secondary);
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopArtworkPalette$Companion;",
            "",
            "<init>",
            "()V",
            "Default",
            "Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
            "getDefault",
            "()Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final DesktopArtworkPalette getDefault() {
         return DesktopArtworkPalette.Default;
      }
   }
}
