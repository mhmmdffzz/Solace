package com.music.bitchord.playback.smart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!",
   d2 = {
         "Lcom/music/bitchord/playback/smart/TransitionTrackInfo;",
         "",
         "id",
         "",
         "durationMs",
         "",
         "title",
         "artist",
         "album",
         "albumId",
         "<init>",
         "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getId",
         "()Ljava/lang/String;",
         "getDurationMs",
         "()J",
         "getTitle",
         "getArtist",
         "getAlbum",
         "getAlbumId",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "shared"
   }
)
public final class TransitionTrackInfo {
   @NotNull
   private final String id;
   private final long durationMs;
   @NotNull
   private final String title;
   @NotNull
   private final String artist;
   @NotNull
   private final String album;
   @NotNull
   private final String albumId;

   public TransitionTrackInfo(
      @NotNull String id, long durationMs, @NotNull String title, @NotNull String artist, @NotNull String album, @NotNull String albumId
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(albumId, "albumId");
      super();
      this.id = id;
      this.durationMs = durationMs;
      this.title = title;
      this.artist = artist;
      this.album = album;
      this.albumId = albumId;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   public final long getDurationMs() {
      return this.durationMs;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getArtist() {
      return this.artist;
   }

   @NotNull
   public final String getAlbum() {
      return this.album;
   }

   @NotNull
   public final String getAlbumId() {
      return this.albumId;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   public final long component2() {
      return this.durationMs;
   }

   @NotNull
   public final String component3() {
      return this.title;
   }

   @NotNull
   public final String component4() {
      return this.artist;
   }

   @NotNull
   public final String component5() {
      return this.album;
   }

   @NotNull
   public final String component6() {
      return this.albumId;
   }

   @NotNull
   public final TransitionTrackInfo copy(
      @NotNull String id, long durationMs, @NotNull String title, @NotNull String artist, @NotNull String album, @NotNull String albumId
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(albumId, "albumId");
      return new TransitionTrackInfo(id, durationMs, title, artist, album, albumId);
   }

   @NotNull
   @Override
   public String toString() {
      return "TransitionTrackInfo(id="
         + this.id
         + ", durationMs="
         + this.durationMs
         + ", title="
         + this.title
         + ", artist="
         + this.artist
         + ", album="
         + this.album
         + ", albumId="
         + this.albumId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + Long.hashCode(this.durationMs);
      result = result * 31 + this.title.hashCode();
      result = result * 31 + this.artist.hashCode();
      result = result * 31 + this.album.hashCode();
      return result * 31 + this.albumId.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TransitionTrackInfo var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (this.durationMs != var2.durationMs) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.artist, var2.artist)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.album, var2.album) ? false : Intrinsics.areEqual(this.albumId, var2.albumId);
      }
   }
}
