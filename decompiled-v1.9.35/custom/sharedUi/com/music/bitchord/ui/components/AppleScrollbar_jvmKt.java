package com.music.bitchord.ui.components;

import androidx.compose.foundation.ScrollbarStyle;
import androidx.compose.foundation.Scrollbar_desktopKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.v2.ScrollbarAdapter;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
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
   d1 = "\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001a0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\r\u001a\u001d\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017",
   d2 = {
         "AppleScrollbarStyle",
         "Landroidx/compose/foundation/ScrollbarStyle;",
         "AppleScrollbarBox",
         "",
         "state",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "content",
         "Lkotlin/Function0;",
         "Landroidx/compose/runtime/Composable;",
         "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "Landroidx/compose/foundation/lazy/grid/LazyGridState;",
         "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "AppleScrollbar",
         "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V",
         "AppleEdge",
         "Landroidx/compose/foundation/layout/BoxScope;",
         "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/Composer;I)V",
         "AppleBar",
         "adapter",
         "Landroidx/compose/foundation/v2/ScrollbarAdapter;",
         "(Landroidx/compose/foundation/v2/ScrollbarAdapter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nAppleScrollbar.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppleScrollbar.jvm.kt\ncom/music/bitchord/ui/components/AppleScrollbar_jvmKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,82:1\n70#2:83\n67#2,9:84\n77#2:118\n70#2:119\n67#2,9:120\n77#2:154\n81#3,6:93\n88#3,6:108\n96#3:117\n81#3,6:129\n88#3,6:144\n96#3:153\n391#4,9:99\n400#4,3:114\n391#4,9:135\n400#4,3:150\n122#5:155\n122#5:156\n122#5:157\n*S KotlinDebug\n*F\n+ 1 AppleScrollbar.jvm.kt\ncom/music/bitchord/ui/components/AppleScrollbar_jvmKt\n*L\n40#1:83\n40#1:84,9\n40#1:118\n53#1:119\n53#1:120,9\n53#1:154\n40#1:93,6\n40#1:108,6\n40#1:117\n53#1:129,6\n53#1:144,6\n53#1:153\n40#1:99,9\n40#1:114,3\n53#1:135,9\n53#1:150,3\n78#1:155\n26#1:156\n27#1:157\n*E\n"
)
public final class AppleScrollbar_jvmKt {
   @NotNull
   private static final ScrollbarStyle AppleScrollbarStyle;

   @FunctionKeyMeta(key = 2028969202, startOffset = 1374, endOffset = 1558)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void AppleScrollbarBox(
      @NotNull LazyListState state,
      @NotNull Modifier modifier,
      @NotNull Function2<? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(modifier, "modifier");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(2028969202);
      ComposerKt.sourceInformation($composer, "C(AppleScrollbarBox)N(state,modifier,content)39@1492L64:AppleScrollbar.jvm.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(content) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2028969202, $dirty, -1, "com.music.bitchord.ui.components.AppleScrollbarBox (AppleScrollbar.jvm.kt:38)");
         }

         Modifier modifier$iv = modifier;
         Composer $composer$iv = $composer;
         int $changed$iv = 14 & $dirty >> 3;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = modifier$iv;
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
         int var26/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var29/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$AppleScrollbarBox_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-AppleScrollbar_jvmKt$AppleScrollbarBox$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 498384617, "C40@1516L9,41@1534L16:AppleScrollbar.jvm.kt#3tkdi1");
         content.invoke($composerx, 14 & $dirty >> 6);
         AppleEdge($this$AppleScrollbarBox_u24lambda_u240, state, $composerx, 14 & $changedx | 112 & $dirty << 3);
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(AppleScrollbar_jvmKt::AppleScrollbarBox$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1462228298, startOffset = 1579, endOffset = 2065)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void AppleScrollbarBox(
      @NotNull LazyGridState state,
      @NotNull Modifier modifier,
      @NotNull Function2<? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(modifier, "modifier");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(1462228298);
      ComposerKt.sourceInformation($composer, "C(AppleScrollbarBox)N(state,modifier,content)51@1729L31,52@1765L298:AppleScrollbar.jvm.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(content) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1462228298, $dirty, -1, "com.music.bitchord.ui.components.AppleScrollbarBox (AppleScrollbar.jvm.kt:50)");
         }

         ScrollbarAdapter adapter = Scrollbar_desktopKt.rememberScrollbarAdapter2(state, $composer, 14 & $dirty);
         Modifier modifier$iv = modifier;
         Composer $composer$iv = $composer;
         int $changed$iv = 14 & $dirty >> 3;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = modifier$iv;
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
         int var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$AppleScrollbarBox_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Box-AppleScrollbar_jvmKt$AppleScrollbarBox$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 236561383, "C53@1789L9:AppleScrollbar.jvm.kt#3tkdi1");
         content.invoke($composerx, 14 & $dirty >> 6);
         if (!state.getCanScrollBackward() && !state.getCanScrollForward()) {
            $composerx.startReplaceGroup(236818930);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-269455871);
            ComposerKt.sourceInformation($composerx, "56@2040L17");
            AppleBar(adapter, null, $composerx, 0, 2);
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(AppleScrollbar_jvmKt::AppleScrollbarBox$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -1693854630, startOffset = 2086, endOffset = 2305)
   @Composable
   public static final void AppleScrollbar(@NotNull LazyListState state, @NotNull Modifier modifier, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(modifier, "modifier");
      $composer = $composer.startRestartGroup(-1693854630);
      ComposerKt.sourceInformation($composer, "C(AppleScrollbar)N(state,modifier)62@2185L31:AppleScrollbar.jvm.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1693854630, $dirty, -1, "com.music.bitchord.ui.components.AppleScrollbar (AppleScrollbar.jvm.kt:61)");
         }

         ScrollbarAdapter adapter = Scrollbar_desktopKt.rememberScrollbarAdapter2(state, $composer, 14 & $dirty);
         if (!state.getCanScrollBackward() && !state.getCanScrollForward()) {
            $composer.startReplaceGroup(-52306360);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1688139);
            ComposerKt.sourceInformation($composer, "63@2276L27");
            AppleBar(adapter, modifier, $composer, 112 & $dirty, 0);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(AppleScrollbar_jvmKt::AppleScrollbar$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -490743339, startOffset = 2427, endOffset = 2554)
   @Composable
   private static final void AppleEdge(BoxScope $this$AppleEdge, LazyListState state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-490743339);
      ComposerKt.sourceInformation($composer, "C(AppleEdge)N(state)69@2478L74:AppleScrollbar.jvm.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$AppleEdge) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(state) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-490743339, $dirty, -1, "com.music.bitchord.ui.components.AppleEdge (AppleScrollbar.jvm.kt:68)");
         }

         AppleScrollbar(
            state,
            SizeKt.fillMaxHeight$default($this$AppleEdge.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0F, 1, null),
            $composer,
            14 & $dirty >> 3
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(AppleScrollbar_jvmKt::AppleEdge$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1080777677, startOffset = 2674, endOffset = 2917)
   @Composable
   private static final void AppleBar(ScrollbarAdapter adapter, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-1080777677);
      ComposerKt.sourceInformation($composer, "C(AppleBar)N(adapter,modifier)75@2751L164:AppleScrollbar.jvm.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(adapter) ? 4 : 2;
      }

      if ((var4 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1080777677, $dirty, -1, "com.music.bitchord.ui.components.AppleBar (AppleScrollbar.jvm.kt:74)");
         }

         int $this$dp$iv = 3;
         int $i$f$getDp = 0;
         float var6 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 6;
         int $i$f$getDpx = 0;
         float var12 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 6;
         int $i$f$getDpxx = 0;
         float var14 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Scrollbar_desktopKt.VerticalScrollbar(
            adapter,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(modifier, 0.0F, var12, var6, var14, 1, null),
            false,
            AppleScrollbarStyle,
            null,
            $composer,
            3072 | 14 & $dirty,
            20
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(AppleScrollbar_jvmKt::AppleBar$lambda$0);
      }
   }

   private static final Unit AppleScrollbarBox$lambda$1(
      LazyListState $state, Modifier $modifier, Function2 $content, int $$changed, Composer $composer, int $force
   ) {
      AppleScrollbarBox($state, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleScrollbarBox$lambda$3(
      LazyGridState $state, Modifier $modifier, Function2 $content, int $$changed, Composer $composer, int $force
   ) {
      AppleScrollbarBox($state, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleScrollbar$lambda$0(LazyListState $state, Modifier $modifier, int $$changed, Composer $composer, int $force) {
      AppleScrollbar($state, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleEdge$lambda$0(BoxScope $this_AppleEdge, LazyListState $state, int $$changed, Composer $composer, int $force) {
      AppleEdge($this_AppleEdge, $state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBar$lambda$0(ScrollbarAdapter $adapter, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      AppleBar($adapter, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 26;
      int $i$f$getDp = 0;
      float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 7;
      $i$f$getDp = 0;
      AppleScrollbarStyle = new ScrollbarStyle(
         var10002,
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv),
         RoundedCornerShapeKt.getCircleShape(),
         450,
         ColorKt.Color(783002546),
         ColorKt.Color(2360060850L),
         null
      );
   }
}
