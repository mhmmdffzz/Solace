package com.music.bitchord.ui.player;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f",
   d2 = {
         "Lcom/music/bitchord/ui/player/MeshPalette;",
         "",
         "colors",
         "",
         "Landroidx/compose/ui/graphics/Color;",
         "resolved",
         "",
         "masses",
         "Lcom/music/bitchord/ui/player/MeshMass;",
         "vivid",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "<init>",
         "(Ljava/util/List;ZLjava/util/List;Landroidx/compose/ui/graphics/ImageBitmap;)V",
         "getColors",
         "()Ljava/util/List;",
         "getResolved",
         "()Z",
         "getMasses",
         "getVivid",
         "()Landroidx/compose/ui/graphics/ImageBitmap;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "sharedUi"
   }
)
@Immutable
public final class MeshPalette {
   @NotNull
   private final List<Color> colors;
   private final boolean resolved;
   @NotNull
   private final List<MeshMass> masses;
   @Nullable
   private final ImageBitmap vivid;
   public static final int $stable;

   public MeshPalette(@NotNull List<Color> colors, boolean resolved, @NotNull List<MeshMass> masses, @Nullable ImageBitmap vivid) {
      Intrinsics.checkNotNullParameter(colors, "colors");
      Intrinsics.checkNotNullParameter(masses, "masses");
      super();
      this.colors = colors;
      this.resolved = resolved;
      this.masses = masses;
      this.vivid = vivid;
   }

   @NotNull
   public final List<Color> getColors() {
      return this.colors;
   }

   public final boolean getResolved() {
      return this.resolved;
   }

   @NotNull
   public final List<MeshMass> getMasses() {
      return this.masses;
   }

   @Nullable
   public final ImageBitmap getVivid() {
      return this.vivid;
   }

   @NotNull
   public final List<Color> component1() {
      return this.colors;
   }

   public final boolean component2() {
      return this.resolved;
   }

   @NotNull
   public final List<MeshMass> component3() {
      return this.masses;
   }

   @Nullable
   public final ImageBitmap component4() {
      return this.vivid;
   }

   @NotNull
   public final MeshPalette copy(@NotNull List<Color> colors, boolean resolved, @NotNull List<MeshMass> masses, @Nullable ImageBitmap vivid) {
      Intrinsics.checkNotNullParameter(colors, "colors");
      Intrinsics.checkNotNullParameter(masses, "masses");
      return new MeshPalette(colors, resolved, masses, vivid);
   }

   @NotNull
   @Override
   public String toString() {
      return "MeshPalette(colors=" + this.colors + ", resolved=" + this.resolved + ", masses=" + this.masses + ", vivid=" + this.vivid + ")";
   }

   @Override
   public int hashCode() {
      int result = this.colors.hashCode();
      result = result * 31 + Boolean.hashCode(this.resolved);
      result = result * 31 + this.masses.hashCode();
      return result * 31 + (this.vivid == null ? 0 : this.vivid.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MeshPalette var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.colors, var2.colors)) {
         return false;
      } else if (this.resolved != var2.resolved) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.masses, var2.masses) ? false : Intrinsics.areEqual(this.vivid, var2.vivid);
      }
   }
}
