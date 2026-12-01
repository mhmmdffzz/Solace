package com.music.bitchord.desktop;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.music.bitchord.ui.components.ShelfRowChrome;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\b\nH\u0017¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0010X\u008a\u0084\u0002",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopShelfRowChrome;",
         "Lcom/music/bitchord/ui/components/ShelfRowChrome;",
         "<init>",
         "()V",
         "Wrap",
         "",
         "state",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "row",
         "Lkotlin/Function0;",
         "Landroidx/compose/runtime/Composable;",
         "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "hovered",
         "",
         "fadeStart",
         "",
         "fadeEnd"
   }
)
@StabilityInferred(parameters = 1)
@SourceDebugExtension(
   "SMAP\nDesktopApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopApp.kt\ncom/music/bitchord/desktop/DesktopShelfRowChrome\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,8705:1\n599#2:8706\n596#2,6:8707\n1128#3,3:8713\n1131#3,3:8717\n1128#3,6:8720\n1128#3,6:8726\n1128#3,6:8734\n1128#3,6:8772\n1128#3,6:8778\n1128#3,6:8820\n1128#3,6:8826\n597#4:8716\n75#5:8732\n1#6:8733\n70#7:8740\n67#7,9:8741\n70#7:8784\n67#7,9:8785\n77#7:8819\n77#7:8835\n81#8,6:8750\n88#8,6:8765\n81#8,6:8794\n88#8,6:8809\n96#8:8818\n96#8:8834\n391#9,9:8756\n400#9:8771\n391#9,9:8800\n400#9,3:8815\n401#9,2:8832\n57#10:8836\n57#10:8839\n60#11:8837\n60#11:8840\n22#12:8838\n22#12:8841\n85#13:8842\n85#13:8843\n85#13:8844\n*S KotlinDebug\n*F\n+ 1 DesktopApp.kt\ncom/music/bitchord/desktop/DesktopShelfRowChrome\n*L\n8008#1:8706\n8008#1:8707,6\n8008#1:8713,3\n8008#1:8717,3\n8009#1:8720,6\n8021#1:8726,6\n8039#1:8734,6\n8046#1:8772,6\n8047#1:8778,6\n8077#1:8820,6\n8084#1:8826,6\n8008#1:8716\n8029#1:8732\n8033#1:8740\n8033#1:8741,9\n8043#1:8784\n8043#1:8785,9\n8043#1:8819\n8033#1:8835\n8033#1:8750,6\n8033#1:8765,6\n8043#1:8794,6\n8043#1:8809,6\n8043#1:8818\n8033#1:8834\n8033#1:8756,9\n8033#1:8771\n8043#1:8800,9\n8043#1:8815,3\n8033#1:8832,2\n8064#1:8836\n8065#1:8839\n8064#1:8837\n8065#1:8840\n8064#1:8838\n8065#1:8841\n8010#1:8842\n8030#1:8843\n8031#1:8844\n*E\n"
)
public final class DesktopShelfRowChrome implements ShelfRowChrome {
   @NotNull
   public static final DesktopShelfRowChrome INSTANCE = new DesktopShelfRowChrome();
   public static final int $stable;

   private DesktopShelfRowChrome() {
   }

   @FunctionKeyMeta(key = 1822495246, startOffset = 409103, endOffset = 413214)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   @Override
   public void Wrap(
      @NotNull final LazyListState state, @NotNull Function2<? super Composer, ? super Integer, Unit> row, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(row, "row");
      $composer = $composer.startRestartGroup(1822495246);
      ComposerKt.sourceInformation(
         $composer,
         "C(Wrap)N(state,row)8007@409185L24,8008@409236L39,8009@409311L25,8020@409954L161,8020@409930L185,8028@410441L7,8029@410503L98,8030@410625L95,8038@411004L52,8038@410981L75,8032@410730L2478:DesktopApp.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(row) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1822495246, $dirty, -1, "com.music.bitchord.desktop.DesktopShelfRowChrome.Wrap (DesktopApp.kt:8006)");
         }

         Composer hovered$delegate = $composer;
         boolean fadeWidth = false;
         int $i$f$rememberCoroutineScope = 0;
         ComposerKt.sourceInformationMarkerStart(hovered$delegate, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
         Composer composer$iv = hovered$delegate;
         ComposerKt.sourceInformationMarkerStart(hovered$delegate, 683736516, "CC(remember):Effects.kt#9igjgp");
         Composer modifier$iv = hovered$delegate;
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv$iv = modifier$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         Object var10000;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-EffectsKt$rememberCoroutineScope$2$iv */ = 0;
            int var18/* $VF was: $i$a$-rememberCoroutineScope-EffectsKt$rememberCoroutineScope$1 */ = 0;
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer$iv);
            modifier$iv.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CoroutineScope modifier$iv$iv = (CoroutineScope)var10000;
         ComposerKt.sourceInformationMarkerEnd(hovered$delegate);
         CoroutineScope measurePolicy$iv$iv = modifier$iv$iv;
         ComposerKt.sourceInformationMarkerEnd(hovered$delegate);
         CoroutineScope scope = measurePolicy$iv$iv;
         ComposerKt.sourceInformationMarkerStart($composer, -928721067, "CC(remember):DesktopApp.kt#9igjgp");
         Composer var78 = $composer;
         boolean invalid$iv = false;
         int $i$f$cachex = 0;
         Object it$iv = var78.rememberedValue();
         invalid$iv$iv = (boolean)0;
         if (it$iv == Composer.Companion.getEmpty()) {
            $i$f$cache = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var78.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource var76 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = var76;
         final State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         Boolean var163 = Wrap$lambda$1(hovered$delegatex);
         ComposerKt.sourceInformationMarkerStart($composer, -928697969, "CC(remember):DesktopApp.kt#9igjgp");
         Composer var82 = $composer;
         boolean invalid$ivx = $composer.changed(hovered$delegatex) | ($dirty & 14) == 4;
         it$iv = 0;
         invalid$iv$iv = (boolean)var82.rememberedValue();
         $i$f$cache = 0;
         Object var170;
         if (!invalid$ivx && invalid$iv$iv != Composer.Companion.getEmpty()) {
            var170 = invalid$iv$iv;
         } else {
            Boolean var74 = var163;
            it$iv$iv = 0;
            var170 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!DesktopShelfRowChrome.Wrap$lambda$1(hovered$delegate)) {
                           return Unit.INSTANCE;
                        }

                        SharedFlow var10000x = DesktopHorizontalScroll.INSTANCE.getTicks();
                        FlowCollector var10001 = new FlowCollector() {
                           public final Object emit(int tick, Continuation<? super Unit> $completionx) {
                              Object var10000x = ScrollExtensionsKt.scrollBy(state, tick * 90.0F, $completionx);
                              return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
                           }
                        };
                        Continuation var10002 = this;
                        this.label = 1;
                        if (var10000x.collect(var10001, var10002) == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  throw new KotlinNothingValueException();
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var163 = var74;
            Object value$iv = var170;
            var82.updateRememberedValue(value$iv);
            var170 = (Function2)value$iv;
         }

         Function2 var79 = var170;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var163, var79, $composer, 0);
         CompositionLocal var83 = CompositionLocalsKt.getLocalDensity();
         composer$iv = $composer;
         it$iv = 0;
         invalid$iv$iv = (boolean)0;
         ComposerKt.sourceInformationMarkerStart(composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var104 = composer$iv.consume(var83);
         ComposerKt.sourceInformationMarkerEnd(composer$iv);
         Density $this$Wrap_u24lambda_u244 = (Density)var104;
         it$iv = 0;
         float fadeWidthx = $this$Wrap_u24lambda_u244.toPx_0680j_4/* $VF was: toPx-0680j_4 */(DesktopAppKt.access$getSHELF_FADE_WIDTH$p());
         State fadeStart$delegate = AnimateAsStateKt.animateFloatAsState(
            state.getCanScrollBackward() ? 1.0F : 0.0F, AnimationSpecKt.tween$default(160, 0, null, 6, null), 0.0F, "shelfFadeStart", null, $composer, 3120, 20
         );
         State fadeEnd$delegate = AnimateAsStateKt.animateFloatAsState(
            state.getCanScrollForward() ? 1.0F : 0.0F, AnimationSpecKt.tween$default(160, 0, null, 6, null), 0.0F, "shelfFadeEnd", null, $composer, 3120, 20
         );
         Modifier var164 = HoverableKt.hoverable$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), interaction, false, 2, null);
         ComposerKt.sourceInformationMarkerStart($composer, -928664478, "CC(remember):DesktopApp.kt#9igjgp");
         Composer var99 = $composer;
         boolean invalid$ivxx = $composer.changedInstance(scope) | ($dirty & 14) == 4;
         it$iv$iv = 0;
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = (int)var99.rememberedValue();
         int var113/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var172;
         if (!invalid$ivxx && var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ != Composer.Companion.getEmpty()) {
            var172 = var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */;
         } else {
            Modifier var161 = var164;
            int var116/* $VF was: $i$a$-cache-DesktopShelfRowChrome$Wrap$2 */ = 0;
            var172 = DesktopShelfRowChrome::Wrap$lambda$7$0;
            var164 = var161;
            Object value$iv = var172;
            var99.updateRememberedValue(value$iv);
            var172 = (Function1)value$iv;
         }

         it$iv = var172;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var95 = DraggableKt.draggable$default(
            var164,
            DraggableKt.rememberDraggableState((Function1<? super Float, Unit>)it$iv, $composer, 0),
            Orientation.Horizontal,
            false,
            null,
            false,
            null,
            null,
            false,
            252,
            null
         );
         it$iv$iv = $composer;
         byte var112 = 0;
         var113/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$ivxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$ivxx);
         Modifier var119 = var95;
         MeasurePolicy var120 = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv$iv;
         int $changed$iv$iv = 112 & var112 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var119);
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
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var120, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var112 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$Wrap_u24lambda_u248 = BoxScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Box-DesktopShelfRowChrome$Wrap$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            1428668568,
            "C8045@411260L55,8046@411353L1179,8042@411159L1398,8076@412839L25,8071@412570L309,8083@413159L24,8078@412892L306:DesktopApp.kt#crriy5"
         );
         Modifier var165 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerx, 323181995, "CC(remember):DesktopApp.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivxxx = false;
         int $i$f$cachexx = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var45 = var165;
            int var46/* $VF was: $i$a$-cache-DesktopShelfRowChrome$Wrap$3$1 */ = 0;
            var172 = DesktopShelfRowChrome::Wrap$lambda$8$0$0;
            var165 = var45;
            Object value$iv = var172;
            $this$cache$iv.updateRememberedValue(value$iv);
            var172 = (Function1)value$iv;
         } else {
            var172 = (Function1)it$ivx;
         }

         Function1 modifier$ivx = var172;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var166 = GraphicsLayerModifierKt.graphicsLayer(var165, modifier$ivx);
         ComposerKt.sourceInformationMarkerStart($composerx, 323186095, "CC(remember):DesktopApp.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxx = $composerx.changed(fadeStart$delegate) | $composerx.changed(fadeWidthx) | $composerx.changed(fadeEnd$delegate);
         $i$f$cachexx = 0;
         it$ivx = $this$cache$iv.rememberedValue();
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivxxx && it$ivx != Composer.Companion.getEmpty()) {
            var172 = (Function1)it$ivx;
         } else {
            Modifier var141 = var166;
            int var145/* $VF was: $i$a$-cache-DesktopShelfRowChrome$Wrap$3$2 */ = 0;
            var172 = DesktopShelfRowChrome::Wrap$lambda$8$1$0;
            var166 = var141;
            Object value$iv = var172;
            $this$cache$iv.updateRememberedValue(value$iv);
            var172 = (Function1)value$iv;
         }

         modifier$ivx = var172;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var150 = DrawModifierKt.drawWithContent(var166, modifier$ivx);
         Composer var130 = $composerx;
         it$ivx = 0;
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var130, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$ivxxx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$ivxxx);
         Modifier var153 = var150;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var130;
         int $changed$iv$ivx = 112 & it$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var153);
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
         int var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var64/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         BoxScope $this$Wrap_u24lambda_u248_u242 = BoxScopeInstance.INSTANCE;
         int var68/* $VF was: $i$a$-Box-DesktopShelfRowChrome$Wrap$3$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1730687356, "C8070@412550L5:DesktopApp.kt#crriy5");
         row.invoke($composerxx, 14 & $dirty >> 3);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var130);
         BoxScope var167 = $this$Wrap_u24lambda_u248;
         Alignment var177 = Alignment.Companion.getCenterStart();
         boolean var10002 = false;
         String var10003 = DesktopStrings.INSTANCE.get("d_scroll_left", "Scroll left");
         boolean var10004 = Wrap$lambda$1(hovered$delegatex) && state.getCanScrollBackward();
         ComposerKt.sourceInformationMarkerStart($composerx, 323232493, "CC(remember):DesktopApp.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxx = ($dirty & 14) == 4 | $composer.changedInstance(scope);
         $i$f$cachexx = 0;
         it$ivx = $this$cache$iv.rememberedValue();
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10005;
         if (!invalid$ivxxx && it$ivx != Composer.Companion.getEmpty()) {
            var10005 = it$ivx;
         } else {
            boolean var69 = var10004;
            String var70 = var10003;
            boolean var71 = false;
            Alignment var72 = var177;
            BoxScope var142 = $this$Wrap_u24lambda_u248;
            int var147/* $VF was: $i$a$-cache-DesktopShelfRowChrome$Wrap$3$4 */ = 0;
            Function0 var73 = DesktopShelfRowChrome::Wrap$lambda$8$3$0;
            var167 = var142;
            var177 = var72;
            var10002 = var71;
            var10003 = var70;
            var10004 = var69;
            Object value$iv = var73;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var151 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopShelfArrow(var167, var177, var10002, var10003, var10004, var151, $composerx, 432 | 14 & $changedx);
         BoxScope var168 = $this$Wrap_u24lambda_u248;
         Alignment var178 = Alignment.Companion.getCenterEnd();
         var10002 = true;
         var10003 = DesktopStrings.INSTANCE.get("d_scroll_right", "Scroll right");
         var10004 = Wrap$lambda$1(hovered$delegatex) && state.getCanScrollForward();
         ComposerKt.sourceInformationMarkerStart($composerx, 323242732, "CC(remember):DesktopApp.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxx = ($dirty & 14) == 4 | $composer.changedInstance(scope);
         $i$f$cachexx = 0;
         it$ivx = $this$cache$iv.rememberedValue();
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivxxx && it$ivx != Composer.Companion.getEmpty()) {
            var10005 = it$ivx;
         } else {
            boolean var156 = var10004;
            String var157 = var10003;
            boolean var158 = true;
            Alignment var159 = var178;
            BoxScope var143 = $this$Wrap_u24lambda_u248;
            int var148/* $VF was: $i$a$-cache-DesktopShelfRowChrome$Wrap$3$5 */ = 0;
            Function0 var160 = DesktopShelfRowChrome::Wrap$lambda$8$4$0;
            var168 = var143;
            var178 = var159;
            var10002 = var158;
            var10003 = var157;
            var10004 = var156;
            Object value$iv = var160;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var152 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopShelfArrow(var168, var178, var10002, var10003, var10004, var152, $composerx, 432 | 14 & $changedx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var169 = $composer.endRestartGroup();
      if (var169 != null) {
         var169.updateScope(DesktopShelfRowChrome::Wrap$lambda$9);
      }
   }

   private static final Unit Wrap$lambda$7$0(CoroutineScope $scope, final LazyListState $state, final float delta) {
      BuildersKt.launch$default($scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ScrollableState var10000 = $state;
                  float var10001 = -delta;
                  Continuation var10002 = this;
                  this.label = 1;
                  if (ScrollExtensionsKt.scrollBy(var10000, var10001, var10002) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return Unit.INSTANCE;
   }

   private static final Unit Wrap$lambda$8$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit Wrap$lambda$8$1$0(float $fadeWidth, State $fadeStart$delegate, State $fadeEnd$delegate, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      if (Wrap$lambda$5($fadeStart$delegate) > 0.01F) {
         DrawScope var10000 = $this$drawWithContent;
         Companion var10001 = Brush.Companion;
         Color[] var4 = new Color[]{
            Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), Wrap$lambda$5($fadeStart$delegate), 0.0F, 0.0F, 0.0F, 14, null
               )
            ),
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */())
         };
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
            var10000,
            Companion.horizontalGradient_8A_3gB4$default/* $VF was: horizontalGradient-8A-3gB4$default */(
               var10001, CollectionsKt.listOf(var4), 0.0F, $fadeWidth, 0, 8, null
            ),
            0L,
            0L,
            0.0F,
            null,
            null,
            BlendMode.Companion.getDstIn_0nO6VwU/* $VF was: getDstIn-0nO6VwU */(),
            62,
            null
         );
      }

      if (Wrap$lambda$6($fadeEnd$delegate) > 0.01F) {
         DrawScope var20 = $this$drawWithContent;
         Companion var21 = Brush.Companion;
         Color[] var12 = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */()),
            Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), Wrap$lambda$6($fadeEnd$delegate), 0.0F, 0.0F, 0.0F, 14, null
               )
            )
         };
         List var10002 = CollectionsKt.listOf(var12);
         long var13/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var6/* $VF was: $i$f$getWidth-impl */ = 0;
         long value$iv$iv = var13/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat1 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
         int $i$f$floatFromBits = 0;
         float var10003 = Float.intBitsToFloat(bits$iv$iv$iv) - $fadeWidth;
         long var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         var6/* $VF was: $i$f$getWidth-impl */ = 0;
         value$iv$iv = var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
         $i$f$unpackFloat1 = 0;
         bits$iv$iv$iv = (int)(value$iv$iv >> 32);
         $i$f$floatFromBits = 0;
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
            var20,
            Companion.horizontalGradient_8A_3gB4$default/* $VF was: horizontalGradient-8A-3gB4$default */(
               var21, var10002, var10003, Float.intBitsToFloat(bits$iv$iv$iv), 0, 8, null
            ),
            0L,
            0L,
            0.0F,
            null,
            null,
            BlendMode.Companion.getDstIn_0nO6VwU/* $VF was: getDstIn-0nO6VwU */(),
            62,
            null
         );
      }

      return Unit.INSTANCE;
   }

   private static final Unit Wrap$lambda$8$3$0(LazyListState $state, CoroutineScope $scope) {
      Wrap$page($state, $scope, false);
      return Unit.INSTANCE;
   }

   private static final Unit Wrap$lambda$8$4$0(LazyListState $state, CoroutineScope $scope) {
      Wrap$page($state, $scope, true);
      return Unit.INSTANCE;
   }

   private static final boolean Wrap$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void Wrap$page(final LazyListState $state, CoroutineScope scope, final boolean forward) {
      LazyListLayoutInfo it = $state.getLayoutInfo();
      int var6/* $VF was: $i$a$-let-DesktopShelfRowChrome$Wrap$page$viewport$1 */ = 0;
      int viewport = it.getViewportEndOffset() - it.getViewportStartOffset();
      final int distance = RangesKt.coerceAtLeast(viewport - 120, 120);
      BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ScrollableState var10000 = $state;
                  float var10001 = forward ? distance : -distance;
                  Continuation var10003 = this;
                  this.label = 1;
                  if (ScrollExtensionsKt.animateScrollBy$default(var10000, var10001, null, var10003, 2, null) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
   }

   private static final float Wrap$lambda$5(State<Float> $fadeStart$delegate) {
      State $this$getValue$iv = $fadeStart$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float Wrap$lambda$6(State<Float> $fadeEnd$delegate) {
      State $this$getValue$iv = $fadeEnd$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit Wrap$lambda$9(
      DesktopShelfRowChrome $tmp3_rcvr, LazyListState $state, Function2 $row, int $$changed, Composer $composer, int $force
   ) {
      $tmp3_rcvr.Wrap($state, $row, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
