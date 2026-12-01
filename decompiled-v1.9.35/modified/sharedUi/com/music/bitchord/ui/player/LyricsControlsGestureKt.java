package com.music.bitchord.ui.player;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a'\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0002\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0003*\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0002\u0010\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f",
   d2 = {
         "TAP_SLOP_FACTOR",
         "",
         "revealLyricsControlsOnTap",
         "Landroidx/compose/ui/Modifier;",
         "enabled",
         "",
         "onReveal",
         "Lkotlin/Function0;",
         "",
         "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;",
         "browseLyricsOnWheel",
         "onBrowse",
         "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;",
         "toggleSpotifyCanvasControlsOnTap",
         "onToggle",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nLyricsControlsGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LyricsControlsGesture.kt\ncom/music/bitchord/ui/player/LyricsControlsGestureKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,163:1\n1128#2,6:164\n1128#2,6:170\n1128#2,6:176\n*S KotlinDebug\n*F\n+ 1 LyricsControlsGesture.kt\ncom/music/bitchord/ui/player/LyricsControlsGestureKt\n*L\n53#1:164,6\n110#1:170,6\n139#1:176,6\n*E\n"
)
public final class LyricsControlsGestureKt {
   private static final float TAP_SLOP_FACTOR = 2.5F;

   @FunctionKeyMeta(key = -1343900212, startOffset = 2255, endOffset = 4336)
   @Composable
   @NotNull
   public static final Modifier revealLyricsControlsOnTap(
      @NotNull Modifier $this$revealLyricsControlsOnTap, final boolean enabled, @NotNull Function0<Unit> onReveal, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$revealLyricsControlsOnTap, "<this>");
      Intrinsics.checkNotNullParameter(onReveal, "onReveal");
      ComposerKt.sourceInformationMarkerStart(
         $composer, -1343900212, "C(revealLyricsControlsOnTap)N(enabled,onReveal)51@2383L30,52@2447L1887:LyricsControlsGesture.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1343900212, $changed, -1, "com.music.bitchord.ui.player.revealLyricsControlsOnTap (LyricsControlsGesture.kt:50)");
      }

      final State currentOnReveal = SnapshotStateKt.rememberUpdatedState(onReveal, $composer, 14 & $changed >> 6);
      Modifier var10000 = $this$revealLyricsControlsOnTap;
      Boolean var10001 = enabled;
      ComposerKt.sourceInformationMarkerStart($composer, 1297060395, "CC(remember):LyricsControlsGesture.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = (($changed & 112 ^ 48) > 32 && $composer.changed(enabled) || ($changed & 48) == 32) | $composer.changed(currentOnReveal);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10002;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10002 = it$iv;
      } else {
         Boolean var16 = var10001;
         Modifier var15 = $this$revealLyricsControlsOnTap;
         int var13/* $VF was: $i$a$-cache-LyricsControlsGestureKt$revealLyricsControlsOnTap$1 */ = 0;
         PointerInputEventHandler var17 = new PointerInputEventHandler() {
            @Override
            public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
               if (!enabled) {
                  return Unit.INSTANCE;
               }

               final float tapSlop = $this$pointerInput.getViewConfiguration().getTouchSlop() * 2.5F;
               Object var10000x = ForEachGestureKt.awaitEachGesture(
                  $this$pointerInput,
                  (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        Object L$1;
                        int I$0;
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           AwaitPointerEventScope $this$awaitEachGesture;
                           PointerInputChange down;
                           boolean dragged;
                           PointerEvent event;
                           Iterator bits$iv$iv$iv;
                           Object var14;
                           label149: {
                              label156: {
                                 $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                                 var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 Object var10000x;
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       PointerEventPass var10002x = PointerEventPass.Initial;
                                       Continuation var10003 = this;
                                       this.L$0 = $this$awaitEachGesture;
                                       this.label = 1;
                                       var10000x = TapGestureDetectorKt.awaitFirstDown($this$awaitEachGesture, false, var10002x, var10003);
                                       if (var10000x == var14) {
                                          return var14;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure($result);
                                       var10000x = $result;
                                       break;
                                    case 2:
                                       dragged = (boolean)this.I$0;
                                       down = (PointerInputChange)this.L$1;
                                       ResultKt.throwOnFailure($result);
                                       event = (PointerEvent)$result;
                                       Iterable var27 = event.getChanges();
                                       boolean var33 = false;
                                       bits$iv$iv$iv = var27.iterator();
                                       break label156;
                                    case 3:
                                       dragged = (boolean)this.I$0;
                                       down = (PointerInputChange)this.L$1;
                                       ResultKt.throwOnFailure($result);
                                       event = (PointerEvent)$result;
                                       Iterable $this$firstOrNull$iv = event.getChanges();
                                       boolean $i$f$firstOrNull = false;
                                       bits$iv$iv$iv = $this$firstOrNull$iv.iterator();
                                       break label149;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 down = (PointerInputChange)var10000x;
                                 long var16/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                 int var6/* $VF was: $i$f$getY-impl */ = 0;
                                 long value$iv$iv = var16/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                 int $i$f$unpackFloat2 = 0;
                                 int bits$iv$iv$ivx = (int)(value$iv$iv & 4294967295L);
                                 int $i$f$floatFromBits = 0;
                                 float var47 = Float.intBitsToFloat(bits$iv$iv$ivx);
                                 long var17/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $this$awaitEachGesture.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
                                 var6/* $VF was: $i$f$getY-impl */ = 0;
                                 value$iv$iv = var17/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                                 $i$f$unpackFloat2 = 0;
                                 if (var47 < (int)(value$iv$iv & 4294967295L) / 2.0F) {
                                    return Unit.INSTANCE;
                                 }

                                 if (!PointerType.equals_impl0/* $VF was: equals-impl0 */(
                                    down.getType_T8wyACA/* $VF was: getType-T8wyACA */(),
                                    PointerType.Companion.getMouse_T8wyACA/* $VF was: getMouse-T8wyACA */()
                                 )) {
                                    dragged = false;
                                    PointerEventPass var59 = PointerEventPass.Initial;
                                    Continuation var64 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.I$0 = dragged;
                                    this.label = 3;
                                    Object var53 = $this$awaitEachGesture.awaitPointerEvent(var59, var64);
                                    if (var53 == var14) {
                                       return var14;
                                    }

                                    event = (PointerEvent)var53;
                                    Iterable var31 = event.getChanges();
                                    boolean var39 = false;
                                    bits$iv$iv$iv = var31.iterator();
                                    break label149;
                                 }

                                 dragged = down.isConsumed();
                                 PointerEventPass var10001x = PointerEventPass.Final;
                                 Continuation var61 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.I$0 = dragged;
                                 this.label = 2;
                                 Object var48 = $this$awaitEachGesture.awaitPointerEvent(var10001x, var61);
                                 if (var48 == var14) {
                                    return var14;
                                 }

                                 event = (PointerEvent)var48;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 $i$f$unpackFloat2 = 0;
                                 bits$iv$iv$iv = $this$firstOrNull$iv.iterator();
                              }

                              while (true) {
                                 while (!bits$iv$iv$iv.hasNext()) {
                                    PointerInputChange var49 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange change = var49;
                                    dragged = (boolean)(dragged == 0 ? (change.isConsumed() ? 1 : 0) : 1);
                                    if (!change.getPressed()) {
                                       if (dragged == 0) {
                                          ((Function0)currentOnReveal.getValue()).invoke();
                                       }

                                       return Unit.INSTANCE;
                                    }

                                    PointerEventPass var57 = PointerEventPass.Final;
                                    Continuation var62 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.I$0 = dragged;
                                    this.label = 2;
                                    Object var50 = $this$awaitEachGesture.awaitPointerEvent(var57, var62);
                                    if (var50 == var14) {
                                       return var14;
                                    }

                                    event = (PointerEvent)var50;
                                    Iterable var29 = event.getChanges();
                                    boolean var37 = false;
                                    bits$iv$iv$iv = var29.iterator();
                                 }

                                 Object element$iv = bits$iv$iv$iv.next();
                                 PointerInputChange it = (PointerInputChange)element$iv;
                                 int var13/* $VF was: $i$a$-firstOrNull-LyricsControlsGestureKt$revealLyricsControlsOnTap$1$1$1$change$1 */ = 0;
                                 if (PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                    it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                 )) {
                                    PointerInputChange var51 = (PointerInputChange)element$iv;
                                    if ((PointerInputChange)element$iv == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange var24 = var51;
                                    dragged = (boolean)(dragged == 0 ? (var24.isConsumed() ? 1 : 0) : 1);
                                    if (!var24.getPressed()) {
                                       if (dragged == 0) {
                                          ((Function0)currentOnReveal.getValue()).invoke();
                                       }

                                       return Unit.INSTANCE;
                                    }

                                    PointerEventPass var58 = PointerEventPass.Final;
                                    Continuation var63 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.I$0 = dragged;
                                    this.label = 2;
                                    Object var52 = $this$awaitEachGesture.awaitPointerEvent(var58, var63);
                                    if (var52 == var14) {
                                       return var14;
                                    }

                                    event = (PointerEvent)var52;
                                    Iterable var30 = event.getChanges();
                                    boolean var38 = false;
                                    bits$iv$iv$iv = var30.iterator();
                                 }
                              }
                           }

                           while (true) {
                              Object var54;
                              while (true) {
                                 if (bits$iv$iv$iv.hasNext()) {
                                    Object element$iv = bits$iv$iv$iv.next();
                                    PointerInputChange it = (PointerInputChange)element$iv;
                                    int var46/* $VF was: $i$a$-firstOrNull-LyricsControlsGestureKt$revealLyricsControlsOnTap$1$1$1$change$2 */ = 0;
                                    if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                       it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                    )) {
                                       continue;
                                    }

                                    var54 = (PointerInputChange)element$iv;
                                    break;
                                 }

                                 var54 = null;
                                 break;
                              }

                              var54 = var54;
                              if (var54 == null) {
                                 break;
                              }

                              PointerInputChange change = var54;
                              if (!(
                                 Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                       Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                          change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(),
                                          down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       )
                                    )
                                    > tapSlop
                              )) {
                                 if (event.getChanges().size() > 1) {
                                    dragged = (boolean)1;
                                 } else if (!Offset.equals_impl0/* $VF was: equals-impl0 */(
                                    PointerEventKt.positionChange(change), Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
                                 )) {
                                    change.consume();
                                 }
                              } else {
                                 dragged = (boolean)1;
                              }

                              if (!change.getPressed()) {
                                 if (dragged == 0) {
                                    change.consume();
                                    ((Function0)currentOnReveal.getValue()).invoke();
                                 }
                                 break;
                              }

                              PointerEventPass var60 = PointerEventPass.Initial;
                              Continuation var65 = this;
                              this.L$0 = $this$awaitEachGesture;
                              this.L$1 = down;
                              this.I$0 = dragged;
                              this.label = 3;
                              Object var56 = $this$awaitEachGesture.awaitPointerEvent(var60, var65);
                              if (var56 == var14) {
                                 return var14;
                              }

                              event = (PointerEvent)var56;
                              Iterable $this$firstOrNull$iv = event.getChanges();
                              int $i$f$firstOrNull = 0;
                              bits$iv$iv$iv = $this$firstOrNull$iv.iterator();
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
               return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
            }
         };
         var10000 = var15;
         var10001 = var16;
         Object value$iv = var17;
         $this$cache$iv.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      PointerInputEventHandler var7 = (PointerInputEventHandler)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var6 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var7);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var6;
   }

   @FunctionKeyMeta(key = 2016889249, startOffset = 4801, endOffset = 5335)
   @Composable
   @NotNull
   public static final Modifier browseLyricsOnWheel(
      @NotNull Modifier $this$browseLyricsOnWheel, @NotNull Function0<Unit> onBrowse, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$browseLyricsOnWheel, "<this>");
      Intrinsics.checkNotNullParameter(onBrowse, "onBrowse");
      ComposerKt.sourceInformationMarkerStart(
         $composer, 2016889249, "C(browseLyricsOnWheel)N(onBrowse)108@4894L30,109@4955L378:LyricsControlsGesture.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2016889249, $changed, -1, "com.music.bitchord.ui.player.browseLyricsOnWheel (LyricsControlsGesture.kt:107)");
      }

      final State currentOnBrowse = SnapshotStateKt.rememberUpdatedState(onBrowse, $composer, 14 & $changed >> 3);
      Modifier var10000 = $this$browseLyricsOnWheel;
      Unit var10001 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart($composer, 1200323099, "CC(remember):LyricsControlsGesture.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = $composer.changed(currentOnBrowse);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10002;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10002 = it$iv;
      } else {
         Unit var15 = var10001;
         Modifier var14 = $this$browseLyricsOnWheel;
         int var12/* $VF was: $i$a$-cache-LyricsControlsGestureKt$browseLyricsOnWheel$1 */ = 0;
         PointerInputEventHandler var16 = new PointerInputEventHandler() {
            @Override
            public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
               Object var10000x = ForEachGestureKt.awaitEachGesture(
                  $this$pointerInput,
                  (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                           Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000x;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 PointerEventPass var10001x = PointerEventPass.Main;
                                 Continuation var10002x = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.label = 1;
                                 var10000x = $this$awaitEachGesture.awaitPointerEvent(var10001x, var10002x);
                                 if (var10000x == var10) {
                                    return var10;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 var10000x = $result;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           do {
                              PointerEvent event;
                              label92: {
                                 event = (PointerEvent)var10000x;
                                 var $this$any$iv = event.getChanges();
                                 int $i$f$any = 0;
                                 if ($this$any$iv instanceof Collection) {
                                    if (((Collection)$this$any$iv).isEmpty()) {
                                       if (false) {
                                          ((Function0)currentOnBrowse.getValue()).invoke();
                                          return Unit.INSTANCE;
                                       }
                                       break label92;
                                    }

                                    Iterator var6 = $this$any$iv.iterator();
                                 }

                                 for (Object element$iv : $this$any$iv) {
                                    PointerInputChange it = (PointerInputChange)element$iv;
                                    int var9/* $VF was: $i$a$-any-LyricsControlsGestureKt$browseLyricsOnWheel$1$1$1$1 */ = 0;
                                    if (!Offset.equals_impl0/* $VF was: equals-impl0 */(
                                       it.getScrollDelta_F1C5BW0/* $VF was: getScrollDelta-F1C5BW0 */(),
                                       Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
                                    )) {
                                       if (true) {
                                          ((Function0)currentOnBrowse.getValue()).invoke();
                                          return Unit.INSTANCE;
                                       }
                                       break label92;
                                    }
                                 }

                                 if (false) {
                                    ((Function0)currentOnBrowse.getValue()).invoke();
                                    return Unit.INSTANCE;
                                 }
                              }

                              label84: {
                                 var $this$none$iv = event.getChanges();
                                 int $i$f$none = 0;
                                 Iterator var13;
                                 if ($this$none$iv instanceof Collection) {
                                    if (((Collection)$this$none$iv).isEmpty()) {
                                       if (true) {
                                          return Unit.INSTANCE;
                                       }
                                       break label84;
                                    }

                                    var13 = $this$none$iv.iterator();
                                 } else {
                                    var13 = $this$none$iv.iterator();
                                 }

                                 while (true) {
                                    if (!var13.hasNext()) {
                                       if (true) {
                                          return Unit.INSTANCE;
                                       }
                                       break;
                                    }

                                    Object element$iv = var13.next();
                                    PointerInputChange it = (PointerInputChange)element$iv;
                                    int var16/* $VF was: $i$a$-none-LyricsControlsGestureKt$browseLyricsOnWheel$1$1$1$2 */ = 0;
                                    if (it.getPressed()) {
                                       if (false) {
                                          return Unit.INSTANCE;
                                       }
                                       break;
                                    }
                                 }
                              }

                              PointerEventPass var17 = PointerEventPass.Main;
                              Continuation var18 = this;
                              this.L$0 = $this$awaitEachGesture;
                              this.label = 1;
                              var10000x = $this$awaitEachGesture.awaitPointerEvent(var17, var18);
                           } while (var10000x != var10);

                           return var10;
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
               return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
            }
         };
         var10000 = var14;
         var10001 = var15;
         Object value$iv = var16;
         $this$cache$iv.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      PointerInputEventHandler var6 = (PointerInputEventHandler)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var5 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var5;
   }

   @FunctionKeyMeta(key = 8153985, startOffset = 5807, endOffset = 6938)
   @Composable
   @NotNull
   public static final Modifier toggleSpotifyCanvasControlsOnTap(
      @NotNull Modifier $this$toggleSpotifyCanvasControlsOnTap,
      final boolean enabled,
      @NotNull Function0<Unit> onToggle,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$toggleSpotifyCanvasControlsOnTap, "<this>");
      Intrinsics.checkNotNullParameter(onToggle, "onToggle");
      ComposerKt.sourceInformationMarkerStart(
         $composer, 8153985, "C(toggleSpotifyCanvasControlsOnTap)N(enabled,onToggle)137@5942L30,138@6006L930:LyricsControlsGesture.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(8153985, $changed, -1, "com.music.bitchord.ui.player.toggleSpotifyCanvasControlsOnTap (LyricsControlsGesture.kt:136)");
      }

      final State currentOnToggle = SnapshotStateKt.rememberUpdatedState(onToggle, $composer, 14 & $changed >> 6);
      Modifier var10000 = $this$toggleSpotifyCanvasControlsOnTap;
      Boolean var10001 = enabled;
      ComposerKt.sourceInformationMarkerStart($composer, -753947709, "CC(remember):LyricsControlsGesture.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = (($changed & 112 ^ 48) > 32 && $composer.changed(enabled) || ($changed & 48) == 32) | $composer.changed(currentOnToggle);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10002;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10002 = it$iv;
      } else {
         Boolean var16 = var10001;
         Modifier var15 = $this$toggleSpotifyCanvasControlsOnTap;
         int var13/* $VF was: $i$a$-cache-LyricsControlsGestureKt$toggleSpotifyCanvasControlsOnTap$1 */ = 0;
         PointerInputEventHandler var17 = new PointerInputEventHandler() {
            @Override
            public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
               if (!enabled) {
                  return Unit.INSTANCE;
               }

               final float tapSlop = $this$pointerInput.getViewConfiguration().getTouchSlop() * 2.5F;
               Object var10000x = ForEachGestureKt.awaitEachGesture(
                  $this$pointerInput,
                  (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        Object L$1;
                        int I$0;
                        int I$1;
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                           Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           PointerInputChange down;
                           boolean dragged;
                           boolean claimed;
                           PointerEvent event;
                           Iterator var10;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 PointerEventPass var29 = PointerEventPass.Initial;
                                 Continuation var10003 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.label = 1;
                                 Object var22 = TapGestureDetectorKt.awaitFirstDown($this$awaitEachGesture, false, var29, var10003);
                                 if (var22 == var14) {
                                    return var14;
                                 }

                                 down = (PointerInputChange)var22;
                                 dragged = false;
                                 claimed = down.isConsumed();
                                 PointerEventPass var27 = PointerEventPass.Final;
                                 Continuation var30 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.I$0 = dragged;
                                 this.I$1 = claimed;
                                 this.label = 2;
                                 var22 = $this$awaitEachGesture.awaitPointerEvent(var27, var30);
                                 if (var22 == var14) {
                                    return var14;
                                 }

                                 event = (PointerEvent)var22;
                                 Iterable var17x = event.getChanges();
                                 boolean var20 = false;
                                 var10 = var17x.iterator();
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 down = (PointerInputChange)$result;
                                 dragged = (boolean)0;
                                 claimed = down.isConsumed();
                                 PointerEventPass var10001x = PointerEventPass.Final;
                                 Continuation var10002x = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.I$0 = dragged;
                                 this.I$1 = claimed;
                                 this.label = 2;
                                 Object var10000x = $this$awaitEachGesture.awaitPointerEvent(var10001x, var10002x);
                                 if (var10000x == var14) {
                                    return var14;
                                 }

                                 event = (PointerEvent)var10000x;
                                 Iterable var16x = event.getChanges();
                                 boolean var19 = false;
                                 var10 = var16x.iterator();
                                 break;
                              case 2:
                                 claimed = (boolean)this.I$1;
                                 dragged = (boolean)this.I$0;
                                 down = (PointerInputChange)this.L$1;
                                 ResultKt.throwOnFailure($result);
                                 event = (PointerEvent)$result;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 boolean $i$f$firstOrNull = false;
                                 var10 = $this$firstOrNull$iv.iterator();
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           while (true) {
                              while (true) {
                                 if (var10.hasNext()) {
                                    Object element$iv = var10.next();
                                    PointerInputChange it = (PointerInputChange)element$iv;
                                    int var13/* $VF was: $i$a$-firstOrNull-LyricsControlsGestureKt$toggleSpotifyCanvasControlsOnTap$1$1$1$change$1 */ = 0;
                                    if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                       it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                    )) {
                                       continue;
                                    }

                                    PointerInputChange var25 = (PointerInputChange)element$iv;
                                    if ((PointerInputChange)element$iv == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange var15x = var25;
                                    claimed = (boolean)(claimed == 0 ? (var15x.isConsumed() ? 1 : 0) : 1);
                                    if (!(
                                       Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                             Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                                var15x.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(),
                                                down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                             )
                                          )
                                          > tapSlop
                                    )) {
                                       if (event.getChanges().size() > 1) {
                                          dragged = (boolean)1;
                                       }
                                    } else {
                                       dragged = (boolean)1;
                                    }

                                    if (!var15x.getPressed()) {
                                       if (dragged == 0 && claimed == 0) {
                                          ((Function0)currentOnToggle.getValue()).invoke();
                                       }

                                       return Unit.INSTANCE;
                                    }
                                    break;
                                 }

                                 PointerInputChange var24 = (PointerInputChange)null;
                                 if ((PointerInputChange)null == null) {
                                    return Unit.INSTANCE;
                                 }

                                 PointerInputChange change = var24;
                                 claimed = (boolean)(claimed == 0 ? (change.isConsumed() ? 1 : 0) : 1);
                                 if (!(
                                    Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                          Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                             change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(),
                                             down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                          )
                                       )
                                       > tapSlop
                                 )) {
                                    if (event.getChanges().size() > 1) {
                                       dragged = (boolean)1;
                                    }
                                 } else {
                                    dragged = (boolean)1;
                                 }

                                 if (!change.getPressed()) {
                                    if (dragged == 0 && claimed == 0) {
                                       ((Function0)currentOnToggle.getValue()).invoke();
                                    }

                                    return Unit.INSTANCE;
                                 }
                                 break;
                              }

                              PointerEventPass var28 = PointerEventPass.Final;
                              Continuation var31 = this;
                              this.L$0 = $this$awaitEachGesture;
                              this.L$1 = down;
                              this.I$0 = dragged;
                              this.I$1 = claimed;
                              this.label = 2;
                              Object var26 = $this$awaitEachGesture.awaitPointerEvent(var28, var31);
                              if (var26 == var14) {
                                 return var14;
                              }

                              event = (PointerEvent)var26;
                              Iterable $this$firstOrNull$iv = event.getChanges();
                              int $i$f$firstOrNull = 0;
                              var10 = $this$firstOrNull$iv.iterator();
                           }
                        }

                        @Override
                        public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                           Function2 var3 = new <anonymous constructor>((float)$completionx);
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
               return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
            }
         };
         var10000 = var15;
         var10001 = var16;
         Object value$iv = var17;
         $this$cache$iv.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      PointerInputEventHandler var7 = (PointerInputEventHandler)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var6 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var7);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var6;
   }
}
