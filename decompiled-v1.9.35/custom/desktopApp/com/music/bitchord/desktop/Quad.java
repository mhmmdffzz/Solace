package com.music.bitchord.desktop;

import com.music.bitchord.data.model.BrowseType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b",
   d2 = {
         "Lcom/music/bitchord/desktop/Quad;",
         "",
         "title",
         "",
         "credit",
         "artwork",
         "type",
         "Lcom/music/bitchord/data/model/BrowseType;",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/data/model/BrowseType;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getCredit",
         "getArtwork",
         "getType",
         "()Lcom/music/bitchord/data/model/BrowseType;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "desktopApp"
   }
)
final class Quad {
   @NotNull
   private final String title;
   @NotNull
   private final String credit;
   @Nullable
   private final String artwork;
   @NotNull
   private final BrowseType type;

   public Quad(@NotNull String title, @NotNull String credit, @Nullable String artwork, @NotNull BrowseType type) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(credit, "credit");
      Intrinsics.checkNotNullParameter(type, "type");
      super();
      this.title = title;
      this.credit = credit;
      this.artwork = artwork;
      this.type = type;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getCredit() {
      return this.credit;
   }

   @Nullable
   public final String getArtwork() {
      return this.artwork;
   }

   @NotNull
   public final BrowseType getType() {
      return this.type;
   }

   @NotNull
   public final String component1() {
      return this.title;
   }

   @NotNull
   public final String component2() {
      return this.credit;
   }

   @Nullable
   public final String component3() {
      return this.artwork;
   }

   @NotNull
   public final BrowseType component4() {
      return this.type;
   }

   @NotNull
   public final Quad copy(@NotNull String title, @NotNull String credit, @Nullable String artwork, @NotNull BrowseType type) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(credit, "credit");
      Intrinsics.checkNotNullParameter(type, "type");
      return new Quad(title, credit, artwork, type);
   }

   @NotNull
   @Override
   public String toString() {
      return "Quad(title=" + this.title + ", credit=" + this.credit + ", artwork=" + this.artwork + ", type=" + this.type + ")";
   }

   @Override
   public int hashCode() {
      int result = this.title.hashCode();
      result = result * 31 + this.credit.hashCode();
      result = result * 31 + (this.artwork == null ? 0 : this.artwork.hashCode());
      return result * 31 + this.type.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Quad var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.credit, var2.credit)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.artwork, var2.artwork) ? false : this.type == var2.type;
      }
   }
}
