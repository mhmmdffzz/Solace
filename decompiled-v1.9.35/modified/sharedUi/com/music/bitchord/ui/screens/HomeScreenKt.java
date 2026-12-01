package com.music.bitchord.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.CachedKt;
import androidx.compose.material.icons.rounded.FolderKt;
import androidx.compose.material.icons.rounded.LibraryMusicKt;
import androidx.compose.material.icons.rounded.StorageKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.components.CommonKt;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.components.LongPressOriginKt;
import com.music.bitchord.ui.components.ShelfRowKt;
import com.music.bitchord.ui.components.SkeletonsKt;
import com.music.bitchord.ui.components.SongTextKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import com.music.bitchord.ui.player.MeshGradientKt;
import com.music.bitchord.ui.player.MeshPalette;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0016\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002\u001aû\u0001\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010\u001f\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010(\u001a\u00020\u000f2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00100\u001a\u00020\u000fH\u0007¢\u0006\u0002\u00101\u001a\\\u00102\u001a\u00020\u0014*\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u001c2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020\u000fH\u0002\u001ag\u00105\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140+2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020\u000fH\u0003¢\u0006\u0002\u00108\u001ag\u00109\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140+2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020\u000fH\u0003¢\u0006\u0002\u00108\u001aY\u0010:\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010\u00042\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\b\b\u0002\u0010>\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010?\u001a\u001f\u0010@\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010A\u001a1\u0010B\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u00106\u001a\u00020\u00042\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001eH\u0001¢\u0006\u0002\u0010D\u001a\u0015\u0010E\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010F\u001a\u0015\u0010G\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010F\u001a\u0015\u0010H\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010F\u001aW\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140+2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00100\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010K\u001aS\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00102\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010>\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010N\u001aS\u0010O\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00102\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010>\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010N\u001an\u0010P\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140+2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010+2\u0015\b\u0002\u0010Q\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e¢\u0006\u0002\bR2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00100\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010S\u001aI\u0010T\u001a\u00020\u00142\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010YH\u0001¢\u0006\u0002\u0010Z\u001a+\u0010[\u001a\u00020\u00142\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u00172\u0006\u0010^\u001a\u00020\u00042\u0006\u0010U\u001a\u00020VH\u0003¢\u0006\u0002\u0010_\u001a]\u0010`\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00102\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010a\u001a\u00020\u000f2\b\b\u0002\u0010>\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010b\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c²\u0006\u0010\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eX\u008a\u0084\u0002",
   d2 = {
         "HOME_TITLE_LIFT",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "RECENTS_TITLE",
         "",
         "LISTEN_AGAIN_TITLE",
         "RECENTLY_PLAYED_TITLE",
         "ALBUMS_TITLE",
         "SINGLES_TITLE",
         "ALBUMS_SINGLES_TITLE",
         "NEW_ALBUMS_SINGLES_TITLE",
         "TRENDING_TITLE",
         "landscapeTitles",
         "",
         "matchesCurrentlyPlaying",
         "",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "HomeScreen",
         "",
         "state",
         "Lcom/music/bitchord/data/model/UiState;",
         "",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "onItemClick",
         "Lkotlin/Function2;",
         "onRetry",
         "Lkotlin/Function0;",
         "refreshing",
         "onRefresh",
         "pullState",
         "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "title",
         "signedIn",
         "onSignIn",
         "onItemLongPress",
         "Lkotlin/Function1;",
         "onLoadMore",
         "loadingMore",
         "recentlyPlayedLoading",
         "currentSong",
         "isPlaying",
         "(Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZLcom/music/bitchord/data/model/Song;ZLandroidx/compose/runtime/Composer;III)V",
         "itemsIndexedShelves",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "shelves",
         "SquareShelf",
         "subtitle",
         "items",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/music/bitchord/data/model/Song;ZLandroidx/compose/runtime/Composer;I)V",
         "PortraitShelf",
         "CompactTrackRow",
         "thumbnailUrl",
         "onClick",
         "onLongPress",
         "isCurrent",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;II)V",
         "HomeTitle",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "SectionHeader",
         "onShowAll",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "localizeShelfTitle",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "localizeShelfSubtitle",
         "localizeCardSubtitle",
         "LandscapeShelf",
         "shelf",
         "(Lcom/music/bitchord/data/model/HomeShelf;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/music/bitchord/data/model/Song;ZLandroidx/compose/runtime/Composer;II)V",
         "LandscapeCard",
         "item",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V",
         "MadeForYouCard",
         "Shelf",
         "leadingCard",
         "Landroidx/compose/runtime/Composable;",
         "(Lcom/music/bitchord/data/model/HomeShelf;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/music/bitchord/data/model/Song;ZLandroidx/compose/runtime/Composer;II)V",
         "NewShelfCard",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "label",
         "logo",
         "Lorg/jetbrains/compose/resources/DrawableResource;",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lorg/jetbrains/compose/resources/DrawableResource;Landroidx/compose/runtime/Composer;II)V",
         "ServiceCard",
         "colors",
         "Landroidx/compose/ui/graphics/Color;",
         "trackKey",
         "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)V",
         "ShelfCard",
         "isPinned",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLandroidx/compose/runtime/Composer;II)V",
         "sharedUi",
         "loadMore"
   }
)
@SourceDebugExtension(
   "SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/music/bitchord/ui/screens/HomeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1067:1\n1128#2,6:1068\n1128#2,6:1110\n1128#2,6:1654\n1128#2,6:1739\n1128#2,6:1848\n1128#2,6:1936\n1128#2,6:2023\n1128#2,6:2057\n1128#2,6:2077\n2068#3,2:1074\n1739#3:1347\n1814#3,2:1348\n1816#3:1356\n122#4:1076\n122#4:1109\n122#4:1120\n122#4:1157\n122#4:1190\n122#4:1223\n122#4:1224\n122#4:1225\n122#4:1226\n122#4:1231\n122#4:1272\n122#4:1273\n122#4:1342\n122#4:1357\n122#4:1426\n122#4:1427\n122#4:1428\n122#4:1461\n122#4:1502\n122#4:1539\n122#4:1540\n122#4:1541\n122#4:1574\n122#4:1615\n122#4:1620\n122#4:1653\n122#4:1696\n122#4:1728\n122#4:1729\n122#4:1734\n122#4:1745\n122#4:1777\n122#4:1778\n122#4:1815\n122#4:1854\n122#4:1886\n122#4:1887\n122#4:1892\n122#4:1893\n122#4:1894\n122#4:1935\n122#4:2006\n122#4:2007\n122#4:2020\n122#4:2022\n122#4:2056\n122#4:2076\n122#4:2097\n87#5:1077\n84#5,9:1078\n94#5:1119\n87#5:1121\n84#5,9:1122\n94#5:1156\n87#5:1232\n84#5,9:1233\n94#5:1267\n87#5:1306\n84#5,9:1307\n94#5:1341\n87#5:1358\n84#5,9:1359\n94#5:1393\n87#5:1394\n84#5,9:1395\n87#5:1462\n84#5,9:1463\n94#5:1497\n94#5:1506\n87#5:1507\n84#5,9:1508\n87#5:1575\n84#5,9:1576\n94#5:1610\n94#5:1619\n87#5:1621\n84#5,9:1622\n94#5:1663\n87#5:1664\n84#5,9:1665\n94#5:1738\n87#5:1783\n84#5,9:1784\n87#5:1942\n84#5,9:1943\n94#5:2015\n94#5:2019\n81#6,6:1087\n88#6,6:1102\n96#6:1118\n81#6,6:1131\n88#6,6:1146\n96#6:1155\n81#6,6:1168\n88#6,6:1183\n81#6,6:1201\n88#6,6:1216\n96#6:1229\n81#6,6:1242\n88#6,6:1257\n96#6:1266\n96#6:1270\n81#6,6:1284\n88#6,6:1299\n81#6,6:1316\n88#6,6:1331\n96#6:1340\n96#6:1345\n81#6,6:1368\n88#6,6:1383\n96#6:1392\n81#6,6:1404\n88#6,6:1419\n81#6,6:1439\n88#6,6:1454\n81#6,6:1472\n88#6,6:1487\n96#6:1496\n96#6:1500\n96#6:1505\n81#6,6:1517\n88#6,6:1532\n81#6,6:1552\n88#6,6:1567\n81#6,6:1585\n88#6,6:1600\n96#6:1609\n96#6:1613\n96#6:1618\n81#6,6:1631\n88#6,6:1646\n96#6:1662\n81#6,6:1674\n88#6,6:1689\n81#6,6:1706\n88#6,6:1721\n96#6:1732\n96#6:1737\n81#6,6:1755\n88#6,6:1770\n96#6:1781\n81#6,6:1793\n88#6,6:1808\n81#6,6:1826\n88#6,6:1841\n81#6,6:1864\n88#6,6:1879\n96#6:1890\n81#6,6:1905\n88#6,6:1920\n96#6:1929\n96#6:1933\n81#6,6:1952\n88#6,6:1967\n81#6,6:1984\n88#6,6:1999\n96#6:2010\n96#6:2014\n96#6:2018\n391#7,9:1093\n400#7:1108\n401#7,2:1116\n391#7,9:1137\n400#7,3:1152\n391#7,9:1174\n400#7:1189\n391#7,9:1207\n400#7:1222\n401#7,2:1227\n391#7,9:1248\n400#7,3:1263\n401#7,2:1268\n391#7,9:1290\n400#7:1305\n391#7,9:1322\n400#7,3:1337\n401#7,2:1343\n391#7,9:1374\n400#7,3:1389\n391#7,9:1410\n400#7:1425\n391#7,9:1445\n400#7:1460\n391#7,9:1478\n400#7,3:1493\n401#7,2:1498\n401#7,2:1503\n391#7,9:1523\n400#7:1538\n391#7,9:1558\n400#7:1573\n391#7,9:1591\n400#7,3:1606\n401#7,2:1611\n401#7,2:1616\n391#7,9:1637\n400#7:1652\n401#7,2:1660\n391#7,9:1680\n400#7:1695\n391#7,9:1712\n400#7:1727\n401#7,2:1730\n401#7,2:1735\n391#7,9:1761\n400#7:1776\n401#7,2:1779\n391#7,9:1799\n400#7:1814\n391#7,9:1832\n400#7:1847\n391#7,9:1870\n400#7:1885\n401#7,2:1888\n391#7,9:1911\n400#7,3:1926\n401#7,2:1931\n391#7,9:1958\n400#7:1973\n391#7,9:1990\n400#7:2005\n401#7,2:2008\n401#7,2:2012\n401#7,2:2016\n99#8:1158\n96#8,9:1159\n106#8:1271\n99#8:1274\n96#8,9:1275\n106#8:1346\n99#8:1974\n96#8,9:1975\n106#8:2011\n70#9:1191\n67#9,9:1192\n77#9:1230\n70#9:1429\n67#9,9:1430\n77#9:1501\n70#9:1542\n67#9,9:1543\n77#9:1614\n70#9:1697\n68#9,8:1698\n77#9:1733\n70#9:1746\n68#9,8:1747\n77#9:1782\n70#9:1816\n67#9,9:1817\n70#9:1855\n68#9,8:1856\n77#9:1891\n70#9:1895\n67#9,9:1896\n77#9:1930\n77#9:1934\n1107#10,2:1350\n1107#10,2:1352\n1107#10,2:1354\n52#11:2021\n85#12:2029\n168#13,13:2030\n168#13,13:2043\n168#13,13:2063\n168#13,13:2084\n1#14:2083\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/music/bitchord/ui/screens/HomeScreenKt\n*L\n214#1:1068,6\n295#1:1110,6\n831#1:1654,6\n915#1:1739,6\n961#1:1848,6\n1027#1:1936,6\n170#1:2023,6\n329#1:2057,6\n661#1:2077,6\n239#1:1074,2\n607#1:1347\n607#1:1348,2\n607#1:1356\n290#1:1076\n294#1:1109\n322#1:1120\n365#1:1157\n368#1:1190\n374#1:1223\n375#1:1224\n376#1:1225\n377#1:1226\n381#1:1231\n415#1:1272\n436#1:1273\n465#1:1342\n649#1:1357\n700#1:1426\n701#1:1427\n702#1:1428\n720#1:1461\n732#1:1502\n766#1:1539\n767#1:1540\n768#1:1541\n786#1:1574\n798#1:1615\n826#1:1620\n830#1:1653\n868#1:1696\n879#1:1728\n886#1:1729\n890#1:1734\n920#1:1745\n927#1:1777\n933#1:1778\n955#1:1815\n966#1:1854\n973#1:1886\n979#1:1887\n1008#1:1892\n1009#1:1893\n1010#1:1894\n1023#1:1935\n1043#1:2006\n1045#1:2007\n176#1:2020\n164#1:2022\n328#1:2056\n660#1:2076\n94#1:2097\n290#1:1077\n290#1:1078,9\n290#1:1119\n322#1:1121\n322#1:1122,9\n322#1:1156\n382#1:1232\n382#1:1233,9\n382#1:1267\n440#1:1306\n440#1:1307,9\n440#1:1341\n649#1:1358\n649#1:1359,9\n649#1:1393\n691#1:1394\n691#1:1395,9\n711#1:1462\n711#1:1463,9\n711#1:1497\n691#1:1506\n757#1:1507\n757#1:1508,9\n777#1:1575\n777#1:1576,9\n777#1:1610\n757#1:1619\n826#1:1621\n826#1:1622,9\n826#1:1663\n861#1:1664\n861#1:1665,9\n861#1:1738\n950#1:1783\n950#1:1784,9\n1024#1:1942\n1024#1:1943,9\n1024#1:2015\n950#1:2019\n290#1:1087,6\n290#1:1102,6\n290#1:1118\n322#1:1131,6\n322#1:1146,6\n322#1:1155\n360#1:1168,6\n360#1:1183,6\n368#1:1201,6\n368#1:1216,6\n368#1:1229\n382#1:1242,6\n382#1:1257,6\n382#1:1266\n360#1:1270\n434#1:1284,6\n434#1:1299,6\n440#1:1316,6\n440#1:1331,6\n440#1:1340\n434#1:1345\n649#1:1368,6\n649#1:1383,6\n649#1:1392\n691#1:1404,6\n691#1:1419,6\n696#1:1439,6\n696#1:1454,6\n711#1:1472,6\n711#1:1487,6\n711#1:1496\n696#1:1500\n691#1:1505\n757#1:1517,6\n757#1:1532,6\n762#1:1552,6\n762#1:1567,6\n777#1:1585,6\n777#1:1600,6\n777#1:1609\n762#1:1613\n757#1:1618\n826#1:1631,6\n826#1:1646,6\n826#1:1662\n861#1:1674,6\n861#1:1689,6\n864#1:1706,6\n864#1:1721,6\n864#1:1732\n861#1:1737\n916#1:1755,6\n916#1:1770,6\n916#1:1781\n950#1:1793,6\n950#1:1808,6\n953#1:1826,6\n953#1:1841,6\n962#1:1864,6\n962#1:1879,6\n962#1:1890\n1004#1:1905,6\n1004#1:1920,6\n1004#1:1929\n953#1:1933\n1024#1:1952,6\n1024#1:1967,6\n1034#1:1984,6\n1034#1:1999,6\n1034#1:2010\n1024#1:2014\n950#1:2018\n290#1:1093,9\n290#1:1108\n290#1:1116,2\n322#1:1137,9\n322#1:1152,3\n360#1:1174,9\n360#1:1189\n368#1:1207,9\n368#1:1222\n368#1:1227,2\n382#1:1248,9\n382#1:1263,3\n360#1:1268,2\n434#1:1290,9\n434#1:1305\n440#1:1322,9\n440#1:1337,3\n434#1:1343,2\n649#1:1374,9\n649#1:1389,3\n691#1:1410,9\n691#1:1425\n696#1:1445,9\n696#1:1460\n711#1:1478,9\n711#1:1493,3\n696#1:1498,2\n691#1:1503,2\n757#1:1523,9\n757#1:1538\n762#1:1558,9\n762#1:1573\n777#1:1591,9\n777#1:1606,3\n762#1:1611,2\n757#1:1616,2\n826#1:1637,9\n826#1:1652\n826#1:1660,2\n861#1:1680,9\n861#1:1695\n864#1:1712,9\n864#1:1727\n864#1:1730,2\n861#1:1735,2\n916#1:1761,9\n916#1:1776\n916#1:1779,2\n950#1:1799,9\n950#1:1814\n953#1:1832,9\n953#1:1847\n962#1:1870,9\n962#1:1885\n962#1:1888,2\n1004#1:1911,9\n1004#1:1926,3\n953#1:1931,2\n1024#1:1958,9\n1024#1:1973\n1034#1:1990,9\n1034#1:2005\n1034#1:2008,2\n1024#1:2012,2\n950#1:2016,2\n360#1:1158\n360#1:1159,9\n360#1:1271\n434#1:1274\n434#1:1275,9\n434#1:1346\n1034#1:1974\n1034#1:1975,9\n1034#1:2011\n368#1:1191\n368#1:1192,9\n368#1:1230\n696#1:1429\n696#1:1430,9\n696#1:1501\n762#1:1542\n762#1:1543,9\n762#1:1614\n864#1:1697\n864#1:1698,8\n864#1:1733\n916#1:1746\n916#1:1747,8\n916#1:1782\n953#1:1816\n953#1:1817,9\n962#1:1855\n962#1:1856,8\n962#1:1891\n1004#1:1895\n1004#1:1896,9\n1004#1:1930\n953#1:1934\n622#1:1350,2\n627#1:1352,2\n632#1:1354,2\n164#1:2021\n206#1:2029\n296#1:2030,13\n330#1:2043,13\n662#1:2063,13\n833#1:2084,13\n*E\n"
)
public final class HomeScreenKt {
   private static final float HOME_TITLE_LIFT;
   @NotNull
   private static final String RECENTS_TITLE = "Recents";
   @NotNull
   private static final String LISTEN_AGAIN_TITLE = "Listen again";
   @NotNull
   private static final String RECENTLY_PLAYED_TITLE = "Recently Played";
   @NotNull
   private static final String ALBUMS_TITLE = "Albums";
   @NotNull
   private static final String SINGLES_TITLE = "Singles";
   @NotNull
   private static final String ALBUMS_SINGLES_TITLE = "Albums & singles";
   @NotNull
   private static final String NEW_ALBUMS_SINGLES_TITLE = "New albums & singles";
   @NotNull
   private static final String TRENDING_TITLE = "Trending";
   @NotNull
   private static final Set<String> landscapeTitles;

   private static final boolean matchesCurrentlyPlaying(ShelfItem $this$matchesCurrentlyPlaying, Song song) {
      if (song == null) {
         return false;
      } else {
         return $this$matchesCurrentlyPlaying.getVideoId() == null
            ? false
            : Intrinsics.areEqual($this$matchesCurrentlyPlaying.getVideoId(), song.getVideoId())
               || Intrinsics.areEqual($this$matchesCurrentlyPlaying.getTitle(), song.getTitle())
                  && Intrinsics.areEqual($this$matchesCurrentlyPlaying.getSubtitle(), song.getArtist());
      }
   }

   @FunctionKeyMeta(key = -1097375223, startOffset = 5697, endOffset = 10061)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void HomeScreen(
      @NotNull UiState<? extends List<HomeShelf>> state,
      @NotNull final LazyListState listState,
      @NotNull Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      @NotNull Function0<Unit> onRetry,
      boolean refreshing,
      @NotNull Function0<Unit> onRefresh,
      @NotNull PullToRefreshState pullState,
      @Nullable Modifier modifier,
      @NotNull PaddingValues contentPadding,
      @Nullable String title,
      boolean signedIn,
      @Nullable Function0<Unit> onSignIn,
      @Nullable Function1<? super ShelfItem, Unit> onItemLongPress,
      @Nullable Function0<Unit> onLoadMore,
      final boolean loadingMore,
      boolean recentlyPlayedLoading,
      @Nullable Song currentSong,
      boolean isPlaying,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var21
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
      Intrinsics.checkNotNullParameter(pullState, "pullState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(-1097375223);
      ComposerKt.sourceInformation(
         $composer,
         "C(HomeScreen)N(state,listState,onItemClick,onRetry,refreshing,onRefresh,pullState,modifier,contentPadding,title,signedIn,onSignIn,onItemLongPress,onLoadMore,loadingMore,recentlyPlayedLoading,currentSong,isPlaying)155@7011L2004,150@6870L2145:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(listState) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 256 : 128;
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

      if ((var21 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(modifier) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(title) ? 536870912 : 268435456;
      }

      if ((var21 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(signedIn) ? 4 : 2;
      }

      if ((var21 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onSignIn) ? 32 : 16;
      }

      if ((var21 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onItemLongPress) ? 256 : 128;
      }

      if ((var21 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onLoadMore) ? 2048 : 1024;
      }

      if ((var21 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(loadingMore) ? 16384 : 8192;
      }

      if ((var21 & 32768) != 0) {
         $dirty1 |= 196608;
      } else if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(recentlyPlayedLoading) ? 131072 : 65536;
      }

      if ((var21 & 65536) != 0) {
         $dirty1 |= 1572864;
      } else if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(currentSong) ? 1048576 : 524288;
      }

      if ((var21 & 131072) != 0) {
         $dirty1 |= 12582912;
      } else if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changed(isPlaying) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 4793491) != 4793490, $dirty & 1)) {
         if ((var21 & 128) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var21 & 1024) != 0) {
            signedIn = true;
         }

         if ((var21 & 2048) != 0) {
            onSignIn = null;
         }

         if ((var21 & 4096) != 0) {
            onItemLongPress = null;
         }

         if ((var21 & 8192) != 0) {
            onLoadMore = null;
         }

         if ((var21 & 16384) != 0) {
            loadingMore = false;
         }

         if ((var21 & 32768) != 0) {
            recentlyPlayedLoading = false;
         }

         if ((var21 & 65536) != 0) {
            currentSong = null;
         }

         if ((var21 & 131072) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1097375223, $dirty, $dirty1, "com.music.bitchord.ui.screens.HomeScreen (HomeScreen.kt:149)");
         }

         CommonKt.PullToRefresh(
            refreshing,
            onRefresh,
            pullState,
            modifier,
            ComposableLambdaKt.rememberComposableLambda(-593597155, true, HomeScreenKt::HomeScreen$lambda$0, $composer, 54),
            $composer,
            24576 | 14 & $dirty >> 12 | 112 & $dirty >> 12 | 896 & $dirty >> 12 | 7168 & $dirty >> 12,
            0
         );
         if (onLoadMore != null && state instanceof Success) {
            $composer.startReplaceGroup(1389168319);
            ComposerKt.sourceInformation($composer, "205@9099L32,213@9723L330,213@9684L369");
            final State loadMore$delegate = SnapshotStateKt.rememberUpdatedState(onLoadMore, $composer, 14 & $dirty1 >> 9);
            LazyListState var10000 = listState;
            Boolean var10001 = loadingMore;
            ComposerKt.sourceInformationMarkerStart($composer, 1984494675, "CC(remember):HomeScreen.kt#9igjgp");
            Composer $this$cache$iv = $composer;
            boolean invalid$iv = ($dirty & 112) == 32 | ($dirty1 & 57344) == 16384 | $composer.changed(loadMore$delegate);
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               Boolean var34 = var10001;
               LazyListState var33 = listState;
               int var31/* $VF was: $i$a$-cache-HomeScreenKt$HomeScreen$2 */ = 0;
               Function2 var35 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           Flow var10000x = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                           FlowCollector var10001x = new FlowCollector() {
                              public final Object emit(Pair<Integer, Integer> var1, Continuation<? super Unit> $completionx) {
                                 int lastVisible = ((Number)var1.component1()).intValue();
                                 int total = ((Number)var1.component2()).intValue();
                                 if (!loadingMore && total > 0 && lastVisible >= total - 3) {
                                    HomeScreenKt.HomeScreen$lambda$1(loadMore$delegate).invoke();
                                 }

                                 return Unit.INSTANCE;
                              }
                           };
                           Continuation var10002x = this;
                           this.label = 1;
                           if (var10000x.collect(var10001x, var10002x) == var2) {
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

                  private static final Pair invokeSuspend$lambda$0(LazyListState $listState) {
                     LazyListLayoutInfo layout = $listState.getLayoutInfo();
                     LazyListItemInfo var10000x = CollectionsKt.lastOrNull(layout.getVisibleItemsInfo());
                     return TuplesKt.to(var10000x != null ? var10000x.getIndex() : -1, layout.getTotalItemsCount());
                  }
               });
               var10000 = var33;
               var10001 = var34;
               Object value$iv = var35;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function2 var25 = (Function2)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            EffectsKt.LaunchedEffect(var10000, var10001, var25, $composer, 14 & $dirty >> 3 | 112 & $dirty1 >> 9);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1390115865);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var37 = $composer.endRestartGroup();
      if (var37 != null) {
         var37.updateScope(HomeScreenKt::HomeScreen$lambda$3);
      }
   }

   private static final void itemsIndexedShelves(
      LazyListScope $this$itemsIndexedShelves,
      List<HomeShelf> shelves,
      Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress,
      Song currentSong,
      boolean isPlaying
   ) {
      String[] $this$forEach$iv = new String[2];
      String var10002 = "Listen again".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      $this$forEach$iv[0] = var10002;
      var10002 = "Trending".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      $this$forEach$iv[1] = var10002;
      Set hiddenTitles = SetsKt.setOf($this$forEach$iv);
      Iterable $this$forEach$ivx = shelves;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$ivx) {
         HomeShelf shelf = (HomeShelf)element$iv;
         int var12/* $VF was: $i$a$-forEach-HomeScreenKt$itemsIndexedShelves$1 */ = 0;
         String title = shelf.getTitle();
         String var10001 = title.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
         if (!hiddenTitles.contains(var10001)) {
            Function1 openItem = HomeScreenKt::itemsIndexedShelves$lambda$0$0;
            if (StringsKt.equals(title, "Recents", true)) {
               LazyListScope.item$default(
                  $this$itemsIndexedShelves,
                  "recents",
                  null,
                  ComposableLambdaKt.composableLambdaInstance(1318264253, true, HomeScreenKt::itemsIndexedShelves$lambda$0$1),
                  2,
                  null
               );
            } else {
               Set var10000 = landscapeTitles;
               var10001 = title.toLowerCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
               if (var10000.contains(var10001)) {
                  LazyListScope.item$default(
                     $this$itemsIndexedShelves,
                     title,
                     null,
                     ComposableLambdaKt.composableLambdaInstance(-1644106202, true, HomeScreenKt::itemsIndexedShelves$lambda$0$2),
                     2,
                     null
                  );
               } else {
                  LazyListScope.item$default(
                     $this$itemsIndexedShelves,
                     title,
                     null,
                     ComposableLambdaKt.composableLambdaInstance(1906536902, true, HomeScreenKt::itemsIndexedShelves$lambda$0$3),
                     2,
                     null
                  );
               }
            }
         }
      }
   }

   @FunctionKeyMeta(key = 1691130963, startOffset = 12266, endOffset = 13171)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SquareShelf(
      String title,
      String subtitle,
      List<ShelfItem> items,
      Function1<? super ShelfItem, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress,
      Song currentSong,
      boolean isPlaying,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(1691130963);
      ComposerKt.sourceInformation(
         $composer, "C(SquareShelf)N(title,subtitle,items,onItemClick,onItemLongPress,currentSong,isPlaying)289@12491L678:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(items) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onItemLongPress) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(currentSong) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1691130963, $dirty, -1, "com.music.bitchord.ui.screens.SquareShelf (HomeScreen.kt:288)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var52 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         Modifier modifier$iv$iv = var52;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$SquareShelf_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$SquareShelf$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1156279949, "C290@12542L30,294@12736L427,291@12581L582:HomeScreen.kt#kqus16");
         SectionHeader(title, subtitle, null, $composerx, 14 & $dirty | 112 & $dirty, 4);
         PaddingValues var56 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10001 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Object var10002 = null;
         Object var10003 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 1007136692, "CC(remember):HomeScreen.kt#9igjgp");
         Composer var55 = $composerx;
         boolean invalid$iv = $composer.changedInstance(items)
            | ($dirty & 7168) == 2048
            | ($dirty & 57344) == 16384
            | $composer.changedInstance(currentSong)
            | ($dirty & 3670016) == 1048576;
         int $i$f$cache = 0;
         Object it$iv = var55.rememberedValue();
         int var43/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var44 = null;
            Object var45 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var46 = var10001;
            PaddingValues var47 = var56;
            int var48/* $VF was: $i$a$-cache-HomeScreenKt$SquareShelf$1$1 */ = 0;
            Function1 var49 = HomeScreenKt::SquareShelf$lambda$0$0$0;
            var56 = var47;
            var10001 = var46;
            var10002 = var45;
            var10003 = var44;
            Object value$iv = var49;
            var55.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function1 var54 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ShelfRowKt.ShelfRow(var56, var10001, (Modifier)var10002, (LazyListState)var10003, var54, $composerx, 54, 12);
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

      ScopeUpdateScope var57 = $composer.endRestartGroup();
      if (var57 != null) {
         var57.updateScope(HomeScreenKt::SquareShelf$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 312666261, startOffset = 13280, endOffset = 14407)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PortraitShelf(
      String title,
      String subtitle,
      List<ShelfItem> items,
      Function1<? super ShelfItem, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress,
      Song currentSong,
      boolean isPlaying,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(312666261);
      ComposerKt.sourceInformation(
         $composer, "C(PortraitShelf)N(title,subtitle,items,onItemClick,onItemLongPress,currentSong,isPlaying)321@13507L898:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(items) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onItemLongPress) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(currentSong) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(312666261, $dirty, -1, "com.music.bitchord.ui.screens.PortraitShelf (HomeScreen.kt:320)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var39 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         Modifier modifier$iv$iv = var39;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$PortraitShelf_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$PortraitShelf$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -174099665, "C322@13558L30,323@13616L783,323@13597L802:HomeScreen.kt#kqus16");
         SectionHeader(title, subtitle, null, $composerx, 14 & $dirty | 112 & $dirty, 4);
         BoxWithConstraintsKt.BoxWithConstraints(
            null,
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-571791007, true, HomeScreenKt::PortraitShelf$lambda$0$0, $composerx, 54),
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

      ScopeUpdateScope var41 = $composer.endRestartGroup();
      if (var41 != null) {
         var41.updateScope(HomeScreenKt::PortraitShelf$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1807410940, startOffset = 14598, endOffset = 16446)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void CompactTrackRow(
      @NotNull String title,
      @NotNull String subtitle,
      @Nullable String thumbnailUrl,
      @NotNull Function0<Unit> onClick,
      @Nullable Function0<Unit> onLongPress,
      boolean isCurrent,
      boolean isPlaying,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1807410940);
      ComposerKt.sourceInformation(
         $composer, "C(CompactTrackRow)N(title,subtitle,thumbnailUrl,onClick,onLongPress,isCurrent,isPlaying)362@14890L68,359@14816L1628:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(thumbnailUrl) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 32) != 0) {
            isCurrent = false;
         }

         if ((var9 & 64) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1807410940, $dirty, -1, "com.music.bitchord.ui.screens.CompactTrackRow (HomeScreen.kt:358)");
         }

         Modifier var10000 = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
               onClick,
               onLongPress,
               false,
               false,
               $composer,
               6 | 112 & $dirty >> 6 | 896 & $dirty >> 6,
               12
            ),
            onLongPress
         );
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         Modifier var78 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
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
         Modifier modifier$iv$iv = var78;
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
         int var34/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$CompactTrackRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Row-HomeScreenKt$CompactTrackRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1827725210, "C367@15109L573,380@15691L29,381@15729L615:HomeScreen.kt#kqus16");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 48;
         int $i$f$getDpx = 0;
         Modifier var80 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var80;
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
         int var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$CompactTrackRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-HomeScreenKt$CompactTrackRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1781281786, "C368@15149L431:HomeScreen.kt#kqus16");
         String var67 = ModelsKt.artworkAt(thumbnailUrl, 160);
         ContentScale var68 = ContentScale.Companion.getCrop();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 48;
         int $i$f$getDpxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $this$dp$ivxx = 7;
         $i$f$getDpxx = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            )
         );
         $this$dp$ivxx = 7;
         $i$f$getDpxx = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            )
         );
         $this$dp$ivxx = 7;
         $i$f$getDpxx = 0;
         Modifier var71 = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            )
         );
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            var67, null, var71, null, null, null, var68, 0.0F, null, 0, false, $composerxx, 1572912, 0, 1976
         );
         if (isCurrent && isPlaying) {
            $composerxx.startReplaceGroup(-195993403);
            ComposerKt.sourceInformation($composerxx, "378@15621L51");
            CommonKt.SearchPlayingBars($this$CompactTrackRow_u24lambda_u240_u240.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1780779184);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 12;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var82 = RowScope.weight$default($this$CompactTrackRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         $composer$ivxx = $composerx;
         $changed$ivxx = 0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         modifier$iv$ivx = var82;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & $changed$ivxx << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivx = $composer$iv$ivx;
         $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         $i$f$ReusableComposeNodex = 0;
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

         $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         ColumnScope $this$CompactTrackRow_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
         var66/* $VF was: $i$a$-Box-HomeScreenKt$CompactTrackRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -673056434, "C384@15845L10,382@15771L289,391@16150L10,392@16211L11,389@16073L261:HomeScreen.kt#kqus16"
         );
         TextStyle var112 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var128;
         if (isCurrent) {
            $composerxx.startReplaceGroup(-1130086321);
            $composerxx.endReplaceGroup();
            var128 = CommonKt.getPlayingAccent();
         } else {
            $composerxx.startReplaceGroup(-1130084882);
            ComposerKt.sourceInformation($composerxx, "385@15941L11");
            long var72 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            $composerxx.endReplaceGroup();
            var128 = var72;
         }

         long var74 = var128;
         int var76 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            title, null, var74, 0L, null, null, null, 0L, null, null, 0L, var76, false, 1, 0, null, var112, $composerxx, 14 & $dirty, 3120, 55290
         );
         TextStyle var113 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var74 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         var76 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            subtitle, null, var74, 0L, null, null, null, 0L, null, null, 0L, var76, false, 1, 0, null, var113, $composerxx, 14 & $dirty >> 3, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (onLongPress != null) {
            $composerx.startReplaceGroup(1828944718);
            ComposerKt.sourceInformation($composerx, "398@16392L36");
            CommonKt.RowMoreButton_MBs18nI/* $VF was: RowMoreButton-MBs18nI */(onLongPress, null, 0L, 0.0F, $composerx, 14 & $dirty >> 12, 14);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1829002378);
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

      ScopeUpdateScope var129 = $composer.endRestartGroup();
      if (var129 != null) {
         var129.updateScope(HomeScreenKt::CompactTrackRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1334898356, startOffset = 16622, endOffset = 16914)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void HomeTitle(String title, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-1334898356);
      ComposerKt.sourceInformation($composer, "C(HomeTitle)N(title,modifier)412@16746L10,413@16801L11,410@16688L224:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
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
            ComposerKt.traceEventStart(-1334898356, $dirty, -1, "com.music.bitchord.ui.screens.HomeTitle (HomeScreen.kt:409)");
         }

         TextStyle var6 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getDisplayLarge();
         long var7 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var9 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            modifier, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            title, var9, var7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var6, $composer, 14 & $dirty, 0, 65528
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(HomeScreenKt::HomeTitle$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 1330420779, startOffset = 17243, endOffset = 18771)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SectionHeader(
      @NotNull String title, @Nullable String subtitle, @Nullable Function0<Unit> onShowAll, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      $composer = $composer.startRestartGroup(1330420779);
      ComposerKt.sourceInformation($composer, "C(SectionHeader)N(title,subtitle,onShowAll)431@17372L25,432@17424L31,433@17460L1309:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onShowAll) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            subtitle = "";
         }

         if ((var5 & 4) != 0) {
            onShowAll = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1330420779, $dirty, -1, "com.music.bitchord.ui.screens.SectionHeader (HomeScreen.kt:430)");
         }

         String displayTitle = localizeShelfTitle(title, $composer, 14 & $dirty);
         String displaySubtitle = localizeShelfSubtitle(subtitle, $composer, 14 & $dirty >> 3);
         Modifier var10000 = Modifier.Companion;
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         Modifier var72 = SizeKt.fillMaxWidth$default(
            PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            0.0F,
            1,
            null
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
         Modifier modifier$iv$iv = var72;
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
         int var32/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$SectionHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-HomeScreenKt$SectionHeader$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 268949124, "C439@17659L689:HomeScreen.kt#kqus16");
         Modifier modifier$iv = RowScope.weight$default($this$SectionHeader_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier modifier$iv$ivx = modifier$iv;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var60/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$SectionHeader_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Column-HomeScreenKt$SectionHeader$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 512770625, "C442@17782L10,443@17847L11,440@17701L265:HomeScreen.kt#kqus16");
         TextStyle var65 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getHeadlineMedium();
         long var66 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int var68 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            displayTitle, null, var66, 0L, null, null, null, 0L, null, null, 0L, var68, false, 2, 0, null, var65, $composerxx, 0, 3120, 55290
         );
         if (!StringsKt.isBlank(displaySubtitle)) {
            $composerxx.startReplaceGroup(513087320);
            ComposerKt.sourceInformation($composerxx, "450@18123L10,451@18189L11,448@18031L293");
            var65 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
            var66 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
            var68 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               displaySubtitle, null, var66, 0L, null, null, null, 0L, null, null, 0L, var68, false, 1, 0, null, var65, $composerxx, 0, 3120, 55290
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(513382781);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (onShowAll != null) {
            $composerx.startReplaceGroup(269655148);
            ComposerKt.sourceInformation($composerx, "459@18423L35,460@18498L10,461@18559L11,458@18394L359");
            String var74 = StringResourcesKt.stringResource(String1_commonMainKt.getShow_all(Res.string.INSTANCE), $composerx, 0);
            TextStyle var79 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleSmall();
            long var69 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               Modifier.Companion, false, null, null, null, onShowAll, 15, null
            );
            $i$f$Column = 12;
            int $i$f$getDpx = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column);
            $i$f$Column = 4;
            int $i$f$getDpxx = 0;
            float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column);
            $i$f$Column = 4;
            int $i$f$getDpxxx = 0;
            Modifier var75 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, var10001, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column), 4, null
            );
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var74, var75, var69, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var79, $composerx, 0, 0, 65528
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(270010067);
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

      ScopeUpdateScope var87 = $composer.endRestartGroup();
      if (var87 != null) {
         var87.updateScope(HomeScreenKt::SectionHeader$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -811698402, startOffset = 18793, endOffset = 25107)
   @Composable
   @NotNull
   public static final String localizeShelfTitle(@NotNull String title, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(title, "title");
      ComposerKt.sourceInformationMarkerStart($composer, -811698402, "C(localizeShelfTitle)N(title):HomeScreen.kt#kqus16");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-811698402, $changed, -1, "com.music.bitchord.ui.screens.localizeShelfTitle (HomeScreen.kt:470)");
      }

      String trimmed = StringsKt.trim(title).toString();
      String var34;
      if (StringsKt.equals(trimmed, "Recents", true)
         || StringsKt.equals(trimmed, "Recently played", true)
         || StringsKt.equals(trimmed, "Gần đây", true)
         || StringsKt.equals(trimmed, "最近", true)) {
         $composer.startReplaceGroup(1641894726);
         ComposerKt.sourceInformation($composer, "477@19141L40");
         String var30 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_recents(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var30;
      } else if (StringsKt.equals(trimmed, "Playlists", true) || StringsKt.equals(trimmed, "Danh sách phát", true) || StringsKt.equals(trimmed, "再生リスト", true)) {
         $composer.startReplaceGroup(1641902274);
         ComposerKt.sourceInformation($composer, "481@19377L36");
         String var29 = StringResourcesKt.stringResource(String1_commonMainKt.getPlaylists(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var29;
      } else if (StringsKt.equals(trimmed, "Albums", true) || StringsKt.equals(trimmed, "Album", true) || StringsKt.equals(trimmed, "アルバム", true)) {
         $composer.startReplaceGroup(1641909279);
         ComposerKt.sourceInformation($composer, "485@19596L33");
         String var28 = StringResourcesKt.stringResource(String0_commonMainKt.getAlbums(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var28;
      } else if (StringsKt.equals(trimmed, "Artists", true) || StringsKt.equals(trimmed, "Nghệ sĩ", true) || StringsKt.equals(trimmed, "アーティスト", true)) {
         $composer.startReplaceGroup(1641916352);
         ComposerKt.sourceInformation($composer, "489@19817L34");
         String var27 = StringResourcesKt.stringResource(String0_commonMainKt.getArtists(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var27;
      } else if (StringsKt.equals(trimmed, "Subscriptions", true)
         || StringsKt.equals(trimmed, "Đã đăng ký", true)
         || StringsKt.equals(trimmed, "登録チャンネル", true)) {
         $composer.startReplaceGroup(1641923782);
         ComposerKt.sourceInformation($composer, "493@20049L40");
         String var26 = StringResourcesKt.stringResource(String1_commonMainKt.getSubscriptions(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var26;
      } else if (StringsKt.equals(trimmed, "Trending community playlists", true)
         || StringsKt.equals(trimmed, "Danh sách phát cộng đồng thịnh hành", true)
         || StringsKt.equals(trimmed, "Danh sách phát thịnh hành trong cộng đồng người dùng", true)
         || StringsKt.equals(trimmed, "急上昇のコミュニティ再生リスト", true)) {
         $composer.startReplaceGroup(1641936315);
         ComposerKt.sourceInformation($composer, "498@20440L61");
         String var25 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_trending_community_playlists(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var25;
      } else if (StringsKt.equals(trimmed, "Featured playlists for you", true)
         || StringsKt.equals(trimmed, "Danh sách phát đề xuất cho bạn", true)
         || StringsKt.equals(trimmed, "Danh sách phát nổi bật dành cho bạn", true)
         || StringsKt.equals(trimmed, "おすすめの再生リスト", true)) {
         $composer.startReplaceGroup(1641948569);
         ComposerKt.sourceInformation($composer, "503@20823L59");
         String var24 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_featured_playlists_for_you(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var24;
      } else if (StringsKt.equals(trimmed, "Quick picks", true)
         || StringsKt.equals(trimmed, "Lựa chọn nhanh", true)
         || StringsKt.equals(trimmed, "Chọn nhanh đài phát", true)
         || StringsKt.equals(trimmed, "クイック ミックス", true)) {
         $composer.startReplaceGroup(1641959210);
         ComposerKt.sourceInformation($composer, "508@21156L44");
         String var23 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_quick_picks(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var23;
      } else if (StringsKt.equals(trimmed, "Listen again", true) || StringsKt.equals(trimmed, "Nghe lại", true) || StringsKt.equals(trimmed, "もう一度聴く", true)) {
         $composer.startReplaceGroup(1641966827);
         ComposerKt.sourceInformation($composer, "512@21394L45");
         String var22 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_listen_again(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var22;
      } else if (StringsKt.equals(trimmed, "Mixed for you", true)
         || StringsKt.equals(trimmed, "Dành riêng cho bạn", true)
         || StringsKt.equals(trimmed, "ミックス", true)) {
         $composer.startReplaceGroup(1641974764);
         ComposerKt.sourceInformation($composer, "516@21642L46");
         String var21 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_mixed_for_you(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var21;
      } else if (StringsKt.startsWith(trimmed, "Similar to", true)) {
         $composer.startReplaceGroup(-638278297);
         ComposerKt.sourceInformation($composer, "519@21818L49");
         var34 = trimmed.substring(10);
         Intrinsics.checkNotNullExpressionValue(var34, "substring(...)");
         String rest = StringsKt.trim(var34).toString();
         StringResource var33 = String1_commonMainKt.getShelf_similar_to(Res.string.INSTANCE);
         Object[] var7 = new Object[]{rest};
         String var5 = StringResourcesKt.stringResource(var33, var7, $composer, 0);
         $composer.endReplaceGroup();
         var34 = var5;
      } else if (StringsKt.startsWith(trimmed, "Tương tự như", true)) {
         $composer.startReplaceGroup(-638088825);
         ComposerKt.sourceInformation($composer, "523@22009L49");
         var34 = trimmed.substring(12);
         Intrinsics.checkNotNullExpressionValue(var34, "substring(...)");
         String rest = StringsKt.trim(var34).toString();
         StringResource var36 = String1_commonMainKt.getShelf_similar_to(Res.string.INSTANCE);
         Object[] var32 = new Object[]{rest};
         String var8 = StringResourcesKt.stringResource(var36, var32, $composer, 0);
         $composer.endReplaceGroup();
         var34 = var8;
      } else if (StringsKt.equals(trimmed, "Forgotten favorites", true)
         || StringsKt.equals(trimmed, "Giai điệu quen thuộc", true)
         || StringsKt.equals(trimmed, "よく聴いたお気に入りの曲", true)) {
         $composer.startReplaceGroup(1641995410);
         ComposerKt.sourceInformation($composer, "528@22287L52");
         String var20 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_forgotten_favorites(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var20;
      } else if (StringsKt.equals(trimmed, "Recommended music videos", true)
         || StringsKt.equals(trimmed, "Video âm nhạc đề xuất", true)
         || StringsKt.equals(trimmed, "おすすめのミュージック ビデオ", true)) {
         $composer.startReplaceGroup(1642004375);
         ComposerKt.sourceInformation($composer, "532@22567L57");
         String var19 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_recommended_music_videos(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var19;
      } else if (StringsKt.equals(trimmed, "From your library", true)
         || StringsKt.equals(trimmed, "Từ thư viện của bạn", true)
         || StringsKt.equals(trimmed, "ライブラリから", true)) {
         $composer.startReplaceGroup(1642012944);
         ComposerKt.sourceInformation($composer, "536@22835L50");
         String var18 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_from_your_library(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var18;
      } else if (StringsKt.equals(trimmed, "Charts", true) || StringsKt.equals(trimmed, "Bảng xếp hạng", true) || StringsKt.equals(trimmed, "チャート", true)) {
         $composer.startReplaceGroup(1642020645);
         ComposerKt.sourceInformation($composer, "540@23076L39");
         String var17 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_charts(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var17;
      } else if (StringsKt.equals(trimmed, "New releases", true)
         || StringsKt.equals(trimmed, "Bản phát hành mới", true)
         || StringsKt.equals(trimmed, "最新リリース", true)) {
         $composer.startReplaceGroup(1642028395);
         ComposerKt.sourceInformation($composer, "544@23318L45");
         String var16 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_new_releases(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var16;
      } else if (StringsKt.equals(trimmed, "Top music videos", true)
         || StringsKt.equals(trimmed, "Video âm nhạc hàng đầu", true)
         || StringsKt.equals(trimmed, "人気のミュージック ビデオ", true)) {
         $composer.startReplaceGroup(1642036847);
         ComposerKt.sourceInformation($composer, "548@23582L49");
         String var15 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_top_music_videos(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var15;
      } else if (StringsKt.equals(trimmed, "For you", true) || StringsKt.equals(trimmed, "Dành cho bạn", true) || StringsKt.equals(trimmed, "あなたへのおすすめ", true)) {
         $composer.startReplaceGroup(1642044678);
         ComposerKt.sourceInformation($composer, "552@23827L40");
         String var14 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_for_you(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var14;
      } else if (StringsKt.equals(trimmed, "Hits today", true)
         || StringsKt.equals(trimmed, "Today's Hits", true)
         || StringsKt.equals(trimmed, "Bản hit hôm nay", true)
         || StringsKt.equals(trimmed, "今日のヒット曲", true)) {
         $composer.startReplaceGroup(1642054441);
         ComposerKt.sourceInformation($composer, "557@24132L43");
         String var13 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_hits_today(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var13;
      } else if (StringsKt.equals(trimmed, "Artists on the rise", true) || StringsKt.equals(trimmed, "Nghệ sĩ đang lên", true)) {
         $composer.startReplaceGroup(1642060626);
         ComposerKt.sourceInformation($composer, "560@24325L52");
         String var12 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_artists_on_the_rise(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var12;
      } else if (StringsKt.equals(trimmed, "Concerts", true) || StringsKt.equals(trimmed, "Buổi hòa nhạc", true) || StringsKt.equals(trimmed, "コンサート", true)) {
         $composer.startReplaceGroup(1642068487);
         ComposerKt.sourceInformation($composer, "564@24571L41");
         String var11 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_concerts(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var11;
      } else if (StringsKt.startsWith(trimmed, "Shorts", true) || StringsKt.equals(trimmed, "Shorts nổi bật", true) || StringsKt.equals(trimmed, "ショート", true)) {
         $composer.startReplaceGroup(1642076069);
         ComposerKt.sourceInformation($composer, "568@24808L39");
         String var10 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_shorts(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var10;
      } else if (!StringsKt.equals(trimmed, "Trending", true) && !StringsKt.equals(trimmed, "Thịnh hành", true) && !StringsKt.equals(trimmed, "急上昇", true)) {
         $composer.startReplaceGroup(1642085187);
         $composer.endReplaceGroup();
         var34 = title;
      } else {
         $composer.startReplaceGroup(1642083367);
         ComposerKt.sourceInformation($composer, "572@25036L41");
         String var9 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_trending(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var34 = var9;
      }

      String var4 = var34;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var4;
   }

   @FunctionKeyMeta(key = -379906408, startOffset = 25129, endOffset = 26128)
   @Composable
   @NotNull
   public static final String localizeShelfSubtitle(@NotNull String subtitle, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      ComposerKt.sourceInformationMarkerStart($composer, -379906408, "C(localizeShelfSubtitle)N(subtitle):HomeScreen.kt#kqus16");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-379906408, $changed, -1, "com.music.bitchord.ui.screens.localizeShelfSubtitle (HomeScreen.kt:577)");
      }

      String trimmed = StringsKt.trim(subtitle).toString();
      String var10000;
      if (StringsKt.equals(trimmed, "TOP TUNES RIGHT NOW", true)
         || StringsKt.equals(trimmed, "Top tunes right now", true)
         || StringsKt.equals(trimmed, "Giai điệu hàng đầu hiện nay", true)
         || StringsKt.equals(trimmed, "注目の曲", true)) {
         $composer.startReplaceGroup(-17825236);
         ComposerKt.sourceInformation($composer, "584@25524L52");
         String var7 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_top_tunes_right_now(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var10000 = var7;
      } else if (StringsKt.equals(trimmed, "From the community", true)
         || StringsKt.equals(trimmed, "Từ cộng đồng", true)
         || StringsKt.equals(trimmed, "コミュニティより", true)) {
         $composer.startReplaceGroup(-17816981);
         ComposerKt.sourceInformation($composer, "588@25782L51");
         String var6 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_from_the_community(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var10000 = var6;
      } else if (!StringsKt.equals(trimmed, "YouTube Charts", true)
         && !StringsKt.equals(trimmed, "Bảng xếp hạng YouTube", true)
         && !StringsKt.equals(trimmed, "YouTube チャート", true)) {
         $composer.startReplaceGroup(-17806464);
         $composer.endReplaceGroup();
         var10000 = subtitle;
      } else {
         $composer.startReplaceGroup(-17808473);
         ComposerKt.sourceInformation($composer, "592@26048L47");
         String var5 = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_youtube_charts(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var10000 = var5;
      }

      String var4 = var10000;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var4;
   }

   @FunctionKeyMeta(key = 1727359396, startOffset = 26151, endOffset = 28658)
   @Composable
   @NotNull
   public static final String localizeCardSubtitle(@NotNull String subtitle, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      $composer.startReplaceGroup(1727359396);
      ComposerKt.sourceInformation($composer, "C(localizeCardSubtitle)N(subtitle)602@26336L42,603@26401L39,604@26462L38,605@26525L35:HomeScreen.kt#kqus16");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1727359396, $changed, -1, "com.music.bitchord.ui.screens.localizeCardSubtitle (HomeScreen.kt:598)");
      }

      if (StringsKt.isBlank(subtitle)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         $composer.endReplaceGroup();
         return subtitle;
      } else {
         String delimiter = " • ";
         CharSequence var10000 = subtitle;
         String[] songLabel = new String[]{delimiter};
         List parts = StringsKt.split$default(var10000, songLabel, false, 0, 6, null);
         String songLabelx = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_song_item(Res.string.INSTANCE), $composer, 0);
         String singleLabel = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_single(Res.string.INSTANCE), $composer, 0);
         String chartLabel = StringResourcesKt.stringResource(String1_commonMainKt.getShelf_chart(Res.string.INSTANCE), $composer, 0);
         String playlistLabel = StringResourcesKt.stringResource(String1_commonMainKt.getPlaylist(Res.string.INSTANCE), $composer, 0);
         Iterable $this$map$iv = parts;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            String part = (String)item$iv$iv;
            Collection var31 = destination$iv$iv;
            int var19/* $VF was: $i$a$-map-HomeScreenKt$localizeCardSubtitle$localizedParts$1 */ = 0;
            String trimmed = StringsKt.trim(part).toString();
            String var21 = trimmed;
            Locale var55 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var56 = var21.toLowerCase(var55);
            Intrinsics.checkNotNullExpressionValue(var56, "toLowerCase(...)");
            String lower = var56;
            if (StringsKt.equals(trimmed, "Song", true)
               || StringsKt.equals(trimmed, "Titre", true)
               || StringsKt.equals(trimmed, "Bài hát", true)
               || StringsKt.equals(trimmed, "曲", true)) {
               $composer.startReplaceGroup(1024769306);
               $composer.endReplaceGroup();
               var56 = songLabelx;
            } else if (StringsKt.equals(trimmed, "Single", true) || StringsKt.equals(trimmed, "Đĩa đơn", true) || StringsKt.equals(trimmed, "シングル", true)) {
               $composer.startReplaceGroup(1024775004);
               $composer.endReplaceGroup();
               var56 = singleLabel;
            } else if (StringsKt.equals(trimmed, "Chart", true) || StringsKt.equals(trimmed, "Bảng xếp hạng", true) || StringsKt.equals(trimmed, "チャート", true)) {
               $composer.startReplaceGroup(1024780923);
               $composer.endReplaceGroup();
               var56 = chartLabel;
            } else if (StringsKt.equals(trimmed, "Playlist", true)
               || StringsKt.equals(trimmed, "Danh sách phát", true)
               || StringsKt.equals(trimmed, "再生リスト", true)) {
               $composer.startReplaceGroup(1024786974);
               $composer.endReplaceGroup();
               var56 = playlistLabel;
            } else if (StringsKt.endsWith$default(lower, " views", false, 2, null)
               || StringsKt.endsWith$default(lower, " view", false, 2, null)
               || StringsKt.endsWith$default(lower, " lượt xem", false, 2, null)
               || StringsKt.endsWith$default(lower, " 回視聴", false, 2, null)
               || StringsKt.endsWith$default(lower, "回視聴", false, 2, null)) {
               $composer.startReplaceGroup(1703808396);
               ComposerKt.sourceInformation($composer, "");
               String count = StringsKt.trim(StringsKt.substringBeforeLast(trimmed, ' ', "")).toString();
               CharSequence $this$any$iv = count;
               int $i$f$any = 0;
               int var46 = 0;

               while (true) {
                  if (var46 >= $this$any$iv.length()) {
                     var64 = false;
                     break;
                  }

                  char element$iv = $this$any$iv.charAt(var46);
                  char it = element$iv;
                  int var52/* $VF was: $i$a$-any-HomeScreenKt$localizeCardSubtitle$localizedParts$1$1 */ = 0;
                  if (Character.isDigit(it)) {
                     var64 = true;
                     break;
                  }

                  var46++;
               }

               if (var64) {
                  $composer.startReplaceGroup(1024796644);
                  ComposerKt.sourceInformation($composer, "621@27768L51");
                  StringResource var65 = String0_commonMainKt.getCard_views_format(Res.string.INSTANCE);
                  Object[] var44 = new Object[]{count};
                  $this$any$iv = StringResourcesKt.stringResource(var65, var44, $composer, 0);
                  $composer.endReplaceGroup();
                  var56 = $this$any$iv;
               } else {
                  $composer.startReplaceGroup(1024798421);
                  $composer.endReplaceGroup();
                  var56 = part;
               }

               String var54 = var56;
               $composer.endReplaceGroup();
               var56 = var54;
            } else if (StringsKt.endsWith$default(lower, " plays", false, 2, null)
               || StringsKt.endsWith$default(lower, " play", false, 2, null)
               || StringsKt.endsWith$default(lower, " lượt phát", false, 2, null)
               || StringsKt.endsWith$default(lower, " 回再生", false, 2, null)
               || StringsKt.endsWith$default(lower, "回再生", false, 2, null)) {
               $composer.startReplaceGroup(1704169484);
               ComposerKt.sourceInformation($composer, "");
               String count = StringsKt.trim(StringsKt.substringBeforeLast(trimmed, ' ', "")).toString();
               CharSequence $this$any$iv = count;
               int $i$f$any = 0;
               int var45 = 0;

               while (true) {
                  if (var45 >= $this$any$iv.length()) {
                     var61 = false;
                     break;
                  }

                  char element$iv = $this$any$iv.charAt(var45);
                  char it = element$iv;
                  int var51/* $VF was: $i$a$-any-HomeScreenKt$localizeCardSubtitle$localizedParts$1$2 */ = 0;
                  if (Character.isDigit(it)) {
                     var61 = true;
                     break;
                  }

                  var45++;
               }

               if (var61) {
                  $composer.startReplaceGroup(1024808292);
                  ComposerKt.sourceInformation($composer, "626@28132L51");
                  StringResource var62 = String0_commonMainKt.getCard_plays_format(Res.string.INSTANCE);
                  Object[] var42 = new Object[]{count};
                  $this$any$iv = StringResourcesKt.stringResource(var62, var42, $composer, 0);
                  $composer.endReplaceGroup();
                  var56 = $this$any$iv;
               } else {
                  $composer.startReplaceGroup(1024810069);
                  $composer.endReplaceGroup();
                  var56 = part;
               }

               String var53 = var56;
               $composer.endReplaceGroup();
               var56 = var53;
            } else if (!StringsKt.endsWith$default(lower, " songs", false, 2, null)
               && !StringsKt.endsWith$default(lower, " song", false, 2, null)
               && !StringsKt.endsWith$default(lower, " bài hát", false, 2, null)
               && !StringsKt.endsWith$default(lower, " 曲", false, 2, null)
               && !StringsKt.endsWith$default(lower, "曲", false, 2, null)) {
               $composer.startReplaceGroup(1024822773);
               $composer.endReplaceGroup();
               var56 = part;
            } else {
               $composer.startReplaceGroup(1704524620);
               ComposerKt.sourceInformation($composer, "");
               String count = StringsKt.trim(StringsKt.substringBeforeLast(trimmed, ' ', "")).toString();
               CharSequence $this$any$iv = count;
               int $i$f$any = 0;
               int var26 = 0;

               while (true) {
                  if (var26 >= $this$any$iv.length()) {
                     var57 = false;
                     break;
                  }

                  char element$iv = $this$any$iv.charAt(var26);
                  char it = element$iv;
                  int var29/* $VF was: $i$a$-any-HomeScreenKt$localizeCardSubtitle$localizedParts$1$3 */ = 0;
                  if (Character.isDigit(it)) {
                     var57 = true;
                     break;
                  }

                  var26++;
               }

               if (var57) {
                  $composer.startReplaceGroup(1024819748);
                  ComposerKt.sourceInformation($composer, "631@28490L51");
                  StringResource var58 = String0_commonMainKt.getCard_songs_format(Res.string.INSTANCE);
                  Object[] var40 = new Object[]{count};
                  $this$any$iv = StringResourcesKt.stringResource(var58, var40, $composer, 0);
                  $composer.endReplaceGroup();
                  var56 = $this$any$iv;
               } else {
                  $composer.startReplaceGroup(1024821525);
                  $composer.endReplaceGroup();
                  var56 = part;
               }

               String var30 = var56;
               $composer.endReplaceGroup();
               var56 = var30;
            }

            var31.add(var56);
         }

         List localizedParts = (List)destination$iv$iv;
         String var10 = CollectionsKt.joinToString$default(localizedParts, delimiter, null, null, 0, null, null, 62, null);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         $composer.endReplaceGroup();
         return var10;
      }
   }

   @FunctionKeyMeta(key = -1866382886, startOffset = 28761, endOffset = 30217)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LandscapeShelf(
      HomeShelf shelf,
      Function1<? super ShelfItem, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress,
      Song currentSong,
      boolean isPlaying,
      Composer $composer,
      int $changed,
      int var7
   ) {
      $composer = $composer.startRestartGroup(-1866382886);
      ComposerKt.sourceInformation($composer, "C(LandscapeShelf)N(shelf,onItemClick,onItemLongPress,currentSong,isPlaying)648@28964L1251:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shelf) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemLongPress) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(currentSong) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            onItemLongPress = null;
         }

         if ((var7 & 8) != 0) {
            currentSong = null;
         }

         if ((var7 & 16) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1866382886, $dirty, -1, "com.music.bitchord.ui.screens.LandscapeShelf (HomeScreen.kt:647)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var38 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         Modifier modifier$iv$iv = var38;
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
         int var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LandscapeShelf_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Column-HomeScreenKt$LandscapeShelf$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2133136247, "C649@29015L42,655@29422L787,655@29403L806:HomeScreen.kt#kqus16");
         SectionHeader(shelf.getTitle(), shelf.getSubtitle(), null, $composerx, 0, 4);
         BoxWithConstraintsKt.BoxWithConstraints(
            null,
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(671944358, true, HomeScreenKt::LandscapeShelf$lambda$0$0, $composerx, 54),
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

      ScopeUpdateScope var40 = $composer.endRestartGroup();
      if (var40 != null) {
         var40.updateScope(HomeScreenKt::LandscapeShelf$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1717713992, startOffset = 30395, endOffset = 32596)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LandscapeCard(
      ShelfItem item,
      Function0<Unit> onClick,
      Function0<Unit> onLongPress,
      Modifier modifier,
      boolean isCurrent,
      boolean isPlaying,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(1717713992);
      ComposerKt.sourceInformation(
         $composer, "C(LandscapeCard)N(item,onClick,onLongPress,modifier,isCurrent,isPlaying)692@30655L68,690@30606L1988:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 4) != 0) {
            onLongPress = null;
         }

         if ((var8 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 16) != 0) {
            isCurrent = false;
         }

         if ((var8 & 32) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1717713992, $dirty, -1, "com.music.bitchord.ui.screens.LandscapeCard (HomeScreen.kt:689)");
         }

         Modifier modifier$iv = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               modifier, onClick, onLongPress, false, false, $composer, 14 & $dirty >> 9 | 112 & $dirty | 896 & $dirty, 12
            ),
            onLongPress
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LandscapeCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$LandscapeCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 660844769, "C695@30780L1497,731@32286L29,733@32349L35,734@32420L10,735@32477L11,732@32324L264:HomeScreen.kt#kqus16"
         );
         Modifier var10000 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.5F, false, 2, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var105 = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var105;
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
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$LandscapeCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Box-HomeScreenKt$LandscapeCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1536088089, "C703@31099L237,710@31441L826:HomeScreen.kt#kqus16");
         String modifier$ivx = ModelsKt.artworkAt(item.getThumbnailUrl(), 720);
         ContentScale verticalArrangement$ivx = ContentScale.Companion.getCrop();
         Modifier horizontalAlignment$ivx = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            modifier$ivx, null, horizontalAlignment$ivx, null, null, null, verticalArrangement$ivx, 0.0F, null, 0, false, $composerxx, 1573296, 0, 1976
         );
         if (isCurrent && isPlaying) {
            $composerxx.startReplaceGroup(781740543);
            ComposerKt.sourceInformation($composerxx, "709@31377L51");
            CommonKt.SearchPlayingBars($this$LandscapeCard_u24lambda_u240_u240.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1535797930);
            $composerxx.endReplaceGroup();
         }

         var10000 = $this$LandscapeCard_u24lambda_u240_u240.align(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), Alignment.Companion.getBottomStart()
         );
         Companion var10001 = Brush.Companion;
         Color[] var116 = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()),
            Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null
               )
            )
         };
         Modifier var114 = BackgroundKt.background$default(
            var10000,
            Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
               var10001, CollectionsKt.listOf(var116), 0.0F, 0.0F, 0, 14, null
            ),
            null,
            0.0F,
            6,
            null
         );
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         float var117 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $i$f$getDpx = 14;
         int $i$f$getDpxx = 0;
         float var120 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 26;
         int $i$f$getDpxxx = 0;
         float var123 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $i$f$getDpxxx = 10;
         int $i$f$getDpxxxx = 0;
         float var126 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxx);
         Modifier var115 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var114, var117, var123, var120, var126);
         Composer var124 = $composerxx;
         byte var127 = 0;
         $i$f$getDpxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var124, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivxx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivxx, var124, 14 & var127 >> 3 | 112 & var127 >> 3
         );
         Modifier modifier$iv$ivxx = var115;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var124;
         int $changed$iv$ivxx = 112 & var127 << 3;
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
         int var86/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
         int var89/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & var127 >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$LandscapeCard_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var93/* $VF was: $i$a$-Column-HomeScreenKt$LandscapeCard$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 1794651828, "C723@31995L10,721@31908L345:HomeScreen.kt#kqus16");
         String var94 = item.getTitle();
         TextStyle var95 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var96 = FontWeight.Companion.getSemiBold();
         long var97 = isCurrent ? CommonKt.getPlayingAccent() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var99 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var94, null, var97, 0L, null, var96, null, 0L, null, null, 0L, var99, false, 1, 0, null, var95, $composerxxx, 196608, 3120, 55258
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var124);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         String var107 = localizeCardSubtitle(item.getSubtitle(), $composerx, 0);
         TextStyle var112 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         long var100 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         $changed$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var107, null, var100, 0L, null, null, null, 0L, null, null, 0L, $changed$ivxx, false, 1, 0, null, var112, $composerx, 0, 3120, 55290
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

      ScopeUpdateScope var135 = $composer.endRestartGroup();
      if (var135 != null) {
         var135.updateScope(HomeScreenKt::LandscapeCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1848850012, startOffset = 32822, endOffset = 35022)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MadeForYouCard(
      ShelfItem item,
      Function0<Unit> onClick,
      Function0<Unit> onLongPress,
      Modifier modifier,
      boolean isCurrent,
      boolean isPlaying,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(1848850012);
      ComposerKt.sourceInformation(
         $composer, "C(MadeForYouCard)N(item,onClick,onLongPress,modifier,isCurrent,isPlaying)758@33083L68,756@33034L1986:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 4) != 0) {
            onLongPress = null;
         }

         if ((var8 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 16) != 0) {
            isCurrent = false;
         }

         if ((var8 & 32) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1848850012, $dirty, -1, "com.music.bitchord.ui.screens.MadeForYouCard (HomeScreen.kt:755)");
         }

         Modifier modifier$iv = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               modifier, onClick, onLongPress, false, false, $composer, 14 & $dirty >> 9 | 112 & $dirty | 896 & $dirty, 12
            ),
            onLongPress
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$MadeForYouCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$MadeForYouCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 666647523, "C761@33208L1495,797@34712L29,799@34775L35,800@34846L10,801@34903L11,798@34750L264:HomeScreen.kt#kqus16"
         );
         Modifier var10000 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 0.78F, false, 2, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var105 = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var105;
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
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$MadeForYouCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Box-HomeScreenKt$MadeForYouCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1281681883, "C769@33525L237,776@33867L826:HomeScreen.kt#kqus16");
         String modifier$ivx = ModelsKt.artworkAt(item.getThumbnailUrl(), 720);
         ContentScale verticalArrangement$ivx = ContentScale.Companion.getCrop();
         Modifier horizontalAlignment$ivx = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            modifier$ivx, null, horizontalAlignment$ivx, null, null, null, verticalArrangement$ivx, 0.0F, null, 0, false, $composerxx, 1573296, 0, 1976
         );
         if (isCurrent && isPlaying) {
            $composerxx.startReplaceGroup(-789931637);
            ComposerKt.sourceInformation($composerxx, "775@33803L51");
            CommonKt.SearchPlayingBars($this$MadeForYouCard_u24lambda_u240_u240.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(1281972042);
            $composerxx.endReplaceGroup();
         }

         var10000 = $this$MadeForYouCard_u24lambda_u240_u240.align(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), Alignment.Companion.getBottomStart()
         );
         Companion var10001 = Brush.Companion;
         Color[] var116 = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()),
            Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null
               )
            )
         };
         Modifier var114 = BackgroundKt.background$default(
            var10000,
            Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
               var10001, CollectionsKt.listOf(var116), 0.0F, 0.0F, 0, 14, null
            ),
            null,
            0.0F,
            6,
            null
         );
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         float var117 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $i$f$getDpx = 14;
         int $i$f$getDpxx = 0;
         float var120 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 26;
         int $i$f$getDpxxx = 0;
         float var123 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $i$f$getDpxxx = 10;
         int $i$f$getDpxxxx = 0;
         float var126 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxx);
         Modifier var115 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var114, var117, var123, var120, var126);
         Composer var124 = $composerxx;
         byte var127 = 0;
         $i$f$getDpxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var124, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivxx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivxx, var124, 14 & var127 >> 3 | 112 & var127 >> 3
         );
         Modifier modifier$iv$ivxx = var115;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var124;
         int $changed$iv$ivxx = 112 & var127 << 3;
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
         int var86/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
         int var89/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & var127 >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$MadeForYouCard_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var93/* $VF was: $i$a$-Column-HomeScreenKt$MadeForYouCard$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 1456050556, "C789@34421L10,787@34334L345:HomeScreen.kt#kqus16");
         String var94 = item.getTitle();
         TextStyle var95 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var96 = FontWeight.Companion.getSemiBold();
         long var97 = isCurrent ? CommonKt.getPlayingAccent() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var99 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var94, null, var97, 0L, null, var96, null, 0L, null, null, 0L, var99, false, 1, 0, null, var95, $composerxxx, 196608, 3120, 55258
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var124);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         String var107 = localizeCardSubtitle(item.getSubtitle(), $composerx, 0);
         TextStyle var112 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         long var100 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         $changed$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var107, null, var100, 0L, null, null, null, 0L, null, null, 0L, $changed$ivxx, false, 1, 0, null, var112, $composerx, 0, 3120, 55290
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

      ScopeUpdateScope var135 = $composer.endRestartGroup();
      if (var135 != null) {
         var135.updateScope(HomeScreenKt::MadeForYouCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -686317572, startOffset = 35433, endOffset = 36450)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void Shelf(
      @NotNull HomeShelf shelf,
      @NotNull Function1<? super ShelfItem, Unit> onItemClick,
      @Nullable Function1<? super ShelfItem, Unit> onItemLongPress,
      @Nullable Function2<? super Composer, ? super Integer, Unit> leadingCard,
      @Nullable Song currentSong,
      boolean isPlaying,
      @Nullable Composer $composer,
      int $changed,
      int var8
   ) {
      Intrinsics.checkNotNullParameter(shelf, "shelf");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      $composer = $composer.startRestartGroup(-686317572);
      ComposerKt.sourceInformation(
         $composer, "C(Shelf)N(shelf,onItemClick,onItemLongPress,leadingCard,currentSong,isPlaying)825@35678L770:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shelf) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemLongPress) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(leadingCard) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(currentSong) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 4) != 0) {
            onItemLongPress = null;
         }

         if ((var8 & 8) != 0) {
            leadingCard = null;
         }

         if ((var8 & 16) != 0) {
            currentSong = null;
         }

         if ((var8 & 32) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-686317572, $dirty, -1, "com.music.bitchord.ui.screens.Shelf (HomeScreen.kt:824)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var52 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         Modifier modifier$iv$iv = var52;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$Shelf_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$Shelf$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 736148500, "C826@35729L42,830@35935L507,827@35780L662:HomeScreen.kt#kqus16");
         SectionHeader(shelf.getTitle(), shelf.getSubtitle(), null, $composerx, 0, 4);
         PaddingValues var56 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10001 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Object var10002 = null;
         Object var10003 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 1409226433, "CC(remember):HomeScreen.kt#9igjgp");
         Composer var55 = $composerx;
         boolean invalid$iv = ($dirty & 7168) == 2048
            | $composer.changedInstance(shelf)
            | ($dirty & 112) == 32
            | ($dirty & 896) == 256
            | $composer.changedInstance(currentSong)
            | ($dirty & 458752) == 131072;
         int $i$f$cache = 0;
         Object it$iv = var55.rememberedValue();
         int var43/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var44 = null;
            Object var45 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var46 = var10001;
            PaddingValues var47 = var56;
            int var48/* $VF was: $i$a$-cache-HomeScreenKt$Shelf$1$1 */ = 0;
            Function1 var49 = HomeScreenKt::Shelf$lambda$0$0$0;
            var56 = var47;
            var10001 = var46;
            var10002 = var45;
            var10003 = var44;
            Object value$iv = var49;
            var55.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function1 var54 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ShelfRowKt.ShelfRow(var56, var10001, (Modifier)var10002, (LazyListState)var10003, var54, $composerx, 54, 12);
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

      ScopeUpdateScope var57 = $composer.endRestartGroup();
      if (var57 != null) {
         var57.updateScope(HomeScreenKt::Shelf$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1786732374, startOffset = 36686, endOffset = 38612)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void NewShelfCard(
      @NotNull ImageVector icon,
      @NotNull String label,
      @NotNull String subtitle,
      @NotNull Function0<Unit> onClick,
      @Nullable Modifier modifier,
      @Nullable DrawableResource logo,
      @Nullable Composer $composer,
      int $changed,
      int var8
   ) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(subtitle, "subtitle");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1786732374);
      ComposerKt.sourceInformation($composer, "C(NewShelfCard)N(icon,label,subtitle,onClick,modifier,logo)860@36988L1622:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(subtitle) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(logo) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 16) != 0) {
            modifier = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, CommonKt.getSHELF_CARD_WIDTH());
         }

         if ((var8 & 32) != 0) {
            logo = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1786732374, $dirty, -1, "com.music.bitchord.ui.screens.NewShelfCard (HomeScreen.kt:859)");
         }

         Modifier modifier$iv = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            modifier, false, null, null, null, onClick, 15, null
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$NewShelfCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-HomeScreenKt$NewShelfCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            590428517,
            "C868@37263L11,863@37070L1009,889@38088L30,892@38193L10,893@38251L11,890@38127L231,899@38436L10,900@38493L11,897@38367L237:HomeScreen.kt#kqus16"
         );
         Modifier var10000 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Modifier var78 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getSurfaceVariant_0d7_KjU/* $VF was: getSurfaceVariant-0d7_KjU */(),
            null,
            2,
            null
         );
         Alignment var82 = Alignment.Companion.getCenter();
         Composer $composer$ivxx = $composerx;
         byte $changed$ivxx = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var82, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var78;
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
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$NewShelfCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Box-HomeScreenKt$NewShelfCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -406307607, "C:HomeScreen.kt#kqus16");
         if (logo != null) {
            $composerxx.startReplaceGroup(-406139371);
            ComposerKt.sourceInformation($composerxx, "875@37585L21,877@37696L11,874@37549L243");
            Painter var66 = ImageResourcesKt.painterResource(logo, $composerxx, 14 & $dirty >> 15);
            long var67 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 44;
            int $i$f$getDpx = 0;
            Modifier $this$dp$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var66, null, $this$dp$ivxx, var67, $composerxx, 432, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-405861177);
            ComposerKt.sourceInformation($composerxx, "884@37964L11,881@37830L225");
            long var72 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 34;
            int $i$f$getDpx = 0;
            Modifier var74 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var74, var72, $composerxx, 432 | 14 & $dirty, 0);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         TextStyle var80 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         long var75 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int var84 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            label, null, var75, 0L, null, null, null, 0L, null, null, 0L, var84, false, 1, 0, null, var80, $composerx, 14 & $dirty >> 3, 3120, 55290
         );
         TextStyle var81 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         var75 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         int var85 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            subtitle, null, var75, 0L, null, null, null, 0L, null, null, 0L, var85, false, 1, 0, null, var81, $composerx, 14 & $dirty >> 6, 3120, 55290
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

      ScopeUpdateScope var92 = $composer.endRestartGroup();
      if (var92 != null) {
         var92.updateScope(HomeScreenKt::NewShelfCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1438455735, startOffset = 38823, endOffset = 39491)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ServiceCard(List<Color> colors, String trackKey, ImageVector icon, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1438455735);
      ComposerKt.sourceInformation($composer, "C(ServiceCard)N(colors,trackKey,icon)914@38917L32,915@38954L535:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(colors) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(trackKey) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(icon) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1438455735, $dirty, -1, "com.music.bitchord.ui.screens.ServiceCard (HomeScreen.kt:913)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -623504937, "CC(remember):HomeScreen.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-HomeScreenKt$ServiceCard$palette$1 */ = 0;
            Object value$iv = new MeshPalette(colors, false, null, null, 14, null);
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MeshPalette modifier$iv = (MeshPalette)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MeshPalette palette = modifier$iv;
         Modifier var53 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Modifier var44 = ClipKt.clip(
            var53,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         Alignment var46 = Alignment.Companion.getCenter();
         Composer var48 = $composer;
         it$iv = 48;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var48, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var46, invalid$iv);
         Modifier var52 = var44;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var48;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var52);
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
         BoxScope $this$ServiceCard_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Box-HomeScreenKt$ServiceCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 313936666, "C922@39151L160,928@39320L163:HomeScreen.kt#kqus16");
         int $this$dp$ivx = 24;
         int $i$f$getDpx = 0;
         MeshGradientKt.MeshGradientBackground_0vH8DBg/* $VF was: MeshGradientBackground-0vH8DBg */(
            palette,
            null,
            trackKey,
            0,
            true,
            false,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            false,
            $composerx,
            1597446 | 896 & $dirty << 3,
            170
         );
         long var37 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         var53 = Modifier.Companion;
         int $this$dp$ivxx = 40;
         int $i$f$getDpxx = 0;
         Modifier var41 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var53, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var41, var37, $composerx, 3504 | 14 & $dirty >> 6, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var55 = $composer.endRestartGroup();
      if (var55 != null) {
         var55.updateScope(HomeScreenKt::ServiceCard$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 684008597, startOffset = 39555, endOffset = 44822)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ShelfCard(
      @NotNull ShelfItem item,
      @NotNull Function0<Unit> onClick,
      @Nullable Function0<Unit> onLongPress,
      @Nullable Modifier modifier,
      boolean isPinned,
      boolean isCurrent,
      boolean isPlaying,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(684008597);
      ComposerKt.sourceInformation(
         $composer, "C(ShelfCard)N(item,onClick,onLongPress,modifier,isPinned,isCurrent,isPlaying)949@39962L4858:HomeScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var9 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if ((var9 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var9 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isPinned) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 4) != 0) {
            onLongPress = null;
         }

         if ((var9 & 8) != 0) {
            modifier = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, CommonKt.getSHELF_CARD_WIDTH());
         }

         if ((var9 & 16) != 0) {
            isPinned = false;
         }

         if ((var9 & 32) != 0) {
            isCurrent = false;
         }

         if ((var9 & 64) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(684008597, $dirty, -1, "com.music.bitchord.ui.screens.ShelfCard (HomeScreen.kt:948)");
         }

         Modifier modifier$iv = modifier;
         Composer $composer$iv = $composer;
         int $changed$iv = 14 & $dirty >> 9;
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
         ColumnScope $this$ShelfCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Column-HomeScreenKt$ShelfCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1148913158, "C955@40235L68,952@40132L2938,1022@43079L30,1026@43234L39,1023@43118L1696:HomeScreen.kt#kqus16"
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Modifier var114 = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               onClick,
               onLongPress,
               false,
               false,
               $composerx,
               112 & $dirty | 896 & $dirty,
               12
            ),
            onLongPress
         );
         Composer $composer$ivxx = $composerx;
         byte $changed$ivxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var114;
         Object value$iv = measurePolicy$ivx;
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

         Composer $composer$ivxxx;
         Composer $composerxx;
         label247: {
            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
            int var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            $composer$ivxxx = $composer$iv$iv$ivx;
            int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            $composerxx = $composer$ivxxx;
            BoxScope $this$ShelfCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
            int var66/* $VF was: $i$a$-Box-HomeScreenKt$ShelfCard$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -519972214, "C:HomeScreen.kt#kqus16");
            String displaySubtitle = item.getBrowseId();
            if (displaySubtitle != null) {
               switch (displaySubtitle.hashCode()) {
                  case -1205991150:
                     if (displaySubtitle.equals("local:all")) {
                        $composerxx.startReplaceGroup(-1817858891);
                        ComposerKt.sourceInformation($composerxx, "982@41379L188");
                        Color[] var197 = new Color[]{
                           Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4279455326L)), Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4285641344L))
                        };
                        ServiceCard(CollectionsKt.listOf(var197), "local:all", LibraryMusicKt.getLibraryMusic(Rounded.INSTANCE), $composerxx, 54);
                        $composerxx.endReplaceGroup();
                        break label247;
                     }
                     break;
                  case -1205973831:
                     if (displaySubtitle.equals("local:smb")) {
                        $composerxx.startReplaceGroup(-1817838224);
                        ComposerKt.sourceInformation($composerxx, "997@42025L183");
                        Color[] var192 = new Color[]{
                           Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4279181351L)), Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4281095012L))
                        };
                        ServiceCard(CollectionsKt.listOf(var192), "local:smb", StorageKt.getStorage(Rounded.INSTANCE), $composerxx, 54);
                        $composerxx.endReplaceGroup();
                        break label247;
                     }
                     break;
                  case 342259380:
                     if (displaySubtitle.equals("local:webdav")) {
                        $composerxx.startReplaceGroup(-1817845038);
                        ComposerKt.sourceInformation($composerxx, "992@41812L185");
                        Color[] var191 = new Color[]{
                           Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4281998449L)), Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4292308343L))
                        };
                        ServiceCard(CollectionsKt.listOf(var191), "local:webdav", FolderKt.getFolder(Rounded.INSTANCE), $composerxx, 54);
                        $composerxx.endReplaceGroup();
                        break label247;
                     }
                     break;
                  case 685188787:
                     if (displaySubtitle.equals("local:cache")) {
                        $composerxx.startReplaceGroup(-1817851919);
                        ComposerKt.sourceInformation($composerxx, "987@41597L184");
                        Color[] var190 = new Color[]{
                           Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4282525530L)), Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4285746029L))
                        };
                        ServiceCard(CollectionsKt.listOf(var190), "local:cache", CachedKt.getCached(Rounded.INSTANCE), $composerxx, 54);
                        $composerxx.endReplaceGroup();
                        break label247;
                     }
                     break;
                  case 1981005724:
                     if (displaySubtitle.equals("local:downloads")) {
                        $composerxx.startReplaceGroup(-519971378);
                        ComposerKt.sourceInformation($composerxx, "960@40460L70,961@40547L790");
                        ComposerKt.sourceInformationMarkerStart($composerxx, -1817888417, "CC(remember):HomeScreen.kt#9igjgp");
                        Composer verticalAlignment$iv = $composerxx;
                        boolean invalid$iv = false;
                        int $i$f$cache = 0;
                        Object it$iv = verticalAlignment$iv.rememberedValue();
                        int var72/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
                        Object var250;
                        if (it$iv == Composer.Companion.getEmpty()) {
                           int var73/* $VF was: $i$a$-cache-HomeScreenKt$ShelfCard$1$1$palette$1 */ = 0;
                           Color[] modifier$iv$ivxx = new Color[]{
                              Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4280171634L)),
                              Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4280963736L))
                           };
                           Object value$ivx = new MeshPalette(CollectionsKt.listOf(modifier$iv$ivxx), false, null, null, 14, null);
                           verticalAlignment$iv.updateRememberedValue(value$ivx);
                           var250 = value$ivx;
                        } else {
                           var250 = it$iv;
                        }

                        MeshPalette measurePolicy$iv$ivx = (MeshPalette)var250;
                        ComposerKt.sourceInformationMarkerEnd($composerxx);
                        MeshPalette palette = measurePolicy$iv$ivx;
                        Modifier var251 = AspectRatioKt.aspectRatio$default(
                           SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null
                        );
                        int $this$dp$ivx = 12;
                        int $i$f$getDpx = 0;
                        Modifier var184 = ClipKt.clip(
                           var251,
                           RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                              Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                           )
                        );
                        Alignment var159 = Alignment.Companion.getCenter();
                        Composer var165 = $composerxx;
                        it$iv = 48;
                        var72/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
                        ComposerKt.sourceInformationMarkerStart(
                           var165, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
                        );
                        invalid$iv = false;
                        MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var159, invalid$iv);
                        Modifier var180 = var184;
                        MeasurePolicy $changed$iv$ivxx = measurePolicy$ivxx;
                        Composer $i$f$Layoutxx = var165;
                        int compositeKeyHash$iv$ivxx = 112 & it$iv << 3;
                        int $i$f$Layoutxxx = 0;
                        ComposerKt.sourceInformationMarkerStart(
                           $i$f$Layoutxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
                        );
                        int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($i$f$Layoutxx, 0));
                        CompositionLocalMap localMap$iv$ivxx = $i$f$Layoutxx.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($i$f$Layoutxx, var180);
                        Function0 $changed$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                        Composer $i$f$ReusableComposeNodexx = $i$f$Layoutxx;
                        int $this$Layout_u24lambda_u240$iv$ivxx = 6 | 896 & compositeKeyHash$iv$ivxx << 6;
                        int $i$f$ReusableComposeNodexxx = 0;
                        ComposerKt.sourceInformationMarkerStart(
                           $i$f$ReusableComposeNodexx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
                        );
                        if (!($i$f$ReusableComposeNodexx.getApplier() instanceof Applier)) {
                           ComposablesKt.invalidApplier();
                        }

                        $i$f$ReusableComposeNodexx.startReusableNode();
                        if ($i$f$ReusableComposeNodexx.getInserting()) {
                           $i$f$ReusableComposeNodexx.createNode($changed$iv$iv$ivxx);
                        } else {
                           $i$f$ReusableComposeNodexx.useNode();
                        }

                        Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($i$f$ReusableComposeNodexx);
                        int var89/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
                        Updater.set_impl/* $VF was: set-impl */(
                           $this$Layout_u24lambda_u240$iv$ivxxx, $changed$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy()
                        );
                        Updater.set_impl/* $VF was: set-impl */(
                           $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
                        );
                        Updater.init_impl/* $VF was: init-impl */(
                           $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
                        );
                        Updater.reconcile_impl/* $VF was: reconcile-impl */(
                           $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
                        );
                        Updater.set_impl/* $VF was: set-impl */(
                           $this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier()
                        );
                        int var90 = 14 & $this$Layout_u24lambda_u240$iv$ivxx >> 6;
                        Composer $composer$ivxxxx = $i$f$ReusableComposeNodexx;
                        int var92/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
                        ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int $this$ShelfCard_u24lambda_u240_u242_u240 = 6 | 112 & it$iv >> 6;
                        Composer var94 = $composer$ivxxxx;
                        BoxScope $this$ShelfCard_u24lambda_u240_u240_u241 = BoxScopeInstance.INSTANCE;
                        int var96/* $VF was: $i$a$-Box-HomeScreenKt$ShelfCard$1$1$1 */ = 0;
                        ComposerKt.sourceInformationMarkerStart(var94, -734121091, "C968@40828L229,974@41078L241:HomeScreen.kt#kqus16");
                        int $this$dp$ivxx = 24;
                        int $i$f$getDpxx = 0;
                        MeshGradientKt.MeshGradientBackground_0vH8DBg/* $VF was: MeshGradientBackground-0vH8DBg */(
                           palette,
                           null,
                           "local:downloads",
                           0,
                           true,
                           false,
                           Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx),
                           false,
                           var94,
                           1597830,
                           170
                        );
                        ImageVector var243 = BitChordIcons.INSTANCE.getDownload();
                        long var99 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
                        var251 = Modifier.Companion;
                        int $this$dp$ivxxx = 40;
                        int $i$f$getDpxxx = 0;
                        Modifier var103 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(
                           var251, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
                        );
                        IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var243, null, var103, var99, var94, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd(var94);
                        ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
                        $i$f$ReusableComposeNodexx.endNode();
                        ComposerKt.sourceInformationMarkerEnd($i$f$ReusableComposeNodexx);
                        ComposerKt.sourceInformationMarkerEnd($i$f$Layoutxx);
                        ComposerKt.sourceInformationMarkerEnd(var165);
                        $composerxx.endReplaceGroup();
                        break label247;
                     }
               }
            }

            $composerxx.startReplaceGroup(-518188072);
            ComposerKt.sourceInformation($composerxx, "1003@42247L785");
            var10000 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
            int $this$dp$ivx = 12;
            int $i$f$getDpx = 0;
            var10000 = ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            );
            $this$dp$ivx = 12;
            $i$f$getDpx = 0;
            var10000 = SongTextKt.thumbnailBorder(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            );
            $this$dp$ivx = 12;
            $i$f$getDpx = 0;
            Modifier var196 = SongTextKt.thumbnailPlaceholder(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            );
            Composer var163 = $composerxx;
            byte var166 = 0;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var163, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
            Modifier var178 = var196;
            MeasurePolicy var181 = measurePolicy$ivxx;
            Composer var199 = var163;
            int var201 = 112 & var166 << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var199, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var199, 0));
            CompositionLocalMap localMap$iv$ivxx = var199.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var199, var178);
            Function0 var211 = ComposeUiNode.Companion.getConstructor();
            Composer var213 = var199;
            int var215 = 6 | 896 & var201 << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var213, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var213.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var213.startReusableNode();
            if (var213.getInserting()) {
               var213.createNode(var211);
            } else {
               var213.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var213);
            int var221/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var181, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            int var223 = 14 & var215 >> 6;
            Composer $composer$ivxxxx = var213;
            int var227/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var229 = 6 | 112 & var166 >> 6;
            Composer var231 = $composer$ivxxxx;
            BoxScope $this$ShelfCard_u24lambda_u240_u240_u242 = BoxScopeInstance.INSTANCE;
            int var235/* $VF was: $i$a$-Box-HomeScreenKt$ShelfCard$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var231, 408366975, "C1011@42612L302:HomeScreen.kt#kqus16");
            String var239 = ModelsKt.artworkAt(item.getThumbnailUrl(), 480);
            ContentScale var244 = ContentScale.Companion.getCrop();
            Modifier var245 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
               var239, null, var245, null, null, null, var244, 0.0F, null, 0, false, var231, 1573296, 0, 1976
            );
            if (isCurrent && isPlaying) {
               var231.startReplaceGroup(-125363323);
               ComposerKt.sourceInformation(var231, "1017@42963L51");
               CommonKt.SearchPlayingBars($this$ShelfCard_u24lambda_u240_u240_u242.align(Modifier.Companion, Alignment.Companion.getCenter()), var231, 0, 0);
               var231.endReplaceGroup();
            } else {
               var231.startReplaceGroup(408753296);
               var231.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd(var231);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            var213.endNode();
            ComposerKt.sourceInformationMarkerEnd(var213);
            ComposerKt.sourceInformationMarkerEnd(var199);
            ComposerKt.sourceInformationMarkerEnd(var163);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         androidx.compose.ui.Modifier.Companion var116 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composerx, -175514426, "CC(remember):HomeScreen.kt#9igjgp");
         $composer$ivxx = $composerx;
         boolean invalid$iv = (boolean)0;
         $i$f$Box = 0;
         measurePolicy$ivx = (MeasurePolicy)$composer$ivxx.rememberedValue();
         int var132/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var257;
         if (measurePolicy$ivx == Composer.Companion.getEmpty()) {
            int var134/* $VF was: $i$a$-cache-HomeScreenKt$ShelfCard$1$2 */ = 0;
            value$iv = InteractionSourceKt.MutableInteractionSource();
            $composer$ivxx.updateRememberedValue(value$iv);
            var257 = value$iv;
         } else {
            var257 = measurePolicy$ivx;
         }

         MutableInteractionSource var128 = (MutableInteractionSource)var257;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         MutableInteractionSource var120 = var128;
         Modifier var117 = ContextClick_jvmKt.contextClick(
            ClickableKt.combinedClickable_auXiCPI$default/* $VF was: combinedClickable-auXiCPI$default */(
               var116, var120, null, false, null, null, null, onLongPress, null, false, onClick, 444, null
            ),
            onLongPress
         );
         $composer$ivxx = $composerx;
         invalid$iv = (boolean)0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxx, 14 & invalid$iv >> 3 | 112 & invalid$iv >> 3
         );
         modifier$iv$ivx = var117;
         value$iv = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & invalid$iv << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivx = $composer$iv$ivx;
         $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         $i$f$ReusableComposeNodex = 0;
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
         int var148/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int var149 = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         int var151/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int var152 = 6 | 112 & invalid$iv >> 6;
         $composerxx = $composer$ivxxx;
         ColumnScope $this$ShelfCard_u24lambda_u240_u242 = ColumnScopeInstance.INSTANCE;
         int var155/* $VF was: $i$a$-Column-HomeScreenKt$ShelfCard$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -24426220, "C1033@43486L967,1055@44488L35,1058@44620L10,1059@44681L11,1056@44536L268:HomeScreen.kt#kqus16"
         );
         Modifier var156 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.ui.Alignment.Vertical var161 = Alignment.Companion.getCenterVertically();
         Composer var164 = $composerxx;
         int var167 = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var164, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var161, var164, 14 & var167 >> 3 | 112 & var167 >> 3);
         Modifier var182 = var156;
         MeasurePolicy var189 = measurePolicy$ivxx;
         Composer var198 = var164;
         int var200 = 112 & var167 << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(var198, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var198, 0));
         CompositionLocalMap localMap$iv$ivxx = var198.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var198, var182);
         Function0 var210 = ComposeUiNode.Companion.getConstructor();
         Composer var212 = var198;
         int var214 = 6 | 896 & var200 << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(var212, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var212.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var212.startReusableNode();
         if (var212.getInserting()) {
            var212.createNode(var210);
         } else {
            var212.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var212);
         int var220/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var189, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int var222 = 14 & var214 >> 6;
         Composer $composer$ivxxxx = var212;
         int var226/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var228 = 6 | 112 & var167 >> 6;
         Composer var230 = $composer$ivxxxx;
         RowScope $this$ShelfCard_u24lambda_u240_u242_u240 = RowScopeInstance.INSTANCE;
         int var234/* $VF was: $i$a$-Row-HomeScreenKt$ShelfCard$1$3$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var230, -1912539586, "C1048@44142L10,1046@44055L384:HomeScreen.kt#kqus16");
         if (isPinned) {
            var230.startReplaceGroup(-1912538564);
            ComposerKt.sourceInformation(var230, "1040@43783L33,1041@43863L11,1038@43675L296,1044@43992L28");
            ImageVector var236 = BitChordIcons.INSTANCE.getPin();
            String var240 = StringResourcesKt.stringResource(String0_commonMainKt.getPinned(Res.string.INSTANCE), var230, 0);
            long var104 = MaterialTheme.INSTANCE
               .getColorScheme(var230, MaterialTheme.$stable)
               .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
            Modifier var258 = Modifier.Companion;
            int $this$dp$ivx = 14;
            int $i$f$getDpx = 0;
            Modifier var246 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var258, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var236, var240, var246, var104, var230, 384, 0);
            var258 = Modifier.Companion;
            int $this$dp$ivxx = 4;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var258, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), var230, 6
            );
            var230.endReplaceGroup();
         } else {
            var230.startReplaceGroup(-1912168579);
            var230.endReplaceGroup();
         }

         String var238 = item.getTitle();
         TextStyle var242 = MaterialTheme.INSTANCE.getTypography(var230, MaterialTheme.$stable).getTitleMedium();
         long var260;
         if (isCurrent) {
            var230.startReplaceGroup(-1724245358);
            var230.endReplaceGroup();
            var260 = CommonKt.getPlayingAccent();
         } else {
            var230.startReplaceGroup(-1724243919);
            ComposerKt.sourceInformation(var230, "1049@44242L11");
            long var108 = MaterialTheme.INSTANCE.getColorScheme(var230, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            var230.endReplaceGroup();
            var260 = var108;
         }

         long var248 = var260;
         int var247 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var249 = $this$ShelfCard_u24lambda_u240_u242_u240.weight(Modifier.Companion, 1.0F, false);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var238, var249, var248, 0L, null, null, null, 0L, null, null, 0L, var247, false, 1, 0, null, var242, var230, 0, 3120, 55288
         );
         ComposerKt.sourceInformationMarkerEnd(var230);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         var212.endNode();
         ComposerKt.sourceInformationMarkerEnd(var212);
         ComposerKt.sourceInformationMarkerEnd(var198);
         ComposerKt.sourceInformationMarkerEnd(var164);
         String displaySubtitle = localizeCardSubtitle(item.getSubtitle(), $composerxx, 0);
         TextStyle var175 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var110 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         var167 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            displaySubtitle, null, var110, 0L, null, null, null, 0L, null, null, 0L, var167, false, 1, 0, null, var175, $composerxx, 0, 3120, 55290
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

      ScopeUpdateScope var113 = $composer.endRestartGroup();
      if (var113 != null) {
         var113.updateScope(HomeScreenKt::ShelfCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 935486029, startOffset = 7656, endOffset = 7676)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit HomeScreen$lambda$0$0$0$0(String $title, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C171@7658L16:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               935486029, $changed, -1, "com.music.bitchord.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:171)"
            );
         }

         HomeTitle($title, null, $composer, 0, 2);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1381622524, startOffset = 7761, endOffset = 7878)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit HomeScreen$lambda$0$0$0$1(Function0 $onSignIn, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C175@7783L77:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1381622524, $changed, -1, "com.music.bitchord.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:175)"
            );
         }

         Modifier var10001 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         CommonKt.SignInBanner(
            $onSignIn,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10001, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
            ),
            $composer,
            48,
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

   @FunctionKeyMeta(key = -464897325, startOffset = 8267, endOffset = 8402)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit HomeScreen$lambda$0$0$0$2(UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C186@8331L32,186@8289L95:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -464897325, $changed, -1, "com.music.bitchord.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:186)"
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

   private static final Unit HomeScreen$lambda$0$0$0(
      String $title,
      boolean $signedIn,
      Function0 $onSignIn,
      UiState $state,
      boolean $recentlyPlayedLoading,
      Function2 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      boolean $loadingMore,
      Function0 $onRetry,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if ($title != null) {
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(935486029, true, HomeScreenKt::HomeScreen$lambda$0$0$0$0), 3, null
         );
      }

      if (!$signedIn && $onSignIn != null) {
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1381622524, true, HomeScreenKt::HomeScreen$lambda$0$0$0$1), 3, null
         );
      }

      UiState var12 = $state;
      if (var12 instanceof Loading) {
         SkeletonsKt.homeFeedSkeleton($this$LazyColumn);
      } else if (var12 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-464897325, true, HomeScreenKt::HomeScreen$lambda$0$0$0$2), 3, null
         );
      } else {
         if (!(var12 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         if ($recentlyPlayedLoading) {
            SkeletonsKt.recentlyPlayedSkeleton($this$LazyColumn);
         }

         itemsIndexedShelves($this$LazyColumn, (List<HomeShelf>)((Success)$state).getData(), $onItemClick, $onItemLongPress, $currentSong, $isPlaying);
         if ($loadingMore) {
            SkeletonsKt.feedMoreSkeleton($this$LazyColumn);
         }
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -593597155, startOffset = 7011, endOffset = 9015)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit HomeScreen$lambda$0(
      String $title,
      PaddingValues $contentPadding,
      LazyListState $listState,
      boolean $signedIn,
      Function0 $onSignIn,
      UiState $state,
      Function0 $onRetry,
      boolean $recentlyPlayedLoading,
      Function2 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      boolean $loadingMore,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C169@7600L1409,156@7021L1988:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-593597155, $changed, -1, "com.music.bitchord.ui.screens.HomeScreen.<anonymous> (HomeScreen.kt:156)");
         }

         Modifier var15 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         PaddingValues var10000;
         if ($title != null) {
            float $this$dp$iv = $contentPadding.calculateTopPadding_D9Ej5fM/* $VF was: calculateTopPadding-D9Ej5fM */();
            float var18/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = HOME_TITLE_LIFT;
            int var19/* $VF was: $i$f$minus-5rwHm24 */ = 0;
            Dp var10001 = Dp.box_impl/* $VF was: box-impl */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv - var18/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */)
            );
            int $this$dp$ivx = 0;
            int $i$f$getDp = 0;
            var10000 = PaddingKt.PaddingValues_a9UjIt4$default/* $VF was: PaddingValues-a9UjIt4$default */(
               0.0F,
               RangesKt.coerceAtLeast(var10001, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)))
                  .unbox_impl/* $VF was: unbox-impl */(),
               0.0F,
               $contentPadding.calculateBottomPadding_D9Ej5fM/* $VF was: calculateBottomPadding-D9Ej5fM */(),
               5,
               null
            );
         } else {
            var10000 = $contentPadding;
         }

         PaddingValues var16 = var10000;
         Modifier var40 = var15;
         LazyListState var41 = $listState;
         PaddingValues var10002 = var16;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 783804670, "CC(remember):HomeScreen.kt#9igjgp");
         Composer var38 = $composer;
         boolean invalid$iv = $composer.changed($title)
            | $composer.changed($signedIn)
            | $composer.changed($onSignIn)
            | $composer.changedInstance($state)
            | $composer.changed($onRetry)
            | $composer.changed($recentlyPlayedLoading)
            | $composer.changed($onItemClick)
            | $composer.changed($onItemLongPress)
            | $composer.changedInstance($currentSong)
            | $composer.changed($isPlaying)
            | $composer.changed($loadingMore);
         int $i$f$cache = 0;
         Object it$iv = var38.rememberedValue();
         int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var33 = null;
            boolean var32 = false;
            Object var31 = null;
            Object var30 = null;
            Object var29 = null;
            boolean var28 = false;
            PaddingValues var27 = var16;
            LazyListState var26 = $listState;
            Modifier var25 = var15;
            int var23/* $VF was: $i$a$-cache-HomeScreenKt$HomeScreen$1$1 */ = 0;
            Function1 var34 = HomeScreenKt::HomeScreen$lambda$0$0$0;
            var40 = var25;
            var41 = var26;
            var10002 = var27;
            var10003 = var28;
            var10004 = var29;
            var10005 = var30;
            var10006 = var31;
            var10007 = var32;
            var10008 = var33;
            Object value$iv = var34;
            var38.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var36 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var40,
            var41,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var36,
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

   private static final Function0<Unit> HomeScreen$lambda$1(State<? extends Function0<Unit>> $loadMore$delegate) {
      State $this$getValue$iv = $loadMore$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private static final Unit HomeScreen$lambda$3(
      UiState $state,
      LazyListState $listState,
      Function2 $onItemClick,
      Function0 $onRetry,
      boolean $refreshing,
      Function0 $onRefresh,
      PullToRefreshState $pullState,
      Modifier $modifier,
      PaddingValues $contentPadding,
      String $title,
      boolean $signedIn,
      Function0 $onSignIn,
      Function1 $onItemLongPress,
      Function0 $onLoadMore,
      boolean $loadingMore,
      boolean $recentlyPlayedLoading,
      Song $currentSong,
      boolean $isPlaying,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      HomeScreen(
         $state,
         $listState,
         $onItemClick,
         $onRetry,
         $refreshing,
         $onRefresh,
         $pullState,
         $modifier,
         $contentPadding,
         $title,
         $signedIn,
         $onSignIn,
         $onItemLongPress,
         $onLoadMore,
         $loadingMore,
         $recentlyPlayedLoading,
         $currentSong,
         $isPlaying,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit itemsIndexedShelves$lambda$0$0(Function2 $onItemClick, String $title, ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      $onItemClick.invoke(item, $title);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1318264253, startOffset = 10968, endOffset = 11360)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit itemsIndexedShelves$lambda$0$1(
      HomeShelf $shelf,
      Function1 $openItem,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C244@10986L360:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1318264253, $changed, -1, "com.music.bitchord.ui.screens.itemsIndexedShelves.<anonymous>.<anonymous> (HomeScreen.kt:244)"
            );
         }

         PortraitShelf("Recently Played", $shelf.getSubtitle(), $shelf.getItems(), $openItem, $onItemLongPress, $currentSong, $isPlaying, $composer, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1644106202, startOffset = 11431, endOffset = 11720)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit itemsIndexedShelves$lambda$0$2(
      HomeShelf $shelf,
      Function1 $openItem,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C255@11449L257:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1644106202, $changed, -1, "com.music.bitchord.ui.screens.itemsIndexedShelves.<anonymous>.<anonymous> (HomeScreen.kt:255)"
            );
         }

         LandscapeShelf($shelf, $openItem, $onItemLongPress, $currentSong, $isPlaying, $composer, 0, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1906536902, startOffset = 11759, endOffset = 12133)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit itemsIndexedShelves$lambda$0$3(
      String $title,
      HomeShelf $shelf,
      Function1 $openItem,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C264@11777L342:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1906536902, $changed, -1, "com.music.bitchord.ui.screens.itemsIndexedShelves.<anonymous>.<anonymous> (HomeScreen.kt:264)"
            );
         }

         SquareShelf($title, $shelf.getSubtitle(), $shelf.getItems(), $openItem, $onItemLongPress, $currentSong, $isPlaying, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit SquareShelf$lambda$0$0$0(
      List $items, Function1 $onItemClick, Function1 $onItemLongPress, Song $currentSong, boolean $isPlaying, LazyListScope $this$ShelfRow
   ) {
      Intrinsics.checkNotNullParameter($this$ShelfRow, "$this$ShelfRow");
      LazyListScope $this$items_u24default$iv = $this$ShelfRow;
      List items$iv = $items;
      Function1 key$iv = null;
      Function1 contentType$iv = HomeScreenKt$SquareShelf$lambda$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new HomeScreenKt$SquareShelf$lambda$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new HomeScreenKt$SquareShelf$lambda$0$0$0$$inlined$items$default$4(items$iv, $onItemClick, $onItemLongPress, $currentSong, $isPlaying)
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit SquareShelf$lambda$1(
      String $title,
      String $subtitle,
      List $items,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      SquareShelf(
         $title, $subtitle, $items, $onItemClick, $onItemLongPress, $currentSong, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit PortraitShelf$lambda$0$0$0$0(
      List $items, Function1 $onItemClick, Function1 $onItemLongPress, float $cardWidth, Song $currentSong, boolean $isPlaying, LazyListScope $this$ShelfRow
   ) {
      Intrinsics.checkNotNullParameter($this$ShelfRow, "$this$ShelfRow");
      LazyListScope $this$items_u24default$iv = $this$ShelfRow;
      List items$iv = $items;
      Function1 key$iv = null;
      Function1 contentType$iv = HomeScreenKt$PortraitShelf$lambda$0$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new HomeScreenKt$PortraitShelf$lambda$0$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new HomeScreenKt$PortraitShelf$lambda$0$0$0$0$$inlined$items$default$4(
               items$iv, $onItemClick, $onItemLongPress, $cardWidth, $currentSong, $isPlaying
            )
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -571791007, startOffset = 13616, endOffset = 14399)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PortraitShelf$lambda$0$0(
      List $items,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C328@13855L534,325@13688L701:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-571791007, $dirty, -1, "com.music.bitchord.ui.screens.PortraitShelf.<anonymous>.<anonymous> (HomeScreen.kt:324)");
         }

         float cardWidth = CommonKt.madeForYouCardWidth_0680j_4/* $VF was: madeForYouCardWidth-0680j_4 */(
            $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         PaddingValues var10000 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10001 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Object var10002 = null;
         Object var10003 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 264664343, "CC(remember):HomeScreen.kt#9igjgp");
         Composer var24 = $composer;
         boolean invalid$iv = $composer.changedInstance($items)
            | $composer.changed($onItemClick)
            | $composer.changed($onItemLongPress)
            | $composer.changed(cardWidth)
            | $composer.changedInstance($currentSong)
            | $composer.changed($isPlaying);
         int $i$f$cache = 0;
         Object it$iv = var24.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var21 = null;
            Object var20 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var19 = var10001;
            PaddingValues var18 = var10000;
            int var16/* $VF was: $i$a$-cache-HomeScreenKt$PortraitShelf$1$1$1 */ = 0;
            Function1 var22 = HomeScreenKt::PortraitShelf$lambda$0$0$0$0;
            var10000 = var18;
            var10001 = var19;
            var10002 = var20;
            var10003 = var21;
            Object value$iv = var22;
            var24.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function1 var23 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         ShelfRowKt.ShelfRow(var10000, var10001, (Modifier)var10002, (LazyListState)var10003, var23, $composer, 54, 12);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PortraitShelf$lambda$1(
      String $title,
      String $subtitle,
      List $items,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      PortraitShelf(
         $title, $subtitle, $items, $onItemClick, $onItemLongPress, $currentSong, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit CompactTrackRow$lambda$1(
      String $title,
      String $subtitle,
      String $thumbnailUrl,
      Function0 $onClick,
      Function0 $onLongPress,
      boolean $isCurrent,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      CompactTrackRow(
         $title,
         $subtitle,
         $thumbnailUrl,
         $onClick,
         $onLongPress,
         $isCurrent,
         $isPlaying,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit HomeTitle$lambda$0(String $title, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      HomeTitle($title, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit SectionHeader$lambda$1(
      String $title, String $subtitle, Function0 $onShowAll, int $$changed, int $$default, Composer $composer, int $force
   ) {
      SectionHeader($title, $subtitle, $onShowAll, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeShelf$lambda$0$0$0$0(
      HomeShelf $shelf,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      float $cardWidth,
      Song $currentSong,
      boolean $isPlaying,
      LazyListScope $this$ShelfRow
   ) {
      Intrinsics.checkNotNullParameter($this$ShelfRow, "$this$ShelfRow");
      LazyListScope $this$items_u24default$iv = $this$ShelfRow;
      List items$iv = $shelf.getItems();
      Function1 key$iv = null;
      Function1 contentType$iv = HomeScreenKt$LandscapeShelf$lambda$0$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new HomeScreenKt$LandscapeShelf$lambda$0$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new HomeScreenKt$LandscapeShelf$lambda$0$0$0$0$$inlined$items$default$4(
               items$iv, $onItemClick, $onItemLongPress, $cardWidth, $currentSong, $isPlaying
            )
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 671944358, startOffset = 29422, endOffset = 30209)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapeShelf$lambda$0$0(
      HomeShelf $shelf,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C660@29660L539,657@29493L706:HomeScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(671944358, $dirty, -1, "com.music.bitchord.ui.screens.LandscapeShelf.<anonymous>.<anonymous> (HomeScreen.kt:656)");
         }

         float cardWidth = CommonKt.landscapeCardWidth_0680j_4/* $VF was: landscapeCardWidth-0680j_4 */(
            $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         PaddingValues var10000 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10001 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Object var10002 = null;
         Object var10003 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1493441793, "CC(remember):HomeScreen.kt#9igjgp");
         Composer var24 = $composer;
         boolean invalid$iv = $composer.changedInstance($shelf)
            | $composer.changed($onItemClick)
            | $composer.changed($onItemLongPress)
            | $composer.changed(cardWidth)
            | $composer.changedInstance($currentSong)
            | $composer.changed($isPlaying);
         int $i$f$cache = 0;
         Object it$iv = var24.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var21 = null;
            Object var20 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var19 = var10001;
            PaddingValues var18 = var10000;
            int var16/* $VF was: $i$a$-cache-HomeScreenKt$LandscapeShelf$1$1$1 */ = 0;
            Function1 var22 = HomeScreenKt::LandscapeShelf$lambda$0$0$0$0;
            var10000 = var18;
            var10001 = var19;
            var10002 = var20;
            var10003 = var21;
            Object value$iv = var22;
            var24.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function1 var23 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         ShelfRowKt.ShelfRow(var10000, var10001, (Modifier)var10002, (LazyListState)var10003, var23, $composer, 54, 12);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit LandscapeShelf$lambda$1(
      HomeShelf $shelf,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeShelf(
         $shelf, $onItemClick, $onItemLongPress, $currentSong, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeCard$lambda$1(
      ShelfItem $item,
      Function0 $onClick,
      Function0 $onLongPress,
      Modifier $modifier,
      boolean $isCurrent,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeCard(
         $item, $onClick, $onLongPress, $modifier, $isCurrent, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit MadeForYouCard$lambda$1(
      ShelfItem $item,
      Function0 $onClick,
      Function0 $onLongPress,
      Modifier $modifier,
      boolean $isCurrent,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      MadeForYouCard(
         $item, $onClick, $onLongPress, $modifier, $isCurrent, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -471689814, startOffset = 35998, endOffset = 36008)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit Shelf$lambda$0$0$0$0$0(Function2 $card, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C831@36000L6:HomeScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -471689814, $changed, -1, "com.music.bitchord.ui.screens.Shelf.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:831)"
            );
         }

         $card.invoke($composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit Shelf$lambda$0$0$0(
      Function2 $leadingCard,
      HomeShelf $shelf,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Song $currentSong,
      boolean $isPlaying,
      LazyListScope $this$ShelfRow
   ) {
      Intrinsics.checkNotNullParameter($this$ShelfRow, "$this$ShelfRow");
      if ($leadingCard != null) {
         Function2 card = $leadingCard;
         int var9/* $VF was: $i$a$-let-HomeScreenKt$Shelf$1$1$1$1 */ = 0;
         LazyListScope.item$default(
            $this$ShelfRow, "leading", null, ComposableLambdaKt.composableLambdaInstance(-471689814, true, HomeScreenKt::Shelf$lambda$0$0$0$0$0), 2, null
         );
      }

      LazyListScope $this$items_u24default$iv = $this$ShelfRow;
      List items$iv = $shelf.getItems();
      Function1 key$iv = null;
      Function1 contentType$iv = HomeScreenKt$Shelf$lambda$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new HomeScreenKt$Shelf$lambda$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new HomeScreenKt$Shelf$lambda$0$0$0$$inlined$items$default$4(items$iv, $onItemClick, $onItemLongPress, $currentSong, $isPlaying)
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit Shelf$lambda$1(
      HomeShelf $shelf,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      Function2 $leadingCard,
      Song $currentSong,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      Shelf(
         $shelf,
         $onItemClick,
         $onItemLongPress,
         $leadingCard,
         $currentSong,
         $isPlaying,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit NewShelfCard$lambda$1(
      ImageVector $icon,
      String $label,
      String $subtitle,
      Function0 $onClick,
      Modifier $modifier,
      DrawableResource $logo,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      NewShelfCard($icon, $label, $subtitle, $onClick, $modifier, $logo, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit ServiceCard$lambda$2(List $colors, String $trackKey, ImageVector $icon, int $$changed, Composer $composer, int $force) {
      ServiceCard($colors, $trackKey, $icon, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ShelfCard$lambda$1(
      ShelfItem $item,
      Function0 $onClick,
      Function0 $onLongPress,
      Modifier $modifier,
      boolean $isPinned,
      boolean $isCurrent,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      ShelfCard(
         $item,
         $onClick,
         $onLongPress,
         $modifier,
         $isPinned,
         $isCurrent,
         $isPlaying,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 28;
      int $i$f$getDp = 0;
      HOME_TITLE_LIFT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      String[] var2 = new String[4];
      String var10002 = "Albums".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      var2[0] = var10002;
      var10002 = "Singles".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      var2[1] = var10002;
      var10002 = "Albums & singles".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      var2[2] = var10002;
      var10002 = "New albums & singles".toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
      var2[3] = var10002;
      landscapeTitles = SetsKt.setOf(var2);
   }
}
