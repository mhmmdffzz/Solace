package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003",
   d2 = {"sampleFormat", "", "Lcom/music/bitchord/desktop/DesktopPcmFormat;", "desktopApp"}
)
public final class DesktopAudioDecoderKt {
   public static final int sampleFormat(@NotNull DesktopPcmFormat $this$sampleFormat) {
      Intrinsics.checkNotNullParameter($this$sampleFormat, "<this>");
      return $this$sampleFormat.isFloat() ? 3 : ($this$sampleFormat.getBytesPerSample() >= 4 ? 2 : 1);
   }
}
