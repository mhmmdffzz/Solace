package com.music.bitchord.ui.player;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016",
   d2 = {
         "smoothstep",
         "",
         "fraction",
         "OUTLIER_MS",
         "RATE_SLACK",
         "UNSETTLED_RATE_SLACK",
         "MAX_REJECTIONS",
         "",
         "MIN_RATE_SPAN_MS",
         "RATE_WINDOW_MS",
         "HISTORY",
         "MIN_PAIR_SPAN_MS",
         "PAIR_LEARNING",
         "MIN_RATE",
         "MAX_RATE",
         "CORRECTION_MS",
         "MAX_SLEW",
         "MAX_SLOW",
         "GLIDE_FROM_MS",
         "GLIDE_MS",
         "GLIDE_MAX_MS",
         "LOST_MS",
         "sharedUi"
   }
)
public final class LyricClockKt {
   private static final double OUTLIER_MS = 250.0;
   private static final double RATE_SLACK = 0.2;
   private static final double UNSETTLED_RATE_SLACK = 0.75;
   private static final int MAX_REJECTIONS = 2;
   private static final double MIN_RATE_SPAN_MS = 900.0;
   private static final double RATE_WINDOW_MS = 4000.0;
   private static final int HISTORY = 16;
   private static final double MIN_PAIR_SPAN_MS = 300.0;
   private static final double PAIR_LEARNING = 0.5;
   private static final double MIN_RATE = 0.25;
   private static final double MAX_RATE = 4.0;
   private static final double CORRECTION_MS = 600.0;
   private static final double MAX_SLEW = 0.25;
   private static final double MAX_SLOW = 0.5;
   private static final double GLIDE_FROM_MS = 300.0;
   private static final double GLIDE_MS = 260.0;
   private static final double GLIDE_MAX_MS = 2000.0;
   private static final double LOST_MS = 3000.0;

   private static final double smoothstep(double fraction) {
      double t = RangesKt.coerceIn(fraction, 0.0, 1.0);
      return t * t * (3.0 - 2.0 * t);
   }
}
