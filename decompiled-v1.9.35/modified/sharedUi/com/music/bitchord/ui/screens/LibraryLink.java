package com.music.bitchord.ui.screens;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.music.bitchord.data.model.ShelfItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.DrawableResource;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b",
   d2 = {
         "Lcom/music/bitchord/ui/screens/LibraryLink;",
         "",
         "item",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "logo",
         "Lorg/jetbrains/compose/resources/DrawableResource;",
         "<init>",
         "(Lcom/music/bitchord/data/model/ShelfItem;Landroidx/compose/ui/graphics/vector/ImageVector;Lorg/jetbrains/compose/resources/DrawableResource;)V",
         "getItem",
         "()Lcom/music/bitchord/data/model/ShelfItem;",
         "getIcon",
         "()Landroidx/compose/ui/graphics/vector/ImageVector;",
         "getLogo",
         "()Lorg/jetbrains/compose/resources/DrawableResource;",
         "component1",
         "component2",
         "component3",
         "copy",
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
@StabilityInferred(parameters = 0)
public final class LibraryLink {
   @NotNull
   private final ShelfItem item;
   @NotNull
   private final ImageVector icon;
   @Nullable
   private final DrawableResource logo;
   public static final int $stable = 8;

   public LibraryLink(@NotNull ShelfItem item, @NotNull ImageVector icon, @Nullable DrawableResource logo) {
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(icon, "icon");
      super();
      this.item = item;
      this.icon = icon;
      this.logo = logo;
   }

   @NotNull
   public final ShelfItem getItem() {
      return this.item;
   }

   @NotNull
   public final ImageVector getIcon() {
      return this.icon;
   }

   @Nullable
   public final DrawableResource getLogo() {
      return this.logo;
   }

   @NotNull
   public final ShelfItem component1() {
      return this.item;
   }

   @NotNull
   public final ImageVector component2() {
      return this.icon;
   }

   @Nullable
   public final DrawableResource component3() {
      return this.logo;
   }

   @NotNull
   public final LibraryLink copy(@NotNull ShelfItem item, @NotNull ImageVector icon, @Nullable DrawableResource logo) {
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(icon, "icon");
      return new LibraryLink(item, icon, logo);
   }

   @NotNull
   @Override
   public String toString() {
      return "LibraryLink(item=" + this.item + ", icon=" + this.icon + ", logo=" + this.logo + ")";
   }

   @Override
   public int hashCode() {
      int result = this.item.hashCode();
      result = result * 31 + this.icon.hashCode();
      return result * 31 + (this.logo == null ? 0 : this.logo.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LibraryLink var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.item, var2.item)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.icon, var2.icon) ? false : Intrinsics.areEqual(this.logo, var2.logo);
      }
   }
}
