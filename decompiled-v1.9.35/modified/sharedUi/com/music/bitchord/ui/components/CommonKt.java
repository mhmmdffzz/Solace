package com.music.bitchord.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DownloadDoneKt;
import androidx.compose.material.icons.rounded.GraphicEqKt;
import androidx.compose.material.icons.rounded.MoreVertKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.PlaylistAddKt;
import androidx.compose.material.icons.rounded.PlaylistPlayKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.Placeable.PlacementScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.SpotifyMatchKt;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.AppUi;
import com.music.bitchord.ui.AppUiKt;
import com.music.bitchord.ui.haptics.Haptic;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import com.music.bitchord.ui.player.PlayerHostKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0015\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u0018\u001a\u0015\u0010!\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010\u0018\u001a\u0015\u0010%\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b&\u0010\u0018\u001a\u0015\u0010-\u001a\u00020.2\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b/\u00100\u001aÃ\u0001\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u000202062\b\b\u0002\u00107\u001a\u0002082\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001062\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001062\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001062\b\b\u0002\u0010<\u001a\u00020=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010?\u001a\u00020=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010=2\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u00020=2\b\b\u0002\u0010E\u001a\u00020B2\b\b\u0002\u0010F\u001a\u00020BH\u0007¢\u0006\u0004\bG\u0010H\u001a\u0015\u0010I\u001a\u0002022\u0006\u0010J\u001a\u00020KH\u0003¢\u0006\u0002\u0010L\u001a\u0015\u0010M\u001a\u0002022\u0006\u0010N\u001a\u00020BH\u0003¢\u0006\u0002\u0010O\u001a£\u0001\u0010P\u001a\u0002022\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u000202062\u000e\u00109\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001062\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001062\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010>\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010?\u001a\u00020=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010=2\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u00020=2\b\b\u0002\u0010E\u001a\u00020B2\b\b\u0002\u0010F\u001a\u00020BH\u0003¢\u0006\u0004\bQ\u0010R\u001a;\u0010S\u001a\u0002022\f\u00105\u001a\b\u0012\u0004\u0012\u000202062\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010T\u001a\u00020=2\b\b\u0002\u0010U\u001a\u00020\u0001H\u0007¢\u0006\u0004\bV\u0010W\u001a\u0019\u0010Z\u001a\u000208*\u0002082\u0006\u0010[\u001a\u00020\u0001¢\u0006\u0004\b\\\u0010]\u001a\u0017\u0010b\u001a\u0002022\b\b\u0002\u00107\u001a\u000208H\u0007¢\u0006\u0002\u0010c\u001a)\u0010d\u001a\u0002022\u0006\u0010e\u001a\u00020f2\u0006\u0010T\u001a\u00020=2\b\b\u0002\u00107\u001a\u000208H\u0007¢\u0006\u0004\bg\u0010h\u001aH\u0010i\u001a\u0002022\u0006\u0010j\u001a\u00020B2\f\u0010k\u001a\b\u0012\u0004\u0012\u000202062\u0006\u0010l\u001a\u00020m2\b\b\u0002\u00107\u001a\u0002082\u0011\u0010n\u001a\r\u0012\u0004\u0012\u00020206¢\u0006\u0002\boH\u0007¢\u0006\u0002\u0010p\u001a%\u0010q\u001a\u0002022\f\u0010r\u001a\b\u0012\u0004\u0012\u000202062\b\b\u0002\u00107\u001a\u000208H\u0007¢\u0006\u0002\u0010s\u001a=\u0010t\u001a\u0002022\u0006\u0010u\u001a\u00020f2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010v\u001a\u0004\u0018\u00010f2\u0010\b\u0002\u0010w\u001a\n\u0012\u0004\u0012\u000202\u0018\u000106H\u0007¢\u0006\u0002\u0010x\u001av\u0010y\u001a\u0002022\u0006\u0010z\u001a\u00020f2\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u0002020|2\u0006\u0010}\u001a\u00020f2\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010~\u001a\u00020B2\b\b\u0002\u0010\u007f\u001a\u00020B2\t\b\u0002\u0010\u0080\u0001\u001a\u00020=2\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0013\u0010\u000b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0013\u0010\r\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0013\u0010\u000f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u001e\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010 \u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010#\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010$\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010'\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010(\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b)\u0010\u0003\"\u000e\u0010*\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u0013\u0010X\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\bY\u0010\u0003\"\u0013\u0010^\u001a\u00020=¢\u0006\n\n\u0002\u0010a\u001a\u0004\b_\u0010`¨\u0006\u0087\u0001²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u0013\u0010\u0089\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u000106X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020BX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020=X\u008a\u0084\u0002²\u0006\u000b\u0010\u008b\u0001\u001a\u00020=X\u008a\u0084\u0002²\u0006\u000b\u0010\u008c\u0001\u001a\u00020\u0012X\u008a\u0084\u0002",
   d2 = {
         "PAGE_GUTTER",
         "Landroidx/compose/ui/unit/Dp;",
         "getPAGE_GUTTER",
         "()F",
         "F",
         "BAR_GUTTER",
         "getBAR_GUTTER",
         "ROW_DIVIDER_INSET",
         "getROW_DIVIDER_INSET",
         "TRACK_NUMBER_WIDTH",
         "getTRACK_NUMBER_WIDTH",
         "NUMBERED_ROW_DIVIDER_INSET",
         "getNUMBERED_ROW_DIVIDER_INSET",
         "FLOATING_BAR_MAX_WIDTH",
         "getFLOATING_BAR_MAX_WIDTH",
         "SHELF_CARD_WIDTH",
         "getSHELF_CARD_WIDTH",
         "HERO_CARD_FRACTION",
         "",
         "HERO_CARD_MAX_WIDTH",
         "HERO_CARD_RATIO",
         "heroCardWidth",
         "available",
         "heroCardWidth-0680j_4",
         "(F)F",
         "MADE_FOR_YOU_RATIO",
         "MADE_FOR_YOU_FRACTION",
         "MADE_FOR_YOU_MAX_WIDTH",
         "madeForYouCardWidth",
         "madeForYouCardWidth-0680j_4",
         "LANDSCAPE_CARD_RATIO",
         "LANDSCAPE_CARD_FRACTION",
         "LANDSCAPE_CARD_MAX_WIDTH",
         "landscapeCardWidth",
         "landscapeCardWidth-0680j_4",
         "TRACK_COLUMN_FRACTION",
         "TRACK_COLUMN_MAX_WIDTH",
         "trackColumnWidth",
         "trackColumnWidth-0680j_4",
         "LIBRARY_GRID_MIN_CARD_WIDTH",
         "LIBRARY_GRID_SPACING",
         "getLIBRARY_GRID_SPACING",
         "LIBRARY_GRID_MIN_COLUMNS",
         "",
         "LIBRARY_GRID_MAX_COLUMNS",
         "libraryGrid",
         "Lcom/music/bitchord/ui/components/LibraryGridSpec;",
         "libraryGrid-0680j_4",
         "(F)Lcom/music/bitchord/ui/components/LibraryGridSpec;",
         "SongRow",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "onClick",
         "Lkotlin/Function0;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "onLongPress",
         "onMore",
         "onSwipeToQueue",
         "rowBackground",
         "Landroidx/compose/ui/graphics/Color;",
         "trackNumber",
         "subtitleColor",
         "downloadedTint",
         "isCurrent",
         "",
         "isPlaying",
         "activeTint",
         "searchPlayingStyle",
         "selected",
         "SongRow-W3f8wQw",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLjava/lang/Integer;JLandroidx/compose/ui/graphics/Color;ZZJZZLandroidx/compose/runtime/Composer;III)V",
         "QueueSwipeBackground",
         "swipeState",
         "Landroidx/compose/material3/SwipeToDismissBoxState;",
         "(Landroidx/compose/material3/SwipeToDismissBoxState;Landroidx/compose/runtime/Composer;I)V",
         "QueueSwipeLabel",
         "playNext",
         "(ZLandroidx/compose/runtime/Composer;I)V",
         "SongRowContent",
         "SongRowContent-iG3xaZo",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;JLandroidx/compose/ui/graphics/Color;ZZJZZLandroidx/compose/runtime/Composer;III)V",
         "RowMoreButton",
         "tint",
         "iconSize",
         "RowMoreButton-MBs18nI",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V",
         "ROW_MORE_OUTSET",
         "getROW_MORE_OUTSET",
         "hangIntoGutter",
         "outset",
         "hangIntoGutter-3ABfNKs",
         "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;",
         "PlayingAccent",
         "getPlayingAccent",
         "()J",
         "J",
         "SearchPlayingBars",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "DownloadedBadge",
         "videoId",
         "",
         "DownloadedBadge-3IgeMak",
         "(Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "PullToRefresh",
         "refreshing",
         "onRefresh",
         "state",
         "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "SignInBanner",
         "onSignIn",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "MessageState",
         "message",
         "actionLabel",
         "onAction",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "PillTextField",
         "value",
         "onValueChange",
         "Lkotlin/Function1;",
         "placeholder",
         "enabled",
         "isPassword",
         "container",
         "keyboardOptions",
         "Landroidx/compose/foundation/text/KeyboardOptions;",
         "keyboardActions",
         "Landroidx/compose/foundation/text/KeyboardActions;",
         "PillTextField-mwpFuRA",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZJLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/runtime/Composer;II)V",
         "sharedUi",
         "boxWidth",
         "currentOnSwipeToQueue",
         "titleColor",
         "activeBackground",
         "height"
   }
)
@SourceDebugExtension(
   "SMAP\nCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Common.kt\ncom/music/bitchord/ui/components/CommonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 18 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 19 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,919:1\n66#2:920\n66#2:921\n66#2:922\n66#2:923\n49#2:924\n63#2:925\n68#2:926\n52#2,9:927\n66#2:1324\n49#2:1451\n49#2:1587\n49#2:1589\n1128#3,6:936\n1128#3,6:942\n1128#3,6:948\n1128#3,6:954\n1128#3,6:960\n1128#3,6:966\n1128#3,6:972\n1128#3,6:1251\n99#4,6:978\n106#4:1009\n99#4:1010\n95#4,10:1011\n106#4:1048\n99#4:1050\n96#4,9:1051\n106#4:1209\n99#4,6:1293\n106#4:1330\n99#4:1377\n96#4,9:1378\n106#4:1449\n81#5,6:984\n88#5,6:999\n96#5:1008\n81#5,6:1021\n88#5,6:1036\n96#5:1047\n81#5,6:1060\n88#5,6:1075\n81#5,6:1092\n88#5,6:1107\n96#5:1117\n81#5,6:1130\n88#5,6:1145\n96#5:1157\n81#5,6:1170\n88#5,6:1185\n96#5:1196\n96#5:1208\n81#5,6:1221\n88#5,6:1236\n96#5:1245\n81#5,6:1269\n88#5,6:1284\n81#5,6:1299\n88#5,6:1314\n96#5:1329\n96#5:1333\n81#5,6:1348\n88#5,6:1363\n96#5:1372\n81#5,6:1387\n88#5,6:1402\n81#5,6:1419\n88#5,6:1434\n96#5:1443\n96#5:1448\n81#5,6:1459\n88#5,6:1474\n96#5:1483\n81#5,6:1497\n88#5,6:1512\n96#5:1521\n391#6,9:990\n400#6,3:1005\n391#6,9:1027\n400#6:1042\n401#6,2:1045\n391#6,9:1066\n400#6:1081\n391#6,9:1098\n400#6:1113\n401#6,2:1115\n391#6,9:1136\n400#6:1151\n401#6,2:1155\n391#6,9:1176\n400#6:1191\n401#6,2:1194\n401#6,2:1206\n391#6,9:1227\n400#6,3:1242\n391#6,9:1275\n400#6:1290\n391#6,9:1305\n400#6:1320\n401#6,2:1327\n401#6,2:1331\n391#6,9:1354\n400#6,3:1369\n391#6,9:1393\n400#6:1408\n391#6,9:1425\n400#6,3:1440\n401#6,2:1446\n391#6,9:1465\n400#6,3:1480\n391#6,9:1503\n400#6,3:1518\n122#7:1043\n122#7:1044\n122#7:1049\n122#7:1082\n122#7:1114\n122#7:1119\n122#7:1152\n122#7:1153\n122#7:1154\n122#7:1159\n122#7:1192\n122#7:1198\n122#7:1199\n122#7:1200\n122#7:1201\n122#7:1202\n122#7:1203\n122#7:1204\n122#7:1205\n122#7:1210\n122#7:1211\n122#7:1258\n122#7:1259\n122#7:1291\n122#7:1292\n122#7:1322\n122#7:1323\n122#7:1325\n122#7:1335\n122#7:1336\n122#7:1374\n122#7:1375\n122#7:1376\n122#7:1445\n122#7:1450\n122#7:1452\n122#7:1485\n122#7:1486\n122#7:1487\n122#7:1585\n122#7:1586\n122#7:1588\n122#7:1590\n122#7:1591\n122#7:1592\n122#7:1593\n122#7:1594\n122#7:1595\n122#7:1596\n122#7:1597\n122#7:1598\n70#8:1083\n68#8,8:1084\n77#8:1118\n70#8:1120\n67#8,9:1121\n77#8:1158\n70#8:1212\n68#8,8:1213\n77#8:1246\n70#8:1260\n68#8,8:1261\n77#8:1334\n70#8:1338\n67#8,9:1339\n77#8:1373\n70#8:1488\n68#8,8:1489\n77#8:1522\n87#9:1160\n84#9,9:1161\n94#9:1197\n87#9:1409\n84#9,9:1410\n94#9:1444\n87#9,6:1453\n94#9:1484\n1#10:1193\n1749#11:1247\n1782#11,3:1248\n1785#11:1257\n2068#11:1321\n2069#11:1326\n75#12:1337\n54#13:1523\n85#14:1524\n70#14:1530\n60#14:1555\n70#14:1558\n80#15:1525\n113#15,2:1526\n85#16:1528\n85#16:1581\n85#16:1582\n85#16:1583\n85#16:1584\n61#17:1529\n57#17:1554\n61#17:1557\n22#18:1531\n22#18:1556\n202#19,8:1532\n249#19,14:1540\n202#19,8:1559\n249#19,14:1567\n*S KotlinDebug\n*F\n+ 1 Common.kt\ncom/music/bitchord/ui/components/CommonKt\n*L\n179#1:920\n196#1:921\n213#1:922\n240#1:923\n282#1:924\n282#1:925\n285#1:926\n285#1:927,9\n728#1:1324\n837#1:1451\n111#1:1587\n122#1:1589\n358#1:936,6\n359#1:942,6\n364#1:948,6\n375#1:954,6\n402#1:960,6\n424#1:966,6\n452#1:972,6\n699#1:1251,6\n449#1:978,6\n449#1:1009\n476#1:1010\n476#1:1011,10\n476#1:1048\n521#1:1050\n521#1:1051,9\n521#1:1209\n719#1:1293,6\n719#1:1330\n798#1:1377\n798#1:1378,9\n798#1:1449\n449#1:984,6\n449#1:999,6\n449#1:1008\n476#1:1021,6\n476#1:1036,6\n476#1:1047\n521#1:1060,6\n521#1:1075,6\n535#1:1092,6\n535#1:1107,6\n535#1:1117\n558#1:1130,6\n558#1:1145,6\n558#1:1157\n581#1:1170,6\n581#1:1185,6\n581#1:1196\n521#1:1208\n657#1:1221,6\n657#1:1236,6\n657#1:1245\n712#1:1269,6\n712#1:1284,6\n719#1:1299,6\n719#1:1314,6\n719#1:1329\n712#1:1333\n781#1:1348,6\n781#1:1363,6\n781#1:1372\n798#1:1387,6\n798#1:1402,6\n808#1:1419,6\n808#1:1434,6\n808#1:1443\n798#1:1448\n834#1:1459,6\n834#1:1474,6\n834#1:1483\n885#1:1497,6\n885#1:1512,6\n885#1:1521\n449#1:990,9\n449#1:1005,3\n476#1:1027,9\n476#1:1042\n476#1:1045,2\n521#1:1066,9\n521#1:1081\n535#1:1098,9\n535#1:1113\n535#1:1115,2\n558#1:1136,9\n558#1:1151\n558#1:1155,2\n581#1:1176,9\n581#1:1191\n581#1:1194,2\n521#1:1206,2\n657#1:1227,9\n657#1:1242,3\n712#1:1275,9\n712#1:1290\n719#1:1305,9\n719#1:1320\n719#1:1327,2\n712#1:1331,2\n781#1:1354,9\n781#1:1369,3\n798#1:1393,9\n798#1:1408\n808#1:1425,9\n808#1:1440,3\n798#1:1446,2\n834#1:1465,9\n834#1:1480,3\n885#1:1503,9\n885#1:1518,3\n481#1:1043\n483#1:1044\n528#1:1049\n536#1:1082\n546#1:1114\n558#1:1119\n568#1:1152\n569#1:1153\n570#1:1154\n580#1:1159\n587#1:1192\n603#1:1198\n608#1:1199\n612#1:1200\n617#1:1201\n621#1:1202\n623#1:1203\n624#1:1204\n629#1:1205\n655#1:1210\n660#1:1211\n714#1:1258\n715#1:1259\n720#1:1291\n721#1:1292\n727#1:1322\n728#1:1323\n729#1:1325\n753#1:1335\n758#1:1336\n801#1:1374\n802#1:1375\n805#1:1376\n822#1:1445\n837#1:1450\n839#1:1452\n888#1:1485\n889#1:1486\n890#1:1487\n101#1:1585\n111#1:1586\n119#1:1588\n138#1:1590\n147#1:1591\n164#1:1592\n188#1:1593\n205#1:1594\n232#1:1595\n251#1:1596\n254#1:1597\n675#1:1598\n535#1:1083\n535#1:1084,8\n535#1:1118\n558#1:1120\n558#1:1121,9\n558#1:1158\n657#1:1212\n657#1:1213,8\n657#1:1246\n712#1:1260\n712#1:1261,8\n712#1:1334\n781#1:1338\n781#1:1339,9\n781#1:1373\n885#1:1488\n885#1:1489,8\n885#1:1522\n581#1:1160\n581#1:1161,9\n581#1:1197\n808#1:1409\n808#1:1410,9\n808#1:1444\n834#1:1453,6\n834#1:1484\n693#1:1247\n693#1:1248,3\n693#1:1257\n724#1:1321\n724#1:1326\n780#1:1337\n424#1:1523\n424#1:1524\n455#1:1530\n459#1:1555\n459#1:1558\n359#1:1525\n359#1:1526,2\n361#1:1528\n448#1:1581\n509#1:1582\n513#1:1583\n695#1:1584\n455#1:1529\n459#1:1554\n459#1:1557\n455#1:1531\n459#1:1556\n455#1:1532,8\n455#1:1540,14\n459#1:1559,8\n459#1:1567,14\n*E\n"
)
public final class CommonKt {
   private static final float PAGE_GUTTER;
   private static final float BAR_GUTTER;
   private static final float ROW_DIVIDER_INSET;
   private static final float TRACK_NUMBER_WIDTH;
   private static final float NUMBERED_ROW_DIVIDER_INSET;
   private static final float FLOATING_BAR_MAX_WIDTH;
   private static final float SHELF_CARD_WIDTH;
   private static final float HERO_CARD_FRACTION = 0.7F;
   private static final float HERO_CARD_MAX_WIDTH;
   public static final float HERO_CARD_RATIO = 0.92F;
   public static final float MADE_FOR_YOU_RATIO = 0.78F;
   private static final float MADE_FOR_YOU_FRACTION = 0.24F;
   private static final float MADE_FOR_YOU_MAX_WIDTH;
   public static final float LANDSCAPE_CARD_RATIO = 1.5F;
   private static final float LANDSCAPE_CARD_FRACTION = 0.3F;
   private static final float LANDSCAPE_CARD_MAX_WIDTH;
   private static final float TRACK_COLUMN_FRACTION = 0.88F;
   private static final float TRACK_COLUMN_MAX_WIDTH;
   private static final float LIBRARY_GRID_MIN_CARD_WIDTH;
   private static final float LIBRARY_GRID_SPACING;
   private static final int LIBRARY_GRID_MIN_COLUMNS = 2;
   private static final int LIBRARY_GRID_MAX_COLUMNS = 6;
   private static final float ROW_MORE_OUTSET;
   private static final long PlayingAccent = ColorKt.Color(4294658658L);

   public static final float getPAGE_GUTTER() {
      return PAGE_GUTTER;
   }

   public static final float getBAR_GUTTER() {
      return BAR_GUTTER;
   }

   public static final float getROW_DIVIDER_INSET() {
      return ROW_DIVIDER_INSET;
   }

   public static final float getTRACK_NUMBER_WIDTH() {
      return TRACK_NUMBER_WIDTH;
   }

   public static final float getNUMBERED_ROW_DIVIDER_INSET() {
      return NUMBERED_ROW_DIVIDER_INSET;
   }

   public static final float getFLOATING_BAR_MAX_WIDTH() {
      return FLOATING_BAR_MAX_WIDTH;
   }

   public static final float getSHELF_CARD_WIDTH() {
      return SHELF_CARD_WIDTH;
   }

   public static final float heroCardWidth_0680j_4/* $VF was: heroCardWidth-0680j_4 */(float available) {
      float var1 = available;
      float other$iv = 0.7F;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return ComparisonsKt.minOf(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var1 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(HERO_CARD_MAX_WIDTH)
         )
         .unbox_impl/* $VF was: unbox-impl */();
   }

   public static final float madeForYouCardWidth_0680j_4/* $VF was: madeForYouCardWidth-0680j_4 */(float available) {
      float var1 = available;
      float other$iv = 0.24F;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return ComparisonsKt.minOf(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var1 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(MADE_FOR_YOU_MAX_WIDTH)
         )
         .unbox_impl/* $VF was: unbox-impl */();
   }

   public static final float landscapeCardWidth_0680j_4/* $VF was: landscapeCardWidth-0680j_4 */(float available) {
      float var1 = available;
      float other$iv = 0.3F;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return ComparisonsKt.minOf(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var1 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_CARD_MAX_WIDTH)
         )
         .unbox_impl/* $VF was: unbox-impl */();
   }

   public static final float trackColumnWidth_0680j_4/* $VF was: trackColumnWidth-0680j_4 */(float available) {
      float var1 = available;
      float other$iv = 0.88F;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return ComparisonsKt.minOf(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var1 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(TRACK_COLUMN_MAX_WIDTH)
         )
         .unbox_impl/* $VF was: unbox-impl */();
   }

   public static final float getLIBRARY_GRID_SPACING() {
      return LIBRARY_GRID_SPACING;
   }

   @NotNull
   public static final LibraryGridSpec libraryGrid_0680j_4/* $VF was: libraryGrid-0680j_4 */(float available) {
      float columns = available;
      float var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LIBRARY_GRID_SPACING;
      int var4/* $VF was: $i$f$plus-5rwHm24 */ = 0;
      columns = Dp.constructor_impl/* $VF was: constructor-impl */(columns + var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LIBRARY_GRID_MIN_CARD_WIDTH;
      float var13/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = LIBRARY_GRID_SPACING;
      int var5/* $VF was: $i$f$plus-5rwHm24x */ = 0;
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = Dp.constructor_impl/* $VF was: constructor-impl */(
         var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ + var13/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */
      );
      var4/* $VF was: $i$f$plus-5rwHm24 */ = 0;
      int raw = (int)(columns / var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      int columnsx = RangesKt.coerceIn(raw, 2, 6);
      float var15 = available;
      float var17 = LIBRARY_GRID_SPACING;
      int other$iv = columnsx - 1;
      int var7/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var18 = Dp.constructor_impl/* $VF was: constructor-impl */(var17 * other$iv);
      other$iv = 0;
      float var16 = Dp.constructor_impl/* $VF was: constructor-impl */(var15 - var18);
      var5/* $VF was: $i$f$plus-5rwHm24x */ = columnsx;
      other$iv = 0;
      var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = Dp.constructor_impl/* $VF was: constructor-impl */(
         var16 / var5/* $VF was: $i$f$plus-5rwHm24x */
      );
      return new LibraryGridSpec(columnsx, var3/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */, null);
   }

   @FunctionKeyMeta(key = 1672992508, startOffset = 13519, endOffset = 19627)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SongRow_W3f8wQw/* $VF was: SongRow-W3f8wQw */(
      @NotNull Song song,
      @NotNull Function0<Unit> onClick,
      @Nullable Modifier modifier,
      @Nullable Function0<Unit> onLongPress,
      @Nullable Function0<Unit> onMore,
      @Nullable Function0<Unit> onSwipeToQueue,
      long rowBackground,
      @Nullable Integer trackNumber,
      long subtitleColor,
      @Nullable Color downloadedTint,
      boolean isCurrent,
      boolean isPlaying,
      long activeTint,
      boolean searchPlayingStyle,
      boolean selected,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var21
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1672992508);
      ComposerKt.sourceInformation(
         $composer,
         "C(SongRow)N(song,onClick,modifier,onLongPress,onMore,onSwipeToQueue,rowBackground:c#ui.graphics.Color,trackNumber,subtitleColor:c#ui.graphics.Color,downloadedTint:c#ui.graphics.Color,isCurrent,isPlaying,activeTint:c#ui.graphics.Color,searchPlayingStyle,selected)356@16153L17,357@16198L58,358@16277L36,360@16348L36,363@16468L578,374@17078L31,362@16407L709,401@18053L811,401@18016L848,423@18959L33,424@19022L36,425@19066L559,421@18870L755:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var21 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var21 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 2048 : 1024;
      }

      if ((var21 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMore) ? 16384 : 8192;
      }

      if ((var21 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onSwipeToQueue) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= (var21 & 64) == 0 && $composer.changed(rowBackground) ? 1048576 : 524288;
      }

      if ((var21 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(trackNumber) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= (var21 & 256) == 0 && $composer.changed(subtitleColor) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= (var21 & 512) == 0 && $composer.changed(downloadedTint) ? 536870912 : 268435456;
      }

      if ((var21 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(isCurrent) ? 4 : 2;
      }

      if ((var21 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(isPlaying) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= (var21 & 4096) == 0 && $composer.changed(activeTint) ? 256 : 128;
      }

      if ((var21 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(searchPlayingStyle) ? 2048 : 1024;
      }

      if ((var21 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(selected) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 9363) != 9362, $dirty & 1)) {
         $composer.startDefaults();
         ComposerKt.sourceInformation($composer, "320@14412L11,333@14986L11,344@15549L11,350@15877L11");
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var21 & 64) != 0) {
               $dirty &= -3670017;
            }

            if ((var21 & 256) != 0) {
               $dirty &= -234881025;
            }

            if ((var21 & 512) != 0) {
               $dirty &= -1879048193;
            }

            if ((var21 & 4096) != 0) {
               $dirty1 &= -897;
            }
         } else {
            if ((var21 & 4) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var21 & 8) != 0) {
               onLongPress = null;
            }

            if ((var21 & 16) != 0) {
               onMore = null;
            }

            if ((var21 & 32) != 0) {
               onSwipeToQueue = null;
            }

            if ((var21 & 64) != 0) {
               rowBackground = MaterialTheme.INSTANCE
                  .getColorScheme($composer, MaterialTheme.$stable)
                  .getBackground_0d7_KjU/* $VF was: getBackground-0d7_KjU */();
               $dirty &= -3670017;
            }

            if ((var21 & 128) != 0) {
               trackNumber = null;
            }

            if ((var21 & 256) != 0) {
               subtitleColor = MaterialTheme.INSTANCE
                  .getColorScheme($composer, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
               $dirty &= -234881025;
            }

            if ((var21 & 512) != 0) {
               downloadedTint = Color.box_impl/* $VF was: box-impl */(
                  MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */()
               );
               $dirty &= -1879048193;
            }

            if ((var21 & 1024) != 0) {
               isCurrent = false;
            }

            if ((var21 & 2048) != 0) {
               isPlaying = false;
            }

            if ((var21 & 4096) != 0) {
               activeTint = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
               $dirty1 &= -897;
            }

            if ((var21 & 8192) != 0) {
               searchPlayingStyle = false;
            }

            if ((var21 & 16384) != 0) {
               selected = false;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1672992508, $dirty, $dirty1, "com.music.bitchord.ui.components.SongRow (Common.kt:355)");
         }

         final Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1428117270, "CC(remember):Common.kt#9igjgp");
         Composer currentOnSwipeToQueue$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = currentOnSwipeToQueue$delegate.rememberedValue();
         int var31/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var32/* $VF was: $i$a$-cache-CommonKt$SongRow$swipeStateHolder$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            currentOnSwipeToQueue$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableFloatState boxWidth$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState swipeStateHolder = boxWidth$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 1428119776, "CC(remember):Common.kt#9igjgp");
         Composer var45 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var31/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var45.rememberedValue();
         int var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var31/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var33/* $VF was: $i$a$-cache-CommonKt$SongRow$boxWidth$2 */ = 0;
            Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F);
            var45.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var31/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableFloatState var43 = (MutableFloatState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         boxWidth$delegate = var43;
         State currentOnSwipeToQueue$delegatex = SnapshotStateKt.rememberUpdatedState(onSwipeToQueue, $composer, 14 & $dirty >> 15);
         var10000 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1428126430, "CC(remember):Common.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = $composer.changed(currentOnSwipeToQueue$delegatex) | $composer.changed(haptics);
         var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var93;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var93 = (Function1)it$ivx;
         } else {
            Object var38 = null;
            int var35/* $VF was: $i$a$-cache-CommonKt$SongRow$swipeState$1 */ = 0;
            var93 = CommonKt::SongRow_W3f8wQw$lambda$5$0;
            var10000 = var38;
            Object value$iv = var93;
            it$iv.updateRememberedValue(value$iv);
            var93 = (Function1)value$iv;
         }

         Function1 var48 = var93;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var93 = var48;
         ComposerKt.sourceInformationMarkerStart($composer, 1428145403, "CC(remember):Common.kt#9igjgp");
         it$iv = $composer;
         invalid$ivxx = false;
         var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         it$ivx = it$iv.rememberedValue();
         var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10002;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Function1 var39 = var48;
            Object var82 = var10000;
            int var76/* $VF was: $i$a$-cache-CommonKt$SongRow$swipeState$2 */ = 0;
            Function1 var40 = CommonKt::SongRow_W3f8wQw$lambda$6$0;
            var10000 = var82;
            var93 = var39;
            Object value$iv = var40;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$ivx;
         }

         Function1 var49 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final SwipeToDismissBoxState swipeState = SwipeToDismissBoxKt.rememberSwipeToDismissBoxState(
            (SwipeToDismissBoxValue)var10000, var93, var49, $composer, 384, 1
         );
         swipeStateHolder.setValue(swipeState);
         if (onSwipeToQueue == null) {
            $composer.startReplaceGroup(1322961666);
            ComposerKt.sourceInformation($composer, "379@17200L517");
            Function0 var10003 = onMore;
            if (onMore == null) {
               var10003 = onLongPress;
            }

            SongRowContent_iG3xaZo/* $VF was: SongRowContent-iG3xaZo */(
               song,
               onClick,
               onLongPress,
               var10003,
               modifier,
               trackNumber,
               subtitleColor,
               downloadedTint,
               isCurrent,
               isPlaying,
               activeTint,
               searchPlayingStyle,
               selected,
               $composer,
               14 & $dirty
                  | 112 & $dirty
                  | 896 & $dirty >> 3
                  | 57344 & $dirty << 6
                  | 458752 & $dirty >> 6
                  | 3670016 & $dirty >> 6
                  | 29360128 & $dirty >> 6
                  | 234881024 & $dirty1 << 24
                  | 1879048192 & $dirty1 << 24,
               14 & $dirty1 >> 6 | 112 & $dirty1 >> 6 | 896 & $dirty1 >> 6,
               0
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var91 = $composer.endRestartGroup();
            if (var91 != null) {
               var91.updateScope(CommonKt::SongRow_W3f8wQw$lambda$7);
            }

            return;
         }

         $composer.startReplaceGroup(1323488294);
         $composer.endReplaceGroup();
         SwipeToDismissBoxState var89 = swipeState;
         Float var95 = SongRow_W3f8wQw$lambda$2(boxWidth$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1428177383, "CC(remember):Common.kt#9igjgp");
         it$iv = $composer;
         invalid$ivxx = $composer.changedInstance(swipeState) | $composer.changed(haptics);
         var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         it$ivx = it$iv.rememberedValue();
         var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            Float var85 = var95;
            SwipeToDismissBoxState var83 = swipeState;
            int var78/* $VF was: $i$a$-cache-CommonKt$SongRow$2 */ = 0;
            Function2 var86 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               float F$0;
               Object L$0;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0: {
                        ResultKt.throwOnFailure($result);
                        if (CommonKt.SongRow_W3f8wQw$lambda$2(boxWidth$delegate) <= 0.0F) {
                           return Unit.INSTANCE;
                        }

                        final float armAt = CommonKt.SongRow_W3f8wQw$lambda$2(boxWidth$delegate) * 0.45F;
                        final BooleanRef armed = new BooleanRef();
                        Flow var10000x = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                        FlowCollector var10001 = new FlowCollector() {
                           public final Object emit(float offset, Continuation<? super Unit> $completionx) {
                              float travelled = Math.abs(offset);
                              if (!armed.element && travelled >= armAt) {
                                 armed.element = true;
                                 haptics.play(Haptic.Tick);
                              } else if (armed.element && travelled < armAt * 0.8F) {
                                 armed.element = false;
                              }

                              return Unit.INSTANCE;
                           }
                        };
                        Continuation var10002x = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(armed);
                        this.F$0 = armAt;
                        this.label = 1;
                        if (var10000x.collect(var10001, var10002x) == var4) {
                           return var4;
                        }
                        break;
                     }
                     case 1: {
                        float armAt = this.F$0;
                        BooleanRef armed = (BooleanRef)this.L$0;
                        ResultKt.throwOnFailure($result);
                        break;
                     }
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

               private static final float invokeSuspend$lambda$0(SwipeToDismissBoxState $swipeState) {
                  float var1;
                  try {
                     var1 = $swipeState.requireOffset();
                  } catch (Exception e) {
                     var1 = 0.0F;
                  }

                  return var1;
               }
            });
            var89 = var83;
            var95 = var85;
            Object value$iv = var86;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var50 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var89, var95, var50, $composer, SwipeToDismissBoxState.$stable);
         Modifier var90 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, 1428205597, "CC(remember):Common.kt#9igjgp");
         Composer var61 = $composer;
         boolean invalid$ivxxx = false;
         it$ivx = 0;
         var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)var61.rememberedValue();
         int var79/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            Modifier var84 = modifier;
            int var81/* $VF was: $i$a$-cache-CommonKt$SongRow$3 */ = 0;
            var93 = CommonKt::SongRow_W3f8wQw$lambda$9$0;
            var90 = var84;
            Object value$iv = var93;
            var61.updateRememberedValue(value$iv);
            var93 = (Function1)value$iv;
         } else {
            var93 = var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         Function1 var56 = var93;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var51 = OnRemeasuredModifierKt.onSizeChanged(var90, var56);
         SwipeToDismissBoxKt.SwipeToDismissBox(
            swipeState,
            ComposableLambdaKt.rememberComposableLambda(-807810406, true, CommonKt::SongRow_W3f8wQw$lambda$10, $composer, 54),
            var51,
            false,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(1684858335, true, CommonKt::SongRow_W3f8wQw$lambda$11, $composer, 54),
            $composer,
            1572912 | SwipeToDismissBoxState.$stable,
            56
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var92 = $composer.endRestartGroup();
      if (var92 != null) {
         var92.updateScope(CommonKt::SongRow_W3f8wQw$lambda$12);
      }
   }

   @FunctionKeyMeta(key = 1050995234, startOffset = 19689, endOffset = 20812)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void QueueSwipeBackground(SwipeToDismissBoxState swipeState, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1050995234);
      ComposerKt.sourceInformation($composer, "C(QueueSwipeBackground)N(swipeState)447@19799L29,451@19922L565,463@20526L11,448@19833L977:Common.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= (($changed & 8) == 0 ? $composer.changed(swipeState) : $composer.changedInstance(swipeState)) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1050995234, $dirty, -1, "com.music.bitchord.ui.components.QueueSwipeBackground (Common.kt:446)");
         }

         State playNext$delegate = FlowExtKt.collectAsStateWithLifecycle(
            AppUi.INSTANCE.getHost().getSwipeToPlayNext(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, 689113335, "CC(remember):Common.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(swipeState);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var47;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var47 = (Function1)it$iv;
         } else {
            Modifier var36 = var10000;
            int var12/* $VF was: $i$a$-cache-CommonKt$QueueSwipeBackground$1 */ = 0;
            var47 = CommonKt::QueueSwipeBackground$lambda$1$0;
            var10000 = var36;
            Object value$iv = var47;
            $this$cache$iv.updateRememberedValue(value$iv);
            var47 = (Function1)value$iv;
         }

         Function1 var6 = var47;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var5 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               DrawModifierKt.drawWithContent(var10000, var6),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */(),
                  0.18F,
                  0.0F,
                  0.0F,
                  0.0F,
                  14,
                  null
               ),
               null,
               2,
               null
            ),
            PAGE_GUTTER,
            0.0F,
            2,
            null
         );
         Vertical var38 = Alignment.Companion.getCenterVertically();
         HorizontalOrVertical var39 = Arrangement.INSTANCE.getSpaceBetween();
         Modifier var40 = var5;
         Horizontal var41 = var39;
         it$iv = var38;
         Composer var43 = $composer;
         short var44 = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var43, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var41, (Vertical)it$iv, var43, 14 & var44 >> 3 | 112 & var44 >> 3);
         Modifier modifier$iv$iv = var40;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var43;
         int $changed$iv$iv = 112 & var44 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var44 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$QueueSwipeBackground_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-CommonKt$QueueSwipeBackground$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1077891094, "C468@20745L25,469@20779L25:Common.kt#3tkdi1");
         QueueSwipeLabel(QueueSwipeBackground$lambda$0(playNext$delegate), $composerx, 0);
         QueueSwipeLabel(QueueSwipeBackground$lambda$0(playNext$delegate), $composerx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var43);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var46 = $composer.endRestartGroup();
      if (var46 != null) {
         var46.updateScope(CommonKt::QueueSwipeBackground$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -140308957, startOffset = 20834, endOffset = 21454)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void QueueSwipeLabel(boolean playNext, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-140308957);
      ComposerKt.sourceInformation($composer, "C(QueueSwipeLabel)N(playNext)475@20879L573:Common.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(playNext) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-140308957, $dirty, -1, "com.music.bitchord.ui.components.QueueSwipeLabel (Common.kt:474)");
         }

         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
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
         RowScope $this$QueueSwipeLabel_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-CommonKt$QueueSwipeLabel$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1238151093, "C479@21104L11,476@20941L238,482@21188L28,484@21250L72,485@21358L10,486@21416L11,483@21225L221:Common.kt#3tkdi1"
         );
         ImageVector $this$dp$iv = playNext ? PlaylistPlayKt.getPlaylistPlay(Rounded.INSTANCE) : PlaylistAddKt.getPlaylistAdd(Rounded.INSTANCE);
         long var33 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 20;
         int $i$f$getDp = 0;
         Modifier var37 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$iv, null, var37, var33, $composerx, 432, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 6;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         String var43 = StringResourcesKt.stringResource(
            playNext ? String0_commonMainKt.getPlay_next(Res.string.INSTANCE) : String1_commonMainKt.getQueue(Res.string.INSTANCE), $composerx, 0
         );
         TextStyle var44 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
         long var39 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var43, null, var39, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var44, $composerx, 0, 0, 65530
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

      ScopeUpdateScope var46 = $composer.endRestartGroup();
      if (var46 != null) {
         var46.updateScope(CommonKt::QueueSwipeLabel$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 2132229636, startOffset = 21517, endOffset = 27794)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SongRowContent_iG3xaZo/* $VF was: SongRowContent-iG3xaZo */(
      Song song,
      Function0<Unit> onClick,
      Function0<Unit> onLongPress,
      Function0<Unit> onMore,
      Modifier modifier,
      Integer trackNumber,
      long subtitleColor,
      Color downloadedTint,
      boolean isCurrent,
      boolean isPlaying,
      long activeTint,
      boolean searchPlayingStyle,
      boolean selected,
      Composer $composer,
      int $changed,
      int $changed1,
      int var18
   ) {
      $composer = $composer.startRestartGroup(2132229636);
      ComposerKt.sourceInformation(
         $composer,
         "C(SongRowContent)N(song,onClick,onLongPress,onMore,modifier,trackNumber,subtitleColor:c#ui.graphics.Color,downloadedTint:c#ui.graphics.Color,isCurrent,isPlaying,activeTint:c#ui.graphics.Color,searchPlayingStyle,selected)508@22058L153,512@22240L169,525@22816L68,520@22649L5143:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onMore) ? 2048 : 1024;
      }

      if ((var18 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var18 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(trackNumber) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= (var18 & 64) == 0 && $composer.changed(subtitleColor) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= (var18 & 128) == 0 && $composer.changed(downloadedTint) ? 8388608 : 4194304;
      }

      if ((var18 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 67108864 : 33554432;
      }

      if ((var18 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= (var18 & 1024) == 0 && $composer.changed(activeTint) ? 4 : 2;
      }

      if ((var18 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(searchPlayingStyle) ? 32 : 16;
      }

      if ((var18 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(selected) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 147) != 146, $dirty & 1)) {
         $composer.startDefaults();
         ComposerKt.sourceInformation($composer, "500@21743L11,501@21816L11,504@21939L11");
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var18 & 64) != 0) {
               $dirty &= -3670017;
            }

            if ((var18 & 128) != 0) {
               $dirty &= -29360129;
            }

            if ((var18 & 1024) != 0) {
               $dirty1 &= -15;
            }
         } else {
            if ((var18 & 16) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var18 & 32) != 0) {
               trackNumber = null;
            }

            if ((var18 & 64) != 0) {
               subtitleColor = MaterialTheme.INSTANCE
                  .getColorScheme($composer, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
               $dirty &= -3670017;
            }

            if ((var18 & 128) != 0) {
               downloadedTint = Color.box_impl/* $VF was: box-impl */(
                  MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */()
               );
               $dirty &= -29360129;
            }

            if ((var18 & 256) != 0) {
               isCurrent = false;
            }

            if ((var18 & 512) != 0) {
               isPlaying = false;
            }

            if ((var18 & 1024) != 0) {
               activeTint = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
               $dirty1 &= -15;
            }

            if ((var18 & 2048) != 0) {
               searchPlayingStyle = false;
            }

            if ((var18 & 4096) != 0) {
               selected = false;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2132229636, $dirty, $dirty1, "com.music.bitchord.ui.components.SongRowContent (Common.kt:507)");
         }

         long var10000;
         if (isCurrent) {
            $composer.startReplaceGroup(373299182);
            $composer.endReplaceGroup();
            var10000 = activeTint;
         } else {
            $composer.startReplaceGroup(373300528);
            ComposerKt.sourceInformation($composer, "509@22146L11");
            long activeBackground$delegate = MaterialTheme.INSTANCE
               .getColorScheme($composer, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            $composer.endReplaceGroup();
            var10000 = activeBackground$delegate;
         }

         State titleColor$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            var10000, null, "song row title", null, $composer, 384, 10
         );
         State activeBackground$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            !isCurrent && !selected
               ? Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()
               : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(activeTint, 0.14F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            "song row background",
            null,
            $composer,
            384,
            10
         );
         boolean matching = SpotifyMatchKt.isMatchPending(song);
         boolean unavailable = SpotifyMatchKt.isMatchMissing(song);
         Modifier var203 = LongPressOriginKt.longPressMenuClickable(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               AlphaKt.alpha(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), unavailable ? 0.45F : 1.0F),
               SongRowContent_iG3xaZo$lambda$1(activeBackground$delegate),
               null,
               2,
               null
            ),
            onClick,
            onLongPress,
            false,
            false,
            $composer,
            112 & $dirty | 896 & $dirty,
            12
         );
         Function0 var10001 = onMore;
         if (onMore == null) {
            var10001 = onLongPress;
         }

         Modifier var204 = ContextClick_jvmKt.contextClick(var203, var10001);
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         Modifier var91 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var204, PAGE_GUTTER, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var91;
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
         int var45/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var48/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$SongRowContent_iG3xaZo_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var52/* $VF was: $i$a$-Row-CommonKt$SongRowContent$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1586619312, "C579@25480L71,580@25560L643:Common.kt#3tkdi1");
         if (trackNumber != null) {
            $composerx.startReplaceGroup(-1586705865);
            ComposerKt.sourceInformation($composerx, "534@23277L932");
            Modifier var210 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, TRACK_NUMBER_WIDTH);
            int $this$dp$ivx = 52;
            int $i$f$getDpx = 0;
            Modifier var95 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var210, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            Alignment var106 = Alignment.Companion.getCenter();
            Composer var117 = $composerx;
            byte var123 = 54;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var117, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var106, propagateMinConstraints$iv);
            Modifier var141 = var95;
            MeasurePolicy var143 = measurePolicy$ivx;
            Composer var145 = var117;
            int var147 = 112 & var123 << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(var145, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var145, 0));
            CompositionLocalMap localMap$iv$ivx = var145.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var145, var141);
            Function0 var157 = ComposeUiNode.Companion.getConstructor();
            Composer var159 = var145;
            int var161 = 6 | 896 & var147 << 6;
            int $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(var159, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var159.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var159.startReusableNode();
            if (var159.getInserting()) {
               var159.createNode(var157);
            } else {
               var159.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var159);
            int var167/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var143, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var169 = 14 & var161 >> 6;
            Composer $composer$ivxx = var159;
            int var173/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var175 = 6 | 112 & var123 >> 6;
            Composer var177 = $composer$ivxx;
            BoxScope $this$SongRowContent_iG3xaZo_u24lambda_u242_u240 = BoxScopeInstance.INSTANCE;
            int var181/* $VF was: $i$a$-Box-CommonKt$SongRowContent$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var177, 139488480, "C:Common.kt#3tkdi1");
            if (searchPlayingStyle && isCurrent && isPlaying) {
               var177.startReplaceGroup(139516286);
               ComposerKt.sourceInformation(var177, "539@23505L19");
               SearchPlayingBars(null, var177, 0, 1);
               var177.endReplaceGroup();
            } else if (isCurrent) {
               var177.startReplaceGroup(139625530);
               ComposerKt.sourceInformation(var177, "543@23743L38,541@23585L319");
               ImageVector var183 = isPlaying ? GraphicEqKt.getGraphicEq(Rounded.INSTANCE) : PlayArrowKt.getPlayArrow(Rounded.INSTANCE);
               String var187 = StringResourcesKt.stringResource(String0_commonMainKt.getNow_playing(Res.string.INSTANCE), var177, 0);
               Modifier var211 = Modifier.Companion;
               int $this$dp$ivxx = 22;
               int $i$f$getDpxx = 0;
               Modifier var201 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var211, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var183, var187, var201, activeTint, var177, 384 | 7168 & $dirty1 << 9, 0);
               var177.endReplaceGroup();
            } else {
               var177.startReplaceGroup(139984758);
               ComposerKt.sourceInformation(var177, "550@24049L10,548@23950L227");
               String var184 = String.valueOf(trackNumber.intValue());
               TextStyle var188 = MaterialTheme.INSTANCE.getTypography(var177, MaterialTheme.$stable).getBodyLarge();
               TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
                  var184, null, subtitleColor, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, var188, var177, 896 & $dirty >> 12, 3072, 57338
               );
               var177.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd(var177);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            var159.endNode();
            ComposerKt.sourceInformationMarkerEnd(var159);
            ComposerKt.sourceInformationMarkerEnd(var145);
            ComposerKt.sourceInformationMarkerEnd(var117);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1585588036);
            ComposerKt.sourceInformation($composerx, "557@24239L1030");
            Modifier var205 = Modifier.Companion;
            int $this$dp$ivx = 52;
            int $i$f$getDpx = 0;
            Modifier var93 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var205, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            Composer it = $composerx;
            int $changed$ivxx = 6;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               it, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier modifier$iv$ivx = var93;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = it;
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
            int var73/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var76/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$SongRowContent_iG3xaZo_u24lambda_u242_u241 = BoxScopeInstance.INSTANCE;
            int var80/* $VF was: $i$a$-Box-CommonKt$SongRowContent$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -463608155, "C559@24352L30,558@24283L814:Common.kt#3tkdi1");
            String var206 = PlayerHostKt.rememberRemoteArtworkUrl(song, $composerxx, 14 & $dirty);
            String $this$dp$ivxx = var206 != null ? ModelsKt.artworkAt(var206, 160) : null;
            ContentScale $i$f$getDpxx = ContentScale.Companion.getCrop();
            Modifier var207 = $this$SongRowContent_iG3xaZo_u24lambda_u242_u241.matchParentSize(Modifier.Companion);
            int $this$dp$ivxxx = 8;
            int $i$f$getDpxxx = 0;
            Modifier var208 = ClipKt.clip(
               var207,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
               )
            );
            $this$dp$ivxxx = 8;
            $i$f$getDpxxx = 0;
            Modifier var209 = SongTextKt.thumbnailBorder(
               var208,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
               )
            );
            $this$dp$ivxxx = 8;
            $i$f$getDpxxx = 0;
            Modifier var85 = SongTextKt.thumbnailPlaceholder(
               var209,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
               )
            );
            SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
               $this$dp$ivxx, null, var85, null, null, null, $i$f$getDpxx, 0.0F, null, 0, false, $composerxx, 1572912, 0, 1976
            );
            if (searchPlayingStyle && isCurrent && isPlaying) {
               $composerxx.startReplaceGroup(-462761515);
               ComposerKt.sourceInformation($composerxx, "572@25186L51");
               SearchPlayingBars($this$SongRowContent_iG3xaZo_u24lambda_u242_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-462674064);
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(it);
            $composerx.endReplaceGroup();
         }

         Modifier var212 = Modifier.Companion;
         float var223;
         if (trackNumber == null) {
            int $this$dp$ivx = 14;
            int $i$f$getDpx = 0;
            var223 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         } else {
            var223 = PAGE_GUTTER;
         }

         SpacerKt.Spacer(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var212, var223), $composerx, 0);
         Modifier var97 = RowScope.weight$default($this$SongRowContent_iG3xaZo_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         Composer var118 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var118, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var118, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier var142 = var97;
         MeasurePolicy var144 = measurePolicy$ivx;
         Composer var146 = var118;
         int var148 = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var146, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var146, 0));
         CompositionLocalMap localMap$iv$ivx = var146.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var146, var142);
         Function0 var158 = ComposeUiNode.Companion.getConstructor();
         Composer var160 = var146;
         int var162 = 6 | 896 & var148 << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(var160, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var160.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var160.startReusableNode();
         if (var160.getInserting()) {
            var160.createNode(var158);
         } else {
            var160.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var160);
         int var168/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var144, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int var170 = 14 & var162 >> 6;
         Composer $composer$ivxx = var160;
         int var174/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int var176 = 6 | 112 & $changed$ivxx >> 6;
         Composer var178 = $composer$ivxx;
         ColumnScope $this$SongRowContent_iG3xaZo_u24lambda_u242_u242 = ColumnScopeInstance.INSTANCE;
         int var182/* $VF was: $i$a$-Column-CommonKt$SongRowContent$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var178, 1578731702, "C583@25688L10,581@25602L159,586@25774L29,592@26038L10,587@25816L377:Common.kt#3tkdi1");
         SongTextKt.ExplicitSongTitle_cf5BqRc/* $VF was: ExplicitSongTitle-cf5BqRc */(
            song,
            MaterialTheme.INSTANCE.getTypography(var178, MaterialTheme.$stable).getTitleMedium(),
            SongRowContent_iG3xaZo$lambda$0(titleColor$delegate),
            null,
            var178,
            14 & $dirty,
            8
         );
         Modifier var213 = Modifier.Companion;
         int $this$dp$ivx = 2;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var213, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), var178, 6
         );
         String[] var190 = new String[2];
         String var195 = song.getArtist();
         String var200 = var195;
         byte var202 = 0;
         String[] var86 = var190;
         int var87/* $VF was: $i$a$-takeIf-CommonKt$SongRowContent$1$3$1 */ = 0;
         boolean var88 = !StringsKt.isBlank(var200);
         var86[var202] = var88 ? var195 : null;
         var190[1] = song.getDownloadFormat();
         String var186 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var190), " · ", null, null, 0, null, null, 62, null);
         TextStyle var191 = MaterialTheme.INSTANCE.getTypography(var178, MaterialTheme.$stable).getBodyMedium();
         int var196 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var186, null, subtitleColor, 0L, null, null, null, 0L, null, null, 0L, var196, false, 1, 0, null, var191, var178, 896 & $dirty >> 12, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd(var178);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var160.endNode();
         ComposerKt.sourceInformationMarkerEnd(var160);
         ComposerKt.sourceInformationMarkerEnd(var146);
         ComposerKt.sourceInformationMarkerEnd(var118);
         if (downloadedTint != null) {
            $composerx.startReplaceGroup(-1583619691);
            ComposerKt.sourceInformation($composerx, "599@26254L45");
            DownloadedBadge_3IgeMak/* $VF was: DownloadedBadge-3IgeMak */(
               song.getVideoId(), downloadedTint.unbox_impl/* $VF was: unbox-impl */(), null, $composerx, 112 & $dirty >> 18, 4
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1583553382);
            $composerx.endReplaceGroup();
         }

         if (selected) {
            $composerx.startReplaceGroup(-1583521731);
            ComposerKt.sourceInformation($composerx, "602@26346L28,605@26473L35,603@26387L220");
            Modifier var214 = Modifier.Companion;
            int $this$dp$ivxx = 8;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var214, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            ImageVector var99 = CheckCircleKt.getCheckCircle(Rounded.INSTANCE);
            String var110 = StringResourcesKt.stringResource(String1_commonMainKt.getSelected(Res.string.INSTANCE), $composerx, 0);
            Modifier var215 = Modifier.Companion;
            int $this$dp$ivxxx = 20;
            $changed$ivxx = 0;
            Modifier var134 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var215, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var99, var110, var134, activeTint, $composerx, 384 | 7168 & $dirty1 << 9, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1583247846);
            $composerx.endReplaceGroup();
         }

         if (isCurrent && trackNumber == null && (!searchPlayingStyle || !isPlaying)) {
            $composerx.startReplaceGroup(-1583152862);
            ComposerKt.sourceInformation($composerx, "611@26716L28,614@26899L38,612@26757L279");
            Modifier var216 = Modifier.Companion;
            int $this$dp$ivxx = 8;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var216, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            ImageVector var101 = isPlaying ? GraphicEqKt.getGraphicEq(Rounded.INSTANCE) : PlayArrowKt.getPlayArrow(Rounded.INSTANCE);
            String var112 = StringResourcesKt.stringResource(String0_commonMainKt.getNow_playing(Res.string.INSTANCE), $composerx, 0);
            Modifier var217 = Modifier.Companion;
            int $this$dp$ivxxx = 20;
            $changed$ivxx = 0;
            Modifier var135 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var217, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var101, var112, var135, activeTint, $composerx, 384 | 7168 & $dirty1 << 9, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1582822278);
            $composerx.endReplaceGroup();
         }

         if (matching) {
            $composerx.startReplaceGroup(-1582792363);
            ComposerKt.sourceInformation($composerx, "620@27083L28,621@27124L164");
            Modifier var218 = Modifier.Companion;
            int $this$dp$ivxx = 8;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var218, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            Modifier var219 = Modifier.Companion;
            int $this$dp$ivxxx = 16;
            int $i$f$getDpxxx = 0;
            var97 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var219, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            int $this$dp$ivxxxx = 2;
            int $i$f$getDpxxxx = 0;
            float var115 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx);
            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               var97, subtitleColor, var115, 0L, 0, $composerx, 390 | 112 & $dirty >> 15, 24
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1582526042);
            ComposerKt.sourceInformation($composerx, "");
            String var116 = song.getDurationText();
            if (var116 == null) {
               $composerx.startReplaceGroup(-1582526043);
               $composerx.endReplaceGroup();
               Object var220 = null;
            } else {
               $composerx.startReplaceGroup(-1582526042);
               ComposerKt.sourceInformation($composerx, "*628@27359L28,631@27483L10,629@27404L163");
               String it = var116;
               $changed$ivxx = 0;
               Modifier var221 = Modifier.Companion;
               $i$f$Column = 8;
               int $i$f$getDpxx = 0;
               SpacerKt.Spacer(
                  SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var221, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column)), $composerx, 6
               );
               TextStyle var131 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
               TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
                  it, null, subtitleColor, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var131, $composerx, 896 & $dirty >> 12, 0, 65530
               );
               $composerx.endReplaceGroup();
            }

            $composerx.endReplaceGroup();
         }

         if (onMore != null && !matching && !unavailable) {
            $composerx.startReplaceGroup(-1582141053);
            ComposerKt.sourceInformation($composerx, "638@27745L31");
            RowMoreButton_MBs18nI/* $VF was: RowMoreButton-MBs18nI */(onMore, null, 0L, 0.0F, $composerx, 14 & $dirty >> 9, 14);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1582088198);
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

      ScopeUpdateScope var222 = $composer.endRestartGroup();
      if (var222 != null) {
         var222.updateScope(CommonKt::SongRowContent_iG3xaZo$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -1419359809, startOffset = 28114, endOffset = 28725)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void RowMoreButton_MBs18nI/* $VF was: RowMoreButton-MBs18nI */(
      @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, long tint, float iconSize, @Nullable Composer $composer, int $changed, int var7
   ) {
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1419359809);
      ComposerKt.sourceInformation(
         $composer, "C(RowMoreButton)N(onClick,modifier,tint:c#ui.graphics.Color,iconSize:c#ui.unit.Dp)656@28289L434:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
      }

      if ((var7 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= (var7 & 4) == 0 && $composer.changed(tint) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(iconSize) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         $composer.startDefaults();
         ComposerKt.sourceInformation($composer, "653@28225L11");
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var7 & 4) != 0) {
               $dirty &= -897;
            }
         } else {
            if ((var7 & 2) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var7 & 4) != 0) {
               tint = MaterialTheme.INSTANCE
                  .getColorScheme($composer, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
               $dirty &= -897;
            }

            if ((var7 & 8) != 0) {
               int $this$dp$iv = 20;
               int $i$f$getDp = 0;
               iconSize = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1419359809, $dirty, -1, "com.music.bitchord.ui.components.RowMoreButton (Common.kt:655)");
         }

         Modifier var10000 = hangIntoGutter_3ABfNKs/* $VF was: hangIntoGutter-3ABfNKs */(modifier, ROW_MORE_OUTSET);
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         Modifier var42 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
               RoundedCornerShapeKt.getCircleShape()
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
         Modifier modifier$iv$iv = var42;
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
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$RowMoreButton_MBs18nI_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-CommonKt$RowMoreButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 538957996, "C666@28602L31,664@28527L190:Common.kt#3tkdi1");
         ImageVector var37 = MoreVertKt.getMoreVert(Rounded.INSTANCE);
         String var38 = StringResourcesKt.stringResource(String0_commonMainKt.getMore(Res.string.INSTANCE), $composerx, 0);
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, iconSize);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var37, var38, var39, tint, $composerx, 7168 & $dirty << 3, 0);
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
         var45.updateScope(CommonKt::RowMoreButton_MBs18nI$lambda$1);
      }
   }

   public static final float getROW_MORE_OUTSET() {
      return ROW_MORE_OUTSET;
   }

   @NotNull
   public static final Modifier hangIntoGutter_3ABfNKs/* $VF was: hangIntoGutter-3ABfNKs */(@NotNull Modifier $this$hangIntoGutter_u2d3ABfNKs, float outset) {
      Intrinsics.checkNotNullParameter($this$hangIntoGutter_u2d3ABfNKs, "$this$hangIntoGutter");
      return LayoutModifierKt.layout($this$hangIntoGutter_u2d3ABfNKs, CommonKt::hangIntoGutter_3ABfNKs$lambda$0);
   }

   public static final long getPlayingAccent() {
      return PlayingAccent;
   }

   @FunctionKeyMeta(key = 2085811417, startOffset = 29511, endOffset = 31110)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SearchPlayingBars(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(2085811417);
      ComposerKt.sourceInformation($composer, "C(SearchPlayingBars)N(modifier)711@30381L727:Common.kt#3tkdi1");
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
            ComposerKt.traceEventStart(2085811417, $dirty, -1, "com.music.bitchord.ui.components.SearchPlayingBars (Common.kt:691)");
         }

         $composer.startReplaceGroup(-1284951584);
         ComposerKt.sourceInformation($composer, "*693@29668L63,698@29949L198,694@29765L505");
         Float[] contentAlignment$iv = new Float[]{0.38F, 0.78F, 0.52F};
         Iterable $this$mapIndexed$iv = CollectionsKt.listOf(contentAlignment$iv);
         int $i$f$mapIndexed = 0;
         Iterable $composer$iv = $this$mapIndexed$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
         int $i$f$mapIndexedTo = 0;
         int index$iv$iv = 0;

         for (Object item$iv$iv : $composer$iv) {
            int $composer$iv$iv = index$iv$iv++;
            if ($composer$iv$iv < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            float $changed$iv$iv = ((Number)item$iv$iv).floatValue();
            int $i$f$Layout = $composer$iv$iv;
            Collection var71 = destination$iv$iv;
            int var18/* $VF was: $i$a$-mapIndexed-CommonKt$SearchPlayingBars$heights$1 */ = 0;
            InfiniteTransition transition = InfiniteTransitionKt.rememberInfiniteTransition("search playing bar " + $i$f$Layout, $composer, 0, 0);
            InfiniteTransition var10000 = transition;
            float var121 = $changed$iv$iv;
            float var10002 = 1.0F - $i$f$Layout * 0.12F;
            ComposerKt.sourceInformationMarkerStart($composer, 703827127, "CC(remember):Common.kt#9igjgp");
            Composer materialized$iv$iv = $composer;
            boolean invalid$iv = $composer.changed($i$f$Layout) | $composer.changed($changed$iv$iv);
            int $i$f$cache = 0;
            Object it$iv = materialized$iv$iv.rememberedValue();
            int var24/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               float $this$Layout_u24lambda_u240$iv$iv = var10002;
               float var26 = $changed$iv$iv;
               InfiniteTransition $changed$iv = transition;
               int var28/* $VF was: $i$a$-cache-CommonKt$SearchPlayingBars$heights$1$height$2 */ = 0;
               Function1 var29 = CommonKt::SearchPlayingBars$lambda$0$0$0;
               var10000 = $changed$iv;
               var121 = var26;
               var10002 = $this$Layout_u24lambda_u240$iv$iv;
               Object value$iv = var29;
               materialized$iv$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function1 $composerx = (Function1)var10003;
            ComposerKt.sourceInformationMarkerEnd($composer);
            State height$delegate = InfiniteTransitionKt.animateFloat(
               var10000,
               var121,
               var10002,
               AnimationSpecKt.infiniteRepeatable_9IiC70o$default/* $VF was: infiniteRepeatable-9IiC70o$default */(
                  AnimationSpecKt.keyframes($composerx), RepeatMode.Reverse, 0L, 4, null
               ),
               "search bar height " + $i$f$Layout,
               $composer,
               InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9,
               0
            );
            var71.add(SearchPlayingBars$lambda$0$1(height$delegate));
         }

         List modifier$iv = (List)destination$iv$iv;
         $composer.endReplaceGroup();
         List heights = modifier$iv;
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         Modifier var115 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         int $this$dp$ivx = 6;
         int $i$f$getDpx = 0;
         Modifier var75 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var115,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.52F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         Alignment var79 = Alignment.Companion.getCenter();
         Composer var81 = $composer;
         byte var82 = 48;
         $i$f$mapIndexedTo = 0;
         ComposerKt.sourceInformationMarkerStart(
            var81, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var79, propagateMinConstraints$iv);
         Modifier var85 = var75;
         MeasurePolicy var86 = measurePolicy$iv;
         Composer var87 = var81;
         int var88 = 112 & var82 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var87, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var87, 0));
         CompositionLocalMap localMap$iv$iv = var87.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var87, var85);
         Function0 var93 = ComposeUiNode.Companion.getConstructor();
         Composer var94 = var87;
         int var95 = 6 | 896 & var88 << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(var94, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var94.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var94.startReusableNode();
         if (var94.getInserting()) {
            var94.createNode(var93);
         } else {
            var94.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var94);
         int var98/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var86, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var99 = 14 & var95 >> 6;
         Composer $composer$ivx = var94;
         int var101/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int var102 = 6 | 112 & var82 >> 6;
         Composer var103 = $composer$ivx;
         BoxScope $this$SearchPlayingBars_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-CommonKt$SearchPlayingBars$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var103, 858568592, "C718@30602L500:Common.kt#3tkdi1");
         var115 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         Modifier var105 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var115, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $i$f$getDpxx = 2;
         int $i$f$getDpxxx = 0;
         Horizontal var107 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         Vertical var108 = Alignment.Companion.getBottom();
         Composer $composer$ivxx = var103;
         short $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var107, var108, $composer$ivxx, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var105;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
         Composer $composer$iv$iv = $composer$ivxx;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNodex = 0;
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

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var54/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$iv;
         int var57/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivxxx;
         RowScope $this$SearchPlayingBars_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Row-CommonKt$SearchPlayingBars$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1530338828, "C:Common.kt#3tkdi1");
         $composerx.startReplaceGroup(-326460185);
         ComposerKt.sourceInformation($composerx, "*724@30836L242");
         Iterable $this$forEach$iv = heights;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            float height = ((Number)element$iv).floatValue();
            int var67/* $VF was: $i$a$-forEach-CommonKt$SearchPlayingBars$1$1$1 */ = 0;
            var115 = Modifier.Companion;
            int $this$dp$ivxxx = 3;
            int $i$f$getDpxxxx = 0;
            var115 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var115, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            $this$dp$ivxxx = 14;
            $i$f$getDpxxxx = 0;
            float var110 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
            float other$iv = height;
            int var70/* $VF was: $i$f$times-u2uoSUM */ = 0;
            var115 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var115, Dp.constructor_impl/* $VF was: constructor-impl */(var110 * other$iv));
            $this$dp$ivxxx = 2;
            $i$f$getDpxxxx = 0;
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var115,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
                     )
                  ),
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  null,
                  2,
                  null
               ),
               $composerx,
               0
            );
         }

         $composerx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var103);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var94.endNode();
         ComposerKt.sourceInformationMarkerEnd(var94);
         ComposerKt.sourceInformationMarkerEnd(var87);
         ComposerKt.sourceInformationMarkerEnd(var81);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var120 = $composer.endRestartGroup();
      if (var120 != null) {
         var120.updateScope(CommonKt::SearchPlayingBars$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -906144993, startOffset = 31795, endOffset = 32149)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DownloadedBadge_3IgeMak/* $VF was: DownloadedBadge-3IgeMak */(
      @NotNull String videoId, long tint, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6
   ) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      $composer = $composer.startRestartGroup(-906144993);
      ComposerKt.sourceInformation(
         $composer, "C(DownloadedBadge)N(videoId,tint:c#ui.graphics.Color,modifier)751@31909L15,752@31937L28,755@32041L37,753@31970L177:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(videoId) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(tint) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-906144993, $dirty, -1, "com.music.bitchord.ui.components.DownloadedBadge (Common.kt:750)");
         }

         if (!AppUi.INSTANCE.getHost().downloadedIds($composer, 0).contains(videoId)) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var16 = $composer.endRestartGroup();
            if (var16 != null) {
               var16.updateScope(CommonKt::DownloadedBadge_3IgeMak$lambda$0);
            }

            return;
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composer, 6
         );
         ImageVector var14 = DownloadDoneKt.getDownloadDone(Rounded.INSTANCE);
         String var15 = StringResourcesKt.stringResource(String0_commonMainKt.getDownloaded(Res.string.INSTANCE), $composer, 0);
         int $this$dp$ivx = 16;
         int $i$f$getDpx = 0;
         Modifier var10 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var14, var15, var10, tint, $composer, 7168 & $dirty << 6, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var17 = $composer.endRestartGroup();
      if (var17 != null) {
         var17.updateScope(CommonKt::DownloadedBadge_3IgeMak$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 954177319, startOffset = 32643, endOffset = 33149)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void PullToRefresh(
      boolean refreshing,
      @NotNull Function0<Unit> onRefresh,
      @NotNull PullToRefreshState state,
      @Nullable Modifier modifier,
      @NotNull Function2<? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(954177319);
      ComposerKt.sourceInformation(
         $composer, "C(PullToRefresh)N(refreshing,onRefresh,state,modifier,content)779@32856L7,789@33122L25,783@32942L205:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(refreshing) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onRefresh) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(state) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(954177319, $dirty, -1, "com.music.bitchord.ui.components.PullToRefresh (Common.kt:778)");
         }

         CompositionLocal modifier$iv = AppUiKt.getLocalPullToRefreshEnabled();
         Composer contentAlignment$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(contentAlignment$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object $changed$ivx = contentAlignment$iv.consume(modifier$iv);
         ComposerKt.sourceInformationMarkerEnd(contentAlignment$iv);
         if (!(Boolean)$changed$ivx) {
            $composer.startReplaceGroup(1803167859);
            ComposerKt.sourceInformation($composer, "780@32875L41");
            Modifier var39 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
            Composer var42 = $composer;
            int $changed$ivxx = 0;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var42, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
            Modifier modifier$iv$iv = var39;
            MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
            Composer $composer$iv$iv = var42;
            int $changed$iv$iv = 112 & $changed$ivxx << 3;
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
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxx = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$iv = $composer$iv$iv$iv;
            int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerx = $composer$iv;
            BoxScope $this$PullToRefresh_u24lambda_u240 = BoxScopeInstance.INSTANCE;
            int var36/* $VF was: $i$a$-Box-CommonKt$PullToRefresh$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, 1076866548, "C780@32905L9:Common.kt#3tkdi1");
            content.invoke($composerx, 14 & $dirty >> 12);
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(var42);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(CommonKt::PullToRefresh$lambda$1);
            }

            return;
         }

         $composer.startReplaceGroup(1803237051);
         $composer.endReplaceGroup();
         Modifier var38 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         PullToRefreshKt.PullToRefreshBox(
            refreshing,
            onRefresh,
            var38,
            state,
            null,
            ComposableSingletons$CommonKt.INSTANCE.getLambda$_753501394$sharedUi/* $VF was: getLambda$-753501394$sharedUi */(),
            ComposableLambdaKt.rememberComposableLambda(-1615805555, true, CommonKt::PullToRefresh$lambda$2, $composer, 54),
            $composer,
            1769472 | 14 & $dirty | 112 & $dirty | 7168 & $dirty << 3,
            16
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var44 = $composer.endRestartGroup();
      if (var44 != null) {
         var44.updateScope(CommonKt::PullToRefresh$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -564340663, startOffset = 33236, endOffset = 34437)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SignInBanner(@NotNull Function0<Unit> onSignIn, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var4) {
      Intrinsics.checkNotNullParameter(onSignIn, "onSignIn");
      $composer = $composer.startRestartGroup(-564340663);
      ComposerKt.sourceInformation($composer, "C(SignInBanner)N(onSignIn,modifier)802@33520L11,797@33312L1123:Common.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onSignIn) ? 4 : 2;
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
            ComposerKt.traceEventStart(-564340663, $dirty, -1, "com.music.bitchord.ui.components.SignInBanner (Common.kt:796)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         var10000 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, PAGE_GUTTER, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant_0d7_KjU/* $VF was: getSurfaceVariant-0d7_KjU */(),
               null,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onSignIn,
            15,
            null
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var71 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var71;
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
         RowScope $this$SignInBanner_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-CommonKt$SignInBanner$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2045181764, "C807@33723L588,821@34320L29,822@34358L71:Common.kt#3tkdi1");
         Modifier $this$dp$ivx = RowScope.weight$default($this$SignInBanner_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = $this$dp$ivx;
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
         ColumnScope $this$SignInBanner_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Column-CommonKt$SignInBanner$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx,
            -1567500772,
            "C809@33794L48,810@33882L10,811@33944L11,808@33765L215,814@34022L55,815@34117L10,816@34178L11,813@33993L308:Common.kt#3tkdi1"
         );
         String var62 = StringResourcesKt.stringResource(String1_commonMainKt.getSign_in_youtube_music(Res.string.INSTANCE), $composerxx, 0);
         TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var64 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var62, null, var64, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 0, 0, 65530
         );
         var62 = StringResourcesKt.stringResource(String0_commonMainKt.getPersonalized_recommendations(Res.string.INSTANCE), $composerxx, 0);
         var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var64 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         int var66 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var62, null, var64, 0L, null, null, null, 0L, null, null, 0L, var66, false, 1, 0, null, var63, $composerxx, 0, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         ButtonKt.Button(
            onSignIn,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$CommonKt.INSTANCE.getLambda$1382898549$sharedUi(),
            $composerx,
            805306368 | 14 & $dirty,
            510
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

      ScopeUpdateScope var84 = $composer.endRestartGroup();
      if (var84 != null) {
         var84.updateScope(CommonKt::SignInBanner$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -786864615, startOffset = 34451, endOffset = 35213)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void MessageState(
      @NotNull String message,
      @Nullable Modifier modifier,
      @Nullable String actionLabel,
      @Nullable Function0<Unit> onAction,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter(message, "message");
      $composer = $composer.startRestartGroup(-786864615);
      ComposerKt.sourceInformation($composer, "C(MessageState)N(message,modifier,actionLabel,onAction)833@34602L609:Common.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(message) ? 4 : 2;
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(actionLabel) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onAction) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var6 & 4) != 0) {
            actionLabel = null;
         }

         if ((var6 & 8) != 0) {
            onAction = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-786864615, $dirty, -1, "com.music.bitchord.ui.components.MessageState (Common.kt:832)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         float $this$dp$iv = PAGE_GUTTER;
         int $this$dp$ivx = 6;
         int $i$f$getDp = 0;
         float var46 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv + var46);
         int $this$dp$ivxx = 48;
         $this$dp$ivx = 0;
         Modifier var8 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
         );
         androidx.compose.ui.Alignment.Horizontal var45 = Alignment.Companion.getCenterHorizontally();
         $i$f$getDp = 16;
         int $i$f$getDpx = 0;
         HorizontalOrVertical var48 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Modifier var51 = var8;
         androidx.compose.foundation.layout.Arrangement.Vertical var52 = var48;
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = var45;
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var52, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var51;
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$MessageState_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Column-CommonKt$MessageState$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1392556181, "C842@34942L10,843@34998L11,840@34874L205:Common.kt#3tkdi1");
         TextStyle var39 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyLarge();
         long var40 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         int var42 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            message,
            null,
            var40,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var42),
            0L,
            0,
            false,
            0,
            0,
            null,
            var39,
            $composerx,
            14 & $dirty,
            0,
            65018
         );
         if (actionLabel != null && onAction != null) {
            $composerx.startReplaceGroup(1392805079);
            ComposerKt.sourceInformation($composerx, "847@35174L21,847@35147L48");
            ButtonKt.Button(
               onAction,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableLambdaKt.rememberComposableLambda(-1646619784, true, CommonKt::MessageState$lambda$0$0, $composerx, 54),
               $composerx,
               805306368 | 14 & $dirty >> 9,
               510
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1392874271);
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

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(CommonKt::MessageState$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -955967786, startOffset = 35763, endOffset = 37834)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void PillTextField_mwpFuRA/* $VF was: PillTextField-mwpFuRA */(
      @NotNull String value,
      @NotNull Function1<? super String, Unit> onValueChange,
      @NotNull String placeholder,
      @Nullable Modifier modifier,
      boolean enabled,
      boolean isPassword,
      long container,
      @Nullable KeyboardOptions keyboardOptions,
      @Nullable KeyboardActions keyboardActions,
      @Nullable Composer $composer,
      int $changed,
      int var12
   ) {
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
      Intrinsics.checkNotNullParameter(placeholder, "placeholder");
      $composer = $composer.startRestartGroup(-955967786);
      ComposerKt.sourceInformation(
         $composer,
         "C(PillTextField)N(value,onValueChange,placeholder,modifier,enabled,isPassword,container:c#ui.graphics.Color,keyboardOptions,keyboardActions)884@36562L1270:Common.kt#3tkdi1"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(value) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(placeholder) ? 256 : 128;
      }

      if ((var12 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var12 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(enabled) ? 16384 : 8192;
      }

      if ((var12 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPassword) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= (var12 & 64) == 0 && $composer.changed(container) ? 1048576 : 524288;
      }

      if ((var12 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(keyboardOptions) ? 8388608 : 4194304;
      }

      if ((var12 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(keyboardActions) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         $composer.startDefaults();
         ComposerKt.sourceInformation($composer, "880@36398L11");
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var12 & 64) != 0) {
               $dirty &= -3670017;
            }
         } else {
            if ((var12 & 8) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var12 & 16) != 0) {
               enabled = true;
            }

            if ((var12 & 32) != 0) {
               isPassword = false;
            }

            if ((var12 & 64) != 0) {
               container = MaterialTheme.INSTANCE
                  .getColorScheme($composer, MaterialTheme.$stable)
                  .getSurfaceVariant_0d7_KjU/* $VF was: getSurfaceVariant-0d7_KjU */();
               $dirty &= -3670017;
            }

            if ((var12 & 128) != 0) {
               keyboardOptions = KeyboardOptions.Companion.getDefault();
            }

            if ((var12 & 256) != 0) {
               keyboardActions = KeyboardActions.Companion.getDefault();
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-955967786, $dirty, -1, "com.music.bitchord.ui.components.PillTextField (Common.kt:883)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 11;
         $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU/* $VF was: background-bw27NRU */(
            var10000,
            container,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var55 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         Alignment var58 = Alignment.Companion.getCenterStart();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var58, propagateMinConstraints$iv);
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
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$PillTextField_mwpFuRA_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Box-CommonKt$PillTextField$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1647213255, "C906@37347L10,908@37447L11,910@37539L11,901@37161L665:Common.kt#3tkdi1");
         if (value.length() == 0) {
            $composerx.startReplaceGroup(-1647200825);
            ComposerKt.sourceInformation($composerx, "895@36935L10,896@37019L11,893@36855L287");
            TextStyle var42 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium(),
               0L,
               TextUnitKt.getSp(15),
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
               null,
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
               16777213,
               null
            );
            long var43 = MaterialTheme.INSTANCE
               .getColorScheme($composerx, MaterialTheme.$stable)
               .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
            int var45 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               placeholder, null, var43, 0L, null, null, null, 0L, null, null, 0L, var45, false, 1, 0, null, var42, $composerx, 14 & $dirty >> 6, 3120, 55290
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1646915098);
            $composerx.endReplaceGroup();
         }

         TextStyle var46 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         long var47 = TextUnitKt.getSp(15);
         long var49 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         TextStyle var59 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var46,
            var49,
            var47,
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
            null,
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
            16777212,
            null
         );
         SolidColor var61 = new SolidColor(
            MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */(), null
         );
         VisualTransformation var51 = isPassword ? new PasswordVisualTransformation('\u0000', 1, null) : VisualTransformation.Companion.getNone();
         Modifier var60 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         BasicTextFieldKt.BasicTextField(
            value,
            onValueChange,
            var60,
            enabled,
            false,
            var59,
            keyboardOptions,
            keyboardActions,
            true,
            0,
            0,
            var51,
            null,
            null,
            var61,
            null,
            $composerx,
            100663680 | 14 & $dirty | 112 & $dirty | 7168 & $dirty >> 3 | 3670016 & $dirty >> 3 | 29360128 & $dirty >> 3,
            0,
            46608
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

      ScopeUpdateScope var64 = $composer.endRestartGroup();
      if (var64 != null) {
         var64.updateScope(CommonKt::PillTextField_mwpFuRA$lambda$1);
      }
   }

   private static final boolean SongRow_W3f8wQw$lambda$5$0(
      MutableState $swipeStateHolder,
      Haptics $haptics,
      State $currentOnSwipeToQueue$delegate,
      MutableFloatState $boxWidth$delegate,
      SwipeToDismissBoxValue value
   ) {
      Intrinsics.checkNotNullParameter(value, "value");
      if (value != SwipeToDismissBoxValue.Settled && SongRow_W3f8wQw$lambda$4($currentOnSwipeToQueue$delegate) != null) {
         float var6;
         try {
            SwipeToDismissBoxState var10000 = (SwipeToDismissBoxState)$swipeStateHolder.getValue();
            var6 = var10000 != null ? var10000.requireOffset() : 0.0F;
         } catch (Exception e) {
            var6 = 0.0F;
         }

         float offset = var6;
         if (Math.abs(offset) >= SongRow_W3f8wQw$lambda$2($boxWidth$delegate) * 0.45F) {
            $haptics.play(Haptic.Select);
            Function0 var9 = SongRow_W3f8wQw$lambda$4($currentOnSwipeToQueue$delegate);
            if (var9 != null) {
               var9.invoke();
            }
         }
      }

      return false;
   }

   private static final float SongRow_W3f8wQw$lambda$6$0(float distance) {
      return distance * 0.5F;
   }

   private static final Unit SongRow_W3f8wQw$lambda$9$0(MutableFloatState $boxWidth$delegate, IntSize it) {
      long var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = it.unbox_impl/* $VF was: unbox-impl */();
      int var4/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt1 = 0;
      SongRow_W3f8wQw$lambda$3($boxWidth$delegate, (int)(value$iv$iv >> 32));
      return Unit.INSTANCE;
   }

   private static final float SongRow_W3f8wQw$lambda$2(MutableFloatState $boxWidth$delegate) {
      FloatState $this$getValue$iv = $boxWidth$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getFloatValue();
   }

   private static final void SongRow_W3f8wQw$lambda$3(MutableFloatState $boxWidth$delegate, float var1) {
      MutableFloatState $this$setValue$iv = $boxWidth$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      float value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setFloatValue(value$iv);
   }

   private static final Function0<Unit> SongRow_W3f8wQw$lambda$4(State<? extends Function0<Unit>> $currentOnSwipeToQueue$delegate) {
      State $this$getValue$iv = $currentOnSwipeToQueue$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private static final Unit SongRow_W3f8wQw$lambda$7(
      Song $song,
      Function0 $onClick,
      Modifier $modifier,
      Function0 $onLongPress,
      Function0 $onMore,
      Function0 $onSwipeToQueue,
      long $rowBackground,
      Integer $trackNumber,
      long $subtitleColor,
      Color $downloadedTint,
      boolean $isCurrent,
      boolean $isPlaying,
      long $activeTint,
      boolean $searchPlayingStyle,
      boolean $selected,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      SongRow_W3f8wQw/* $VF was: SongRow-W3f8wQw */(
         $song,
         $onClick,
         $modifier,
         $onLongPress,
         $onMore,
         $onSwipeToQueue,
         $rowBackground,
         $trackNumber,
         $subtitleColor,
         $downloadedTint,
         $isCurrent,
         $isPlaying,
         $activeTint,
         $searchPlayingStyle,
         $selected,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -807810406, startOffset = 19022, endOffset = 19058)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SongRow_W3f8wQw$lambda$10(SwipeToDismissBoxState $swipeState, RowScope $this$SwipeToDismissBox, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$SwipeToDismissBox, "$this$SwipeToDismissBox");
      ComposerKt.sourceInformation($composer, "C424@19024L32:Common.kt#3tkdi1");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-807810406, $changed, -1, "com.music.bitchord.ui.components.SongRow.<anonymous> (Common.kt:424)");
         }

         QueueSwipeBackground($swipeState, $composer, SwipeToDismissBoxState.$stable);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1684858335, startOffset = 19066, endOffset = 19625)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SongRow_W3f8wQw$lambda$11(
      Song $song,
      Function0 $onClick,
      Function0 $onLongPress,
      Function0 $onMore,
      long $rowBackground,
      Integer $trackNumber,
      long $subtitleColor,
      Color $downloadedTint,
      boolean $isCurrent,
      boolean $isPlaying,
      long $activeTint,
      boolean $searchPlayingStyle,
      boolean $selected,
      RowScope $this$SwipeToDismissBox,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$SwipeToDismissBox, "$this$SwipeToDismissBox");
      ComposerKt.sourceInformation($composer, "C426@19076L543:Common.kt#3tkdi1");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1684858335, $changed, -1, "com.music.bitchord.ui.components.SongRow.<anonymous> (Common.kt:426)");
         }

         Function0 var10003 = $onMore;
         if ($onMore == null) {
            var10003 = $onLongPress;
         }

         SongRowContent_iG3xaZo/* $VF was: SongRowContent-iG3xaZo */(
            $song,
            $onClick,
            $onLongPress,
            var10003,
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(Modifier.Companion, $rowBackground, null, 2, null),
            $trackNumber,
            $subtitleColor,
            $downloadedTint,
            $isCurrent,
            $isPlaying,
            $activeTint,
            $searchPlayingStyle,
            $selected,
            $composer,
            0,
            0,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit SongRow_W3f8wQw$lambda$12(
      Song $song,
      Function0 $onClick,
      Modifier $modifier,
      Function0 $onLongPress,
      Function0 $onMore,
      Function0 $onSwipeToQueue,
      long $rowBackground,
      Integer $trackNumber,
      long $subtitleColor,
      Color $downloadedTint,
      boolean $isCurrent,
      boolean $isPlaying,
      long $activeTint,
      boolean $searchPlayingStyle,
      boolean $selected,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      SongRow_W3f8wQw/* $VF was: SongRow-W3f8wQw */(
         $song,
         $onClick,
         $modifier,
         $onLongPress,
         $onMore,
         $onSwipeToQueue,
         $rowBackground,
         $trackNumber,
         $subtitleColor,
         $downloadedTint,
         $isCurrent,
         $isPlaying,
         $activeTint,
         $searchPlayingStyle,
         $selected,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit QueueSwipeBackground$lambda$1$0(SwipeToDismissBoxState $swipeState, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");

      float $this$clipRect_u2drOu3jXo_u24default$iv;
      try {
         $this$clipRect_u2drOu3jXo_u24default$iv = $swipeState.requireOffset();
      } catch (Exception e) {
         $this$clipRect_u2drOu3jXo_u24default$iv = 0.0F;
      }

      float offset = $this$clipRect_u2drOu3jXo_u24default$iv;
      if (offset > 0.0F) {
         DrawScope var30 = $this$drawWithContent;
         float left$iv = 0.0F;
         float top$iv = 0.0F;
         float right$iv = offset;
         long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var9/* $VF was: $i$f$getHeight-impl */ = 0;
         long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat2 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
         int $i$f$floatFromBits = 0;
         float var38 = Float.intBitsToFloat(bits$iv$iv$iv);
         int var8/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */ = ClipOp.Companion
            .getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
         var9/* $VF was: $i$f$getHeight-impl */ = 0;
         DrawScope $this$withTransform$iv$iv = var30;
         int $i$f$withTransform = 0;
         DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
         bits$iv$iv$iv = 0;
         long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

         try {
            DrawTransform $this$clipRect_rOu3jXo_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            int var17/* $VF was: $i$a$-withTransform-DrawScopeKt$clipRect$1$iv */ = 0;
            $this$clipRect_rOu3jXo_u24lambda_u240$iv.clipRect_N_I0leg/* $VF was: clipRect-N_I0leg */(
               left$iv, top$iv, right$iv, var38, var8/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */
            );
            int var19/* $VF was: $i$a$-clipRect-rOu3jXo$default-CommonKt$QueueSwipeBackground$1$1$1 */ = 0;
            $this$drawWithContent.drawContent();
         } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
         }
      } else if (offset < 0.0F) {
         DrawScope var31 = $this$drawWithContent;
         long var32/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var35/* $VF was: $i$f$getWidth-impl */ = 0;
         long value$iv$iv = var32/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat1 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
         int $i$f$floatFromBits = 0;
         float var33 = Float.intBitsToFloat(bits$iv$iv$iv) + offset;
         float var34 = 0.0F;
         long var36/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var42/* $VF was: $i$f$getWidth-implx */ = 0;
         long value$iv$ivx = var36/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
         $i$f$floatFromBits = 0;
         int bits$iv$iv$ivx = (int)(value$iv$ivx >> 32);
         int $i$f$floatFromBitsx = 0;
         float var37 = Float.intBitsToFloat(bits$iv$iv$ivx);
         value$iv$iv = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $i$f$unpackFloat1 = 0;
         long value$iv$ivxx = value$iv$iv;
         bits$iv$iv$ivx = 0;
         $i$f$floatFromBitsx = (int)(value$iv$ivxx & 4294967295L);
         int $i$f$floatFromBitsxx = 0;
         float var41 = Float.intBitsToFloat($i$f$floatFromBitsx);
         var42/* $VF was: $i$f$getWidth-implx */ = ClipOp.Companion.getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
         $i$f$unpackFloat1 = 0;
         DrawScope $this$withTransform$iv$iv = var31;
         $i$f$floatFromBits = 0;
         DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
         $i$f$floatFromBitsx = 0;
         long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

         try {
            DrawTransform $this$clipRect_rOu3jXo_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            int var68/* $VF was: $i$a$-withTransform-DrawScopeKt$clipRect$1$iv */ = 0;
            $this$clipRect_rOu3jXo_u24lambda_u240$iv.clipRect_N_I0leg/* $VF was: clipRect-N_I0leg */(
               var33, var34, var37, var41, var42/* $VF was: $i$f$getWidth-implx */
            );
            int var69/* $VF was: $i$a$-clipRect-rOu3jXo$default-CommonKt$QueueSwipeBackground$1$1$2 */ = 0;
            $this$drawWithContent.drawContent();
         } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
         }
      }

      return Unit.INSTANCE;
   }

   private static final boolean QueueSwipeBackground$lambda$0(State<Boolean> $playNext$delegate) {
      State $this$getValue$iv = $playNext$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit QueueSwipeBackground$lambda$3(SwipeToDismissBoxState $swipeState, int $$changed, Composer $composer, int $force) {
      QueueSwipeBackground($swipeState, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit QueueSwipeLabel$lambda$1(boolean $playNext, int $$changed, Composer $composer, int $force) {
      QueueSwipeLabel($playNext, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final long SongRowContent_iG3xaZo$lambda$0(State<Color> $titleColor$delegate) {
      State $this$getValue$iv = $titleColor$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final long SongRowContent_iG3xaZo$lambda$1(State<Color> $activeBackground$delegate) {
      State $this$getValue$iv = $activeBackground$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final Unit SongRowContent_iG3xaZo$lambda$3(
      Song $song,
      Function0 $onClick,
      Function0 $onLongPress,
      Function0 $onMore,
      Modifier $modifier,
      Integer $trackNumber,
      long $subtitleColor,
      Color $downloadedTint,
      boolean $isCurrent,
      boolean $isPlaying,
      long $activeTint,
      boolean $searchPlayingStyle,
      boolean $selected,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      SongRowContent_iG3xaZo/* $VF was: SongRowContent-iG3xaZo */(
         $song,
         $onClick,
         $onLongPress,
         $onMore,
         $modifier,
         $trackNumber,
         $subtitleColor,
         $downloadedTint,
         $isCurrent,
         $isPlaying,
         $activeTint,
         $searchPlayingStyle,
         $selected,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit RowMoreButton_MBs18nI$lambda$1(
      Function0 $onClick, Modifier $modifier, long $tint, float $iconSize, int $$changed, int $$default, Composer $composer, int $force
   ) {
      RowMoreButton_MBs18nI/* $VF was: RowMoreButton-MBs18nI */(
         $onClick, $modifier, $tint, $iconSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit hangIntoGutter_3ABfNKs$lambda$0$0(Placeable $placeable, PlacementScope $this$layout) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      PlacementScope.place$default($this$layout, $placeable, 0, 0, 0.0F, 4, null);
      return Unit.INSTANCE;
   }

   private static final MeasureResult hangIntoGutter_3ABfNKs$lambda$0(float $outset, MeasureScope $this$layout, Measurable measurable, Constraints constraints) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      Intrinsics.checkNotNullParameter(measurable, "measurable");
      Placeable placeable = measurable.measure_BRTryo0/* $VF was: measure-BRTryo0 */(constraints.unbox_impl/* $VF was: unbox-impl */());
      int width = RangesKt.coerceAtLeast(placeable.getWidth() - $this$layout.roundToPx_0680j_4/* $VF was: roundToPx-0680j_4 */($outset), 0);
      return MeasureScope.layout$default($this$layout, width, placeable.getHeight(), null, CommonKt::hangIntoGutter_3ABfNKs$lambda$0$0, 4, null);
   }

   private static final Unit SearchPlayingBars$lambda$0$0$0(int $index, float $minimum, KeyframesSpecConfig $this$keyframes) {
      Intrinsics.checkNotNullParameter($this$keyframes, "$this$keyframes");
      $this$keyframes.setDurationMillis(520 + $index * 130);
      $this$keyframes.at($minimum, 0);
      $this$keyframes.at(1.0F, 260 + $index * 50);
      $this$keyframes.at($minimum, $this$keyframes.getDurationMillis());
      return Unit.INSTANCE;
   }

   private static final float SearchPlayingBars$lambda$0$1(State<Float> $height$delegate) {
      State $this$getValue$iv = $height$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit SearchPlayingBars$lambda$2(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      SearchPlayingBars($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DownloadedBadge_3IgeMak$lambda$0(
      String $videoId, long $tint, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DownloadedBadge_3IgeMak/* $VF was: DownloadedBadge-3IgeMak */(
         $videoId, $tint, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DownloadedBadge_3IgeMak$lambda$1(
      String $videoId, long $tint, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DownloadedBadge_3IgeMak/* $VF was: DownloadedBadge-3IgeMak */(
         $videoId, $tint, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit PullToRefresh$lambda$1(
      boolean $refreshing,
      Function0 $onRefresh,
      PullToRefreshState $state,
      Modifier $modifier,
      Function2 $content,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PullToRefresh($refreshing, $onRefresh, $state, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1615805555, startOffset = 33122, endOffset = 33147)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PullToRefresh$lambda$2(Function2 $content, BoxScope $this$PullToRefreshBox, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$PullToRefreshBox, "$this$PullToRefreshBox");
      ComposerKt.sourceInformation($composer, "C790@33132L9:Common.kt#3tkdi1");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1615805555, $changed, -1, "com.music.bitchord.ui.components.PullToRefresh.<anonymous> (Common.kt:790)");
         }

         $content.invoke($composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PullToRefresh$lambda$3(
      boolean $refreshing,
      Function0 $onRefresh,
      PullToRefreshState $state,
      Modifier $modifier,
      Function2 $content,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PullToRefresh($refreshing, $onRefresh, $state, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit SignInBanner$lambda$1(Function0 $onSignIn, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      SignInBanner($onSignIn, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1646619784, startOffset = 35174, endOffset = 35195)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit MessageState$lambda$0$0(String $actionLabel, RowScope $this$Button, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
      ComposerKt.sourceInformation($composer, "C847@35176L17:Common.kt#3tkdi1");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1646619784, $changed, -1, "com.music.bitchord.ui.components.MessageState.<anonymous>.<anonymous> (Common.kt:847)");
         }

         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $actionLabel, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 131070
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit MessageState$lambda$1(
      String $message, Modifier $modifier, String $actionLabel, Function0 $onAction, int $$changed, int $$default, Composer $composer, int $force
   ) {
      MessageState($message, $modifier, $actionLabel, $onAction, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit PillTextField_mwpFuRA$lambda$1(
      String $value,
      Function1 $onValueChange,
      String $placeholder,
      Modifier $modifier,
      boolean $enabled,
      boolean $isPassword,
      long $container,
      KeyboardOptions $keyboardOptions,
      KeyboardActions $keyboardActions,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PillTextField_mwpFuRA/* $VF was: PillTextField-mwpFuRA */(
         $value,
         $onValueChange,
         $placeholder,
         $modifier,
         $enabled,
         $isPassword,
         $container,
         $keyboardOptions,
         $keyboardActions,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 40;
      int $i$f$getDp = 0;
      PAGE_GUTTER = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      BAR_GUTTER = PAGE_GUTTER;
      float var3 = PAGE_GUTTER;
      $i$f$getDp = 68;
      int $i$f$getDpx = 0;
      float var17 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
      $i$f$getDpx = 0;
      ROW_DIVIDER_INSET = Dp.constructor_impl/* $VF was: constructor-impl */(var3 + var17);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      TRACK_NUMBER_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      float var5 = PAGE_GUTTER;
      float var19/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = TRACK_NUMBER_WIDTH;
      $i$f$getDpx = 0;
      float var6 = Dp.constructor_impl/* $VF was: constructor-impl */(var5 + var19/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      float var20/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = PAGE_GUTTER;
      $i$f$getDpx = 0;
      NUMBERED_ROW_DIVIDER_INSET = Dp.constructor_impl/* $VF was: constructor-impl */(var6 + var20/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */);
      $this$dp$iv = 440;
      $i$f$getDp = 0;
      FLOATING_BAR_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 150;
      $i$f$getDp = 0;
      SHELF_CARD_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 320;
      $i$f$getDp = 0;
      HERO_CARD_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 240;
      $i$f$getDp = 0;
      MADE_FOR_YOU_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 340;
      $i$f$getDp = 0;
      LANDSCAPE_CARD_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 400;
      $i$f$getDp = 0;
      TRACK_COLUMN_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 170;
      $i$f$getDp = 0;
      LIBRARY_GRID_MIN_CARD_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 20;
      $i$f$getDp = 0;
      LIBRARY_GRID_SPACING = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 14;
      $i$f$getDp = 0;
      ROW_MORE_OUTSET = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
