package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b¨\u0006 ",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPcmFormat;",
         "",
         "sampleRate",
         "",
         "channels",
         "bytesPerSample",
         "isFloat",
         "",
         "<init>",
         "(IIIZ)V",
         "getSampleRate",
         "()I",
         "getChannels",
         "getBytesPerSample",
         "()Z",
         "frameBytes",
         "getFrameBytes",
         "byteRate",
         "getByteRate",
         "durationUsOf",
         "",
         "bytes",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopPcmFormat {
   private final int sampleRate;
   private final int channels;
   private final int bytesPerSample;
   private final boolean isFloat;
   public static final int $stable;

   public DesktopPcmFormat(int sampleRate, int channels, int bytesPerSample, boolean isFloat) {
      this.sampleRate = sampleRate;
      this.channels = channels;
      this.bytesPerSample = bytesPerSample;
      this.isFloat = isFloat;
   }

   public final int getSampleRate() {
      return this.sampleRate;
   }

   public final int getChannels() {
      return this.channels;
   }

   public final int getBytesPerSample() {
      return this.bytesPerSample;
   }

   public final boolean isFloat() {
      return this.isFloat;
   }

   public final int getFrameBytes() {
      return this.channels * this.bytesPerSample;
   }

   public final int getByteRate() {
      return this.sampleRate * this.getFrameBytes();
   }

   public final long durationUsOf(int bytes) {
      return this.getByteRate() == 0 ? 0L : bytes * 1000000L / this.getByteRate();
   }

   public final int component1() {
      return this.sampleRate;
   }

   public final int component2() {
      return this.channels;
   }

   public final int component3() {
      return this.bytesPerSample;
   }

   public final boolean component4() {
      return this.isFloat;
   }

   @NotNull
   public final DesktopPcmFormat copy(int sampleRate, int channels, int bytesPerSample, boolean isFloat) {
      return new DesktopPcmFormat(sampleRate, channels, bytesPerSample, isFloat);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopPcmFormat(sampleRate="
         + this.sampleRate
         + ", channels="
         + this.channels
         + ", bytesPerSample="
         + this.bytesPerSample
         + ", isFloat="
         + this.isFloat
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.sampleRate);
      result = result * 31 + Integer.hashCode(this.channels);
      result = result * 31 + Integer.hashCode(this.bytesPerSample);
      return result * 31 + Boolean.hashCode(this.isFloat);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopPcmFormat var2)) {
         return false;
      } else if (this.sampleRate != var2.sampleRate) {
         return false;
      } else if (this.channels != var2.channels) {
         return false;
      } else {
         return this.bytesPerSample != var2.bytesPerSample ? false : this.isFloat == var2.isFloat;
      }
   }
}
