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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioPlaybackState;",
         "",
         "station",
         "Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "isPlaying",
         "",
         "isLoading",
         "error",
         "",
         "<init>",
         "(Lcom/music/bitchord/desktop/DesktopRadioStation;ZZLjava/lang/String;)V",
         "getStation",
         "()Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "()Z",
         "getError",
         "()Ljava/lang/String;",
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
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopRadioPlaybackState {
   @Nullable
   private final DesktopRadioStation station;
   private final boolean isPlaying;
   private final boolean isLoading;
   @Nullable
   private final String error;
   public static final int $stable;

   public DesktopRadioPlaybackState(@Nullable DesktopRadioStation station, boolean isPlaying, boolean isLoading, @Nullable String error) {
      this.station = station;
      this.isPlaying = isPlaying;
      this.isLoading = isLoading;
      this.error = error;
   }

   @Nullable
   public final DesktopRadioStation getStation() {
      return this.station;
   }

   public final boolean isPlaying() {
      return this.isPlaying;
   }

   public final boolean isLoading() {
      return this.isLoading;
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   @Nullable
   public final DesktopRadioStation component1() {
      return this.station;
   }

   public final boolean component2() {
      return this.isPlaying;
   }

   public final boolean component3() {
      return this.isLoading;
   }

   @Nullable
   public final String component4() {
      return this.error;
   }

   @NotNull
   public final DesktopRadioPlaybackState copy(@Nullable DesktopRadioStation station, boolean isPlaying, boolean isLoading, @Nullable String error) {
      return new DesktopRadioPlaybackState(station, isPlaying, isLoading, error);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopRadioPlaybackState(station="
         + this.station
         + ", isPlaying="
         + this.isPlaying
         + ", isLoading="
         + this.isLoading
         + ", error="
         + this.error
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.station == null ? 0 : this.station.hashCode();
      result = result * 31 + Boolean.hashCode(this.isPlaying);
      result = result * 31 + Boolean.hashCode(this.isLoading);
      return result * 31 + (this.error == null ? 0 : this.error.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopRadioPlaybackState var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.station, var2.station)) {
         return false;
      } else if (this.isPlaying != var2.isPlaying) {
         return false;
      } else {
         return this.isLoading != var2.isLoading ? false : Intrinsics.areEqual(this.error, var2.error);
      }
   }

   public DesktopRadioPlaybackState() {
      this(null, false, false, null, 15, null);
   }
}
