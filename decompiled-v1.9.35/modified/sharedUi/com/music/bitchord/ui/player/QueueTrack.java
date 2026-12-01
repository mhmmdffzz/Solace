package com.music.bitchord.ui.player;

import com.music.bitchord.data.model.Song;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/ui/player/QueueTrack;",
         "",
         "timelineIndex",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "key",
         "",
         "<init>",
         "(ILcom/music/bitchord/data/model/Song;Ljava/lang/String;)V",
         "getTimelineIndex",
         "()I",
         "getSong",
         "()Lcom/music/bitchord/data/model/Song;",
         "getKey",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "sharedUi"
   }
)
final class QueueTrack {
   private final int timelineIndex;
   @NotNull
   private final Song song;
   @NotNull
   private final String key;

   public QueueTrack(int timelineIndex, @NotNull Song song, @NotNull String key) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(key, "key");
      super();
      this.timelineIndex = timelineIndex;
      this.song = song;
      this.key = key;
   }

   public final int getTimelineIndex() {
      return this.timelineIndex;
   }

   @NotNull
   public final Song getSong() {
      return this.song;
   }

   @NotNull
   public final String getKey() {
      return this.key;
   }

   public final int component1() {
      return this.timelineIndex;
   }

   @NotNull
   public final Song component2() {
      return this.song;
   }

   @NotNull
   public final String component3() {
      return this.key;
   }

   @NotNull
   public final QueueTrack copy(int timelineIndex, @NotNull Song song, @NotNull String key) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(key, "key");
      return new QueueTrack(timelineIndex, song, key);
   }

   @NotNull
   @Override
   public String toString() {
      return "QueueTrack(timelineIndex=" + this.timelineIndex + ", song=" + this.song + ", key=" + this.key + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.timelineIndex);
      result = result * 31 + this.song.hashCode();
      return result * 31 + this.key.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof QueueTrack var2)) {
         return false;
      } else if (this.timelineIndex != var2.timelineIndex) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.song, var2.song) ? false : Intrinsics.areEqual(this.key, var2.key);
      }
   }
}
