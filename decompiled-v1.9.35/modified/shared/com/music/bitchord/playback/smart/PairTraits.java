package com.music.bitchord.playback.smart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b",
   d2 = {
         "Lcom/music/bitchord/playback/smart/PairTraits;",
         "",
         "analysis",
         "Lcom/music/bitchord/playback/smart/TrackAnalysis;",
         "nextAnalysis",
         "<init>",
         "(Lcom/music/bitchord/playback/smart/TrackAnalysis;Lcom/music/bitchord/playback/smart/TrackAnalysis;)V",
         "currentBpm",
         "",
         "nextBpm",
         "tempoFar",
         "",
         "getTempoFar",
         "()Z",
         "keyClash",
         "getKeyClash",
         "vocalConflict",
         "getVocalConflict",
         "phaseLockable",
         "getPhaseLockable",
         "outgoingGrid",
         "getOutgoingGrid",
         "outgoingMeanEnergy",
         "getOutgoingMeanEnergy",
         "()D",
         "incomingMeanEnergy",
         "getIncomingMeanEnergy",
         "shared"
   }
)
final class PairTraits {
   private final double currentBpm;
   private final double nextBpm;
   private final boolean tempoFar;
   private final boolean keyClash;
   private final boolean vocalConflict;
   private final boolean phaseLockable;
   private final boolean outgoingGrid;
   private final double outgoingMeanEnergy;
   private final double incomingMeanEnergy;

   public PairTraits(@NotNull TrackAnalysis analysis, @NotNull TrackAnalysis nextAnalysis) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Intrinsics.checkNotNullParameter(nextAnalysis, "nextAnalysis");
      super();
      this.currentBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      this.nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
      this.tempoFar = this.currentBpm > 0.0 && this.nextBpm > 0.0 && !TransitionPolicyKt.stretchReachable(this.currentBpm, this.nextBpm);
      PairTraits $this$keyClash_u24lambda_u240 = this;
      PairTraits var7 = this;
      int var4/* $VF was: $i$a$-run-PairTraits$keyClash$1 */ = 0;
      String left = TransitionPlannerKt.access$trustedKey(analysis);
      String right = TransitionPlannerKt.access$trustedKey(nextAnalysis);
      boolean var8 = left.length() > 0 && right.length() > 0 && !TransitionPlannerKt.access$harmonicallyCompatible(left, right);
      var7.keyClash = var8;
      this.vocalConflict = analysis.getVocalProbability() >= 0.62 && nextAnalysis.getVocalProbability() >= 0.62;
      this.phaseLockable = this.currentBpm > 0.0
         && this.nextBpm > 0.0
         && !this.tempoFar
         && TransitionPolicyKt.orZero(analysis.getBeatConfidence()) >= 0.55
         && TransitionPolicyKt.orZero(nextAnalysis.getBeatConfidence()) >= 0.55;
      this.outgoingGrid = this.currentBpm > 0.0 && TransitionPolicyKt.orZero(analysis.getBeatConfidence()) >= 0.2;
      this.outgoingMeanEnergy = TransitionPlannerKt.access$meanEnergy(analysis.getEnergyCurve());
      this.incomingMeanEnergy = TransitionPlannerKt.access$meanEnergy(nextAnalysis.getEnergyCurve());
   }

   public final boolean getTempoFar() {
      return this.tempoFar;
   }

   public final boolean getKeyClash() {
      return this.keyClash;
   }

   public final boolean getVocalConflict() {
      return this.vocalConflict;
   }

   public final boolean getPhaseLockable() {
      return this.phaseLockable;
   }

   public final boolean getOutgoingGrid() {
      return this.outgoingGrid;
   }

   public final double getOutgoingMeanEnergy() {
      return this.outgoingMeanEnergy;
   }

   public final double getIncomingMeanEnergy() {
      return this.incomingMeanEnergy;
   }
}
