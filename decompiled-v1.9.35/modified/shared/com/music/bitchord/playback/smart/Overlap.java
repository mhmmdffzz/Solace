package com.music.bitchord.playback.smart;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018",
   d2 = {
         "Lcom/music/bitchord/playback/smart/Overlap;",
         "",
         "overlap",
         "",
         "transitionBeats",
         "",
         "incomingPlaybackRate",
         "<init>",
         "(DID)V",
         "getOverlap",
         "()D",
         "getTransitionBeats",
         "()I",
         "getIncomingPlaybackRate",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "shared"
   }
)
final class Overlap {
   private final double overlap;
   private final int transitionBeats;
   private final double incomingPlaybackRate;

   public Overlap(double overlap, int transitionBeats, double incomingPlaybackRate) {
      this.overlap = overlap;
      this.transitionBeats = transitionBeats;
      this.incomingPlaybackRate = incomingPlaybackRate;
   }

   public final double getOverlap() {
      return this.overlap;
   }

   public final int getTransitionBeats() {
      return this.transitionBeats;
   }

   public final double getIncomingPlaybackRate() {
      return this.incomingPlaybackRate;
   }

   public final double component1() {
      return this.overlap;
   }

   public final int component2() {
      return this.transitionBeats;
   }

   public final double component3() {
      return this.incomingPlaybackRate;
   }

   @NotNull
   public final Overlap copy(double overlap, int transitionBeats, double incomingPlaybackRate) {
      return new Overlap(overlap, transitionBeats, incomingPlaybackRate);
   }

   @NotNull
   @Override
   public String toString() {
      return "Overlap(overlap=" + this.overlap + ", transitionBeats=" + this.transitionBeats + ", incomingPlaybackRate=" + this.incomingPlaybackRate + ")";
   }

   @Override
   public int hashCode() {
      int result = Double.hashCode(this.overlap);
      result = result * 31 + Integer.hashCode(this.transitionBeats);
      return result * 31 + Double.hashCode(this.incomingPlaybackRate);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Overlap var2)) {
         return false;
      } else if (Double.compare(this.overlap, var2.overlap) != 0) {
         return false;
      } else {
         return this.transitionBeats != var2.transitionBeats ? false : Double.compare(this.incomingPlaybackRate, var2.incomingPlaybackRate) == 0;
      }
   }
}
