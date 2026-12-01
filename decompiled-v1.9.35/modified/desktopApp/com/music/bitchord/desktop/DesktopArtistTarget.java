package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopArtistTarget;",
         "",
         "browseId",
         "",
         "name",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getBrowseId",
         "()Ljava/lang/String;",
         "getName",
         "component1",
         "component2",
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
final class DesktopArtistTarget {
   @NotNull
   private final String browseId;
   @NotNull
   private final String name;

   public DesktopArtistTarget(@NotNull String browseId, @NotNull String name) {
      Intrinsics.checkNotNullParameter(browseId, "browseId");
      Intrinsics.checkNotNullParameter(name, "name");
      super();
      this.browseId = browseId;
      this.name = name;
   }

   @NotNull
   public final String getBrowseId() {
      return this.browseId;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String component1() {
      return this.browseId;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final DesktopArtistTarget copy(@NotNull String browseId, @NotNull String name) {
      Intrinsics.checkNotNullParameter(browseId, "browseId");
      Intrinsics.checkNotNullParameter(name, "name");
      return new DesktopArtistTarget(browseId, name);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopArtistTarget(browseId=" + this.browseId + ", name=" + this.name + ")";
   }

   @Override
   public int hashCode() {
      int result = this.browseId.hashCode();
      return result * 31 + this.name.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopArtistTarget var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.browseId, var2.browseId) ? false : Intrinsics.areEqual(this.name, var2.name);
      }
   }
}
