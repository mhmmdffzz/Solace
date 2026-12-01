package com.music.bitchord.playback.smart;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000J\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001\u001a\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0001\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001\u001a\u0016\u0010\u0019\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001\u001a%\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0002\u0010\u001f\u001a%\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0002\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010%\u001a\u001f\u0010&\u001a\u00020\u00012\b\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010'\u001a=\u0010(\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001¢\u0006\u0002\u0010/\u001a%\u00101\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0002\u0010\u001f\u001a\u0016\u00102\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0001\u001a\u000e\u00103\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c\u001a+\u00104\u001a\u0004\u0018\u00010\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0001062\u0006\u00107\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u0001¢\u0006\u0002\u00109\u001a\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020;062\u0006\u0010\u001b\u001a\u00020\u001c\u001a\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020=062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u0001H\u0002\u001a \u0010?\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u0001H\u0002\u001a(\u0010A\u001a\b\u0012\u0004\u0012\u00020;062\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010>\u001a\u00020\u00012\b\b\u0002\u0010@\u001a\u00020\u0001\u001a\"\u0010B\u001a\u00020C2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010>\u001a\u00020\u00012\b\b\u0002\u0010@\u001a\u00020\u0001\u001a \u0010D\u001a\u00020E2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\u001c2\b\b\u0002\u0010G\u001a\u00020\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006H",
   d2 = {
         "MIN_BEATMATCH_CONFIDENCE",
         "",
         "MIN_DJ_CONFIDENCE",
         "MIN_BPM",
         "MAX_BPM",
         "MIN_INCOMING_RATE",
         "MAX_INCOMING_RATE",
         "incomingRateBetween",
         "outgoingBpm",
         "incomingBpm",
         "stretchReachable",
         "",
         "VOCAL_ACTIVE_THRESHOLD",
         "MAX_DISCARDED_MUSIC_SECONDS",
         "AUDIBLE_ENERGY_FRACTION",
         "MIX_IN_TYPE_WEIGHT",
         "",
         "",
         "MIX_OUT_TYPE_SCORE",
         "orZero",
         "(Ljava/lang/Double;)D",
         "clamp",
         "value",
         "min",
         "max",
         "alignTempoOctave",
         "vocalActivityBetween",
         "analysis",
         "Lcom/music/bitchord/playback/smart/TrackAnalysis;",
         "start",
         "end",
         "(Lcom/music/bitchord/playback/smart/TrackAnalysis;DD)Ljava/lang/Double;",
         "vocalGapOpening",
         "floor",
         "isVocalClash",
         "outgoingActivity",
         "incomingActivity",
         "(Ljava/lang/Double;Ljava/lang/Double;)Z",
         "vocalOverlapAmount",
         "(Ljava/lang/Double;Ljava/lang/Double;)D",
         "simultaneousVocalFraction",
         "outgoing",
         "incoming",
         "outStart",
         "outEnd",
         "inStart",
         "rate",
         "(Lcom/music/bitchord/playback/smart/TrackAnalysis;Lcom/music/bitchord/playback/smart/TrackAnalysis;DDDD)Ljava/lang/Double;",
         "VOCAL_CLASH_TOLERANCE",
         "audibleSecondsBetween",
         "audibleTailEnd",
         "audibleStartOf",
         "nearestValue",
         "values",
         "",
         "target",
         "tolerance",
         "(Ljava/util/List;DD)Ljava/lang/Double;",
         "rankMixInCandidates",
         "Lcom/music/bitchord/playback/smart/RankedMixCandidate;",
         "mixOutCandidatesOf",
         "Lcom/music/bitchord/playback/smart/MixCandidate;",
         "contentEnd",
         "resolveContentEnd",
         "duration",
         "rankMixOutCandidates",
         "resolveMixOutAnchor",
         "Lcom/music/bitchord/playback/smart/MixOutAnchor;",
         "assessTransitionTier",
         "Lcom/music/bitchord/playback/smart/TransitionPolicyVerdict;",
         "nextAnalysis",
         "advanced",
         "shared"
   }
)
@SourceDebugExtension(
   "SMAP\nTransitionPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionPolicy.kt\ncom/music/bitchord/playback/smart/TransitionPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,564:1\n2945#2,3:565\n1739#2:569\n1814#2,3:570\n777#2:573\n873#2,2:574\n1739#2:576\n1814#2,3:577\n777#2:580\n873#2,2:581\n546#2,6:583\n777#2:589\n873#2,2:590\n777#2:592\n873#2,2:593\n2622#2,14:595\n777#2:609\n873#2,2:610\n1739#2:612\n1814#2,3:613\n1233#2:616\n777#2:617\n873#2,2:618\n1739#2:620\n1814#2,3:621\n2945#2,3:624\n1739#2:627\n1814#2,3:628\n777#2:631\n873#2,2:632\n1#3:568\n*S KotlinDebug\n*F\n+ 1 TransitionPolicy.kt\ncom/music/bitchord/playback/smart/TransitionPolicyKt\n*L\n193#1:565,3\n319#1:569\n319#1:570,3\n319#1:573\n319#1:574,2\n354#1:576\n354#1:577,3\n354#1:580\n354#1:581,2\n359#1:583,6\n384#1:589\n384#1:590,2\n390#1:592\n390#1:593,2\n391#1:595,14\n403#1:609\n403#1:610,2\n409#1:612\n409#1:613,3\n429#1:616\n434#1:617\n434#1:618,2\n435#1:620\n435#1:621,3\n453#1:624,3\n484#1:627\n484#1:628,3\n497#1:631\n497#1:632,2\n*E\n"
)
public final class TransitionPolicyKt {
   public static final double MIN_BEATMATCH_CONFIDENCE = 0.55;
   public static final double MIN_DJ_CONFIDENCE = 0.2;
   public static final double MIN_BPM = 40.0;
   public static final double MAX_BPM = 220.0;
   public static final double MIN_INCOMING_RATE = 0.9;
   public static final double MAX_INCOMING_RATE = 1.25;
   public static final double VOCAL_ACTIVE_THRESHOLD = 0.6;
   public static final double MAX_DISCARDED_MUSIC_SECONDS = 12.0;
   private static final double AUDIBLE_ENERGY_FRACTION = 0.1;
   @NotNull
   private static final Map<String, Double> MIX_IN_TYPE_WEIGHT;
   @NotNull
   private static final Map<String, Double> MIX_OUT_TYPE_SCORE;
   public static final double VOCAL_CLASH_TOLERANCE = 0.05;

   public static final double incomingRateBetween(double outgoingBpm, double incomingBpm) {
      return !(outgoingBpm <= 0.0) && !(incomingBpm <= 0.0) ? outgoingBpm / alignTempoOctave(outgoingBpm, incomingBpm) : Double.NaN;
   }

   public static final boolean stretchReachable(double outgoingBpm, double incomingBpm) {
      double rate = incomingRateBetween(outgoingBpm, incomingBpm);
      return Math.abs(rate) <= Double.MAX_VALUE && rate >= 0.899999999 && rate <= 1.250000001;
   }

   public static final double orZero(double $this$orZero) {
      return Math.abs($this$orZero) <= Double.MAX_VALUE ? $this$orZero : 0.0;
   }

   public static final double orZero(@Nullable Double $this$orZero) {
      return $this$orZero != null && Math.abs($this$orZero) <= Double.MAX_VALUE ? $this$orZero : 0.0;
   }

   public static final double clamp(double value, double min, double max) {
      return Math.abs(value) <= Double.MAX_VALUE ? Math.max(min, Math.min(max, value)) : min;
   }

   public static final double alignTempoOctave(double outgoingBpm, double incomingBpm) {
      if (!(outgoingBpm <= 0.0) && !(incomingBpm <= 0.0)) {
         double aligned = incomingBpm;

         while (aligned / outgoingBpm > 1.5) {
            aligned /= 2;
         }

         while (aligned / outgoingBpm < 0.67) {
            aligned *= 2;
         }

         return aligned;
      } else {
         return incomingBpm;
      }
   }

   @Nullable
   public static final Double vocalActivityBetween(@NotNull TrackAnalysis analysis, double start, double end) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      List mask = analysis.getVocalActivityMask();
      List curve = analysis.getEnergyCurve();
      if (!mask.isEmpty() && mask.size() == curve.size() && !(end <= start)) {
         double sum = 0.0;
         int count = 0;
         int index = 0;

         for (int var11 = mask.size(); index < var11; index++) {
            double time = ((EnergySample)curve.get(index)).getTime();
            if (Math.abs(time) <= Double.MAX_VALUE && !(time < start) && !(time > end)) {
               double value = ((Number)mask.get(index)).doubleValue();
               if (Math.abs(value) <= Double.MAX_VALUE) {
                  sum += value;
                  count++;
               }
            }
         }

         return count > 0 ? sum / count : null;
      } else {
         return null;
      }
   }

   @Nullable
   public static final Double vocalGapOpening(@NotNull TrackAnalysis analysis, double start, double floor) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      List mask = analysis.getVocalActivityMask();
      List curve = analysis.getEnergyCurve();
      if (mask.isEmpty() || mask.size() != curve.size()) {
         return null;
      }

      if (Math.abs(start) <= Double.MAX_VALUE && Math.abs(floor) <= Double.MAX_VALUE && !(start <= floor)) {
         var $this$none$iv = mask;
         int $i$f$none = 0;
         boolean var10000;
         if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
            var10000 = true;
         } else {
            label134: {
               for (Object element$iv : $this$none$iv) {
                  double it = ((Number)element$iv).doubleValue();
                  int var13/* $VF was: $i$a$-none-TransitionPolicyKt$vocalGapOpening$1 */ = 0;
                  if (Math.abs(it) <= Double.MAX_VALUE && it >= 0.6) {
                     var10000 = false;
                     break label134;
                  }
               }

               var10000 = true;
            }
         }

         if (var10000) {
            return null;
         }

         int index = CollectionsKt.getLastIndex(mask);

         while (index >= 0 && ((EnergySample)curve.get(index)).getTime() > start) {
            index--;
         }

         double opening = start;

         while (index >= 0) {
            double time = ((EnergySample)curve.get(index)).getTime();
            if (!(Math.abs(time) <= Double.MAX_VALUE) || time < floor) {
               break;
            }

            double value = ((Number)mask.get(index)).doubleValue();
            if (Math.abs(value) <= Double.MAX_VALUE && value >= 0.6) {
               break;
            }

            opening = Math.min(opening, time);
            index--;
         }

         Double var17 = opening;
         double it = var17.doubleValue();
         int var19/* $VF was: $i$a$-takeIf-TransitionPolicyKt$vocalGapOpening$2 */ = 0;
         return it < start ? var17 : null;
      } else {
         return null;
      }
   }

   public static final boolean isVocalClash(@Nullable Double outgoingActivity, @Nullable Double incomingActivity) {
      return outgoingActivity != null && incomingActivity != null && outgoingActivity >= 0.6 && incomingActivity >= 0.6;
   }

   public static final double vocalOverlapAmount(@Nullable Double outgoingActivity, @Nullable Double incomingActivity) {
      if (outgoingActivity != null && incomingActivity != null) {
         double both = Math.min(outgoingActivity, incomingActivity);
         return both <= 0.6 ? 0.0 : RangesKt.coerceIn((both - 0.6) / 0.4, 0.0, 1.0);
      } else {
         return 0.0;
      }
   }

   @Nullable
   public static final Double simultaneousVocalFraction(
      @NotNull TrackAnalysis outgoing, @NotNull TrackAnalysis incoming, double outStart, double outEnd, double inStart, double rate
   ) {
      Intrinsics.checkNotNullParameter(outgoing, "outgoing");
      Intrinsics.checkNotNullParameter(incoming, "incoming");
      List outMask = outgoing.getVocalActivityMask();
      List outCurve = outgoing.getEnergyCurve();
      List inMask = incoming.getVocalActivityMask();
      List inCurve = incoming.getEnergyCurve();
      if (outMask.isEmpty() || outMask.size() != outCurve.size()) {
         return null;
      }

      if (inMask.isEmpty() || inMask.size() != inCurve.size()) {
         return null;
      }

      if (outEnd <= outStart) {
         return null;
      }

      double step = Math.abs(rate) <= Double.MAX_VALUE && rate > 0.0 ? rate : 1.0;
      int inIndex = 0;
      int both = 0;
      int total = 0;
      int index = 0;

      for (int var20 = outMask.size(); index < var20; index++) {
         double time = ((EnergySample)outCurve.get(index)).getTime();
         if (Math.abs(time) <= Double.MAX_VALUE && !(time < outStart)) {
            if (time > outEnd) {
               break;
            }

            total++;
            if (!(((Number)outMask.get(index)).doubleValue() < 0.6)) {
               double target = inStart + (time - outStart) * step;

               while (inIndex + 1 < inCurve.size() && ((EnergySample)inCurve.get(inIndex + 1)).getTime() <= target) {
                  inIndex++;
               }

               if (((Number)inMask.get(inIndex)).doubleValue() >= 0.6) {
                  both++;
               }
            }
         }
      }

      return total > 0 ? (double)both / total : null;
   }

   @Nullable
   public static final Double audibleSecondsBetween(@NotNull TrackAnalysis analysis, double start, double end) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      List curve = analysis.getEnergyCurve();
      if (curve.size() >= 2 && !(end <= start)) {
         Iterable $this$map$iv = curve;
         int $i$f$map = 0;
         Iterable threshold = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : threshold) {
            EnergySample it = (EnergySample)item$iv$iv;
            Collection var21 = destination$iv$iv;
            int var15/* $VF was: $i$a$-map-TransitionPolicyKt$audibleSecondsBetween$energies$1 */ = 0;
            var21.add(it.getEnergy());
         }

         $this$map$iv = (Iterable & List)destination$iv$iv;
         $i$f$map = 0;
         threshold = $this$map$iv;
         destination$iv$iv = new ArrayList();
         $i$f$mapTo = 0;

         for (Object element$iv$iv : threshold) {
            double it = ((Number)element$iv$iv).doubleValue();
            int var16/* $VF was: $i$a$-filter-TransitionPolicyKt$audibleSecondsBetween$energies$2 */ = 0;
            if (Math.abs(it) <= Double.MAX_VALUE && it >= 0.0) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List energies = CollectionsKt.sorted((Iterable & List)destination$iv$iv);
         if (energies.isEmpty()) {
            return null;
         }

         double reference = orZero(((Number)energies.get((int)Math.floor((energies.size() - 1) * 0.85))).doubleValue());
         if (reference <= 0.0) {
            return 0.0;
         }

         double thresholdx = reference * 0.1;
         double first = CollectionsKt.<EnergySample>first(curve).getTime();
         double last = CollectionsKt.<EnergySample>last(curve).getTime();
         if (Math.abs(first) <= Double.MAX_VALUE && Math.abs(last) <= Double.MAX_VALUE && !(last <= first)) {
            double sampleSeconds = (last - first) / (curve.size() - 1);
            double audible = 0.0;

            for (EnergySample point : curve) {
               if (Math.abs(point.getTime()) <= Double.MAX_VALUE && !(point.getTime() < start) && !(point.getTime() > end) && point.getEnergy() >= thresholdx) {
                  audible += sampleSeconds;
               }
            }

            return audible;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static final double audibleTailEnd(@NotNull TrackAnalysis analysis, double end) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      if (Math.abs(end) <= Double.MAX_VALUE && !(end <= 0.0)) {
         List curve = analysis.getEnergyCurve();
         if (curve.size() < 3) {
            return end;
         }

         Iterable $this$map$iv = curve;
         int $i$f$map = 0;
         Iterable threshold = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : threshold) {
            EnergySample step = (EnergySample)item$iv$iv;
            Collection var17 = destination$iv$iv;
            int var13/* $VF was: $i$a$-map-TransitionPolicyKt$audibleTailEnd$energies$1 */ = 0;
            var17.add(step.getEnergy());
         }

         $this$map$iv = (Iterable & List)destination$iv$iv;
         $i$f$map = 0;
         threshold = $this$map$iv;
         destination$iv$iv = new ArrayList();
         $i$f$mapTo = 0;

         for (Object element$iv$iv : threshold) {
            double it = ((Number)element$iv$iv).doubleValue();
            int var14/* $VF was: $i$a$-filter-TransitionPolicyKt$audibleTailEnd$energies$2 */ = 0;
            if (Math.abs(it) <= Double.MAX_VALUE && it >= 0.0) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List energies = CollectionsKt.sorted((Iterable & List)destination$iv$iv);
         if (energies.isEmpty()) {
            return end;
         }

         double reference = ((Number)energies.get((int)Math.floor((energies.size() - 1) * 0.85))).doubleValue();
         if (reference <= 0.0) {
            return end;
         }

         double thresholdx = reference * 0.1;
         List $this$lastOrNull$iv = curve;
         int $i$f$lastOrNull = 0;
         ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());

         Object var10000;
         while (true) {
            if (iterator$iv.hasPrevious()) {
               Object element$iv = iterator$iv.previous();
               EnergySample point = (EnergySample)element$iv;
               int var16/* $VF was: $i$a$-lastOrNull-TransitionPolicyKt$audibleTailEnd$last$1 */ = 0;
               if (!(Math.abs(point.getTime()) <= Double.MAX_VALUE)
                  || !(point.getTime() <= end)
                  || !(Math.abs(point.getEnergy()) <= Double.MAX_VALUE)
                  || !(point.getEnergy() >= thresholdx)) {
                  continue;
               }

               var10000 = (EnergySample)element$iv;
               break;
            }

            var10000 = null;
            break;
         }

         var10000 = var10000;
         if (var10000 == null) {
            return end;
         } else {
            EnergySample last = var10000;
            double span = CollectionsKt.<EnergySample>last(curve).getTime() - CollectionsKt.<EnergySample>first(curve).getTime();
            if (Math.abs(span) <= Double.MAX_VALUE && !(span <= 0.0)) {
               double step = span / (curve.size() - 1);
               double cut = Math.min(end, last.getTime() + step);
               return end - cut < 0.5 ? end : Math.max(0.0, cut);
            } else {
               return end;
            }
         }
      } else {
         return end;
      }
   }

   public static final double audibleStartOf(@NotNull TrackAnalysis analysis) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Double candidates = analysis.getFirstBeat();
      double it = candidates.doubleValue();
      int var5/* $VF was: $i$a$-takeIf-TransitionPolicyKt$audibleStartOf$firstBeat$1 */ = 0;
      Double firstBeat = Math.abs(it) <= Double.MAX_VALUE && it > 0.0 ? candidates : null;
      Double[] var14 = new Double[]{analysis.getAudibleStartTime(), analysis.getPickupTime(), firstBeat};
      Iterable var15 = CollectionsKt.listOfNotNull(var14);
      int $i$f$filter = 0;
      Iterable var16 = var15;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var16) {
         double itx = ((Number)element$iv$iv).doubleValue();
         int var12/* $VF was: $i$a$-filter-TransitionPolicyKt$audibleStartOf$candidates$1 */ = 0;
         if (Math.abs(itx) <= Double.MAX_VALUE && itx >= 0.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List candidatesx = (List)destination$iv$iv;
      Double var10000 = CollectionsKt.minOrNull(candidatesx);
      return var10000 != null ? var10000 : 0.0;
   }

   @Nullable
   public static final Double nearestValue(@NotNull List<Double> values, double target, double tolerance) {
      Intrinsics.checkNotNullParameter(values, "values");
      Iterable $this$filter$iv = values;
      int $i$f$filter = 0;
      Iterable iterator$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : iterator$iv) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var16/* $VF was: $i$a$-filter-TransitionPolicyKt$nearestValue$1 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && Math.abs(it - target) <= tolerance) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      Iterator iterator$ivx = $this$filter$iv.iterator();
      Object var10000;
      if (!iterator$ivx.hasNext()) {
         var10000 = null;
      } else {
         Object minElem$iv = iterator$ivx.next();
         if (!iterator$ivx.hasNext()) {
            var10000 = minElem$iv;
         } else {
            double it = ((Number)minElem$iv).doubleValue();
            int var24/* $VF was: $i$a$-minByOrNull-TransitionPolicyKt$nearestValue$2 */ = 0;
            double minValue$iv = Math.abs(it - target);

            do {
               Object e$iv = iterator$ivx.next();
               double itx = ((Number)e$iv).doubleValue();
               int var18/* $VF was: $i$a$-minByOrNull-TransitionPolicyKt$nearestValue$2x */ = 0;
               double v$iv = Math.abs(itx - target);
               if (Double.compare(minValue$iv, v$iv) > 0) {
                  minElem$iv = e$iv;
                  minValue$iv = v$iv;
               }
            } while (iterator$ivx.hasNext());

            var10000 = minElem$iv;
         }
      }

      return (Double)var10000;
   }

   @NotNull
   public static final List<RankedMixCandidate> rankMixInCandidates(@NotNull TrackAnalysis analysis) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Iterable $this$filter$iv = analysis.getMixInCandidates();
      int $i$f$filter = 0;
      Iterable audibleStart = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : audibleStart) {
         MixCandidate it = (MixCandidate)element$iv$iv;
         int var10/* $VF was: $i$a$-filter-TransitionPolicyKt$rankMixInCandidates$candidates$1 */ = 0;
         if (Math.abs(it.getTime()) <= Double.MAX_VALUE && it.getTime() >= 0.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List candidates = (List)destination$iv$iv;
      if (candidates.isEmpty()) {
         return CollectionsKt.emptyList();
      }

      Double var21 = orZero(analysis.getBeatInterval());
      double it = var21.doubleValue();
      int var27/* $VF was: $i$a$-takeIf-TransitionPolicyKt$rankMixInCandidates$beatSeconds$1 */ = 0;
      double beatSeconds = (it > 0.0 ? var21 : null) != null ? it > 0.0 ? var21 : null : (orZero(analysis.getBpm()) > 0.0 ? 60 / analysis.getBpm() : 0.5);
      double audibleStartx = audibleStartOf(analysis);
      Iterable $this$map$iv = candidates;
      int $i$f$map = 0;
      Iterable var28 = $this$map$iv;
      var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var28) {
         MixCandidate candidate = (MixCandidate)item$iv$iv;
         Collection var18 = destination$iv$ivx;
         int var14/* $VF was: $i$a$-map-TransitionPolicyKt$rankMixInCandidates$1 */ = 0;
         double var10000 = orZero(candidate.getScore());
         Double var10001 = MIX_IN_TYPE_WEIGHT.get(candidate.getType());
         double rankScore = var10000 + (var10001 != null ? var10001 : 0.0);
         if (nearestValue(analysis.getDownbeats(), candidate.getTime(), beatSeconds / 2) != null) {
            rankScore += 0.1;
         }

         if (candidate.getTime() - audibleStartx < beatSeconds * 4) {
            rankScore -= 0.2;
         }

         Double vocal = vocalActivityBetween(analysis, Math.max(audibleStartx, candidate.getTime() - beatSeconds * 16), candidate.getTime());
         if (vocal != null) {
            rankScore += (0.5 - vocal) * 0.4;
         }

         var18.add(new RankedMixCandidate(candidate.getTime(), orZero(candidate.getScore()), candidate.getType(), rankScore, 0.0, false, 48, null));
      }

      var var24 = (Iterable & List)destination$iv$ivx;
      $i$f$map = 0;
      return CollectionsKt.sortedWith(var24, new TransitionPolicyKt$rankMixInCandidates$$inlined$sortedByDescending$1<>());
   }

   private static final List<MixCandidate> mixOutCandidatesOf(TrackAnalysis analysis, double contentEnd) {
      Iterable $this$filter$iv = analysis.getMixOutCandidates();
      int $i$f$filter = 0;
      Iterable $i$f$none = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $i$f$none) {
         MixCandidate it = (MixCandidate)element$iv$iv;
         int var12/* $VF was: $i$a$-filter-TransitionPolicyKt$mixOutCandidatesOf$supplied$1 */ = 0;
         if (Math.abs(it.getTime()) <= Double.MAX_VALUE && it.getTime() > 0.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List supplied = (List)destination$iv$iv;
      Iterable $this$map$iv = supplied;
      int $i$f$map = 0;
      Iterable var21 = $this$map$iv;
      var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var21) {
         MixCandidate var31 = (MixCandidate)item$iv$iv;
         Collection var14 = destination$iv$ivx;
         int var13/* $VF was: $i$a$-map-TransitionPolicyKt$mixOutCandidatesOf$candidates$1 */ = 0;
         var14.add(new MixCandidate(var31.getTime(), orZero(var31.getScore()), var31.getType()));
      }

      $this$filter$iv = CollectionsKt.toMutableList((Collection & List)destination$iv$ivx);
      if (supplied.isEmpty()) {
         double mixOut = orZero(analysis.getMixOutTime());
         double outroStart = orZero(analysis.getOutroStartTime());
         if (mixOut > 0.0 && mixOut < contentEnd - 1) {
            ((Collection)$this$filter$iv).add(new MixCandidate(mixOut, 0.95, "energy_cliff"));
         }

         if (outroStart > 0.0 && outroStart < contentEnd - 1) {
            ((Collection)$this$filter$iv).add(new MixCandidate(outroStart, 0.9, "outro_start"));
         }
      }

      var $this$none$iv = (Iterable & List)$this$filter$iv;
      int $i$f$nonex = 0;
      boolean var10000;
      if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
         var10000 = true;
      } else {
         label89: {
            for (Object element$iv : $this$none$iv) {
               MixCandidate it = (MixCandidate)element$iv;
               int var29/* $VF was: $i$a$-none-TransitionPolicyKt$mixOutCandidatesOf$1 */ = 0;
               if (Math.abs(it.getTime() - contentEnd) < 0.05) {
                  var10000 = false;
                  break label89;
               }
            }

            var10000 = true;
         }
      }

      if (var10000) {
         ((Collection)$this$filter$iv).add(new MixCandidate(contentEnd, 0.75, "content_end"));
      }

      return $this$filter$iv;
   }

   private static final double resolveContentEnd(TrackAnalysis analysis, double contentEnd, double duration) {
      Double var5 = orZero(contentEnd);
      double it = var5.doubleValue();
      int var8/* $VF was: $i$a$-takeIf-TransitionPolicyKt$resolveContentEnd$1 */ = 0;
      Double var10000 = it != 0.0 ? var5 : null;
      double var14;
      if ((it != 0.0 ? var5 : null) != null) {
         var14 = var10000;
      } else {
         Double var11 = orZero(analysis.getContentEndTime());
         double itx = var11.doubleValue();
         int var9/* $VF was: $i$a$-takeIf-TransitionPolicyKt$resolveContentEnd$2 */ = 0;
         Double var15 = itx != 0.0 ? var11 : null;
         if ((itx != 0.0 ? var11 : null) != null) {
            var14 = var15;
         } else {
            Double var12 = orZero(duration);
            double itxx = var12.doubleValue();
            int var10/* $VF was: $i$a$-takeIf-TransitionPolicyKt$resolveContentEnd$3 */ = 0;
            var14 = (itxx != 0.0 ? var12 : null) != null ? itxx != 0.0 ? var12 : null : orZero(analysis.getDuration());
         }
      }

      return var14;
   }

   @NotNull
   public static final List<RankedMixCandidate> rankMixOutCandidates(@NotNull TrackAnalysis analysis, double contentEnd, double duration) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      double end = resolveContentEnd(analysis, contentEnd, duration);
      if (end <= 0.0) {
         return CollectionsKt.emptyList();
      }

      Iterable $this$filter$iv = mixOutCandidatesOf(analysis, end);
      int $i$f$map = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         MixCandidate it = (MixCandidate)item$iv$iv;
         Collection var17 = destination$iv$iv;
         int var15/* $VF was: $i$a$-map-TransitionPolicyKt$rankMixOutCandidates$1 */ = 0;
         Double measured = audibleSecondsBetween(analysis, it.getTime(), end);
         Double var10006 = MIX_OUT_TYPE_SCORE.get(it.getType());
         var17.add(
            new RankedMixCandidate(
               it.getTime(),
               it.getScore(),
               it.getType(),
               it.getScore() + (var10006 != null ? var10006 : 0.0),
               measured != null ? measured : Math.max(0.0, end - it.getTime()),
               measured != null
            )
         );
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$map = 0;
      $this$filterTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         RankedMixCandidate it = (RankedMixCandidate)element$iv$iv;
         int var27/* $VF was: $i$a$-filter-TransitionPolicyKt$rankMixOutCandidates$2 */ = 0;
         if (it.getDiscardedMusicSeconds() <= 12.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var var10000 = (Iterable & List)destination$iv$iv;
      Comparator var19 = new TransitionPolicyKt$rankMixOutCandidates$$inlined$compareByDescending$1();
      return CollectionsKt.sortedWith(var10000, new TransitionPolicyKt$rankMixOutCandidates$$inlined$thenByDescending$1<>(var19));
   }

   @NotNull
   public static final MixOutAnchor resolveMixOutAnchor(@NotNull TrackAnalysis analysis, double contentEnd, double duration) {
      RankedMixCandidate best;
      MixOutAnchor var10000;
      double var10002;
      String var10003;
      label20: {
         Intrinsics.checkNotNullParameter(analysis, "analysis");
         double end = resolveContentEnd(analysis, contentEnd, duration);
         best = CollectionsKt.firstOrNull(rankMixOutCandidates(analysis, end, duration));
         var10000 = new MixOutAnchor;
         var10002 = best != null ? best.getTime() : end;
         if (best != null) {
            var10003 = best.getType();
            if (var10003 != null) {
               break label20;
            }
         }

         var10003 = "content_end";
      }

      var10000./* $VF: Unable to resugar constructor */<init>(var10002, var10003, best != null ? best.getDiscardedMusicSeconds() : 0.0);
      return var10000;
   }

   @NotNull
   public static final TransitionPolicyVerdict assessTransitionTier(@NotNull TrackAnalysis analysis, @NotNull TrackAnalysis nextAnalysis, boolean advanced) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Intrinsics.checkNotNullParameter(nextAnalysis, "nextAnalysis");
      double outgoingBpm = orZero(analysis.getBpm());
      double incomingBpm = orZero(nextAnalysis.getBpm());
      double outgoingConfidence = orZero(analysis.getBeatConfidence());
      double incomingConfidence = orZero(nextAnalysis.getBeatConfidence());
      double floorConfidence = Math.min(outgoingConfidence, incomingConfidence);
      List reasons = new ArrayList();
      if (outgoingBpm < 40.0 || outgoingBpm > 220.0) {
         reasons.add("outgoing-tempo");
      }

      if (incomingBpm < 40.0 || incomingBpm > 220.0) {
         reasons.add("incoming-tempo");
      }

      if (!reasons.isEmpty()) {
         return new TransitionPolicyVerdict(TransitionTier.PLAIN_CROSSFADE, reasons, floorConfidence);
      }

      if (outgoingConfidence < 0.2 && incomingConfidence < 0.2) {
         return new TransitionPolicyVerdict(TransitionTier.PLAIN_CROSSFADE, CollectionsKt.listOf("beat-confidence"), floorConfidence);
      }

      if (!stretchReachable(outgoingBpm, incomingBpm)) {
         reasons.add("tempo-distance");
      }

      if (outgoingConfidence < 0.55 || incomingConfidence < 0.55) {
         reasons.add("beat-confidence");
      }

      return new TransitionPolicyVerdict(reasons.isEmpty() ? TransitionTier.BEATMATCHED : TransitionTier.DJ_ASSISTED, reasons, floorConfidence);
   }

   static {
      Pair[] var0 = new Pair[]{TuplesKt.to("main_drop", 0.5), TuplesKt.to("intro_drop", 0.4), TuplesKt.to("pickup", 0.15), TuplesKt.to("phrase", 0.1)};
      MIX_IN_TYPE_WEIGHT = MapsKt.mapOf(var0);
      var0 = new Pair[]{
         TuplesKt.to("energy_cliff", 0.95), TuplesKt.to("interior_mix_out", 0.95), TuplesKt.to("outro_start", 0.9), TuplesKt.to("content_end", 0.75)
      };
      MIX_OUT_TYPE_SCORE = MapsKt.mapOf(var0);
   }
}
