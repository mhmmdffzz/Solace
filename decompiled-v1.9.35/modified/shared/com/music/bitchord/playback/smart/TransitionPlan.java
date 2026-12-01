package com.music.bitchord.playback.smart;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b'\n\u0002\u0010\t\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\t\u0012\b\b\u0002\u0010\u001f\u001a\u00020\t\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010!\u001a\u00020\t\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\t\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070%¢\u0006\u0004\b&\u0010'J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\tHÆ\u0003J\t\u0010U\u001a\u00020\tHÆ\u0003J\t\u0010V\u001a\u00020\tHÆ\u0003J\t\u0010W\u001a\u00020\rHÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\t\u0010Y\u001a\u00020\tHÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\t\u0010[\u001a\u00020\tHÆ\u0003J\t\u0010\\\u001a\u00020\tHÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\t\u0010^\u001a\u00020\tHÆ\u0003J\t\u0010_\u001a\u00020\u0016HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\tHÆ\u0003J\t\u0010b\u001a\u00020\tHÆ\u0003J\t\u0010c\u001a\u00020\tHÆ\u0003J\t\u0010d\u001a\u00020\tHÆ\u0003J\t\u0010e\u001a\u00020\u001dHÆ\u0003J\t\u0010f\u001a\u00020\tHÆ\u0003J\t\u0010g\u001a\u00020\tHÆ\u0003J\t\u0010h\u001a\u00020\tHÆ\u0003J\t\u0010i\u001a\u00020\tHÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\u000f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00070%HÆ\u0003J±\u0002\u0010m\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\t2\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\t2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070%HÆ\u0001J\u0014\u0010n\u001a\u00020\u00032\b\u0010o\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010p\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010q\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b>\u0010/R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b@\u0010/R\u0011\u0010\u001b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u001e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bD\u0010/R\u0011\u0010\u001f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u0011\u0010 \u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bF\u0010/R\u0011\u0010!\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bG\u0010/R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0011\u0010#\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bI\u0010/R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070%¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0011\u0010L\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006r",
   d2 = {
         "Lcom/music/bitchord/playback/smart/TransitionPlan;",
         "",
         "shouldStart",
         "",
         "markerVisible",
         "blocked",
         "reason",
         "",
         "transitionStart",
         "",
         "transitionEnd",
         "fadeSeconds",
         "transitionStyle",
         "Lcom/music/bitchord/playback/smart/TransitionStyle;",
         "incomingCueTime",
         "incomingHandoffTime",
         "incomingPlaybackRate",
         "outgoingPlaybackRate",
         "handoffStartSeconds",
         "handoffDuration",
         "pickupSeconds",
         "transitionBeats",
         "",
         "bassSwap",
         "handoffFraction",
         "bedPosition",
         "bassSwapFraction",
         "filterSweep",
         "filterVariant",
         "Lcom/music/bitchord/playback/smart/FilterTransitionVariant;",
         "vocalOverlap",
         "outgoingBpm",
         "incomingBpm",
         "beatSeconds",
         "phaseLock",
         "echoSeconds",
         "policyReasons",
         "",
         "<init>",
         "(ZZZLjava/lang/String;DDDLcom/music/bitchord/playback/smart/TransitionStyle;DDDDDDDIZDDDDLcom/music/bitchord/playback/smart/FilterTransitionVariant;DDDDZDLjava/util/List;)V",
         "getShouldStart",
         "()Z",
         "getMarkerVisible",
         "getBlocked",
         "getReason",
         "()Ljava/lang/String;",
         "getTransitionStart",
         "()D",
         "getTransitionEnd",
         "getFadeSeconds",
         "getTransitionStyle",
         "()Lcom/music/bitchord/playback/smart/TransitionStyle;",
         "getIncomingCueTime",
         "getIncomingHandoffTime",
         "getIncomingPlaybackRate",
         "getOutgoingPlaybackRate",
         "getHandoffStartSeconds",
         "getHandoffDuration",
         "getPickupSeconds",
         "getTransitionBeats",
         "()I",
         "getBassSwap",
         "getHandoffFraction",
         "getBedPosition",
         "getBassSwapFraction",
         "getFilterSweep",
         "getFilterVariant",
         "()Lcom/music/bitchord/playback/smart/FilterTransitionVariant;",
         "getVocalOverlap",
         "getOutgoingBpm",
         "getIncomingBpm",
         "getBeatSeconds",
         "getPhaseLock",
         "getEchoSeconds",
         "getPolicyReasons",
         "()Ljava/util/List;",
         "fadeMs",
         "",
         "getFadeMs",
         "()J",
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
         "component21",
         "component22",
         "component23",
         "component24",
         "component25",
         "component26",
         "component27",
         "component28",
         "component29",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "shared"
   }
)
public final class TransitionPlan {
   private final boolean shouldStart;
   private final boolean markerVisible;
   private final boolean blocked;
   @NotNull
   private final String reason;
   private final double transitionStart;
   private final double transitionEnd;
   private final double fadeSeconds;
   @NotNull
   private final TransitionStyle transitionStyle;
   private final double incomingCueTime;
   private final double incomingHandoffTime;
   private final double incomingPlaybackRate;
   private final double outgoingPlaybackRate;
   private final double handoffStartSeconds;
   private final double handoffDuration;
   private final double pickupSeconds;
   private final int transitionBeats;
   private final boolean bassSwap;
   private final double handoffFraction;
   private final double bedPosition;
   private final double bassSwapFraction;
   private final double filterSweep;
   @NotNull
   private final FilterTransitionVariant filterVariant;
   private final double vocalOverlap;
   private final double outgoingBpm;
   private final double incomingBpm;
   private final double beatSeconds;
   private final boolean phaseLock;
   private final double echoSeconds;
   @NotNull
   private final List<String> policyReasons;

   public TransitionPlan(
      boolean shouldStart,
      boolean markerVisible,
      boolean blocked,
      @NotNull String reason,
      double transitionStart,
      double transitionEnd,
      double fadeSeconds,
      @NotNull TransitionStyle transitionStyle,
      double incomingCueTime,
      double incomingHandoffTime,
      double incomingPlaybackRate,
      double outgoingPlaybackRate,
      double handoffStartSeconds,
      double handoffDuration,
      double pickupSeconds,
      int transitionBeats,
      boolean bassSwap,
      double handoffFraction,
      double bedPosition,
      double bassSwapFraction,
      double filterSweep,
      @NotNull FilterTransitionVariant filterVariant,
      double vocalOverlap,
      double outgoingBpm,
      double incomingBpm,
      double beatSeconds,
      boolean phaseLock,
      double echoSeconds,
      @NotNull List<String> policyReasons
   ) {
      Intrinsics.checkNotNullParameter(reason, "reason");
      Intrinsics.checkNotNullParameter(transitionStyle, "transitionStyle");
      Intrinsics.checkNotNullParameter(filterVariant, "filterVariant");
      Intrinsics.checkNotNullParameter(policyReasons, "policyReasons");
      super();
      this.shouldStart = shouldStart;
      this.markerVisible = markerVisible;
      this.blocked = blocked;
      this.reason = reason;
      this.transitionStart = transitionStart;
      this.transitionEnd = transitionEnd;
      this.fadeSeconds = fadeSeconds;
      this.transitionStyle = transitionStyle;
      this.incomingCueTime = incomingCueTime;
      this.incomingHandoffTime = incomingHandoffTime;
      this.incomingPlaybackRate = incomingPlaybackRate;
      this.outgoingPlaybackRate = outgoingPlaybackRate;
      this.handoffStartSeconds = handoffStartSeconds;
      this.handoffDuration = handoffDuration;
      this.pickupSeconds = pickupSeconds;
      this.transitionBeats = transitionBeats;
      this.bassSwap = bassSwap;
      this.handoffFraction = handoffFraction;
      this.bedPosition = bedPosition;
      this.bassSwapFraction = bassSwapFraction;
      this.filterSweep = filterSweep;
      this.filterVariant = filterVariant;
      this.vocalOverlap = vocalOverlap;
      this.outgoingBpm = outgoingBpm;
      this.incomingBpm = incomingBpm;
      this.beatSeconds = beatSeconds;
      this.phaseLock = phaseLock;
      this.echoSeconds = echoSeconds;
      this.policyReasons = policyReasons;
   }

   public final boolean getShouldStart() {
      return this.shouldStart;
   }

   public final boolean getMarkerVisible() {
      return this.markerVisible;
   }

   public final boolean getBlocked() {
      return this.blocked;
   }

   @NotNull
   public final String getReason() {
      return this.reason;
   }

   public final double getTransitionStart() {
      return this.transitionStart;
   }

   public final double getTransitionEnd() {
      return this.transitionEnd;
   }

   public final double getFadeSeconds() {
      return this.fadeSeconds;
   }

   @NotNull
   public final TransitionStyle getTransitionStyle() {
      return this.transitionStyle;
   }

   public final double getIncomingCueTime() {
      return this.incomingCueTime;
   }

   public final double getIncomingHandoffTime() {
      return this.incomingHandoffTime;
   }

   public final double getIncomingPlaybackRate() {
      return this.incomingPlaybackRate;
   }

   public final double getOutgoingPlaybackRate() {
      return this.outgoingPlaybackRate;
   }

   public final double getHandoffStartSeconds() {
      return this.handoffStartSeconds;
   }

   public final double getHandoffDuration() {
      return this.handoffDuration;
   }

   public final double getPickupSeconds() {
      return this.pickupSeconds;
   }

   public final int getTransitionBeats() {
      return this.transitionBeats;
   }

   public final boolean getBassSwap() {
      return this.bassSwap;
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

   @NotNull
   public final FilterTransitionVariant getFilterVariant() {
      return this.filterVariant;
   }

   public final double getVocalOverlap() {
      return this.vocalOverlap;
   }

   public final double getOutgoingBpm() {
      return this.outgoingBpm;
   }

   public final double getIncomingBpm() {
      return this.incomingBpm;
   }

   public final double getBeatSeconds() {
      return this.beatSeconds;
   }

   public final boolean getPhaseLock() {
      return this.phaseLock;
   }

   public final double getEchoSeconds() {
      return this.echoSeconds;
   }

   @NotNull
   public final List<String> getPolicyReasons() {
      return this.policyReasons;
   }

   public final long getFadeMs() {
      return MathKt.roundToLong(this.fadeSeconds * 1000);
   }

   public final boolean component1() {
      return this.shouldStart;
   }

   public final boolean component2() {
      return this.markerVisible;
   }

   public final boolean component3() {
      return this.blocked;
   }

   @NotNull
   public final String component4() {
      return this.reason;
   }

   public final double component5() {
      return this.transitionStart;
   }

   public final double component6() {
      return this.transitionEnd;
   }

   public final double component7() {
      return this.fadeSeconds;
   }

   @NotNull
   public final TransitionStyle component8() {
      return this.transitionStyle;
   }

   public final double component9() {
      return this.incomingCueTime;
   }

   public final double component10() {
      return this.incomingHandoffTime;
   }

   public final double component11() {
      return this.incomingPlaybackRate;
   }

   public final double component12() {
      return this.outgoingPlaybackRate;
   }

   public final double component13() {
      return this.handoffStartSeconds;
   }

   public final double component14() {
      return this.handoffDuration;
   }

   public final double component15() {
      return this.pickupSeconds;
   }

   public final int component16() {
      return this.transitionBeats;
   }

   public final boolean component17() {
      return this.bassSwap;
   }

   public final double component18() {
      return this.handoffFraction;
   }

   public final double component19() {
      return this.bedPosition;
   }

   public final double component20() {
      return this.bassSwapFraction;
   }

   public final double component21() {
      return this.filterSweep;
   }

   @NotNull
   public final FilterTransitionVariant component22() {
      return this.filterVariant;
   }

   public final double component23() {
      return this.vocalOverlap;
   }

   public final double component24() {
      return this.outgoingBpm;
   }

   public final double component25() {
      return this.incomingBpm;
   }

   public final double component26() {
      return this.beatSeconds;
   }

   public final boolean component27() {
      return this.phaseLock;
   }

   public final double component28() {
      return this.echoSeconds;
   }

   @NotNull
   public final List<String> component29() {
      return this.policyReasons;
   }

   @NotNull
   public final TransitionPlan copy(
      boolean shouldStart,
      boolean markerVisible,
      boolean blocked,
      @NotNull String reason,
      double transitionStart,
      double transitionEnd,
      double fadeSeconds,
      @NotNull TransitionStyle transitionStyle,
      double incomingCueTime,
      double incomingHandoffTime,
      double incomingPlaybackRate,
      double outgoingPlaybackRate,
      double handoffStartSeconds,
      double handoffDuration,
      double pickupSeconds,
      int transitionBeats,
      boolean bassSwap,
      double handoffFraction,
      double bedPosition,
      double bassSwapFraction,
      double filterSweep,
      @NotNull FilterTransitionVariant filterVariant,
      double vocalOverlap,
      double outgoingBpm,
      double incomingBpm,
      double beatSeconds,
      boolean phaseLock,
      double echoSeconds,
      @NotNull List<String> policyReasons
   ) {
      Intrinsics.checkNotNullParameter(reason, "reason");
      Intrinsics.checkNotNullParameter(transitionStyle, "transitionStyle");
      Intrinsics.checkNotNullParameter(filterVariant, "filterVariant");
      Intrinsics.checkNotNullParameter(policyReasons, "policyReasons");
      return new TransitionPlan(
         shouldStart,
         markerVisible,
         blocked,
         reason,
         transitionStart,
         transitionEnd,
         fadeSeconds,
         transitionStyle,
         incomingCueTime,
         incomingHandoffTime,
         incomingPlaybackRate,
         outgoingPlaybackRate,
         handoffStartSeconds,
         handoffDuration,
         pickupSeconds,
         transitionBeats,
         bassSwap,
         handoffFraction,
         bedPosition,
         bassSwapFraction,
         filterSweep,
         filterVariant,
         vocalOverlap,
         outgoingBpm,
         incomingBpm,
         beatSeconds,
         phaseLock,
         echoSeconds,
         policyReasons
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "TransitionPlan(shouldStart="
         + this.shouldStart
         + ", markerVisible="
         + this.markerVisible
         + ", blocked="
         + this.blocked
         + ", reason="
         + this.reason
         + ", transitionStart="
         + this.transitionStart
         + ", transitionEnd="
         + this.transitionEnd
         + ", fadeSeconds="
         + this.fadeSeconds
         + ", transitionStyle="
         + this.transitionStyle
         + ", incomingCueTime="
         + this.incomingCueTime
         + ", incomingHandoffTime="
         + this.incomingHandoffTime
         + ", incomingPlaybackRate="
         + this.incomingPlaybackRate
         + ", outgoingPlaybackRate="
         + this.outgoingPlaybackRate
         + ", handoffStartSeconds="
         + this.handoffStartSeconds
         + ", handoffDuration="
         + this.handoffDuration
         + ", pickupSeconds="
         + this.pickupSeconds
         + ", transitionBeats="
         + this.transitionBeats
         + ", bassSwap="
         + this.bassSwap
         + ", handoffFraction="
         + this.handoffFraction
         + ", bedPosition="
         + this.bedPosition
         + ", bassSwapFraction="
         + this.bassSwapFraction
         + ", filterSweep="
         + this.filterSweep
         + ", filterVariant="
         + this.filterVariant
         + ", vocalOverlap="
         + this.vocalOverlap
         + ", outgoingBpm="
         + this.outgoingBpm
         + ", incomingBpm="
         + this.incomingBpm
         + ", beatSeconds="
         + this.beatSeconds
         + ", phaseLock="
         + this.phaseLock
         + ", echoSeconds="
         + this.echoSeconds
         + ", policyReasons="
         + this.policyReasons
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Boolean.hashCode(this.shouldStart);
      result = result * 31 + Boolean.hashCode(this.markerVisible);
      result = result * 31 + Boolean.hashCode(this.blocked);
      result = result * 31 + this.reason.hashCode();
      result = result * 31 + Double.hashCode(this.transitionStart);
      result = result * 31 + Double.hashCode(this.transitionEnd);
      result = result * 31 + Double.hashCode(this.fadeSeconds);
      result = result * 31 + this.transitionStyle.hashCode();
      result = result * 31 + Double.hashCode(this.incomingCueTime);
      result = result * 31 + Double.hashCode(this.incomingHandoffTime);
      result = result * 31 + Double.hashCode(this.incomingPlaybackRate);
      result = result * 31 + Double.hashCode(this.outgoingPlaybackRate);
      result = result * 31 + Double.hashCode(this.handoffStartSeconds);
      result = result * 31 + Double.hashCode(this.handoffDuration);
      result = result * 31 + Double.hashCode(this.pickupSeconds);
      result = result * 31 + Integer.hashCode(this.transitionBeats);
      result = result * 31 + Boolean.hashCode(this.bassSwap);
      result = result * 31 + Double.hashCode(this.handoffFraction);
      result = result * 31 + Double.hashCode(this.bedPosition);
      result = result * 31 + Double.hashCode(this.bassSwapFraction);
      result = result * 31 + Double.hashCode(this.filterSweep);
      result = result * 31 + this.filterVariant.hashCode();
      result = result * 31 + Double.hashCode(this.vocalOverlap);
      result = result * 31 + Double.hashCode(this.outgoingBpm);
      result = result * 31 + Double.hashCode(this.incomingBpm);
      result = result * 31 + Double.hashCode(this.beatSeconds);
      result = result * 31 + Boolean.hashCode(this.phaseLock);
      result = result * 31 + Double.hashCode(this.echoSeconds);
      return result * 31 + this.policyReasons.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TransitionPlan var2)) {
         return false;
      } else if (this.shouldStart != var2.shouldStart) {
         return false;
      } else if (this.markerVisible != var2.markerVisible) {
         return false;
      } else if (this.blocked != var2.blocked) {
         return false;
      } else if (!Intrinsics.areEqual(this.reason, var2.reason)) {
         return false;
      } else if (Double.compare(this.transitionStart, var2.transitionStart) != 0) {
         return false;
      } else if (Double.compare(this.transitionEnd, var2.transitionEnd) != 0) {
         return false;
      } else if (Double.compare(this.fadeSeconds, var2.fadeSeconds) != 0) {
         return false;
      } else if (this.transitionStyle != var2.transitionStyle) {
         return false;
      } else if (Double.compare(this.incomingCueTime, var2.incomingCueTime) != 0) {
         return false;
      } else if (Double.compare(this.incomingHandoffTime, var2.incomingHandoffTime) != 0) {
         return false;
      } else if (Double.compare(this.incomingPlaybackRate, var2.incomingPlaybackRate) != 0) {
         return false;
      } else if (Double.compare(this.outgoingPlaybackRate, var2.outgoingPlaybackRate) != 0) {
         return false;
      } else if (Double.compare(this.handoffStartSeconds, var2.handoffStartSeconds) != 0) {
         return false;
      } else if (Double.compare(this.handoffDuration, var2.handoffDuration) != 0) {
         return false;
      } else if (Double.compare(this.pickupSeconds, var2.pickupSeconds) != 0) {
         return false;
      } else if (this.transitionBeats != var2.transitionBeats) {
         return false;
      } else if (this.bassSwap != var2.bassSwap) {
         return false;
      } else if (Double.compare(this.handoffFraction, var2.handoffFraction) != 0) {
         return false;
      } else if (Double.compare(this.bedPosition, var2.bedPosition) != 0) {
         return false;
      } else if (Double.compare(this.bassSwapFraction, var2.bassSwapFraction) != 0) {
         return false;
      } else if (Double.compare(this.filterSweep, var2.filterSweep) != 0) {
         return false;
      } else if (this.filterVariant != var2.filterVariant) {
         return false;
      } else if (Double.compare(this.vocalOverlap, var2.vocalOverlap) != 0) {
         return false;
      } else if (Double.compare(this.outgoingBpm, var2.outgoingBpm) != 0) {
         return false;
      } else if (Double.compare(this.incomingBpm, var2.incomingBpm) != 0) {
         return false;
      } else if (Double.compare(this.beatSeconds, var2.beatSeconds) != 0) {
         return false;
      } else if (this.phaseLock != var2.phaseLock) {
         return false;
      } else {
         return Double.compare(this.echoSeconds, var2.echoSeconds) != 0 ? false : Intrinsics.areEqual(this.policyReasons, var2.policyReasons);
      }
   }

   public TransitionPlan() {
      this(
         false,
         false,
         false,
         null,
         0.0,
         0.0,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0,
         false,
         0.0,
         0.0,
         0.0,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         0.0,
         null,
         536870911,
         null
      );
   }
}
