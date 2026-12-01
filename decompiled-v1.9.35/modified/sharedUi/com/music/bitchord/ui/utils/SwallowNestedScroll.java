package com.music.bitchord.ui.utils;

import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010",
   d2 = {
         "Lcom/music/bitchord/ui/utils/SwallowNestedScroll;",
         "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;",
         "<init>",
         "()V",
         "onPostScroll",
         "Landroidx/compose/ui/geometry/Offset;",
         "consumed",
         "available",
         "source",
         "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;",
         "onPostScroll-DzOQY0M",
         "(JJI)J",
         "onPostFling",
         "Landroidx/compose/ui/unit/Velocity;",
         "onPostFling-RZ2iAVY",
         "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sharedUi"
   }
)
final class SwallowNestedScroll implements NestedScrollConnection {
   @NotNull
   public static final SwallowNestedScroll INSTANCE = new SwallowNestedScroll();

   private SwallowNestedScroll() {
   }

   @Override
   public long onPostScroll_DzOQY0M/* $VF was: onPostScroll-DzOQY0M */(long consumed, long available, int source) {
      return available;
   }

   @Nullable
   @Override
   public Object onPostFling_RZ2iAVY/* $VF was: onPostFling-RZ2iAVY */(long consumed, long available, @NotNull Continuation<? super Velocity> $completion) {
      return Velocity.box_impl/* $VF was: box-impl */(available);
   }
}
