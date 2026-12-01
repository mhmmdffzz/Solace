package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.Song;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPlaylist;",
         "",
         "id",
         "",
         "title",
         "songs",
         "",
         "Lcom/music/bitchord/data/model/Song;",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V",
         "getId",
         "()Ljava/lang/String;",
         "getTitle",
         "getSongs",
         "()Ljava/util/List;",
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
@StabilityInferred(parameters = 0)
public final class DesktopPlaylist {
   @NotNull
   private final String id;
   @NotNull
   private final String title;
   @NotNull
   private final List<Song> songs;
   public static final int $stable = 8;

   public DesktopPlaylist(@NotNull String id, @NotNull String title, @NotNull List<Song> songs) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(songs, "songs");
      super();
      this.id = id;
      this.title = title;
      this.songs = songs;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final List<Song> getSongs() {
      return this.songs;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @NotNull
   public final List<Song> component3() {
      return this.songs;
   }

   @NotNull
   public final DesktopPlaylist copy(@NotNull String id, @NotNull String title, @NotNull List<Song> songs) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(songs, "songs");
      return new DesktopPlaylist(id, title, songs);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopPlaylist(id=" + this.id + ", title=" + this.title + ", songs=" + this.songs + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.title.hashCode();
      return result * 31 + this.songs.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopPlaylist var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.title, var2.title) ? false : Intrinsics.areEqual(this.songs, var2.songs);
      }
   }
}
