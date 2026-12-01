package com.music.bitchord.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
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
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ColorMatrix;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.MoodGenre;
import com.music.bitchord.data.model.MoodGenreSection;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.components.CommonKt;
import com.music.bitchord.ui.components.SkeletonsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u0017\u001a7\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\u001c\u001a-\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010 \u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u001f\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0002\u0010-\u001a\u0017\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020/H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010<\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010=\u001ae\u0010>\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010B\"\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u000204X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u000204X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00106\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u000e\u00107\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000¨\u0006C",
   d2 = {
         "ExploreScreen",
         "",
         "state",
         "Lcom/music/bitchord/data/model/UiState;",
         "",
         "Lcom/music/bitchord/data/model/MoodGenreSection;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "onCategoryClick",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/data/model/MoodGenre;",
         "onRetry",
         "Lkotlin/Function0;",
         "refreshing",
         "",
         "onRefresh",
         "pullState",
         "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "showTitle",
         "(Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V",
         "MoodGenreRow",
         "row",
         "columns",
         "",
         "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "MoodGenreCard",
         "item",
         "onClick",
         "(Lcom/music/bitchord/data/model/MoodGenre;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "moodTone",
         "Lcom/music/bitchord/ui/screens/MoodTone;",
         "duotone",
         "Landroidx/compose/ui/graphics/ColorFilter;",
         "shadow",
         "Landroidx/compose/ui/graphics/Color;",
         "highlight",
         "duotone--OWjLjI",
         "(JJ)Landroidx/compose/ui/graphics/ColorFilter;",
         "fallbackMoodColor",
         "title",
         "",
         "(Ljava/lang/String;)J",
         "MOOD_SPACING",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "MOOD_CARD_SHAPE",
         "Landroidx/compose/foundation/shape/RoundedCornerShape;",
         "MOOD_CARD_ASPECT",
         "",
         "MOOD_STRIPE_FRACTION",
         "MOOD_MIN_CARD_WIDTH",
         "MOOD_MAX_COLUMNS",
         "moodColumns",
         "available",
         "moodColumns-0680j_4",
         "(F)I",
         "ExploreSkeletonRows",
         "(ILandroidx/compose/runtime/Composer;I)V",
         "MoodGenrePlaylistsScreen",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "onItemClick",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "(Ljava/lang/String;Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nExploreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreScreen.kt\ncom/music/bitchord/ui/screens/ExploreScreenKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 14 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,332:1\n99#2:333\n97#2,8:334\n106#2:376\n99#2:496\n97#2,8:497\n106#2:530\n81#3,6:342\n88#3,6:357\n96#3:375\n81#3,6:393\n88#3,6:408\n81#3,6:425\n88#3,6:440\n96#3:449\n96#3:458\n81#3,6:474\n88#3,6:489\n81#3,6:505\n88#3,6:520\n96#3:529\n96#3:533\n391#4,9:348\n400#4:363\n401#4,2:373\n391#4,9:399\n400#4:414\n391#4,9:431\n400#4,3:446\n401#4,2:456\n391#4,9:480\n400#4:495\n391#4,9:511\n400#4,3:526\n401#4,2:531\n2068#5:364\n2069#5:371\n1544#5:541\n1633#5,5:542\n1849#5,8:547\n1128#6,6:365\n1128#6,6:377\n1128#6,6:535\n1128#6,6:568\n1#7:372\n70#8:383\n67#8,9:384\n70#8:415\n67#8,9:416\n77#8:450\n77#8:459\n30#9:451\n53#10,3:452\n122#11:455\n122#11:574\n122#11:588\n122#11:589\n122#11:590\n68#12:460\n52#12:461\n49#12:462\n63#12:463\n87#13:464\n84#13,9:465\n94#13:534\n168#14,13:555\n168#14,13:575\n*S KotlinDebug\n*F\n+ 1 ExploreScreen.kt\ncom/music/bitchord/ui/screens/ExploreScreenKt\n*L\n128#1:333\n128#1:334,8\n128#1:376\n283#1:496\n283#1:497,8\n283#1:530\n128#1:342,6\n128#1:357,6\n128#1:375\n158#1:393,6\n158#1:408,6\n165#1:425,6\n165#1:440,6\n165#1:449\n158#1:458\n281#1:474,6\n281#1:489,6\n283#1:505,6\n283#1:520,6\n283#1:529\n281#1:533\n128#1:348,9\n128#1:363\n128#1:373,2\n158#1:399,9\n158#1:414\n165#1:431,9\n165#1:446,3\n158#1:456,2\n281#1:480,9\n281#1:495\n283#1:511,9\n283#1:526,3\n281#1:531,2\n134#1:364\n134#1:371\n109#1:541\n109#1:542,5\n110#1:547,8\n137#1:365,6\n157#1:377,6\n310#1:535,6\n83#1:568,6\n158#1:383\n158#1:384,9\n165#1:415\n165#1:416,9\n165#1:450\n158#1:459\n192#1:451\n192#1:452,3\n200#1:455\n318#1:574\n253#1:588\n255#1:589\n270#1:590\n275#1:460\n275#1:461\n276#1:462\n276#1:463\n281#1:464\n281#1:465,9\n281#1:534\n112#1:555,13\n326#1:575,13\n*E\n"
)
public final class ExploreScreenKt {
   private static final float MOOD_SPACING;
   @NotNull
   private static final RoundedCornerShape MOOD_CARD_SHAPE;
   private static final float MOOD_CARD_ASPECT = 1.72F;
   private static final float MOOD_STRIPE_FRACTION = 0.28F;
   private static final float MOOD_MIN_CARD_WIDTH;
   private static final int MOOD_MAX_COLUMNS = 6;

   @FunctionKeyMeta(key = 1233798621, startOffset = 2590, endOffset = 5246)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ExploreScreen(
      @NotNull UiState<? extends List<MoodGenreSection>> state,
      @NotNull LazyListState listState,
      @NotNull Function1<? super MoodGenre, Unit> onCategoryClick,
      @NotNull Function0<Unit> onRetry,
      boolean refreshing,
      @NotNull Function0<Unit> onRefresh,
      @NotNull PullToRefreshState pullState,
      @NotNull PaddingValues contentPadding,
      @Nullable Modifier modifier,
      boolean showTitle,
      @Nullable Composer $composer,
      int $changed,
      int var12
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
      Intrinsics.checkNotNullParameter(pullState, "pullState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(1233798621);
      ComposerKt.sourceInformation(
         $composer,
         "C(ExploreScreen)N(state,listState,onCategoryClick,onRetry,refreshing,onRefresh,pullState,contentPadding,modifier,showTitle)75@3157L2087,70@3016L2228:ExploreScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(listState) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onCategoryClick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(refreshing) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onRefresh) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(pullState) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 8388608 : 4194304;
      }

      if ((var12 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(modifier) ? 67108864 : 33554432;
      }

      if ((var12 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(showTitle) ? 536870912 : 268435456;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378, $dirty & 1)) {
         if ((var12 & 256) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var12 & 512) != 0) {
            showTitle = true;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1233798621, $dirty, -1, "com.music.bitchord.ui.screens.ExploreScreen (ExploreScreen.kt:69)");
         }

         CommonKt.PullToRefresh(
            refreshing,
            onRefresh,
            pullState,
            modifier,
            ComposableLambdaKt.rememberComposableLambda(-2050996495, true, ExploreScreenKt::ExploreScreen$lambda$0, $composer, 54),
            $composer,
            24576 | 14 & $dirty >> 12 | 112 & $dirty >> 12 | 896 & $dirty >> 12 | 7168 & $dirty >> 15,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(ExploreScreenKt::ExploreScreen$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 50687923, startOffset = 5268, endOffset = 5931)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MoodGenreRow(
      List<MoodGenre> row, int columns, Function1<? super MoodGenre, Unit> onCategoryClick, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(50687923);
      ComposerKt.sourceInformation($composer, "C(MoodGenreRow)N(row,columns,onCategoryClick)127@5380L549:ExploreScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(row) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(columns) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onCategoryClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(50687923, $dirty, -1, "com.music.bitchord.ui.screens.MoodGenreRow (ExploreScreen.kt:126)");
         }

         HorizontalOrVertical var6 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(MOOD_SPACING);
         Modifier modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, CommonKt.getPAGE_GUTTER(), 0.0F, 2, null),
            0.0F,
            0.0F,
            0.0F,
            MOOD_SPACING,
            7,
            null
         );
         Horizontal horizontalArrangement$iv = var6;
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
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
         RowScope $this$MoodGenreRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-ExploreScreenKt$MoodGenreRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 2070395398, "C:ExploreScreen.kt#kqus16");
         $composerx.startReplaceGroup(898070933);
         ComposerKt.sourceInformation($composerx, "*136@5693L25,134@5623L158");
         Iterable $this$forEach$iv = row;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            MoodGenre item = (MoodGenre)element$iv;
            int var40/* $VF was: $i$a$-forEach-ExploreScreenKt$MoodGenreRow$1$1 */ = 0;
            MoodGenre var10000 = item;
            ComposerKt.sourceInformationMarkerStart($composerx, 127396883, "CC(remember):ExploreScreen.kt#9igjgp");
            Composer $this$cache$iv = $composerx;
            boolean invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(item);
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var55;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var55 = (Function0)it$iv;
            } else {
               MoodGenre var46 = item;
               int var47/* $VF was: $i$a$-cache-ExploreScreenKt$MoodGenreRow$1$1$1 */ = 0;
               var55 = ExploreScreenKt::MoodGenreRow$lambda$0$0$0$0;
               var10000 = var46;
               Object value$iv = var55;
               $this$cache$iv.updateRememberedValue(value$iv);
               var55 = (Function0)value$iv;
            }

            Function0 var49 = var55;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            MoodGenreCard(
               var10000, var49, RowScope.weight$default($this$MoodGenreRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0, 0
            );
         }

         $composerx.endReplaceGroup();
         $composerx.startReplaceGroup(898079497);
         ComposerKt.sourceInformation($composerx, "*141@5894L27");
         int var51 = columns - row.size();

         for (int it = 0; it < var51; it++) {
            int var53/* $VF was: $i$a$-repeat-ExploreScreenKt$MoodGenreRow$1$2 */ = 0;
            SpacerKt.Spacer(RowScope.weight$default($this$MoodGenreRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
         }

         $composerx.endReplaceGroup();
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

      ScopeUpdateScope var54 = $composer.endRestartGroup();
      if (var54 != null) {
         var54.updateScope(ExploreScreenKt::MoodGenreRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 2066816392, startOffset = 6169, endOffset = 8010)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MoodGenreCard(MoodGenre item, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(2066816392);
      ComposerKt.sourceInformation($composer, "C(MoodGenreCard)N(item,onClick,modifier)156@6288L57,157@6350L1658:ExploreScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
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
            ComposerKt.traceEventStart(2066816392, $dirty, -1, "com.music.bitchord.ui.screens.MoodGenreCard (ExploreScreen.kt:155)");
         }

         Long modifier$iv = item.getStripeColor();
         String contentAlignment$iv = item.getTitle();
         ComposerKt.sourceInformationMarkerStart($composer, 1935665825, "CC(remember):ExploreScreen.kt#9igjgp");
         Composer $composer$iv = $composer;
         boolean invalid$iv = $composer.changed(modifier$iv) | $composer.changed(contentAlignment$iv);
         int $i$f$cache = 0;
         Object it$iv = $composer$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var16/* $VF was: $i$a$-cache-ExploreScreenKt$MoodGenreCard$tone$1 */ = 0;
            Object value$iv = moodTone(item);
            $composer$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MoodTone propagateMinConstraints$iv = (MoodTone)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MoodTone tone = propagateMinConstraints$iv;
         Modifier var77 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(AspectRatioKt.aspectRatio$default(modifier, 1.72F, false, 2, null), MOOD_CARD_SHAPE),
               tone.getStripe_0d7_KjU/* $VF was: getStripe-0d7_KjU */(),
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
         $composer$iv = $composer;
         invalid$iv = (boolean)0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = false;
         it$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
         Modifier var84 = var77;
         MeasurePolicy var85 = (MeasurePolicy)it$iv;
         Composer var86 = $composer$iv;
         int $changed$iv$iv = 112 & invalid$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var86, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var86, 0));
         CompositionLocalMap localMap$iv$iv = var86.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var86, var84);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var86;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var85, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & invalid$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$MoodGenreCard_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-ExploreScreenKt$MoodGenreCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1614835184, "C164@6557L577,183@7288L188,190@7556L10,188@7485L517:ExploreScreen.kt#kqus16");
         Modifier modifier$ivx = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxWidth(
               SizeKt.fillMaxHeight$default($this$MoodGenreCard_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0F, 1, null),
               0.72F
            ),
            tone.getPlaceholder_0d7_KjU/* $VF was: getPlaceholder-0d7_KjU */(),
            null,
            2,
            null
         );
         Composer y$iv = $composerx;
         int $i$f$Offset = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            y$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$ivxx);
         Modifier $this$dp$iv = modifier$ivx;
         MeasurePolicy $i$f$getDp = measurePolicy$iv;
         Composer $composer$iv$iv = y$iv;
         int $changed$iv$ivx = 112 & $i$f$Offset << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$iv, $this$dp$iv);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $composer$iv$iv;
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
         int var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$getDp, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $i$f$Offset >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$MoodGenreCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Box-ExploreScreenKt$MoodGenreCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1475363935, "C:ExploreScreen.kt#kqus16");
         String var64 = item.getThumbnailUrl();
         if (var64 == null) {
            $composerxx.startReplaceGroup(1475382192);
            $composerxx.endReplaceGroup();
            var10000 = null;
         } else {
            $composerxx.startReplaceGroup(1475382193);
            ComposerKt.sourceInformation($composerxx, "*172@6840L270");
            String artwork = var64;
            int var66/* $VF was: $i$a$-let-ExploreScreenKt$MoodGenreCard$1$1$1 */ = 0;
            ContentScale var67 = ContentScale.Companion.getCrop();
            ColorFilter var68 = tone.getDuotone();
            Modifier var69 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
               artwork, null, var69, null, null, null, var67, 0.0F, var68, 0, false, $composerxx, 1573296, 0, 1720
            );
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(y$iv);
         Modifier var104 = $this$MoodGenreCard_u24lambda_u241.matchParentSize(Modifier.Companion);
         Companion var10001 = Brush.Companion;
         Pair[] var87 = new Pair[]{
            TuplesKt.to(
               0.0F,
               Color.box_impl/* $VF was: box-impl */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.24F, 0.0F, 0.0F, 0.0F, 14, null
                  )
               )
            ),
            TuplesKt.to(0.62F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()))
         };
         BoxKt.Box(
            BackgroundKt.background$default(
               var104,
               Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(var10001, var87, 0.0F, 0.0F, 0, 14, null),
               null,
               0.0F,
               6,
               null
            ),
            $composerx,
            0
         );
         String var88 = item.getTitle();
         TextStyle var105 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         long var10016 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
         );
         float var94 = 0.0F;
         float y$ivx = 1.0F;
         $i$f$Offset = 0;
         float var91 = var94;
         float val2$iv$iv = y$ivx;
         int $i$f$packFloats = 0;
         long v1$iv$iv = Float.floatToRawIntBits(var91);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         TextStyle var93 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var105,
            0L,
            0L,
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            new Shadow(var10016, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L), 6.0F, null),
            null,
            0,
            0,
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16769023,
            null
         );
         FontWeight var95 = FontWeight.Companion.getBold();
         long var74 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         $i$f$Box = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var104 = $this$MoodGenreCard_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getTopStart());
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         float var108 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         int $this$dp$ivxx = 12;
         int $i$f$getDpxx = 0;
         Modifier var97 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var104, var108, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var88, var97, var74, 0L, null, var95, null, 0L, null, null, 0L, $i$f$Box, false, 2, 0, null, var93, $composerx, 196992, 3120, 55256
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var86);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var107 = $composer.endRestartGroup();
      if (var107 != null) {
         var107.updateScope(ExploreScreenKt::MoodGenreCard$lambda$2);
      }
   }

   private static final MoodTone moodTone(MoodGenre item) {
      Long var10000 = item.getStripeColor();
      long var11;
      if (var10000 != null) {
         long it = var10000.longValue();
         int var9/* $VF was: $i$a$-let-ExploreScreenKt$moodTone$base$1 */ = 0;
         var11 = ColorKt.Color((int)it);
      } else {
         var11 = fallbackMoodColor(item.getTitle());
      }

      long base = var11;
      long stripe = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(base, Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.08F);
      long shadow = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(base, Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.68F);
      long highlight = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(base, Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.32F);
      return new MoodTone(
         stripe,
         ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(shadow, highlight, 0.45F),
         duotone__OWjLjI/* $VF was: duotone--OWjLjI */(shadow, highlight),
         null
      );
   }

   private static final ColorFilter duotone__OWjLjI/* $VF was: duotone--OWjLjI */(long shadow, long highlight) {
      androidx.compose.ui.graphics.ColorFilter.Companion var10000 = ColorFilter.Companion;
      float[] var10001 = ArraysKt.plus(
         ArraysKt.plus(
            duotone__OWjLjI$channel(Color.getRed_impl/* $VF was: getRed-impl */(shadow), Color.getRed_impl/* $VF was: getRed-impl */(highlight)),
            duotone__OWjLjI$channel(Color.getGreen_impl/* $VF was: getGreen-impl */(shadow), Color.getGreen_impl/* $VF was: getGreen-impl */(highlight))
         ),
         duotone__OWjLjI$channel(Color.getBlue_impl/* $VF was: getBlue-impl */(shadow), Color.getBlue_impl/* $VF was: getBlue-impl */(highlight))
      );
      float[] var4 = new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.0F};
      return var10000.colorMatrix_jHG_Opc/* $VF was: colorMatrix-jHG-Opc */(
         ColorMatrix.constructor_impl/* $VF was: constructor-impl */(ArraysKt.plus(var10001, var4))
      );
   }

   private static final long fallbackMoodColor(String title) {
      return switch ((title.hashCode() & 2147483647) % 8) {
         case 0 -> ColorKt.Color(4291586645L);
         case 1 -> ColorKt.Color(4290804370L);
         case 2 -> ColorKt.Color(4288449216L);
         case 3 -> ColorKt.Color(4286615752L);
         case 4 -> ColorKt.Color(4291862624L);
         case 5 -> ColorKt.Color(4285171888L);
         case 6 -> ColorKt.Color(4286230224L);
         default -> ColorKt.Color(4287019152L);
      };
   }

   private static final int moodColumns_0680j_4/* $VF was: moodColumns-0680j_4 */(float available) {
      float var2 = available;
      float var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = CommonKt.getPAGE_GUTTER();
      int other$iv = 2;
      int var5/* $VF was: $i$f$times-u2uoSUM */ = 0;
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = Dp.constructor_impl/* $VF was: constructor-impl */(
         var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ * other$iv
      );
      other$iv = 0;
      float row = Dp.constructor_impl/* $VF was: constructor-impl */(var2 - var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      var2 = row;
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = MOOD_SPACING;
      other$iv = 0;
      var2 = Dp.constructor_impl/* $VF was: constructor-impl */(var2 + var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = MOOD_MIN_CARD_WIDTH;
      float var14/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = MOOD_SPACING;
      var5/* $VF was: $i$f$times-u2uoSUM */ = 0;
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = Dp.constructor_impl/* $VF was: constructor-impl */(
         var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ + var14/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */
      );
      other$iv = 0;
      return RangesKt.coerceIn((int)(var2 / var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */), 2, 6);
   }

   @FunctionKeyMeta(key = 628128699, startOffset = 10721, endOffset = 11197)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ExploreSkeletonRows(int columns, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(628128699);
      ComposerKt.sourceInformation($composer, "C(ExploreSkeletonRows)N(columns)280@10765L430:ExploreScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(columns) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(628128699, $dirty, -1, "com.music.bitchord.ui.screens.ExploreSkeletonRows (ExploreScreen.kt:279)");
         }

         Modifier modifier$iv = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            Modifier.Companion, CommonKt.getPAGE_GUTTER(), 0.0F, 2, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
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
         int var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$ExploreSkeletonRows_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-ExploreScreenKt$ExploreSkeletonRows$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 511704339, "C:ExploreScreen.kt#kqus16");
         $composerx.startReplaceGroup(570695920);
         ComposerKt.sourceInformation($composerx, "*282@10850L329");
         byte var32 = 6;

         for (int it = 0; it < var32; it++) {
            int var35/* $VF was: $i$a$-repeat-ExploreScreenKt$ExploreSkeletonRows$1$1 */ = 0;
            HorizontalOrVertical var36 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(MOOD_SPACING);
            Modifier modifier$ivx = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               Modifier.Companion, 0.0F, 0.0F, 0.0F, MOOD_SPACING, 7, null
            );
            Horizontal horizontalArrangement$iv = var36;
            Composer $composer$ivxx = $composerx;
            byte $changed$ivxx = 54;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
            int var57/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxxx = $composer$iv$iv$ivx;
            int var60/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            RowScope $this$ExploreSkeletonRows_u24lambda_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var64/* $VF was: $i$a$-Row-ExploreScreenKt$ExploreSkeletonRows$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -558261724, "C:ExploreScreen.kt#kqus16");
            $composerxx.startReplaceGroup(1921654207);
            ComposerKt.sourceInformation($composerxx, "*287@11069L78");

            for (int itx = 0; itx < columns; itx++) {
               int var67/* $VF was: $i$a$-repeat-ExploreScreenKt$ExploreSkeletonRows$1$1$1$1 */ = 0;
               SkeletonsKt.ShimmerBox(
                  AspectRatioKt.aspectRatio$default(
                     RowScope.weight$default($this$ExploreSkeletonRows_u24lambda_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
                     1.72F,
                     false,
                     2,
                     null
                  ),
                  MOOD_CARD_SHAPE,
                  $composerxx,
                  48,
                  0
               );
            }

            $composerxx.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         }

         $composerx.endReplaceGroup();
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
         var10000.updateScope(ExploreScreenKt::ExploreSkeletonRows$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 599843672, startOffset = 11251, endOffset = 12433)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void MoodGenrePlaylistsScreen(
      @NotNull String title,
      @NotNull UiState<? extends List<HomeShelf>> state,
      @NotNull LazyListState listState,
      @NotNull Function1<? super ShelfItem, Unit> onItemClick,
      @NotNull Function0<Unit> onRetry,
      @NotNull PaddingValues contentPadding,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(599843672);
      ComposerKt.sourceInformation(
         $composer,
         "C(MoodGenrePlaylistsScreen)N(title,state,listState,onItemClick,onRetry,contentPadding,modifier)309@11637L794,305@11508L923:ExploreScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(state) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(listState) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(modifier) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 64) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(599843672, $dirty, -1, "com.music.bitchord.ui.screens.MoodGenrePlaylistsScreen (ExploreScreen.kt:304)");
         }

         Modifier var10000 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         LazyListState var10001 = listState;
         PaddingValues var10002 = contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 924164274, "CC(remember):ExploreScreen.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4 | $composer.changedInstance(state) | ($dirty & 57344) == 16384 | ($dirty & 7168) == 2048;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var27 = null;
            boolean var26 = false;
            Object var25 = null;
            Object var24 = null;
            Object var23 = null;
            boolean var22 = false;
            PaddingValues var21 = contentPadding;
            LazyListState var20 = listState;
            Modifier var19 = var10000;
            int var17/* $VF was: $i$a$-cache-ExploreScreenKt$MoodGenrePlaylistsScreen$1 */ = 0;
            Function1 var28 = ExploreScreenKt::MoodGenrePlaylistsScreen$lambda$0$0;
            var10000 = var19;
            var10001 = var20;
            var10002 = var21;
            var10003 = var22;
            var10004 = var23;
            var10005 = var24;
            var10006 = var25;
            var10007 = var26;
            var10008 = var27;
            Object value$iv = var28;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var11 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            var10001,
            var10002,
            var10003,
            (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
            (androidx.compose.ui.Alignment.Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var11,
            $composer,
            112 & $dirty >> 3 | 896 & $dirty >> 9,
            504
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var30 = $composer.endRestartGroup();
      if (var30 != null) {
         var30.updateScope(ExploreScreenKt::MoodGenrePlaylistsScreen$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -2088455340, startOffset = 4335, endOffset = 4367)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ExploreScreen$lambda$0$0$0$0$0(int $columns, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C101@4337L28:ExploreScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2088455340,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.ExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:101)"
            );
         }

         ExploreSkeletonRows($columns, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 327413373, startOffset = 4413, endOffset = 4556)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ExploreScreen$lambda$0$0$0$0$1(UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C103@4481L32,103@4439L95:ExploreScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               327413373,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.ExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:103)"
            );
         }

         CommonKt.MessageState(
            ((Error)$state).getMessage(),
            null,
            StringResourcesKt.stringResource(String1_commonMainKt.getRetry(Res.string.INSTANCE), $composer, 0),
            $onRetry,
            $composer,
            0,
            2
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object ExploreScreen$lambda$0$0$0$0$3(List row) {
      Intrinsics.checkNotNullParameter(row, "row");
      MoodGenre it = CollectionsKt.first(row);
      int var2/* $VF was: $i$a$-let-ExploreScreenKt$ExploreScreen$1$1$1$1$3$1 */ = 0;
      return it.getBrowseId() + "|" + it.getParams();
   }

   private static final Unit ExploreScreen$lambda$0$0$0$0(
      boolean $showTitle, UiState $state, int $columns, Function0 $onRetry, Function1 $onCategoryClick, LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if ($showTitle) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableSingletons$ExploreScreenKt.INSTANCE.getLambda$_926817801$sharedUi/* $VF was: getLambda$-926817801$sharedUi */(),
            3,
            null
         );
      }

      UiState var6 = $state;
      if (Intrinsics.areEqual(var6, Loading.INSTANCE)) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-2088455340, true, ExploreScreenKt::ExploreScreen$lambda$0$0$0$0$0),
            3,
            null
         );
      } else if (var6 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(327413373, true, ExploreScreenKt::ExploreScreen$lambda$0$0$0$0$1),
            3,
            null
         );
      } else {
         if (!(var6 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         Iterable $this$flatMap$iv = (Iterable)((Success)$state).getData();
         int $i$f$flatMap = 0;
         HashSet set$iv = $this$flatMap$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$flatMapTo = 0;

         for (Object element$iv$iv : set$iv) {
            MoodGenreSection p0 = (MoodGenreSection)element$iv$iv;
            int var16/* $VF was: $i$a$-flatMap-ExploreScreenKt$ExploreScreen$1$1$1$1$rows$1 */ = 0;
            Iterable list$iv$iv = p0.getItems();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
         }

         $this$flatMap$iv = (Iterable & List)destination$iv$iv;
         $i$f$flatMap = 0;
         set$iv = new HashSet();
         destination$iv$iv = new ArrayList();

         for (Object e$iv : $this$flatMap$iv) {
            MoodGenre it = (MoodGenre)e$iv;
            int var31/* $VF was: $i$a$-distinctBy-ExploreScreenKt$ExploreScreen$1$1$1$1$rows$2 */ = 0;
            Object key$iv = TuplesKt.to(it.getBrowseId(), it.getParams());
            if (set$iv.add(key$iv)) {
               destination$iv$iv.add(e$iv);
            }
         }

         List rows = CollectionsKt.chunked((Iterable & List)destination$iv$iv, $columns);
         LazyListScope var18 = $this$LazyColumn;
         List var20 = rows;
         Function1 key$iv = ExploreScreenKt::ExploreScreen$lambda$0$0$0$0$3;
         Function1 contentType$iv = ExploreScreenKt$ExploreScreen$lambda$0$0$0$0$$inlined$items$default$1.INSTANCE;
         $i$f$flatMapTo = 0;
         var18.items(
            var20.size(),
            key$iv != null ? new ExploreScreenKt$ExploreScreen$lambda$0$0$0$0$$inlined$items$default$2(key$iv, var20) : null,
            new ExploreScreenKt$ExploreScreen$lambda$0$0$0$0$$inlined$items$default$3(contentType$iv, var20),
            ComposableLambdaKt.composableLambdaInstance(
               802480018, true, new ExploreScreenKt$ExploreScreen$lambda$0$0$0$0$$inlined$items$default$4(var20, $columns, $onCategoryClick)
            )
         );
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1649298631, startOffset = 3210, endOffset = 5238)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ExploreScreen$lambda$0$0(
      LazyListState $listState,
      PaddingValues $contentPadding,
      boolean $showTitle,
      UiState $state,
      Function0 $onRetry,
      Function1 $onCategoryClick,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C82@3433L1795,78@3272L1956:ExploreScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1649298631, $dirty, -1, "com.music.bitchord.ui.screens.ExploreScreen.<anonymous>.<anonymous> (ExploreScreen.kt:77)");
         }

         int columns = moodColumns_0680j_4/* $VF was: moodColumns-0680j_4 */($this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */());
         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         LazyListState var10001 = $listState;
         PaddingValues var10002 = $contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 133061098, "CC(remember):ExploreScreen.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($showTitle)
            | $composer.changedInstance($state)
            | $composer.changed(columns)
            | $composer.changed($onRetry)
            | $composer.changed($onCategoryClick);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var27 = null;
            boolean var26 = false;
            Object var25 = null;
            Object var24 = null;
            Object var23 = null;
            boolean var22 = false;
            PaddingValues var21 = $contentPadding;
            LazyListState var20 = $listState;
            Modifier var19 = var10000;
            int var17/* $VF was: $i$a$-cache-ExploreScreenKt$ExploreScreen$1$1$1 */ = 0;
            Function1 var28 = ExploreScreenKt::ExploreScreen$lambda$0$0$0$0;
            var10000 = var19;
            var10001 = var20;
            var10002 = var21;
            var10003 = var22;
            var10004 = var23;
            var10005 = var24;
            var10006 = var25;
            var10007 = var26;
            var10008 = var27;
            Object value$iv = var28;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var11 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            var10001,
            var10002,
            var10003,
            (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
            (androidx.compose.ui.Alignment.Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var11,
            $composer,
            6,
            504
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -2050996495, startOffset = 3157, endOffset = 5244)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ExploreScreen$lambda$0(
      LazyListState $listState,
      PaddingValues $contentPadding,
      boolean $showTitle,
      UiState $state,
      Function0 $onRetry,
      Function1 $onCategoryClick,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C76@3210L2028,76@3167L2071:ExploreScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2050996495, $changed, -1, "com.music.bitchord.ui.screens.ExploreScreen.<anonymous> (ExploreScreen.kt:76)");
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(1649298631, true, ExploreScreenKt::ExploreScreen$lambda$0$0, $composer, 54),
            $composer,
            3078,
            6
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit ExploreScreen$lambda$1(
      UiState $state,
      LazyListState $listState,
      Function1 $onCategoryClick,
      Function0 $onRetry,
      boolean $refreshing,
      Function0 $onRefresh,
      PullToRefreshState $pullState,
      PaddingValues $contentPadding,
      Modifier $modifier,
      boolean $showTitle,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      ExploreScreen(
         $state,
         $listState,
         $onCategoryClick,
         $onRetry,
         $refreshing,
         $onRefresh,
         $pullState,
         $contentPadding,
         $modifier,
         $showTitle,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit MoodGenreRow$lambda$0$0$0$0(Function1 $onCategoryClick, MoodGenre $item) {
      $onCategoryClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit MoodGenreRow$lambda$1(List $row, int $columns, Function1 $onCategoryClick, int $$changed, Composer $composer, int $force) {
      MoodGenreRow($row, $columns, $onCategoryClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit MoodGenreCard$lambda$2(
      MoodGenre $item, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      MoodGenreCard($item, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final float[] duotone__OWjLjI$channel(float from, float to) {
      float span = to - from;
      return new float[]{span * 0.299F, span * 0.587F, span * 0.114F, 0.0F, from * 255.0F};
   }

   private static final Unit ExploreSkeletonRows$lambda$1(int $columns, int $$changed, Composer $composer, int $force) {
      ExploreSkeletonRows($columns, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1914042963, startOffset = 11652, endOffset = 12020)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit MoodGenrePlaylistsScreen$lambda$0$0$0(String $title, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C313@11740L10,314@11803L11,311@11666L344:ExploreScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1914042963, $changed, -1, "com.music.bitchord.ui.screens.MoodGenrePlaylistsScreen.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:311)"
            );
         }

         TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getDisplayLarge();
         long var5 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int var7 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var10000 = Modifier.Companion;
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var8 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $title, var8, var5, 0L, null, null, null, 0L, null, null, 0L, var7, false, 1, 0, null, var4, $composer, 48, 3120, 55288
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 730337678, startOffset = 12127, endOffset = 12254)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit MoodGenrePlaylistsScreen$lambda$0$0$1(
      UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C323@12187L32,323@12145L95:ExploreScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               730337678, $changed, -1, "com.music.bitchord.ui.screens.MoodGenrePlaylistsScreen.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:323)"
            );
         }

         CommonKt.MessageState(
            ((Error)$state).getMessage(),
            null,
            StringResourcesKt.stringResource(String1_commonMainKt.getRetry(Res.string.INSTANCE), $composer, 0),
            $onRetry,
            $composer,
            0,
            2
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object MoodGenrePlaylistsScreen$lambda$0$0$2(HomeShelf it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getTitle();
   }

   private static final Unit MoodGenrePlaylistsScreen$lambda$0$0(
      UiState $state, String $title, Function0 $onRetry, Function1 $onItemClick, LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1914042963, true, ExploreScreenKt::MoodGenrePlaylistsScreen$lambda$0$0$0),
         3,
         null
      );
      UiState var5 = $state;
      if (Intrinsics.areEqual(var5, Loading.INSTANCE)) {
         SkeletonsKt.feedSkeleton$default($this$LazyColumn, 0, false, 3, null);
      } else if (var5 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(730337678, true, ExploreScreenKt::MoodGenrePlaylistsScreen$lambda$0$0$1),
            3,
            null
         );
      } else {
         if (!(var5 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         LazyListScope $this$items_u24default$iv = $this$LazyColumn;
         List items$iv = (List)((Success)$state).getData();
         Function1 key$iv = ExploreScreenKt::MoodGenrePlaylistsScreen$lambda$0$0$2;
         Function1 contentType$iv = ExploreScreenKt$MoodGenrePlaylistsScreen$lambda$0$0$$inlined$items$default$1.INSTANCE;
         int $i$f$items = 0;
         $this$items_u24default$iv.items(
            items$iv.size(),
            key$iv != null ? new ExploreScreenKt$MoodGenrePlaylistsScreen$lambda$0$0$$inlined$items$default$2(key$iv, items$iv) : null,
            new ExploreScreenKt$MoodGenrePlaylistsScreen$lambda$0$0$$inlined$items$default$3(contentType$iv, items$iv),
            ComposableLambdaKt.composableLambdaInstance(
               802480018, true, new ExploreScreenKt$MoodGenrePlaylistsScreen$lambda$0$0$$inlined$items$default$4(items$iv, $onItemClick)
            )
         );
      }

      return Unit.INSTANCE;
   }

   private static final Unit MoodGenrePlaylistsScreen$lambda$1(
      String $title,
      UiState $state,
      LazyListState $listState,
      Function1 $onItemClick,
      Function0 $onRetry,
      PaddingValues $contentPadding,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      MoodGenrePlaylistsScreen(
         $title,
         $state,
         $listState,
         $onItemClick,
         $onRetry,
         $contentPadding,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 12;
      int $i$f$getDp = 0;
      MOOD_SPACING = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 18;
      $i$f$getDp = 0;
      MOOD_CARD_SHAPE = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
      );
      $this$dp$iv = 220;
      $i$f$getDp = 0;
      MOOD_MIN_CARD_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
