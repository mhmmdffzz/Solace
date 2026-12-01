package com.music.bitchord.desktop;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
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
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t\"\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002",
   d2 = {
         "DesktopSidePanelColumn",
         "",
         "panel",
         "Lcom/music/bitchord/desktop/DesktopSidePanel;",
         "onClose",
         "Lkotlin/Function0;",
         "content",
         "Lkotlin/Function1;",
         "Landroidx/compose/runtime/Composable;",
         "(Lcom/music/bitchord/desktop/DesktopSidePanel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V",
         "SIDE_PANEL_WIDTH",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "HEADER_HEIGHT",
         "QUEUE_HEADER_HEIGHT",
         "SLIDE_MS",
         "",
         "CROSSFADE_MS",
         "desktopApp",
         "shown"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopSidePanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSidePanel.kt\ncom/music/bitchord/desktop/DesktopSidePanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,124:1\n1128#2,6:125\n70#3:131\n67#3,9:132\n70#3:236\n67#3,9:237\n77#3:271\n77#3:279\n81#4,6:141\n88#4,6:156\n81#4,6:173\n88#4,6:188\n81#4,6:206\n88#4,6:221\n96#4:231\n81#4,6:246\n88#4,6:261\n96#4:270\n96#4:274\n96#4:278\n81#4,6:293\n88#4,6:308\n96#4:318\n391#5,9:147\n400#5:162\n391#5,9:179\n400#5:194\n391#5,9:212\n400#5:227\n401#5,2:229\n391#5,9:252\n400#5,3:267\n401#5,2:272\n401#5,2:276\n391#5,9:299\n400#5:314\n401#5,2:316\n87#6:163\n84#6,9:164\n94#6:275\n122#7:195\n122#7:228\n122#7:233\n122#7:234\n122#7:235\n122#7:315\n122#7:320\n122#7:321\n122#7:322\n99#8:196\n96#8,9:197\n106#8:232\n99#8:283\n96#8,9:284\n106#8:319\n85#9:280\n117#9,2:281\n*S KotlinDebug\n*F\n+ 1 DesktopSidePanel.kt\ncom/music/bitchord/desktop/DesktopSidePanelKt\n*L\n52#1:125,6\n68#1:131\n68#1:132,9\n100#1:236\n100#1:237,9\n100#1:271\n68#1:279\n68#1:141,6\n68#1:156,6\n74#1:173,6\n74#1:188,6\n75#1:206,6\n75#1:221,6\n75#1:231\n100#1:246,6\n100#1:261,6\n100#1:270\n74#1:274\n68#1:278\n61#1:293,6\n61#1:308,6\n61#1:318\n68#1:147,9\n68#1:162\n74#1:179,9\n74#1:194\n75#1:212,9\n75#1:227\n75#1:229,2\n100#1:252,9\n100#1:267,3\n74#1:272,2\n68#1:276,2\n61#1:299,9\n61#1:314\n61#1:316,2\n74#1:163\n74#1:164,9\n74#1:275\n79#1:195\n91#1:228\n105#1:233\n106#1:234\n107#1:235\n62#1:315\n119#1:320\n120#1:321\n121#1:322\n75#1:196\n75#1:197,9\n75#1:232\n61#1:283\n61#1:284,9\n61#1:319\n52#1:280\n52#1:281,2\n*E\n"
)
public final class DesktopSidePanelKt {
   private static final float SIDE_PANEL_WIDTH;
   private static final float HEADER_HEIGHT;
   private static final float QUEUE_HEADER_HEIGHT;
   private static final int SLIDE_MS = 260;
   private static final int CROSSFADE_MS = 180;

   @FunctionKeyMeta(key = -1762627138, startOffset = 1935, endOffset = 5486)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopSidePanelColumn(
      @Nullable DesktopSidePanel panel,
      @NotNull Function0<Unit> onClose,
      @NotNull Function3<? super DesktopSidePanel, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(onClose, "onClose");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(-1762627138);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopSidePanelColumn)N(panel,onClose,content)51@2189L34,59@2633L2851,53@2265L3219:DesktopSidePanel.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(panel == null ? -1 : panel.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClose) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(content) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1762627138, $dirty, -1, "com.music.bitchord.desktop.DesktopSidePanelColumn (DesktopSidePanel.kt:49)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1667556832, "CC(remember):DesktopSidePanel.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopSidePanelKt$DesktopSidePanelColumn$shown$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(panel, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var7 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState shown$delegate = var7;
         if (panel != null) {
            DesktopSidePanelColumn$lambda$2(shown$delegate, panel);
         }

         AnimatedVisibilityKt.AnimatedVisibility(
            panel != null,
            null,
            EnterExitTransitionKt.expandHorizontally$default(
                  AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, null), Alignment.Companion.getStart(), false, null, 12, null
               )
               .plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null), 0.0F, 2, null)),
            EnterExitTransitionKt.shrinkHorizontally$default(
                  AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, null), Alignment.Companion.getStart(), false, null, 12, null
               )
               .plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(130, 0, null, 6, null), 0.0F, 2, null)),
            null,
            ComposableLambdaKt.rememberComposableLambda(-274689050, true, DesktopSidePanelKt::DesktopSidePanelColumn$lambda$3, $composer, 54),
            $composer,
            196608,
            18
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var16 = $composer.endRestartGroup();
      if (var16 != null) {
         var16.updateScope(DesktopSidePanelKt::DesktopSidePanelColumn$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -813139804, startOffset = 2958, endOffset = 5468)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSidePanelColumn$lambda$3$0$0(
      Function0 $onClose, Function3 $content, DesktopSidePanel which, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(which, "which");
      ComposerKt.sourceInformation($composer, "CN(which)67@2985L2469:DesktopSidePanel.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(which.ordinal()) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -813139804, $dirty, -1, "com.music.bitchord.desktop.DesktopSidePanelColumn.<anonymous>.<anonymous>.<anonymous> (DesktopSidePanel.kt:67)"
            );
         }

         Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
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
         BoxScope $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-DesktopSidePanelKt$DesktopSidePanelColumn$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1470476659, "C73@3344L2092:DesktopSidePanel.kt#crriy5");
         if (which == DesktopSidePanel.QUEUE) {
            $composerx.startReplaceGroup(1470446712);
            ComposerKt.sourceInformation($composerx, "71@3280L20,71@3253L48");
            BoxKt.Box(
               DesktopAppKt.desktopChromeGlass(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, 0.0F, $composerx, 6, 3), $composerx, 0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1470538968);
            $composerx.endReplaceGroup();
         }

         Modifier modifier$ivx = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = modifier$ivx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivxx;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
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
         int var54/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var57/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Column-DesktopSidePanelKt$DesktopSidePanelColumn$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1166363930, "C74@3401L1432,99@4858L556:DesktopSidePanel.kt#crriy5");
         Modifier var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), which == DesktopSidePanel.LYRICS ? HEADER_HEIGHT : QUEUE_HEADER_HEIGHT
         );
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var99 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, var10001, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 10, null
         );
         androidx.compose.ui.Alignment.Vertical propagateMinConstraints$ivx = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxxxx = $composerxx;
         short $changed$ivxxxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, propagateMinConstraints$ivx, $composer$ivxxxx, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier modifier$iv$ivxx = var99;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxxx;
         int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxx);
         Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxx = $composer$iv$ivxx;
         int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxx.startReusableNode();
         if ($composer$iv$iv$ivxx.getInserting()) {
            $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivxx);
         } else {
            $composer$iv$iv$ivxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
         int var82/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var85/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         RowScope $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var89/* $VF was: $i$a$-Row-DesktopSidePanelKt$DesktopSidePanelColumn$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 1755096895, "C83@3975L389,90@4393L414:DesktopSidePanel.kt#crriy5");
         String $this$dp$ivx = which == DesktopSidePanel.LYRICS ? DesktopStrings.INSTANCE.get("lyrics", "Lyrics") : "";
         long var91 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         long var93 = TextUnitKt.getSp(15);
         FontWeight var95 = FontWeight.Companion.getSemiBold();
         Modifier var96 = RowScope.weight$default(
            $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivx, var96, var91, null, var93, null, var95, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 1597824, 0, 262056
         );
         int $this$dp$ivxx = 28;
         int $i$f$getDpx = 0;
         DesktopAppKt.DesktopToolbarButton_942rkJo/* $VF was: DesktopToolbarButton-942rkJo */(
            $onClose,
            false,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx),
            ComposableSingletons$DesktopSidePanelKt.INSTANCE.getLambda$217407013$desktopApp(),
            $composerxxx,
            3456,
            2
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         var10000 = ColumnScope.weight$default(
            $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240_u240,
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            1.0F,
            false,
            2,
            null
         );
         if (which == DesktopSidePanel.LYRICS) {
            $this$dp$iv = 18;
            $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            $this$dp$iv = 14;
            $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         float var10003;
         if (which == DesktopSidePanel.LYRICS) {
            $this$dp$iv = 18;
            $i$f$getDp = 0;
            var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            $this$dp$iv = 4;
            $i$f$getDp = 0;
            var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Modifier var105 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, var10001, 0.0F, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 2, null
         );
         $composer$ivxxxx = $composerxx;
         byte var116 = 0;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivxx = false;
         measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivxx);
         modifier$iv$ivxx = var105;
         measurePolicy$iv$ivxx = measurePolicy$ivxx;
         $composer$iv$ivxx = $composer$ivxxxx;
         $changed$iv$ivxx = 112 & var116 << 3;
         $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxx);
         factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivxx = $composer$iv$ivxx;
         $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
         $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxx.startReusableNode();
         if ($composer$iv$iv$ivxx.getInserting()) {
            $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivxx);
         } else {
            $composer$iv$iv$ivxx.useNode();
         }

         $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
         var82/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         $composer$ivxxxxx = $composer$iv$iv$ivxx;
         var85/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxxx = 6 | 112 & var116 >> 6;
         $composerxxx = $composer$ivxxxxx;
         BoxScope $this$DesktopSidePanelColumn_u24lambda_u243_u240_u240_u240_u240_u241 = BoxScopeInstance.INSTANCE;
         var89/* $VF was: $i$a$-Row-DesktopSidePanelKt$DesktopSidePanelColumn$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1561218929, "C109@5374L14:DesktopSidePanel.kt#crriy5");
         $content.invoke(which, $composerxxx, 14 & $dirty);
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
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

      return Unit.INSTANCE;
   }

   private static final DesktopSidePanel DesktopSidePanelColumn$lambda$1(MutableState<DesktopSidePanel> $shown$delegate) {
      State $this$getValue$iv = $shown$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopSidePanel)$this$getValue$iv.getValue();
   }

   private static final void DesktopSidePanelColumn$lambda$2(MutableState<DesktopSidePanel> $shown$delegate, DesktopSidePanel var1) {
      MutableState $this$setValue$iv = $shown$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -274689050, startOffset = 2633, endOffset = 5484)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSidePanelColumn$lambda$3(
      MutableState $shown$delegate, Function0 $onClose, Function3 $content, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
      ComposerKt.sourceInformation($composer, "C60@2643L2835:DesktopSidePanel.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-274689050, $changed, -1, "com.music.bitchord.desktop.DesktopSidePanelColumn.<anonymous> (DesktopSidePanel.kt:60)");
      }

      Modifier modifier$iv = SizeKt.fillMaxHeight$default(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, SIDE_PANEL_WIDTH), 0.0F, 1, null);
      Composer $composer$iv = $composer;
      int $changed$iv = 6;
      int $i$f$Row = 0;
      ComposerKt.sourceInformationMarkerStart(
         $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
      androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
      MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
         horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
      );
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
      int var29/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
      ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      int $changedx = 6 | 112 & $changed$iv >> 6;
      Composer $composerx = $composer$ivx;
      RowScope $this$DesktopSidePanelColumn_u24lambda_u243_u240 = RowScopeInstance.INSTANCE;
      int var33/* $VF was: $i$a$-Row-DesktopSidePanelKt$DesktopSidePanelColumn$1$1 */ = 0;
      $composerx.startReplaceGroup(-1696057124);
      ComposerKt.sourceInformation($composerx, "C61@2711L68,66@2958L2510,62@2792L2676:DesktopSidePanel.kt#crriy5");
      Modifier var10000 = Modifier.Companion;
      int $this$dp$iv = 1;
      int $i$f$getDp = 0;
      BoxKt.Box(
         BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxHeight$default(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), 0.0F, 1, null
            ),
            DesktopAppKt.getDesktopDivider(),
            null,
            2,
            null
         ),
         $composerx,
         6
      );
      DesktopSidePanel var36 = DesktopSidePanelColumn$lambda$1($shown$delegate);
      if (var36 == null) {
         $composerx.endReplaceGroup();
      } else {
         CrossfadeKt.Crossfade(
            var36,
            null,
            AnimationSpecKt.tween$default(180, 0, null, 6, null),
            "sidePanel",
            ComposableLambdaKt.rememberComposableLambda(-813139804, true, DesktopSidePanelKt::DesktopSidePanelColumn$lambda$3$0$0, $composerx, 54),
            $composerx,
            28032,
            2
         );
         $composerx.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd($composer$ivx);
      $composer$iv$iv$iv.endNode();
      ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
      ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
      ComposerKt.sourceInformationMarkerEnd($composer$iv);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSidePanelColumn$lambda$4(
      DesktopSidePanel $panel, Function0 $onClose, Function3 $content, int $$changed, Composer $composer, int $force
   ) {
      DesktopSidePanelColumn($panel, $onClose, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 360;
      int $i$f$getDp = 0;
      SIDE_PANEL_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 46;
      $i$f$getDp = 0;
      HEADER_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 30;
      $i$f$getDp = 0;
      QUEUE_HEADER_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
