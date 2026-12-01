package com.music.bitchord.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.GridCells.Fixed;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.PlaylistPlayKt;
import androidx.compose.material.icons.rounded.QueueMusicKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.LibraryPage;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.data.settings.LibrarySort;
import com.music.bitchord.sharedui.resources.Drawable0_commonMainKt;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.AppUi;
import com.music.bitchord.ui.components.CommonKt;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.components.LongPressOriginKt;
import com.music.bitchord.ui.components.SkeletonsKt;
import com.music.bitchord.ui.components.SongTextKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\u001aü\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0015\b\u0002\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a/\u0010\"\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010$\u001a\f\u0010)\u001a\u00020\u0003*\u00020\u000bH\u0002\u001a\f\u0010*\u001a\u00020+*\u00020\u000bH\u0002\u001a/\u0010,\u001a\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010$\u001a+\u0010.\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0003¢\u0006\u0002\u0010/\u001a+\u00100\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0003¢\u0006\u0002\u0010/\u001a\u0087\u0001\u00103\u001a\u00020\u0001*\u0002042\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020&2\f\u00109\u001a\b\u0012\u0004\u0012\u0002020\u001b2\u0006\u0010:\u001a\u00020;2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0002¢\u0006\u0004\b>\u0010?\u001aq\u0010@\u001a\u00020\u0001*\u0002042\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u00020C2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020&2\f\u00109\u001a\b\u0012\u0004\u0012\u0002020\u001b2\u0006\u0010:\u001a\u00020;2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0002¢\u0006\u0004\bD\u0010E\u001ai\u0010F\u001a\u00020\u00012\u0006\u0010B\u001a\u00020C2\u0006\u0010G\u001a\u00020H2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010I\u001a\u0017\u0010J\u001a\u0002072\u0006\u0010K\u001a\u00020&H\u0002¢\u0006\u0004\bL\u0010M\u001a\u001f\u0010N\u001a\u00020&2\u0006\u0010K\u001a\u00020&2\u0006\u00106\u001a\u000207H\u0002¢\u0006\u0004\bO\u0010P\u001aO\u0010S\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010U\u001a\u00020\u00032\b\b\u0002\u0010V\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010X\u001a\u001b\u0010Y\u001a\u00020\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010Z\u001a\u001a\u0010[\u001a\u00020C*\u00020C2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002020\u001bH\u0002\u001a\u0014\u0010]\u001a\u00020C*\u00020C2\u0006\u0010^\u001a\u00020;H\u0002\"\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'\"\u0010\u0010(\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'\"\u000e\u00101\u001a\u000202X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Q\u001a\u00020RX\u0082T¢\u0006\u0002\n\u0000¨\u0006_²\u0006\u0010\u00109\u001a\b\u0012\u0004\u0012\u0002020\u001bX\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002²\u0006\u0010\u00109\u001a\b\u0012\u0004\u0012\u0002020\u001bX\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002",
   d2 = {
         "LibraryScreen",
         "",
         "signedIn",
         "",
         "state",
         "Lcom/music/bitchord/data/model/UiState;",
         "Lcom/music/bitchord/data/model/LibraryPage;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "onShelfItemClick",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "onShelfItemLongPress",
         "onNewPlaylist",
         "Lkotlin/Function0;",
         "onImportSpotifyPlaylist",
         "onSignIn",
         "onRetry",
         "refreshing",
         "onRefresh",
         "pullState",
         "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "links",
         "",
         "Lcom/music/bitchord/ui/screens/LibraryLink;",
         "deviceItems",
         "showTitle",
         "titleRow",
         "Landroidx/compose/runtime/Composable;",
         "(ZLcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Ljava/util/List;Ljava/util/List;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V",
         "LibraryLinkList",
         "onClick",
         "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "LINK_ICON_SIZE",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "LINK_ICON_GAP",
         "isAutoPlaylist",
         "autoPlaylistIcon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "AutoPlaylistLinkList",
         "items",
         "PlaylistsHeader",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PlaylistHeaderActions",
         "PLAYLISTS",
         "",
         "LibraryPlaylistsContent",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "page",
         "columns",
         "",
         "cardWidth",
         "pinnedPlaylists",
         "librarySort",
         "Lcom/music/bitchord/data/settings/LibrarySort;",
         "onItemClick",
         "onItemLongPress",
         "LibraryPlaylistsContent--b7W0Lw",
         "(Landroidx/compose/foundation/lazy/LazyListScope;Lcom/music/bitchord/data/model/LibraryPage;IFLjava/util/List;Lcom/music/bitchord/data/settings/LibrarySort;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
         "libraryGridItems",
         "keyPrefix",
         "shelf",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "libraryGridItems-WH-ejsw",
         "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/String;Lcom/music/bitchord/data/model/HomeShelf;IFLjava/util/List;Lcom/music/bitchord/data/settings/LibrarySort;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
         "LibraryGridPage",
         "gridState",
         "Landroidx/compose/foundation/lazy/grid/LazyGridState;",
         "(Lcom/music/bitchord/data/model/HomeShelf;Landroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "siteLibraryColumns",
         "contentWidth",
         "siteLibraryColumns-0680j_4",
         "(F)I",
         "siteLibraryCardWidth",
         "siteLibraryCardWidth-D5KLDUw",
         "(FI)F",
         "LIBRARY_SIDEBAR_WIDTH",
         "",
         "LibraryShelfCard",
         "item",
         "isPinned",
         "asCircle",
         "onLongPress",
         "(Lcom/music/bitchord/data/model/ShelfItem;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "LibraryNewCard",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "pinnedFirst",
         "pinned",
         "sortedForLibrary",
         "sort",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nLibraryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LibraryScreen.kt\ncom/music/bitchord/ui/screens/LibraryScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,750:1\n122#2:751\n122#2:786\n122#2:825\n127#2:831\n122#2:837\n122#2:871\n122#2:910\n127#2:916\n122#2:922\n122#2:955\n122#2:993\n122#2:994\n122#2:995\n122#2:996\n122#2:997\n122#2:998\n122#2:1025\n122#2:1094\n122#2:1095\n122#2:1161\n122#2:1206\n122#2:1238\n122#2:1243\n122#2:1274\n122#2:1365\n122#2:1402\n122#2:1449\n122#2:1524\n122#2:1531\n122#2:1532\n87#3:752\n84#3,9:753\n94#3:836\n87#3:838\n84#3,9:839\n94#3:921\n87#3:1026\n84#3,9:1027\n87#3:1096\n84#3,9:1097\n94#3:1169\n94#3:1173\n87#3:1174\n84#3,9:1175\n94#3:1247\n87#3:1275\n83#3,10:1276\n94#3:1364\n87#3:1403\n84#3,9:1404\n94#3:1438\n81#4,6:762\n88#4,6:777\n81#4,6:803\n88#4,6:818\n96#4:828\n96#4:835\n81#4,6:848\n88#4,6:863\n81#4,6:888\n88#4,6:903\n96#4:913\n96#4:920\n81#4,6:933\n88#4,6:948\n96#4:958\n81#4,6:971\n88#4,6:986\n96#4:1001\n81#4,6:1036\n88#4,6:1051\n81#4,6:1068\n88#4,6:1083\n96#4:1092\n81#4,6:1106\n88#4,6:1121\n81#4,6:1139\n88#4,6:1154\n96#4:1164\n96#4:1168\n96#4:1172\n81#4,6:1184\n88#4,6:1199\n81#4,6:1216\n88#4,6:1231\n96#4:1241\n96#4:1246\n81#4,6:1286\n88#4,6:1301\n81#4,6:1320\n88#4,6:1335\n96#4:1358\n96#4:1363\n81#4,6:1376\n88#4,6:1391\n96#4:1400\n81#4,6:1413\n88#4,6:1428\n96#4:1437\n81#4,6:1459\n88#4,6:1474\n96#4:1497\n391#5,9:768\n400#5:783\n391#5,9:809\n400#5:824\n401#5,2:826\n401#5,2:833\n391#5,9:854\n400#5:869\n391#5,9:894\n400#5:909\n401#5,2:911\n401#5,2:918\n391#5,9:939\n400#5:954\n401#5,2:956\n391#5,9:977\n400#5:992\n401#5,2:999\n391#5,9:1042\n400#5:1057\n391#5,9:1074\n400#5,3:1089\n391#5,9:1112\n400#5:1127\n391#5,9:1145\n400#5:1160\n401#5,2:1162\n401#5,2:1166\n401#5,2:1170\n391#5,9:1190\n400#5:1205\n391#5,9:1222\n400#5:1237\n401#5,2:1239\n401#5,2:1244\n391#5,9:1292\n400#5:1307\n391#5,9:1326\n400#5:1341\n401#5,2:1356\n401#5,2:1361\n391#5,9:1382\n400#5,3:1397\n391#5,9:1419\n400#5,3:1434\n391#5,9:1465\n400#5:1480\n401#5,2:1495\n2077#6,2:784\n2079#6:832\n2068#6:870\n2069#6:917\n296#6,2:1003\n3500#6,10:1005\n777#6:1248\n873#6,2:1249\n1373#6,2:1251\n1402#6,4:1253\n1795#6,10:1257\n2068#6:1267\n2069#6:1269\n1805#6:1270\n777#6:1271\n873#6,2:1272\n2068#6:1308\n2068#6:1342\n2069#6:1355\n2069#6:1360\n2068#6:1481\n2069#6:1494\n1939#6,3:1521\n1128#7,6:787\n1128#7,6:872\n1128#7,6:1343\n1128#7,6:1349\n1128#7,6:1441\n1128#7,6:1482\n1128#7,6:1488\n1128#7,6:1525\n99#8:793\n96#8,9:794\n106#8:829\n99#8:878\n96#8,9:879\n106#8:914\n99#8:923\n96#8,9:924\n106#8:959\n99#8:960\n95#8,10:961\n106#8:1002\n99#8:1128\n95#8,10:1129\n106#8:1165\n99#8:1309\n95#8,10:1310\n106#8:1359\n99#8:1366\n96#8,9:1367\n106#8:1401\n99#8:1450\n97#8,8:1451\n106#8:1498\n49#9:830\n49#9:915\n68#9:1015\n52#9,9:1016\n68#9:1439\n52#9:1440\n68#9:1519\n52#9:1520\n70#10:1058\n67#10,9:1059\n77#10:1093\n70#10:1207\n68#10,8:1208\n77#10:1242\n1#11:1268\n85#12:1447\n85#12:1448\n85#12:1517\n85#12:1518\n561#13,18:1499\n*S KotlinDebug\n*F\n+ 1 LibraryScreen.kt\ncom/music/bitchord/ui/screens/LibraryScreenKt\n*L\n241#1:751\n247#1:786\n281#1:825\n287#1:831\n320#1:837\n326#1:871\n349#1:910\n356#1:916\n375#1:922\n387#1:955\n411#1:993\n413#1:994\n414#1:995\n422#1:996\n424#1:997\n425#1:998\n618#1:1025\n646#1:1094\n650#1:1095\n657#1:1161\n691#1:1206\n699#1:1238\n709#1:1243\n207#1:1274\n152#1:1365\n202#1:1402\n505#1:1449\n556#1:1524\n295#1:1531\n296#1:1532\n241#1:752\n241#1:753,9\n241#1:836\n320#1:838\n320#1:839,9\n320#1:921\n619#1:1026\n619#1:1027,9\n650#1:1096\n650#1:1097,9\n650#1:1169\n619#1:1173\n686#1:1174\n686#1:1175,9\n686#1:1247\n207#1:1275\n207#1:1276,10\n207#1:1364\n202#1:1403\n202#1:1404,9\n202#1:1438\n241#1:762,6\n241#1:777,6\n243#1:803,6\n243#1:818,6\n243#1:828\n241#1:835\n320#1:848,6\n320#1:863,6\n322#1:888,6\n322#1:903,6\n322#1:913\n320#1:920\n372#1:933,6\n372#1:948,6\n372#1:958\n405#1:971,6\n405#1:986,6\n405#1:1001\n619#1:1036,6\n619#1:1051,6\n620#1:1068,6\n620#1:1083,6\n620#1:1092\n650#1:1106,6\n650#1:1121,6\n651#1:1139,6\n651#1:1154,6\n651#1:1164\n650#1:1168\n619#1:1172\n686#1:1184,6\n686#1:1199,6\n687#1:1216,6\n687#1:1231,6\n687#1:1241\n686#1:1246\n207#1:1286,6\n207#1:1301,6\n209#1:1320,6\n209#1:1335,6\n209#1:1358\n207#1:1363\n151#1:1376,6\n151#1:1391,6\n151#1:1400\n202#1:1413,6\n202#1:1428,6\n202#1:1437\n504#1:1459,6\n504#1:1474,6\n504#1:1497\n241#1:768,9\n241#1:783\n243#1:809,9\n243#1:824\n243#1:826,2\n241#1:833,2\n320#1:854,9\n320#1:869\n322#1:894,9\n322#1:909\n322#1:911,2\n320#1:918,2\n372#1:939,9\n372#1:954\n372#1:956,2\n405#1:977,9\n405#1:992\n405#1:999,2\n619#1:1042,9\n619#1:1057\n620#1:1074,9\n620#1:1089,3\n650#1:1112,9\n650#1:1127\n651#1:1145,9\n651#1:1160\n651#1:1162,2\n650#1:1166,2\n619#1:1170,2\n686#1:1190,9\n686#1:1205\n687#1:1222,9\n687#1:1237\n687#1:1239,2\n686#1:1244,2\n207#1:1292,9\n207#1:1307\n209#1:1326,9\n209#1:1341\n209#1:1356,2\n207#1:1361,2\n151#1:1382,9\n151#1:1397,3\n202#1:1419,9\n202#1:1434,3\n504#1:1465,9\n504#1:1480\n504#1:1495,2\n242#1:784,2\n242#1:832\n321#1:870\n321#1:917\n450#1:1003,2\n455#1:1005,10\n732#1:1248\n732#1:1249,2\n732#1:1251,2\n732#1:1253,4\n733#1:1257,10\n733#1:1267\n733#1:1269\n733#1:1270\n736#1:1271\n736#1:1272,2\n208#1:1308\n210#1:1342\n210#1:1355\n208#1:1360\n508#1:1481\n508#1:1494\n550#1:1521,3\n248#1:787,6\n327#1:872,6\n214#1:1343,6\n215#1:1349,6\n145#1:1441,6\n513#1:1482,6\n514#1:1488,6\n558#1:1525,6\n243#1:793\n243#1:794,9\n243#1:829\n322#1:878\n322#1:879,9\n322#1:914\n372#1:923\n372#1:924,9\n372#1:959\n405#1:960\n405#1:961,10\n405#1:1002\n651#1:1128\n651#1:1129,10\n651#1:1165\n209#1:1309\n209#1:1310,10\n209#1:1359\n151#1:1366\n151#1:1367,9\n151#1:1401\n504#1:1450\n504#1:1451,8\n504#1:1498\n286#1:830\n355#1:915\n600#1:1015\n600#1:1016,9\n138#1:1439\n138#1:1440\n547#1:1519\n547#1:1520\n620#1:1058\n620#1:1059,9\n620#1:1093\n687#1:1207\n687#1:1208,8\n687#1:1242\n733#1:1268\n124#1:1447\n125#1:1448\n540#1:1517\n541#1:1518\n566#1:1499,18\n*E\n"
)
public final class LibraryScreenKt {
   private static final float LINK_ICON_SIZE;
   private static final float LINK_ICON_GAP;
   @NotNull
   private static final String PLAYLISTS = "Playlists";
   private static final float LIBRARY_SIDEBAR_WIDTH = 260.0F;

   @FunctionKeyMeta(key = 563426643, startOffset = 4204, endOffset = 10481)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void LibraryScreen(
      boolean signedIn,
      @NotNull UiState<LibraryPage> state,
      @NotNull LazyListState listState,
      @NotNull Function1<? super ShelfItem, Unit> onShelfItemClick,
      @NotNull Function1<? super ShelfItem, Unit> onShelfItemLongPress,
      @NotNull Function0<Unit> onNewPlaylist,
      @Nullable Function0<Unit> onImportSpotifyPlaylist,
      @NotNull Function0<Unit> onSignIn,
      @NotNull Function0<Unit> onRetry,
      boolean refreshing,
      @NotNull Function0<Unit> onRefresh,
      @NotNull PullToRefreshState pullState,
      @Nullable Modifier modifier,
      @NotNull PaddingValues contentPadding,
      @NotNull List<LibraryLink> links,
      @NotNull List<ShelfItem> deviceItems,
      boolean showTitle,
      @Nullable Function2<? super Composer, ? super Integer, Unit> titleRow,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var21
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(onShelfItemClick, "onShelfItemClick");
      Intrinsics.checkNotNullParameter(onShelfItemLongPress, "onShelfItemLongPress");
      Intrinsics.checkNotNullParameter(onNewPlaylist, "onNewPlaylist");
      Intrinsics.checkNotNullParameter(onSignIn, "onSignIn");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
      Intrinsics.checkNotNullParameter(pullState, "pullState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(links, "links");
      Intrinsics.checkNotNullParameter(deviceItems, "deviceItems");
      $composer = $composer.startRestartGroup(563426643);
      ComposerKt.sourceInformation(
         $composer,
         "C(LibraryScreen)N(signedIn,state,listState,onShelfItemClick,onShelfItemLongPress,onNewPlaylist,onImportSpotifyPlaylist,onSignIn,onRetry,refreshing,onRefresh,pullState,modifier,contentPadding,links,deviceItems,showTitle,titleRow)123@5577L29,124@5653L29,125@5702L36,132@5885L4594,127@5744L4735:LibraryScreen.kt#kqus16"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(signedIn) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(state) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(listState) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onShelfItemClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onShelfItemLongPress) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onNewPlaylist) ? 131072 : 65536;
      }

      if ((var21 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onImportSpotifyPlaylist) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onSignIn) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(refreshing) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onRefresh) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(pullState) ? 32 : 16;
      }

      if ((var21 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(contentPadding) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(links) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(deviceItems) ? 131072 : 65536;
      }

      if ((var21 & 65536) != 0) {
         $dirty1 |= 1572864;
      } else if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changed(showTitle) ? 1048576 : 524288;
      }

      if ((var21 & 131072) != 0) {
         $dirty1 |= 12582912;
      } else if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(titleRow) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 4793491) != 4793490, $dirty & 1)) {
         if ((var21 & 64) != 0) {
            onImportSpotifyPlaylist = null;
         }

         if ((var21 & 4096) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var21 & 65536) != 0) {
            showTitle = true;
         }

         if ((var21 & 131072) != 0) {
            titleRow = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(563426643, $dirty, $dirty1, "com.music.bitchord.ui.screens.LibraryScreen (LibraryScreen.kt:122)");
         }

         State pinnedPlaylists$delegate = FlowExtKt.collectAsStateWithLifecycle(
            AppUi.INSTANCE.getHost().getPinnedPlaylists(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State librarySort$delegate = FlowExtKt.collectAsStateWithLifecycle(
            AppUi.INSTANCE.getHost().getLibrarySort(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         String onDevice = StringResourcesKt.stringResource(String0_commonMainKt.getOn_device(Res.string.INSTANCE), $composer, 0);
         CommonKt.PullToRefresh(
            refreshing,
            onRefresh,
            pullState,
            modifier,
            ComposableLambdaKt.rememberComposableLambda(-815848601, true, LibraryScreenKt::LibraryScreen$lambda$2, $composer, 54),
            $composer,
            24576 | 14 & $dirty >> 27 | 112 & $dirty1 << 3 | 896 & $dirty1 << 3 | 7168 & $dirty1 << 3,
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
         var10000.updateScope(LibraryScreenKt::LibraryScreen$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 598283159, startOffset = 10975, endOffset = 13306)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LibraryLinkList(List<LibraryLink> links, Function1<? super ShelfItem, Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(598283159);
      ComposerKt.sourceInformation($composer, "C(LibraryLinkList)N(links,onClick)240@11057L2247:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(links) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(598283159, $dirty, -1, "com.music.bitchord.ui.screens.LibraryLinkList (LibraryScreen.kt:239)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         Modifier var90 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         Modifier modifier$iv$iv = var90;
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
         ColumnScope $this$LibraryLinkList_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-LibraryScreenKt$LibraryLinkList$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -206136248, "C:LibraryScreen.kt#kqus16");
         $composerx.startReplaceGroup(-560838699);
         ComposerKt.sourceInformation($composerx, "*247@11373L22,242@11158L1814");
         Iterable $this$forEachIndexed$iv = links;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var38 = index$iv++;
            if (var38 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            LibraryLink link = (LibraryLink)item$iv;
            int index = var38;
            int var41/* $VF was: $i$a$-forEachIndexed-LibraryScreenKt$LibraryLinkList$1$1 */ = 0;
            androidx.compose.ui.Alignment.Vertical var42 = Alignment.Companion.getCenterVertically();
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 54;
            int $i$f$getDpx = 0;
            var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            boolean var10001 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 1921795445, "CC(remember):LibraryScreen.kt#9igjgp");
            Composer var99 = $composerx;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(link);
            int $i$f$cache = 0;
            Object it$iv = var99.rememberedValue();
            int var48/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Object var49 = null;
               Object var50 = null;
               Object var51 = null;
               boolean var52 = false;
               Modifier var53 = var10000;
               int var54/* $VF was: $i$a$-cache-LibraryScreenKt$LibraryLinkList$1$1$1 */ = 0;
               Function0 var55 = LibraryScreenKt::LibraryLinkList$lambda$0$0$0$0;
               var10000 = var53;
               var10001 = var52;
               var10002 = var51;
               var10003 = var50;
               var10004 = var49;
               Object value$iv = var55;
               var99.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var94 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var95 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
                  var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var94, 15, null
               ),
               CommonKt.getPAGE_GUTTER(),
               0.0F,
               2,
               null
            );
            androidx.compose.ui.Alignment.Vertical var101 = var42;
            Composer var102 = $composerx;
            it$iv = 384;
            var48/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var102, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var101, var102, 14 & it$iv >> 3 | 112 & it$iv >> 3);
            Modifier var106 = var95;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var102;
            int $changed$iv$ivx = 112 & it$iv << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var106);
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
            int var69/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var72/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$iv >> 6;
            Composer $composerxx = $composer$ivxx;
            RowScope $this$LibraryLinkList_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
            int var76/* $VF was: $i$a$-Row-LibraryScreenKt$LibraryLinkList$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerxx, -901429338, "C267@12274L37,270@12420L10,271@12484L11,268@12328L339,279@12840L11,276@12684L274:LibraryScreen.kt#kqus16"
            );
            if (link.getLogo() != null) {
               $composerxx.startReplaceGroup(-901294830);
               ComposerKt.sourceInformation($composerxx, "254@11697L26,256@11821L11,253@11657L277");
               Painter var77 = ImageResourcesKt.painterResource(link.getLogo(), $composerxx, 0);
               long var78 = MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
               Modifier var80 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, LINK_ICON_SIZE);
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var77, null, var80, var78, $composerxx, 432, 0);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-900974972);
               ComposerKt.sourceInformation($composerxx, "263@12131L11,260@11980L259");
               ImageVector var107 = link.getIcon();
               long var110 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
               Modifier var112 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, LINK_ICON_SIZE);
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var107, null, var112, var110, $composerxx, 432, 0);
               $composerxx.endReplaceGroup();
            }

            SpacerKt.Spacer(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, LINK_ICON_GAP), $composerxx, 6);
            String var108 = link.getItem().getTitle();
            TextStyle var81 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge();
            long var82 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            int $this$dp$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            Modifier $i$f$getDpxx = RowScope.weight$default($this$LibraryLinkList_u24lambda_u240_u240_u241, Modifier.Companion, 1.0F, false, 2, null);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var108, $i$f$getDpxx, var82, 0L, null, null, null, 0L, null, null, 0L, $this$dp$ivxx, false, 1, 0, null, var81, $composerxx, 0, 3120, 55288
            );
            ImageVector var109 = BitChordIcons.INSTANCE.getChevronRight();
            long var111 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */(),
               0.6F,
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            );
            var10000 = Modifier.Companion;
            $this$dp$ivxx = 20;
            int $i$f$getDpxxx = 0;
            Modifier var113 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var109, null, var113, var111, $composerxx, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var102);
            if (index < CollectionsKt.getLastIndex(links)) {
               $composerx.startReplaceGroup(-552247663);
               ComposerKt.sourceInformation($composerx, "287@13236L11,284@13032L242");
               var10000 = Modifier.Companion;
               float var92 = CommonKt.getPAGE_GUTTER();
               float var86/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LINK_ICON_SIZE;
               $this$dp$ivx = 0;
               float var93 = Dp.constructor_impl/* $VF was: constructor-impl */(var92 + var86/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
               var86/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LINK_ICON_GAP;
               $this$dp$ivx = 0;
               var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10000,
                  Dp.constructor_impl/* $VF was: constructor-impl */(var93 + var86/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */),
                  0.0F,
                  0.0F,
                  0.0F,
                  14,
                  null
               );
               double $this$dp$ivxxx = 0.5;
               $this$dp$ivx = 0;
               DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
                  var10000,
                  Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxx),
                  MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOutline_0d7_KjU/* $VF was: getOutline-0d7_KjU */(),
                  $composerx,
                  54,
                  0
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-551984349);
               $composerx.endReplaceGroup();
            }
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

      ScopeUpdateScope var123 = $composer.endRestartGroup();
      if (var123 != null) {
         var123.updateScope(LibraryScreenKt::LibraryLinkList$lambda$1);
      }
   }

   private static final boolean isAutoPlaylist(ShelfItem $this$isAutoPlaylist) {
      String var10000 = $this$isAutoPlaylist.getBrowseId();
      if (var10000 != null ? !StringsKt.startsWith$default(var10000, "VLLM", false, 2, null) : true) {
         var10000 = $this$isAutoPlaylist.getBrowseId();
         if (var10000 != null ? !StringsKt.startsWith$default(var10000, "VLSE", false, 2, null) : true) {
            return false;
         }
      }

      return true;
   }

   private static final ImageVector autoPlaylistIcon(ShelfItem $this$autoPlaylistIcon) {
      String var10000 = $this$autoPlaylistIcon.getBrowseId();
      return (var10000 != null ? StringsKt.startsWith$default(var10000, "VLSE", false, 2, null) : false)
         ? QueueMusicKt.getQueueMusic(Rounded.INSTANCE)
         : PlaylistPlayKt.getPlaylistPlay(Rounded.INSTANCE);
   }

   @FunctionKeyMeta(key = -818387303, startOffset = 14265, endOffset = 16102)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AutoPlaylistLinkList(List<ShelfItem> items, Function1<? super ShelfItem, Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-818387303);
      ComposerKt.sourceInformation($composer, "C(AutoPlaylistLinkList)N(items,onClick)319@14350L1750:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(items) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-818387303, $dirty, -1, "com.music.bitchord.ui.screens.AutoPlaylistLinkList (LibraryScreen.kt:318)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         Modifier var87 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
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
         Modifier modifier$iv$iv = var87;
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
         ColumnScope $this$AutoPlaylistLinkList_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-LibraryScreenKt$AutoPlaylistLinkList$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1872305663, "C:LibraryScreen.kt#kqus16");
         $composerx.startReplaceGroup(-770886850);
         ComposerKt.sourceInformation($composerx, "*326@14648L17,321@14433L1284,356@16050L11,353@15858L226");
         Iterable $this$forEach$iv = items;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            ShelfItem item = (ShelfItem)element$iv;
            int var38/* $VF was: $i$a$-forEach-LibraryScreenKt$AutoPlaylistLinkList$1$1 */ = 0;
            androidx.compose.ui.Alignment.Vertical var39 = Alignment.Companion.getCenterVertically();
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 54;
            int $i$f$getDpx = 0;
            var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            boolean var10001 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 36585678, "CC(remember):LibraryScreen.kt#9igjgp");
            Composer var96 = $composerx;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(item);
            int $i$f$cache = 0;
            Object it$iv = var96.rememberedValue();
            int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Object var46 = null;
               Object var47 = null;
               Object var48 = null;
               boolean var49 = false;
               Modifier var50 = var10000;
               int var51/* $VF was: $i$a$-cache-LibraryScreenKt$AutoPlaylistLinkList$1$1$1 */ = 0;
               Function0 var52 = LibraryScreenKt::AutoPlaylistLinkList$lambda$0$0$0$0;
               var10000 = var50;
               var10001 = var49;
               var10002 = var48;
               var10003 = var47;
               var10004 = var46;
               Object value$iv = var52;
               var96.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var91 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var92 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
                  var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var91, 15, null
               ),
               CommonKt.getPAGE_GUTTER(),
               0.0F,
               2,
               null
            );
            androidx.compose.ui.Alignment.Vertical var98 = var39;
            Composer var99 = $composerx;
            it$iv = 384;
            var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var99, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var98, var99, 14 & it$iv >> 3 | 112 & it$iv >> 3);
            Modifier var103 = var92;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var99;
            int $changed$iv$ivx = 112 & it$iv << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var103);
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
            int var66/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var69/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$iv >> 6;
            Composer $composerxx = $composer$ivxx;
            RowScope $this$AutoPlaylistLinkList_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
            int var73/* $VF was: $i$a$-Row-LibraryScreenKt$AutoPlaylistLinkList$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerxx,
               1061500821,
               "C332@14907L11,329@14754L253,335@15024L37,338@15165L10,339@15229L11,336@15078L334,347@15585L11,344@15429L274:LibraryScreen.kt#kqus16"
            );
            ImageVector var74 = autoPlaylistIcon(item);
            long var75 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
            Modifier var77 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, LINK_ICON_SIZE);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var74, null, var77, var75, $composerxx, 432, 0);
            SpacerKt.Spacer(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, LINK_ICON_GAP), $composerxx, 6);
            String var104 = item.getTitle();
            TextStyle var78 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge();
            long var79 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            int $this$dp$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            Modifier $i$f$getDpxx = RowScope.weight$default($this$AutoPlaylistLinkList_u24lambda_u240_u240_u241, Modifier.Companion, 1.0F, false, 2, null);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var104, $i$f$getDpxx, var79, 0L, null, null, null, 0L, null, null, 0L, $this$dp$ivxx, false, 1, 0, null, var78, $composerxx, 0, 3120, 55288
            );
            var74 = BitChordIcons.INSTANCE.getChevronRight();
            var75 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */(),
               0.6F,
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            );
            var10000 = Modifier.Companion;
            $this$dp$ivxx = 20;
            int $i$f$getDpxxx = 0;
            var77 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var74, null, var77, var75, $composerxx, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var99);
            var10000 = Modifier.Companion;
            float var89 = CommonKt.getPAGE_GUTTER();
            float var83/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LINK_ICON_SIZE;
            $this$dp$ivx = 0;
            float var90 = Dp.constructor_impl/* $VF was: constructor-impl */(var89 + var83/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
            var83/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = LINK_ICON_GAP;
            $this$dp$ivx = 0;
            var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000,
               Dp.constructor_impl/* $VF was: constructor-impl */(var90 + var83/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            );
            double $this$dp$ivxxx = 0.5;
            $this$dp$ivx = 0;
            DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
               var10000,
               Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxx),
               MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOutline_0d7_KjU/* $VF was: getOutline-0d7_KjU */(),
               $composerx,
               54,
               0
            );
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

      ScopeUpdateScope var116 = $composer.endRestartGroup();
      if (var116 != null) {
         var116.updateScope(LibraryScreenKt::AutoPlaylistLinkList$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -965811831, startOffset = 16287, endOffset = 17126)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PlaylistsHeader(Function0<Unit> onNewPlaylist, Function0<Unit> onImportSpotifyPlaylist, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-965811831);
      ComposerKt.sourceInformation($composer, "C(PlaylistsHeader)N(onNewPlaylist,onImportSpotifyPlaylist)371@16391L733:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onNewPlaylist) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onImportSpotifyPlaylist) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-965811831, $dirty, -1, "com.music.bitchord.ui.screens.PlaylistsHeader (LibraryScreen.kt:370)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         Modifier var44 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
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
         Modifier modifier$iv$iv = var44;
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
         int var28/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$PlaylistsHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-LibraryScreenKt$PlaylistsHeader$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1882830318, "C378@16615L36,382@16791L11,377@16590L308,386@16907L28,387@16944L138,391@17091L27:LibraryScreen.kt#kqus16"
         );
         String $this$dp$ivx = StringResourcesKt.stringResource(String1_commonMainKt.getPlaylists(Res.string.INSTANCE), $composerx, 0);
         long var34 = TextUnitKt.getSp(17);
         long var36 = TextUnitKt.getSp(22);
         FontWeight var38 = FontWeight.Companion.getBold();
         long var39 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int var41 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivx, null, var39, var34, null, var38, null, 0L, null, null, var36, var41, false, 2, 0, null, null, $composerx, 199680, 3126, 119762
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 6;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         PlaylistHeaderActions(onNewPlaylist, onImportSpotifyPlaylist, $composerx, 14 & $dirty | 112 & $dirty);
         SpacerKt.Spacer(RowScope.weight$default($this$PlaylistsHeader_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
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

      ScopeUpdateScope var48 = $composer.endRestartGroup();
      if (var48 != null) {
         var48.updateScope(LibraryScreenKt::PlaylistsHeader$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1048527143, startOffset = 17273, endOffset = 18360)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PlaylistHeaderActions(Function0<Unit> onNewPlaylist, Function0<Unit> onImportSpotifyPlaylist, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1048527143);
      ComposerKt.sourceInformation($composer, "C(PlaylistHeaderActions)N(onNewPlaylist,onImportSpotifyPlaylist)404@17383L975:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onNewPlaylist) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onImportSpotifyPlaylist) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1048527143, $dirty, -1, "com.music.bitchord.ui.screens.PlaylistHeaderActions (LibraryScreen.kt:403)");
         }

         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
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
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$PlaylistHeaderActions_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-LibraryScreenKt$PlaylistHeaderActions$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 654813571, "C407@17530L39,408@17604L11,405@17445L382:LibraryScreen.kt#kqus16");
         ImageVector var33 = BitChordIcons.INSTANCE.getPlus();
         String var34 = StringResourcesKt.stringResource(String0_commonMainKt.getNew_playlist(Res.string.INSTANCE), $composerx, 0);
         long var35 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            false,
            null,
            null,
            null,
            onNewPlaylist,
            15,
            null
         );
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var33, var34, var39, var35, $composerx, 0, 0);
         if (onImportSpotifyPlaylist != null) {
            $composerx.startReplaceGroup(655238022);
            ComposerKt.sourceInformation($composerx, "417@17919L42,418@18000L41,419@18080L11,416@17887L455");
            Painter var41 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getSpotify_logo(Res.drawable.INSTANCE), $composerx, 0);
            var34 = StringResourcesKt.stringResource(String0_commonMainKt.getImport_spotify(Res.string.INSTANCE), $composerx, 0);
            var35 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            var10000 = Modifier.Companion;
            $this$dp$iv = 6;
            $i$f$getDp = 0;
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               false,
               null,
               null,
               null,
               onImportSpotifyPlaylist,
               15,
               null
            );
            $this$dp$iv = 3;
            $i$f$getDp = 0;
            var10000 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            $this$dp$iv = 22;
            $i$f$getDp = 0;
            var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var41, var34, var39, var35, $composerx, 0, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(655685197);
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

      ScopeUpdateScope var60 = $composer.endRestartGroup();
      if (var60 != null) {
         var60.updateScope(LibraryScreenKt::PlaylistHeaderActions$lambda$1);
      }
   }

   private static final void LibraryPlaylistsContent__b7W0Lw/* $VF was: LibraryPlaylistsContent--b7W0Lw */(
      LazyListScope $this$LibraryPlaylistsContent_u2d_u2db7W0Lw,
      LibraryPage page,
      int columns,
      float cardWidth,
      List<String> pinnedPlaylists,
      LibrarySort librarySort,
      Function1<? super ShelfItem, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress,
      Function0<Unit> onNewPlaylist,
      Function0<Unit> onImportSpotifyPlaylist
   ) {
      Iterable $this$firstOrNull$iv = page.getShelves();
      int $i$f$firstOrNull = 0;
      Iterator user = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (user.hasNext()) {
            Object element$iv = user.next();
            HomeShelf it = (HomeShelf)element$iv;
            int var16/* $VF was: $i$a$-firstOrNull-LibraryScreenKt$LibraryPlaylistsContent$shelf$1 */ = 0;
            if (!StringsKt.equals(it.getTitle(), "Playlists", true)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      HomeShelf shelf = (HomeShelf)var10000;
      if (shelf != null && !shelf.getItems().isEmpty()) {
         Iterable $this$partition$iv = shelf.getItems();
         int $i$f$partition = 0;
         ArrayList first$iv = new ArrayList();
         ArrayList second$iv = new ArrayList();

         for (Object element$iv : $this$partition$iv) {
            ShelfItem it = (ShelfItem)element$iv;
            int var19/* $VF was: $i$a$-partition-LibraryScreenKt$LibraryPlaylistsContent$1 */ = 0;
            if (isAutoPlaylist(it)) {
               first$iv.add(element$iv);
            } else {
               second$iv.add(element$iv);
            }
         }

         Pair var20 = new Pair<>(first$iv, second$iv);
         List auto = (List)var20.component1();
         List userx = (List)var20.component2();
         LazyListScope.item$default(
            $this$LibraryPlaylistsContent_u2d_u2db7W0Lw,
            "playlists:user-header",
            null,
            ComposableLambdaKt.composableLambdaInstance(-1208401030, true, LibraryScreenKt::LibraryPlaylistsContent__b7W0Lw$lambda$2),
            2,
            null
         );
         if (!userx.isEmpty()) {
            libraryGridItems_WH_ejsw/* $VF was: libraryGridItems-WH-ejsw */(
               $this$LibraryPlaylistsContent_u2d_u2db7W0Lw,
               "Playlists",
               HomeShelf.copy$default(shelf, null, userx, null, null, null, null, 0, 125, null),
               columns,
               cardWidth,
               pinnedPlaylists,
               librarySort,
               onItemClick,
               onItemLongPress
            );
         }

         if (!auto.isEmpty()) {
            LazyListScope.item$default(
               $this$LibraryPlaylistsContent_u2d_u2db7W0Lw,
               "playlists:auto-rows",
               null,
               ComposableLambdaKt.composableLambdaInstance(-718168344, true, LibraryScreenKt::LibraryPlaylistsContent__b7W0Lw$lambda$3),
               2,
               null
            );
         }
      }
   }

   private static final void libraryGridItems_WH_ejsw/* $VF was: libraryGridItems-WH-ejsw */(
      LazyListScope $this$libraryGridItems_u2dWH_u2dejsw,
      String keyPrefix,
      HomeShelf shelf,
      int columns,
      float cardWidth,
      List<String> pinnedPlaylists,
      LibrarySort librarySort,
      Function1<? super ShelfItem, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemLongPress
   ) {
      HomeShelf sorted = sortedForLibrary(pinnedFirst(shelf, pinnedPlaylists), librarySort);
      List rows = CollectionsKt.chunked(sorted.getItems(), columns);
      LazyListScope.items$default(
         $this$libraryGridItems_u2dWH_u2dejsw,
         rows.size(),
         LibraryScreenKt::libraryGridItems_WH_ejsw$lambda$0,
         null,
         ComposableLambdaKt.composableLambdaInstance(-933521152, true, LibraryScreenKt::libraryGridItems_WH_ejsw$lambda$1),
         4,
         null
      );
   }

   @FunctionKeyMeta(key = -1160674297, startOffset = 22077, endOffset = 24724)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LibraryGridPage(
      @NotNull HomeShelf shelf,
      @NotNull LazyGridState gridState,
      @NotNull Function1<? super ShelfItem, Unit> onItemClick,
      @NotNull Function1<? super ShelfItem, Unit> onItemLongPress,
      @NotNull PaddingValues contentPadding,
      @Nullable Modifier modifier,
      @Nullable Function0<Unit> onNewPlaylist,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(shelf, "shelf");
      Intrinsics.checkNotNullParameter(gridState, "gridState");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      Intrinsics.checkNotNullParameter(onItemLongPress, "onItemLongPress");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(-1160674297);
      ComposerKt.sourceInformation(
         $composer,
         "C(LibraryGridPage)N(shelf,gridState,onItemClick,onItemLongPress,contentPadding,modifier,onNewPlaylist)539@22713L29,540@22789L29,545@23143L1579,545@23100L1622:LibraryScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shelf) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(gridState) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onItemLongPress) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(modifier) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onNewPlaylist) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 32) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var9 & 64) != 0) {
            onNewPlaylist = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1160674297, $dirty, -1, "com.music.bitchord.ui.screens.LibraryGridPage (LibraryScreen.kt:534)");
         }

         State pinnedPlaylists$delegate = FlowExtKt.collectAsStateWithLifecycle(
            AppUi.INSTANCE.getHost().getPinnedPlaylists(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State librarySort$delegate = FlowExtKt.collectAsStateWithLifecycle(
            AppUi.INSTANCE.getHost().getLibrarySort(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         HomeShelf sortedShelf = sortedForLibrary(
            pinnedFirst(shelf, LibraryGridPage$lambda$0(pinnedPlaylists$delegate)), LibraryGridPage$lambda$1(librarySort$delegate)
         );
         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(1473939549, true, LibraryScreenKt::LibraryGridPage$lambda$2, $composer, 54),
            $composer,
            3072,
            6
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(LibraryScreenKt::LibraryGridPage$lambda$3);
      }
   }

   private static final int siteLibraryColumns_0680j_4/* $VF was: siteLibraryColumns-0680j_4 */(float contentWidth) {
      float viewport = contentWidth + 260.0F;
      return viewport >= 1580.0F
         ? 6
         : (
            viewport >= 1260.0F
               ? 5
               : RangesKt.coerceIn((int)((contentWidth + CommonKt.getLIBRARY_GRID_SPACING()) / (184.0F + CommonKt.getLIBRARY_GRID_SPACING())), 2, 6)
         );
   }

   private static final float siteLibraryCardWidth_D5KLDUw/* $VF was: siteLibraryCardWidth-D5KLDUw */(float contentWidth, int columns) {
      float var2 = contentWidth;
      float other$iv = CommonKt.getLIBRARY_GRID_SPACING();
      int other$ivx = columns - 1;
      int var5/* $VF was: $i$f$times-u2uoSUM */ = 0;
      other$iv = Dp.constructor_impl/* $VF was: constructor-impl */(other$iv * other$ivx);
      other$ivx = 0;
      var2 = Dp.constructor_impl/* $VF was: constructor-impl */(var2 - other$iv);
      int other$ivxx = columns;
      other$ivx = 0;
      return Dp.constructor_impl/* $VF was: constructor-impl */(var2 / other$ivxx);
   }

   @FunctionKeyMeta(key = -27608492, startOffset = 25853, endOffset = 28454)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LibraryShelfCard(
      ShelfItem item,
      Modifier modifier,
      boolean isPinned,
      boolean asCircle,
      Function0<Unit> onClick,
      Function0<Unit> onLongPress,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(-27608492);
      ComposerKt.sourceInformation($composer, "C(LibraryShelfCard)N(item,modifier,isPinned,asCircle,onClick,onLongPress)618@26127L2325:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if ((var8 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(isPinned) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(asCircle) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 4) != 0) {
            isPinned = false;
         }

         if ((var8 & 8) != 0) {
            asCircle = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-27608492, $dirty, -1, "com.music.bitchord.ui.screens.LibraryShelfCard (LibraryScreen.kt:616)");
         }

         RoundedCornerShape var10000;
         if (asCircle) {
            var10000 = RoundedCornerShapeKt.getCircleShape();
         } else {
            int $this$dp$iv = 7;
            int $i$f$getDp = 0;
            var10000 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            );
         }

         RoundedCornerShape shape = var10000;
         Modifier var122 = modifier;
         Composer $composer$iv = $composer;
         int $changed$iv = 14 & $dirty >> 3;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var122;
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
         ColumnScope $this$LibraryShelfCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Column-LibraryScreenKt$LibraryShelfCard$1 */ = 0;
         $composerx.startReplaceGroup(1725133169);
         ComposerKt.sourceInformation($composerx, "C626@26387L68,619@26154L615,649@27238L1208:LibraryScreen.kt#kqus16");
         Modifier modifier$iv = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               SongTextKt.thumbnailPlaceholder(
                  SongTextKt.thumbnailBorder(
                     ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null), shape),
                     shape
                  ),
                  shape
               ),
               onClick,
               onLongPress,
               false,
               false,
               $composerx,
               112 & $dirty >> 9 | 896 & $dirty >> 9,
               12
            ),
            onLongPress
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
         Modifier modifier$iv$ivx = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivxx;
         int $this$dp$iv = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $composer$iv$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & $this$dp$iv << 6;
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
         BoxScope $this$LibraryShelfCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-LibraryScreenKt$LibraryShelfCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 728359008, "C629@26524L235:LibraryScreen.kt#kqus16");
         String verticalAlignment$iv = ModelsKt.artworkAt(item.getThumbnailUrl(), 480);
         ContentScale $composer$ivxxxx = ContentScale.Companion.getCrop();
         Modifier $changed$ivxxxx = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            verticalAlignment$iv, null, $changed$ivxxxx, null, null, null, $composer$ivxxxx, 0.0F, null, 0, false, $composerxx, 1573296, 0, 1976
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (asCircle) {
            $composerx.startReplaceGroup(1725708559);
            ComposerKt.sourceInformation($composerx, "641@26955L11,637@26806L387");
            String var124 = item.getTitle();
            long var70 = TextUnitKt.getSp(13);
            long var72 = TextUnitKt.getSp(16);
            long var74 = MaterialTheme.INSTANCE
               .getColorScheme($composerx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            int var134 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            int var136 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            Modifier var168 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            $this$dp$iv = 10;
            $i$f$Layoutx = 0;
            Modifier var138 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var168, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
            );
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var124,
               var138,
               var74,
               var70,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var136),
               var72,
               var134,
               false,
               1,
               0,
               null,
               null,
               $composerx,
               3120,
               3126,
               119280
            );
            $composerx.endReplaceGroup();
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1726128516);
            $composerx.endReplaceGroup();
            Modifier var169 = Modifier.Companion;
            int $this$dp$ivx = 8;
            int $i$f$getDp = 0;
            modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var169, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
            );
            $composer$ivxx = $composerx;
            $changed$ivxx = 6;
            $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
            Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
            measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            modifier$iv$ivx = modifier$iv;
            measurePolicy$iv$ivx = measurePolicy$ivx;
            $composer$iv$ivx = $composer$ivxx;
            $this$dp$iv = 112 & $changed$ivxx << 3;
            $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
            factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$ivx = $composer$iv$ivx;
            $changed$iv$iv$ivx = 6 | 896 & $this$dp$iv << 6;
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
            $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivxxx = $composer$iv$iv$ivx;
            var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            $changedxx = 6 | 112 & $changed$ivxx >> 6;
            $composerxx = $composer$ivxxx;
            ColumnScope $this$LibraryShelfCard_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
            var66/* $VF was: $i$a$-Box-LibraryScreenKt$LibraryShelfCard$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 247531328, "C650@27289L767:LibraryScreen.kt#kqus16");
            androidx.compose.ui.Alignment.Vertical var160 = Alignment.Companion.getCenterVertically();
            Composer var161 = $composerxx;
            int $changed$ivxxxxx = 384;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var161, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, var160, var161, 14 & $changed$ivxxxxx >> 3 | 112 & $changed$ivxxxxx >> 3
            );
            Modifier modifier$iv$ivxx = modifier$ivx;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = var161;
            int $changed$iv$ivx = 112 & $changed$ivxxxxx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxx);
            Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxx = $composer$iv$ivxx;
            int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivx << 6;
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
            int var93/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
            int var96/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxxx;
            RowScope $this$LibraryShelfCard_u24lambda_u240_u241_u240 = RowScopeInstance.INSTANCE;
            int var100/* $VF was: $i$a$-Row-LibraryScreenKt$LibraryShelfCard$1$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -1741606412, "C663@27911L11,659@27746L296:LibraryScreen.kt#kqus16");
            if (isPinned) {
               $composerxxx.startReplaceGroup(-1741582078);
               ComposerKt.sourceInformation($composerxxx, "654@27503L33,655@27583L11,652@27395L316");
               ImageVector var101 = BitChordIcons.INSTANCE.getPin();
               String var102 = StringResourcesKt.stringResource(String0_commonMainKt.getPinned(Res.string.INSTANCE), $composerxxx, 0);
               long var103 = MaterialTheme.INSTANCE
                  .getColorScheme($composerxxx, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
               Modifier var170 = Modifier.Companion;
               int $this$dp$ivxx = 4;
               int $i$f$getDpx = 0;
               Modifier var171 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var170, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 11, null
               );
               $this$dp$ivxx = 12;
               $i$f$getDpx = 0;
               Modifier var107 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var171, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var101, var102, var107, var103, $composerxxx, 384, 0);
               $composerxxx.endReplaceGroup();
            } else {
               $composerxxx.startReplaceGroup(-1741260546);
               $composerxxx.endReplaceGroup();
            }

            String var165 = item.getTitle();
            long var108 = TextUnitKt.getSp(12);
            long var110 = TextUnitKt.getSp(15);
            long var112 = MaterialTheme.INSTANCE
               .getColorScheme($composerxxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            int var114 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var165, null, var112, var108, null, null, null, 0L, null, null, var110, var114, false, 1, 0, null, null, $composerxxx, 3072, 3126, 119794
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var161);
            if (!StringsKt.isBlank(item.getSubtitle())) {
               $composerxx.startReplaceGroup(248328523);
               ComposerKt.sourceInformation($composerxx, "673@28287L11,669@28119L303");
               String var163 = item.getSubtitle();
               long var115 = TextUnitKt.getSp(12);
               long var117 = TextUnitKt.getSp(15);
               long var119 = MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
               int var164 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
               TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
                  var163, null, var119, var115, null, null, null, 0L, null, null, var117, var164, false, 1, 0, null, null, $composerxx, 3072, 3126, 119794
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(248633594);
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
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
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var172 = $composer.endRestartGroup();
      if (var172 != null) {
         var172.updateScope(LibraryScreenKt::LibraryShelfCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 484038098, startOffset = 28564, endOffset = 29820)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LibraryNewCard(Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(484038098);
      ComposerKt.sourceInformation($composer, "C(LibraryNewCard)N(onClick)685@28610L1208:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(484038098, $dirty, -1, "com.music.bitchord.ui.screens.LibraryNewCard (LibraryScreen.kt:684)");
         }

         Modifier modifier$iv = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            Modifier.Companion, false, null, null, null, onClick, 15, null
         );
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
         ColumnScope $this$LibraryNewCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-LibraryScreenKt$LibraryNewCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            1579789633,
            "C691@28858L11,686@28666L523,702@29223L39,705@29360L11,701@29198L322,711@29554L49,714@29701L11,710@29529L283:LibraryScreen.kt#kqus16"
         );
         Modifier var10000 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
         int $this$dp$iv = 7;
         int $i$f$getDp = 0;
         Modifier var73 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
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
         Alignment var76 = Alignment.Companion.getCenter();
         Composer $composer$ivxx = $composerx;
         byte $changed$ivxx = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var76, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var73;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $this$dp$ivx = $composer$ivxx;
         int $i$f$getDpx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$dp$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($this$dp$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $this$dp$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($this$dp$ivx, modifier$iv$ivx);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $this$dp$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & $i$f$getDpx << 6;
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
         int var55/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$LibraryNewCard_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var59/* $VF was: $i$a$-Box-LibraryScreenKt$LibraryNewCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1204297914, "C697@29096L11,694@28960L219:LibraryScreen.kt#kqus16");
         ImageVector var60 = BitChordIcons.INSTANCE.getPlus();
         long var61 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 30;
         int $i$f$getDpxx = 0;
         Modifier var65 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var60, null, var65, var61, $composerxx, 432, 0);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($this$dp$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         String var74 = StringResourcesKt.stringResource(String0_commonMainKt.getNew_playlist(Res.string.INSTANCE), $composerx, 0);
         long var66 = TextUnitKt.getSp(12);
         long var68 = TextUnitKt.getSp(15);
         long var70 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int var77 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 8;
         $i$f$getDpx = 0;
         Modifier var79 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var74, var79, var70, var66, null, null, null, 0L, null, null, var68, var77, false, 1, 0, null, null, $composerx, 3120, 3126, 119792
         );
         String var75 = StringResourcesKt.stringResource(String1_commonMainKt.getSaved_to_youtube_music(Res.string.INSTANCE), $composerx, 0);
         var66 = TextUnitKt.getSp(12);
         var68 = TextUnitKt.getSp(15);
         var70 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         int var78 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var75, null, var70, var66, null, null, null, 0L, null, null, var68, var78, false, 1, 0, null, null, $composerx, 3072, 3126, 119794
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

      ScopeUpdateScope var87 = $composer.endRestartGroup();
      if (var87 != null) {
         var87.updateScope(LibraryScreenKt::LibraryNewCard$lambda$1);
      }
   }

   private static final HomeShelf pinnedFirst(HomeShelf $this$pinnedFirst, List<String> pinned) {
      if (pinned.isEmpty()) {
         return $this$pinnedFirst;
      }

      Iterable $this$filter$iv = $this$pinnedFirst.getItems();
      int $i$f$filter = 0;
      Iterable $this$filter$ivx = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filter$ivx) {
         ShelfItem it = (ShelfItem)element$iv$iv;
         int var11/* $VF was: $i$a$-filter-LibraryScreenKt$pinnedFirst$byId$1 */ = 0;
         if (it.getBrowseId() != null) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10)), 16);
      Iterable var31 = $this$filter$iv;
      Map destination$iv$ivx = new LinkedHashMap(capacity$iv);
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv : var31) {
         ShelfItem var46 = (ShelfItem)element$iv$iv;
         Map var19 = destination$iv$ivx;
         int var12/* $VF was: $i$a$-associateBy-LibraryScreenKt$pinnedFirst$byId$2 */ = 0;
         var19.put(var46.getBrowseId(), element$iv$iv);
      }

      Map byId = destination$iv$ivx;
      Iterable $this$mapNotNull$iv = pinned;
      int $i$f$mapNotNull = 0;
      var31 = $this$mapNotNull$iv;
      var destination$iv$ivxx = new ArrayList();
      $i$f$associateByTo = 0;
      Iterable $this$forEach$iv$iv$iv = var31;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var14/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String it = (String)element$iv$iv;
         int var16/* $VF was: $i$a$-mapNotNull-LibraryScreenKt$pinnedFirst$pinnedItems$1 */ = 0;
         ShelfItem var10000 = (ShelfItem)byId.get(it);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var18/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$ivxx.add(it$iv$iv);
         }
      }

      $this$filter$iv = (List)destination$iv$ivxx;
      if ($this$filter$iv.isEmpty()) {
         return $this$pinnedFirst;
      }

      Set pinnedSet = CollectionsKt.toSet($this$filter$iv);
      Collection var10002 = (Collection)$this$filter$iv;
      $this$filter$ivx = $this$pinnedFirst.getItems();
      Collection var21 = var10002;
      Object var20 = null;
      HomeShelf var52 = $this$pinnedFirst;
      int $i$f$filterx = 0;
      Iterable var36 = $this$filter$ivx;
      var destination$iv$ivxxx = new ArrayList();
      int $i$f$filterTox = 0;

      for (Object element$iv$iv : var36) {
         ShelfItem it = (ShelfItem)element$iv$iv;
         int var51/* $VF was: $i$a$-filter-LibraryScreenKt$pinnedFirst$1 */ = 0;
         if (!pinnedSet.contains(it)) {
            destination$iv$ivxxx.add(element$iv$iv);
         }
      }

      List var22 = (List)destination$iv$ivxxx;
      return HomeShelf.copy$default(var52, (String)var20, CollectionsKt.plus(var21, var22), null, null, null, null, 0, 125, null);
   }

   private static final HomeShelf sortedForLibrary(HomeShelf $this$sortedForLibrary, LibrarySort sort) {
      return switch (sort) {
         case DEFAULT -> $this$sortedForLibrary;
         case TITLE_ASC -> {
            Iterable var4 = $this$sortedForLibrary.getItems();
            Comparator var3 = StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE);
            yield HomeShelf.copy$default(
               $this$sortedForLibrary,
               null,
               CollectionsKt.sortedWith(var4, new LibraryScreenKt$sortedForLibrary$$inlined$compareBy$1(var3)),
               null,
               null,
               null,
               null,
               0,
               125,
               null
            );
         }
         case TITLE_DESC -> {
            Iterable var10002 = $this$sortedForLibrary.getItems();
            Comparator var2 = StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE);
            yield HomeShelf.copy$default(
               $this$sortedForLibrary,
               null,
               CollectionsKt.sortedWith(var10002, new LibraryScreenKt$sortedForLibrary$$inlined$compareByDescending$1(var2)),
               null,
               null,
               null,
               null,
               0,
               125,
               null
            );
         }
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final Unit LibraryScreen$lambda$2$0$0$0$4$0$0$0$0$0$0$0$0(Function1 $onShelfItemClick, ShelfItem $item) {
      $onShelfItemClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit LibraryScreen$lambda$2$0$0$0$4$0$0$0$0$0$0$1$0(Function1 $onShelfItemLongPress, ShelfItem $item) {
      $onShelfItemLongPress.invoke($item);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 156712241, startOffset = 9260, endOffset = 10399)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$4$0$0(
      HomeShelf $onDeviceShelf,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C206@9459L914:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               156712241,
               $dirty,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:204)"
            );
         }

         int deviceColumns = siteLibraryColumns_0680j_4/* $VF was: siteLibraryColumns-0680j_4 */(
            $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float deviceWidth = siteLibraryCardWidth_D5KLDUw/* $VF was: siteLibraryCardWidth-D5KLDUw */(
            $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), deviceColumns
         );
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         Vertical var91 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var91, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         ColumnScope $this$LibraryScreen_u24lambda_u242_u240_u240_u240_u244_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Column-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1192796124, "C:LibraryScreen.kt#kqus16");
         $composerx.startReplaceGroup(1485544692);
         ComposerKt.sourceInformation($composerx, "*208@9652L657");
         Iterable $this$forEach$iv = CollectionsKt.chunked($onDeviceShelf.getItems(), deviceColumns);
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            List rowItems = (List)element$iv;
            int var42/* $VF was: $i$a$-forEach-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1$1 */ = 0;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(CommonKt.getLIBRARY_GRID_SPACING());
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 48;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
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
            int var63/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var66/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            RowScope $this$LibraryScreen_u24lambda_u242_u240_u240_u240_u244_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var70/* $VF was: $i$a$-Row-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 2010856074, "C:LibraryScreen.kt#kqus16");
            $composerxx.startReplaceGroup(203413936);
            ComposerKt.sourceInformation($composerxx, "*213@10062L26,214@10152L30,210@9837L392");
            Iterable $this$forEach$ivx = rowItems;
            int $i$f$forEachx = 0;

            for (Object element$ivx : $this$forEach$ivx) {
               ShelfItem item = (ShelfItem)element$ivx;
               int var76/* $VF was: $i$a$-forEach-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1$1$1$1 */ = 0;
               ShelfItem var10000 = item;
               Modifier var10001 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, deviceWidth);
               boolean var10002 = false;
               boolean var10003 = false;
               ComposerKt.sourceInformationMarkerStart($composerxx, 1495022932, "CC(remember):LibraryScreen.kt#9igjgp");
               Composer $this$cache$iv = $composerxx;
               boolean invalid$iv = $composerxx.changed($onShelfItemClick) | $composerxx.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = $this$cache$iv.rememberedValue();
               int var81/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10004;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10004 = (Function0)it$iv;
               } else {
                  boolean var82 = false;
                  boolean var83 = false;
                  Modifier var84 = var10001;
                  ShelfItem var85 = item;
                  int var86/* $VF was: $i$a$-cache-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1$1$1$1$1 */ = 0;
                  Function0 var87 = LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$4$0$0$0$0$0$0$0$0;
                  var10000 = var85;
                  var10001 = var84;
                  var10002 = var83;
                  var10003 = var82;
                  Object value$iv = var87;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10004 = (Function0)value$iv;
               }

               Function0 var89 = var10004;
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               var10004 = var89;
               ComposerKt.sourceInformationMarkerStart($composerxx, 1495025816, "CC(remember):LibraryScreen.kt#9igjgp");
               $this$cache$iv = $composerxx;
               invalid$iv = $composerxx.changed($onShelfItemLongPress) | $composerxx.changedInstance(item);
               $i$f$cache = 0;
               it$iv = $this$cache$iv.rememberedValue();
               var81/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10005;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10005 = it$iv;
               } else {
                  Function0 var103 = var89;
                  boolean var98 = var10003;
                  boolean var99 = var10002;
                  Modifier var100 = var10001;
                  ShelfItem var101 = var10000;
                  int var102/* $VF was: $i$a$-cache-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1$1$1$1$1$1$2 */ = 0;
                  Function0 var90 = LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$4$0$0$0$0$0$0$1$0;
                  var10000 = var101;
                  var10001 = var100;
                  var10002 = var99;
                  var10003 = var98;
                  var10004 = var103;
                  Object value$iv = var90;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10005 = value$iv;
               }

               var89 = (Function0)var10005;
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               LibraryShelfCard(var10000, var10001, var10002, var10003, var10004, var89, $composerxx, 0, 12);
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 237203090, startOffset = 6540, endOffset = 7419)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$0(Function2 $titleRow, boolean $showTitle, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               237203090,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:146)"
            );
         }

         Function2 header = $titleRow;
         if (header != null) {
            $composer.startReplaceGroup(1296129152);
            ComposerKt.sourceInformation($composer, "148@6638L8");
            header.invoke($composer, 0);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1296204017);
            ComposerKt.sourceInformation($composer, "150@6692L695");
            Modifier var10000 = Modifier.Companion;
            float var10001 = CommonKt.getPAGE_GUTTER();
            float var10003 = CommonKt.getPAGE_GUTTER();
            int $this$dp$iv = 4;
            int $i$f$getDp = 0;
            Modifier var39 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, var10001, 0.0F, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 2, null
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
            int var26/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$ivx = $composer$iv$iv$iv;
            int var29/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$iv >> 6;
            Composer $composerx = $composer$ivx;
            RowScope $this$LibraryScreen_u24lambda_u242_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var33/* $VF was: $i$a$-Row-LibraryScreenKt$LibraryScreen$1$1$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, -1335029711, "C155@6966L34,161@7314L11,154@6925L440:LibraryScreen.kt#kqus16");
            String var34 = StringResourcesKt.stringResource(String0_commonMainKt.getLibrary(Res.string.INSTANCE), $composerx, 0);
            TextStyle var42;
            if ($showTitle) {
               $composerx.startReplaceGroup(-1334913245);
               ComposerKt.sourceInformation($composerx, "157@7101L10");
               TextStyle var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getDisplayLarge();
               $composerx.endReplaceGroup();
               var42 = var35;
            } else {
               $composerx.startReplaceGroup(-1334807070);
               ComposerKt.sourceInformation($composerx, "159@7208L10");
               TextStyle var41 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getHeadlineSmall();
               $composerx.endReplaceGroup();
               var42 = var41;
            }

            TextStyle var36 = var42;
            long var37 = MaterialTheme.INSTANCE
               .getColorScheme($composerx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var34, null, var37, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var36, $composerx, 0, 0, 65530
            );
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1600992275, startOffset = 7470, endOffset = 7754)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$1(Function0 $onSignIn, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C169@7540L54,170@7634L34,168@7492L244:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1600992275,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:168)"
            );
         }

         CommonKt.MessageState(
            StringResourcesKt.stringResource(String0_commonMainKt.getLibrary_sign_in_description(Res.string.INSTANCE), $composer, 0),
            null,
            StringResourcesKt.stringResource(String1_commonMainKt.getSign_in(Res.string.INSTANCE), $composer, 0),
            $onSignIn,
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

   @FunctionKeyMeta(key = -1982446093, startOffset = 7927, endOffset = 8062)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$2(UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C179@7991L32,179@7949L95:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1982446093,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:179)"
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

   @FunctionKeyMeta(key = 605877348, startOffset = 8769, endOffset = 8831)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$3(
      List $links, Function1 $onShelfItemClick, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C196@8771L58:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               605877348,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:196)"
            );
         }

         LibraryLinkList($links, $onShelfItemClick, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 832126053, startOffset = 8936, endOffset = 10439)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0$0$0$4(
      String $onDevice,
      List $deviceItems,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C201@9047L1374:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               832126053,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:200)"
            );
         }

         HomeShelf onDeviceShelf = new HomeShelf($onDevice, $deviceItems, null, null, null, null, 0, 124, null);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 26;
         int $i$f$getDp = 0;
         Modifier var36 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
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
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LibraryScreen_u24lambda_u242_u240_u240_u240_u244_u240 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-LibraryScreenKt$LibraryScreen$1$1$1$1$5$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1644650787, "C202@9114L58,203@9260L1139,203@9197L1202:LibraryScreen.kt#kqus16");
         HomeScreenKt.SectionHeader(onDeviceShelf.getTitle(), onDeviceShelf.getSubtitle(), null, $composerx, 0, 4);
         BoxWithConstraintsKt.BoxWithConstraints(
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, CommonKt.getPAGE_GUTTER(), 0.0F, 2, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(156712241, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$4$0$0, $composerx, 54),
            $composerx,
            3078,
            6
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

   private static final Unit LibraryScreen$lambda$2$0$0$0(
      boolean $signedIn,
      UiState $state,
      int $columns,
      float $cardWidth,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      Function0 $onNewPlaylist,
      Function0 $onImportSpotifyPlaylist,
      List $links,
      List $deviceItems,
      String $onDevice,
      Function2 $titleRow,
      boolean $showTitle,
      Function0 $onSignIn,
      Function0 $onRetry,
      State $pinnedPlaylists$delegate,
      State $librarySort$delegate,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         "header",
         null,
         ComposableLambdaKt.composableLambdaInstance(237203090, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$0),
         2,
         null
      );
      if (!$signedIn) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-1600992275, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$1),
            3,
            null
         );
         return Unit.INSTANCE;
      }

      UiState var18 = $state;
      if (var18 instanceof Loading) {
         SkeletonsKt.librarySkeleton($this$LazyColumn);
      } else if (var18 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-1982446093, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$2),
            3,
            null
         );
      } else {
         if (!(var18 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         LibraryPlaylistsContent__b7W0Lw/* $VF was: LibraryPlaylistsContent--b7W0Lw */(
            $this$LazyColumn,
            (LibraryPage)((Success)$state).getData(),
            $columns,
            $cardWidth,
            LibraryScreen$lambda$0($pinnedPlaylists$delegate),
            LibraryScreen$lambda$1($librarySort$delegate),
            $onShelfItemClick,
            $onShelfItemLongPress,
            $onNewPlaylist,
            $onImportSpotifyPlaylist
         );
      }

      if (!$links.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "links",
            null,
            ComposableLambdaKt.composableLambdaInstance(605877348, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$3),
            2,
            null
         );
      }

      if (!$deviceItems.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "shelf:" + $onDevice,
            null,
            ComposableLambdaKt.composableLambdaInstance(832126053, true, LibraryScreenKt::LibraryScreen$lambda$2$0$0$0$4),
            2,
            null
         );
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -200963395, startOffset = 5938, endOffset = 10473)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2$0(
      LazyListState $listState,
      PaddingValues $contentPadding,
      Function2 $titleRow,
      boolean $showTitle,
      boolean $signedIn,
      Function0 $onSignIn,
      UiState $state,
      Function0 $onRetry,
      State $pinnedPlaylists$delegate,
      State $librarySort$delegate,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      Function0 $onNewPlaylist,
      Function0 $onImportSpotifyPlaylist,
      List $links,
      List $deviceItems,
      String $onDevice,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C144@6505L3958,140@6344L4119:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-200963395, $dirty, -1, "com.music.bitchord.ui.screens.LibraryScreen.<anonymous>.<anonymous> (LibraryScreen.kt:137)");
         }

         float columns = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float cardWidth = CommonKt.getPAGE_GUTTER();
         int other$iv = 2;
         int var25/* $VF was: $i$f$times-u2uoSUM */ = 0;
         cardWidth = Dp.constructor_impl/* $VF was: constructor-impl */(cardWidth * other$iv);
         other$iv = 0;
         float contentWidth = Dp.constructor_impl/* $VF was: constructor-impl */(columns - cardWidth);
         int columnsx = siteLibraryColumns_0680j_4/* $VF was: siteLibraryColumns-0680j_4 */(contentWidth);
         cardWidth = siteLibraryCardWidth_D5KLDUw/* $VF was: siteLibraryCardWidth-D5KLDUw */(contentWidth, columnsx);
         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         LazyListState var10001 = $listState;
         PaddingValues var10002 = $contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 147727827, "CC(remember):LibraryScreen.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($titleRow)
            | $composer.changed($showTitle)
            | $composer.changed($signedIn)
            | $composer.changed($onSignIn)
            | $composer.changedInstance($state)
            | $composer.changed($onRetry)
            | $composer.changed(columnsx)
            | $composer.changed(cardWidth)
            | $composer.changed($pinnedPlaylists$delegate)
            | $composer.changed($librarySort$delegate)
            | $composer.changed($onShelfItemClick)
            | $composer.changed($onShelfItemLongPress)
            | $composer.changed($onNewPlaylist)
            | $composer.changed($onImportSpotifyPlaylist)
            | $composer.changedInstance($links)
            | $composer.changedInstance($deviceItems)
            | $composer.changed($onDevice);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var41 = null;
            boolean var40 = false;
            Object var39 = null;
            Object var38 = null;
            Object var37 = null;
            boolean var36 = false;
            PaddingValues var35 = $contentPadding;
            LazyListState var34 = $listState;
            Modifier var33 = var10000;
            int var31/* $VF was: $i$a$-cache-LibraryScreenKt$LibraryScreen$1$1$1 */ = 0;
            Function1 var42 = LibraryScreenKt::LibraryScreen$lambda$2$0$0$0;
            var10000 = var33;
            var10001 = var34;
            var10002 = var35;
            var10003 = var36;
            var10004 = var37;
            var10005 = var38;
            var10006 = var39;
            var10007 = var40;
            var10008 = var41;
            Object value$iv = var42;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var47 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            var10001,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var47,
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

   private static final List<String> LibraryScreen$lambda$0(State<? extends List<String>> $pinnedPlaylists$delegate) {
      State $this$getValue$iv = $pinnedPlaylists$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<String>)$this$getValue$iv.getValue();
   }

   private static final LibrarySort LibraryScreen$lambda$1(State<? extends LibrarySort> $librarySort$delegate) {
      State $this$getValue$iv = $librarySort$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LibrarySort)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = -815848601, startOffset = 5885, endOffset = 10479)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryScreen$lambda$2(
      LazyListState $listState,
      PaddingValues $contentPadding,
      Function2 $titleRow,
      boolean $showTitle,
      boolean $signedIn,
      Function0 $onSignIn,
      UiState $state,
      Function0 $onRetry,
      State $pinnedPlaylists$delegate,
      State $librarySort$delegate,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      Function0 $onNewPlaylist,
      Function0 $onImportSpotifyPlaylist,
      List $links,
      List $deviceItems,
      String $onDevice,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C133@5938L4535,133@5895L4578:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-815848601, $changed, -1, "com.music.bitchord.ui.screens.LibraryScreen.<anonymous> (LibraryScreen.kt:133)");
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-200963395, true, LibraryScreenKt::LibraryScreen$lambda$2$0, $composer, 54),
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

   private static final Unit LibraryScreen$lambda$3(
      boolean $signedIn,
      UiState $state,
      LazyListState $listState,
      Function1 $onShelfItemClick,
      Function1 $onShelfItemLongPress,
      Function0 $onNewPlaylist,
      Function0 $onImportSpotifyPlaylist,
      Function0 $onSignIn,
      Function0 $onRetry,
      boolean $refreshing,
      Function0 $onRefresh,
      PullToRefreshState $pullState,
      Modifier $modifier,
      PaddingValues $contentPadding,
      List $links,
      List $deviceItems,
      boolean $showTitle,
      Function2 $titleRow,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LibraryScreen(
         $signedIn,
         $state,
         $listState,
         $onShelfItemClick,
         $onShelfItemLongPress,
         $onNewPlaylist,
         $onImportSpotifyPlaylist,
         $onSignIn,
         $onRetry,
         $refreshing,
         $onRefresh,
         $pullState,
         $modifier,
         $contentPadding,
         $links,
         $deviceItems,
         $showTitle,
         $titleRow,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LibraryLinkList$lambda$0$0$0$0(Function1 $onClick, LibraryLink $link) {
      $onClick.invoke($link.getItem());
      return Unit.INSTANCE;
   }

   private static final Unit LibraryLinkList$lambda$1(List $links, Function1 $onClick, int $$changed, Composer $composer, int $force) {
      LibraryLinkList($links, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AutoPlaylistLinkList$lambda$0$0$0$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AutoPlaylistLinkList$lambda$1(List $items, Function1 $onClick, int $$changed, Composer $composer, int $force) {
      AutoPlaylistLinkList($items, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PlaylistsHeader$lambda$1(
      Function0 $onNewPlaylist, Function0 $onImportSpotifyPlaylist, int $$changed, Composer $composer, int $force
   ) {
      PlaylistsHeader($onNewPlaylist, $onImportSpotifyPlaylist, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PlaylistHeaderActions$lambda$1(
      Function0 $onNewPlaylist, Function0 $onImportSpotifyPlaylist, int $$changed, Composer $composer, int $force
   ) {
      PlaylistHeaderActions($onNewPlaylist, $onImportSpotifyPlaylist, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1208401030, startOffset = 19506, endOffset = 19674)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryPlaylistsContent__b7W0Lw$lambda$2(
      Function0 $onNewPlaylist, Function0 $onImportSpotifyPlaylist, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C456@19520L144:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1208401030, $changed, -1, "com.music.bitchord.ui.screens.LibraryPlaylistsContent.<anonymous> (LibraryScreen.kt:456)");
         }

         PlaylistsHeader($onNewPlaylist, $onImportSpotifyPlaylist, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -718168344, startOffset = 20192, endOffset = 20281)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryPlaylistsContent__b7W0Lw$lambda$3(
      List $auto, Function1 $onItemClick, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C475@20210L57:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-718168344, $changed, -1, "com.music.bitchord.ui.screens.LibraryPlaylistsContent.<anonymous> (LibraryScreen.kt:475)");
         }

         AutoPlaylistLinkList($auto, $onItemClick, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit libraryGridItems_WH_ejsw$lambda$1$0$0$0$0(Function1 $onItemClick, ShelfItem $item) {
      $onItemClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit libraryGridItems_WH_ejsw$lambda$1$0$0$1$0(Function1 $onItemLongPress, ShelfItem $item) {
      $onItemLongPress.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Object libraryGridItems_WH_ejsw$lambda$0(String $keyPrefix, int it) {
      return $keyPrefix + ":row:" + it;
   }

   @FunctionKeyMeta(key = -933521152, startOffset = 21240, endOffset = 21875)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit libraryGridItems_WH_ejsw$lambda$1(
      List $rows,
      float $cardWidth,
      List $pinnedPlaylists,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      LazyItemScope $this$items,
      int rowIndex,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(rowIndex)503@21262L607:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(rowIndex) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-933521152, $dirty, -1, "com.music.bitchord.ui.screens.libraryGridItems.<anonymous> (LibraryScreen.kt:503)");
         }

         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), CommonKt.getPAGE_GUTTER(), 0.0F, 2, null
         );
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         Modifier var58 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var59 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(CommonKt.getLIBRARY_GRID_SPACING());
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var59, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var58;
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
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$libraryGridItems_WH_ejsw_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-LibraryScreenKt$libraryGridItems$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 572571198, "C:LibraryScreen.kt#kqus16");
         $composerx.startReplaceGroup(-1644097482);
         ComposerKt.sourceInformation($composerx, "*512@21744L21,513@21801L25,508@21515L330");
         Iterable $this$forEach$iv = (Iterable)$rows.get(rowIndex);
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            ShelfItem item = (ShelfItem)element$iv;
            int var43/* $VF was: $i$a$-forEach-LibraryScreenKt$libraryGridItems$2$1$1 */ = 0;
            ShelfItem var73 = item;
            Modifier var10001 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, $cardWidth);
            boolean var10002 = item.getBrowseId() != null && CollectionsKt.contains($pinnedPlaylists, item.getBrowseId());
            boolean var10003 = false;
            ComposerKt.sourceInformationMarkerStart($composerx, -903996661, "CC(remember):LibraryScreen.kt#9igjgp");
            Composer $this$cache$iv = $composerx;
            boolean invalid$iv = $composerx.changed($onItemClick) | $composerx.changedInstance(item);
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var48/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10004;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10004 = (Function0)it$iv;
            } else {
               boolean var49 = false;
               boolean var50 = var10002;
               Modifier var51 = var10001;
               ShelfItem var52 = item;
               int var53/* $VF was: $i$a$-cache-LibraryScreenKt$libraryGridItems$2$1$1$1 */ = 0;
               Function0 var54 = LibraryScreenKt::libraryGridItems_WH_ejsw$lambda$1$0$0$0$0;
               var73 = var52;
               var10001 = var51;
               var10002 = var50;
               var10003 = var49;
               Object value$iv = var54;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10004 = (Function0)value$iv;
            }

            Function0 var56 = var10004;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10004 = var56;
            ComposerKt.sourceInformationMarkerStart($composerx, -903994833, "CC(remember):LibraryScreen.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$iv = $composerx.changed($onItemLongPress) | $composerx.changedInstance(item);
            $i$f$cache = 0;
            it$iv = $this$cache$iv.rememberedValue();
            var48/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var70 = var56;
               boolean var65 = var10003;
               boolean var66 = var10002;
               Modifier var67 = var10001;
               ShelfItem var68 = var73;
               int var69/* $VF was: $i$a$-cache-LibraryScreenKt$libraryGridItems$2$1$1$2 */ = 0;
               Function0 var57 = LibraryScreenKt::libraryGridItems_WH_ejsw$lambda$1$0$0$1$0;
               var73 = var68;
               var10001 = var67;
               var10002 = var66;
               var10003 = var65;
               var10004 = var70;
               Object value$iv = var57;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            var56 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            LibraryShelfCard(var73, var10001, var10002, var10003, var10004, var56, $composerx, 0, 8);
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -226859090, startOffset = 23837, endOffset = 23916)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryGridPage$lambda$2$1$0$0(Function0 $onNewPlaylist, LazyGridItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C560@23859L39:LibraryScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -226859090, $changed, -1, "com.music.bitchord.ui.screens.LibraryGridPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:560)"
            );
         }

         LibraryNewCard($onNewPlaylist, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object LibraryGridPage$lambda$2$1$0$1(int index, ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      String var10000 = item.getVideoId();
      if (var10000 == null) {
         var10000 = item.getBrowseId();
         if (var10000 == null) {
            var10000 = item.getTitle();
         }
      }

      return var10000 + "#" + index;
   }

   private static final Unit LibraryGridPage$lambda$2$1$0(
      Function0 $onNewPlaylist,
      HomeShelf $sortedShelf,
      boolean $circles,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      State $pinnedPlaylists$delegate,
      LazyGridScope $this$LazyVerticalGrid
   ) {
      Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
      if ($onNewPlaylist != null) {
         LazyGridScope.item$default(
            $this$LazyVerticalGrid,
            "leading",
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-226859090, true, LibraryScreenKt::LibraryGridPage$lambda$2$1$0$0),
            6,
            null
         );
      }

      LazyGridScope $this$itemsIndexed_u24default$iv = $this$LazyVerticalGrid;
      List items$iv = $sortedShelf.getItems();
      Function2 key$iv = LibraryScreenKt::LibraryGridPage$lambda$2$1$0$1;
      Function3 span$iv = null;
      int $i$f$itemsIndexed = 0;
      $this$itemsIndexed_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new LibraryScreenKt$LibraryGridPage$lambda$2$1$0$$inlined$itemsIndexed$default$1(key$iv, items$iv) : null,
         null,
         new LibraryScreenKt$LibraryGridPage$lambda$2$1$0$$inlined$itemsIndexed$default$3(items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            -1942245546,
            true,
            new LibraryScreenKt$LibraryGridPage$lambda$2$1$0$$inlined$itemsIndexed$default$4(
               items$iv, $circles, $onItemClick, $onItemLongPress, $pinnedPlaylists$delegate
            )
         )
      );
      return Unit.INSTANCE;
   }

   private static final List<String> LibraryGridPage$lambda$0(State<? extends List<String>> $pinnedPlaylists$delegate) {
      State $this$getValue$iv = $pinnedPlaylists$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<String>)$this$getValue$iv.getValue();
   }

   private static final LibrarySort LibraryGridPage$lambda$1(State<? extends LibrarySort> $librarySort$delegate) {
      State $this$getValue$iv = $librarySort$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LibrarySort)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = 1473939549, startOffset = 23143, endOffset = 24722)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LibraryGridPage$lambda$2(
      HomeShelf $sortedShelf,
      LazyGridState $gridState,
      PaddingValues $contentPadding,
      Function0 $onNewPlaylist,
      State $pinnedPlaylists$delegate,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C557@23756L960,550@23394L1322:LibraryScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1473939549, $dirty, -1, "com.music.bitchord.ui.screens.LibraryGridPage.<anonymous> (LibraryScreen.kt:546)");
         }

         int columns;
         boolean var52;
         label71: {
            float columnsx = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
            float circles = CommonKt.getPAGE_GUTTER();
            int other$iv = 2;
            int var15/* $VF was: $i$f$times-u2uoSUM */ = 0;
            circles = Dp.constructor_impl/* $VF was: constructor-impl */(circles * other$iv);
            other$iv = 0;
            float contentWidth = Dp.constructor_impl/* $VF was: constructor-impl */(columnsx - circles);
            columns = siteLibraryColumns_0680j_4/* $VF was: siteLibraryColumns-0680j_4 */(contentWidth);
            if (!$sortedShelf.getItems().isEmpty()) {
               var $this$all$iv = $sortedShelf.getItems();
               var15/* $VF was: $i$f$times-u2uoSUM */ = 0;
               if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                  var52 = true;
               } else {
                  label89: {
                     for (Object element$iv : $this$all$iv) {
                        ShelfItem it = (ShelfItem)element$iv;
                        int var19/* $VF was: $i$a$-all-LibraryScreenKt$LibraryGridPage$1$circles$1 */ = 0;
                        String var10000 = it.getBrowseId();
                        if (var10000 != null ? !StringsKt.startsWith$default(var10000, "UC", false, 2, null) : true) {
                           var52 = false;
                           break label89;
                        }
                     }

                     var52 = true;
                  }
               }

               if (var52) {
                  var52 = true;
                  break label71;
               }
            }

            var52 = false;
         }

         boolean circles = var52;
         Fixed var42 = new Fixed(columns);
         HorizontalOrVertical var44 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(CommonKt.getLIBRARY_GRID_SPACING());
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         HorizontalOrVertical var45 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Modifier var47 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, CommonKt.getPAGE_GUTTER(), 0.0F, 2, null);
         GridCells var53 = var42;
         Modifier var10001 = var47;
         LazyGridState var10002 = $gridState;
         PaddingValues var10003 = $contentPadding;
         boolean var10004 = false;
         Vertical var10005 = var45;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10006 = var44;
         Object var10007 = null;
         boolean var10008 = false;
         Object var10009 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -883280515, "CC(remember):LibraryScreen.kt#9igjgp");
         Composer var50 = $composer;
         boolean invalid$iv = $composer.changed($onNewPlaylist)
            | $composer.changedInstance($sortedShelf)
            | $composer.changed($pinnedPlaylists$delegate)
            | $composer.changed(circles)
            | $composer.changed($onItemClick)
            | $composer.changed($onItemLongPress);
         int $i$f$cache = 0;
         Object it$iv = var50.rememberedValue();
         int var23/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10010;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10010 = it$iv;
         } else {
            Object var35 = null;
            boolean var34 = false;
            Object var33 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var32 = var10006;
            Vertical var31 = var10005;
            boolean var30 = false;
            PaddingValues var29 = $contentPadding;
            LazyGridState var28 = $gridState;
            Modifier var27 = var47;
            GridCells var26 = var53;
            int var24/* $VF was: $i$a$-cache-LibraryScreenKt$LibraryGridPage$1$1 */ = 0;
            Function1 var36 = LibraryScreenKt::LibraryGridPage$lambda$2$1$0;
            var53 = var26;
            var10001 = var27;
            var10002 = var28;
            var10003 = var29;
            var10004 = var30;
            var10005 = var31;
            var10006 = var32;
            var10007 = var33;
            var10008 = var34;
            var10009 = var35;
            Object value$iv = var36;
            var50.updateRememberedValue(value$iv);
            var10010 = value$iv;
         }

         Function1 var49 = (Function1)var10010;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyGridDslKt.LazyVerticalGrid(
            var53,
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            (FlingBehavior)var10007,
            var10008,
            (OverscrollEffect)var10009,
            var49,
            $composer,
            1769520,
            0,
            912
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit LibraryGridPage$lambda$3(
      HomeShelf $shelf,
      LazyGridState $gridState,
      Function1 $onItemClick,
      Function1 $onItemLongPress,
      PaddingValues $contentPadding,
      Modifier $modifier,
      Function0 $onNewPlaylist,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LibraryGridPage(
         $shelf,
         $gridState,
         $onItemClick,
         $onItemLongPress,
         $contentPadding,
         $modifier,
         $onNewPlaylist,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LibraryShelfCard$lambda$1(
      ShelfItem $item,
      Modifier $modifier,
      boolean $isPinned,
      boolean $asCircle,
      Function0 $onClick,
      Function0 $onLongPress,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LibraryShelfCard(
         $item, $modifier, $isPinned, $asCircle, $onClick, $onLongPress, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LibraryNewCard$lambda$1(Function0 $onClick, int $$changed, Composer $composer, int $force) {
      LibraryNewCard($onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      LINK_ICON_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 16;
      $i$f$getDp = 0;
      LINK_ICON_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
