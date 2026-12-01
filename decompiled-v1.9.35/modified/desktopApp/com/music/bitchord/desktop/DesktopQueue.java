package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.QueueTier;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.playback.QueueTimeline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b$\b\u0081\b\u0018\u0000 A2\u00020\u0001:\u0001AB!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\u001a\u001a\u00020\u0000J\u0006\u0010\u001b\u001a\u00020\u0000J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011J$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0006J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001eJ\u0016\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0004J\u0016\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0011J\u0014\u0010)\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0006J\u0016\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006J\u0006\u00100\u001a\u00020\u0000J\u0006\u00101\u001a\u00020\u0000J\u0014\u00102\u001a\u00020\u00002\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u00104\u001a\u00020\u0000J\u0006\u00105\u001a\u00020\u0000J\u0006\u00106\u001a\u00020\u0000J\u0014\u00107\u001a\u00020\u00002\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J#\u0010<\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010=\u001a\u00020\u00112\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010@\u001a\u00020\u001eHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\n¨\u0006B",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopQueue;",
         "",
         "songs",
         "",
         "Lcom/music/bitchord/data/model/Song;",
         "index",
         "",
         "<init>",
         "(Ljava/util/List;I)V",
         "getSongs",
         "()Ljava/util/List;",
         "getIndex",
         "()I",
         "current",
         "getCurrent",
         "()Lcom/music/bitchord/data/model/Song;",
         "hasNext",
         "",
         "getHasNext",
         "()Z",
         "hasPrevious",
         "getHasPrevious",
         "upcoming",
         "getUpcoming",
         "jumpTo",
         "target",
         "next",
         "previous",
         "followingFor",
         "currentId",
         "",
         "repeatAll",
         "followingManyFor",
         "limit",
         "afterHandoffTo",
         "songId",
         "insert",
         "position",
         "song",
         "enqueue",
         "playNext",
         "append",
         "more",
         "removeAt",
         "at",
         "move",
         "from",
         "to",
         "withoutUserQueue",
         "withoutAutoplay",
         "withPartyUpcoming",
         "desired",
         "afterTransition",
         "trimmed",
         "shuffledAhead",
         "inOrderOf",
         "originalOrder",
         "orderKeys",
         "component1",
         "component2",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "Companion",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopQueue.kt\ncom/music/bitchord/desktop/DesktopQueue\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,288:1\n363#2,7:289\n363#2,7:296\n296#2,2:303\n788#2:306\n800#2:307\n2077#2,2:308\n801#2,2:310\n2079#2:312\n803#2:313\n1739#2:314\n1814#2,3:315\n788#2:318\n800#2:319\n2077#2,2:320\n801#2,2:322\n2079#2:324\n803#2:325\n832#2:326\n862#2,2:327\n1939#2,3:329\n1739#2:332\n1814#2,3:333\n788#2:336\n800#2:337\n2077#2,2:338\n801#2,2:340\n2079#2:342\n803#2:343\n1739#2:344\n1814#2,3:345\n1739#2:348\n1814#2,3:349\n1739#2:352\n1814#2,3:353\n1739#2:356\n1814#2,3:357\n1739#2:360\n1814#2,3:361\n1739#2:364\n1814#2,3:365\n1#3:305\n*S KotlinDebug\n*F\n+ 1 DesktopQueue.kt\ncom/music/bitchord/desktop/DesktopQueue\n*L\n50#1:289,7\n61#1:296,7\n77#1:303,2\n104#1:306\n104#1:307\n104#1:308,2\n104#1:310,2\n104#1:312\n104#1:313\n127#1:314\n127#1:315,3\n129#1:318\n129#1:319\n129#1:320,2\n129#1:322,2\n129#1:324\n129#1:325\n141#1:326\n141#1:327,2\n157#1:329,3\n169#1:332\n169#1:333,3\n172#1:336\n172#1:337\n172#1:338,2\n172#1:340,2\n172#1:342\n172#1:343\n195#1:344\n195#1:345,3\n196#1:348\n196#1:349,3\n210#1:352\n210#1:353,3\n212#1:356\n212#1:357,3\n213#1:360\n213#1:361,3\n217#1:364\n217#1:365,3\n*E\n"
)
public final class DesktopQueue {
   @NotNull
   public static final DesktopQueue.Companion Companion = new DesktopQueue.Companion(null);
   @NotNull
   private final List<Song> songs;
   private final int index;
   public static final int $stable = 8;
   public static final int MAX_HISTORY = 25;

   public DesktopQueue(@NotNull List<Song> songs, int index) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      super();
      this.songs = songs;
      this.index = index;
   }

   @NotNull
   public final List<Song> getSongs() {
      return this.songs;
   }

   public final int getIndex() {
      return this.index;
   }

   @Nullable
   public final Song getCurrent() {
      return CollectionsKt.getOrNull(this.songs, this.index);
   }

   public final boolean getHasNext() {
      return this.index < CollectionsKt.getLastIndex(this.songs);
   }

   public final boolean getHasPrevious() {
      return this.index > 0;
   }

   @NotNull
   public final List<Song> getUpcoming() {
      return this.index >= CollectionsKt.getLastIndex(this.songs) ? CollectionsKt.emptyList() : CollectionsKt.drop(this.songs, this.index + 1);
   }

   @NotNull
   public final DesktopQueue jumpTo(int target) {
      if (0 <= target ? target >= this.songs.size() : true) {
         return this;
      }

      if (target <= this.index) {
         return copy$default(this, null, target, 1, null).afterTransition();
      }

      List var10000 = QueueTimeline.INSTANCE.buildJumpQueue(this.songs, this.index, target);
      if (var10000 == null) {
         return copy$default(this, null, target, 1, null).afterTransition();
      }

      List rebuilt = var10000;
      return this.copy(CollectionsKt.plus(CollectionsKt.take(this.songs, this.index + 1), rebuilt), this.index + 1).afterTransition();
   }

   @NotNull
   public final DesktopQueue next() {
      return this.getHasNext() ? copy$default(this, null, this.index + 1, 1, null).afterTransition() : this;
   }

   @NotNull
   public final DesktopQueue previous() {
      return this.getHasPrevious() ? copy$default(this, null, this.index - 1, 1, null) : this;
   }

   @Nullable
   public final Song followingFor(@NotNull String currentId, boolean repeatAll) {
      Intrinsics.checkNotNullParameter(currentId, "currentId");
      Song var10000 = this.getCurrent();
      int var11;
      if (Intrinsics.areEqual(var10000 != null ? var10000.getVideoId() : null, currentId)) {
         var11 = this.index;
      } else {
         List $this$indexOfFirst$iv = this.songs;
         int $i$f$indexOfFirst = 0;
         int index$iv = 0;
         Iterator var7 = $this$indexOfFirst$iv.iterator();

         while (true) {
            if (!var7.hasNext()) {
               var11 = -1;
               break;
            }

            Object item$iv = var7.next();
            Song it = (Song)item$iv;
            int var10/* $VF was: $i$a$-indexOfFirst-DesktopQueue$followingFor$at$1 */ = 0;
            if (Intrinsics.areEqual(it.getVideoId(), currentId)) {
               var11 = index$iv;
               break;
            }

            index$iv++;
         }
      }

      int at = var11;
      if (at < 0) {
         return null;
      }

      var10000 = CollectionsKt.getOrNull(this.songs, at + 1);
      if (var10000 == null) {
         var10000 = repeatAll ? CollectionsKt.firstOrNull(this.songs) : null;
      }

      return var10000;
   }

   @NotNull
   public final List<Song> followingManyFor(@NotNull String currentId, boolean repeatAll, int limit) {
      Intrinsics.checkNotNullParameter(currentId, "currentId");
      if (limit > 0 && !this.songs.isEmpty()) {
         Song var10000 = this.getCurrent();
         int var13;
         if (Intrinsics.areEqual(var10000 != null ? var10000.getVideoId() : null, currentId)) {
            var13 = this.index;
         } else {
            List $this$indexOfFirst$iv = this.songs;
            int $i$f$indexOfFirst = 0;
            int index$iv = 0;
            Iterator var8 = $this$indexOfFirst$iv.iterator();

            while (true) {
               if (!var8.hasNext()) {
                  var13 = -1;
                  break;
               }

               Object item$iv = var8.next();
               Song it = (Song)item$iv;
               int var11/* $VF was: $i$a$-indexOfFirst-DesktopQueue$followingManyFor$at$1 */ = 0;
               if (Intrinsics.areEqual(it.getVideoId(), currentId)) {
                  var13 = index$iv;
                  break;
               }

               index$iv++;
            }
         }

         int at = var13;
         if (at < 0) {
            return CollectionsKt.emptyList();
         }

         List ahead = CollectionsKt.drop(this.songs, at + 1);
         return !repeatAll ? CollectionsKt.take(ahead, limit) : CollectionsKt.take(CollectionsKt.plus(ahead, CollectionsKt.take(this.songs, at + 1)), limit);
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @NotNull
   public final DesktopQueue afterHandoffTo(@NotNull String songId) {
      Intrinsics.checkNotNullParameter(songId, "songId");
      Song var10000 = CollectionsKt.getOrNull(this.songs, this.index + 1);
      DesktopQueue var12;
      if (Intrinsics.areEqual(var10000 != null ? var10000.getVideoId() : null, songId)) {
         var12 = this.next();
      } else {
         var10000 = this.getCurrent();
         if (Intrinsics.areEqual(var10000 != null ? var10000.getVideoId() : null, songId)) {
            var12 = this;
         } else {
            if (!this.getHasNext()) {
               var10000 = CollectionsKt.firstOrNull(this.songs);
               if (Intrinsics.areEqual(var10000 != null ? var10000.getVideoId() : null, songId)) {
                  return copy$default(this, null, 0, 1, null).afterTransition();
               }
            }

            Iterable $this$firstOrNull$iv = CollectionsKt.getIndices(this.songs);
            int $i$f$firstOrNull = 0;
            Iterator it = $this$firstOrNull$iv.iterator();

            while (true) {
               if (!it.hasNext()) {
                  var15 = null;
                  break;
               }

               Object element$iv = it.next();
               int itx = ((Number)element$iv).intValue();
               int var8/* $VF was: $i$a$-firstOrNull-DesktopQueue$afterHandoffTo$1 */ = 0;
               if (itx > this.index && Intrinsics.areEqual(this.songs.get(itx).getVideoId(), songId)) {
                  var15 = element$iv;
                  break;
               }
            }

            Integer var2 = (Integer)var15;
            if (var2 != null) {
               int itx = var2.intValue();
               int var11/* $VF was: $i$a$-let-DesktopQueue$afterHandoffTo$2 */ = 0;
               DesktopQueue var9 = copy$default(this, null, itx, 1, null).afterTransition();
               if (var9 != null) {
                  return var9;
               }
            }

            var12 = this;
         }
      }

      return var12;
   }

   @NotNull
   public final DesktopQueue insert(int position, @NotNull Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      List var3 = CollectionsKt.toMutableList(this.songs);
      List $this$insert_u24lambda_u240 = var3;
      DesktopQueue var6 = this;
      int var5/* $VF was: $i$a$-apply-DesktopQueue$insert$1 */ = 0;
      $this$insert_u24lambda_u240.add(RangesKt.coerceIn(position, 0, $this$insert_u24lambda_u240.size()), song);
      return copy$default(var6, var3, 0, 2, null);
   }

   @NotNull
   public final DesktopQueue enqueue(@NotNull Song song, boolean playNext) {
      Intrinsics.checkNotNullParameter(song, "song");
      return this.insert(
         QueueTimeline.INSTANCE.findUserQueueInsertionIndex(this.songs, this.index, playNext), QueueTimeline.INSTANCE.asQueueEntry(song, QueueTier.USER_QUEUE)
      );
   }

   @NotNull
   public final DesktopQueue append(@NotNull List<Song> more) {
      Intrinsics.checkNotNullParameter(more, "more");
      return more.isEmpty() ? this : copy$default(this, CollectionsKt.plus(this.songs, more), 0, 2, null);
   }

   @NotNull
   public final DesktopQueue removeAt(int at) {
      if ((0 <= at ? at < this.songs.size() : false) && at != this.index) {
         Iterable $this$filterIndexed$iv = this.songs;
         DesktopQueue var18 = this;
         int $i$f$filterIndexed = 0;
         Iterable $this$filterIndexedTo$iv$iv = $this$filterIndexed$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterIndexedTo = 0;
         Iterable $this$forEachIndexed$iv$iv$iv = $this$filterIndexedTo$iv$iv;
         int $i$f$forEachIndexed = 0;
         int index$iv$iv$iv = 0;

         for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
            int var12 = index$iv$iv$iv++;
            if (var12 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            Object element$iv$iv = item$iv$iv$iv;
            int index$iv$iv = var12;
            int var15/* $VF was: $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$filterIndexedTo$1$iv$iv */ = 0;
            int i = index$iv$iv;
            int var17/* $VF was: $i$a$-filterIndexed-DesktopQueue$removeAt$1 */ = 0;
            if (i != at) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         return var18.copy((List<Song>)destination$iv$iv, at < this.index ? this.index - 1 : this.index);
      } else {
         return this;
      }
   }

   @NotNull
   public final DesktopQueue move(int from, int to) {
      if ((0 <= from ? from < this.songs.size() : false) && (0 <= to ? to < this.songs.size() : false) && from != to) {
         List newIndex = CollectionsKt.toMutableList(this.songs);
         List $this$move_u24lambda_u240 = newIndex;
         int var6/* $VF was: $i$a$-apply-DesktopQueue$move$moved$1 */ = 0;
         $this$move_u24lambda_u240.add(to, $this$move_u24lambda_u240.remove(from));
         List moved = newIndex;
         int var8 = this.index;
         int newIndexx = var8 == from
            ? to
            : ((from + 1 <= var8 ? var8 <= to : false) ? this.index - 1 : ((to <= var8 ? var8 < from : false) ? this.index + 1 : this.index));
         return this.copy(moved, newIndexx);
      } else {
         return this;
      }
   }

   @NotNull
   public final DesktopQueue withoutUserQueue() {
      Iterable $this$filterIndexed$iv = this.songs;
      QueueTimeline var18 = QueueTimeline.INSTANCE;
      int $i$f$map = 0;
      Iterable $this$filterIndexedTo$iv$iv = $this$filterIndexed$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filterIndexed$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$filterIndexedTo$iv$iv) {
         Song index$iv$iv$iv = (Song)item$iv$iv;
         Collection var19 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopQueue$withoutUserQueue$drop$1 */ = 0;
         var19.add(index$iv$iv$iv.getQueueTier());
      }

      HashSet drop = CollectionsKt.toHashSet(var18.upcomingUserQueueIndices((List<? extends QueueTier>)destination$iv$iv, this.index));
      if (drop.isEmpty()) {
         return this;
      }

      $this$filterIndexed$iv = this.songs;
      DesktopQueue var29 = this;
      $i$f$map = 0;
      $this$filterIndexedTo$iv$iv = $this$filterIndexed$iv;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;
      Iterable $this$forEachIndexed$iv$iv$iv = $this$filterIndexedTo$iv$iv;
      int $i$f$forEachIndexed = 0;
      int index$iv$iv$iv = 0;

      for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
         int var12 = index$iv$iv$iv++;
         if (var12 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Object element$iv$iv = item$iv$iv$iv;
         int index$iv$iv = var12;
         int var15/* $VF was: $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$filterIndexedTo$1$iv$iv */ = 0;
         int i = index$iv$iv;
         int var17/* $VF was: $i$a$-filterIndexed-DesktopQueue$withoutUserQueue$1 */ = 0;
         if (!drop.contains(i)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return copy$default(var29, (List)destination$iv$iv, 0, 2, null);
   }

   @NotNull
   public final DesktopQueue withoutAutoplay() {
      int from = this.index + 1;
      if (from >= this.songs.size()) {
         return this;
      }

      Collection var10000 = CollectionsKt.take(this.songs, from);
      Iterable $this$filterNot$iv = CollectionsKt.drop(this.songs, from);
      Collection var12 = var10000;
      int $i$f$filterNot = 0;
      Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
         Song it = (Song)element$iv$iv;
         int var11/* $VF was: $i$a$-filterNot-DesktopQueue$withoutAutoplay$kept$1 */ = 0;
         if (!it.getFromAutoplay()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List kept = CollectionsKt.plus(var12, (Iterable & List)destination$iv$iv);
      return kept.size() == this.songs.size() ? this : copy$default(this, kept, 0, 2, null);
   }

   @NotNull
   public final DesktopQueue withPartyUpcoming(@NotNull List<Song> desired) {
      Intrinsics.checkNotNullParameter(desired, "desired");
      int local = this.songs.size();
      int $this$all$iv = this.index;
      if (0 <= $this$all$iv ? $this$all$iv >= local : true) {
         return this;
      }

      List localx = this.getUpcoming();
      if (localx.size() == desired.size()) {
         Iterable $this$all$ivx = CollectionsKt.getIndices(localx);
         int $i$f$all = 0;
         boolean var10000;
         if ($this$all$ivx instanceof Collection && ((Collection)$this$all$ivx).isEmpty()) {
            var10000 = true;
         } else {
            Iterator var5 = $this$all$ivx.iterator();

            while (true) {
               if (!var5.hasNext()) {
                  var10000 = true;
                  break;
               }

               int element$iv = ((IntIterator)var5).nextInt();
               int it = element$iv;
               int var8/* $VF was: $i$a$-all-DesktopQueue$withPartyUpcoming$1 */ = 0;
               if (!Intrinsics.areEqual(((Song)localx.get(it)).getVideoId(), ((Song)desired.get(it)).getVideoId())
                  || ((Song)localx.get(it)).getQueueTier() != ((Song)desired.get(it)).getQueueTier()) {
                  var10000 = false;
                  break;
               }
            }
         }

         if (var10000) {
            return this;
         }
      }

      return copy$default(this, CollectionsKt.plus(CollectionsKt.take(this.songs, this.index + 1), Companion.adopt(localx, desired)), 0, 2, null);
   }

   @NotNull
   public final DesktopQueue afterTransition() {
      Iterable pruned = this.songs;
      QueueTimeline var20 = QueueTimeline.INSTANCE;
      int $i$f$map = 0;
      Iterable $this$filterIndexed$iv = pruned;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(pruned, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$filterIndexed$iv) {
         Song $this$forEachIndexed$iv$iv$iv = (Song)item$iv$iv;
         Collection var21 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopQueue$afterTransition$played$1 */ = 0;
         var21.add($this$forEachIndexed$iv$iv$iv.getQueueTier());
      }

      List played = var20.playedUserQueueIndices((List<? extends QueueTier>)destination$iv$iv, this.index);
      DesktopQueue var10000;
      if (played.isEmpty()) {
         var10000 = this;
      } else {
         HashSet drop = CollectionsKt.toHashSet(played);
         $this$filterIndexed$iv = this.songs;
         DesktopQueue var31 = this;
         int $i$f$filterIndexed = 0;
         Iterable var26 = $this$filterIndexed$iv;
         var destination$iv$ivx = new ArrayList();
         int $i$f$filterIndexedTo = 0;
         Iterable $this$forEachIndexed$iv$iv$iv = var26;
         int $i$f$forEachIndexed = 0;
         int index$iv$iv$iv = 0;

         for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
            int var14 = index$iv$iv$iv++;
            if (var14 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            Object element$iv$iv = item$iv$iv$iv;
            int index$iv$iv = var14;
            int var17/* $VF was: $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$filterIndexedTo$1$iv$iv */ = 0;
            int i = index$iv$iv;
            int var19/* $VF was: $i$a$-filterIndexed-DesktopQueue$afterTransition$pruned$1 */ = 0;
            if (!drop.contains(i)) {
               destination$iv$ivx.add(element$iv$iv);
            }
         }

         var10000 = var31.copy((List<Song>)destination$iv$ivx, this.index - played.size());
      }

      DesktopQueue prunedx = var10000;
      return prunedx.trimmed();
   }

   @NotNull
   public final DesktopQueue trimmed() {
      int trim = Companion.historyTrimCount$desktopApp(this.index);
      return trim <= 0 ? this : this.copy(CollectionsKt.drop(this.songs, trim), this.index - trim);
   }

   @NotNull
   public final DesktopQueue shuffledAhead() {
      int from = this.index + 1;
      if (from >= this.songs.size()) {
         return this;
      }

      List upcoming = CollectionsKt.drop(this.songs, from);
      Iterable $this$map$iv = upcoming;
      QueueTimeline var13 = QueueTimeline.INSTANCE;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Song p0 = (Song)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int var12/* $VF was: $i$a$-map-DesktopQueue$shuffledAhead$order$1 */ = 0;
         var14.add(p0.getQueueTier());
      }

      List order = var13.shuffledUpcomingOrder((List<? extends QueueTier>)destination$iv$iv);
      Collection var10001 = CollectionsKt.take(this.songs, from);
      $this$map$iv = order;
      Collection var26 = var10001;
      DesktopQueue var25 = this;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         int var23 = ((Number)item$iv$iv).intValue();
         Collection var15 = destination$iv$iv;
         int var24/* $VF was: $i$a$-map-DesktopQueue$shuffledAhead$1 */ = 0;
         var15.add((Song)upcoming.get(var23));
      }

      List var27 = (List)destination$iv$iv;
      return copy$default(var25, CollectionsKt.plus(var26, var27), 0, 2, null);
   }

   @NotNull
   public final DesktopQueue inOrderOf(@NotNull List<String> originalOrder) {
      Intrinsics.checkNotNullParameter(originalOrder, "originalOrder");
      int from = this.index + 1;
      if (from >= this.songs.size()) {
         return this;
      }

      List upcoming = CollectionsKt.drop(this.songs, from);
      List order = upcoming;
      DesktopQueue.Companion $this$map$iv = Companion;
      DesktopQueue.Companion var15 = Companion;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = order;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(order, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Song p0 = (Song)item$iv$iv;
         Collection var16 = destination$iv$iv;
         int var14/* $VF was: $i$a$-map-DesktopQueue$inOrderOf$restored$1 */ = 0;
         var16.add($this$map$iv.orderKey(p0));
      }

      List restored = var15.restoreOrder$desktopApp((List<String>)destination$iv$iv, originalOrder);
      Iterable var19 = upcoming;
      List var39 = restored;
      QueueTimeline var37 = QueueTimeline.INSTANCE;
      $i$f$map = 0;
      $this$mapTo$iv$iv = var19;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Song var33 = (Song)item$iv$iv;
         Collection var17 = destination$iv$iv;
         int var35/* $VF was: $i$a$-map-DesktopQueue$inOrderOf$order$1 */ = 0;
         var17.add(var33.getQueueTier());
      }

      List var41 = (List)destination$iv$iv;
      order = var37.sectionedOrder(var39, var41);
      Collection var10001 = CollectionsKt.take(this.songs, from);
      Iterable var20 = order;
      Collection var40 = var10001;
      DesktopQueue var38 = this;
      $i$f$map = 0;
      $this$mapTo$iv$iv = var20;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         int var34 = ((Number)item$iv$iv).intValue();
         Collection var42 = destination$iv$iv;
         int var36/* $VF was: $i$a$-map-DesktopQueue$inOrderOf$1 */ = 0;
         var42.add((Song)upcoming.get(var34));
      }

      var41 = (List)destination$iv$iv;
      return copy$default(var38, CollectionsKt.plus(var40, var41), 0, 2, null);
   }

   @NotNull
   public final List<String> orderKeys() {
      Iterable $this$map$iv = this.songs;
      DesktopQueue.Companion var2 = Companion;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Song p0 = (Song)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopQueue$orderKeys$1 */ = 0;
         var11.add(var2.orderKey(p0));
      }

      return (List<String>)destination$iv$iv;
   }

   @NotNull
   public final List<Song> component1() {
      return this.songs;
   }

   public final int component2() {
      return this.index;
   }

   @NotNull
   public final DesktopQueue copy(@NotNull List<Song> songs, int index) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      return new DesktopQueue(songs, index);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopQueue(songs=" + this.songs + ", index=" + this.index + ")";
   }

   @Override
   public int hashCode() {
      int result = this.songs.hashCode();
      return result * 31 + Integer.hashCode(this.index);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopQueue var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.songs, var2.songs) ? false : this.index == var2.index;
      }
   }

   public DesktopQueue() {
      this(null, 0, 3, null);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u001c\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000e\u001a\u00020\u0005J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\u0014\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0015\u001a\u00020\u0005J/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopQueue$Companion;",
            "",
            "<init>",
            "()V",
            "MAX_HISTORY",
            "",
            "orderKey",
            "",
            "song",
            "Lcom/music/bitchord/data/model/Song;",
            "startingAt",
            "Lcom/music/bitchord/desktop/DesktopQueue;",
            "songs",
            "",
            "startIndex",
            "shuffledStartingAt",
            "adopt",
            "local",
            "wanted",
            "of",
            "restored",
            "index",
            "restoreOrder",
            "upcoming",
            "original",
            "restoreOrder$desktopApp",
            "historyTrimCount",
            "currentIndex",
            "historyTrimCount$desktopApp",
            "desktopApp"
      }
   )
   @SourceDebugExtension(
      "SMAP\nDesktopQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopQueue.kt\ncom/music/bitchord/desktop/DesktopQueue$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,288:1\n2068#2:289\n2069#2:297\n1739#2:298\n1814#2,3:299\n2077#2,2:302\n2079#2:311\n460#3,7:290\n460#3,7:304\n*S KotlinDebug\n*F\n+ 1 DesktopQueue.kt\ncom/music/bitchord/desktop/DesktopQueue$Companion\n*L\n248#1:289\n248#1:297\n249#1:298\n249#1:299,3\n272#1:302,2\n272#1:311\n248#1:290,7\n272#1:304,7\n*E\n"
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String orderKey(@NotNull Song song) {
         Intrinsics.checkNotNullParameter(song, "song");
         String var10000 = song.getQueueEntryId();
         if (var10000 == null) {
            var10000 = song.getVideoId();
         }

         return var10000;
      }

      @NotNull
      public final DesktopQueue startingAt(@NotNull List<Song> songs, int startIndex) {
         Intrinsics.checkNotNullParameter(songs, "songs");
         return songs.isEmpty() ? new DesktopQueue(null, 0, 3, null) : new DesktopQueue(songs, RangesKt.coerceIn(startIndex, CollectionsKt.getIndices(songs)));
      }

      @NotNull
      public final DesktopQueue shuffledStartingAt(@NotNull List<Song> songs, int startIndex) {
         Intrinsics.checkNotNullParameter(songs, "songs");
         return songs.isEmpty()
            ? new DesktopQueue(null, 0, 3, null)
            : new DesktopQueue(QueueTimeline.INSTANCE.shuffledStartingOrder(songs, startIndex), 0, 2, null);
      }

      @NotNull
      public final List<Song> adopt(@NotNull List<Song> local, @NotNull List<Song> wanted) {
         Intrinsics.checkNotNullParameter(local, "local");
         Intrinsics.checkNotNullParameter(wanted, "wanted");
         HashMap known = new HashMap();
         Iterable $this$forEach$iv = local;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            Song it = (Song)element$iv;
            int var9/* $VF was: $i$a$-forEach-DesktopQueue$Companion$adopt$1 */ = 0;
            Map item$iv$iv = known;
            Object key$iv = it.getVideoId();
            int $i$f$getOrPut = 0;
            Object value$iv = item$iv$iv.get(key$iv);
            Object var10000;
            if (value$iv == null) {
               int var14/* $VF was: $i$a$-getOrPut-DesktopQueue$Companion$adopt$1$1 */ = 0;
               Object answer$iv = new ArrayDeque();
               item$iv$iv.put(key$iv, answer$iv);
               var10000 = answer$iv;
            } else {
               var10000 = value$iv;
            }

            ((ArrayDeque)var10000).addLast(it);
         }

         $this$forEach$iv = wanted;
         $i$f$forEach = 0;
         Iterable var18 = $this$forEach$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$forEach$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : var18) {
            Collection var15;
            Song var28;
            label26: {
               Song var23 = (Song)item$iv$iv;
               var15 = destination$iv$iv;
               int var24/* $VF was: $i$a$-map-DesktopQueue$Companion$adopt$2 */ = 0;
               ArrayDeque var26 = (ArrayDeque)known.get(var23.getVideoId());
               if (var26 != null) {
                  var28 = (Song)var26.removeFirstOrNull();
                  if (var28 != null) {
                     var28 = Song.copy$default(
                        var28,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        false,
                        false,
                        null,
                        var23.getQueueTier(),
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        33550335,
                        null
                     );
                     if (var28 != null) {
                        break label26;
                     }
                  }
               }

               var28 = var23;
            }

            var15.add(var28);
         }

         return (List<Song>)destination$iv$iv;
      }

      @NotNull
      public final DesktopQueue of(@NotNull Song song) {
         Intrinsics.checkNotNullParameter(song, "song");
         return new DesktopQueue(CollectionsKt.listOf(song), 0);
      }

      @NotNull
      public final DesktopQueue restored(@NotNull List<Song> songs, int index) {
         Intrinsics.checkNotNullParameter(songs, "songs");
         return songs.isEmpty()
            ? new DesktopQueue(null, 0, 3, null)
            : new DesktopQueue(songs, RangesKt.coerceIn(index, CollectionsKt.getIndices(songs))).trimmed();
      }

      @NotNull
      public final List<Integer> restoreOrder$desktopApp(@NotNull List<String> upcoming, @NotNull List<String> original) {
         Intrinsics.checkNotNullParameter(upcoming, "upcoming");
         Intrinsics.checkNotNullParameter(original, "original");
         HashMap positions = new HashMap(upcoming.size());
         Iterable $this$forEachIndexed$iv = upcoming;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var9 = index$iv++;
            if (var9 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            String id = (String)item$iv;
            int at = var9;
            int var12/* $VF was: $i$a$-forEachIndexed-DesktopQueue$Companion$restoreOrder$1 */ = 0;
            Map $this$getOrPut$iv = positions;
            Object key$iv = id;
            int $i$f$getOrPut = 0;
            Object value$iv = $this$getOrPut$iv.get(key$iv);
            Object var26;
            if (value$iv == null) {
               int var17/* $VF was: $i$a$-getOrPut-DesktopQueue$Companion$restoreOrder$1$1 */ = 0;
               Object answer$iv = new ArrayDeque();
               $this$getOrPut$iv.put(key$iv, answer$iv);
               var26 = answer$iv;
            } else {
               var26 = value$iv;
            }

            ((ArrayDeque)var26).addLast(at);
         }

         boolean[] placed = new boolean[upcoming.size()];
         ArrayList out = new ArrayList(upcoming.size());

         for (String id : original) {
            ArrayDeque var27 = (ArrayDeque)positions.get(id);
            if (var27 != null) {
               Integer var28 = (Integer)var27.removeFirstOrNull();
               if (var28 != null) {
                  int var24 = var28;
                  placed[var24] = true;
                  out.add(var24);
               }
            }
         }

         index$iv = 0;

         for (int var23 = upcoming.size(); index$iv < var23; index$iv++) {
            if (!placed[index$iv]) {
               out.add(index$iv);
            }
         }

         return out;
      }

      public final int historyTrimCount$desktopApp(int currentIndex) {
         return RangesKt.coerceAtLeast(currentIndex - 25, 0);
      }
   }
}
