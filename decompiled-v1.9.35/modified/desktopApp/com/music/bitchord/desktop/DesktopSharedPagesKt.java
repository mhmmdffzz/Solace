package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import com.music.bitchord.data.settings.LibrarySort;
import com.music.bitchord.ui.icons.BitChordIcons;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u0098\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032A\u0010\u0004\u001a=\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\f\u001a\u00020\r22\u0010\u000e\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a9\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\"\u0010#¨\u0006$²\u0006\n\u0010%\u001a\u00020&X\u008a\u008e\u0002²\u0006\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020&\u0018\u00010'\"\b\b\u0000\u0010\u0002*\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0019X\u008a\u008e\u0002",
   d2 = {
         "DesktopPointerMenuHost",
         "",
         "T",
         "",
         "menu",
         "Lkotlin/Function2;",
         "Lkotlin/ParameterName;",
         "name",
         "target",
         "Lkotlin/Function0;",
         "onDismiss",
         "Landroidx/compose/runtime/Composable;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "content",
         "Lkotlin/Function1;",
         "open",
         "(Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "DesktopLibrarySortMenu",
         "(Landroidx/compose/runtime/Composer;I)V",
         "DesktopPlayPill",
         "label",
         "",
         "onClick",
         "iconOnly",
         "",
         "size",
         "Landroidx/compose/ui/unit/Dp;",
         "DesktopPlayPill--jt2gSs",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZFLandroidx/compose/runtime/Composer;II)V",
         "DesktopCircleButton",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "contentDescription",
         "DesktopCircleButton--jt2gSs",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/Composer;II)V",
         "desktopApp",
         "pointer",
         "Landroidx/compose/ui/geometry/Offset;",
         "Lkotlin/Pair;",
         "sort",
         "Lcom/music/bitchord/data/settings/LibrarySort;"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopSharedPages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopSharedPagesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,379:1\n1128#2,6:380\n1128#2,6:386\n1128#2,6:392\n1128#2,6:430\n1128#2,6:436\n1128#2,6:475\n1128#2,6:489\n1128#2,6:528\n1128#2,6:534\n1128#2,6:632\n70#3:398\n67#3,9:399\n70#3:443\n67#3,9:444\n77#3:484\n77#3:488\n70#3:495\n66#3,10:496\n77#3:543\n70#3:582\n68#3,8:583\n77#3:617\n81#4,6:408\n88#4,6:423\n81#4,6:453\n88#4,6:468\n96#4:483\n96#4:487\n81#4,6:506\n88#4,6:521\n96#4:542\n81#4,6:552\n88#4,6:567\n96#4:579\n81#4,6:591\n88#4,6:606\n96#4:616\n391#5,9:414\n400#5:429\n391#5,9:459\n400#5:474\n401#5,2:481\n401#5,2:485\n391#5,9:512\n400#5:527\n401#5,2:540\n391#5,9:558\n400#5:573\n401#5,2:577\n391#5,9:597\n400#5:612\n401#5,2:614\n122#6:442\n122#6:544\n122#6:545\n122#6:575\n122#6:576\n122#6:581\n99#7,6:546\n106#7:580\n66#8:574\n66#8:613\n65#9:618\n69#9:621\n60#10:619\n70#10:622\n80#10:624\n22#11:620\n32#12:623\n85#13:625\n117#13,2:626\n85#13:628\n117#13,2:629\n85#13:639\n85#13:640\n117#13,2:641\n2068#14:631\n2069#14:638\n*S KotlinDebug\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopSharedPagesKt\n*L\n259#1:380,6\n260#1:386,6\n264#1:392,6\n273#1:430,6\n277#1:436,6\n280#1:475,6\n290#1:489,6\n292#1:528,6\n295#1:534,6\n312#1:632,6\n261#1:398\n261#1:399,9\n275#1:443\n275#1:444,9\n275#1:484\n261#1:488\n291#1:495\n291#1:496,10\n291#1:543\n368#1:582\n368#1:583,8\n368#1:617\n261#1:408,6\n261#1:423,6\n275#1:453,6\n275#1:468,6\n275#1:483\n261#1:487\n291#1:506,6\n291#1:521,6\n291#1:542\n334#1:552,6\n334#1:567,6\n334#1:579\n368#1:591,6\n368#1:606,6\n368#1:616\n261#1:414,9\n261#1:429\n275#1:459,9\n275#1:474\n275#1:481,2\n261#1:485,2\n291#1:512,9\n291#1:527\n291#1:540,2\n334#1:558,9\n334#1:573\n334#1:577,2\n368#1:597,9\n368#1:612\n368#1:614,2\n278#1:442\n332#1:544\n340#1:545\n348#1:575\n351#1:576\n366#1:581\n334#1:546,6\n334#1:580\n348#1:574\n376#1:613\n277#1:618\n277#1:621\n277#1:619\n277#1:622\n277#1:624\n277#1:620\n277#1:623\n259#1:625\n259#1:626,2\n260#1:628\n260#1:629,2\n289#1:639\n290#1:640\n290#1:641,2\n296#1:631\n296#1:638\n*E\n"
)
public final class DesktopSharedPagesKt {
   @FunctionKeyMeta(key = 646570772, startOffset = 10157, endOffset = 11209)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
   public static final <T> void DesktopPointerMenuHost(
      @NotNull Function4<? super T, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> menu,
      @Nullable Modifier modifier,
      @NotNull Function3<? super Function1<? super T, Unit>, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var5
   ) {
      Intrinsics.checkNotNullParameter(menu, "menu");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(646570772);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopPointerMenuHost)N(menu,modifier,content)258@10373L40,259@10432L51,263@10569L294,260@10488L719:DesktopSharedPages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(menu) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(content) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(646570772, $dirty, -1, "com.music.bitchord.desktop.DesktopPointerMenuHost (DesktopSharedPages.kt:257)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1415739076, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$pointer$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(
               Offset.box_impl/* $VF was: box-impl */(Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()), null, 2, null
            );
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState target$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState pointer$delegate = target$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1415737177, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer var95 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var95.rememberedValue();
         int var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$target$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var95.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var92 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         target$delegate = var92;
         Modifier var131 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         Object var10001 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -1415732550, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer var96 = $composer;
         invalid$ivx = false;
         it$iv = 0;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var96.rememberedValue();
         var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10002;
         if (var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            Unit var88 = (Unit)var10001;
            Modifier var87 = var131;
            int var112/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$1 */ = 0;
            PointerInputEventHandler var89 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = $this$pointerInput.awaitPointerEventScope(
                     (Function2)(new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           AwaitPointerEventScope $this$awaitPointerEventScope = (AwaitPointerEventScope)this.L$0;
                           Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000x;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 PointerEventPass var10001x = PointerEventPass.Initial;
                                 Continuation var10002x = this;
                                 this.L$0 = $this$awaitPointerEventScope;
                                 this.label = 1;
                                 var10000x = $this$awaitPointerEventScope.awaitPointerEvent(var10001x, var10002x);
                                 if (var10000x == var8) {
                                    return var8;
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
                              PointerEvent event = (PointerEvent)var10000x;
                              PointerInputChange var9 = CollectionsKt.firstOrNull(event.getChanges());
                              if (var9 != null) {
                                 PointerInputChange var4 = var9;
                                 MutableState var5x = pointer$delegate;
                                 PointerInputChange it = var4;
                                 int var7/* $VF was: $i$a$-let-DesktopSharedPagesKt$DesktopPointerMenuHost$1$1$1$1 */ = 0;
                                 DesktopSharedPagesKt.DesktopPointerMenuHost$lambda$2(var5x, it.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */());
                              }

                              PointerEventPass var10 = PointerEventPass.Initial;
                              Continuation var11 = this;
                              this.L$0 = $this$awaitPointerEventScope;
                              this.label = 1;
                              var10000x = $this$awaitPointerEventScope.awaitPointerEvent(var10, var11);
                           } while (var10000x != var8);

                           return var8;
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
                     }), $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }
            };
            var131 = var87;
            var10001 = var88;
            Object value$iv = var89;
            var96.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         PointerInputEventHandler var93 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var94 = SuspendingPointerInputFilterKt.pointerInput(var131, var10001, var93);
         it$iv = $composer;
         byte var106 = 0;
         var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$ivx);
         Modifier var114 = var94;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var106 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var114);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var106 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopPointerMenuHost_u24lambda_u247 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-DesktopSharedPagesKt$DesktopPointerMenuHost$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1082472459, "C272@10889L36,272@10881L44:DesktopSharedPages.kt#crriy5");
         Function3 var132 = content;
         ComposerKt.sourceInformationMarkerStart($composerx, 519270834, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivxx = false;
         int $i$f$cachex = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var41/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Function3 var42 = content;
            int var43/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$2$1 */ = 0;
            var10001 = DesktopSharedPagesKt::DesktopPointerMenuHost$lambda$7$0$0;
            var132 = var42;
            Object value$iv = var10001;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         } else {
            var10001 = (Function1)it$ivx;
         }

         Function1 var45 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var132.invoke(var45, $composerx, 6 | 112 & $dirty >> 3);
         Pair var121 = DesktopPointerMenuHost$lambda$4(target$delegate);
         if (var121 == null) {
            $composerx.startReplaceGroup(-1082413840);
            $composerx.endReplaceGroup();
            Object var136 = null;
         } else {
            $composerx.startReplaceGroup(-1082413839);
            ComposerKt.sourceInformation($composerx, "*276@11032L51,274@10974L217");
            Pair var115 = var121;
            $i$f$cachex = 0;
            it$ivx = var115.component1();
            long at = ((Offset)var115.component2()).unbox_impl/* $VF was: unbox-impl */();
            var131 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composerx, -1554718186, "CC(remember):DesktopSharedPages.kt#9igjgp");
            Composer var118 = $composerx;
            boolean invalid$ivxxx = $composerx.changed(at);
            int $i$f$cachexx = 0;
            Object it$ivxx = var118.rememberedValue();
            int var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            if (!invalid$ivxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var10001 = (Function1)it$ivxx;
            } else {
               Modifier var52 = var131;
               int var53/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$2$2$1 */ = 0;
               var10001 = DesktopSharedPagesKt::DesktopPointerMenuHost$lambda$7$1$0$0;
               var131 = var52;
               Object value$iv = var10001;
               var118.updateRememberedValue(value$iv);
               var10001 = (Function1)value$iv;
            }

            Function1 modifier$ivx = var10001;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var131 = OffsetKt.offset(var131, modifier$ivx);
            int $this$dp$iv = 1;
            int $i$f$getDp = 0;
            Modifier var129 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var131, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            Composer var123 = $composerx;
            it$ivxx = 0;
            var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var123, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            invalid$ivxxx = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$ivxxx);
            Modifier var127 = var129;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var123;
            int $changed$iv$ivx = 112 & it$ivxx << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var127);
            Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivx = $composer$iv$ivx;
            int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
            int $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $composer$iv$iv$ivx.startReusableNode();
            if ($composer$iv$iv$ivx.getInserting()) {
               $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
            } else {
               $composer$iv$iv$ivx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
            int var68/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivx = $composer$iv$iv$ivx;
            int var71/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$ivxx >> 6;
            Composer $composerxx = $composer$ivx;
            BoxScope $this$DesktopPointerMenuHost_u24lambda_u247_u241_u241 = BoxScopeInstance.INSTANCE;
            int var75/* $VF was: $i$a$-Box-DesktopSharedPagesKt$DesktopPointerMenuHost$2$2$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -444286690, "C279@11160L17,279@11149L28:DesktopSharedPages.kt#crriy5");
            Function4 var135 = menu;
            var10001 = it$ivx;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1925331162, "CC(remember):DesktopSharedPages.kt#9igjgp");
            Composer $this$cache$ivx = $composerxx;
            boolean invalid$ivxxxx = false;
            int $i$f$cachexxx = 0;
            Object it$ivxxx = $this$cache$ivx.rememberedValue();
            int var80/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (it$ivxxx == Composer.Companion.getEmpty()) {
               Object var81 = it$ivx;
               Function4 var82 = menu;
               int var83/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopPointerMenuHost$2$2$2$1 */ = 0;
               Function0 var84 = DesktopSharedPagesKt::DesktopPointerMenuHost$lambda$7$1$1$0$0;
               var135 = var82;
               var10001 = var81;
               Object value$iv = var84;
               $this$cache$ivx.updateRememberedValue(value$iv);
               var10002 = value$iv;
            } else {
               var10002 = it$ivxxx;
            }

            Function0 var86 = (Function0)var10002;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            var135.invoke(var10001, var86, $composerxx, 48 | 896 & $dirty << 6);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var123);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var137 = $composer.endRestartGroup();
      if (var137 != null) {
         var137.updateScope(DesktopSharedPagesKt::DesktopPointerMenuHost$lambda$8);
      }
   }

   @FunctionKeyMeta(key = 1451758046, startOffset = 11329, endOffset = 12790)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopLibrarySortMenu(@Nullable Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1451758046);
      ComposerKt.sourceInformation($composer, "C(DesktopLibrarySortMenu)288@11405L16,289@11438L34,290@11477L1311:DesktopSharedPages.kt#crriy5");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1451758046, $changed, -1, "com.music.bitchord.desktop.DesktopLibrarySortMenu (DesktopSharedPages.kt:287)");
         }

         State sort$delegate = SnapshotStateKt.collectAsState(DesktopAppUiHost.INSTANCE.getLibrarySort(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, -724885472, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var10/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopLibrarySortMenu$open$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState modifier$iv = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState open$delegate = modifier$iv;
         Composer var46 = $composer;
         it$iv = 0;
         var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var46, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
         Modifier modifier$iv$iv = modifier$ivx;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var46;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopLibrarySortMenu_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Box-DesktopSharedPagesKt$DesktopLibrarySortMenu$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 432309888, "C291@11522L15,291@11491L174,294@11730L16,294@11748L1034,294@11674L1108:DesktopSharedPages.kt#crriy5"
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -1232980793, "CC(remember):DesktopSharedPages.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var37/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopLibrarySortMenu$1$1 */ = 0;
            Object value$iv = DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$4$0$0;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         Function0 var39 = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopToolbarButton_942rkJo/* $VF was: DesktopToolbarButton-942rkJo */(
            var39,
            false,
            0.0F,
            ComposableSingletons$DesktopSharedPagesKt.INSTANCE.getLambda$_1489231081$desktopApp/* $VF was: getLambda$-1489231081$desktopApp */(),
            $composerx,
            3078,
            6
         );
         boolean var60 = DesktopLibrarySortMenu$lambda$2(open$delegate);
         ComposerKt.sourceInformationMarkerStart($composerx, -1232974136, "CC(remember):DesktopSharedPages.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivx = false;
         $i$f$cachex = 0;
         it$ivx = $this$cache$iv.rememberedValue();
         var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10001;
         if (it$ivx == Composer.Companion.getEmpty()) {
            boolean var40 = var60;
            int var56/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopLibrarySortMenu$1$2 */ = 0;
            Function0 var41 = DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$4$1$0;
            var60 = var40;
            Object value$iv = var41;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = it$ivx;
         }

         var39 = (Function0)var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopSurfacesKt.DesktopDropdownMenu(
            var60,
            var39,
            null,
            ComposableLambdaKt.rememberComposableLambda(-1620637846, true, DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$4$2, $composerx, 54),
            $composerx,
            3120,
            4
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var46);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var61 = $composer.endRestartGroup();
      if (var61 != null) {
         var61.updateScope(DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$5);
      }
   }

   @FunctionKeyMeta(key = -1121771190, startOffset = 13068, endOffset = 14019)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopPlayPill__jt2gSs/* $VF was: DesktopPlayPill--jt2gSs */(
      @NotNull String label, @NotNull Function0<Unit> onClick, boolean iconOnly, float size, @Nullable Composer $composer, int $changed, int var6
   ) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1121771190);
      ComposerKt.sourceInformation($composer, "C(DesktopPlayPill)N(label,onClick,iconOnly,size:c#ui.unit.Dp)333@13194L823:DesktopSharedPages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(iconOnly) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(size) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            iconOnly = false;
         }

         if ((var6 & 8) != 0) {
            int $this$dp$iv = 50;
            int $i$f$getDp = 0;
            size = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1121771190, $dirty, -1, "com.music.bitchord.desktop.DesktopPlayPill (DesktopSharedPages.kt:332)");
         }

         Modifier var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  Modifier.Companion
                     .then(
                        iconOnly
                           ? SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size)
                           : SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(Modifier.Companion, size)
                     ),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               null,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         Modifier var10001;
         if (iconOnly) {
            var10001 = Modifier.Companion;
         } else {
            var10001 = Modifier.Companion;
            int $this$dp$iv = 32;
            int $i$f$getDp = 0;
            var10001 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
            );
         }

         Modifier var48 = var10000.then(var10001);
         Horizontal var50 = Arrangement.INSTANCE.getCenter();
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var50, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var48;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DesktopPlayPill__jt2gSs_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-DesktopSharedPagesKt$DesktopPlayPill$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -775989871, "C343@13615L229:DesktopSharedPages.kt#crriy5");
         ImageVector $this$dp$iv = BitChordIcons.INSTANCE.getTransportPlay();
         String $i$f$getDp = iconOnly ? label : null;
         long var38 = Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */();
         var10000 = Modifier.Companion;
         float var60;
         if (iconOnly) {
            float $this$dp$ivx = size;
            float other$iv = 0.44F;
            int var42/* $VF was: $i$f$times-u2uoSUM */ = 0;
            var60 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx * other$iv);
         } else {
            int $this$dp$ivx = 18;
            int $i$f$getDpx = 0;
            var60 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         }

         Modifier var43 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, var60);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$iv, $i$f$getDp, var43, var38, $composerx, 3072, 0);
         if (!iconOnly) {
            $composerx.startReplaceGroup(-775746739);
            ComposerKt.sourceInformation($composerx, "350@13882L28,351@13957L10,351@13923L78");
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 8;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
            );
            TextStyle var52 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
            long var44 = Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               label, null, var44, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var52, $composerx, 384 | 14 & $dirty, 0, 131066
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-775609316);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var58 = $composer.endRestartGroup();
      if (var58 != null) {
         var58.updateScope(DesktopSharedPagesKt::DesktopPlayPill__jt2gSs$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 487956807, startOffset = 14233, endOffset = 14704)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopCircleButton__jt2gSs/* $VF was: DesktopCircleButton--jt2gSs */(
      @NotNull ImageVector icon,
      @NotNull String contentDescription,
      @NotNull Function0<Unit> onClick,
      float size,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(487956807);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopCircleButton)N(icon,contentDescription,onClick,size:c#ui.unit.Dp)367@14368L334:DesktopSharedPages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(size) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 8) != 0) {
            int $this$dp$iv = 50;
            int $i$f$getDp = 0;
            size = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(487956807, $dirty, -1, "com.music.bitchord.desktop.DesktopCircleButton (DesktopSharedPages.kt:366)");
         }

         Modifier var43 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size), RoundedCornerShapeKt.getCircleShape()),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         Alignment var44 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var44, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var43;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopCircleButton__jt2gSs_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-DesktopSharedPagesKt$DesktopCircleButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1135338488, "C375@14606L90:DesktopSharedPages.kt#crriy5");
         long var36 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Modifier var10000 = Modifier.Companion;
         float var38 = size;
         float other$iv = 0.44F;
         int var40/* $VF was: $i$f$times-u2uoSUM */ = 0;
         Modifier var41 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */(var38 * other$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, contentDescription, var41, var36, $composerx, 3072 | 14 & $dirty | 112 & $dirty, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var45 = $composer.endRestartGroup();
      if (var45 != null) {
         var45.updateScope(DesktopSharedPagesKt::DesktopCircleButton__jt2gSs$lambda$1);
      }
   }

   private static final Unit DesktopPointerMenuHost$lambda$7$0$0(MutableState $pointer$delegate, MutableState $target$delegate, Object item) {
      Intrinsics.checkNotNullParameter(item, "item");
      DesktopPointerMenuHost$lambda$5(
         $target$delegate, TuplesKt.to(item, Offset.box_impl/* $VF was: box-impl */(DesktopPointerMenuHost$lambda$1($pointer$delegate)))
      );
      return Unit.INSTANCE;
   }

   private static final IntOffset DesktopPointerMenuHost$lambda$7$1$0$0(long $at, Density $this$offset) {
      Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
      long var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = $at;
      int var5/* $VF was: $i$f$getX-impl */ = 0;
      long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      int var12 = MathKt.roundToInt(Float.intBitsToFloat(bits$iv$iv$iv));
      long var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = $at;
      int var15/* $VF was: $i$f$getY-impl */ = 0;
      long value$iv$ivx = var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      int y$iv = MathKt.roundToInt(Float.intBitsToFloat($i$f$floatFromBits));
      var5/* $VF was: $i$f$getX-impl */ = 0;
      int var16 = var12;
      int val2$iv$iv = y$iv;
      $i$f$unpackFloat1 = 0;
      return IntOffset.box_impl/* $VF was: box-impl */(IntOffset.constructor_impl/* $VF was: constructor-impl */((long)var16 << 32 | val2$iv$iv & 4294967295L));
   }

   private static final Unit DesktopPointerMenuHost$lambda$7$1$1$0$0(MutableState $target$delegate) {
      DesktopPointerMenuHost$lambda$5($target$delegate, null);
      return Unit.INSTANCE;
   }

   private static final long DesktopPointerMenuHost$lambda$1(MutableState<Offset> $pointer$delegate) {
      State $this$getValue$iv = $pointer$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Offset)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final void DesktopPointerMenuHost$lambda$2(MutableState<Offset> $pointer$delegate, long var1) {
      MutableState $this$setValue$iv = $pointer$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = Offset.box_impl/* $VF was: box-impl */(var1/* $VF was: <set-?> */);
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final <T> Pair<T, Offset> DesktopPointerMenuHost$lambda$4(MutableState<Pair<T, Offset>> $target$delegate) {
      State $this$getValue$iv = $target$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Pair<T, Offset>)$this$getValue$iv.getValue();
   }

   private static final <T> void DesktopPointerMenuHost$lambda$5(MutableState<Pair<T, Offset>> $target$delegate, Pair<? extends T, Offset> var1) {
      MutableState $this$setValue$iv = $target$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopPointerMenuHost$lambda$8(
      Function4 $menu, Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopPointerMenuHost($menu, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLibrarySortMenu$lambda$4$0$0(MutableState $open$delegate) {
      DesktopLibrarySortMenu$lambda$3($open$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLibrarySortMenu$lambda$4$1$0(MutableState $open$delegate) {
      DesktopLibrarySortMenu$lambda$3($open$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLibrarySortMenu$lambda$4$2$0$1$0(LibrarySort $option, MutableState $open$delegate) {
      DesktopAppUiHost.INSTANCE.setLibrarySort($option);
      DesktopLibrarySortMenu$lambda$3($open$delegate, false);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1811738660, startOffset = 11863, endOffset = 12364)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLibrarySortMenu$lambda$4$2$0$0(LibrarySort $option, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C298@11889L453:DesktopSharedPages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1811738660,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopLibrarySortMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSharedPages.kt:298)"
            );
         }
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(switch ($option) {
            case DEFAULT -> DesktopStrings.INSTANCE.get("sort_default", "Default order");
            case TITLE_ASC -> DesktopStrings.INSTANCE.get("sort_title_ascending", "Alphabetical (A to Z)");
            case TITLE_DESC -> DesktopStrings.INSTANCE.get("sort_title_descending", "Alphabetical (Z to A)");
            default -> throw new NoWhenBranchMatchedException();
         }, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1620637846, startOffset = 11748, endOffset = 12782)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLibrarySortMenu$lambda$4$2(
      State $sort$delegate, MutableState $open$delegate, ColumnScope $this$DesktopDropdownMenu, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDropdownMenu, "$this$DesktopDropdownMenu");
      ComposerKt.sourceInformation($composer, "C*297@11863L501,311@12615L124,296@11818L940:DesktopSharedPages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1620637846, $changed, -1, "com.music.bitchord.desktop.DesktopLibrarySortMenu.<anonymous>.<anonymous> (DesktopSharedPages.kt:295)"
            );
         }

         Iterable $this$forEach$iv = LibrarySort.getEntries();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            LibrarySort option = (LibrarySort)element$iv;
            int var10/* $VF was: $i$a$-forEach-DesktopSharedPagesKt$DesktopLibrarySortMenu$1$3$1 */ = 0;
            Function2 var11 = option == DesktopLibrarySortMenu$lambda$0($sort$delegate)
               ? ComposableSingletons$DesktopSharedPagesKt.INSTANCE.getLambda$89914602$desktopApp()
               : null;
            Function2 var10000 = ComposableLambdaKt.rememberComposableLambda(
               -1811738660, true, DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$4$2$0$0, $composer, 54
            );
            ComposerKt.sourceInformationMarkerStart($composer, 1108413608, "CC(remember):DesktopSharedPages.kt#9igjgp");
            Composer $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changed(option.ordinal());
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var21;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var21 = (Function0)it$iv;
            } else {
               Function2 var17 = var10000;
               int var18/* $VF was: $i$a$-cache-DesktopSharedPagesKt$DesktopLibrarySortMenu$1$3$1$2 */ = 0;
               var21 = DesktopSharedPagesKt::DesktopLibrarySortMenu$lambda$4$2$0$1$0;
               var10000 = var17;
               Object value$iv = var21;
               $this$cache$iv.updateRememberedValue(value$iv);
               var21 = (Function0)value$iv;
            }

            Function0 var20 = var21;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SkikoMenu_skikoKt.DropdownMenuItem(var10000, var20, null, null, var11, false, null, null, null, $composer, 6, 492);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final LibrarySort DesktopLibrarySortMenu$lambda$0(State<? extends LibrarySort> $sort$delegate) {
      State $this$getValue$iv = $sort$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LibrarySort)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopLibrarySortMenu$lambda$2(MutableState<Boolean> $open$delegate) {
      State $this$getValue$iv = $open$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopLibrarySortMenu$lambda$3(MutableState<Boolean> $open$delegate, boolean var1) {
      MutableState $this$setValue$iv = $open$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopLibrarySortMenu$lambda$5(int $$changed, Composer $composer, int $force) {
      DesktopLibrarySortMenu($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlayPill__jt2gSs$lambda$1(
      String $label, Function0 $onClick, boolean $iconOnly, float $size, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopPlayPill__jt2gSs/* $VF was: DesktopPlayPill--jt2gSs */(
         $label, $onClick, $iconOnly, $size, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopCircleButton__jt2gSs$lambda$1(
      ImageVector $icon, String $contentDescription, Function0 $onClick, float $size, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopCircleButton__jt2gSs/* $VF was: DesktopCircleButton--jt2gSs */(
         $icon, $contentDescription, $onClick, $size, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }
}
