package com.music.bitchord.ui.utils;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0005",
   d2 = {
         "guardSheetFromContentTouches",
         "Landroidx/compose/ui/Modifier;",
         "sheetState",
         "Landroidx/compose/material3/SheetState;",
         "containSheetGestures",
         "sharedUi"
   }
)
public final class SheetGestureGuardKt {
   @NotNull
   public static final Modifier guardSheetFromContentTouches(@NotNull Modifier $this$guardSheetFromContentTouches, @NotNull final SheetState sheetState) {
      Intrinsics.checkNotNullParameter($this$guardSheetFromContentTouches, "<this>");
      Intrinsics.checkNotNullParameter(sheetState, "sheetState");
      return SuspendingPointerInputFilterKt.pointerInput(
         $this$guardSheetFromContentTouches,
         sheetState,
         new PointerInputEventHandler() {
            @Override
            public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
               Object var10000 = ForEachGestureKt.awaitEachGesture(
                  $this$pointerInput,
                  (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        Object L$1;
                        float F$0;
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           AwaitPointerEventScope $this$invokeSuspend_u24lambda_u240;
                           PointerInputChange down;
                           float offset;
                           Iterator var10;
                           Object var14;
                           label123: {
                              $this$invokeSuspend_u24lambda_u240 = (AwaitPointerEventScope)this.L$0;
                              var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    PointerEventPass var10002 = PointerEventPass.Initial;
                                    Continuation var10003 = this;
                                    this.L$0 = $this$invokeSuspend_u24lambda_u240;
                                    this.label = 1;
                                    Object var34 = TapGestureDetectorKt.awaitFirstDown($this$invokeSuspend_u24lambda_u240, false, var10002, var10003);
                                    if (var34 == var14) {
                                       return var14;
                                    }

                                    down = (PointerInputChange)var34;
                                    if (!down.isConsumed()) {
                                       return Unit.INSTANCE;
                                    }

                                    SheetState var23 = sheetState;

                                    Object var25;
                                    try {
                                       int var30/* $VF was: $i$a$-runCatching-SheetGestureGuardKt$guardSheetFromContentTouches$1$1$offset$1 */ = 0;
                                       var25 = Result.constructor_impl/* $VF was: constructor-impl */(Boxing.boxFloat(var23.requireOffset()));
                                    } catch (Throwable var15) {
                                       var25 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var15));
                                    }

                                    Object var20 = var25;
                                    Float var35 = (Float)(Result.isFailure_impl/* $VF was: isFailure-impl */(var20) ? null : var20);
                                    if (var35 == null) {
                                       return Unit.INSTANCE;
                                    }

                                    offset = var35;
                                    if (offset > 1.0F) {
                                       return Unit.INSTANCE;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    if (!down.isConsumed()) {
                                       return Unit.INSTANCE;
                                    }

                                    SheetState var7 = sheetState;

                                    Object var24;
                                    try {
                                       boolean var29 = false;
                                       var24 = Result.constructor_impl/* $VF was: constructor-impl */(Boxing.boxFloat(var7.requireOffset()));
                                    } catch (Throwable var16) {
                                       var24 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var16));
                                    }

                                    Object change = var24;
                                    Float var10000x = (Float)(Result.isFailure_impl/* $VF was: isFailure-impl */(change) ? null : change);
                                    if (var10000x == null) {
                                       return Unit.INSTANCE;
                                    }

                                    offset = var10000x;
                                    if (offset > 1.0F) {
                                       return Unit.INSTANCE;
                                    }
                                    break;
                                 case 2:
                                    offset = this.F$0;
                                    down = (PointerInputChange)this.L$1;
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    boolean $i$f$firstOrNull = false;
                                    var10 = $this$firstOrNull$iv.iterator();
                                    break label123;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              PointerEventPass var10001 = PointerEventPass.Main;
                              Continuation var43 = this;
                              this.L$0 = $this$invokeSuspend_u24lambda_u240;
                              this.L$1 = down;
                              this.F$0 = offset;
                              this.label = 2;
                              Object var36 = $this$invokeSuspend_u24lambda_u240.awaitPointerEvent(var10001, var43);
                              if (var36 == var14) {
                                 return var14;
                              }

                              PointerEvent event = (PointerEvent)var36;
                              Iterable $this$firstOrNull$iv = event.getChanges();
                              int $i$f$firstOrNull = 0;
                              var10 = $this$firstOrNull$iv.iterator();
                           }

                           while (true) {
                              while (!var10.hasNext()) {
                                 PointerInputChange var37 = (PointerInputChange)null;
                                 if ((PointerInputChange)null == null) {
                                    return Unit.INSTANCE;
                                 }

                                 PointerInputChange change = var37;
                                 if (!change.getPressed()) {
                                    return Unit.INSTANCE;
                                 }

                                 if (!Offset.equals_impl0/* $VF was: equals-impl0 */(
                                    PointerEventKt.positionChange(change), Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
                                 )) {
                                    change.consume();
                                    return Unit.INSTANCE;
                                 }

                                 PointerEventPass var41 = PointerEventPass.Main;
                                 Continuation var44 = this;
                                 this.L$0 = $this$invokeSuspend_u24lambda_u240;
                                 this.L$1 = down;
                                 this.F$0 = offset;
                                 this.label = 2;
                                 Object var38 = $this$invokeSuspend_u24lambda_u240.awaitPointerEvent(var41, var44);
                                 if (var38 == var14) {
                                    return var14;
                                 }

                                 PointerEvent var18 = (PointerEvent)var38;
                                 Iterable var27 = var18.getChanges();
                                 boolean var32 = false;
                                 var10 = var27.iterator();
                              }

                              Object element$iv = var10.next();
                              PointerInputChange it = (PointerInputChange)element$iv;
                              int var13/* $VF was: $i$a$-firstOrNull-SheetGestureGuardKt$guardSheetFromContentTouches$1$1$change$1 */ = 0;
                              if (PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                 it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                              )) {
                                 PointerInputChange var39 = (PointerInputChange)element$iv;
                                 if ((PointerInputChange)element$iv == null) {
                                    break;
                                 }

                                 PointerInputChange var22 = var39;
                                 if (!var22.getPressed()) {
                                    break;
                                 }

                                 if (!Offset.equals_impl0/* $VF was: equals-impl0 */(
                                    PointerEventKt.positionChange(var22), Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
                                 )) {
                                    var22.consume();
                                    break;
                                 }

                                 PointerEventPass var42 = PointerEventPass.Main;
                                 Continuation var45 = this;
                                 this.L$0 = $this$invokeSuspend_u24lambda_u240;
                                 this.L$1 = down;
                                 this.F$0 = offset;
                                 this.label = 2;
                                 Object var40 = $this$invokeSuspend_u24lambda_u240.awaitPointerEvent(var42, var45);
                                 if (var40 == var14) {
                                    return var14;
                                 }

                                 PointerEvent var19 = (PointerEvent)var40;
                                 Iterable var28 = var19.getChanges();
                                 boolean var33 = false;
                                 var10 = var28.iterator();
                              }
                           }

                           return Unit.INSTANCE;
                        }

                        @Override
                        public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                           Function2 var3 = new <anonymous constructor>($completionx);
                           var3.L$0 = value;
                           return (Continuation<Unit>)var3;
                        }

                        public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                           return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                     }
                  ),
                  $completion
               );
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
            }
         }
      );
   }

   @NotNull
   public static final Modifier containSheetGestures(@NotNull Modifier $this$containSheetGestures) {
      Intrinsics.checkNotNullParameter($this$containSheetGestures, "<this>");
      return SuspendingPointerInputFilterKt.pointerInput(
         NestedScrollModifierKt.nestedScroll$default($this$containSheetGestures, SwallowNestedScroll.INSTANCE, null, 2, null),
         Unit.INSTANCE,
         <unrepresentable>.INSTANCE
      );
   }
}
