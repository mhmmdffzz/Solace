package com.music.bitchord.desktop;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000f\u001a\u00020\u0001*\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a'\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0019\u001a\u00020\u0001*\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a\u0019\u0010\u001a\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\u0010\u001d\u001a)\u0010 \u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0001¢\u0006\u0002\u0010%\"\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000¨\u0006&²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0005X\u008a\u0084\u0002",
   d2 = {
         "desktopHoverLift",
         "Landroidx/compose/ui/Modifier;",
         "shape",
         "Landroidx/compose/ui/graphics/Shape;",
         "scale",
         "",
         "elevation",
         "Landroidx/compose/ui/unit/Dp;",
         "desktopHoverLift--jt2gSs",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;",
         "HOVER_SCALE",
         "HOVER_ELEVATION",
         "F",
         "HOVER_MS",
         "",
         "desktopHoverWash",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;",
         "WASH_MS",
         "desktopHoverFill",
         "corner",
         "alpha",
         "desktopHoverFill-uFdPcIQ",
         "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;",
         "ROW_HOVER_CORNER",
         "ROW_HOVER_ALPHA",
         "desktopArtHoverShade",
         "desktopArtShade",
         "hovered",
         "",
         "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;",
         "ART_HOVER_ALPHA",
         "ART_HOVER_MS",
         "desktopQuietClick",
         "enabled",
         "onClick",
         "Lkotlin/Function0;",
         "",
         "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;",
         "desktopApp",
         "lift",
         "wash",
         "shade"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopHover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHover.kt\ncom/music/bitchord/desktop/DesktopHoverKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,179:1\n85#2:180\n85#2:181\n85#2:195\n85#2:196\n85#2:213\n85#2:214\n85#2:227\n85#2:234\n1128#3,6:182\n1128#3,6:188\n1128#3,6:197\n1128#3,6:203\n1128#3,6:215\n1128#3,6:221\n1128#3,6:228\n1128#3,6:235\n1128#3,6:241\n66#4:194\n33#5:209\n53#6,3:210\n122#7:247\n122#7:248\n*S KotlinDebug\n*F\n+ 1 DesktopHover.kt\ncom/music/bitchord/desktop/DesktopHoverKt\n*L\n39#1:180\n40#1:181\n74#1:195\n75#1:196\n107#1:213\n108#1:214\n137#1:227\n146#1:234\n38#1:182,6\n47#1:188,6\n73#1:197,6\n82#1:203,6\n106#1:215,6\n115#1:221,6\n136#1:228,6\n151#1:235,6\n173#1:241,6\n52#1:194\n120#1:209\n120#1:210,3\n58#1:247\n125#1:248\n*E\n"
)
public final class DesktopHoverKt {
   private static final float HOVER_SCALE = 1.035F;
   private static final float HOVER_ELEVATION;
   private static final int HOVER_MS = 140;
   private static final int WASH_MS = 120;
   private static final float ROW_HOVER_CORNER;
   private static final float ROW_HOVER_ALPHA = 0.07F;
   public static final float ART_HOVER_ALPHA = 0.5F;
   public static final int ART_HOVER_MS = 140;

   @FunctionKeyMeta(key = -1108345801, startOffset = 1440, endOffset = 2108)
   @Composable
   @NotNull
   public static final Modifier desktopHoverLift__jt2gSs/* $VF was: desktopHoverLift--jt2gSs */(
      @NotNull Modifier $this$desktopHoverLift_u2d_u2djt2gSs,
      @NotNull Shape shape,
      float scale,
      float elevation,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter($this$desktopHoverLift_u2d_u2djt2gSs, "$this$desktopHoverLift");
      Intrinsics.checkNotNullParameter(shape, "shape");
      ComposerKt.sourceInformationMarkerStart($composer, -1108345801, "C(desktopHoverLift)N(shape,scale,elevation:c#ui.unit.Dp):DesktopHover.kt#crriy5");
      if ((var6 & 2) != 0) {
         scale = 1.035F;
      }

      if ((var6 & 4) != 0) {
         elevation = HOVER_ELEVATION;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1108345801, $changed, -1, "com.music.bitchord.desktop.desktopHoverLift (DesktopHover.kt:36)");
      }

      Modifier var7 = ComposedModifierKt.composed$default(
         $this$desktopHoverLift_u2d_u2djt2gSs, null, DesktopHoverKt::desktopHoverLift__jt2gSs$lambda$0, 1, null
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var7;
   }

   @FunctionKeyMeta(key = 295102546, startOffset = 2814, endOffset = 3450)
   @Composable
   @NotNull
   public static final Modifier desktopHoverWash(@NotNull Modifier $this$desktopHoverWash, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$desktopHoverWash, "<this>");
      ComposerKt.sourceInformationMarkerStart($composer, 295102546, "C(desktopHoverWash):DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(295102546, $changed, -1, "com.music.bitchord.desktop.desktopHoverWash (DesktopHover.kt:71)");
      }

      Modifier var3 = ComposedModifierKt.composed$default($this$desktopHoverWash, null, DesktopHoverKt::desktopHoverWash$lambda$0, 1, null);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   @FunctionKeyMeta(key = -1840769926, startOffset = 4002, endOffset = 4818)
   @Composable
   @NotNull
   public static final Modifier desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
      @NotNull Modifier $this$desktopHoverFill_u2duFdPcIQ, float corner, float alpha, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter($this$desktopHoverFill_u2duFdPcIQ, "$this$desktopHoverFill");
      ComposerKt.sourceInformationMarkerStart($composer, -1840769926, "C(desktopHoverFill)N(corner:c#ui.unit.Dp,alpha):DesktopHover.kt#crriy5");
      if ((var5 & 1) != 0) {
         corner = ROW_HOVER_CORNER;
      }

      if ((var5 & 2) != 0) {
         alpha = 0.07F;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1840769926, $changed, -1, "com.music.bitchord.desktop.desktopHoverFill (DesktopHover.kt:104)");
      }

      Modifier var6 = ComposedModifierKt.composed$default($this$desktopHoverFill_u2duFdPcIQ, null, DesktopHoverKt::desktopHoverFill_uFdPcIQ$lambda$0, 1, null);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var6;
   }

   @FunctionKeyMeta(key = 1070859051, startOffset = 5228, endOffset = 5482)
   @Composable
   @NotNull
   public static final Modifier desktopArtHoverShade(@NotNull Modifier $this$desktopArtHoverShade, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$desktopArtHoverShade, "<this>");
      ComposerKt.sourceInformationMarkerStart($composer, 1070859051, "C(desktopArtHoverShade):DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1070859051, $changed, -1, "com.music.bitchord.desktop.desktopArtHoverShade (DesktopHover.kt:134)");
      }

      Modifier var3 = ComposedModifierKt.composed$default($this$desktopArtHoverShade, null, DesktopHoverKt::desktopArtHoverShade$lambda$0, 1, null);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   @FunctionKeyMeta(key = 1326358229, startOffset = 5597, endOffset = 6036)
   @Composable
   @NotNull
   public static final Modifier desktopArtShade(@NotNull Modifier $this$desktopArtShade, boolean hovered, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$desktopArtShade, "<this>");
      ComposerKt.sourceInformationMarkerStart($composer, 1326358229, "C(desktopArtShade)N(hovered):DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1326358229, $changed, -1, "com.music.bitchord.desktop.desktopArtShade (DesktopHover.kt:144)");
      }

      Modifier var4 = ComposedModifierKt.composed$default($this$desktopArtShade, null, DesktopHoverKt::desktopArtShade$lambda$0, 1, null);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var4;
   }

   @FunctionKeyMeta(key = -2099051681, startOffset = 6634, endOffset = 6906)
   @Composable
   @NotNull
   public static final Modifier desktopQuietClick(
      @NotNull Modifier $this$desktopQuietClick, boolean enabled, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter($this$desktopQuietClick, "<this>");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      ComposerKt.sourceInformationMarkerStart($composer, -2099051681, "C(desktopQuietClick)N(enabled,onClick):DesktopHover.kt#crriy5");
      if ((var5 & 1) != 0) {
         enabled = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2099051681, $changed, -1, "com.music.bitchord.desktop.desktopQuietClick (DesktopHover.kt:170)");
      }

      Modifier var6 = ComposedModifierKt.composed$default($this$desktopQuietClick, null, DesktopHoverKt::desktopQuietClick$lambda$0, 1, null);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var6;
   }

   private static final Unit desktopHoverLift__jt2gSs$lambda$0$3$0(float $scale, State $lift$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      float grown = 1.0F + ($scale - 1.0F) * desktopHoverLift__jt2gSs$lambda$0$2($lift$delegate);
      $this$graphicsLayer.setScaleX(grown);
      $this$graphicsLayer.setScaleY(grown);
      return Unit.INSTANCE;
   }

   private static final boolean desktopHoverLift__jt2gSs$lambda$0$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float desktopHoverLift__jt2gSs$lambda$0$2(State<Float> $lift$delegate) {
      State $this$getValue$iv = $lift$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   @FunctionKeyMeta(key = -1166352529, startOffset = 1606, endOffset = 2108)
   @Composable
   private static final Modifier desktopHoverLift__jt2gSs$lambda$0(
      float $scale, float $elevation, Shape $shape, Modifier $this$composed, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(-1166352529);
      ComposerKt.sourceInformation($composer, "C37@1630L39,38@1701L25,39@1743L143,46@1951L114:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1166352529, $changed, -1, "com.music.bitchord.desktop.desktopHoverLift.<anonymous> (DesktopHover.kt:37)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 121684694, "CC(remember):DesktopHover.kt#9igjgp");
      Composer lift$delegate = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = lift$delegate.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var13/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverLift$1$interaction$1 */ = 0;
         Object value$iv = InteractionSourceKt.MutableInteractionSource();
         lift$delegate.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableInteractionSource interaction = hovered$delegate;
      State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
      State lift$delegatex = AnimateAsStateKt.animateFloatAsState(
         desktopHoverLift__jt2gSs$lambda$0$1(hovered$delegatex) ? 1.0F : 0.0F,
         AnimationSpecKt.tween$default(140, 0, null, 6, null),
         0.0F,
         "hoverLift",
         null,
         $composer,
         3120,
         20
      );
      Modifier var30 = HoverableKt.hoverable$default($this$composed, interaction, false, 2, null);
      ComposerKt.sourceInformationMarkerStart($composer, 121695041, "CC(remember):DesktopHover.kt#9igjgp");
      it$iv = $composer;
      boolean invalid$ivx = $composer.changed($scale) | $composer.changed(lift$delegatex);
      int $i$f$cachex = 0;
      Object it$ivx = it$iv.rememberedValue();
      int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var32;
      if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
         var32 = (Function1)it$ivx;
      } else {
         Modifier var18 = var30;
         int var16/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverLift$1$1 */ = 0;
         var32 = DesktopHoverKt::desktopHoverLift__jt2gSs$lambda$0$3$0;
         var30 = var18;
         Object value$iv = var32;
         it$iv.updateRememberedValue(value$iv);
         var32 = (Function1)value$iv;
      }

      Function1 var22 = var32;
      ComposerKt.sourceInformationMarkerEnd($composer);
      var30 = GraphicsLayerModifierKt.graphicsLayer(var30, var22);
      float var23 = $elevation;
      float other$iv = desktopHoverLift__jt2gSs$lambda$0$2(lift$delegatex);
      invalid$ivx = (boolean)0;
      Modifier var21 = ShadowKt.shadow_s4CzXII$default/* $VF was: shadow-s4CzXII$default */(
         var30, Dp.constructor_impl/* $VF was: constructor-impl */(var23 * other$iv), $shape, false, 0L, 0L, 28, null
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var21;
   }

   private static final Unit desktopHoverWash$lambda$0$3$0(State $wash$delegate, DrawScope $this$drawBehind) {
      Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
      if (desktopHoverWash$lambda$0$2($wash$delegate) <= 0.01F) {
         return Unit.INSTANCE;
      }

      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$drawBehind,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F * desktopHoverWash$lambda$0$2($wash$delegate), 0.0F, 0.0F, 0.0F, 14, null
         ),
         Size.getMinDimension_impl/* $VF was: getMinDimension-impl */($this$drawBehind.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */()) / 2.0F,
         0L,
         0.0F,
         null,
         null,
         0,
         124,
         null
      );
      return Unit.INSTANCE;
   }

   private static final boolean desktopHoverWash$lambda$0$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float desktopHoverWash$lambda$0$2(State<Float> $wash$delegate) {
      State $this$getValue$iv = $wash$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   @FunctionKeyMeta(key = -1388884598, startOffset = 2867, endOffset = 3450)
   @Composable
   private static final Modifier desktopHoverWash$lambda$0(Modifier $this$composed, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(-1388884598);
      ComposerKt.sourceInformation($composer, "C72@2891L39,73@2962L25,74@3004L142,81@3208L240:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1388884598, $changed, -1, "com.music.bitchord.desktop.desktopHoverWash.<anonymous> (DesktopHover.kt:72)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 1016731185, "CC(remember):DesktopHover.kt#9igjgp");
      Composer wash$delegate = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = wash$delegate.rememberedValue();
      int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var10/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverWash$1$interaction$1 */ = 0;
         Object value$iv = InteractionSourceKt.MutableInteractionSource();
         wash$delegate.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableInteractionSource interaction = hovered$delegate;
      State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
      State wash$delegatex = AnimateAsStateKt.animateFloatAsState(
         desktopHoverWash$lambda$0$1(hovered$delegatex) ? 1.0F : 0.0F,
         AnimationSpecKt.tween$default(120, 0, null, 6, null),
         0.0F,
         "hoverWash",
         null,
         $composer,
         3120,
         20
      );
      Modifier var24 = HoverableKt.hoverable$default($this$composed, interaction, false, 2, null);
      ComposerKt.sourceInformationMarkerStart($composer, 1016741530, "CC(remember):DesktopHover.kt#9igjgp");
      it$iv = $composer;
      boolean invalid$ivx = $composer.changed(wash$delegatex);
      int $i$f$cachex = 0;
      Object it$ivx = it$iv.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var25;
      if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
         var25 = (Function1)it$ivx;
      } else {
         Modifier var15 = var24;
         int var13/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverWash$1$1 */ = 0;
         var25 = DesktopHoverKt::desktopHoverWash$lambda$0$3$0;
         var24 = var15;
         Object value$iv = var25;
         it$iv.updateRememberedValue(value$iv);
         var25 = (Function1)value$iv;
      }

      Function1 var19 = var25;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var18 = DrawModifierKt.drawBehind(var24, var19);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var18;
   }

   private static final Unit desktopHoverFill_uFdPcIQ$lambda$0$3$0(float $corner, float $alpha, State $wash$delegate, DrawScope $this$drawBehind) {
      Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
      if (desktopHoverFill_uFdPcIQ$lambda$0$2($wash$delegate) <= 0.01F) {
         return Unit.INSTANCE;
      }

      float radius = $this$drawBehind.toPx_0680j_4/* $VF was: toPx-0680j_4 */($corner);
      long var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
         $alpha * desktopHoverFill_uFdPcIQ$lambda$0$2($wash$delegate),
         0.0F,
         0.0F,
         0.0F,
         14,
         null
      );
      float x$iv = radius;
      float y$iv = radius;
      int $i$f$CornerRadius = 0;
      float val1$iv$iv = x$iv;
      float val2$iv$iv = y$iv;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$drawBehind,
         var10001,
         0L,
         0L,
         CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         null,
         0.0F,
         null,
         0,
         246,
         null
      );
      return Unit.INSTANCE;
   }

   private static final boolean desktopHoverFill_uFdPcIQ$lambda$0$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float desktopHoverFill_uFdPcIQ$lambda$0$2(State<Float> $wash$delegate) {
      State $this$getValue$iv = $wash$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   @FunctionKeyMeta(key = -55852622, startOffset = 4152, endOffset = 4818)
   @Composable
   private static final Modifier desktopHoverFill_uFdPcIQ$lambda$0(float $corner, float $alpha, Modifier $this$composed, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(-55852622);
      ComposerKt.sourceInformation($composer, "C105@4176L39,106@4247L25,107@4289L142,114@4493L323:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-55852622, $changed, -1, "com.music.bitchord.desktop.desktopHoverFill.<anonymous> (DesktopHover.kt:105)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, -2134761383, "CC(remember):DesktopHover.kt#9igjgp");
      Composer wash$delegate = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = wash$delegate.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var12/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverFill$1$interaction$1 */ = 0;
         Object value$iv = InteractionSourceKt.MutableInteractionSource();
         wash$delegate.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableInteractionSource interaction = hovered$delegate;
      State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
      State wash$delegatex = AnimateAsStateKt.animateFloatAsState(
         desktopHoverFill_uFdPcIQ$lambda$0$1(hovered$delegatex) ? 1.0F : 0.0F,
         AnimationSpecKt.tween$default(120, 0, null, 6, null),
         0.0F,
         "hoverFill",
         null,
         $composer,
         3120,
         20
      );
      Modifier var26 = HoverableKt.hoverable$default($this$composed, interaction, false, 2, null);
      ComposerKt.sourceInformationMarkerStart($composer, -2134750955, "CC(remember):DesktopHover.kt#9igjgp");
      it$iv = $composer;
      boolean invalid$ivx = $composer.changed(wash$delegatex) | $composer.changed($corner) | $composer.changed($alpha);
      int $i$f$cachex = 0;
      Object it$ivx = it$iv.rememberedValue();
      int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var27;
      if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
         var27 = (Function1)it$ivx;
      } else {
         Modifier var17 = var26;
         int var15/* $VF was: $i$a$-cache-DesktopHoverKt$desktopHoverFill$1$1 */ = 0;
         var27 = DesktopHoverKt::desktopHoverFill_uFdPcIQ$lambda$0$3$0;
         var26 = var17;
         Object value$iv = var27;
         it$iv.updateRememberedValue(value$iv);
         var27 = (Function1)value$iv;
      }

      Function1 var21 = var27;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var20 = DrawModifierKt.drawBehind(var26, var21);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var20;
   }

   private static final boolean desktopArtHoverShade$lambda$0$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = -1647375261, startOffset = 5285, endOffset = 5482)
   @Composable
   private static final Modifier desktopArtHoverShade$lambda$0(Modifier $this$composed, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(-1647375261);
      ComposerKt.sourceInformation($composer, "C135@5309L39,136@5380L25,139@5456L24:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1647375261, $changed, -1, "com.music.bitchord.desktop.desktopArtHoverShade.<anonymous> (DesktopHover.kt:135)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 1715307210, "CC(remember):DesktopHover.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var10/* $VF was: $i$a$-cache-DesktopHoverKt$desktopArtHoverShade$1$interaction$1 */ = 0;
         Object value$iv = InteractionSourceKt.MutableInteractionSource();
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableInteractionSource interaction = hovered$delegate;
      State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
      Modifier var12 = desktopArtShade(
         HoverableKt.hoverable$default($this$composed, interaction, false, 2, null), desktopArtHoverShade$lambda$0$1(hovered$delegatex), $composer, 0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var12;
   }

   private static final Unit desktopArtShade$lambda$0$1$0(State $shade$delegate, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      if (desktopArtShade$lambda$0$0($shade$delegate) <= 0.001F) {
         return Unit.INSTANCE;
      }

      DrawScope.drawRect_n_J9OG0$default/* $VF was: drawRect-n-J9OG0$default */(
         $this$drawWithContent,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.5F * desktopArtShade$lambda$0$0($shade$delegate), 0.0F, 0.0F, 0.0F, 14, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         0,
         126,
         null
      );
      return Unit.INSTANCE;
   }

   private static final float desktopArtShade$lambda$0$0(State<Float> $shade$delegate) {
      State $this$getValue$iv = $shade$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   @FunctionKeyMeta(key = 443300365, startOffset = 5665, endOffset = 6036)
   @Composable
   private static final Modifier desktopArtShade$lambda$0(boolean $hovered, Modifier $this$composed, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(443300365);
      ComposerKt.sourceInformation($composer, "C145@5684L146,150@5856L178:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(443300365, $changed, -1, "com.music.bitchord.desktop.desktopArtShade.<anonymous> (DesktopHover.kt:145)");
      }

      State shade$delegate = AnimateAsStateKt.animateFloatAsState(
         $hovered ? 1.0F : 0.0F, AnimationSpecKt.tween$default(140, 0, null, 6, null), 0.0F, "artShade", null, $composer, 3120, 20
      );
      Modifier var10000 = $this$composed;
      ComposerKt.sourceInformationMarkerStart($composer, 809894751, "CC(remember):DesktopHover.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = $composer.changed(shade$delegate);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var15;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var15 = (Function1)it$iv;
      } else {
         Modifier var14 = $this$composed;
         int var12/* $VF was: $i$a$-cache-DesktopHoverKt$desktopArtShade$1$1 */ = 0;
         var15 = DesktopHoverKt::desktopArtShade$lambda$0$1$0;
         var10000 = var14;
         Object value$iv = var15;
         $this$cache$iv.updateRememberedValue(value$iv);
         var15 = (Function1)value$iv;
      }

      Function1 var6 = var15;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var5 = DrawModifierKt.drawWithContent(var10000, var6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var5;
   }

   @FunctionKeyMeta(key = -1403417961, startOffset = 6732, endOffset = 6906)
   @Composable
   private static final Modifier desktopQuietClick$lambda$0(boolean $enabled, Function0 $onClick, Modifier $this$composed, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
      $composer.startReplaceGroup(-1403417961);
      ComposerKt.sourceInformation($composer, "C172@6777L39:DesktopHover.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1403417961, $changed, -1, "com.music.bitchord.desktop.desktopQuietClick.<anonymous> (DesktopHover.kt:171)");
      }

      Modifier var10000 = $this$composed;
      ComposerKt.sourceInformationMarkerStart($composer, -64928098, "CC(remember):DesktopHover.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var15;
      if (it$iv == Composer.Companion.getEmpty()) {
         Modifier var13 = $this$composed;
         int var12/* $VF was: $i$a$-cache-DesktopHoverKt$desktopQuietClick$1$1 */ = 0;
         var15 = InteractionSourceKt.MutableInteractionSource();
         var10000 = var13;
         Object value$iv = var15;
         $this$cache$iv.updateRememberedValue(value$iv);
         var15 = (MutableInteractionSource)value$iv;
      } else {
         var15 = (MutableInteractionSource)it$iv;
      }

      MutableInteractionSource var6 = var15;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Modifier var5 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
         var10000, var6, null, $enabled, null, null, $onClick, 24, null
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var5;
   }

   static {
      int $this$dp$iv = 18;
      int $i$f$getDp = 0;
      HOVER_ELEVATION = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 7;
      $i$f$getDp = 0;
      ROW_HOVER_CORNER = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
