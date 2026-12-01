package com.music.bitchord.ui.player;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020D2\u0006\u0010<\u001a\u00020=J\u000e\u0010E\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020\u001cJ\u0006\u0010G\u001a\u00020\u000fJ\u000e\u0010H\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020DJ\u0010\u0010I\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020\u001cH\u0002J&\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020D2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020%0MH\u0002J\u0010\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR,\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R/\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010-\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R+\u00102\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010:\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001eR\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010A¨\u0006P",
   d2 = {
         "Lcom/music/bitchord/ui/player/QueueDrag;",
         "",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "<init>",
         "(Landroidx/compose/foundation/lazy/LazyListState;)V",
         "tracks",
         "Lcom/music/bitchord/ui/player/QueueTracks;",
         "getTracks",
         "()Lcom/music/bitchord/ui/player/QueueTracks;",
         "setTracks",
         "(Lcom/music/bitchord/ui/player/QueueTracks;)V",
         "onMove",
         "Lkotlin/Function2;",
         "",
         "",
         "getOnMove",
         "()Lkotlin/jvm/functions/Function2;",
         "setOnMove",
         "(Lkotlin/jvm/functions/Function2;)V",
         "onActiveChange",
         "Lkotlin/Function1;",
         "",
         "getOnActiveChange",
         "()Lkotlin/jvm/functions/Function1;",
         "setOnActiveChange",
         "(Lkotlin/jvm/functions/Function1;)V",
         "edgeZone",
         "",
         "getEdgeZone",
         "()F",
         "setEdgeZone",
         "(F)V",
         "edgeSpeed",
         "getEdgeSpeed",
         "setEdgeSpeed",
         "<set-?>",
         "Lcom/music/bitchord/ui/player/QueueTrack;",
         "held",
         "getHeld",
         "()Lcom/music/bitchord/ui/player/QueueTrack;",
         "setHeld",
         "(Lcom/music/bitchord/ui/player/QueueTrack;)V",
         "held$delegate",
         "Landroidx/compose/runtime/MutableState;",
         "heldTop",
         "getHeldTop",
         "setHeldTop",
         "heldTop$delegate",
         "Landroidx/compose/runtime/MutableFloatState;",
         "autoScrollDir",
         "getAutoScrollDir",
         "()I",
         "setAutoScrollDir",
         "(I)V",
         "autoScrollDir$delegate",
         "Landroidx/compose/runtime/MutableIntState;",
         "value",
         "autoScrollSpeed",
         "getAutoScrollSpeed",
         "section",
         "Lcom/music/bitchord/ui/player/QueueSection;",
         "heldCenter",
         "heldSize",
         "awaiting",
         "Ljava/lang/Integer;",
         "start",
         "key",
         "",
         "drag",
         "deltaY",
         "scrolled",
         "end",
         "settle",
         "aimAutoScroll",
         "top",
         "rows",
         "",
         "setAutoScroll",
         "speed",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQueue.kt\ncom/music/bitchord/ui/player/QueueDrag\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,879:1\n85#2:880\n117#2,2:881\n80#3:883\n113#3,2:884\n78#4:886\n111#4,2:887\n296#5,2:889\n296#5,2:891\n296#5,2:893\n296#5,2:896\n296#5,2:898\n777#5:900\n873#5:901\n1960#5,3:902\n874#5:905\n2622#5,14:906\n296#5,2:920\n296#5,2:922\n1#6:895\n*S KotlinDebug\n*F\n+ 1 PlayerQueue.kt\ncom/music/bitchord/ui/player/QueueDrag\n*L\n650#1:880\n650#1:881,2\n654#1:883\n654#1:884,2\n658#1:886\n658#1:887,2\n673#1:889,2\n674#1:891,2\n707#1:893,2\n710#1:896,2\n718#1:898,2\n728#1:900\n728#1:901\n728#1:902,3\n728#1:905\n729#1:906,14\n739#1:920,2\n740#1:922,2\n*E\n"
)
final class QueueDrag {
   @NotNull
   private final LazyListState listState;
   @NotNull
   private QueueTracks tracks;
   @NotNull
   private Function2<? super Integer, ? super Integer, Unit> onMove;
   @NotNull
   private Function1<? super Boolean, Unit> onActiveChange;
   private float edgeZone;
   private float edgeSpeed;
   @NotNull
   private final MutableState held$delegate;
   @NotNull
   private final MutableFloatState heldTop$delegate;
   @NotNull
   private final MutableIntState autoScrollDir$delegate;
   private float autoScrollSpeed;
   @NotNull
   private QueueSection section;
   private float heldCenter;
   private int heldSize;
   @Nullable
   private Integer awaiting;

   public QueueDrag(@NotNull LazyListState listState) {
      Intrinsics.checkNotNullParameter(listState, "listState");
      super();
      this.listState = listState;
      this.tracks = QueueTracks.Companion.getEMPTY();
      this.onMove = QueueDrag::onMove$lambda$0;
      this.onActiveChange = QueueDrag::onActiveChange$lambda$0;
      this.held$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
      this.heldTop$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F);
      this.autoScrollDir$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
      this.section = QueueSection.USER;
   }

   @NotNull
   public final QueueTracks getTracks() {
      return this.tracks;
   }

   public final void setTracks(@NotNull QueueTracks var1) {
      Intrinsics.checkNotNullParameter(var1/* $VF was: <set-?> */, "<set-?>");
      this.tracks = var1/* $VF was: <set-?> */;
   }

   @NotNull
   public final Function2<Integer, Integer, Unit> getOnMove() {
      return this.onMove;
   }

   public final void setOnMove(@NotNull Function2<? super Integer, ? super Integer, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1/* $VF was: <set-?> */, "<set-?>");
      this.onMove = var1/* $VF was: <set-?> */;
   }

   @NotNull
   public final Function1<Boolean, Unit> getOnActiveChange() {
      return this.onActiveChange;
   }

   public final void setOnActiveChange(@NotNull Function1<? super Boolean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1/* $VF was: <set-?> */, "<set-?>");
      this.onActiveChange = var1/* $VF was: <set-?> */;
   }

   public final float getEdgeZone() {
      return this.edgeZone;
   }

   public final void setEdgeZone(float var1) {
      this.edgeZone = var1/* $VF was: <set-?> */;
   }

   public final float getEdgeSpeed() {
      return this.edgeSpeed;
   }

   public final void setEdgeSpeed(float var1) {
      this.edgeSpeed = var1/* $VF was: <set-?> */;
   }

   @Nullable
   public final QueueTrack getHeld() {
      State $this$getValue$iv = this.held$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (QueueTrack)$this$getValue$iv.getValue();
   }

   private final void setHeld(QueueTrack var1) {
      MutableState $this$setValue$iv = this.held$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   public final float getHeldTop() {
      FloatState $this$getValue$iv = this.heldTop$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getFloatValue();
   }

   private final void setHeldTop(float var1) {
      MutableFloatState $this$setValue$iv = this.heldTop$delegate;
      Object property$iv = null;
      float value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setFloatValue(value$iv);
   }

   public final int getAutoScrollDir() {
      IntState $this$getValue$iv = this.autoScrollDir$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private final void setAutoScrollDir(int var1) {
      MutableIntState $this$setValue$iv = this.autoScrollDir$delegate;
      Object property$iv = null;
      int value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setIntValue(value$iv);
   }

   public final float getAutoScrollSpeed() {
      return this.autoScrollSpeed;
   }

   public final void start(@NotNull String key, @NotNull QueueSection section) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(section, "section");
      Iterable $this$firstOrNull$iv = this.tracks.get(section);
      int $i$f$firstOrNull = 0;
      Iterator $i$f$firstOrNullx = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if ($i$f$firstOrNullx.hasNext()) {
            Object element$iv = $i$f$firstOrNullx.next();
            QueueTrack it = (QueueTrack)element$iv;
            int var10/* $VF was: $i$a$-firstOrNull-QueueDrag$start$track$1 */ = 0;
            if (!Intrinsics.areEqual(it.getKey(), key)) {
               continue;
            }

            var10000 = (QueueTrack)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if ((QueueTrack)var10000 != null) {
         QueueTrack track = var10000;
         Iterable $this$firstOrNull$ivx = this.listState.getLayoutInfo().getVisibleItemsInfo();
         int $i$f$firstOrNullxx = 0;
         Iterator var14 = $this$firstOrNull$ivx.iterator();

         while (true) {
            if (var14.hasNext()) {
               Object element$iv = var14.next();
               LazyListItemInfo it = (LazyListItemInfo)element$iv;
               int var11/* $VF was: $i$a$-firstOrNull-QueueDrag$start$item$1 */ = 0;
               if (!Intrinsics.areEqual(it.getKey(), key)) {
                  continue;
               }

               var18 = element$iv;
               break;
            }

            var18 = null;
            break;
         }

         LazyListItemInfo var19 = (LazyListItemInfo)var18;
         if ((LazyListItemInfo)var18 != null) {
            LazyListItemInfo item = var19;
            this.section = section;
            this.heldSize = item.getSize();
            this.heldCenter = item.getOffset() + item.getSize() / 2.0F;
            this.setHeldTop(item.getOffset());
            this.awaiting = null;
            this.setHeld(track);
            this.onActiveChange.invoke(true);
         }
      }
   }

   public final void drag(float deltaY) {
      this.settle(deltaY);
   }

   public final void scrolled() {
      this.settle(0.0F);
   }

   public final void end(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      QueueTrack var10000 = this.getHeld();
      if (Intrinsics.areEqual(var10000 != null ? var10000.getKey() : null, key)) {
         this.setHeld(null);
         this.awaiting = null;
         this.setAutoScroll(0.0F);
         this.onActiveChange.invoke(false);
      }
   }

   private final void settle(float deltaY) {
      QueueTrack var10000 = this.getHeld();
      if (var10000 != null) {
         String var81 = var10000.getKey();
         if (var81 != null) {
            String key = var81;
            List rows = this.tracks.get(this.section);
            LazyListLayoutInfo info = this.listState.getLayoutInfo();
            List items = info.getVisibleItemsInfo();
            float half = this.heldSize / 2.0F;
            float center = 0.0F;
            center = this.heldCenter + deltaY;
            var10000 = CollectionsKt.firstOrNull(rows);
            if (var10000 != null) {
               QueueTrack first = var10000;
               int var11/* $VF was: $i$a$-let-QueueDrag$settle$1 */ = 0;
               Iterable $this$firstOrNull$iv = items;
               int $i$f$firstOrNull = 0;
               Iterator $this$firstOrNull$ivx = $this$firstOrNull$iv.iterator();

               while (true) {
                  if (!$this$firstOrNull$ivx.hasNext()) {
                     var83 = null;
                     break;
                  }

                  Object element$iv = $this$firstOrNull$ivx.next();
                  LazyListItemInfo it = (LazyListItemInfo)element$iv;
                  int var17/* $VF was: $i$a$-firstOrNull-QueueDrag$settle$1$1 */ = 0;
                  if (Intrinsics.areEqual(it.getKey(), first.getKey())) {
                     var83 = element$iv;
                     break;
                  }
               }

               LazyListItemInfo var84 = (LazyListItemInfo)var83;
               if ((LazyListItemInfo)var83 != null) {
                  LazyListItemInfo it = var84;
                  int var44/* $VF was: $i$a$-let-QueueDrag$settle$1$2 */ = 0;
                  center = RangesKt.coerceAtLeast(center, it.getOffset() + half);
               }
            }

            var10000 = CollectionsKt.lastOrNull(rows);
            if (var10000 != null) {
               QueueTrack last = var10000;
               int var31/* $VF was: $i$a$-let-QueueDrag$settle$2 */ = 0;
               Iterable $this$firstOrNull$iv = items;
               int $i$f$firstOrNull = 0;
               Iterator var45 = $this$firstOrNull$iv.iterator();

               while (true) {
                  if (!var45.hasNext()) {
                     var86 = null;
                     break;
                  }

                  Object element$iv = var45.next();
                  LazyListItemInfo it = (LazyListItemInfo)element$iv;
                  int var64/* $VF was: $i$a$-firstOrNull-QueueDrag$settle$2$1 */ = 0;
                  if (Intrinsics.areEqual(it.getKey(), last.getKey())) {
                     var86 = element$iv;
                     break;
                  }
               }

               LazyListItemInfo var87 = (LazyListItemInfo)var86;
               if ((LazyListItemInfo)var86 != null) {
                  LazyListItemInfo it = var87;
                  int var46/* $VF was: $i$a$-let-QueueDrag$settle$2$2 */ = 0;
                  center = RangesKt.coerceAtMost(center, it.getOffset() + it.getSize() - half);
               }
            }

            this.heldCenter = center;
            float top = center - half;
            float minTop = info.getViewportStartOffset();
            this.setHeldTop(RangesKt.coerceIn(top, minTop, RangesKt.coerceAtLeast(info.getViewportEndOffset() - this.heldSize, minTop)));
            Iterable $this$firstOrNull$iv = items;
            int $i$f$firstOrNull = 0;
            Iterator var47 = $this$firstOrNull$iv.iterator();

            while (true) {
               if (var47.hasNext()) {
                  Object element$iv = var47.next();
                  LazyListItemInfo it = (LazyListItemInfo)element$iv;
                  int var65/* $VF was: $i$a$-firstOrNull-QueueDrag$settle$dragged$1 */ = 0;
                  if (!Intrinsics.areEqual(it.getKey(), key)) {
                     continue;
                  }

                  var88 = element$iv;
                  break;
               }

               var88 = null;
               break;
            }

            LazyListItemInfo var89 = (LazyListItemInfo)var88;
            if ((LazyListItemInfo)var88 == null) {
               this.setAutoScroll(0.0F);
               return;
            }

            LazyListItemInfo dragged = var89;
            this.aimAutoScroll(top, key, rows);
            if (this.awaiting != null) {
               $i$f$firstOrNull = this.awaiting.intValue();
               int var48/* $VF was: $i$a$-let-QueueDrag$settle$3 */ = 0;
               if (dragged.getIndex() != $i$f$firstOrNull) {
                  return;
               }

               this.awaiting = null;
            }

            Iterable var41 = items;
            int $i$f$filter = 0;
            Iterable var54 = var41;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterTo = 0;

            for (Object element$iv$iv : var54) {
               label149: {
                  LazyListItemInfo item = (LazyListItemInfo)element$iv$iv;
                  int var21/* $VF was: $i$a$-filter-QueueDrag$settle$target$1 */ = 0;
                  if (!Intrinsics.areEqual(item.getKey(), key)) {
                     var $this$any$iv = rows;
                     int $i$f$any = 0;
                     boolean var90;
                     if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        var90 = false;
                     } else {
                        Iterator var24 = $this$any$iv.iterator();

                        while (true) {
                           if (!var24.hasNext()) {
                              var90 = false;
                              break;
                           }

                           Object element$iv = var24.next();
                           QueueTrack it = (QueueTrack)element$iv;
                           int var27/* $VF was: $i$a$-any-QueueDrag$settle$target$1$1 */ = 0;
                           if (Intrinsics.areEqual(it.getKey(), item.getKey())) {
                              var90 = true;
                              break;
                           }
                        }
                     }

                     if (var90) {
                        var91 = true;
                        break label149;
                     }
                  }

                  var91 = false;
               }

               if (var91) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            var var42 = (Iterable & List)destination$iv$iv;
            int $i$f$minByOrNull = 0;
            Iterator iterator$iv = var42.iterator();
            Object var92;
            if (!iterator$iv.hasNext()) {
               var92 = null;
            } else {
               Object minElem$iv = iterator$iv.next();
               if (!iterator$iv.hasNext()) {
                  var92 = (LazyListItemInfo)minElem$iv;
               } else {
                  LazyListItemInfo it = (LazyListItemInfo)minElem$iv;
                  int var71/* $VF was: $i$a$-minByOrNull-QueueDrag$settle$target$2 */ = 0;
                  float minValue$iv = Math.abs(it.getOffset() + it.getSize() / 2.0F - center);

                  do {
                     Object e$iv = iterator$iv.next();
                     LazyListItemInfo itx = (LazyListItemInfo)e$iv;
                     int var79/* $VF was: $i$a$-minByOrNull-QueueDrag$settle$target$2x */ = 0;
                     float v$iv = Math.abs(itx.getOffset() + itx.getSize() / 2.0F - center);
                     if (Float.compare(minValue$iv, v$iv) > 0) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                     }
                  } while (iterator$iv.hasNext());

                  var92 = (LazyListItemInfo)minElem$iv;
               }
            }

            var92 = var92;
            if (var92 == null) {
               return;
            }

            LazyListItemInfo target = var92;
            if (Math.abs(center - (target.getOffset() + target.getSize() / 2.0F)) > target.getSize() / 2.0F) {
               return;
            }

            if (target.getIndex() == this.listState.getFirstVisibleItemIndex() && this.listState.getCanScrollBackward()) {
               return;
            }

            Iterable $this$firstOrNull$ivx = rows;
            int $i$f$firstOrNullx = 0;
            Iterator var62 = $this$firstOrNull$ivx.iterator();

            while (true) {
               if (var62.hasNext()) {
                  Object element$iv = var62.next();
                  QueueTrack it = (QueueTrack)element$iv;
                  int var77/* $VF was: $i$a$-firstOrNull-QueueDrag$settle$from$1 */ = 0;
                  if (!Intrinsics.areEqual(it.getKey(), key)) {
                     continue;
                  }

                  var94 = element$iv;
                  break;
               }

               var94 = null;
               break;
            }

            QueueTrack var95 = (QueueTrack)var94;
            if ((QueueTrack)var94 == null) {
               return;
            }

            int var35 = var95.getTimelineIndex();
            var54 = rows;
            boolean var63 = false;
            Iterator var70 = var54.iterator();

            while (true) {
               if (var70.hasNext()) {
                  Object element$iv = var70.next();
                  QueueTrack it = (QueueTrack)element$iv;
                  int var80/* $VF was: $i$a$-firstOrNull-QueueDrag$settle$to$1 */ = 0;
                  if (!Intrinsics.areEqual(it.getKey(), target.getKey())) {
                     continue;
                  }

                  var96 = element$iv;
                  break;
               }

               var96 = null;
               break;
            }

            QueueTrack var97 = (QueueTrack)var96;
            if ((QueueTrack)var96 != null) {
               $i$f$firstOrNull = var97.getTimelineIndex();
               this.onMove.invoke(var35, $i$f$firstOrNull);
               this.awaiting = target.getIndex();
               return;
            }

            return;
         }
      }
   }

   private final void aimAutoScroll(float top, String key, List<QueueTrack> rows) {
      LazyListLayoutInfo info = this.listState.getLayoutInfo();
      float speed = PlayerQueueKt.edgeScrollSpeed(
         top, top + this.heldSize, info.getViewportStartOffset(), info.getViewportEndOffset(), this.edgeZone, this.edgeSpeed
      );
      boolean var7;
      if (speed < 0.0F) {
         QueueTrack var10000 = CollectionsKt.firstOrNull(rows);
         var7 = Intrinsics.areEqual(var10000 != null ? var10000.getKey() : null, key) || !this.listState.getCanScrollBackward();
      } else if (speed > 0.0F) {
         QueueTrack var8 = CollectionsKt.lastOrNull(rows);
         var7 = Intrinsics.areEqual(var8 != null ? var8.getKey() : null, key) || !this.listState.getCanScrollForward();
      } else {
         var7 = true;
      }

      boolean blocked = var7;
      this.setAutoScroll(blocked ? 0.0F : speed);
   }

   private final void setAutoScroll(float speed) {
      this.autoScrollSpeed = speed;
      int direction = speed > 0.0F ? 1 : (speed < 0.0F ? -1 : 0);
      if (this.getAutoScrollDir() != direction) {
         this.setAutoScrollDir(direction);
      }
   }

   private static final Unit onMove$lambda$0(int var0, int var1) {
      return Unit.INSTANCE;
   }

   private static final Unit onActiveChange$lambda$0(boolean it) {
      return Unit.INSTANCE;
   }
}
