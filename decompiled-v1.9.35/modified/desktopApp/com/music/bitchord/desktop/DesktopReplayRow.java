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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopReplayRow;",
         "",
         "key",
         "",
         "rank",
         "",
         "title",
         "subtitle",
         "artworkUrl",
         "ms",
         "",
         "plays",
         "<init>",
         "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V",
         "getKey",
         "()Ljava/lang/String;",
         "getRank",
         "()I",
         "getTitle",
         "getSubtitle",
         "getArtworkUrl",
         "getMs",
         "()J",
         "getPlays",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopReplayRow {
   @NotNull
   private final String key;
   private final int rank;
   @NotNull
   private final String title;
   @Nullable
   private final String subtitle;
   @Nullable
   private final String artworkUrl;
   private final long ms;
   private final int plays;
   public static final int $stable;

   public DesktopReplayRow(@NotNull String key, int rank, @NotNull String title, @Nullable String subtitle, @Nullable String artworkUrl, long ms, int plays) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(title, "title");
      super();
      this.key = key;
      this.rank = rank;
      this.title = title;
      this.subtitle = subtitle;
      this.artworkUrl = artworkUrl;
      this.ms = ms;
      this.plays = plays;
   }

   @NotNull
   public final String getKey() {
      return this.key;
   }

   public final int getRank() {
      return this.rank;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getSubtitle() {
      return this.subtitle;
   }

   @Nullable
   public final String getArtworkUrl() {
      return this.artworkUrl;
   }

   public final long getMs() {
      return this.ms;
   }

   public final int getPlays() {
      return this.plays;
   }

   @NotNull
   public final String component1() {
      return this.key;
   }

   public final int component2() {
      return this.rank;
   }

   @NotNull
   public final String component3() {
      return this.title;
   }

   @Nullable
   public final String component4() {
      return this.subtitle;
   }

   @Nullable
   public final String component5() {
      return this.artworkUrl;
   }

   public final long component6() {
      return this.ms;
   }

   public final int component7() {
      return this.plays;
   }

   @NotNull
   public final DesktopReplayRow copy(
      @NotNull String key, int rank, @NotNull String title, @Nullable String subtitle, @Nullable String artworkUrl, long ms, int plays
   ) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(title, "title");
      return new DesktopReplayRow(key, rank, title, subtitle, artworkUrl, ms, plays);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopReplayRow(key="
         + this.key
         + ", rank="
         + this.rank
         + ", title="
         + this.title
         + ", subtitle="
         + this.subtitle
         + ", artworkUrl="
         + this.artworkUrl
         + ", ms="
         + this.ms
         + ", plays="
         + this.plays
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.key.hashCode();
      result = result * 31 + Integer.hashCode(this.rank);
      result = result * 31 + this.title.hashCode();
      result = result * 31 + (this.subtitle == null ? 0 : this.subtitle.hashCode());
      result = result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
      result = result * 31 + Long.hashCode(this.ms);
      return result * 31 + Integer.hashCode(this.plays);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopReplayRow var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.key, var2.key)) {
         return false;
      } else if (this.rank != var2.rank) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.subtitle, var2.subtitle)) {
         return false;
      } else if (!Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl)) {
         return false;
      } else {
         return this.ms != var2.ms ? false : this.plays == var2.plays;
      }
   }
}
