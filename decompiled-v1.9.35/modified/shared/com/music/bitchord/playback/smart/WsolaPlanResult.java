package com.music.bitchord.playback.smart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003",
   d2 = {
         "Lcom/music/bitchord/playback/smart/WsolaPlanResult;",
         "",
         "Refused",
         "Planned",
         "Lcom/music/bitchord/playback/smart/WsolaPlanResult$Planned;",
         "Lcom/music/bitchord/playback/smart/WsolaPlanResult$Refused;",
         "shared"
   }
)
public sealed interface WsolaPlanResult permits WsolaPlanResult.Planned, WsolaPlanResult.Refused {
   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b>\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003JÑ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0005HÆ\u0001J\u0014\u0010K\u001a\u00020\t2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0083\u0004J\n\u0010N\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010O\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 ¨\u0006P",
      d2 = {
            "Lcom/music/bitchord/playback/smart/WsolaPlanResult$Planned;",
            "Lcom/music/bitchord/playback/smart/WsolaPlanResult;",
            "tier",
            "Lcom/music/bitchord/playback/smart/TransitionTier;",
            "beatConfidence",
            "",
            "mixOutType",
            "",
            "vocalClash",
            "",
            "transitionStart",
            "transitionEnd",
            "overlapSeconds",
            "beats",
            "",
            "fadeBeats",
            "handoffFraction",
            "bedPosition",
            "bassSwapFraction",
            "filterSweep",
            "outgoingBpm",
            "incomingBpm",
            "stretchRatio",
            "incomingCueTime",
            "incomingDropTime",
            "incomingHandoffTime",
            "incomingResumeTime",
            "<init>",
            "(Lcom/music/bitchord/playback/smart/TransitionTier;DLjava/lang/String;ZDDDIIDDDDDDDDDDD)V",
            "getTier",
            "()Lcom/music/bitchord/playback/smart/TransitionTier;",
            "getBeatConfidence",
            "()D",
            "getMixOutType",
            "()Ljava/lang/String;",
            "getVocalClash",
            "()Z",
            "getTransitionStart",
            "getTransitionEnd",
            "getOverlapSeconds",
            "getBeats",
            "()I",
            "getFadeBeats",
            "getHandoffFraction",
            "getBedPosition",
            "getBassSwapFraction",
            "getFilterSweep",
            "getOutgoingBpm",
            "getIncomingBpm",
            "getStretchRatio",
            "getIncomingCueTime",
            "getIncomingDropTime",
            "getIncomingHandoffTime",
            "getIncomingResumeTime",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "component6",
            "component7",
            "component8",
            "component9",
            "component10",
            "component11",
            "component12",
            "component13",
            "component14",
            "component15",
            "component16",
            "component17",
            "component18",
            "component19",
            "component20",
            "copy",
            "equals",
            "other",
            "",
            "hashCode",
            "toString",
            "shared"
      }
   )
   final class Planned implements WsolaPlanResult {
      @NotNull
      private final TransitionTier tier;
      private final double beatConfidence;
      @NotNull
      private final String mixOutType;
      private final boolean vocalClash;
      private final double transitionStart;
      private final double transitionEnd;
      private final double overlapSeconds;
      private final int beats;
      private final int fadeBeats;
      private final double handoffFraction;
      private final double bedPosition;
      private final double bassSwapFraction;
      private final double filterSweep;
      private final double outgoingBpm;
      private final double incomingBpm;
      private final double stretchRatio;
      private final double incomingCueTime;
      private final double incomingDropTime;
      private final double incomingHandoffTime;
      private final double incomingResumeTime;

      public Planned(
         @NotNull TransitionTier tier,
         double beatConfidence,
         @NotNull String mixOutType,
         boolean vocalClash,
         double transitionStart,
         double transitionEnd,
         double overlapSeconds,
         int beats,
         int fadeBeats,
         double handoffFraction,
         double bedPosition,
         double bassSwapFraction,
         double filterSweep,
         double outgoingBpm,
         double incomingBpm,
         double stretchRatio,
         double incomingCueTime,
         double incomingDropTime,
         double incomingHandoffTime,
         double incomingResumeTime
      ) {
         Intrinsics.checkNotNullParameter(tier, "tier");
         Intrinsics.checkNotNullParameter(mixOutType, "mixOutType");
         super();
         this.tier = tier;
         this.beatConfidence = beatConfidence;
         this.mixOutType = mixOutType;
         this.vocalClash = vocalClash;
         this.transitionStart = transitionStart;
         this.transitionEnd = transitionEnd;
         this.overlapSeconds = overlapSeconds;
         this.beats = beats;
         this.fadeBeats = fadeBeats;
         this.handoffFraction = handoffFraction;
         this.bedPosition = bedPosition;
         this.bassSwapFraction = bassSwapFraction;
         this.filterSweep = filterSweep;
         this.outgoingBpm = outgoingBpm;
         this.incomingBpm = incomingBpm;
         this.stretchRatio = stretchRatio;
         this.incomingCueTime = incomingCueTime;
         this.incomingDropTime = incomingDropTime;
         this.incomingHandoffTime = incomingHandoffTime;
         this.incomingResumeTime = incomingResumeTime;
      }

      @NotNull
      public final TransitionTier getTier() {
         return this.tier;
      }

      public final double getBeatConfidence() {
         return this.beatConfidence;
      }

      @NotNull
      public final String getMixOutType() {
         return this.mixOutType;
      }

      public final boolean getVocalClash() {
         return this.vocalClash;
      }

      public final double getTransitionStart() {
         return this.transitionStart;
      }

      public final double getTransitionEnd() {
         return this.transitionEnd;
      }

      public final double getOverlapSeconds() {
         return this.overlapSeconds;
      }

      public final int getBeats() {
         return this.beats;
      }

      public final int getFadeBeats() {
         return this.fadeBeats;
      }

      public final double getHandoffFraction() {
         return this.handoffFraction;
      }

      public final double getBedPosition() {
         return this.bedPosition;
      }

      public final double getBassSwapFraction() {
         return this.bassSwapFraction;
      }

      public final double getFilterSweep() {
         return this.filterSweep;
      }

      public final double getOutgoingBpm() {
         return this.outgoingBpm;
      }

      public final double getIncomingBpm() {
         return this.incomingBpm;
      }

      public final double getStretchRatio() {
         return this.stretchRatio;
      }

      public final double getIncomingCueTime() {
         return this.incomingCueTime;
      }

      public final double getIncomingDropTime() {
         return this.incomingDropTime;
      }

      public final double getIncomingHandoffTime() {
         return this.incomingHandoffTime;
      }

      public final double getIncomingResumeTime() {
         return this.incomingResumeTime;
      }

      @NotNull
      public final TransitionTier component1() {
         return this.tier;
      }

      public final double component2() {
         return this.beatConfidence;
      }

      @NotNull
      public final String component3() {
         return this.mixOutType;
      }

      public final boolean component4() {
         return this.vocalClash;
      }

      public final double component5() {
         return this.transitionStart;
      }

      public final double component6() {
         return this.transitionEnd;
      }

      public final double component7() {
         return this.overlapSeconds;
      }

      public final int component8() {
         return this.beats;
      }

      public final int component9() {
         return this.fadeBeats;
      }

      public final double component10() {
         return this.handoffFraction;
      }

      public final double component11() {
         return this.bedPosition;
      }

      public final double component12() {
         return this.bassSwapFraction;
      }

      public final double component13() {
         return this.filterSweep;
      }

      public final double component14() {
         return this.outgoingBpm;
      }

      public final double component15() {
         return this.incomingBpm;
      }

      public final double component16() {
         return this.stretchRatio;
      }

      public final double component17() {
         return this.incomingCueTime;
      }

      public final double component18() {
         return this.incomingDropTime;
      }

      public final double component19() {
         return this.incomingHandoffTime;
      }

      public final double component20() {
         return this.incomingResumeTime;
      }

      @NotNull
      public final WsolaPlanResult.Planned copy(
         @NotNull TransitionTier tier,
         double beatConfidence,
         @NotNull String mixOutType,
         boolean vocalClash,
         double transitionStart,
         double transitionEnd,
         double overlapSeconds,
         int beats,
         int fadeBeats,
         double handoffFraction,
         double bedPosition,
         double bassSwapFraction,
         double filterSweep,
         double outgoingBpm,
         double incomingBpm,
         double stretchRatio,
         double incomingCueTime,
         double incomingDropTime,
         double incomingHandoffTime,
         double incomingResumeTime
      ) {
         Intrinsics.checkNotNullParameter(tier, "tier");
         Intrinsics.checkNotNullParameter(mixOutType, "mixOutType");
         return new WsolaPlanResult.Planned(
            tier,
            beatConfidence,
            mixOutType,
            vocalClash,
            transitionStart,
            transitionEnd,
            overlapSeconds,
            beats,
            fadeBeats,
            handoffFraction,
            bedPosition,
            bassSwapFraction,
            filterSweep,
            outgoingBpm,
            incomingBpm,
            stretchRatio,
            incomingCueTime,
            incomingDropTime,
            incomingHandoffTime,
            incomingResumeTime
         );
      }

      @NotNull
      @Override
      public String toString() {
         return "Planned(tier="
            + this.tier
            + ", beatConfidence="
            + this.beatConfidence
            + ", mixOutType="
            + this.mixOutType
            + ", vocalClash="
            + this.vocalClash
            + ", transitionStart="
            + this.transitionStart
            + ", transitionEnd="
            + this.transitionEnd
            + ", overlapSeconds="
            + this.overlapSeconds
            + ", beats="
            + this.beats
            + ", fadeBeats="
            + this.fadeBeats
            + ", handoffFraction="
            + this.handoffFraction
            + ", bedPosition="
            + this.bedPosition
            + ", bassSwapFraction="
            + this.bassSwapFraction
            + ", filterSweep="
            + this.filterSweep
            + ", outgoingBpm="
            + this.outgoingBpm
            + ", incomingBpm="
            + this.incomingBpm
            + ", stretchRatio="
            + this.stretchRatio
            + ", incomingCueTime="
            + this.incomingCueTime
            + ", incomingDropTime="
            + this.incomingDropTime
            + ", incomingHandoffTime="
            + this.incomingHandoffTime
            + ", incomingResumeTime="
            + this.incomingResumeTime
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.tier.hashCode();
         result = result * 31 + Double.hashCode(this.beatConfidence);
         result = result * 31 + this.mixOutType.hashCode();
         result = result * 31 + Boolean.hashCode(this.vocalClash);
         result = result * 31 + Double.hashCode(this.transitionStart);
         result = result * 31 + Double.hashCode(this.transitionEnd);
         result = result * 31 + Double.hashCode(this.overlapSeconds);
         result = result * 31 + Integer.hashCode(this.beats);
         result = result * 31 + Integer.hashCode(this.fadeBeats);
         result = result * 31 + Double.hashCode(this.handoffFraction);
         result = result * 31 + Double.hashCode(this.bedPosition);
         result = result * 31 + Double.hashCode(this.bassSwapFraction);
         result = result * 31 + Double.hashCode(this.filterSweep);
         result = result * 31 + Double.hashCode(this.outgoingBpm);
         result = result * 31 + Double.hashCode(this.incomingBpm);
         result = result * 31 + Double.hashCode(this.stretchRatio);
         result = result * 31 + Double.hashCode(this.incomingCueTime);
         result = result * 31 + Double.hashCode(this.incomingDropTime);
         result = result * 31 + Double.hashCode(this.incomingHandoffTime);
         return result * 31 + Double.hashCode(this.incomingResumeTime);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof WsolaPlanResult.Planned var2)) {
            return false;
         } else if (this.tier != var2.tier) {
            return false;
         } else if (Double.compare(this.beatConfidence, var2.beatConfidence) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.mixOutType, var2.mixOutType)) {
            return false;
         } else if (this.vocalClash != var2.vocalClash) {
            return false;
         } else if (Double.compare(this.transitionStart, var2.transitionStart) != 0) {
            return false;
         } else if (Double.compare(this.transitionEnd, var2.transitionEnd) != 0) {
            return false;
         } else if (Double.compare(this.overlapSeconds, var2.overlapSeconds) != 0) {
            return false;
         } else if (this.beats != var2.beats) {
            return false;
         } else if (this.fadeBeats != var2.fadeBeats) {
            return false;
         } else if (Double.compare(this.handoffFraction, var2.handoffFraction) != 0) {
            return false;
         } else if (Double.compare(this.bedPosition, var2.bedPosition) != 0) {
            return false;
         } else if (Double.compare(this.bassSwapFraction, var2.bassSwapFraction) != 0) {
            return false;
         } else if (Double.compare(this.filterSweep, var2.filterSweep) != 0) {
            return false;
         } else if (Double.compare(this.outgoingBpm, var2.outgoingBpm) != 0) {
            return false;
         } else if (Double.compare(this.incomingBpm, var2.incomingBpm) != 0) {
            return false;
         } else if (Double.compare(this.stretchRatio, var2.stretchRatio) != 0) {
            return false;
         } else if (Double.compare(this.incomingCueTime, var2.incomingCueTime) != 0) {
            return false;
         } else if (Double.compare(this.incomingDropTime, var2.incomingDropTime) != 0) {
            return false;
         } else {
            return Double.compare(this.incomingHandoffTime, var2.incomingHandoffTime) != 0
               ? false
               : Double.compare(this.incomingResumeTime, var2.incomingResumeTime) == 0;
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011",
      d2 = {
            "Lcom/music/bitchord/playback/smart/WsolaPlanResult$Refused;",
            "Lcom/music/bitchord/playback/smart/WsolaPlanResult;",
            "reason",
            "",
            "<init>",
            "(Ljava/lang/String;)V",
            "getReason",
            "()Ljava/lang/String;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "shared"
      }
   )
   final class Refused implements WsolaPlanResult {
      @NotNull
      private final String reason;

      public Refused(@NotNull String reason) {
         Intrinsics.checkNotNullParameter(reason, "reason");
         super();
         this.reason = reason;
      }

      @NotNull
      public final String getReason() {
         return this.reason;
      }

      @NotNull
      public final String component1() {
         return this.reason;
      }

      @NotNull
      public final WsolaPlanResult.Refused copy(@NotNull String reason) {
         Intrinsics.checkNotNullParameter(reason, "reason");
         return new WsolaPlanResult.Refused(reason);
      }

      @NotNull
      @Override
      public String toString() {
         return "Refused(reason=" + this.reason + ")";
      }

      @Override
      public int hashCode() {
         return this.reason.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof WsolaPlanResult.Refused var2) ? false : Intrinsics.areEqual(this.reason, var2.reason);
         }
      }
   }
}
