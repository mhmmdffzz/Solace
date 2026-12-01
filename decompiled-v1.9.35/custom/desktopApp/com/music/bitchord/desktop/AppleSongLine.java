package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016",
   d2 = {
         "Lcom/music/bitchord/desktop/AppleSongLine;",
         "",
         "title",
         "",
         "subtitle",
         "artworkUrl",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getSubtitle",
         "getArtworkUrl",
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
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class AppleSongLine {
   @NotNull
   private final String title;
   @NotNull
   private final String subtitle;
   @Nullable
   private final String artworkUrl;
   public static final int $stable;

   public AppleSongLine(@NotNull String title, @NotNull String subtitle, @Nullable String artworkUrl) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      super();
      this.title = title;
      this.subtitle = subtitle;
      this.artworkUrl = artworkUrl;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getSubtitle() {
      return this.subtitle;
   }

   @Nullable
   public final String getArtworkUrl() {
      return this.artworkUrl;
   }

   @NotNull
   public final String component1() {
      return this.title;
   }

   @NotNull
   public final String component2() {
      return this.subtitle;
   }

   @Nullable
   public final String component3() {
      return this.artworkUrl;
   }

   @NotNull
   public final AppleSongLine copy(@NotNull String title, @NotNull String subtitle, @Nullable String artworkUrl) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      return new AppleSongLine(title, subtitle, artworkUrl);
   }

   @NotNull
   @Override
   public String toString() {
      return "AppleSongLine(title=" + this.title + ", subtitle=" + this.subtitle + ", artworkUrl=" + this.artworkUrl + ")";
   }

   @Override
   public int hashCode() {
      int result = this.title.hashCode();
      result = result * 31 + this.subtitle.hashCode();
      return result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AppleSongLine var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.subtitle, var2.subtitle) ? false : Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl);
      }
   }
}
