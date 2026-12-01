package com.music.bitchord.ui.player;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\"\u001a\u00020#J\u0016\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0007J&\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0003J(\u0010+\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0003H\u0002J(\u0010,\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0003H\u0002J \u0010-\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0003H\u0002J\u0010\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007H\u0002J\"\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00032\b\b\u0002\u00103\u001a\u00020\u0013H\u0002J\b\u00104\u001a\u00020#H\u0002J\b\u00105\u001a\u00020#H\u0002J\u0018\u00106\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0007H\u0002J\u0010\u00108\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0018\u00109\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0002J\u0010\u0010;\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0002R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<",
   d2 = {
         "Lcom/music/bitchord/ui/player/LyricClock;",
         "",
         "startMs",
         "",
         "<init>",
         "(J)V",
         "value",
         "",
         "displayedMs",
         "getDisplayedMs",
         "()D",
         "lastTraceMs",
         "lastNowMs",
         "lastReportMs",
         "lastSampledAtMs",
         "heldAtMs",
         "lastDiscontinuity",
         "Ljava/lang/Long;",
         "jumpPending",
         "",
         "anchorAtMs",
         "anchorMs",
         "rate",
         "historyAt",
         "",
         "historyMs",
         "historySize",
         "",
         "rateSettled",
         "suspectAtMs",
         "suspectMs",
         "rejections",
         "glideStartMs",
         "glideOffsetMs",
         "restart",
         "",
         "hold",
         "positionMs",
         "nowMs",
         "frame",
         "reportedMs",
         "sampledAtMs",
         "discontinuity",
         "trace",
         "runFrame",
         "take",
         "takenAt",
         "tolerance",
         "elapsedMs",
         "anchor",
         "atMs",
         "continues",
         "learnRate",
         "clearSuspect",
         "advance",
         "dt",
         "jumpTo",
         "startGlide",
         "offsetMs",
         "targetAt",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 0)
public final class LyricClock {
   private double displayedMs;
   private double lastTraceMs;
   private double lastNowMs;
   private long lastReportMs;
   private double lastSampledAtMs;
   private double heldAtMs;
   @Nullable
   private Long lastDiscontinuity;
   private boolean jumpPending;
   private double anchorAtMs;
   private double anchorMs;
   private double rate;
   @NotNull
   private final double[] historyAt;
   @NotNull
   private final double[] historyMs;
   private int historySize;
   private boolean rateSettled;
   private double suspectAtMs;
   private long suspectMs;
   private int rejections;
   private double glideStartMs;
   private double glideOffsetMs;
   public static final int $stable = 8;

   public LyricClock(long startMs) {
      this.displayedMs = startMs;
      this.lastTraceMs = Double.NEGATIVE_INFINITY;
      this.lastNowMs = Double.NaN;
      this.lastReportMs = Long.MIN_VALUE;
      this.lastSampledAtMs = Double.NaN;
      this.heldAtMs = Double.NEGATIVE_INFINITY;
      this.anchorAtMs = Double.NaN;
      this.rate = 1.0;
      this.historyAt = new double[16];
      this.historyMs = new double[16];
      this.suspectAtMs = Double.NaN;
      this.glideStartMs = Double.NaN;
   }

   public final double getDisplayedMs() {
      return this.displayedMs;
   }

   public final void restart() {
      Function1 var10000 = LyricTrace.INSTANCE.getSink();
      if (var10000 != null) {
         String var1 = "%.1f";
         Object[] var2 = new Object[]{this.displayedMs / 1000.0};
         var2 = var2;
         String var10001 = String.format(var1, Arrays.copyOf(var2, var2.length));
         Intrinsics.checkNotNullExpressionValue(var10001, "format(...)");
         var1 = "%.3f";
         var2 = new Object[]{this.rate};
         var2 = var2;
         String var10002 = String.format(var1, Arrays.copyOf(var2, var2.length));
         Intrinsics.checkNotNullExpressionValue(var10002, "format(...)");
         boolean var10003 = this.rateSettled;
         var1 = "%.1f";
         var2 = new Object[]{this.anchorMs / 1000.0};
         var2 = var2;
         String var10004 = String.format(var1, Arrays.copyOf(var2, var2.length));
         Intrinsics.checkNotNullExpressionValue(var10004, "format(...)");
         var10000.invoke(
            "TEMP lyric clock: restart — drawn " + var10001 + "s carried on at rate " + var10002 + " (settled " + var10003 + "), anchor " + var10004 + "s"
         );
      }

      this.lastNowMs = Double.NaN;
      this.jumpPending = false;
      this.glideStartMs = Double.NaN;
      this.clearSuspect();
   }

   public final void hold(long positionMs, double nowMs) {
      Function1 var10000 = LyricTrace.INSTANCE.getSink();
      if (var10000 != null) {
         String var5 = "%.1f";
         Object[] var6 = new Object[]{this.displayedMs / 1000.0};
         var6 = var6;
         String var10001 = String.format(var5, Arrays.copyOf(var6, var6.length));
         Intrinsics.checkNotNullExpressionValue(var10001, "format(...)");
         var5 = "%.1f";
         var6 = new Object[]{nowMs / 1000.0};
         var6 = var6;
         String var10002 = String.format(var5, Arrays.copyOf(var6, var6.length));
         Intrinsics.checkNotNullExpressionValue(var10002, "format(...)");
         var10000.invoke("TEMP lyric clock: hold — drawn " + var10001 + "s now " + var10002 + "s");
      }

      this.restart();
      this.displayedMs = positionMs;
      this.heldAtMs = nowMs;
   }

   public final long frame(double nowMs, long reportedMs, double sampledAtMs, long discontinuity) {
      long drawn = this.runFrame(nowMs, reportedMs, sampledAtMs, discontinuity);
      this.trace(nowMs, reportedMs, sampledAtMs, discontinuity);
      return drawn;
   }

   private final void trace(double nowMs, long reportedMs, double sampledAtMs, long discontinuity) {
      Function1 var10000 = LyricTrace.INSTANCE.getSink();
      if (var10000 != null) {
         Function1 sink = var10000;
         double target = this.targetAt(nowMs);
         double ahead = this.displayedMs - target;
         if (!(nowMs - this.lastTraceMs < 2000.0) || !(Math.abs(ahead) < 250.0)) {
            this.lastTraceMs = nowMs;
            String var14 = "%.1f";
            Object[] var15 = new Object[]{this.displayedMs / 1000.0};
            var15 = var15;
            String var10001 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10001, "format(...)");
            var14 = "%.1f";
            var15 = new Object[]{target / 1000.0};
            var15 = var15;
            String var10002 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10002, "format(...)");
            var14 = "%.2f";
            var15 = new Object[]{ahead / 1000.0};
            var15 = var15;
            String var10003 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10003, "format(...)");
            var14 = "%.3f";
            var15 = new Object[]{this.rate};
            var15 = var15;
            String var10005 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10005, "format(...)");
            boolean var10006 = this.rateSettled;
            int var10007 = this.rejections;
            var14 = "%.1f";
            var15 = new Object[]{this.anchorMs / 1000.0};
            var15 = var15;
            String var10008 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10008, "format(...)");
            var14 = "%.1f";
            var15 = new Object[]{this.anchorAtMs / 1000.0};
            var15 = var15;
            String var10009 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10009, "format(...)");
            var14 = "%.1f";
            var15 = new Object[]{nowMs / 1000.0};
            var15 = var15;
            String var10010 = String.format(var14, Arrays.copyOf(var15, var15.length));
            Intrinsics.checkNotNullExpressionValue(var10010, "format(...)");
            String var10011;
            if (Double.isNaN(sampledAtMs)) {
               var10011 = "none";
            } else {
               var14 = "%.1f";
               var15 = new Object[]{sampledAtMs / 1000.0};
               var15 = var15;
               var10011 = String.format(var14, Arrays.copyOf(var15, var15.length));
               Intrinsics.checkNotNullExpressionValue(var10011, "format(...)");
            }

            sink.invoke(
               "TEMP lyric clock: drawn "
                  + var10001
                  + "s against song "
                  + var10002
                  + "s — WORDS AHEAD "
                  + var10003
                  + "s (reported "
                  + reportedMs
                  + "ms, rate "
                  + var10005
                  + " settled "
                  + var10006
                  + ", rejects "
                  + var10007
                  + ", anchor "
                  + var10008
                  + "s taken at "
                  + var10009
                  + "s, now "
                  + var10010
                  + "s, sampled "
                  + var10011
                  + "s, glide "
                  + (Double.isNaN(this.glideStartMs) ? "off" : "on")
                  + ", jump "
                  + this.jumpPending
                  + ", seek "
                  + (discontinuity >>> 32)
                  + ", offset "
                  + (discontinuity & 4294967295L)
                  + ")"
            );
         }
      }
   }

   private final long runFrame(double nowMs, long reportedMs, double sampledAtMs, long discontinuity) {
      boolean firstOfRun = Double.isNaN(this.lastNowMs);
      if (this.lastDiscontinuity == null || discontinuity != this.lastDiscontinuity) {
         if (this.lastDiscontinuity != null && !firstOfRun) {
            this.jumpPending = true;
         }

         this.lastDiscontinuity = discontinuity;
      }

      boolean isNew = reportedMs != this.lastReportMs || !Double.isNaN(sampledAtMs) && sampledAtMs != this.lastSampledAtMs;
      this.lastReportMs = reportedMs;
      this.lastSampledAtMs = sampledAtMs;
      if (firstOfRun) {
         this.lastNowMs = nowMs;
         double takenAt = !Double.isNaN(sampledAtMs) && !(sampledAtMs <= this.heldAtMs) ? Math.min(sampledAtMs, nowMs) : nowMs;
         anchor$default(this, takenAt, reportedMs, false, 4, null);
         this.displayedMs = this.targetAt(nowMs);
         return (long)this.displayedMs;
      }

      double dt = RangesKt.coerceAtLeast(nowMs - this.lastNowMs, 0.0);
      this.lastNowMs = nowMs;
      this.advance(nowMs, dt);
      if (isNew) {
         double takenAt = Double.isNaN(sampledAtMs) ? nowMs : Math.min(sampledAtMs, nowMs);
         if (takenAt >= this.anchorAtMs || this.jumpPending) {
            this.take(nowMs, takenAt, reportedMs);
         }
      }

      return (long)this.displayedMs;
   }

   private final void take(double nowMs, double takenAt, long reportedMs) {
      if (this.jumpPending) {
         this.jumpPending = false;
         this.clearSuspect();
         anchor$default(this, takenAt, reportedMs, false, 4, null);
         this.jumpTo(nowMs);
      } else {
         double elapsed = takenAt - this.anchorAtMs;
         if (Math.abs(reportedMs - (this.anchorMs + elapsed * this.rate)) <= this.tolerance(elapsed)) {
            this.clearSuspect();
            this.anchor(takenAt, reportedMs, true);
         } else {
            double sinceSuspect = takenAt - this.suspectAtMs;
            boolean agrees = !Double.isNaN(this.suspectAtMs)
               && sinceSuspect >= 0.0
               && Math.abs(reportedMs - (this.suspectMs + sinceSuspect * this.rate)) <= this.tolerance(sinceSuspect);
            int firstAt = this.rejections++;
            if (agrees) {
               double firstAtx = this.suspectAtMs;
               long first = this.suspectMs;
               this.clearSuspect();
               anchor$default(this, firstAtx, first, false, 4, null);
               this.anchor(takenAt, reportedMs, true);
            } else if (this.rejections > 2) {
               this.clearSuspect();
               anchor$default(this, takenAt, reportedMs, false, 4, null);
            } else {
               this.suspectAtMs = takenAt;
               this.suspectMs = reportedMs;
            }
         }
      }
   }

   private final double tolerance(double elapsedMs) {
      return 250.0 + Math.abs(elapsedMs) * (this.rateSettled ? 0.2 : 0.75);
   }

   private final void anchor(double atMs, long positionMs, boolean continues) {
      this.anchorAtMs = atMs;
      this.anchorMs = positionMs;
      if (!continues) {
         this.historySize = 0;
      }

      if (this.historySize == 16) {
         ArraysKt.copyInto(this.historyAt, this.historyAt, 0, 1, 16);
         ArraysKt.copyInto(this.historyMs, this.historyMs, 0, 1, 16);
         int var6 = this.historySize;
         this.historySize = var6 + -1;
      }

      this.historyAt[this.historySize] = atMs;
      this.historyMs[this.historySize] = this.anchorMs;
      int var7 = this.historySize++;
      this.learnRate();
   }

   private final void learnRate() {
      int newest = this.historySize - 1;
      if (newest >= 1) {
         int oldest = 0;

         while (oldest < newest && this.historyAt[newest] - this.historyAt[oldest] > 4000.0) {
            oldest++;
         }

         double span = this.historyAt[newest] - this.historyAt[oldest];
         if (span >= 900.0) {
            this.rate = RangesKt.coerceIn((this.historyMs[newest] - this.historyMs[oldest]) / span, 0.25, 4.0);
            this.rateSettled = true;
         } else {
            double pairSpan = this.historyAt[newest] - this.historyAt[newest - 1];
            if (!this.rateSettled && pairSpan >= 300.0) {
               double measured = RangesKt.coerceIn((this.historyMs[newest] - this.historyMs[newest - 1]) / pairSpan, 0.25, 4.0);
               this.rate = this.rate + (measured - this.rate) * 0.5;
            }
         }
      }
   }

   private final void clearSuspect() {
      this.suspectAtMs = Double.NaN;
      this.rejections = 0;
   }

   private final void advance(double nowMs, double dt) {
      double target = this.targetAt(nowMs);
      double step = dt * this.rate;
      double error = target - (this.displayedMs + step);
      if (!Double.isNaN(this.glideStartMs)) {
         double progress = (nowMs - this.glideStartMs) / 260.0;
         if (progress >= 1.0) {
            this.displayedMs = target;
            this.glideStartMs = Double.NaN;
         } else {
            this.displayedMs = target + this.glideOffsetMs * (1.0 - LyricClockKt.access$smoothstep(progress));
         }
      } else if (error <= -3000.0 || error >= 3000.0) {
         this.displayedMs = target;
      } else if (error >= 300.0) {
         this.startGlide(nowMs - dt, this.displayedMs - (target - step));
         this.displayedMs = target + this.glideOffsetMs * (1.0 - LyricClockKt.access$smoothstep(dt / 260.0));
      } else {
         double closing = error * (dt / (dt + 600.0));
         this.displayedMs = this.displayedMs + (step + RangesKt.coerceIn(closing, -0.5 * step, 0.25 * step));
      }
   }

   private final void jumpTo(double nowMs) {
      double offset = this.displayedMs - this.targetAt(nowMs);
      if (Math.abs(offset) > 2000.0) {
         this.displayedMs = this.targetAt(nowMs);
         this.glideStartMs = Double.NaN;
      } else {
         this.startGlide(nowMs, offset);
      }
   }

   private final void startGlide(double startMs, double offsetMs) {
      this.glideStartMs = startMs;
      this.glideOffsetMs = offsetMs;
   }

   private final double targetAt(double atMs) {
      return this.anchorMs + (atMs - this.anchorAtMs) * this.rate;
   }
}
