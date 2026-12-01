package com.music.bitchord.ui.player;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006²\u0006\n\u0010\u0007\u001a\u00020\bX\u008a\u0084\u0002",
   d2 = {"TurntableDeck", "", "isPlaying", "", "reduceAnimation", "(ZZLandroidx/compose/runtime/Composer;I)V", "sharedUi", "laidDown", ""}
)
@SourceDebugExtension(
   "SMAP\nPlayerTurntable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerTurntable.kt\ncom/music/bitchord/ui/player/PlayerTurntableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,277:1\n1128#2,6:278\n30#3:284\n30#3:293\n30#3:297\n30#3:301\n30#3:310\n30#3:319\n30#3:332\n30#3:364\n30#3:376\n30#3:388\n30#3:400\n30#3:408\n30#3:420\n30#3:424\n30#3:428\n30#3:432\n30#3:436\n30#3:440\n30#3:444\n30#3:448\n30#3:460\n30#3:464\n30#3:468\n53#4,3:285\n60#4:289\n70#4:292\n53#4,3:294\n53#4,3:298\n53#4,3:302\n70#4:306\n60#4:309\n53#4,3:311\n60#4:315\n70#4:318\n53#4,3:320\n53#4,3:324\n70#4:328\n60#4:331\n53#4,3:333\n70#4:337\n60#4:340\n60#4:342\n70#4:345\n60#4:360\n70#4:363\n53#4,3:365\n53#4,3:369\n53#4,3:373\n53#4,3:377\n53#4,3:381\n53#4,3:385\n53#4,3:389\n53#4,3:393\n53#4,3:397\n53#4,3:401\n53#4,3:405\n53#4,3:409\n53#4,3:413\n53#4,3:417\n53#4,3:421\n53#4,3:425\n53#4,3:429\n53#4,3:433\n53#4,3:437\n53#4,3:441\n53#4,3:445\n53#4,3:449\n53#4,3:453\n53#4,3:457\n53#4,3:461\n53#4,3:465\n53#4,3:469\n57#5:288\n61#5:291\n22#6:290\n22#6:307\n22#6:316\n22#6:329\n22#6:338\n22#6:343\n22#6:361\n69#7:305\n65#7:308\n65#7:314\n69#7:317\n69#7:327\n65#7:330\n69#7:336\n65#7:339\n65#7:341\n69#7:344\n65#7:359\n69#7:362\n33#8:323\n33#8:368\n33#8:380\n33#8:392\n33#8:404\n33#8:412\n33#8:452\n120#9,3:346\n138#9:349\n249#9,9:350\n259#9,4:472\n124#9,3:476\n33#10:372\n33#10:384\n33#10:396\n33#10:416\n33#10:456\n85#11:479\n*S KotlinDebug\n*F\n+ 1 PlayerTurntable.kt\ncom/music/bitchord/ui/player/PlayerTurntableKt\n*L\n37#1:278,6\n40#1:284\n41#1:293\n86#1:297\n89#1:301\n90#1:310\n117#1:319\n144#1:332\n206#1:364\n212#1:376\n218#1:388\n226#1:400\n231#1:408\n237#1:420\n238#1:424\n245#1:428\n246#1:432\n252#1:436\n253#1:440\n257#1:444\n261#1:448\n267#1:460\n268#1:464\n272#1:468\n40#1:285,3\n41#1:289\n41#1:292\n41#1:294,3\n86#1:298,3\n89#1:302,3\n90#1:306\n90#1:309\n90#1:311,3\n117#1:315\n117#1:318\n117#1:320,3\n118#1:324,3\n144#1:328\n144#1:331\n144#1:333,3\n197#1:337\n197#1:340\n200#1:342\n200#1:345\n206#1:360\n206#1:363\n206#1:365,3\n207#1:369,3\n208#1:373,3\n212#1:377,3\n213#1:381,3\n214#1:385,3\n218#1:389,3\n219#1:393,3\n220#1:397,3\n226#1:401,3\n227#1:405,3\n231#1:409,3\n232#1:413,3\n233#1:417,3\n237#1:421,3\n238#1:425,3\n245#1:429,3\n246#1:433,3\n252#1:437,3\n253#1:441,3\n257#1:445,3\n261#1:449,3\n262#1:453,3\n263#1:457,3\n267#1:461,3\n268#1:465,3\n272#1:469,3\n41#1:288\n41#1:291\n41#1:290\n90#1:307\n117#1:316\n144#1:329\n197#1:338\n200#1:343\n206#1:361\n90#1:305\n90#1:308\n117#1:314\n117#1:317\n144#1:327\n144#1:330\n197#1:336\n197#1:339\n200#1:341\n200#1:344\n206#1:359\n206#1:362\n118#1:323\n207#1:368\n213#1:380\n219#1:392\n227#1:404\n232#1:412\n262#1:452\n200#1:346,3\n203#1:349\n203#1:350,9\n203#1:472,4\n200#1:476,3\n208#1:372\n214#1:384\n220#1:396\n233#1:416\n263#1:456\n32#1:479\n*E\n"
)
public final class PlayerTurntableKt {
   @FunctionKeyMeta(key = -1833893786, startOffset = 1283, endOffset = 12702)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void TurntableDeck(boolean isPlaying, boolean reduceAnimation, @Nullable Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1833893786);
      ComposerKt.sourceInformation($composer, "C(TurntableDeck)N(isPlaying,reduceAnimation)31@1467L201,36@1704L10996,36@1673L11027:PlayerTurntable.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(reduceAnimation) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1833893786, $dirty, -1, "com.music.bitchord.ui.player.TurntableDeck (PlayerTurntable.kt:29)");
         }

         State laidDown$delegate = AnimateAsStateKt.animateFloatAsState(
            isPlaying ? 1.0F : 0.0F,
            reduceAnimation ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(700, 0, EasingKt.getFastOutSlowInEasing(), 2, null),
            0.0F,
            "tonearm",
            null,
            $composer,
            3072,
            20
         );
         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, -1435312518, "CC(remember):PlayerTurntable.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(laidDown$delegate);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var17;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var17 = (Function1)it$iv;
         } else {
            Modifier var14 = var10000;
            int var12/* $VF was: $i$a$-cache-PlayerTurntableKt$TurntableDeck$1 */ = 0;
            var17 = PlayerTurntableKt::TurntableDeck$lambda$1$0;
            var10000 = var14;
            Object value$iv = var17;
            $this$cache$iv.updateRememberedValue(value$iv);
            var17 = (Function1)value$iv;
         }

         Function1 var6 = var17;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CanvasKt.Canvas(var10000, var6, $composer, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var16 = $composer.endRestartGroup();
      if (var16 != null) {
         var16.updateScope(PlayerTurntableKt::TurntableDeck$lambda$2);
      }
   }

   private static final long TurntableDeck$lambda$1$0$onArm(long pivot, long reach, long across, float radius, float t, float lift) {
      return Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(pivot, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(reach, t)),
         Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(across, radius * lift)
      );
   }

   private static final Unit TurntableDeck$lambda$1$0(State $laidDown$delegate, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float radius = Size.getMinDimension_impl/* $VF was: getMinDimension-impl */($this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */()) / 2.0F;
      float pivot = 0.7071F;
      float y$iv = 0.7071F;
      int $i$f$Offset = 0;
      float y$ivx = pivot;
      float val2$iv$iv = y$iv;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(y$ivx);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long corner = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      long var102/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var108/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var102/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float var103 = Float.intBitsToFloat(bits$iv$iv$iv) - radius * 0.14F;
      long var105/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$packFloats = 0;
      v1$iv$iv = var105/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      int $i$f$unpackFloat2 = 0;
      $i$f$floatFromBits = (int)(v1$iv$iv & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      y$ivx = Float.intBitsToFloat($i$f$floatFromBits) - radius * 0.14F;
      int $i$f$Offsetx = 0;
      float var112 = var103;
      float val2$iv$ivx = y$ivx;
      $i$f$unpackFloat1 = 0;
      v2$iv$iv = Float.floatToRawIntBits(var112);
      long v2$iv$ivx = Float.floatToRawIntBits(val2$iv$ivx);
      long pivotx = Offset.constructor_impl/* $VF was: constructor-impl */(v2$iv$iv << 32 | v2$iv$ivx & 4294967295L);
      float tipShare = radius * (0.93F + -0.31F * TurntableDeck$lambda$0($laidDown$delegate));
      long tip = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
         $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(), Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(corner, tipShare)
      );
      long groove = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.26F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float grooveWidth = radius * 0.008F;

      for (float share = 0.52F; share < 0.98F; share += share < 0.75F ? 0.055F : 0.03F) {
         DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
            $this$Canvas,
            groove,
            radius * share,
            $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(),
            0.0F,
            new Stroke(grooveWidth, 0.0F, 0, 0, null, 30, null),
            null,
            0,
            104,
            null
         );
      }

      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         ColorKt.Color(3859549198L),
         radius * 0.975F,
         $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(),
         0.0F,
         new Stroke(radius * 0.05F, 0.0F, 0, 0, null, 30, null),
         null,
         0,
         104,
         null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         radius * 0.46F,
         $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(),
         0.0F,
         new Stroke(radius * 0.014F, 0.0F, 0, 0, null, 30, null),
         null,
         0,
         104,
         null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         ColorKt.Color(4279505942L),
         radius * 0.045F,
         $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         radius * 0.045F,
         $this$Canvas.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(),
         0.0F,
         new Stroke(radius * 0.006F, 0.0F, 0, 0, null, 30, null),
         null,
         0,
         104,
         null
      );
      long steel = ColorKt.Color(4291414993L);
      long midSteel = ColorKt.Color(4287533206L);
      long darkSteel = ColorKt.Color(4283783004L);
      long shade = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float reach = radius * 0.014F;
      float y$ivxx = radius * 0.014F;
      int $i$f$Offsetxx = 0;
      float along = reach;
      float val2$iv$ivxx = y$ivxx;
      int $i$f$packFloatsx = 0;
      long v1$iv$ivx = Float.floatToRawIntBits(along);
      long v2$iv$ivxx = Float.floatToRawIntBits(val2$iv$ivxx);
      long drop = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivx << 32 | v2$iv$ivxx & 4294967295L);
      long reachx = Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(tip, pivotx);
      float reachLength = Offset.getDistance_impl/* $VF was: getDistance-impl */(reachx);
      long var10000;
      if (reachLength == 0.0F) {
         float var128 = 1.0F;
         float y$ivxxx = 0.0F;
         int $i$f$Offsetxxx = 0;
         float var134 = var128;
         float val2$iv$ivxxx = y$ivxxx;
         int $i$f$packFloatsxx = 0;
         long v1$iv$ivxx = Float.floatToRawIntBits(var134);
         long v2$iv$ivxxx = Float.floatToRawIntBits(val2$iv$ivxxx);
         var10000 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxx << 32 | v2$iv$ivxxx & 4294967295L);
      } else {
         var10000 = Offset.div_tuRUvjQ/* $VF was: div-tuRUvjQ */(reachx, reachLength);
      }

      long alongx = var10000;
      long var131/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = alongx;
      int var138/* $VF was: $i$f$getY-impl */ = 0;
      long value$iv$ivx = var131/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
      int $i$f$unpackFloat2x = 0;
      int bits$iv$iv$ivx = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsxx = 0;
      float var132 = -Float.intBitsToFloat(bits$iv$iv$ivx);
      v2$iv$ivxx = alongx;
      int var141/* $VF was: $i$f$getX-impl */ = 0;
      long value$iv$ivxx = v2$iv$ivxx;
      bits$iv$iv$ivx = 0;
      $i$f$floatFromBitsxx = (int)(value$iv$ivxx >> 32);
      int $i$f$floatFromBitsxxx = 0;
      float var136 = Float.intBitsToFloat($i$f$floatFromBitsxx);
      var138/* $VF was: $i$f$getY-impl */ = 0;
      float var142 = var132;
      float val2$iv$ivxxx = var136;
      $i$f$unpackFloat2x = 0;
      long v1$iv$ivxx = Float.floatToRawIntBits(var142);
      long v2$iv$ivxxx = Float.floatToRawIntBits(val2$iv$ivxxx);
      long across = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxx << 32 | v2$iv$ivxxx & 4294967295L);
      float headAt = 0.84F;
      v2$iv$ivxx = Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(pivotx, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(alongx, radius * 0.13F));
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, shade, radius * 0.072F, Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(v2$iv$ivxx, drop), 0.0F, null, null, 0, 120, null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, darkSteel, radius * 0.072F, v2$iv$ivxx, 0.0F, null, null, 0, 120, null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, midSteel, radius * 0.046F, v2$iv$ivxx, 0.0F, null, null, 0, 120, null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.16F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         radius * 0.072F,
         v2$iv$ivxx,
         0.0F,
         new Stroke(radius * 0.006F, 0.0F, 0, 0, null, 30, null),
         null,
         0,
         104,
         null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, shade, radius * 0.088F, Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(pivotx, drop), 0.0F, null, null, 0, 120, null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, ColorKt.Color(4280492838L), radius * 0.084F, pivotx, 0.0F, null, null, 0, 120, null
      );
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */($this$Canvas, steel, radius * 0.06F, pivotx, 0.0F, null, null, 0, 120, null);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, ColorKt.Color(4279111184L), radius * 0.024F, pivotx, 0.0F, null, null, 0, 120, null
      );
      long var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null
      );
      value$iv$ivx = pivotx;
      $i$f$unpackFloat2x = 0;
      long value$iv$ivxxx = value$iv$ivx;
      $i$f$floatFromBitsxxx = 0;
      int bits$iv$iv$ivxx = (int)(value$iv$ivxxx >> 32);
      int $i$f$floatFromBitsxxxx = 0;
      float var144 = Float.intBitsToFloat(bits$iv$iv$ivxx) - radius * 0.06F;
      value$iv$ivxx = pivotx;
      bits$iv$iv$ivx = 0;
      long value$iv$ivxxxx = value$iv$ivxx;
      bits$iv$iv$ivxx = 0;
      $i$f$floatFromBitsxxxx = (int)(value$iv$ivxxxx & 4294967295L);
      int $i$f$floatFromBitsxxxxx = 0;
      float y$ivxxx = Float.intBitsToFloat($i$f$floatFromBitsxxxx) - radius * 0.06F;
      $i$f$unpackFloat2x = 0;
      float var162 = var144;
      float val2$iv$ivxxxx = y$ivxxx;
      $i$f$floatFromBitsxxx = 0;
      long v1$iv$ivxxx = Float.floatToRawIntBits(var162);
      long v2$iv$ivxxxx = Float.floatToRawIntBits(val2$iv$ivxxxx);
      long var10005 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxx << 32 | v2$iv$ivxxxx & 4294967295L);
      float var145 = radius * 0.12F;
      float height$iv = radius * 0.12F;
      $i$f$unpackFloat2x = 0;
      float var163 = var145;
      float val2$iv$ivxxxxx = height$iv;
      $i$f$floatFromBitsxxx = 0;
      long v1$iv$ivxxxx = Float.floatToRawIntBits(var163);
      long v2$iv$ivxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxx);
      DrawScope.drawArc_yD3GUKo$default/* $VF was: drawArc-yD3GUKo$default */(
         $this$Canvas,
         var10001,
         195.0F,
         150.0F,
         false,
         var10005,
         Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxx << 32 | v2$iv$ivxxxxx & 4294967295L),
         0.0F,
         new Stroke(radius * 0.008F, 0.0F, 0, 0, null, 30, null),
         null,
         0,
         832,
         null
      );
      float lever = TurntableDeck$lambda$0($laidDown$delegate) > 0.5F ? 1.0F : 0.0F;
      value$iv$ivxx = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(pivotx, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(across, radius * 0.02F));
      long leverTip = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(pivotx, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(across, radius * (0.02F + 0.11F * lever))),
         Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(alongx, radius * 0.03F)
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         shade,
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(value$iv$ivxx, drop),
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(leverTip, drop),
         radius * 0.022F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         midSteel,
         value$iv$ivxx,
         leverTip,
         radius * 0.012F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      long leverRun = Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(leverTip, value$iv$ivxx);
      long leverAlong = Offset.getDistance_impl/* $VF was: getDistance-impl */(leverRun) == 0.0F
         ? across
         : Offset.div_tuRUvjQ/* $VF was: div-tuRUvjQ */(leverRun, Offset.getDistance_impl/* $VF was: getDistance-impl */(leverRun));
      long var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = leverAlong;
      int var47/* $VF was: $i$f$getY-implx */ = 0;
      long value$iv$ivxxxxx = var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */;
      int $i$f$unpackFloat2xx = 0;
      int bits$iv$iv$ivxxx = (int)(value$iv$ivxxxxx & 4294967295L);
      int $i$f$floatFromBitsxxxxxx = 0;
      float var181 = -Float.intBitsToFloat(bits$iv$iv$ivxxx);
      long var46/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxx */ = leverAlong;
      int var186/* $VF was: $i$f$getX-implx */ = 0;
      long value$iv$ivxxxxxx = var46/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxx */;
      bits$iv$iv$ivxxx = 0;
      $i$f$floatFromBitsxxxxxx = (int)(value$iv$ivxxxxxx >> 32);
      int $i$f$floatFromBitsxxxxxxx = 0;
      float var183 = Float.intBitsToFloat($i$f$floatFromBitsxxxxxx);
      var47/* $VF was: $i$f$getY-implx */ = 0;
      float var187 = var181;
      float val2$iv$ivxxxxxx = var183;
      $i$f$unpackFloat2xx = 0;
      long v1$iv$ivxxxxx = Float.floatToRawIntBits(var187);
      long v2$iv$ivxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxx);
      long gripAcross = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxx << 32 | v2$iv$ivxxxxxx & 4294967295L);
      var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
         leverTip, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(leverAlong, radius * 0.008F)
      );
      float gripHalf = radius * 0.024F;
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         shade,
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
            Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
               var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf)
            ),
            drop
         ),
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
            Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
               var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf)
            ),
            drop
         ),
         radius * 0.026F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         ColorKt.Color(4280690219L),
         Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
            var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf)
         ),
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
            var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */, Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf)
         ),
         radius * 0.024F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         Offset.minus_MK_Hz9U/* $VF was: minus-MK-Hz9U */(
            var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */,
            Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf * 0.55F)
         ),
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
            var45/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */,
            Offset.times_tuRUvjQ/* $VF was: times-tuRUvjQ */(gripAcross, gripHalf * 0.55F)
         ),
         radius * 0.006F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         shade,
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(pivotx, drop),
         Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(TurntableDeck$lambda$1$0$onArm$default(pivotx, reachx, across, radius, headAt, 0.0F, 32, null), drop),
         radius * 0.03F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         darkSteel,
         pivotx,
         TurntableDeck$lambda$1$0$onArm$default(pivotx, reachx, across, radius, headAt, 0.0F, 32, null),
         radius * 0.026F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         steel,
         pivotx,
         TurntableDeck$lambda$1$0$onArm$default(pivotx, reachx, across, radius, headAt, 0.0F, 32, null),
         radius * 0.016F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         TurntableDeck$lambda$1$0$onArm(pivotx, reachx, across, radius, 0.08F, 0.005F),
         TurntableDeck$lambda$1$0$onArm(pivotx, reachx, across, radius, headAt, 0.004F),
         radius * 0.004F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         midSteel,
         TurntableDeck$lambda$1$0$onArm(pivotx, reachx, across, radius, 0.12F, -0.009F),
         TurntableDeck$lambda$1$0$onArm(pivotx, reachx, across, radius, headAt, -0.007F),
         radius * 0.005F,
         StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      value$iv$ivxxxxxx = alongx;
      bits$iv$iv$ivxxx = 0;
      long value$iv$ivxxxxxxx = value$iv$ivxxxxxx;
      int $i$f$unpackFloat2xxx = 0;
      int bits$iv$iv$ivxxxx = (int)(value$iv$ivxxxxxxx & 4294967295L);
      int $i$f$floatFromBitsxxxxxxxx = 0;
      float var191 = Float.intBitsToFloat(bits$iv$iv$ivxxxx);
      long var194/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxx */ = alongx;
      $i$f$floatFromBitsxxxxxx = 0;
      long value$iv$ivxxxxxxxx = var194/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxx */;
      bits$iv$iv$ivxxxx = 0;
      $i$f$floatFromBitsxxxxxxxx = (int)(value$iv$ivxxxxxxxx >> 32);
      int $i$f$floatFromBitsxxxxxxxxx = 0;
      float var195 = Float.intBitsToFloat($i$f$floatFromBitsxxxxxxxx);
      float heading = (float)Math.atan2(var191, var195) * (float) (180.0 / Math.PI) + 14.0F;
      float shellLength = radius * 0.19F;
      float shellWidth = radius * 0.084F;
      DrawScope var200 = $this$Canvas;
      long var204/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxx */ = tip;
      $i$f$unpackFloat2xxx = 0;
      long value$iv$ivxxxxxxxxx = var204/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxx */;
      $i$f$floatFromBitsxxxxxxxxx = 0;
      int bits$iv$iv$ivxxxxx = (int)(value$iv$ivxxxxxxxxx >> 32);
      int $i$f$floatFromBitsxxxxxxxxxx = 0;
      float var205 = Float.intBitsToFloat(bits$iv$iv$ivxxxxx);
      long var208/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxx */ = tip;
      bits$iv$iv$ivxxxx = 0;
      long value$iv$ivxxxxxxxxxx = var208/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxx */;
      bits$iv$iv$ivxxxxx = 0;
      $i$f$floatFromBitsxxxxxxxxxx = (int)(value$iv$ivxxxxxxxxxx & 4294967295L);
      int $i$f$floatFromBitsxxxxxxxxxxx = 0;
      float var209 = Float.intBitsToFloat($i$f$floatFromBitsxxxxxxxxxx);
      $i$f$unpackFloat2xxx = 0;
      var200.getDrawContext().getTransform().translate(var205, var209);

      try {
         DrawScope $this$TurntableDeck_u24lambda_u241_u240_u240 = var200;
         $i$f$floatFromBitsxxxxxxxx = 0;
         DrawScope var220 = $this$TurntableDeck_u24lambda_u241_u240_u240;
         float var222 = heading;
         long var224/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-pivot$0$iv */ = Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */();
         int var61/* $VF was: $i$f$rotate-Rg1IO4c */ = 0;
         DrawScope $this$withTransform$iv$iv = var220;
         int $i$f$withTransform = 0;
         DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
         int var65/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$iv */ = 0;
         long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

         try {
            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            int var69/* $VF was: $i$a$-withTransform-DrawScopeKt$rotate$1$iv */ = 0;
            $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate_Uv8p0NA/* $VF was: rotate-Uv8p0NA */(
               var222, var224/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-pivot$0$iv */
            );
            DrawScope $this$TurntableDeck_u24lambda_u241_u240_u240_u240 = $this$withTransform$iv$iv;
            int var71/* $VF was: $i$a$-rotate-Rg1IO4c-PlayerTurntableKt$TurntableDeck$1$1$1$1 */ = 0;
            float var10002 = -shellLength;
            long var72/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxxx */ = drop;
            int var74/* $VF was: $i$f$getX-implxx */ = 0;
            long value$iv$ivxxxxxxxxxxx = var72/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxxx */;
            int $i$f$unpackFloat1x = 0;
            int bits$iv$iv$ivxxxxxx = (int)(value$iv$ivxxxxxxxxxxx >> 32);
            int $i$f$floatFromBitsxxxxxxxxxxxx = 0;
            float x$iv = var10002 + Float.intBitsToFloat(bits$iv$iv$ivxxxxxx);
            var10002 = -shellWidth / 2.0F;
            long var81/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxxxx */ = drop;
            int var83/* $VF was: $i$f$getY-implxx */ = 0;
            long value$iv$ivxxxxxxxxxxxx = var81/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivxxxxxxx */;
            bits$iv$iv$ivxxxxxx = 0;
            $i$f$floatFromBitsxxxxxxxxxxxx = (int)(value$iv$ivxxxxxxxxxxxx & 4294967295L);
            int $i$f$floatFromBitsxxxxxxxxxxxxx = 0;
            float y$ivxxxx = var10002 + Float.intBitsToFloat($i$f$floatFromBitsxxxxxxxxxxxx);
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var307 = x$iv;
            float val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            long v1$iv$ivxxxxxx = Float.floatToRawIntBits(var307);
            long v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var447 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = shellLength;
            y$ivxxxx = shellWidth;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var308 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var308);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.022F;
            y$ivxxxx = x$iv;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var309 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var309);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               shade,
               var447,
               var10003,
               CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               null,
               0.0F,
               null,
               0,
               240,
               null
            );
            var10001 = ColorKt.Color(4279835165L);
            x$iv = -shellLength;
            y$ivxxxx = -shellWidth / 2.0F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var310 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var310);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var448 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = shellLength;
            y$ivxxxx = shellWidth;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var311 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var311);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.022F;
            y$ivxxxx = x$iv;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var312 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var312);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var448,
               var10003,
               CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               null,
               0.0F,
               null,
               0,
               240,
               null
            );
            var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.28F, 0.0F, 0.0F, 0.0F, 14, null
            );
            x$iv = -shellLength;
            y$ivxxxx = -shellWidth / 2.0F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var313 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var313);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var449 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = shellLength;
            y$ivxxxx = shellWidth;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var314 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var314);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.022F;
            y$ivxxxx = x$iv;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var315 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var315);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var449,
               var10003,
               CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               new Stroke(radius * 0.005F, 0.0F, 0, 0, null, 30, null),
               0.0F,
               null,
               0,
               224,
               null
            );
            x$iv = -shellLength;
            y$ivxxxx = -shellWidth / 2.0F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var316 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var316);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var450 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.026F;
            y$ivxxxx = shellWidth;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var317 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var317);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               midSteel,
               var450,
               Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               0L,
               null,
               0.0F,
               null,
               0,
               248,
               null
            );
            var10001 = ColorKt.Color(4283190868L);
            x$iv = -shellLength + radius * 0.035F;
            y$ivxxxx = -shellWidth * 0.28F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var318 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var318);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var451 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = shellLength * 0.55F;
            y$ivxxxx = shellWidth * 0.56F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var319 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var319);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.01F;
            y$ivxxxx = x$iv;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var320 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var320);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var451,
               var10003,
               CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               null,
               0.0F,
               null,
               0,
               240,
               null
            );
            var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.38F, 0.0F, 0.0F, 0.0F, 14, null
            );
            x$iv = -shellLength + radius * 0.04F;
            y$ivxxxx = -shellWidth * 0.22F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var321 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var321);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var452 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = -shellLength + radius * 0.135F;
            y$ivxxxx = -shellWidth * 0.22F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var322 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var322);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var452,
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               radius * 0.004F,
               StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
               null,
               0.0F,
               null,
               0,
               480,
               null
            );
            x$iv = -radius * 0.055F;
            y$ivxxxx = -shellWidth * 0.42F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var323 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var323);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var453 = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L), drop
            );
            x$iv = -radius * 0.012F;
            y$ivxxxx = -radius * 0.105F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var324 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var324);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               shade,
               var453,
               Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
                  Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L), drop
               ),
               radius * 0.02F,
               StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
               null,
               0.0F,
               null,
               0,
               480,
               null
            );
            x$iv = -radius * 0.055F;
            y$ivxxxx = -shellWidth * 0.42F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var325 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var325);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var454 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = -radius * 0.012F;
            y$ivxxxx = -radius * 0.105F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var326 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var326);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               steel,
               var454,
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               radius * 0.014F,
               StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
               null,
               0.0F,
               null,
               0,
               480,
               null
            );
            var10001 = ColorKt.Color(4292401629L);
            var10002 = radius * 0.017F;
            x$iv = -radius * 0.012F;
            y$ivxxxx = -radius * 0.105F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var327 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var327);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var10002,
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            var10001 = ColorKt.Color(4281546042L);
            x$iv = -radius * 0.07F;
            y$ivxxxx = -radius * 0.018F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var328 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var328);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var456 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.055F;
            y$ivxxxx = radius * 0.062F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var329 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var329);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.012F;
            y$ivxxxx = x$iv;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var330 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var330);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var456,
               var10003,
               CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               null,
               0.0F,
               null,
               0,
               240,
               null
            );
            var10001 = ColorKt.Color(4291414993L);
            x$iv = -radius * 0.018F;
            y$ivxxxx = radius * 0.02F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var331 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var331);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            long var457 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L);
            x$iv = radius * 0.002F;
            y$ivxxxx = radius * 0.012F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var332 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var332);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var457,
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               radius * 0.007F,
               StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
               null,
               0.0F,
               null,
               0,
               480,
               null
            );
            var10001 = ColorKt.Color(4294111988L);
            var10002 = radius * 0.012F;
            x$iv = radius * 0.004F;
            y$ivxxxx = radius * 0.012F;
            var74/* $VF was: $i$f$getX-implxx */ = 0;
            float var333 = x$iv;
            val2$iv$ivxxxxxxx = y$ivxxxx;
            $i$f$unpackFloat1x = 0;
            v1$iv$ivxxxxxx = Float.floatToRawIntBits(var333);
            v2$iv$ivxxxxxxx = Float.floatToRawIntBits(val2$iv$ivxxxxxxx);
            DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
               $this$TurntableDeck_u24lambda_u241_u240_u240_u240,
               var10001,
               var10002,
               Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$ivxxxxxxx & 4294967295L),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
         } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
         }
      } finally {
         var200.getDrawContext().getTransform().translate(-var205, -var209);
      }

      return Unit.INSTANCE;
   }

   private static final float TurntableDeck$lambda$0(State<Float> $laidDown$delegate) {
      State $this$getValue$iv = $laidDown$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit TurntableDeck$lambda$2(boolean $isPlaying, boolean $reduceAnimation, int $$changed, Composer $composer, int $force) {
      TurntableDeck($isPlaying, $reduceAnimation, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
