package com.music.bitchord.desktop;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction.Cancel;
import androidx.compose.foundation.interaction.PressInteraction.Press;
import androidx.compose.foundation.interaction.PressInteraction.Release;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.WindowScope;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Window;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a>\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\u0012\u001aX\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u001d\u0010\u001a\u001a\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0\u001b¢\u0006\u0002\b\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a8\u0010-\u001a\u00020\u000b*\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u00022\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0002\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004\"\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010#\u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010$\u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010%\u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010&\u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010'\u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"\"\u0010\u0010(\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)\"\u0010\u0010*\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)\"\u0010\u0010+\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)\"\u0010\u0010,\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)¨\u00062²\u0006\n\u00103\u001a\u000204X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000204X\u008a\u0084\u0002",
   d2 = {
         "LocalDesktopWindowActions",
         "Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "Lcom/music/bitchord/desktop/DesktopWindowActions;",
         "getLocalDesktopWindowActions",
         "()Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "LocalDesktopWindowScope",
         "Landroidx/compose/ui/window/WindowScope;",
         "getLocalDesktopWindowScope",
         "DesktopTitleBarDragArea",
         "",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "onTap",
         "Lkotlin/Function0;",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "DesktopWindowButtons",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "MacCaptionButton",
         "label",
         "",
         "fill",
         "Landroidx/compose/ui/graphics/Color;",
         "onClick",
         "inactiveFill",
         "glyph",
         "Lkotlin/Function2;",
         "Landroidx/compose/ui/graphics/drawscope/DrawScope;",
         "Lkotlin/ExtensionFunctionType;",
         "MacCaptionButton-Xl0XUpA",
         "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "CAPTION_TOUCH_SIZE",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "CAPTION_HEIGHT",
         "MAC_DOT_RADIUS",
         "GLYPH_HALF",
         "HAIRLINE",
         "BAR_PRESS_CORNER",
         "MAC_CLOSE",
         "J",
         "MAC_MINIMIZE",
         "MAC_MAXIMIZE",
         "MAC_GLYPH",
         "captionPress",
         "interaction",
         "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
         "scope",
         "actions",
         "desktopApp",
         "maximized",
         "",
         "hovered"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopWindowChrome.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWindowChrome.kt\ncom/music/bitchord/desktop/DesktopWindowChromeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,299:1\n75#2:300\n75#2:301\n75#2:376\n75#2:381\n75#2:382\n70#3:302\n67#3,9:303\n77#3:337\n70#3:344\n67#3,9:345\n77#3:380\n70#3:453\n68#3,8:454\n77#3:487\n81#4,6:312\n88#4,6:327\n96#4:336\n81#4,6:354\n88#4,6:369\n96#4:379\n81#4,6:391\n88#4,6:406\n96#4:433\n81#4,6:462\n88#4,6:477\n96#4:486\n391#5,9:318\n400#5,3:333\n391#5,9:360\n400#5:375\n401#5,2:377\n391#5,9:397\n400#5:412\n401#5,2:431\n391#5,9:468\n400#5,3:483\n1128#6,6:338\n1128#6,6:413\n1128#6,6:419\n1128#6,6:425\n1128#6,6:435\n1128#6,6:441\n1128#6,6:447\n122#7:383\n122#7:384\n122#7:490\n122#7:491\n122#7:492\n127#7:493\n127#7:494\n122#7:495\n99#8,6:385\n106#8:434\n85#9:488\n85#9:489\n*S KotlinDebug\n*F\n+ 1 DesktopWindowChrome.kt\ncom/music/bitchord/desktop/DesktopWindowChromeKt\n*L\n66#1:300\n67#1:301\n90#1:376\n100#1:381\n102#1:382\n69#1:302\n69#1:303,9\n69#1:337\n78#1:344\n78#1:345,9\n78#1:380\n168#1:453\n168#1:454,8\n168#1:487\n69#1:312,6\n69#1:327,6\n69#1:336\n78#1:354,6\n78#1:369,6\n78#1:379\n106#1:391,6\n106#1:406,6\n106#1:433\n168#1:462,6\n168#1:477,6\n168#1:486\n69#1:318,9\n69#1:333,3\n78#1:360,9\n78#1:375\n78#1:377,2\n106#1:397,9\n106#1:412\n106#1:431,2\n168#1:468,9\n168#1:483,3\n77#1:338,6\n111#1:413,6\n129#1:419,6\n143#1:425,6\n165#1:435,6\n180#1:441,6\n181#1:447,6\n107#1:383\n108#1:384\n193#1:490\n194#1:491\n195#1:492\n198#1:493\n199#1:494\n202#1:495\n106#1:385,6\n106#1:434\n101#1:488\n166#1:489\n*E\n"
)
public final class DesktopWindowChromeKt {
   @NotNull
   private static final ProvidableCompositionLocal<DesktopWindowActions> LocalDesktopWindowActions = CompositionLocalKt.staticCompositionLocalOf(
      DesktopWindowChromeKt::LocalDesktopWindowActions$lambda$0
   );
   @NotNull
   private static final ProvidableCompositionLocal<WindowScope> LocalDesktopWindowScope = CompositionLocalKt.staticCompositionLocalOf(
      DesktopWindowChromeKt::LocalDesktopWindowScope$lambda$0
   );
   private static final float CAPTION_TOUCH_SIZE;
   private static final float CAPTION_HEIGHT;
   private static final float MAC_DOT_RADIUS;
   private static final float GLYPH_HALF;
   private static final float HAIRLINE;
   private static final float BAR_PRESS_CORNER;
   private static final long MAC_CLOSE = ColorKt.Color(4294926167L);
   private static final long MAC_MINIMIZE = ColorKt.Color(4294950190L);
   private static final long MAC_MAXIMIZE = ColorKt.Color(4280862784L);
   private static final long MAC_GLYPH = ColorKt.Color(3003121664L);

   @NotNull
   public static final ProvidableCompositionLocal<DesktopWindowActions> getLocalDesktopWindowActions() {
      return LocalDesktopWindowActions;
   }

   @NotNull
   public static final ProvidableCompositionLocal<WindowScope> getLocalDesktopWindowScope() {
      return LocalDesktopWindowScope;
   }

   @FunctionKeyMeta(key = 1137018953, startOffset = 2553, endOffset = 3903)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopTitleBarDragArea(
      @Nullable Modifier modifier,
      @Nullable Function0<Unit> onTap,
      @Nullable Function2<? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var5
   ) {
      $composer = $composer.startRestartGroup(1137018953);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopTitleBarDragArea)N(modifier,onTap,content)65@2835L7,66@2887L7,76@3403L39,77@3447L454:DesktopWindowChrome.kt#crriy5"
      );
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(modifier) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onTap) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(content) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 1) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var5 & 2) != 0) {
            onTap = null;
         }

         if ((var5 & 4) != 0) {
            content = ComposableSingletons$DesktopWindowChromeKt.INSTANCE.getLambda$704212412$desktopApp();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1137018953, $dirty, -1, "com.music.bitchord.desktop.DesktopTitleBarDragArea (DesktopWindowChrome.kt:64)");
         }

         CompositionLocal actions = LocalDesktopWindowScope;
         Composer pressSource = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(pressSource, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object propagateMinConstraints$iv = pressSource.consume(actions);
         ComposerKt.sourceInformationMarkerEnd(pressSource);
         WindowScope scope = (WindowScope)propagateMinConstraints$iv;
         CompositionLocal var45 = LocalDesktopWindowActions;
         Composer var48 = $composer;
         $i$f$getCurrent = 6;
         int $i$f$getCurrentx = 0;
         ComposerKt.sourceInformationMarkerStart(var48, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object $composer$iv = var48.consume(var45);
         ComposerKt.sourceInformationMarkerEnd(var48);
         DesktopWindowActions actionsx = (DesktopWindowActions)$composer$iv;
         if (!DesktopPlatform.INSTANCE.getDrawsOwnWindowFrame() || scope == null) {
            $composer.startReplaceGroup(-1475031169);
            ComposerKt.sourceInformation($composer, "68@2968L27");
            Modifier var47 = modifier;
            Composer var59 = $composer;
            int $changed$ivx = 14 & $dirty;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var59, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$ivx);
            Modifier var69 = var47;
            MeasurePolicy var70 = measurePolicy$iv;
            Composer var71 = var59;
            int var72 = 112 & $changed$ivx << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var71, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var71, 0));
            CompositionLocalMap localMap$iv$iv = var71.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var71, var69);
            Function0 var77 = ComposeUiNode.Companion.getConstructor();
            Composer var78 = var71;
            int var79 = 6 | 896 & var72 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var78, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var78.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var78.startReusableNode();
            if (var78.getInserting()) {
               var78.createNode(var77);
            } else {
               var78.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var78);
            int var82/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var70, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var83 = 14 & var79 >> 6;
            Composer $composer$ivx = var78;
            int var85/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var86 = 6 | 112 & $changed$ivx >> 6;
            Composer var87 = $composer$ivx;
            BoxScope $this$DesktopTitleBarDragArea_u24lambda_u240 = BoxScopeInstance.INSTANCE;
            int var89/* $VF was: $i$a$-Box-DesktopWindowChromeKt$DesktopTitleBarDragArea$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var87, 1738929874, "C68@2984L9:DesktopWindowChrome.kt#crriy5");
            content.invoke(var87, 14 & $dirty >> 6);
            ComposerKt.sourceInformationMarkerEnd(var87);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            var78.endNode();
            ComposerKt.sourceInformationMarkerEnd(var78);
            ComposerKt.sourceInformationMarkerEnd(var71);
            ComposerKt.sourceInformationMarkerEnd(var59);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var91 = $composer.endRestartGroup();
            if (var91 != null) {
               var91.updateScope(DesktopWindowChromeKt::DesktopTitleBarDragArea$lambda$1);
            }

            return;
         }

         $composer.startReplaceGroup(-1474975431);
         $composer.endReplaceGroup();
         ComposerKt.sourceInformationMarkerStart($composer, 1753547888, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         Composer var53 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var53.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopWindowChromeKt$DesktopTitleBarDragArea$pressSource$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var53.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource var49 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource pressSourcex = var49;
         Modifier var50 = modifier;
         Composer var61 = $composer;
         it$iv = 14 & $dirty;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var61, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$iv);
         Modifier modifier$iv$iv = var50;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var61;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopTitleBarDragArea_u24lambda_u243 = BoxScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Box-DesktopWindowChromeKt$DesktopTitleBarDragArea$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 69897528, "C78@3471L137,83@3617L9:DesktopWindowChrome.kt#crriy5");
         BoxKt.Box(
            captionPress($this$DesktopTitleBarDragArea_u24lambda_u243.matchParentSize(Modifier.Companion), pressSourcex, scope, actionsx, onTap), $composerx, 0
         );
         content.invoke($composerx, 14 & $dirty >> 6);
         if (onTap != null) {
            $composerx.startReplaceGroup(70073390);
            ComposerKt.sourceInformation($composerx, "89@3862L7,85@3668L217");
            Modifier var90 = ClipKt.clip(
               $this$DesktopTitleBarDragArea_u24lambda_u243.matchParentSize(Modifier.Companion),
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(BAR_PRESS_CORNER)
            );
            InteractionSource var10001 = pressSourcex;
            CompositionLocal this_$iv = IndicationKt.getLocalIndication();
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 0;
            int $i$f$getCurrentxx = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object var42 = $composer$ivxx.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            BoxKt.Box(IndicationKt.indication(var90, var10001, (Indication)var42), $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(70304991);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var61);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var92 = $composer.endRestartGroup();
      if (var92 != null) {
         var92.updateScope(DesktopWindowChromeKt::DesktopTitleBarDragArea$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -1742148955, startOffset = 4016, endOffset = 7065)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopWindowButtons(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(-1742148955);
      ComposerKt.sourceInformation($composer, "C(DesktopWindowButtons)N(modifier)99@4171L7,100@4238L16,101@4321L7,105@4487L2576:DesktopWindowChrome.kt#crriy5");
      int $dirty = $changed;
      if ((var3 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(modifier) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if ((var3 & 1) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1742148955, $dirty, -1, "com.music.bitchord.desktop.DesktopWindowButtons (DesktopWindowChrome.kt:97)");
         }

         if (!DesktopPlatform.INSTANCE.getDrawsOwnWindowFrame()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var98 = $composer.endRestartGroup();
            if (var98 != null) {
               var98.updateScope(DesktopWindowChromeKt::DesktopWindowButtons$lambda$0);
            }

            return;
         }

         CompositionLocal windowInfo = LocalDesktopWindowActions;
         Composer isFocused = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(isFocused, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object horizontalArrangement$iv = isFocused.consume(windowInfo);
         ComposerKt.sourceInformationMarkerEnd(isFocused);
         DesktopWindowActions var10000 = (DesktopWindowActions)horizontalArrangement$iv;
         if ((DesktopWindowActions)horizontalArrangement$iv == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var97 = $composer.endRestartGroup();
            if (var97 != null) {
               var97.updateScope(DesktopWindowChromeKt::DesktopWindowButtons$lambda$1);
            }

            return;
         }

         DesktopWindowActions actions = var10000;
         State maximized$delegate = SnapshotStateKt.collectAsState(DesktopWindowMode.INSTANCE.getMaximized(), null, $composer, 0, 1);
         CompositionLocal var53 = CompositionLocalsKt.getLocalWindowInfo();
         Composer var55 = $composer;
         $i$f$getCurrent = 0;
         int $i$f$getCurrentx = 0;
         ComposerKt.sourceInformationMarkerStart(var55, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object verticalAlignment$iv = var55.consume(var53);
         ComposerKt.sourceInformationMarkerEnd(var55);
         WindowInfo windowInfox = (WindowInfo)verticalAlignment$iv;
         boolean isFocusedx = windowInfox.isWindowFocused();
         Color inactiveFill = !isFocusedx && DesktopPlatform.INSTANCE.isMac()
            ? Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null
               )
            )
            : null;
         Modifier var93 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(modifier, CAPTION_HEIGHT);
         $i$f$getCurrent = 2;
         $i$f$getCurrentx = 0;
         Modifier var59 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var93, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getCurrent), 0.0F, 0.0F, 0.0F, 14, null
         );
         $i$f$getCurrentx = 0;
         int $i$f$getDp = 0;
         Horizontal var63 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getCurrentx));
         Vertical var65 = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$ivx = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var63, var65, $composer$iv, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
         Modifier modifier$iv$iv = var59;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$ivx << 3;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DesktopWindowButtons_u24lambda_u243 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopWindowChromeKt$DesktopWindowButtons$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -730288957, "C110@4789L653,110@4698L744,128@5551L315,128@5451L415,142@6070L987,137@5875L1182:DesktopWindowChrome.kt#crriy5"
         );
         String var94 = "Close";
         long var10001 = MAC_CLOSE;
         Function0 var10002 = actions.getClose();
         Color var10003 = inactiveFill;
         ComposerKt.sourceInformationMarkerStart($composerx, 392085494, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (it$iv == Composer.Companion.getEmpty()) {
            Color var43 = inactiveFill;
            Function0 var44 = var10002;
            long var45 = var10001;
            String var47 = "Close";
            int var48/* $VF was: $i$a$-cache-DesktopWindowChromeKt$DesktopWindowButtons$2$1 */ = 0;
            Function2 var49 = <unrepresentable>.INSTANCE;
            var94 = var47;
            var10001 = var45;
            var10002 = var44;
            var10003 = var43;
            Object value$iv = var49;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         } else {
            var10004 = it$iv;
         }

         Function2 var50 = (Function2)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         MacCaptionButton_Xl0XUpA/* $VF was: MacCaptionButton-Xl0XUpA */(var94, var10001, var10002, var10003, var50, $composerx, 24630, 0);
         String var95 = "Minimize";
         var10001 = MAC_MINIMIZE;
         var10002 = actions.getMinimize();
         var10003 = inactiveFill;
         ComposerKt.sourceInformationMarkerStart($composerx, 392109540, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            Color var76 = inactiveFill;
            Function0 var78 = var10002;
            long var80 = var10001;
            String var82 = "Minimize";
            int var85/* $VF was: $i$a$-cache-DesktopWindowChromeKt$DesktopWindowButtons$2$2 */ = 0;
            Function2 var89 = <unrepresentable>.INSTANCE;
            var95 = var82;
            var10001 = var80;
            var10002 = var78;
            var10003 = var76;
            Object value$iv = var89;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         } else {
            var10004 = it$iv;
         }

         var50 = (Function2)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         MacCaptionButton_Xl0XUpA/* $VF was: MacCaptionButton-Xl0XUpA */(var95, var10001, var10002, var10003, var50, $composerx, 24630, 0);
         String var96 = DesktopWindowButtons$lambda$2(maximized$delegate) ? "Restore" : "Maximize";
         var10001 = MAC_MAXIMIZE;
         var10002 = actions.getToggleMaximize();
         var10003 = inactiveFill;
         ComposerKt.sourceInformationMarkerStart($composerx, 392126820, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            Color var77 = inactiveFill;
            Function0 var79 = var10002;
            long var81 = var10001;
            String var83 = var96;
            int var87/* $VF was: $i$a$-cache-DesktopWindowChromeKt$DesktopWindowButtons$2$3 */ = 0;
            Function2 var90 = <unrepresentable>.INSTANCE;
            var96 = var83;
            var10001 = var81;
            var10002 = var79;
            var10003 = var77;
            Object value$iv = var90;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         } else {
            var10004 = it$iv;
         }

         var50 = (Function2)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         MacCaptionButton_Xl0XUpA/* $VF was: MacCaptionButton-Xl0XUpA */(var96, var10001, var10002, var10003, var50, $composerx, 24624, 0);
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

      ScopeUpdateScope var99 = $composer.endRestartGroup();
      if (var99 != null) {
         var99.updateScope(DesktopWindowChromeKt::DesktopWindowButtons$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 2095180147, startOffset = 7087, endOffset = 8190)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MacCaptionButton_Xl0XUpA/* $VF was: MacCaptionButton-Xl0XUpA */(
      String label,
      long fill,
      Function0<Unit> onClick,
      Color inactiveFill,
      Function2<? super DrawScope, ? super Color, Unit> glyph,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(2095180147);
      ComposerKt.sourceInformation(
         $composer,
         "C(MacCaptionButton)N(label,fill:c#ui.graphics.Color,onClick,inactiveFill:c#ui.graphics.Color,glyph)164@7306L39,165@7377L25,179@7945L30,180@8000L133,167@7490L698:DesktopWindowChrome.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(fill) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(inactiveFill) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(glyph) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var8 & 8) != 0) {
            inactiveFill = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2095180147, $dirty, -1, "com.music.bitchord.desktop.MacCaptionButton (DesktopWindowChrome.kt:163)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -871533510, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         Composer buttonColor = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = buttonColor.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopWindowChromeKt$MacCaptionButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            buttonColor.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         long buttonColorx = inactiveFill != null && !MacCaptionButton_Xl0XUpA$lambda$1(hovered$delegatex)
            ? inactiveFill.unbox_impl/* $VF was: unbox-impl */()
            : fill;
         Modifier var70 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            PointerIconKt.pointerHoverIcon$default(
               HoverableKt.hoverable$default(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, CAPTION_TOUCH_SIZE), interaction, false, 2, null
               ),
               PointerIcon.Companion.getDefault(),
               false,
               2,
               null
            ),
            interaction,
            null,
            false,
            null,
            null,
            onClick,
            28,
            null
         );
         boolean var10001 = false;
         ComposerKt.sourceInformationMarkerStart($composer, -871513071, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivx = ($dirty & 14) == 4;
         int $i$f$cachex = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10002;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var43 = false;
            Modifier var42 = var70;
            int var20/* $VF was: $i$a$-cache-DesktopWindowChromeKt$MacCaptionButton$1 */ = 0;
            Function1 var44 = DesktopWindowChromeKt::MacCaptionButton_Xl0XUpA$lambda$2$0;
            var70 = var42;
            var10001 = var43;
            Object value$iv = var44;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var48 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var70 = SemanticsModifierKt.semantics$default(var70, var10001, var48, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, -871511208, "CC(remember):DesktopWindowChrome.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = $composer.changed(buttonColorx) | $composer.changed(hovered$delegatex) | ($dirty & 57344) == 16384;
         $i$f$cachex = 0;
         it$ivx = it$iv.rememberedValue();
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var74;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var74 = (Function1)it$ivx;
         } else {
            Modifier var69 = var70;
            int var65/* $VF was: $i$a$-cache-DesktopWindowChromeKt$MacCaptionButton$2 */ = 0;
            var74 = DesktopWindowChromeKt::MacCaptionButton_Xl0XUpA$lambda$3$0;
            var70 = var69;
            Object value$iv = var74;
            it$iv.updateRememberedValue(value$iv);
            var74 = (Function1)value$iv;
         }

         Function1 var49 = var74;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var50 = DrawModifierKt.drawBehind(var70, var49);
         Alignment var53 = Alignment.Companion.getCenter();
         Composer var60 = $composer;
         it$ivx = 48;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var60, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var53, invalid$ivx);
         Modifier var68 = var50;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var60;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var68);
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
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$MacCaptionButton_Xl0XUpA_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Box-DesktopWindowChromeKt$MacCaptionButton$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1147736138, "C:DesktopWindowChrome.kt#crriy5");
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var60);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var72 = $composer.endRestartGroup();
      if (var72 != null) {
         var72.updateScope(DesktopWindowChromeKt::MacCaptionButton_Xl0XUpA$lambda$5);
      }
   }

   private static final Modifier captionPress(
      Modifier $this$captionPress,
      final MutableInteractionSource interaction,
      final WindowScope scope,
      final DesktopWindowActions actions,
      final Function0<Unit> onTap
   ) {
      Object[] var5 = new Object[]{scope, actions, onTap, interaction};
      return SuspendingPointerInputFilterKt.pointerInput(
         $this$captionPress,
         var5,
         new PointerInputEventHandler() {
            @Override
            public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
               final LongRef lastPressAt = new LongRef();
               final LongRef lastPressPosition = new LongRef();
               lastPressPosition.element = Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */();
               Object var10000 = ForEachGestureKt.awaitEachGesture(
                  $this$pointerInput,
                  (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        boolean Z$0;
                        int I$0;
                        int I$1;
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           PointerInputChange down;
                           label326: {
                              AwaitPointerEventScope $this$awaitEachGesture;
                              Object var17;
                              boolean claimed;
                              boolean double;
                              label327: {
                                 Iterator var13;
                                 Press press;
                                 boolean dragged;
                                 label269: {
                                    Object var10000x;
                                    label268: {
                                       $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                                       var17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             Continuation var10003 = this;
                                             this.L$0 = $this$awaitEachGesture;
                                             this.label = 1;
                                             var10000x = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 2, null);
                                             if (var10000x == var17) {
                                                return var17;
                                             }

                                             down = (PointerInputChange)var10000x;
                                             claimed = down.isConsumed();
                                             double = !claimed
                                                ? (
                                                   down.getUptimeMillis() - lastPressAt.element
                                                         <= $this$awaitEachGesture.getViewConfiguration().getDoubleTapTimeoutMillis()
                                                      ? Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                                            Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                                               down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(), lastPressPosition.element
                                                            )
                                                         )
                                                         <= $this$awaitEachGesture.getViewConfiguration().getTouchSlop()
                                                      : false
                                                )
                                                : false;
                                             if (double != 0) {
                                                break label326;
                                             }

                                             if (!claimed) {
                                                lastPressAt.element = down.getUptimeMillis();
                                                lastPressPosition.element = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                             }

                                             if (onTap == null) {
                                                break label327;
                                             }

                                             Press var59;
                                             if (interaction != null) {
                                                MutableInteractionSource source = interaction;
                                                int var39/* $VF was: $i$a$-let-DesktopWindowChromeKt$captionPress$1$1$press$1 */ = 0;
                                                Press var43 = new Press(down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(), null);
                                                Press it = var43;
                                                int var54/* $VF was: $i$a$-also-DesktopWindowChromeKt$captionPress$1$1$press$1$1 */ = 0;
                                                source.tryEmit(it);
                                                var59 = var43;
                                             } else {
                                                var59 = null;
                                             }

                                             press = var59;
                                             if (!claimed) {
                                                dragged = false;
                                                PointerEventPass var72 = PointerEventPass.Main;
                                                Continuation var80 = this;
                                                this.L$0 = $this$awaitEachGesture;
                                                this.L$1 = down;
                                                this.L$2 = press;
                                                this.Z$0 = claimed;
                                                this.I$0 = double;
                                                this.I$1 = dragged;
                                                this.label = 3;
                                                Object var60 = $this$awaitEachGesture.awaitPointerEvent(var72, var80);
                                                if (var60 == var17) {
                                                   return var17;
                                                }

                                                PointerEvent var31 = (PointerEvent)var60;
                                                Iterable var45 = var31.getChanges();
                                                boolean var51 = false;
                                                var13 = var45.iterator();
                                                break label269;
                                             }
                                             break;
                                          case 1:
                                             ResultKt.throwOnFailure($result);
                                             down = (PointerInputChange)$result;
                                             claimed = down.isConsumed();
                                             double = (boolean)(!claimed
                                                ? (
                                                   down.getUptimeMillis() - lastPressAt.element
                                                         <= $this$awaitEachGesture.getViewConfiguration().getDoubleTapTimeoutMillis()
                                                      ? (
                                                         Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                                                  Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                                                     down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(), lastPressPosition.element
                                                                  )
                                                               )
                                                               <= $this$awaitEachGesture.getViewConfiguration().getTouchSlop()
                                                            ? 1
                                                            : 0
                                                      )
                                                      : 0
                                                )
                                                : 0);
                                             if (double != 0) {
                                                break label326;
                                             }

                                             if (!claimed) {
                                                lastPressAt.element = down.getUptimeMillis();
                                                lastPressPosition.element = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                             }

                                             if (onTap == null) {
                                                break label327;
                                             }

                                             Press var56;
                                             if (interaction != null) {
                                                MutableInteractionSource change = interaction;
                                                boolean var10 = false;
                                                Press var41 = new Press(down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(), null);
                                                Press var47 = var41;
                                                boolean var53 = false;
                                                change.tryEmit(var47);
                                                var56 = var41;
                                             } else {
                                                var56 = null;
                                             }

                                             press = var56;
                                             if (!claimed) {
                                                dragged = (boolean)0;
                                                PointerEventPass var10001 = PointerEventPass.Main;
                                                Continuation var10002 = this;
                                                this.L$0 = $this$awaitEachGesture;
                                                this.L$1 = down;
                                                this.L$2 = press;
                                                this.Z$0 = claimed;
                                                this.I$0 = double;
                                                this.I$1 = dragged;
                                                this.label = 3;
                                                Object var57 = $this$awaitEachGesture.awaitPointerEvent(var10001, var10002);
                                                if (var57 == var17) {
                                                   return var17;
                                                }

                                                PointerEvent var29 = (PointerEvent)var57;
                                                Iterable var42 = var29.getChanges();
                                                boolean var48 = false;
                                                var13 = var42.iterator();
                                                break label269;
                                             }
                                             break;
                                          case 2:
                                             double = (boolean)this.I$0;
                                             claimed = this.Z$0;
                                             press = (Press)this.L$2;
                                             down = (PointerInputChange)this.L$1;
                                             ResultKt.throwOnFailure($result);
                                             var10000x = $result;
                                             break label268;
                                          case 3:
                                             dragged = (boolean)this.I$1;
                                             double = (boolean)this.I$0;
                                             claimed = this.Z$0;
                                             press = (Press)this.L$2;
                                             down = (PointerInputChange)this.L$1;
                                             ResultKt.throwOnFailure($result);
                                             PointerEvent var28 = (PointerEvent)$result;
                                             Iterable $this$firstOrNull$iv = var28.getChanges();
                                             boolean $i$f$firstOrNull = false;
                                             var13 = $this$firstOrNull$iv.iterator();
                                             break label269;
                                          case 4:
                                             double = (boolean)this.I$0;
                                             claimed = this.Z$0;
                                             Point pointerAtStart = (Point)this.L$4;
                                             Point windowAtStart = (Point)this.L$3;
                                             Window window = (Window)this.L$2;
                                             down = (PointerInputChange)this.L$1;
                                             ResultKt.throwOnFailure($result);
                                             return Unit.INSTANCE;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       PointerEventPass var68 = PointerEventPass.Main;
                                       Continuation var76 = this;
                                       this.L$0 = $this$awaitEachGesture;
                                       this.L$1 = down;
                                       this.L$2 = press;
                                       this.Z$0 = claimed;
                                       this.I$0 = double;
                                       this.label = 2;
                                       var10000x = $this$awaitEachGesture.awaitPointerEvent(var68, var76);
                                       if (var10000x == var17) {
                                          return var17;
                                       }
                                    }

                                    label262:
                                    while (true) {
                                       PointerEvent event = (PointerEvent)var10000x;
                                       var $this$none$iv = event.getChanges();
                                       int $i$f$none = 0;
                                       if ($this$none$iv instanceof Collection) {
                                          if (((Collection)$this$none$iv).isEmpty()) {
                                             if (true) {
                                                if (press != null) {
                                                   interaction.tryEmit(new Release(press));
                                                }

                                                return Unit.INSTANCE;
                                             }

                                             PointerEventPass var69 = PointerEventPass.Main;
                                             Continuation var77 = this;
                                             this.L$0 = $this$awaitEachGesture;
                                             this.L$1 = down;
                                             this.L$2 = press;
                                             this.Z$0 = claimed;
                                             this.I$0 = double;
                                             this.label = 2;
                                             var10000x = $this$awaitEachGesture.awaitPointerEvent(var69, var77);
                                             if (var10000x == var17) {
                                                return var17;
                                             }
                                             continue;
                                          }

                                          Iterator var40 = $this$none$iv.iterator();
                                       }

                                       for (Object element$iv : $this$none$iv) {
                                          PointerInputChange it = (PointerInputChange)element$iv;
                                          int var55/* $VF was: $i$a$-none-DesktopWindowChromeKt$captionPress$1$1$1 */ = 0;
                                          if (PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                                it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                             )
                                             ? it.getPressed()
                                             : false) {
                                             if (false) {
                                                if (press != null) {
                                                   interaction.tryEmit(new Release(press));
                                                }

                                                return Unit.INSTANCE;
                                             }

                                             PointerEventPass var70 = PointerEventPass.Main;
                                             Continuation var78 = this;
                                             this.L$0 = $this$awaitEachGesture;
                                             this.L$1 = down;
                                             this.L$2 = press;
                                             this.Z$0 = claimed;
                                             this.I$0 = double;
                                             this.label = 2;
                                             var10000x = $this$awaitEachGesture.awaitPointerEvent(var70, var78);
                                             if (var10000x == var17) {
                                                return var17;
                                             }
                                             continue label262;
                                          }
                                       }

                                       if (true) {
                                          if (press != null) {
                                             interaction.tryEmit(new Release(press));
                                          }

                                          return Unit.INSTANCE;
                                       }

                                       PointerEventPass var71 = PointerEventPass.Main;
                                       Continuation var79 = this;
                                       this.L$0 = $this$awaitEachGesture;
                                       this.L$1 = down;
                                       this.L$2 = press;
                                       this.Z$0 = claimed;
                                       this.I$0 = double;
                                       this.label = 2;
                                       var10000x = $this$awaitEachGesture.awaitPointerEvent(var71, var79);
                                       if (var10000x == var17) {
                                          return var17;
                                       }
                                    }
                                 }

                                 label222:
                                 while (true) {
                                    while (true) {
                                       if (var13.hasNext()) {
                                          Object element$iv = var13.next();
                                          PointerInputChange it = (PointerInputChange)element$iv;
                                          int var16/* $VF was: $i$a$-firstOrNull-DesktopWindowChromeKt$captionPress$1$1$change$1 */ = 0;
                                          if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                             it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                          )) {
                                             continue;
                                          }

                                          PointerInputChange var62 = (PointerInputChange)element$iv;
                                          if ((PointerInputChange)element$iv == null) {
                                             break label222;
                                          }

                                          PointerInputChange var38 = var62;
                                          if (!var38.getPressed()) {
                                             break label222;
                                          }

                                          if (Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                                Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                                   var38.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(),
                                                   down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                                )
                                             )
                                             > $this$awaitEachGesture.getViewConfiguration().getTouchSlop()) {
                                             dragged = (boolean)1;
                                             var38.consume();
                                             break label222;
                                          }
                                          break;
                                       }

                                       PointerInputChange var61 = (PointerInputChange)null;
                                       if ((PointerInputChange)null == null) {
                                          break label222;
                                       }

                                       PointerInputChange change = var61;
                                       if (!change.getPressed()) {
                                          break label222;
                                       }

                                       if (Offset.getDistance_impl/* $VF was: getDistance-impl */(
                                             Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
                                                change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */(),
                                                down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                             )
                                          )
                                          > $this$awaitEachGesture.getViewConfiguration().getTouchSlop()) {
                                          dragged = (boolean)1;
                                          change.consume();
                                          break label222;
                                       }
                                       break;
                                    }

                                    PointerEventPass var73 = PointerEventPass.Main;
                                    Continuation var81 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = press;
                                    this.Z$0 = claimed;
                                    this.I$0 = double;
                                    this.I$1 = dragged;
                                    this.label = 3;
                                    Object var63 = $this$awaitEachGesture.awaitPointerEvent(var73, var81);
                                    if (var63 == var17) {
                                       return var17;
                                    }

                                    PointerEvent event = (PointerEvent)var63;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    int $i$f$firstOrNull = 0;
                                    var13 = $this$firstOrNull$iv.iterator();
                                 }

                                 if (dragged == 0) {
                                    if (press != null) {
                                       interaction.tryEmit(new Release(press));
                                    }

                                    onTap.invoke();
                                    return Unit.INSTANCE;
                                 }

                                 if (press != null) {
                                    interaction.tryEmit(new Cancel(press));
                                 }

                                 if (DesktopWindowsFrame.INSTANCE.startDrag()) {
                                    return Unit.INSTANCE;
                                 }

                                 if (DesktopPlatform.INSTANCE.isMac() && DesktopMacFrame.INSTANCE.startDrag()) {
                                    return Unit.INSTANCE;
                                 }

                                 Window window = scope.getWindow();
                                 Point windowAtStart = window.getLocation();
                                 PointerInfo var64 = MouseInfo.getPointerInfo();
                                 if (var64 == null) {
                                    return Unit.INSTANCE;
                                 }

                                 Point var65 = var64.getLocation();
                                 if (var65 == null) {
                                    return Unit.INSTANCE;
                                 }

                                 Point pointerAtStart = var65;
                                 long var74 = down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */();
                                 Function1 var82 = <unrepresentable>::invokeSuspend$lambda$3;
                                 Continuation var84 = this;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable($this$awaitEachGesture);
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                 this.L$2 = SpillingKt.nullOutSpilledVariable(window);
                                 this.L$3 = SpillingKt.nullOutSpilledVariable(windowAtStart);
                                 this.L$4 = SpillingKt.nullOutSpilledVariable(pointerAtStart);
                                 this.Z$0 = claimed;
                                 this.I$0 = double;
                                 this.label = 4;
                                 if (DragGestureDetectorKt.drag_jO51t88/* $VF was: drag-jO51t88 */($this$awaitEachGesture, var74, var82, var84) == var17) {
                                    return var17;
                                 }

                                 return Unit.INSTANCE;
                              }

                              if (DesktopWindowsFrame.INSTANCE.startDrag()) {
                                 return Unit.INSTANCE;
                              }

                              if (DesktopPlatform.INSTANCE.isMac() && DesktopMacFrame.INSTANCE.startDrag()) {
                                 return Unit.INSTANCE;
                              }

                              Window var23 = scope.getWindow();
                              Point var27 = var23.getLocation();
                              PointerInfo var66 = MouseInfo.getPointerInfo();
                              if (var66 == null) {
                                 return Unit.INSTANCE;
                              }

                              Point var67 = var66.getLocation();
                              if (var67 == null) {
                                 return Unit.INSTANCE;
                              }

                              Point var34 = var67;
                              long var75 = down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */();
                              Function1 var83 = <unrepresentable>::invokeSuspend$lambda$3;
                              Continuation var85 = this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable($this$awaitEachGesture);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                              this.L$2 = SpillingKt.nullOutSpilledVariable(var23);
                              this.L$3 = SpillingKt.nullOutSpilledVariable(var27);
                              this.L$4 = SpillingKt.nullOutSpilledVariable(var34);
                              this.Z$0 = claimed;
                              this.I$0 = double;
                              this.label = 4;
                              if (DragGestureDetectorKt.drag_jO51t88/* $VF was: drag-jO51t88 */($this$awaitEachGesture, var75, var83, var85) == var17) {
                                 return var17;
                              }

                              return Unit.INSTANCE;
                           }

                           lastPressAt.element = 0L;
                           down.consume();
                           if (actions != null) {
                              actions.getToggleMaximize().invoke();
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

                        private static final Unit invokeSuspend$lambda$3(Window $window, Point $windowAtStart, Point $pointerAtStart, PointerInputChange it) {
                           PointerInfo var10000x = MouseInfo.getPointerInfo();
                           if (var10000x != null) {
                              Point var5x = var10000x.getLocation();
                              if (var5x != null) {
                                 Point pointer = var5x;
                                 $window.setLocation($windowAtStart.x + pointer.x - $pointerAtStart.x, $windowAtStart.y + pointer.y - $pointerAtStart.y);
                                 return Unit.INSTANCE;
                              }
                           }

                           return Unit.INSTANCE;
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

   private static final DesktopWindowActions LocalDesktopWindowActions$lambda$0() {
      return null;
   }

   private static final WindowScope LocalDesktopWindowScope$lambda$0() {
      return null;
   }

   private static final Unit DesktopTitleBarDragArea$lambda$1(
      Modifier $modifier, Function0 $onTap, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopTitleBarDragArea($modifier, $onTap, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTitleBarDragArea$lambda$4(
      Modifier $modifier, Function0 $onTap, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopTitleBarDragArea($modifier, $onTap, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWindowButtons$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopWindowButtons($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWindowButtons$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopWindowButtons($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopWindowButtons$lambda$2(State<Boolean> $maximized$delegate) {
      State $this$getValue$iv = $maximized$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopWindowButtons$lambda$4(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopWindowButtons($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MacCaptionButton_Xl0XUpA$lambda$2$0(String $label, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $label);
      return Unit.INSTANCE;
   }

   private static final Unit MacCaptionButton_Xl0XUpA$lambda$3$0(long $buttonColor, Function2 $glyph, State $hovered$delegate, DrawScope $this$drawBehind) {
      Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$drawBehind, $buttonColor, $this$drawBehind.toPx_0680j_4/* $VF was: toPx-0680j_4 */(MAC_DOT_RADIUS), 0L, 0.0F, null, null, 0, 124, null
      );
      if (MacCaptionButton_Xl0XUpA$lambda$1($hovered$delegate)) {
         $glyph.invoke($this$drawBehind, Color.box_impl/* $VF was: box-impl */(MAC_GLYPH));
      }

      return Unit.INSTANCE;
   }

   private static final boolean MacCaptionButton_Xl0XUpA$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit MacCaptionButton_Xl0XUpA$lambda$5(
      String $label, long $fill, Function0 $onClick, Color $inactiveFill, Function2 $glyph, int $$changed, int $$default, Composer $composer, int $force
   ) {
      MacCaptionButton_Xl0XUpA/* $VF was: MacCaptionButton-Xl0XUpA */(
         $label, $fill, $onClick, $inactiveFill, $glyph, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 22;
      int $i$f$getDp = 0;
      CAPTION_TOUCH_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      CAPTION_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 6;
      $i$f$getDp = 0;
      MAC_DOT_RADIUS = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      double $this$dp$ivx = 2.5;
      int $i$f$getDpx = 0;
      GLYPH_HALF = Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx);
      double $this$dp$ivxx = 0.75;
      $i$f$getDpx = 0;
      HAIRLINE = Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxx);
      $this$dp$iv = 8;
      $i$f$getDp = 0;
      BAR_PRESS_CORNER = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
