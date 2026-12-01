package com.music.bitchord.ui.components;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000P\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\u001a!\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a)\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u001c\u001a2\u0010\u001d\u001a\u00020\n*\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\u0007\u001a\r\u0010#\u001a\u00020\nH\u0003¢\u0006\u0002\u0010$\u001a\n\u0010%\u001a\u00020\n*\u00020\u001e\u001a\r\u0010&\u001a\u00020\nH\u0003¢\u0006\u0002\u0010$\u001a\r\u0010'\u001a\u00020\nH\u0003¢\u0006\u0002\u0010$\u001a\n\u0010(\u001a\u00020\n*\u00020\u001e\u001a-\u0010)\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010*\u001a\u00020\u00132\b\b\u0002\u0010+\u001a\u00020\u0013H\u0007¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010.\u001a\u00020\n*\u00020\u001e2\b\b\u0002\u0010/\u001a\u00020\u00012\b\b\u0002\u00100\u001a\u00020\u001b\u001a\n\u00101\u001a\u00020\n*\u00020\u001e\u001a\u0017\u00102\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u00103\u001a\n\u00104\u001a\u00020\n*\u00020\u001e\u001a\u0015\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\u001bH\u0003¢\u0006\u0002\u00107\u001a\u0012\u00108\u001a\u00020\n*\u00020\u001e2\u0006\u00106\u001a\u00020\u001b\u001a\u0015\u00109\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010:\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;",
   d2 = {
         "SHIMMER_PERIOD_MS",
         "",
         "BlockShape",
         "Landroidx/compose/foundation/shape/RoundedCornerShape;",
         "LineShape",
         "TitleWidths",
         "",
         "",
         "SubtitleWidths",
         "ShimmerBox",
         "",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "shape",
         "Landroidx/compose/ui/graphics/Shape;",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V",
         "SkeletonLine",
         "fraction",
         "height",
         "Landroidx/compose/ui/unit/Dp;",
         "SkeletonLine-uFdPcIQ",
         "(FFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "SectionHeaderSkeleton",
         "index",
         "(ILandroidx/compose/runtime/Composer;II)V",
         "SongRowSkeleton",
         "circular",
         "",
         "(IZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "songListSkeleton",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "count",
         "keyPrefix",
         "",
         "alpha",
         "HeroShelfSkeleton",
         "(Landroidx/compose/runtime/Composer;I)V",
         "recentlyPlayedSkeleton",
         "MadeForYouShelfSkeleton",
         "LandscapeShelfSkeleton",
         "homeFeedSkeleton",
         "ShelfSkeleton",
         "cardWidth",
         "cardCorner",
         "ShelfSkeleton-WMci_g0",
         "(IFFLandroidx/compose/runtime/Composer;II)V",
         "feedSkeleton",
         "shelves",
         "firstIsHero",
         "feedMoreSkeleton",
         "ReplayCardRowSkeleton",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "librarySkeleton",
         "DetailActionsSkeleton",
         "isArtist",
         "(ZLandroidx/compose/runtime/Composer;I)V",
         "detailSkeleton",
         "CompactSongRowSkeleton",
         "(ILandroidx/compose/runtime/Composer;I)V",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nSkeletons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Skeletons.kt\ncom/music/bitchord/ui/components/SkeletonsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,405:1\n1128#2,6:406\n1128#2,6:674\n1128#2,6:686\n1128#2,6:817\n122#3:412\n122#3:445\n122#3:450\n122#3:483\n122#3:484\n122#3:517\n122#3:518\n122#3:519\n122#3:528\n122#3:565\n122#3:602\n122#3:639\n122#3:640\n122#3:673\n122#3:684\n122#3:685\n122#3:692\n122#3:694\n122#3:726\n122#3:727\n122#3:728\n122#3:733\n122#3:766\n122#3:767\n122#3:800\n122#3:801\n122#3:802\n122#3:891\n122#3:892\n122#3:893\n122#3:894\n122#3:899\n122#3:900\n87#4:413\n84#4,9:414\n94#4:449\n87#4:485\n84#4,9:486\n94#4:523\n87#4:529\n84#4,9:530\n94#4:564\n87#4:566\n84#4,9:567\n94#4:601\n87#4:603\n84#4,9:604\n94#4:638\n87#4:641\n84#4,9:642\n94#4:683\n87#4:768\n84#4,9:769\n94#4:806\n87#4:859\n84#4,9:860\n94#4:898\n81#5,6:423\n88#5,6:438\n96#5:448\n81#5,6:461\n88#5,6:476\n81#5,6:495\n88#5,6:510\n96#5:522\n96#5:526\n81#5,6:539\n88#5,6:554\n96#5:563\n81#5,6:576\n88#5,6:591\n96#5:600\n81#5,6:613\n88#5,6:628\n96#5:637\n81#5,6:651\n88#5,6:666\n96#5:682\n81#5,6:704\n88#5,6:719\n96#5:731\n81#5,6:744\n88#5,6:759\n81#5,6:778\n88#5,6:793\n96#5:805\n96#5:809\n81#5,6:833\n88#5,6:848\n96#5:857\n81#5,6:869\n88#5,6:884\n96#5:897\n391#6,9:429\n400#6:444\n401#6,2:446\n391#6,9:467\n400#6:482\n391#6,9:501\n400#6:516\n401#6,2:520\n401#6,2:524\n391#6,9:545\n400#6,3:560\n391#6,9:582\n400#6,3:597\n391#6,9:619\n400#6,3:634\n391#6,9:657\n400#6:672\n401#6,2:680\n391#6,9:710\n400#6:725\n401#6,2:729\n391#6,9:750\n400#6:765\n391#6,9:784\n400#6:799\n401#6,2:803\n401#6,2:807\n391#6,9:839\n400#6,3:854\n391#6,9:875\n400#6:890\n401#6,2:895\n99#7:451\n96#7,9:452\n106#7:527\n99#7:695\n97#7,8:696\n106#7:732\n99#7:734\n96#7,9:735\n106#7:810\n49#8:693\n57#9:811\n57#9:814\n60#10:812\n60#10:815\n22#11:813\n22#11:816\n70#12:823\n67#12,9:824\n77#12:858\n*S KotlinDebug\n*F\n+ 1 Skeletons.kt\ncom/music/bitchord/ui/components/SkeletonsKt\n*L\n75#1:406,6\n256#1:674,6\n304#1:686,6\n141#1:817,6\n106#1:412\n107#1:445\n120#1:450\n123#1:483\n124#1:484\n126#1:517\n127#1:518\n128#1:519\n156#1:528\n184#1:565\n211#1:602\n249#1:639\n250#1:640\n254#1:673\n300#1:684\n302#1:685\n329#1:692\n330#1:694\n332#1:726\n333#1:727\n335#1:728\n393#1:733\n396#1:766\n397#1:767\n399#1:800\n400#1:801\n401#1:802\n263#1:891\n264#1:892\n265#1:893\n266#1:894\n46#1:899\n47#1:900\n106#1:413\n106#1:414,9\n106#1:449\n125#1:485\n125#1:486,9\n125#1:523\n156#1:529\n156#1:530,9\n156#1:564\n184#1:566\n184#1:567,9\n184#1:601\n211#1:603\n211#1:604,9\n211#1:638\n250#1:641\n250#1:642,9\n250#1:683\n398#1:768\n398#1:769,9\n398#1:806\n258#1:859\n258#1:860,9\n258#1:898\n106#1:423,6\n106#1:438,6\n106#1:448\n117#1:461,6\n117#1:476,6\n125#1:495,6\n125#1:510,6\n125#1:522\n117#1:526\n156#1:539,6\n156#1:554,6\n156#1:563\n184#1:576,6\n184#1:591,6\n184#1:600\n211#1:613,6\n211#1:628,6\n211#1:637\n250#1:651,6\n250#1:666,6\n250#1:682\n324#1:704,6\n324#1:719,6\n324#1:731\n392#1:744,6\n392#1:759,6\n398#1:778,6\n398#1:793,6\n398#1:805\n392#1:809\n141#1:833,6\n141#1:848,6\n141#1:857\n258#1:869,6\n258#1:884,6\n258#1:897\n106#1:429,9\n106#1:444\n106#1:446,2\n117#1:467,9\n117#1:482\n125#1:501,9\n125#1:516\n125#1:520,2\n117#1:524,2\n156#1:545,9\n156#1:560,3\n184#1:582,9\n184#1:597,3\n211#1:619,9\n211#1:634,3\n250#1:657,9\n250#1:672\n250#1:680,2\n324#1:710,9\n324#1:725\n324#1:729,2\n392#1:750,9\n392#1:765\n398#1:784,9\n398#1:799\n398#1:803,2\n392#1:807,2\n141#1:839,9\n141#1:854,3\n258#1:875,9\n258#1:890\n258#1:895,2\n117#1:451\n117#1:452,9\n117#1:527\n324#1:695\n324#1:696,8\n324#1:732\n392#1:734\n392#1:735,9\n392#1:810\n329#1:693\n79#1:811\n80#1:814\n79#1:812\n80#1:815\n79#1:813\n80#1:816\n141#1:823\n141#1:824,9\n141#1:858\n*E\n"
)
public final class SkeletonsKt {
   private static final int SHIMMER_PERIOD_MS = 1400;
   @NotNull
   private static final RoundedCornerShape BlockShape;
   @NotNull
   private static final RoundedCornerShape LineShape;
   @NotNull
   private static final List<Float> TitleWidths;
   @NotNull
   private static final List<Float> SubtitleWidths;

   @FunctionKeyMeta(key = 25643289, startOffset = 2574, endOffset = 3799)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ShimmerBox(@Nullable Modifier modifier, @Nullable Shape shape, @Nullable Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(25643289);
      ComposerKt.sourceInformation(
         $composer, "C(ShimmerBox)N(modifier,shape)61@2678L11,62@2739L11,65@2842L46,65@2889L190,74@3158L632,71@3084L713:Skeletons.kt#3tkdi1"
      );
      int $dirty = $changed;
      if ((var4 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(modifier) ? 4 : 2;
      }

      if ((var4 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(shape) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 1) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var4 & 2) != 0) {
            shape = BlockShape;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(25643289, $dirty, -1, "com.music.bitchord.ui.components.ShimmerBox (Skeletons.kt:60)");
         }

         long base = MaterialTheme.INSTANCE
            .getColorScheme($composer, MaterialTheme.$stable)
            .getSurfaceVariant_0d7_KjU/* $VF was: getSurfaceVariant-0d7_KjU */();
         long highlight = ColorKt.compositeOver__OWjLjI/* $VF was: compositeOver--OWjLjI */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */(),
               0.16F,
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            ),
            base
         );
         State sweep = InfiniteTransitionKt.animateFloat(
            InfiniteTransitionKt.rememberInfiniteTransition("skeleton", $composer, 6, 0),
            0.0F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable_9IiC70o$default/* $VF was: infiniteRepeatable-9IiC70o$default */(
               AnimationSpecKt.tween$default(1400, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null
            ),
            "sweep",
            $composer,
            25008 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9,
            0
         );
         Modifier var10000 = ClipKt.clip(modifier, shape);
         ComposerKt.sourceInformationMarkerStart($composer, -1126583727, "CC(remember):Skeletons.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(sweep) | $composer.changed(base) | $composer.changed(highlight);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var22;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var22 = (Function1)it$iv;
         } else {
            Modifier var19 = var10000;
            int var17/* $VF was: $i$a$-cache-SkeletonsKt$ShimmerBox$1 */ = 0;
            var22 = SkeletonsKt::ShimmerBox$lambda$0$0;
            var10000 = var19;
            Object value$iv = var22;
            $this$cache$iv.updateRememberedValue(value$iv);
            var22 = (Function1)value$iv;
         }

         Function1 var11 = var22;
         ComposerKt.sourceInformationMarkerEnd($composer);
         BoxKt.Box(DrawModifierKt.drawWithCache(var10000, var11), $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var21 = $composer.endRestartGroup();
      if (var21 != null) {
         var21.updateScope(SkeletonsKt::ShimmerBox$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1222534091, startOffset = 3899, endOffset = 4095)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
      float fraction, float height, Modifier modifier, Composer $composer, int $changed, int var5
   ) {
      $composer = $composer.startRestartGroup(1222534091);
      ComposerKt.sourceInformation($composer, "C(SkeletonLine)N(fraction,height:c#ui.unit.Dp,modifier)93@3982L111:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(fraction) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(height) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1222534091, $dirty, -1, "com.music.bitchord.ui.components.SkeletonLine (Skeletons.kt:92)");
         }

         ShimmerBox(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth(modifier, fraction), height), LineShape, $composer, 48, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(SkeletonsKt::SkeletonLine_uFdPcIQ$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -516871659, startOffset = 4285, endOffset = 4505)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SectionHeaderSkeleton(int index, Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(-516871659);
      ComposerKt.sourceInformation($composer, "C(SectionHeaderSkeleton)N(index)105@4333L170:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if ((var3 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(index) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if ((var3 & 1) != 0) {
            index = 0;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-516871659, $dirty, -1, "com.music.bitchord.ui.components.SectionHeaderSkeleton (Skeletons.kt:104)");
         }

         Modifier var10000 = Modifier.Companion;
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         Modifier var36 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var36;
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
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$SectionHeaderSkeleton_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-SkeletonsKt$SectionHeaderSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -859845213, "C106@4412L85:Skeletons.kt#3tkdi1");
         float var38 = TitleWidths.get(index % TitleWidths.size()).floatValue() * 0.7F;
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var38, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), null, $composerx, 48, 4
         );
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

      ScopeUpdateScope var39 = $composer.endRestartGroup();
      if (var39 != null) {
         var39.updateScope(SkeletonsKt::SectionHeaderSkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 409096985, startOffset = 4683, endOffset = 5394)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SongRowSkeleton(int index, boolean circular, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(409096985);
      ComposerKt.sourceInformation($composer, "C(SongRowSkeleton)N(index,circular,modifier)116@4783L609:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(index) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(circular) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 1) != 0) {
            index = 0;
         }

         if ((var5 & 2) != 0) {
            circular = false;
         }

         if ((var5 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(409096985, $dirty, -1, "com.music.bitchord.ui.components.SongRowSkeleton (Skeletons.kt:115)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var66 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var66;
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
         int var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$SongRowSkeleton_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-SkeletonsKt$SongRowSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 688262009, "C122@4981L89,123@5079L29,124@5117L269:Skeletons.kt#3tkdi1");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 52;
         int $i$f$getDpx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         RoundedCornerShape var85;
         if (circular) {
            var85 = RoundedCornerShapeKt.getCircleShape();
         } else {
            $this$dp$ivx = 8;
            $i$f$getDpx = 0;
            var85 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         ShimmerBox(var10000, var85, $composerx, 6, 0);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 14;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var70 = RowScope.weight$default($this$SongRowSkeleton_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var70;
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
         int var55/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$SongRowSkeleton_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-SkeletonsKt$SongRowSkeleton$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -342882133, "C125@5159L78,126@5250L29,127@5292L84:Skeletons.kt#3tkdi1");
         float var81 = TitleWidths.get(index % TitleWidths.size()).floatValue();
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var81, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, $composerxx, 48, 4
         );
         var10000 = Modifier.Companion;
         $this$dp$ivxx = 7;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
         );
         float var83 = SubtitleWidths.get(index % SubtitleWidths.size()).floatValue();
         $this$dp$ivxx = 11;
         $i$f$getDpxx = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var83, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, $composerxx, 48, 4
         );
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

      ScopeUpdateScope var84 = $composer.endRestartGroup();
      if (var84 != null) {
         var84.updateScope(SkeletonsKt::SongRowSkeleton$lambda$1);
      }
   }

   public static final void songListSkeleton(@NotNull LazyListScope $this$songListSkeleton, int count, @NotNull String keyPrefix, boolean circular, float alpha) {
      Intrinsics.checkNotNullParameter($this$songListSkeleton, "<this>");
      Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
      LazyListScope.items$default(
         $this$songListSkeleton,
         count,
         SkeletonsKt::songListSkeleton$lambda$0,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1339366673, true, SkeletonsKt::songListSkeleton$lambda$1),
         4,
         null
      );
   }

   @FunctionKeyMeta(key = -1568302506, startOffset = 6180, endOffset = 6869)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void HeroShelfSkeleton(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1568302506);
      ComposerKt.sourceInformation($composer, "C(HeroShelfSkeleton)155@6210L657:Skeletons.kt#3tkdi1");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1568302506, $changed, -1, "com.music.bitchord.ui.components.HeroShelfSkeleton (Skeletons.kt:154)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var31 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var31;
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
         int var22/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var25/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$HeroShelfSkeleton_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var29/* $VF was: $i$a$-Column-SkeletonsKt$HeroShelfSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1701601739, "C156@6261L23,157@6293L568:Skeletons.kt#3tkdi1");
         SectionHeaderSkeleton(0, $composerx, 0, 1);
         BoxWithConstraintsKt.BoxWithConstraints(
            null, null, false, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$1833160202$sharedUi(), $composerx, 3072, 7
         );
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

      ScopeUpdateScope var33 = $composer.endRestartGroup();
      if (var33 != null) {
         var33.updateScope(SkeletonsKt::HeroShelfSkeleton$lambda$1);
      }
   }

   public static final void recentlyPlayedSkeleton(@NotNull LazyListScope $this$recentlyPlayedSkeleton) {
      Intrinsics.checkNotNullParameter($this$recentlyPlayedSkeleton, "<this>");
      LazyListScope.item$default(
         $this$recentlyPlayedSkeleton, "skeleton:recently-played", null, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$1776764804$sharedUi(), 2, null
      );
   }

   @FunctionKeyMeta(key = -100302169, startOffset = 7177, endOffset = 8100)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MadeForYouShelfSkeleton(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-100302169);
      ComposerKt.sourceInformation($composer, "C(MadeForYouShelfSkeleton)183@7213L885:Skeletons.kt#3tkdi1");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-100302169, $changed, -1, "com.music.bitchord.ui.components.MadeForYouShelfSkeleton (Skeletons.kt:182)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var31 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var31;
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
         int var22/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var25/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$MadeForYouShelfSkeleton_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var29/* $VF was: $i$a$-Column-SkeletonsKt$MadeForYouShelfSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1997490442, "C184@7264L23,185@7296L796:Skeletons.kt#3tkdi1");
         SectionHeaderSkeleton(0, $composerx, 0, 1);
         BoxWithConstraintsKt.BoxWithConstraints(
            null, null, false, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$1307778907$sharedUi(), $composerx, 3072, 7
         );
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

      ScopeUpdateScope var33 = $composer.endRestartGroup();
      if (var33 != null) {
         var33.updateScope(SkeletonsKt::MadeForYouShelfSkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 991578171, startOffset = 8194, endOffset = 9117)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LandscapeShelfSkeleton(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(991578171);
      ComposerKt.sourceInformation($composer, "C(LandscapeShelfSkeleton)210@8229L886:Skeletons.kt#3tkdi1");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(991578171, $changed, -1, "com.music.bitchord.ui.components.LandscapeShelfSkeleton (Skeletons.kt:209)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var31 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var31;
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
         int var22/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var25/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LandscapeShelfSkeleton_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var29/* $VF was: $i$a$-Column-SkeletonsKt$LandscapeShelfSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1849670229, "C211@8280L23,212@8312L797:Skeletons.kt#3tkdi1");
         SectionHeaderSkeleton(0, $composerx, 0, 1);
         BoxWithConstraintsKt.BoxWithConstraints(
            null,
            null,
            false,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1318304505$sharedUi/* $VF was: getLambda$-1318304505$sharedUi */(),
            $composerx,
            3072,
            7
         );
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

      ScopeUpdateScope var33 = $composer.endRestartGroup();
      if (var33 != null) {
         var33.updateScope(SkeletonsKt::LandscapeShelfSkeleton$lambda$1);
      }
   }

   public static final void homeFeedSkeleton(@NotNull LazyListScope $this$homeFeedSkeleton) {
      Intrinsics.checkNotNullParameter($this$homeFeedSkeleton, "<this>");
      LazyListScope.item$default(
         $this$homeFeedSkeleton,
         "skeleton:home:recents",
         null,
         ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1844636414$sharedUi/* $VF was: getLambda$-1844636414$sharedUi */(),
         2,
         null
      );
      LazyListScope.item$default(
         $this$homeFeedSkeleton, "skeleton:home:albums-singles", null, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$2072370233$sharedUi(), 2, null
      );
      LazyListScope.item$default(
         $this$homeFeedSkeleton,
         "skeleton:home:square-1",
         null,
         ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1422061510$sharedUi/* $VF was: getLambda$-1422061510$sharedUi */(),
         2,
         null
      );
      LazyListScope.item$default(
         $this$homeFeedSkeleton,
         "skeleton:home:square-2",
         null,
         ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_621525957$sharedUi/* $VF was: getLambda$-621525957$sharedUi */(),
         2,
         null
      );
   }

   @FunctionKeyMeta(key = 879331693, startOffset = 9712, endOffset = 10732)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ShelfSkeleton_WMci_g0/* $VF was: ShelfSkeleton-WMci_g0 */(
      int index, float cardWidth, float cardCorner, @Nullable Composer $composer, int $changed, int var5
   ) {
      $composer = $composer.startRestartGroup(879331693);
      ComposerKt.sourceInformation($composer, "C(ShelfSkeleton)N(index,cardWidth:c#ui.unit.Dp,cardCorner:c#ui.unit.Dp)249@9810L920:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(index) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(cardWidth) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(cardCorner) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 1) != 0) {
            index = 0;
         }

         if ((var5 & 2) != 0) {
            cardWidth = CommonKt.getSHELF_CARD_WIDTH();
         }

         if ((var5 & 4) != 0) {
            int $this$dp$iv = 12;
            int $i$f$getDp = 0;
            cardCorner = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(879331693, $dirty, -1, "com.music.bitchord.ui.components.ShelfSkeleton (Skeletons.kt:248)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var55 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var55;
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
         int var30/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$ShelfSkeleton_WMci_g0_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-SkeletonsKt$ShelfSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -600598527, "C250@9861L36,255@10099L625,251@9906L818:Skeletons.kt#3tkdi1");
         SectionHeaderSkeleton(index, $composerx, 14 & $dirty, 0);
         var10000 = null;
         Object var10001 = null;
         PaddingValues var10002 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         boolean var10003 = false;
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10004 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 119180564, "CC(remember):Skeletons.kt#9igjgp");
         Composer var59 = $composerx;
         boolean invalid$iv = ($dirty & 112) == 32 | ($dirty & 896) == 256;
         int $i$f$cache = 0;
         Object it$iv = var59.rememberedValue();
         int var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var41 = null;
            boolean var42 = false;
            Object var43 = null;
            Object var44 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var45 = var10004;
            boolean var46 = false;
            PaddingValues var47 = var10002;
            Object var48 = null;
            Object var49 = null;
            int var50/* $VF was: $i$a$-cache-SkeletonsKt$ShelfSkeleton$1$1 */ = 0;
            Function1 var51 = SkeletonsKt::ShelfSkeleton_WMci_g0$lambda$0$0$0;
            var10000 = (Modifier)var49;
            var10001 = var48;
            var10002 = var47;
            var10003 = var46;
            var10004 = var45;
            var10005 = var44;
            var10006 = var43;
            var10007 = var42;
            var10008 = var41;
            Object value$iv = var51;
            var59.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var58 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         LazyDslKt.LazyRow(
            var10000,
            (LazyListState)var10001,
            var10002,
            var10003,
            var10004,
            (androidx.compose.ui.Alignment.Vertical)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var58,
            $composerx,
            12607872,
            363
         );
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

      ScopeUpdateScope var61 = $composer.endRestartGroup();
      if (var61 != null) {
         var61.updateScope(SkeletonsKt::ShelfSkeleton_WMci_g0$lambda$1);
      }
   }

   public static final void feedSkeleton(@NotNull LazyListScope $this$feedSkeleton, int shelves, boolean firstIsHero) {
      Intrinsics.checkNotNullParameter($this$feedSkeleton, "<this>");
      if (firstIsHero) {
         LazyListScope.item$default(
            $this$feedSkeleton,
            "skeleton:hero",
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1629429495$sharedUi/* $VF was: getLambda$-1629429495$sharedUi */(),
            2,
            null
         );
         LazyListScope.items$default(
            $this$feedSkeleton,
            shelves - 1,
            SkeletonsKt::feedSkeleton$lambda$0,
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_197671968$sharedUi/* $VF was: getLambda$-197671968$sharedUi */(),
            4,
            null
         );
      } else {
         LazyListScope.items$default(
            $this$feedSkeleton,
            shelves,
            SkeletonsKt::feedSkeleton$lambda$1,
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$969745463$sharedUi(),
            4,
            null
         );
      }
   }

   public static final void feedMoreSkeleton(@NotNull LazyListScope $this$feedMoreSkeleton) {
      Intrinsics.checkNotNullParameter($this$feedMoreSkeleton, "<this>");
      LazyListScope.item$default(
         $this$feedMoreSkeleton,
         "skeleton:more",
         null,
         ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1912807476$sharedUi/* $VF was: getLambda$-1912807476$sharedUi */(),
         2,
         null
      );
   }

   @FunctionKeyMeta(key = -1946196166, startOffset = 11657, endOffset = 12149)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ReplayCardRowSkeleton(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(-1946196166);
      ComposerKt.sourceInformation($composer, "C(ReplayCardRowSkeleton)N(modifier)303@11951L196,298@11720L427:Skeletons.kt#3tkdi1");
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
            ComposerKt.traceEventStart(-1946196166, $dirty, -1, "com.music.bitchord.ui.components.ReplayCardRowSkeleton (Skeletons.kt:297)");
         }

         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         Object var10001 = null;
         PaddingValues var10002 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         boolean var10003 = false;
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10004 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -1983732162, "CC(remember):Skeletons.kt#9igjgp");
         Composer var26 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var26.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (it$iv == Composer.Companion.getEmpty()) {
            Object var20 = null;
            boolean var19 = false;
            Object var18 = null;
            Object var17 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var16 = var10004;
            boolean var15 = false;
            PaddingValues var14 = var10002;
            Object var13 = null;
            Modifier var12 = var10000;
            int var11/* $VF was: $i$a$-cache-SkeletonsKt$ReplayCardRowSkeleton$1 */ = 0;
            Function1 var21 = SkeletonsKt::ReplayCardRowSkeleton$lambda$0$0;
            var10000 = var12;
            var10001 = var13;
            var10002 = var14;
            var10003 = var15;
            var10004 = var16;
            var10005 = var17;
            var10006 = var18;
            var10007 = var19;
            var10008 = var20;
            Object value$iv = var21;
            var26.updateRememberedValue(value$iv);
            var10009 = value$iv;
         } else {
            var10009 = it$iv;
         }

         Function1 var24 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyRow(
            var10000,
            (LazyListState)var10001,
            var10002,
            var10003,
            var10004,
            (androidx.compose.ui.Alignment.Vertical)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var24,
            $composer,
            817914240,
            362
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var28 = $composer.endRestartGroup();
      if (var28 != null) {
         var28.updateScope(SkeletonsKt::ReplayCardRowSkeleton$lambda$1);
      }
   }

   public static final void librarySkeleton(@NotNull LazyListScope $this$librarySkeleton) {
      Intrinsics.checkNotNullParameter($this$librarySkeleton, "<this>");
      LazyListScope.item$default(
         $this$librarySkeleton, "skeleton:library:shelf", null, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$658350646$sharedUi(), 2, null
      );
      LazyListScope.item$default(
         $this$librarySkeleton, "skeleton:library:header", null, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$646158367$sharedUi(), 2, null
      );
      songListSkeleton$default($this$librarySkeleton, 7, "skeleton:library:song", false, 0.0F, 12, null);
   }

   @FunctionKeyMeta(key = 366204136, startOffset = 12584, endOffset = 13220)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DetailActionsSkeleton(boolean isArtist, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(366204136);
      ComposerKt.sourceInformation($composer, "C(DetailActionsSkeleton)N(isArtist)323@12635L583:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(isArtist) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(366204136, $dirty, -1, "com.music.bitchord.ui.components.DetailActionsSkeleton (Skeletons.kt:322)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float modifier$iv = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float var36 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 0;
         Modifier var35 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */(modifier$iv + var36), 0.0F, 2, null
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var38 = Arrangement.INSTANCE
            .spacedBy_D5KLDUw/* $VF was: spacedBy-D5KLDUw */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), Alignment.Companion.getCenterHorizontally()
            );
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var38, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var35;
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
         int var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DetailActionsSkeleton_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-SkeletonsKt$DetailActionsSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 450355495, "C331@13004L45,332@13058L61:Skeletons.kt#3tkdi1");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 50;
         int $i$f$getDpx = 0;
         ShimmerBox(
            SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
            RoundedCornerShapeKt.getCircleShape(),
            $composerx,
            6,
            0
         );
         var10000 = Modifier.Companion;
         $this$dp$ivx = 130;
         $i$f$getDpx = 0;
         var10000 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 50;
         $i$f$getDpx = 0;
         ShimmerBox(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
            RoundedCornerShapeKt.getCircleShape(),
            $composerx,
            6,
            0
         );
         if (!isArtist) {
            $composerx.startReplaceGroup(450489073);
            ComposerKt.sourceInformation($composerx, "334@13157L45");
            var10000 = Modifier.Companion;
            $this$dp$ivx = 50;
            $i$f$getDpx = 0;
            ShimmerBox(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               RoundedCornerShapeKt.getCircleShape(),
               $composerx,
               6,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(450555382);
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

      ScopeUpdateScope var52 = $composer.endRestartGroup();
      if (var52 != null) {
         var52.updateScope(SkeletonsKt::DetailActionsSkeleton$lambda$1);
      }
   }

   public static final void detailSkeleton(@NotNull LazyListScope $this$detailSkeleton, boolean isArtist) {
      Intrinsics.checkNotNullParameter($this$detailSkeleton, "<this>");
      if (isArtist) {
         LazyListScope.item$default(
            $this$detailSkeleton, "skeleton:detail:actions", null, ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$543033241$sharedUi(), 2, null
         );
         LazyListScope.item$default(
            $this$detailSkeleton,
            "skeleton:detail:top",
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_239793278$sharedUi/* $VF was: getLambda$-239793278$sharedUi */(),
            2,
            null
         );
         LazyListScope.item$default(
            $this$detailSkeleton,
            "skeleton:detail:sections",
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_4115103$sharedUi/* $VF was: getLambda$-4115103$sharedUi */(),
            2,
            null
         );
      } else {
         LazyListScope.item$default(
            $this$detailSkeleton,
            "skeleton:detail:actions",
            null,
            ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_1527666668$sharedUi/* $VF was: getLambda$-1527666668$sharedUi */(),
            2,
            null
         );
         songListSkeleton$default($this$detailSkeleton, 8, "skeleton:detail:song", false, 0.4F, 4, null);
      }
   }

   @FunctionKeyMeta(key = 1940267585, startOffset = 15228, endOffset = 15801)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void CompactSongRowSkeleton(int index, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1940267585);
      ComposerKt.sourceInformation($composer, "C(CompactSongRowSkeleton)N(index)391@15273L526:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(index) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1940267585, $dirty, -1, "com.music.bitchord.ui.components.CompactSongRowSkeleton (Skeletons.kt:390)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 7;
         int $i$f$getDp = 0;
         Modifier var63 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var63;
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
         int var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$CompactSongRowSkeleton_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-SkeletonsKt$CompactSongRowSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -356273008, "C395@15419L58,396@15486L29,397@15524L269:Skeletons.kt#3tkdi1");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 48;
         int $i$f$getDpx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 7;
         $i$f$getDpx = 0;
         ShimmerBox(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            ),
            $composerx,
            6,
            0
         );
         var10000 = Modifier.Companion;
         $this$dp$ivx = 12;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var67 = RowScope.weight$default($this$CompactSongRowSkeleton_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var67;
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
         int var52/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var55/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$CompactSongRowSkeleton_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var59/* $VF was: $i$a$-Column-SkeletonsKt$CompactSongRowSkeleton$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -780357373, "C398@15566L78,399@15657L29,400@15699L84:Skeletons.kt#3tkdi1");
         float var78 = TitleWidths.get(index % TitleWidths.size()).floatValue();
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var78, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, $composerxx, 48, 4
         );
         var10000 = Modifier.Companion;
         $this$dp$ivxx = 6;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
         );
         float var80 = SubtitleWidths.get(index % SubtitleWidths.size()).floatValue();
         $this$dp$ivxx = 11;
         $i$f$getDpxx = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var80, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, $composerxx, 48, 4
         );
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

      ScopeUpdateScope var81 = $composer.endRestartGroup();
      if (var81 != null) {
         var81.updateScope(SkeletonsKt::CompactSongRowSkeleton$lambda$1);
      }
   }

   private static final Unit ShimmerBox$lambda$0$0$0(Brush $brush, DrawScope $this$onDrawBehind) {
      Intrinsics.checkNotNullParameter($this$onDrawBehind, "$this$onDrawBehind");
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */($this$onDrawBehind, $brush, 0L, 0L, 0.0F, null, null, 0, 126, null);
      return Unit.INSTANCE;
   }

   private static final DrawResult ShimmerBox$lambda$0$0(State $sweep, long $base, long $highlight, CacheDrawScope $this$drawWithCache) {
      Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
      long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithCache.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var9/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float band = Float.intBitsToFloat(bits$iv$iv$iv) * 0.5F;
      float var10000 = -band;
      float var10001 = ((Number)$sweep.getValue()).floatValue();
      long var8/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawWithCache.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var19/* $VF was: $i$f$getWidth-implx */ = 0;
      long value$iv$ivx = var8/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx >> 32);
      int $i$f$floatFromBitsx = 0;
      float startX = var10000 + var10001 * (Float.intBitsToFloat($i$f$floatFromBits) + band * 2);
      Companion var22 = Brush.Companion;
      Color[] var18 = new Color[]{
         Color.box_impl/* $VF was: box-impl */($base), Color.box_impl/* $VF was: box-impl */($highlight), Color.box_impl/* $VF was: box-impl */($base)
      };
      Brush brush = Companion.horizontalGradient_8A_3gB4$default/* $VF was: horizontalGradient-8A-3gB4$default */(
         var22, CollectionsKt.listOf(var18), startX, startX + band, 0, 8, null
      );
      return $this$drawWithCache.onDrawBehind(SkeletonsKt::ShimmerBox$lambda$0$0$0);
   }

   private static final Unit ShimmerBox$lambda$1(Modifier $modifier, Shape $shape, int $$changed, int $$default, Composer $composer, int $force) {
      ShimmerBox($modifier, $shape, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit SkeletonLine_uFdPcIQ$lambda$0(
      float $fraction, float $height, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
         $fraction, $height, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit SectionHeaderSkeleton$lambda$1(int $index, int $$changed, int $$default, Composer $composer, int $force) {
      SectionHeaderSkeleton($index, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit SongRowSkeleton$lambda$1(
      int $index, boolean $circular, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      SongRowSkeleton($index, $circular, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit songListSkeleton$lambda$1$0$0(float $alpha, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($alpha);
      return Unit.INSTANCE;
   }

   private static final Object songListSkeleton$lambda$0(String $keyPrefix, int it) {
      return $keyPrefix + ":" + it;
   }

   @FunctionKeyMeta(key = -1339366673, startOffset = 5677, endOffset = 5828)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit songListSkeleton$lambda$1(float $alpha, boolean $circular, LazyItemScope $this$items, int index, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(index)140@5723L22,140@5696L126:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(index) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1339366673, $dirty, -1, "com.music.bitchord.ui.components.songListSkeleton.<anonymous> (Skeletons.kt:140)");
         }

         Modifier var10000 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composer, 1358817541, "CC(remember):Skeletons.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = $composer.changed($alpha);
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var44;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var44 = (Function1)it$iv;
         } else {
            Modifier var35 = var10000;
            int var13/* $VF was: $i$a$-cache-SkeletonsKt$songListSkeleton$2$1 */ = 0;
            var44 = SkeletonsKt::songListSkeleton$lambda$1$0$0;
            var10000 = var35;
            Object value$iv = var44;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var44 = (Function1)value$iv;
         }

         Function1 modifier$iv = var44;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var36 = GraphicsLayerModifierKt.graphicsLayer(var10000, modifier$iv);
         Composer var39 = $composer;
         it$iv = 0;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var39, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
         Modifier var43 = var36;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var39;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var43);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$songListSkeleton_u24lambda_u241_u241 = BoxScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Box-SkeletonsKt$songListSkeleton$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1664875301, "C141@5761L51:Skeletons.kt#3tkdi1");
         SongRowSkeleton(index, $circular, null, $composerx, 14 & $dirty >> 3, 4);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var39);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit HeroShelfSkeleton$lambda$1(int $$changed, Composer $composer, int $force) {
      HeroShelfSkeleton($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit MadeForYouShelfSkeleton$lambda$1(int $$changed, Composer $composer, int $force) {
      MadeForYouShelfSkeleton($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeShelfSkeleton$lambda$1(int $$changed, Composer $composer, int $force) {
      LandscapeShelfSkeleton($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1943684041, startOffset = 10122, endOffset = 10714)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ShelfSkeleton_WMci_g0$lambda$0$0$0$0(
      float $cardWidth, float $cardCorner, LazyItemScope $this$items, int card, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(card)257@10148L552:Skeletons.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(card) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1943684041, $dirty, -1, "com.music.bitchord.ui.components.ShelfSkeleton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Skeletons.kt:257)"
            );
         }

         Modifier modifier$iv = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, $cardWidth);
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         int var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$ShelfSkeleton_WMci_g0_u24lambda_u240_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-SkeletonsKt$ShelfSkeleton$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 2061859332, "C258@10204L175,262@10400L30,263@10451L77,264@10549L29,265@10599L83:Skeletons.kt#3tkdi1"
         );
         ShimmerBox(
            AspectRatioKt.aspectRatio$default(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, $cardWidth), 1.0F, false, 2, null),
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */($cardCorner),
            $composerx,
            0,
            0
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         float var43 = TitleWidths.get(card % TitleWidths.size()).floatValue();
         $this$dp$iv = 13;
         $i$f$getDp = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var43, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), null, $composerx, 48, 4
         );
         var10000 = Modifier.Companion;
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         float var45 = SubtitleWidths.get(card % SubtitleWidths.size()).floatValue();
         $this$dp$iv = 11;
         $i$f$getDp = 0;
         SkeletonLine_uFdPcIQ/* $VF was: SkeletonLine-uFdPcIQ */(
            var45, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), null, $composerx, 48, 4
         );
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

   private static final Unit ShelfSkeleton_WMci_g0$lambda$0$0$0(float $cardWidth, float $cardCorner, LazyListScope $this$LazyRow) {
      Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
      LazyListScope.items$default(
         $this$LazyRow,
         3,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1943684041, true, SkeletonsKt::ShelfSkeleton_WMci_g0$lambda$0$0$0$0),
         6,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit ShelfSkeleton_WMci_g0$lambda$1(
      int $index, float $cardWidth, float $cardCorner, int $$changed, int $$default, Composer $composer, int $force
   ) {
      ShelfSkeleton_WMci_g0/* $VF was: ShelfSkeleton-WMci_g0 */(
         $index, $cardWidth, $cardCorner, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Object feedSkeleton$lambda$0(int it) {
      return "skeleton:shelf:" + it;
   }

   private static final Object feedSkeleton$lambda$1(int it) {
      return "skeleton:shelf:" + it;
   }

   private static final Unit ReplayCardRowSkeleton$lambda$0$0(LazyListScope $this$LazyRow) {
      Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
      LazyListScope.items$default(
         $this$LazyRow,
         2,
         null,
         null,
         ComposableSingletons$SkeletonsKt.INSTANCE.getLambda$_179000602$sharedUi/* $VF was: getLambda$-179000602$sharedUi */(),
         6,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit ReplayCardRowSkeleton$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      ReplayCardRowSkeleton($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DetailActionsSkeleton$lambda$1(boolean $isArtist, int $$changed, Composer $composer, int $force) {
      DetailActionsSkeleton($isArtist, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit CompactSongRowSkeleton$lambda$1(int $index, int $$changed, Composer $composer, int $force) {
      CompactSongRowSkeleton($index, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 6;
      int $i$f$getDp = 0;
      BlockShape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
      );
      $this$dp$iv = 4;
      $i$f$getDp = 0;
      LineShape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
      );
      Float[] var3 = new Float[]{0.68F, 0.46F, 0.58F, 0.74F, 0.52F};
      TitleWidths = CollectionsKt.listOf(var3);
      Float[] var4 = new Float[]{0.34F, 0.44F, 0.27F, 0.38F, 0.31F};
      SubtitleWidths = CollectionsKt.listOf(var4);
   }
}
