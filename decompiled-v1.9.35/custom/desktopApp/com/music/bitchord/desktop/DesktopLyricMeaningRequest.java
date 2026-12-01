package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.Song;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLyricMeaningRequest;",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "line",
         "",
         "<init>",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;)V",
         "getSong",
         "()Lcom/music/bitchord/data/model/Song;",
         "getLine",
         "()Ljava/lang/String;",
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
@StabilityInferred(parameters = 0)
public final class DesktopLyricMeaningRequest {
   @NotNull
   private final Song song;
   @NotNull
   private final String line;
   public static final int $stable = 8;

   public DesktopLyricMeaningRequest(@NotNull Song song, @NotNull String line) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(line, "line");
      super();
      this.song = song;
      this.line = line;
   }

   @NotNull
   public final Song getSong() {
      return this.song;
   }

   @NotNull
   public final String getLine() {
      return this.line;
   }

   @NotNull
   public final Song component1() {
      return this.song;
   }

   @NotNull
   public final String component2() {
      return this.line;
   }

   @NotNull
   public final DesktopLyricMeaningRequest copy(@NotNull Song song, @NotNull String line) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(line, "line");
      return new DesktopLyricMeaningRequest(song, line);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopLyricMeaningRequest(song=" + this.song + ", line=" + this.line + ")";
   }

   @Override
   public int hashCode() {
      int result = this.song.hashCode();
      return result * 31 + this.line.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopLyricMeaningRequest var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.song, var2.song) ? false : Intrinsics.areEqual(this.line, var2.line);
      }
   }
}
