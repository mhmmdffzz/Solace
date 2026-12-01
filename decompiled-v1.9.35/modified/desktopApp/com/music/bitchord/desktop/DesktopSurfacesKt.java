package com.music.bitchord.desktop;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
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
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0004\u001aK\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0002\u0010\u0016\u001a\u0014\u0010\u001b\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u0014\u0010\u001e\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u0017\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010 \u001a7\u0010,\u001a\u00020\n2\b\b\u0002\u0010-\u001a\u00020&2\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0004\b.\u0010/\u001a/\u00100\u001a\u00020\u0010*\u00020\u00132\u0006\u00101\u001a\u00020&2\b\b\u0002\u00102\u001a\u00020&2\b\b\u0002\u00103\u001a\u00020\fH\u0001¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020&H\u0001¢\u0006\u0004\b8\u00109\u001a)\u0010:\u001a\u00020\u0010*\u00020\u00102\b\b\u0002\u0010;\u001a\u00020\f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0001¢\u0006\u0002\u0010=\u001aU\u0010>\u001a\u00020\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010-\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020\f2\b\b\u0002\u0010B\u001a\u00020\f2\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0002\u0010C\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\u0017\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0018\u0010\u0003\"\u0016\u0010\u0019\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001a\u0010\u0003\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\"X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$\"\u0016\u0010%\u001a\u00020&X\u0080\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(\"\u0016\u0010*\u001a\u00020&X\u0080\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b+\u0010(¨\u0006D",
   d2 = {
         "DesktopCardFill",
         "Landroidx/compose/ui/graphics/Color;",
         "getDesktopCardFill",
         "()J",
         "J",
         "DesktopCardInsetFill",
         "getDesktopCardInsetFill",
         "DesktopCardEdge",
         "getDesktopCardEdge",
         "DesktopDropdownMenu",
         "",
         "expanded",
         "",
         "onDismissRequest",
         "Lkotlin/Function0;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "content",
         "Lkotlin/Function1;",
         "Landroidx/compose/foundation/layout/ColumnScope;",
         "Landroidx/compose/runtime/Composable;",
         "Lkotlin/ExtensionFunctionType;",
         "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "DesktopRowHover",
         "getDesktopRowHover",
         "DesktopScrim",
         "getDesktopScrim",
         "desktopCard",
         "shape",
         "Landroidx/compose/ui/graphics/Shape;",
         "desktopCardInset",
         "DesktopCardRule",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "LocalDesktopPanelIsPage",
         "Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "getLocalDesktopPanelIsPage",
         "()Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "DesktopSettingsPageGutter",
         "Landroidx/compose/ui/unit/Dp;",
         "getDesktopSettingsPageGutter",
         "()F",
         "F",
         "DesktopSettingsPageWidth",
         "getDesktopSettingsPageWidth",
         "DesktopSettingsPageFrame",
         "maxWidth",
         "DesktopSettingsPageFrame--orJrPs",
         "(FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "desktopPanelBody",
         "cardMax",
         "cardMin",
         "fill",
         "desktopPanelBody-djqs-MU",
         "(Landroidx/compose/foundation/layout/ColumnScope;FFZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;",
         "panelInset",
         "card",
         "panelInset-8Feqmps",
         "(FLandroidx/compose/runtime/Composer;I)F",
         "desktopRowClickable",
         "enabled",
         "onClick",
         "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;",
         "DesktopDialogPanel",
         "onDismiss",
         "",
         "popup",
         "frosted",
         "(Lkotlin/jvm/functions/Function0;IZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopSurfaces.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSurfaces.kt\ncom/music/bitchord/desktop/DesktopSurfacesKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,243:1\n122#2:244\n127#2:245\n127#2:246\n127#2:248\n122#2:320\n122#2:323\n122#2:332\n122#2:388\n122#2:389\n122#2:440\n122#2:484\n127#2:485\n122#2:486\n122#2:487\n75#3:247\n75#3:321\n75#3:322\n75#3:330\n75#3:331\n70#4:249\n68#4,8:250\n77#4:319\n70#4:333\n68#4,8:334\n70#4:396\n67#4,9:397\n77#4:479\n77#4:483\n81#5,6:258\n88#5,6:273\n81#5,6:290\n88#5,6:305\n96#5:314\n96#5:318\n81#5,6:342\n88#5,6:357\n81#5,6:406\n88#5,6:421\n81#5,6:450\n88#5,6:465\n96#5:474\n96#5:478\n96#5:482\n391#6,9:264\n400#6:279\n391#6,9:296\n400#6,3:311\n401#6,2:316\n391#6,9:348\n400#6:363\n391#6,9:412\n400#6:427\n391#6,9:456\n400#6,3:471\n401#6,2:476\n401#6,2:480\n87#7:280\n84#7,9:281\n94#7:315\n87#7:441\n85#7,8:442\n94#7:475\n1128#8,6:324\n1128#8,6:364\n1128#8,6:370\n1128#8,6:376\n1128#8,6:382\n1128#8,6:390\n1128#8,6:428\n1128#8,6:434\n*S KotlinDebug\n*F\n+ 1 DesktopSurfaces.kt\ncom/music/bitchord/desktop/DesktopSurfacesKt\n*L\n64#1:244\n86#1:245\n90#1:246\n96#1:248\n141#1:320\n154#1:323\n186#1:332\n207#1:388\n211#1:389\n232#1:440\n70#1:484\n72#1:485\n106#1:486\n112#1:487\n95#1:247\n143#1:321\n154#1:322\n163#1:330\n184#1:331\n120#1:249\n120#1:250,8\n120#1:319\n191#1:333\n191#1:334,8\n209#1:396\n209#1:397,9\n209#1:479\n191#1:483\n120#1:258,6\n120#1:273,6\n121#1:290,6\n121#1:305,6\n121#1:314\n120#1:318\n191#1:342,6\n191#1:357,6\n209#1:406,6\n209#1:421,6\n231#1:450,6\n231#1:465,6\n231#1:474\n209#1:478\n191#1:482\n120#1:264,9\n120#1:279\n121#1:296,9\n121#1:311,3\n120#1:316,2\n191#1:348,9\n191#1:363\n209#1:412,9\n209#1:427\n231#1:456,9\n231#1:471,3\n209#1:476,2\n191#1:480,2\n121#1:280\n121#1:281,9\n121#1:315\n231#1:441\n231#1:442,8\n231#1:475\n162#1:324,6\n194#1:364,6\n195#1:370,6\n199#1:376,6\n202#1:382,6\n213#1:390,6\n226#1:428,6\n228#1:434,6\n*E\n"
)
public final class DesktopSurfacesKt {
   private static final long DesktopCardFill = ColorKt.Color(4196014621L);
   private static final long DesktopCardInsetFill = ColorKt.Color(352321535);
   private static final long DesktopCardEdge = ColorKt.Color(536870911);
   private static final long DesktopRowHover = ColorKt.Color(452984831);
   private static final long DesktopScrim = ColorKt.Color(2348810240L);
   @NotNull
   private static final ProvidableCompositionLocal<Boolean> LocalDesktopPanelIsPage = CompositionLocalKt.staticCompositionLocalOf(
      DesktopSurfacesKt::LocalDesktopPanelIsPage$lambda$0
   );
   private static final float DesktopSettingsPageGutter;
   private static final float DesktopSettingsPageWidth;

   public static final long getDesktopCardFill() {
      return DesktopCardFill;
   }

   public static final long getDesktopCardInsetFill() {
      return DesktopCardInsetFill;
   }

   public static final long getDesktopCardEdge() {
      return DesktopCardEdge;
   }

   @FunctionKeyMeta(key = -2021259322, startOffset = 2366, endOffset = 3042)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopDropdownMenu(
      boolean expanded,
      @NotNull Function0<Unit> onDismissRequest,
      @Nullable Modifier modifier,
      @NotNull Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(-2021259322);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopDropdownMenu)N(expanded,onDismissRequest,modifier,content)62@2612L10,64@2702L338,61@2540L500:DesktopSurfaces.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(expanded) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onDismissRequest) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(content) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2021259322, $dirty, -1, "com.music.bitchord.desktop.DesktopDropdownMenu (DesktopSurfaces.kt:60)");
         }

         ProvidedValue[] var8 = new ProvidedValue[]{
            TextKt.getLocalTextStyle().provides(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium()), null
         };
         ProvidableCompositionLocal var10002 = InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize();
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         var8[1] = var10002.provides(Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)));
         CompositionLocalKt.CompositionLocalProvider(
            var8,
            ComposableLambdaKt.rememberComposableLambda(2000448262, true, DesktopSurfacesKt::DesktopDropdownMenu$lambda$0, $composer, 54),
            $composer,
            48 | ProvidedValue.$stable
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopSurfacesKt::DesktopDropdownMenu$lambda$1);
      }
   }

   public static final long getDesktopRowHover() {
      return DesktopRowHover;
   }

   public static final long getDesktopScrim() {
      return DesktopScrim;
   }

   @NotNull
   public static final Modifier desktopCard(@NotNull Modifier $this$desktopCard, @NotNull Shape shape) {
      Intrinsics.checkNotNullParameter($this$desktopCard, "<this>");
      Intrinsics.checkNotNullParameter(shape, "shape");
      Modifier var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
         ClipKt.clip($this$desktopCard, shape), DesktopCardFill, null, 2, null
      );
      double $this$dp$iv = 0.5;
      int $i$f$getDp = 0;
      return BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
         var10000, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$iv), DesktopCardEdge, shape
      );
   }

   @NotNull
   public static final Modifier desktopCardInset(@NotNull Modifier $this$desktopCardInset, @NotNull Shape shape) {
      Intrinsics.checkNotNullParameter($this$desktopCardInset, "<this>");
      Intrinsics.checkNotNullParameter(shape, "shape");
      Modifier var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
         ClipKt.clip($this$desktopCardInset, shape), DesktopCardInsetFill, null, 2, null
      );
      double $this$dp$iv = 0.5;
      int $i$f$getDp = 0;
      return BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
         var10000, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$iv), DesktopCardEdge, shape
      );
   }

   @FunctionKeyMeta(key = 125244690, startOffset = 3728, endOffset = 3907)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopCardRule(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(125244690);
      ComposerKt.sourceInformation($composer, "C(DesktopCardRule)N(modifier)94@3813L7,95@3833L72:DesktopSurfaces.kt#crriy5");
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
            ComposerKt.traceEventStart(125244690, $dirty, -1, "com.music.bitchord.desktop.DesktopCardRule (DesktopSurfaces.kt:93)");
         }

         CompositionLocal $this$dp$iv = LocalDesktopPanelIsPage;
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var9 = $composer$iv.consume($this$dp$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if ((Boolean)var9) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopSurfacesKt::DesktopCardRule$lambda$0);
            }

            return;
         }

         double $this$dp$ivx = 0.5;
         $changed$iv = 0;
         DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
            modifier, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx), DesktopCardEdge, $composer, 432 | 14 & $dirty, 0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var13 = $composer.endRestartGroup();
      if (var13 != null) {
         var13.updateScope(DesktopSurfacesKt::DesktopCardRule$lambda$1);
      }
   }

   @NotNull
   public static final ProvidableCompositionLocal<Boolean> getLocalDesktopPanelIsPage() {
      return LocalDesktopPanelIsPage;
   }

   public static final float getDesktopSettingsPageGutter() {
      return DesktopSettingsPageGutter;
   }

   public static final float getDesktopSettingsPageWidth() {
      return DesktopSettingsPageWidth;
   }

   @FunctionKeyMeta(key = 462964660, startOffset = 4676, endOffset = 5135)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopSettingsPageFrame__orJrPs/* $VF was: DesktopSettingsPageFrame--orJrPs */(
      float maxWidth,
      @NotNull Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var4
   ) {
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(462964660);
      ComposerKt.sourceInformation($composer, "C(DesktopSettingsPageFrame)N(maxWidth:c#ui.unit.Dp,content)119@4808L325:DesktopSurfaces.kt#crriy5");
      int $dirty = $changed;
      if ((var4 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(maxWidth) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(content) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 1) != 0) {
            maxWidth = DesktopSettingsPageWidth;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(462964660, $dirty, -1, "com.music.bitchord.desktop.DesktopSettingsPageFrame (DesktopSurfaces.kt:118)");
         }

         Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Alignment contentAlignment$iv = Alignment.Companion.getTopCenter();
         Composer $composer$iv = $composer;
         int $changed$iv = 54;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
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
         BoxScope $this$DesktopSettingsPageFrame__orJrPs_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-DesktopSurfacesKt$DesktopSettingsPageFrame$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1511032184, "C120@4886L241:DesktopSurfaces.kt#crriy5");
         Modifier modifier$ivx = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxHeight$default(
               SizeKt.fillMaxWidth$default(
                  SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(Modifier.Companion, 0.0F, maxWidth, 1, null), 0.0F, 1, null
               ),
               0.0F,
               1,
               null
            ),
            DesktopSettingsPageGutter,
            0.0F,
            2,
            null
         );
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 7168 & $dirty << 6;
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
         content.invoke(ColumnScopeInstance.INSTANCE, $composer$ivxxx, 6 | 112 & $changed$ivxx >> 6);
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopSurfacesKt::DesktopSettingsPageFrame__orJrPs$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 148446946, startOffset = 5490, endOffset = 5744)
   @Composable
   @NotNull
   public static final Modifier desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
      @NotNull ColumnScope $this$desktopPanelBody_u2ddjqs_u2dMU,
      float cardMax,
      float cardMin,
      boolean fill,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter($this$desktopPanelBody_u2ddjqs_u2dMU, "$this$desktopPanelBody");
      ComposerKt.sourceInformationMarkerStart(
         $composer, 148446946, "C(desktopPanelBody)N(cardMax:c#ui.unit.Dp,cardMin:c#ui.unit.Dp,fill)142@5634L7:DesktopSurfaces.kt#crriy5"
      );
      if ((var6 & 2) != 0) {
         int $this$dp$iv = 0;
         int $i$f$getDp = 0;
         cardMin = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      }

      if ((var6 & 4) != 0) {
         fill = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(148446946, $changed, -1, "com.music.bitchord.desktop.desktopPanelBody (DesktopSurfaces.kt:142)");
      }

      CompositionLocal var14 = LocalDesktopPanelIsPage;
      Composer $composer$iv = $composer;
      int $changed$iv = 6;
      int $i$f$getCurrent = 0;
      ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      Object var12 = $composer$iv.consume(var14);
      ComposerKt.sourceInformationMarkerEnd($composer$iv);
      Modifier var13 = (Boolean)var12
         ? $this$desktopPanelBody_u2ddjqs_u2dMU.weight(Modifier.Companion, 1.0F, fill)
         : SizeKt.heightIn_VpY3zN4/* $VF was: heightIn-VpY3zN4 */(Modifier.Companion, cardMin, cardMax);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var13;
   }

   @FunctionKeyMeta(key = 364215954, startOffset = 5916, endOffset = 5998)
   @Composable
   public static final float panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(float card, @Nullable Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, 364215954, "C(panelInset)N(card:c#ui.unit.Dp)153@5975L7:DesktopSurfaces.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(364215954, $changed, -1, "com.music.bitchord.desktop.panelInset (DesktopSurfaces.kt:153)");
      }

      CompositionLocal $this$dp$iv = LocalDesktopPanelIsPage;
      Composer $i$f$getDp = $composer;
      int $changed$iv = 6;
      int $i$f$getCurrent = 0;
      ComposerKt.sourceInformationMarkerStart($i$f$getDp, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      Object var8 = $i$f$getDp.consume($this$dp$iv);
      ComposerKt.sourceInformationMarkerEnd($i$f$getDp);
      float var10000;
      if ((Boolean)var8) {
         int $this$dp$ivx = 0;
         int $i$f$getDpx = 0;
         var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
      } else {
         var10000 = card;
      }

      float var3 = var10000;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   @FunctionKeyMeta(key = 594925857, startOffset = 6177, endOffset = 6564)
   @Composable
   @NotNull
   public static final Modifier desktopRowClickable(
      @NotNull Modifier $this$desktopRowClickable, boolean enabled, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter($this$desktopRowClickable, "<this>");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      ComposerKt.sourceInformationMarkerStart($composer, 594925857, "C(desktopRowClickable)N(enabled,onClick)161@6290L39,162@6369L7:DesktopSurfaces.kt#crriy5");
      if ((var5 & 1) != 0) {
         enabled = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(594925857, $changed, -1, "com.music.bitchord.desktop.desktopRowClickable (DesktopSurfaces.kt:160)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 493101864, "CC(remember):DesktopSurfaces.kt#9igjgp");
      Composer this_$iv = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = this_$iv.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var13/* $VF was: $i$a$-cache-DesktopSurfacesKt$desktopRowClickable$interaction$1 */ = 0;
         Object value$iv = InteractionSourceKt.MutableInteractionSource();
         this_$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      MutableInteractionSource var7 = (MutableInteractionSource)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableInteractionSource interaction = var7;
      CompositionLocal var15 = LocalDesktopPanelIsPage;
      Composer var16 = $composer;
      $i$f$cache = 6;
      it$iv = 0;
      ComposerKt.sourceInformationMarkerStart(var16, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      Object var19 = var16.consume(var15);
      ComposerKt.sourceInformationMarkerEnd(var16);
      Modifier var14 = (Boolean)var19
         ? ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            $this$desktopRowClickable, interaction, null, enabled, null, null, onClick, 24, null
         )
         : ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            $this$desktopRowClickable, enabled, null, null, null, onClick, 14, null
         );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var14;
   }

   @FunctionKeyMeta(key = 2032295078, startOffset = 6894, endOffset = 9455)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopDialogPanel(
      @NotNull Function0<Unit> onDismiss,
      int maxWidth,
      boolean popup,
      boolean frosted,
      @NotNull Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(2032295078);
      ComposerKt.sourceInformation($composer, "C(DesktopDialogPanel)N(onDismiss,maxWidth,popup,frosted,content)190@7297L2156:DesktopSurfaces.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(maxWidth) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(popup) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(frosted) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            popup = false;
         }

         if ((var7 & 8) != 0) {
            frosted = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2032295078, $dirty, -1, "com.music.bitchord.desktop.DesktopDialogPanel (DesktopSurfaces.kt:182)");
         }

         boolean var10000;
         if (!popup) {
            $composer.startReplaceGroup(-1174542579);
            ComposerKt.sourceInformation($composer, "183@7117L7");
            CompositionLocal contentAlignment$iv = LocalDesktopPanelIsPage;
            Composer propagateMinConstraints$iv = $composer;
            int $changed$iv = 6;
            int $i$f$getCurrent = 0;
            ComposerKt.sourceInformationMarkerStart(propagateMinConstraints$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object $i$f$Box = propagateMinConstraints$iv.consume(contentAlignment$iv);
            ComposerKt.sourceInformationMarkerEnd(propagateMinConstraints$iv);
            boolean modifier$iv = (Boolean)$i$f$Box;
            $composer.endReplaceGroup();
            var10000 = modifier$iv;
         } else {
            $composer.startReplaceGroup(-2051080344);
            $composer.endReplaceGroup();
            var10000 = false;
         }

         if (var10000) {
            $composer.startReplaceGroup(-2051067722);
            ComposerKt.sourceInformation($composer, "184@7136L135");
            int $this$dp$iv = maxWidth;
            int $i$f$getDp = 0;
            DesktopSettingsPageFrame__orJrPs/* $VF was: DesktopSettingsPageFrame--orJrPs */(
               ComparisonsKt.maxOf(
                     Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                     Dp.box_impl/* $VF was: box-impl */(DesktopSettingsPageWidth)
                  )
                  .unbox_impl/* $VF was: unbox-impl */(),
               content,
               $composer,
               112 & $dirty >> 9,
               0
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var191 = $composer.endRestartGroup();
            if (var191 != null) {
               var191.updateScope(DesktopSurfacesKt::DesktopDialogPanel$lambda$0);
            }

            return;
         }

         $composer.startReplaceGroup(-2050908196);
         $composer.endReplaceGroup();
         Modifier var105 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Alignment var107 = Alignment.Companion.getCenter();
         Composer var110 = $composer;
         int $changed$iv = 54;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var110, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var107, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var105;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var110;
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
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopDialogPanel_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-DesktopSurfacesKt$DesktopDialogPanel$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            1227367333,
            "C193@7573L27,194@7631L35,194@7609L57,198@7763L23,201@7961L39,195@7675L435,212@8345L127,208@8212L1235:DesktopSurfaces.kt#crriy5"
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -514598309, "CC(remember):DesktopSurfaces.kt#9igjgp");
         Composer grow = $composerx;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = grow.rememberedValue();
         int var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var181;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var42/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$enter$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            grow.updateRememberedValue(value$iv);
            var181 = value$iv;
         } else {
            var181 = it$iv;
         }

         Animatable shape = (Animatable)var181;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         final Animatable enter = shape;
         Animatable var182 = enter;
         ComposerKt.sourceInformationMarkerStart($composerx, -514596445, "CC(remember):DesktopSurfaces.kt#9igjgp");
         grow = $composerx;
         invalid$iv = $composerx.changedInstance(enter);
         $i$f$cache = 0;
         it$iv = grow.rememberedValue();
         var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var193;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var193 = (Function2)it$iv;
         } else {
            Animatable var45 = enter;
            int var143/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$1 */ = 0;
            var193 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Animatable var10000x = enter;
                        Float var10001 = Boxing.boxFloat(1.0F);
                        AnimationSpec var10002 = AnimationSpecKt.tween$default(180, 0, null, 6, null);
                        Continuation var10005 = this;
                        this.label = 1;
                        if (Animatable.animateTo$default(var10000x, var10001, var10002, null, null, var10005, 12, null) == var2) {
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
            });
            var182 = var45;
            Object value$iv = var193;
            grow.updateRememberedValue(value$iv);
            var193 = (Function2)value$iv;
         }

         Function2 var149 = var193;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         EffectsKt.LaunchedEffect(var182, var149, $composerx, Animatable.$stable);
         Modifier var183 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerx, -514592233, "CC(remember):DesktopSurfaces.kt#9igjgp");
         grow = $composerx;
         invalid$iv = $composerx.changedInstance(enter);
         $i$f$cache = 0;
         it$iv = grow.rememberedValue();
         var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var195;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var195 = (Function1)it$iv;
         } else {
            Modifier var154 = var183;
            int var144/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$2 */ = 0;
            var195 = DesktopSurfacesKt::DesktopDialogPanel$lambda$1$2$0;
            var183 = var154;
            Object value$iv = var195;
            grow.updateRememberedValue(value$iv);
            var195 = (Function1)value$iv;
         }

         Function1 var150 = var195;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var184 = GraphicsLayerModifierKt.graphicsLayer(var183, var150);
         Modifier var196;
         if (frosted) {
            $composerx.startReplaceGroup(-514590059);
            ComposerKt.sourceInformation($composerx, "199@7831L21");
            Modifier var151 = DesktopAppKt.desktopFrostedScrim(Modifier.Companion, $composerx, 6);
            $composerx.endReplaceGroup();
            var196 = var151;
         } else {
            $composerx.startReplaceGroup(-514588904);
            $composerx.endReplaceGroup();
            var196 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(Modifier.Companion, DesktopScrim, null, 2, null);
         }

         Modifier var185 = var184.then(var196);
         ComposerKt.sourceInformationMarkerStart($composerx, -514585881, "CC(remember):DesktopSurfaces.kt#9igjgp");
         grow = $composerx;
         invalid$iv = (boolean)0;
         $i$f$cache = 0;
         it$iv = grow.rememberedValue();
         var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var198;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var155 = var185;
            int var145/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$3 */ = 0;
            var198 = InteractionSourceKt.MutableInteractionSource();
            var185 = var155;
            Object value$iv = var198;
            grow.updateRememberedValue(value$iv);
            var198 = (MutableInteractionSource)value$iv;
         } else {
            var198 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource var152 = var198;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(var185, var152, null, false, null, null, onDismiss, 28, null),
            $composerx,
            0
         );
         int $this$dp$iv = 20;
         invalid$iv = (boolean)0;
         RoundedCornerShape shapex = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         float growx = 0.94F + 0.06F * ((Number)enter.getValue()).floatValue();
         Modifier var186 = Modifier.Companion;
         invalid$iv = (boolean)maxWidth;
         $i$f$cache = 0;
         Modifier var187 = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
               var186, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 1, null
            ),
            0.0F,
            1,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -514573505, "CC(remember):DesktopSurfaces.kt#9igjgp");
         Composer var130 = $composerx;
         it$iv = $composerx.changedInstance(enter) | $composerx.changed(growx);
         var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var130.rememberedValue();
         int var158/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var200;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var200 = (Function1)it$ivx;
         } else {
            Modifier var156 = var187;
            int var47/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$4 */ = 0;
            var200 = DesktopSurfacesKt::DesktopDialogPanel$lambda$1$4$0;
            var187 = var156;
            Object value$iv = var200;
            var130.updateRememberedValue(value$iv);
            var200 = (Function1)value$iv;
         }

         Function1 var123 = var200;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var188 = GraphicsLayerModifierKt.graphicsLayer(var187, var123);
         Modifier var201;
         if (frosted) {
            $composerx.startReplaceGroup(-514568105);
            ComposerKt.sourceInformation($composerx, "217@8517L23");
            Modifier var124 = DesktopAppKt.desktopGlassCard(Modifier.Companion, shapex, $composerx, 6);
            $composerx.endReplaceGroup();
            var201 = var124;
         } else {
            $composerx.startReplaceGroup(-514566894);
            $composerx.endReplaceGroup();
            var201 = desktopCard(Modifier.Companion, shapex);
         }

         Modifier var125 = var188.then(var201);
         Composer var141 = $composerx;
         it$ivx = 0;
         var158/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var141, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         it$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)it$iv);
         Modifier var161 = var125;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var141;
         int $changed$iv$ivx = 112 & it$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var161);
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
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var64/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         BoxScope $this$DesktopDialogPanel_u24lambda_u241_u245 = BoxScopeInstance.INSTANCE;
         int var68/* $VF was: $i$a$-Box-DesktopSurfacesKt$DesktopDialogPanel$2$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1617557355, "C225@8899L39,227@9017L2,221@8754L303,230@9070L367:DesktopSurfaces.kt#crriy5");
         Modifier var189 = $this$DesktopDialogPanel_u24lambda_u241_u245.matchParentSize(Modifier.Companion);
         ComposerKt.sourceInformationMarkerStart($composerxx, -467817270, "CC(remember):DesktopSurfaces.kt#9igjgp");
         Composer verticalArrangement$iv = $composerxx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivxx = verticalArrangement$iv.rememberedValue();
         int var73/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var203;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            Modifier var74 = var189;
            int var75/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$5$1 */ = 0;
            var203 = InteractionSourceKt.MutableInteractionSource();
            var189 = var74;
            Object value$iv = var203;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var203 = (MutableInteractionSource)value$iv;
         } else {
            var203 = (MutableInteractionSource)it$ivxx;
         }

         MutableInteractionSource modifier$iv = var203;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         var203 = modifier$iv;
         Object var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composerxx, -467813531, "CC(remember):DesktopSurfaces.kt#9igjgp");
         verticalArrangement$iv = $composerxx;
         invalid$ivx = false;
         $i$f$cachex = 0;
         it$ivxx = verticalArrangement$iv.rememberedValue();
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10006;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            Object var77 = null;
            Object var78 = null;
            boolean var79 = false;
            Object var80 = null;
            MutableInteractionSource var81 = modifier$iv;
            Modifier var173 = var189;
            int var175/* $VF was: $i$a$-cache-DesktopSurfacesKt$DesktopDialogPanel$2$5$2 */ = 0;
            Function0 var82 = DesktopSurfacesKt::DesktopDialogPanel$lambda$1$5$1$0;
            var189 = var173;
            var203 = var81;
            var10002 = var80;
            var10003 = var79;
            var10004 = var78;
            var10005 = var77;
            Object value$iv = var82;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$ivxx;
         }

         Function0 var178 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               var189, var203, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var178, 28, null
            ),
            $composerxx,
            0
         );
         Modifier var190 = Modifier.Companion;
         int $this$dp$ivx = 4;
         int $i$f$getDp = 0;
         Modifier var180 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var190, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 7, null
         );
         Vertical var164 = Arrangement.INSTANCE.getTop();
         Composer var168 = $composerxx;
         it$ivxx = 54;
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var168, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(var164, horizontalAlignment$iv, var168, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
         Modifier modifier$iv$ivx = var180;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var168;
         int $changed$iv$ivxx = 112 & it$ivxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivx);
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
         int var96/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivxx;
         int var99/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxxx = $composer$ivxx;
         ColumnScope $this$DesktopDialogPanel_u24lambda_u241_u245_u242 = ColumnScopeInstance.INSTANCE;
         int var103/* $VF was: $i$a$-Column-DesktopSurfacesKt$DesktopDialogPanel$2$5$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 459577092, "C235@9374L49,235@9309L114:DesktopSurfaces.kt#crriy5");
         CompositionLocalKt.CompositionLocalProvider(
            LocalDesktopPanelIsPage.provides(false),
            ComposableLambdaKt.rememberComposableLambda(1841260749, true, DesktopSurfacesKt::DesktopDialogPanel$lambda$1$5$2$0, $composerxxx, 54),
            $composerxxx,
            48 | ProvidedValue.$stable
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var168);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var141);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var110);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var192 = $composer.endRestartGroup();
      if (var192 != null) {
         var192.updateScope(DesktopSurfacesKt::DesktopDialogPanel$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 2000448262, startOffset = 2702, endOffset = 3040)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopDropdownMenu$lambda$0(
      boolean $expanded, Function0 $onDismissRequest, Modifier $modifier, Function3 $content, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C65@2712L322:DesktopSurfaces.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2000448262, $changed, -1, "com.music.bitchord.desktop.DesktopDropdownMenu.<anonymous> (DesktopSurfaces.kt:65)");
         }

         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Shape var10006 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         double $this$dp$ivx = 0.5;
         int $i$f$getDpx = 0;
         SkikoMenu_skikoKt.DropdownMenu_IlH_yew/* $VF was: DropdownMenu-IlH_yew */(
            $expanded,
            $onDismissRequest,
            $modifier,
            0L,
            null,
            null,
            var10006,
            DesktopCardFill,
            0.0F,
            0.0F,
            BorderStrokeKt.BorderStroke_cXLIe8U/* $VF was: BorderStroke-cXLIe8U */(
               Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx), DesktopCardEdge
            ),
            $content,
            $composer,
            12582912,
            6,
            824
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopDropdownMenu$lambda$1(
      boolean $expanded, Function0 $onDismissRequest, Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopDropdownMenu($expanded, $onDismissRequest, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopCardRule$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopCardRule($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopCardRule$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopCardRule($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean LocalDesktopPanelIsPage$lambda$0() {
      return false;
   }

   private static final Unit DesktopSettingsPageFrame__orJrPs$lambda$1(
      float $maxWidth, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopSettingsPageFrame__orJrPs/* $VF was: DesktopSettingsPageFrame--orJrPs */(
         $maxWidth, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogPanel$lambda$1$2$0(Animatable $enter, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(((Number)$enter.getValue()).floatValue());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogPanel$lambda$1$4$0(Animatable $enter, float $grow, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(((Number)$enter.getValue()).floatValue());
      $this$graphicsLayer.setScaleX($grow);
      $this$graphicsLayer.setScaleY($grow);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogPanel$lambda$1$5$1$0() {
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1841260749, startOffset = 9374, endOffset = 9423)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopDialogPanel$lambda$1$5$2$0(Function3 $content, ColumnScope $this_Column, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C236@9396L9:DesktopSurfaces.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1841260749,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopDialogPanel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSurfaces.kt:236)"
            );
         }

         $content.invoke($this_Column, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogPanel$lambda$0(
      Function0 $onDismiss, int $maxWidth, boolean $popup, boolean $frosted, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopDialogPanel($onDismiss, $maxWidth, $popup, $frosted, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogPanel$lambda$2(
      Function0 $onDismiss, int $maxWidth, boolean $popup, boolean $frosted, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopDialogPanel($onDismiss, $maxWidth, $popup, $frosted, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 28;
      int $i$f$getDp = 0;
      DesktopSettingsPageGutter = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 840;
      $i$f$getDp = 0;
      DesktopSettingsPageWidth = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
