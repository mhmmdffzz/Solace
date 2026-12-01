package com.music.bitchord.desktop;

import kotlin.Metadata;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u001a \u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b",
   d2 = {"SPONSOR_LEAD_MS", "", "SPONSOR_TAIL_MS", "blendElapsedUs", "samples", "channels", "", "sampleRate", "desktopApp"}
)
public final class DesktopAudioEngineKt {
   private static final long SPONSOR_LEAD_MS = 250L;
   private static final long SPONSOR_TAIL_MS = 400L;

   public static final long blendElapsedUs(long samples, int channels, int sampleRate) {
      return sampleRate > 0 && channels > 0 && samples > 0L ? samples / channels * 1000000L / sampleRate : 0L;
   }
}
