package com.music.bitchord.ui.player;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018",
   d2 = {
         "Lcom/music/bitchord/ui/player/PartyBadge;",
         "",
         "inParty",
         "",
         "members",
         "",
         "hostFirstName",
         "",
         "<init>",
         "(ZILjava/lang/String;)V",
         "getInParty",
         "()Z",
         "getMembers",
         "()I",
         "getHostFirstName",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "sharedUi"
   }
)
final class PartyBadge {
   private final boolean inParty;
   private final int members;
   @Nullable
   private final String hostFirstName;

   public PartyBadge(boolean inParty, int members, @Nullable String hostFirstName) {
      this.inParty = inParty;
      this.members = members;
      this.hostFirstName = hostFirstName;
   }

   public final boolean getInParty() {
      return this.inParty;
   }

   public final int getMembers() {
      return this.members;
   }

   @Nullable
   public final String getHostFirstName() {
      return this.hostFirstName;
   }

   public final boolean component1() {
      return this.inParty;
   }

   public final int component2() {
      return this.members;
   }

   @Nullable
   public final String component3() {
      return this.hostFirstName;
   }

   @NotNull
   public final PartyBadge copy(boolean inParty, int members, @Nullable String hostFirstName) {
      return new PartyBadge(inParty, members, hostFirstName);
   }

   @NotNull
   @Override
   public String toString() {
      return "PartyBadge(inParty=" + this.inParty + ", members=" + this.members + ", hostFirstName=" + this.hostFirstName + ")";
   }

   @Override
   public int hashCode() {
      int result = Boolean.hashCode(this.inParty);
      result = result * 31 + Integer.hashCode(this.members);
      return result * 31 + (this.hostFirstName == null ? 0 : this.hostFirstName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PartyBadge var2)) {
         return false;
      } else if (this.inParty != var2.inParty) {
         return false;
      } else {
         return this.members != var2.members ? false : Intrinsics.areEqual(this.hostFirstName, var2.hostFirstName);
      }
   }
}
