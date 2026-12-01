package com.music.bitchord.ui.screens;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.NorthWestKt;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.Modifier.Companion;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.BrowseItem;
import com.music.bitchord.data.model.BrowseType;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.SearchFilter;
import com.music.bitchord.data.model.SearchHistoryEntity;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.SearchResult.Browse;
import com.music.bitchord.data.model.SearchResult.TopTrack;
import com.music.bitchord.data.model.SearchResult.Track;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.components.CommonKt;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.components.LongPressOriginKt;
import com.music.bitchord.ui.components.SearchFieldKt;
import com.music.bitchord.ui.components.SkeletonsKt;
import com.music.bitchord.ui.components.SongTextKt;
import com.music.bitchord.ui.haptics.Haptic;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\u001aà\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u001e\u0010\u001a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010\u00052\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020\u000b2\u0016\b\u0002\u00105\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0018\u00010\u000e2 \b\u0002\u00106\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u001b2\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013¢\u0006\u0002\b8H\u0007¢\u0006\u0004\b9\u0010:\u001a$\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u000f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u0084\u0001\u0010>\u001a\u00020\u0001*\u00020?2\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u001e\u0010\u001a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0005H\u0002\u001a?\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\t2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010E\u001aB\u0010F\u001a\u00020\u0001*\u00020?2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0002\u001a;\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u000b2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010L\u001aj\u0010M\u001a\u00020\u0001*\u00020?2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001aI\u0010N\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\t2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\b\b\u0002\u0010O\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010P\u001ab\u0010Q\u001a\u00020\u0001*\u00020?2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0002\u001aA\u0010T\u001a\u00020\u00012\u0006\u0010U\u001a\u00020$2\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010V\u001a5\u0010W\u001a\u00020\u00012\u0006\u0010X\u001a\u00020!2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0003¢\u0006\u0002\u0010Y\u001a)\u0010Z\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010[\"\u000e\u0010\\\u001a\u00020]X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006^",
   d2 = {
         "SearchScreen",
         "",
         "query",
         "",
         "onQueryChange",
         "Lkotlin/Function1;",
         "filter",
         "Lcom/music/bitchord/data/model/SearchFilter;",
         "currentSong",
         "Lcom/music/bitchord/data/model/Song;",
         "isPlaying",
         "",
         "onFilterChange",
         "results",
         "Lcom/music/bitchord/data/model/UiState;",
         "",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "loadingMore",
         "onLoadMore",
         "Lkotlin/Function0;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "scrollResetTrigger",
         "",
         "focusRequested",
         "onFocusHandled",
         "onSongClick",
         "Lkotlin/Function2;",
         "onSongLongPress",
         "onSongSwipe",
         "onTopResultPlay",
         "onTopResultPlaylist",
         "onBrowseClick",
         "Lcom/music/bitchord/data/model/BrowseItem;",
         "onBrowseLongPress",
         "history",
         "Lcom/music/bitchord/data/model/SearchHistoryEntity;",
         "suggestions",
         "typeaheadResults",
         "onSubmit",
         "onSuggestionClick",
         "onHistoryClick",
         "onHistoryRemove",
         "onHistoryClear",
         "onTypeaheadLongPress",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "topPadding",
         "Landroidx/compose/ui/unit/Dp;",
         "showField",
         "searchingLibrary",
         "libraryResults",
         "onLibrarySongClick",
         "sourceSwitcher",
         "Landroidx/compose/runtime/Composable;",
         "SearchScreen-lLK_IhM",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/music/bitchord/data/model/SearchFilter;Lcom/music/bitchord/data/model/Song;ZLkotlin/jvm/functions/Function1;Lcom/music/bitchord/data/model/UiState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;FZZLcom/music/bitchord/data/model/UiState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;IIIIII)V",
         "searchSections",
         "Lcom/music/bitchord/ui/screens/SearchSection;",
         "rows",
         "librarySearchResults",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "TopResultCard",
         "song",
         "onPlay",
         "onPlaylist",
         "onLongPress",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "searchSuggestions",
         "onClick",
         "onFill",
         "SuggestionRow",
         "term",
         "isQueryAction",
         "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "searchTypeaheadDropdown",
         "TypeaheadSongRow",
         "isCurrent",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;II)V",
         "recentSearches",
         "onRemove",
         "onClear",
         "RecentSearchEntityRow",
         "entity",
         "(Lcom/music/bitchord/data/model/SearchHistoryEntity;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "BrowseRow",
         "item",
         "(Lcom/music/bitchord/data/model/BrowseItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "SearchFilterTabs",
         "(Lcom/music/bitchord/data/model/SearchFilter;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "FILTER_PILL_SHAPE",
         "Landroidx/compose/foundation/shape/RoundedCornerShape;",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.kt\ncom/music/bitchord/ui/screens/SearchScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,949:1\n1128#2,6:950\n1128#2,6:958\n1128#2,6:964\n1128#2,6:970\n1128#2,6:1045\n1128#2,6:1797\n1128#2,6:1884\n1128#2,6:1890\n1128#2,6:1896\n75#3:956\n75#3:957\n87#4:976\n84#4,9:977\n87#4:1008\n84#4,9:1009\n94#4:1044\n94#4:1054\n87#4:1144\n84#4,9:1145\n87#4:1215\n84#4,9:1216\n94#4:1251\n94#4:1299\n87#4:1480\n84#4,9:1481\n94#4:1516\n87#4:1609\n84#4,9:1610\n94#4:1646\n87#4:1726\n84#4,9:1727\n94#4:1761\n81#5,6:986\n88#5,6:1001\n81#5,6:1018\n88#5,6:1033\n96#5:1043\n96#5:1053\n81#5,6:1154\n88#5,6:1169\n81#5,6:1188\n88#5,6:1203\n81#5,6:1225\n88#5,6:1240\n96#5:1250\n96#5:1255\n81#5,6:1270\n88#5,6:1285\n96#5:1294\n96#5:1298\n81#5,6:1326\n88#5,6:1341\n81#5,6:1360\n88#5,6:1375\n96#5:1385\n96#5:1390\n81#5,6:1416\n88#5,6:1431\n81#5,6:1449\n88#5,6:1464\n96#5:1477\n81#5,6:1490\n88#5,6:1505\n96#5:1515\n96#5:1519\n81#5,6:1545\n88#5,6:1560\n81#5,6:1578\n88#5,6:1593\n96#5:1606\n81#5,6:1619\n88#5,6:1634\n96#5:1645\n81#5,6:1657\n88#5,6:1672\n96#5:1682\n96#5:1686\n81#5,6:1699\n88#5,6:1714\n81#5,6:1736\n88#5,6:1751\n96#5:1760\n96#5:1764\n81#5,6:1774\n88#5,6:1789\n81#5,6:1814\n88#5,6:1829\n96#5:1838\n96#5:1843\n81#5,6:1856\n88#5,6:1871\n96#5:1880\n81#5,6:1954\n88#5,6:1969\n96#5:1979\n391#6,9:992\n400#6:1007\n391#6,9:1024\n400#6:1039\n401#6,2:1041\n401#6,2:1051\n391#6,9:1160\n400#6:1175\n391#6,9:1194\n400#6:1209\n391#6,9:1231\n400#6:1246\n401#6,2:1248\n401#6,2:1253\n391#6,9:1276\n400#6,3:1291\n401#6,2:1296\n391#6,9:1332\n400#6:1347\n391#6,9:1366\n400#6:1381\n401#6,2:1383\n401#6,2:1388\n391#6,9:1422\n400#6:1437\n391#6,9:1455\n400#6:1470\n401#6,2:1475\n391#6,9:1496\n400#6:1511\n401#6,2:1513\n401#6,2:1517\n391#6,9:1551\n400#6:1566\n391#6,9:1584\n400#6:1599\n401#6,2:1604\n391#6,9:1625\n400#6:1640\n401#6,2:1643\n391#6,9:1663\n400#6:1678\n401#6,2:1680\n401#6,2:1684\n391#6,9:1705\n400#6:1720\n391#6,9:1742\n400#6,3:1757\n401#6,2:1762\n391#6,9:1780\n400#6:1795\n391#6,9:1820\n400#6,3:1835\n401#6,2:1841\n391#6,9:1862\n400#6,3:1877\n391#6,9:1960\n400#6:1975\n401#6,2:1977\n122#7:1040\n122#7:1143\n122#7:1176\n122#7:1210\n122#7:1211\n122#7:1212\n122#7:1213\n122#7:1214\n122#7:1247\n122#7:1252\n122#7:1257\n122#7:1258\n122#7:1313\n122#7:1314\n122#7:1315\n122#7:1348\n122#7:1349\n122#7:1350\n122#7:1382\n122#7:1387\n122#7:1405\n122#7:1438\n122#7:1471\n122#7:1472\n122#7:1473\n122#7:1474\n122#7:1479\n122#7:1512\n122#7:1534\n122#7:1567\n122#7:1600\n122#7:1601\n122#7:1602\n122#7:1603\n122#7:1608\n122#7:1641\n122#7:1647\n122#7:1679\n122#7:1688\n122#7:1721\n122#7:1722\n122#7:1723\n122#7:1724\n122#7:1725\n122#7:1766\n122#7:1767\n122#7:1803\n122#7:1845\n122#7:1882\n122#7:1883\n122#7:1943\n122#7:1976\n122#7:1981\n812#8,12:1055\n812#8,12:1067\n777#8:1079\n873#8,2:1080\n812#8,12:1082\n777#8:1094\n873#8,2:1095\n812#8,12:1097\n777#8:1109\n873#8,2:1110\n812#8,12:1112\n777#8:1124\n873#8,2:1125\n777#8:1127\n873#8,2:1128\n2068#8:1796\n2069#8:1840\n1795#8,10:1902\n2068#8:1912\n2069#8:1914\n1805#8:1915\n812#8,12:1916\n2068#8:1928\n2069#8:1942\n204#9,13:1130\n204#9,13:1300\n168#9,13:1392\n168#9,13:1521\n204#9,13:1929\n99#10:1177\n95#10,10:1178\n106#10:1256\n99#10:1259\n95#10,10:1260\n106#10:1295\n99#10:1316\n96#10,9:1317\n106#10:1391\n99#10:1406\n96#10,9:1407\n106#10:1520\n99#10:1535\n96#10,9:1536\n106#10:1687\n99#10:1689\n96#10,9:1690\n106#10:1765\n99#10,6:1768\n106#10:1844\n99#10:1944\n96#10,9:1945\n106#10:1980\n70#11:1351\n68#11,8:1352\n77#11:1386\n70#11:1439\n67#11,9:1440\n77#11:1478\n70#11:1568\n67#11,9:1569\n77#11:1607\n70#11:1648\n68#11,8:1649\n77#11:1683\n70#11:1804\n67#11,9:1805\n77#11:1839\n70#11:1846\n67#11,9:1847\n77#11:1881\n1#12:1642\n1#12:1913\n*S KotlinDebug\n*F\n+ 1 SearchScreen.kt\ncom/music/bitchord/ui/screens/SearchScreenKt\n*L\n158#1:950,6\n163#1:958,6\n173#1:964,6\n186#1:970,6\n241#1:1045,6\n929#1:1797,6\n303#1:1884,6\n304#1:1890,6\n305#1:1896,6\n159#1:956\n160#1:957\n195#1:976\n195#1:977,9\n202#1:1008\n202#1:1009,9\n202#1:1044\n195#1:1054\n457#1:1144\n457#1:1145,9\n486#1:1215\n486#1:1216,9\n486#1:1251\n457#1:1299\n714#1:1480\n714#1:1481,9\n714#1:1516\n817#1:1609\n817#1:1610,9\n817#1:1646\n882#1:1726\n882#1:1727,9\n882#1:1761\n195#1:986,6\n195#1:1001,6\n202#1:1018,6\n202#1:1033,6\n202#1:1043\n195#1:1053\n457#1:1154,6\n457#1:1169,6\n470#1:1188,6\n470#1:1203,6\n486#1:1225,6\n486#1:1240,6\n486#1:1250\n470#1:1255\n510#1:1270,6\n510#1:1285,6\n510#1:1294\n457#1:1298\n575#1:1326,6\n575#1:1341,6\n606#1:1360,6\n606#1:1375,6\n606#1:1385\n575#1:1390\n692#1:1416,6\n692#1:1431,6\n700#1:1449,6\n700#1:1464,6\n700#1:1477\n714#1:1490,6\n714#1:1505,6\n714#1:1515\n692#1:1519\n794#1:1545,6\n794#1:1560,6\n801#1:1578,6\n801#1:1593,6\n801#1:1606\n817#1:1619,6\n817#1:1634,6\n817#1:1645\n834#1:1657,6\n834#1:1672,6\n834#1:1682\n794#1:1686\n854#1:1699,6\n854#1:1714,6\n882#1:1736,6\n882#1:1751,6\n882#1:1760\n854#1:1764\n909#1:1774,6\n909#1:1789,6\n919#1:1814,6\n919#1:1829,6\n919#1:1838\n909#1:1843\n223#1:1856,6\n223#1:1871,6\n223#1:1880\n748#1:1954,6\n748#1:1969,6\n748#1:1979\n195#1:992,9\n195#1:1007\n202#1:1024,9\n202#1:1039\n202#1:1041,2\n195#1:1051,2\n457#1:1160,9\n457#1:1175\n470#1:1194,9\n470#1:1209\n486#1:1231,9\n486#1:1246\n486#1:1248,2\n470#1:1253,2\n510#1:1276,9\n510#1:1291,3\n457#1:1296,2\n575#1:1332,9\n575#1:1347\n606#1:1366,9\n606#1:1381\n606#1:1383,2\n575#1:1388,2\n692#1:1422,9\n692#1:1437\n700#1:1455,9\n700#1:1470\n700#1:1475,2\n714#1:1496,9\n714#1:1511\n714#1:1513,2\n692#1:1517,2\n794#1:1551,9\n794#1:1566\n801#1:1584,9\n801#1:1599\n801#1:1604,2\n817#1:1625,9\n817#1:1640\n817#1:1643,2\n834#1:1663,9\n834#1:1678\n834#1:1680,2\n794#1:1684,2\n854#1:1705,9\n854#1:1720\n882#1:1742,9\n882#1:1757,3\n854#1:1762,2\n909#1:1780,9\n909#1:1795\n919#1:1820,9\n919#1:1835,3\n909#1:1841,2\n223#1:1862,9\n223#1:1877,3\n748#1:1960,9\n748#1:1975\n748#1:1977,2\n214#1:1040\n460#1:1143\n469#1:1176\n480#1:1210\n481#1:1211\n482#1:1212\n483#1:1213\n485#1:1214\n494#1:1247\n506#1:1252\n509#1:1257\n510#1:1258\n581#1:1313\n582#1:1314\n583#1:1315\n591#1:1348\n593#1:1349\n608#1:1350\n617#1:1382\n624#1:1387\n697#1:1405\n700#1:1438\n706#1:1471\n707#1:1472\n708#1:1473\n709#1:1474\n713#1:1479\n722#1:1512\n798#1:1534\n801#1:1567\n807#1:1600\n808#1:1601\n809#1:1602\n810#1:1603\n816#1:1608\n825#1:1641\n836#1:1647\n845#1:1679\n859#1:1688\n867#1:1721\n870#1:1722\n874#1:1723\n878#1:1724\n881#1:1725\n913#1:1766\n914#1:1767\n933#1:1803\n223#1:1845\n317#1:1882\n318#1:1883\n751#1:1943\n767#1:1976\n948#1:1981\n390#1:1055,12\n391#1:1067,12\n391#1:1079\n391#1:1080,2\n392#1:1082,12\n392#1:1094\n392#1:1095,2\n393#1:1097,12\n393#1:1109\n393#1:1110,2\n394#1:1112,12\n394#1:1124\n394#1:1125,2\n395#1:1127\n395#1:1128,2\n917#1:1796\n917#1:1840\n292#1:1902,10\n292#1:1912\n292#1:1914\n292#1:1915\n298#1:1916,12\n309#1:1928\n309#1:1942\n424#1:1130,13\n552#1:1300,13\n649#1:1392,13\n771#1:1521,13\n325#1:1929,13\n470#1:1177\n470#1:1178,10\n470#1:1256\n510#1:1259\n510#1:1260,10\n510#1:1295\n575#1:1316\n575#1:1317,9\n575#1:1391\n692#1:1406\n692#1:1407,9\n692#1:1520\n794#1:1535\n794#1:1536,9\n794#1:1687\n854#1:1689\n854#1:1690,9\n854#1:1765\n909#1:1768,6\n909#1:1844\n748#1:1944\n748#1:1945,9\n748#1:1980\n606#1:1351\n606#1:1352,8\n606#1:1386\n700#1:1439\n700#1:1440,9\n700#1:1478\n801#1:1568\n801#1:1569,9\n801#1:1607\n834#1:1648\n834#1:1649,8\n834#1:1683\n919#1:1804\n919#1:1805,9\n919#1:1839\n223#1:1846\n223#1:1847,9\n223#1:1881\n292#1:1913\n*E\n"
)
public final class SearchScreenKt {
   @NotNull
   private static final RoundedCornerShape FILTER_PILL_SHAPE;

   @FunctionKeyMeta(key = 919002803, startOffset = 4466, endOffset = 18892)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void SearchScreen_lLK_IhM/* $VF was: SearchScreen-lLK_IhM */(
      @NotNull String query,
      @NotNull Function1<? super String, Unit> onQueryChange,
      @NotNull SearchFilter filter,
      @Nullable Song currentSong,
      boolean isPlaying,
      @NotNull Function1<? super SearchFilter, Unit> onFilterChange,
      @Nullable final UiState<? extends List<? extends SearchResult>> results,
      final boolean loadingMore,
      @NotNull final Function0<Unit> onLoadMore,
      @NotNull final LazyListState listState,
      final int scrollResetTrigger,
      final boolean focusRequested,
      @NotNull final Function0<Unit> onFocusHandled,
      @NotNull Function2<? super List<Song>, ? super Integer, Unit> onSongClick,
      @NotNull Function1<? super Song, Unit> onSongLongPress,
      @NotNull Function1<? super Song, Unit> onSongSwipe,
      @NotNull Function1<? super Song, Unit> onTopResultPlay,
      @NotNull Function1<? super Song, Unit> onTopResultPlaylist,
      @NotNull Function1<? super BrowseItem, Unit> onBrowseClick,
      @Nullable Function1<? super BrowseItem, Unit> onBrowseLongPress,
      @NotNull List<SearchHistoryEntity> history,
      @NotNull List<String> suggestions,
      @NotNull List<? extends SearchResult> typeaheadResults,
      @NotNull Function0<Unit> onSubmit,
      @NotNull Function1<? super String, Unit> onSuggestionClick,
      @NotNull Function1<? super SearchHistoryEntity, Unit> onHistoryClick,
      @NotNull Function1<? super String, Unit> onHistoryRemove,
      @NotNull Function0<Unit> onHistoryClear,
      @Nullable Function1<? super Song, Unit> onTypeaheadLongPress,
      @Nullable Modifier modifier,
      @NotNull PaddingValues contentPadding,
      float topPadding,
      final boolean showField,
      final boolean searchingLibrary,
      @Nullable UiState<? extends List<Song>> libraryResults,
      @Nullable Function2<? super List<Song>, ? super Integer, Unit> onLibrarySongClick,
      @Nullable Function2<? super Composer, ? super Integer, Unit> sourceSwitcher,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2,
      int $changed3,
      int var42,
      int var43
   ) {
      Intrinsics.checkNotNullParameter(query, "query");
      Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
      Intrinsics.checkNotNullParameter(filter, "filter");
      Intrinsics.checkNotNullParameter(onFilterChange, "onFilterChange");
      Intrinsics.checkNotNullParameter(onLoadMore, "onLoadMore");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(onFocusHandled, "onFocusHandled");
      Intrinsics.checkNotNullParameter(onSongClick, "onSongClick");
      Intrinsics.checkNotNullParameter(onSongLongPress, "onSongLongPress");
      Intrinsics.checkNotNullParameter(onSongSwipe, "onSongSwipe");
      Intrinsics.checkNotNullParameter(onTopResultPlay, "onTopResultPlay");
      Intrinsics.checkNotNullParameter(onTopResultPlaylist, "onTopResultPlaylist");
      Intrinsics.checkNotNullParameter(onBrowseClick, "onBrowseClick");
      Intrinsics.checkNotNullParameter(history, "history");
      Intrinsics.checkNotNullParameter(suggestions, "suggestions");
      Intrinsics.checkNotNullParameter(typeaheadResults, "typeaheadResults");
      Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
      Intrinsics.checkNotNullParameter(onSuggestionClick, "onSuggestionClick");
      Intrinsics.checkNotNullParameter(onHistoryClick, "onHistoryClick");
      Intrinsics.checkNotNullParameter(onHistoryRemove, "onHistoryRemove");
      Intrinsics.checkNotNullParameter(onHistoryClear, "onHistoryClear");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(919002803);
      ComposerKt.sourceInformation(
         $composer,
         "C(SearchScreen)N(query,onQueryChange,filter,currentSong,isPlaying,onFilterChange,results,loadingMore,onLoadMore,listState,scrollResetTrigger,focusRequested,onFocusHandled,onSongClick,onSongLongPress,onSongSwipe,onTopResultPlay,onTopResultPlaylist,onBrowseClick,onBrowseLongPress,history,suggestions,typeaheadResults,onSubmit,onSuggestionClick,onHistoryClick,onHistoryRemove,onHistoryClear,onTypeaheadLongPress,modifier,contentPadding,topPadding:c#ui.unit.Dp,showField,searchingLibrary,libraryResults,onLibrarySongClick,sourceSwitcher)157@7089L29,158@7160L7,159@7229L7,162@7403L170,162@7372L201,172@7841L69,172@7806L104,185@8660L387,185@8594L453,194@9052L9838:SearchScreen.kt#kqus16"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
      int $dirty3 = $changed3;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(query) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(filter.ordinal()) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(currentSong) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onFilterChange) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(results) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(loadingMore) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onLoadMore) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(listState) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(scrollResetTrigger) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(focusRequested) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onFocusHandled) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onSongClick) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onSongLongPress) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(onSongSwipe) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(onTopResultPlay) ? 1048576 : 524288;
      }

      if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onTopResultPlaylist) ? 8388608 : 4194304;
      }

      if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onBrowseClick) ? 67108864 : 33554432;
      }

      if ((var42 & 524288) != 0) {
         $dirty1 |= 805306368;
      } else if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changedInstance(onBrowseLongPress) ? 536870912 : 268435456;
      }

      if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changedInstance(history) ? 4 : 2;
      }

      if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changedInstance(suggestions) ? 32 : 16;
      }

      if (($changed2 & 384) == 0) {
         $dirty2 |= $composer.changedInstance(typeaheadResults) ? 256 : 128;
      }

      if (($changed2 & 3072) == 0) {
         $dirty2 |= $composer.changedInstance(onSubmit) ? 2048 : 1024;
      }

      if (($changed2 & 24576) == 0) {
         $dirty2 |= $composer.changedInstance(onSuggestionClick) ? 16384 : 8192;
      }

      if (($changed2 & 196608) == 0) {
         $dirty2 |= $composer.changedInstance(onHistoryClick) ? 131072 : 65536;
      }

      if (($changed2 & 1572864) == 0) {
         $dirty2 |= $composer.changedInstance(onHistoryRemove) ? 1048576 : 524288;
      }

      if (($changed2 & 12582912) == 0) {
         $dirty2 |= $composer.changedInstance(onHistoryClear) ? 8388608 : 4194304;
      }

      if ((var42 & 268435456) != 0) {
         $dirty2 |= 100663296;
      } else if (($changed2 & 100663296) == 0) {
         $dirty2 |= $composer.changedInstance(onTypeaheadLongPress) ? 67108864 : 33554432;
      }

      if ((var42 & 536870912) != 0) {
         $dirty2 |= 805306368;
      } else if (($changed2 & 805306368) == 0) {
         $dirty2 |= $composer.changed(modifier) ? 536870912 : 268435456;
      }

      if (($changed3 & 6) == 0) {
         $dirty3 |= $composer.changed(contentPadding) ? 4 : 2;
      }

      if (($changed3 & 48) == 0) {
         $dirty3 |= $composer.changed(topPadding) ? 32 : 16;
      }

      if ((var43 & 2) != 0) {
         $dirty3 |= 384;
      } else if (($changed3 & 384) == 0) {
         $dirty3 |= $composer.changed(showField) ? 256 : 128;
      }

      if ((var43 & 4) != 0) {
         $dirty3 |= 3072;
      } else if (($changed3 & 3072) == 0) {
         $dirty3 |= $composer.changed(searchingLibrary) ? 2048 : 1024;
      }

      if ((var43 & 8) != 0) {
         $dirty3 |= 24576;
      } else if (($changed3 & 24576) == 0) {
         $dirty3 |= $composer.changedInstance(libraryResults) ? 16384 : 8192;
      }

      if (($changed3 & 196608) == 0) {
         $dirty3 |= (var43 & 16) == 0 && $composer.changedInstance(onLibrarySongClick) ? 131072 : 65536;
      }

      if ((var43 & 32) != 0) {
         $dirty3 |= 1572864;
      } else if (($changed3 & 1572864) == 0) {
         $dirty3 |= $composer.changedInstance(sourceSwitcher) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(
         ($dirty & 306783379) != 306783378 || ($dirty1 & 306783379) != 306783378 || ($dirty2 & 306783379) != 306783378 || ($dirty3 & 599187) != 599186,
         $dirty & 1
      )) {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var43 & 16) != 0) {
               $dirty3 &= -458753;
            }
         } else {
            if ((var42 & 524288) != 0) {
               onBrowseLongPress = null;
            }

            if ((var42 & 268435456) != 0) {
               onTypeaheadLongPress = null;
            }

            if ((var42 & 536870912) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var43 & 2) != 0) {
               showField = true;
            }

            if ((var43 & 4) != 0) {
               searchingLibrary = false;
            }

            if ((var43 & 8) != 0) {
               libraryResults = null;
            }

            if ((var43 & 16) != 0) {
               onLibrarySongClick = onSongClick;
               $dirty3 &= -458753;
            }

            if ((var43 & 32) != 0) {
               sourceSwitcher = null;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(919002803, $dirty, $dirty1, "com.music.bitchord.ui.screens.SearchScreen (SearchScreen.kt:156)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1601485328, "CC(remember):SearchScreen.kt#9igjgp");
         Composer keyboardController = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = keyboardController.rememberedValue();
         int var54/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var55/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$focusRequester$1 */ = 0;
            Object value$iv = new FocusRequester();
            keyboardController.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         FocusRequester focusManager = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focusRequester = focusManager;
         CompositionLocal var124 = CompositionLocalsKt.getLocalFocusManager();
         Composer var126 = $composer;
         $i$f$cache = 0;
         it$iv = 0;
         ComposerKt.sourceInformationMarkerStart(var126, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var143 = var126.consume(var124);
         ComposerKt.sourceInformationMarkerEnd(var126);
         FocusManager focusManagerx = (FocusManager)var143;
         CompositionLocal var127 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
         Composer var132 = $composer;
         it$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(var132, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object it$ivx = var132.consume(var127);
         ComposerKt.sourceInformationMarkerEnd(var132);
         final SoftwareKeyboardController keyboardControllerx = (SoftwareKeyboardController)it$ivx;
         Boolean var180 = focusRequested;
         ComposerKt.sourceInformationMarkerStart($composer, -1601475139, "CC(remember):SearchScreen.kt#9igjgp");
         Composer var133 = $composer;
         it$iv = ($dirty1 & 112) == 32 | ($dirty3 & 896) == 256 | $composer.changed(keyboardControllerx) | ($dirty1 & 896) == 256;
         $i$f$getCurrent = 0;
         it$ivx = var133.rememberedValue();
         int var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var185;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var185 = (Function2)it$ivx;
         } else {
            Boolean var121 = var180;
            int var57/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$1 */ = 0;
            var185 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (focusRequested && showField) {
                           FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(focusRequester, 0, 1, null);
                           if (keyboardController != null) {
                              keyboardController.show();
                           }

                           onFocusHandled.invoke();
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>((boolean)$completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var180 = var121;
            Object value$iv = var185;
            var133.updateRememberedValue(value$iv);
            var185 = (Function2)value$iv;
         }

         Function2 var128 = var185;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var180, var128, $composer, 14 & $dirty1 >> 3);
         Integer var181 = scrollResetTrigger;
         ComposerKt.sourceInformationMarkerStart($composer, -1601461224, "CC(remember):SearchScreen.kt#9igjgp");
         Composer var134 = $composer;
         it$iv = ($dirty1 & 14) == 4 | ($dirty & 1879048192) == 536870912;
         $i$f$getCurrent = 0;
         it$ivx = var134.rememberedValue();
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var185 = (Function2)it$ivx;
         } else {
            Integer var178 = var181;
            int var158/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$2 */ = 0;
            var185 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (scrollResetTrigger > 0) {
                           LazyListState var10000 = listState;
                           Continuation var10003 = this;
                           this.label = 1;
                           if (LazyListState.scrollToItem$default(var10000, 0, 0, var10003, 2, null) == var2) {
                              return var2;
                           }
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
                  return new <anonymous constructor>((int)$completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var181 = var178;
            Object value$iv = var185;
            var134.updateRememberedValue(value$iv);
            var185 = (Function2)value$iv;
         }

         Function2 var129 = var185;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var181, var129, $composer, 14 & $dirty1);
         invalid$iv = !suggestions.isEmpty() && !searchingLibrary;
         boolean showTypeahead = !typeaheadResults.isEmpty() && invalid$iv;
         it$iv = new Object[]{listState, results, loadingMore, searchingLibrary};
         Object[] var182 = (Object[])it$iv;
         ComposerKt.sourceInformationMarkerStart($composer, -1601434698, "CC(remember):SearchScreen.kt#9igjgp");
         Composer var147 = $composer;
         boolean invalid$ivx = $composer.changedInstance(results)
            | ($dirty3 & 7168) == 2048
            | ($dirty & 1879048192) == 536870912
            | ($dirty & 29360128) == 8388608
            | ($dirty & 234881024) == 67108864;
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object it$ivxx = var147.rememberedValue();
         int var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var185 = (Function2)it$ivxx;
         } else {
            Object[] var179 = (Object[])it$iv;
            int var59/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$3 */ = 0;
            var185 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!(results instanceof Success) || searchingLibrary) {
                           return Unit.INSTANCE;
                        }

                        Flow var10000 = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                        FlowCollector var10001 = new FlowCollector() {
                           public final Object emit(Pair<Integer, Integer> var1, Continuation<? super Unit> $completionx) {
                              int lastVisible = ((Number)var1.component1()).intValue();
                              int total = ((Number)var1.component2()).intValue();
                              if (!loadingMore && total > 0 && lastVisible >= total - 4) {
                                 onLoadMore.invoke();
                              }

                              return Unit.INSTANCE;
                           }
                        };
                        Continuation var10002 = this;
                        this.label = 1;
                        if (var10000.collect(var10001, var10002) == var2) {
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
            var182 = var179;
            Object value$iv = var185;
            var147.updateRememberedValue(value$iv);
            var185 = (Function2)value$iv;
         }

         it$iv = var185;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var182, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)it$iv, $composer, 0);
         Modifier var142 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         Composer var157 = $composer;
         it$ivxx = 0;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var157, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var157, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3
         );
         Modifier var165 = var142;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var157;
         int $changed$iv$iv = 112 & it$ivxx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var165);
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
         int var73/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var76/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivxx >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$SearchScreen_lLK_IhM_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
         int var80/* $VF was: $i$a$-Column-SearchScreenKt$SearchScreen$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 32274683, "C201@9561L1636,240@11413L7471,236@11207L7677:SearchScreen.kt#kqus16");
         Modifier modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            Modifier.Companion, 0.0F, topPadding, 0.0F, 0.0F, 13, null
         );
         Composer $this$cache$iv = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$cache$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $this$cache$iv, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier var88 = modifier$iv;
         MeasurePolicy var89 = measurePolicy$ivx;
         Composer value$iv = $this$cache$iv;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(value$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(value$iv, 0));
         CompositionLocalMap localMap$iv$ivx = value$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(value$iv, var88);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = value$iv;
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
         int var101/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var89, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var104/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$SearchScreen_lLK_IhM_u24lambda_u244_u240 = ColumnScopeInstance.INSTANCE;
         int var108/* $VF was: $i$a$-Column-SearchScreenKt$SearchScreen$4$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1774239674, "C:SearchScreen.kt#kqus16");
         if (showField) {
            $composerxx.startReplaceGroup(-1774254803);
            ComposerKt.sourceInformation($composerxx, "203@9662L558");
            String var10004;
            if (searchingLibrary) {
               $composerxx.startReplaceGroup(-1774005315);
               ComposerKt.sourceInformation($composerxx, "209@9937L46");
               String $this$dp$iv = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_library_hint(Res.string.INSTANCE), $composerxx, 0);
               $composerxx.endReplaceGroup();
               var10004 = $this$dp$iv;
            } else {
               $composerxx.startReplaceGroup(-1773906363);
               ComposerKt.sourceInformation($composerxx, "211@10037L38");
               String var176 = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_hint(Res.string.INSTANCE), $composerxx, 0);
               $composerxx.endReplaceGroup();
               var10004 = var176;
            }

            Modifier var10005 = Modifier.Companion;
            float var10006 = CommonKt.getPAGE_GUTTER();
            float var10008 = CommonKt.getPAGE_GUTTER();
            int $this$dp$iv = 4;
            int $i$f$getDp = 0;
            SearchFieldKt.SearchField(
               query,
               onQueryChange,
               onSubmit,
               focusRequester,
               var10004,
               PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10005, var10006, 0.0F, var10008, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 2, null
               ),
               $composerxx,
               199680 | 14 & $dirty | 112 & $dirty | 896 & $dirty2 >> 3,
               0
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1773687813);
            $composerxx.endReplaceGroup();
         }

         if (sourceSwitcher != null) {
            $composerxx.startReplaceGroup(-1773634245);
            ComposerKt.sourceInformation($composerxx, "221@10496L181,217@10293L384");
            AnimatedVisibilityKt.AnimatedVisibility(
               $this$SearchScreen_lLK_IhM_u24lambda_u244_u240,
               query.length() == 0,
               null,
               EnterExitTransitionKt.fadeIn$default(null, 0.0F, 3, null)
                  .plus(EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null)),
               EnterExitTransitionKt.fadeOut$default(null, 0.0F, 3, null)
                  .plus(EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null)),
               null,
               ComposableLambdaKt.rememberComposableLambda(-794144163, true, SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$0$0, $composerxx, 54),
               $composerxx,
               1600512 | 14 & $changedxx,
               18
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1773234469);
            $composerxx.endReplaceGroup();
         }

         if (results != null && !invalid$iv && !searchingLibrary) {
            $composerxx.startReplaceGroup(-1772836615);
            ComposerKt.sourceInformation($composerxx, "232@11107L66");
            SearchFilterTabs(filter, onFilterChange, $composerxx, 14 & $dirty >> 6 | 112 & $dirty >> 12);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1772742437);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(value$iv);
         ComposerKt.sourceInformationMarkerEnd($this$cache$iv);
         modifier$iv = SizeKt.fillMaxWidth$default(
            ColumnScope.weight$default($this$SearchScreen_lLK_IhM_u24lambda_u244, Modifier.Companion, 1.0F, false, 2, null), 0.0F, 1, null
         );
         PaddingValues var170 = PaddingKt.PaddingValues_a9UjIt4$default/* $VF was: PaddingValues-a9UjIt4$default */(
            0.0F, 0.0F, 0.0F, contentPadding.calculateBottomPadding_D9Ej5fM/* $VF was: calculateBottomPadding-D9Ej5fM */(), 7, null
         );
         Modifier var183 = modifier$iv;
         LazyListState var190 = listState;
         PaddingValues var10002 = var170;
         boolean var10003 = false;
         Object var191 = null;
         Object var192 = null;
         Object var193 = null;
         boolean var10007 = false;
         Object var194 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 1386571852, "CC(remember):SearchScreen.kt#9igjgp");
         $this$cache$iv = $composerx;
         boolean invalid$ivxx = ($dirty3 & 7168) == 2048
            | ($dirty & 14) == 4
            | $composer.changedInstance(libraryResults)
            | $composer.changedInstance(currentSong)
            | ($dirty & 57344) == 16384
            | (($dirty3 & 458752 ^ 196608) > 131072 && $composer.changed(onLibrarySongClick) || ($dirty3 & 196608) == 131072)
            | ($dirty1 & 57344) == 16384
            | ($dirty1 & 458752) == 131072
            | $composer.changed(invalid$iv)
            | $composer.changedInstance(suggestions)
            | ($dirty2 & 57344) == 16384
            | $composer.changedInstance(focusManagerx)
            | ($dirty & 112) == 32
            | $composer.changed(showTypeahead)
            | $composer.changedInstance(typeaheadResults)
            | ($dirty1 & 3670016) == 1048576
            | ($dirty2 & 234881024) == 67108864
            | ($dirty1 & 234881024) == 67108864
            | $composer.changedInstance(results)
            | $composer.changedInstance(history)
            | ($dirty2 & 458752) == 131072
            | ($dirty2 & 3670016) == 1048576
            | ($dirty2 & 29360128) == 8388608
            | ($dirty & 896) == 256
            | ($dirty1 & 29360128) == 8388608
            | ($dirty1 & 7168) == 2048
            | ($dirty1 & 1879048192) == 536870912
            | ($dirty & 29360128) == 8388608;
         $i$f$Column = 0;
         measurePolicy$ivx = (MeasurePolicy)$this$cache$iv.rememberedValue();
         int var173/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object var10009;
         if (!invalid$ivxx && measurePolicy$ivx != Composer.Companion.getEmpty()) {
            var10009 = measurePolicy$ivx;
         } else {
            Object var111 = null;
            boolean var112 = false;
            Object var113 = null;
            Object var114 = null;
            Object var115 = null;
            boolean var116 = false;
            PaddingValues var117 = var170;
            LazyListState var118 = listState;
            Modifier var119 = modifier$iv;
            int var174/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$4$2 */ = 0;
            Function1 var120 = SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0;
            var183 = var119;
            var190 = var118;
            var10002 = var117;
            var10003 = var116;
            var191 = var115;
            var192 = var114;
            var193 = var113;
            var10007 = var112;
            var194 = var111;
            Object value$ivx = var120;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var10009 = value$ivx;
         }

         Function1 var171 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         LazyDslKt.LazyColumn(
            var183,
            var190,
            var10002,
            var10003,
            (Vertical)var191,
            (Horizontal)var192,
            (FlingBehavior)var193,
            var10007,
            (OverscrollEffect)var194,
            var171,
            $composerx,
            112 & $dirty >> 24,
            504
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var157);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var184 = $composer.endRestartGroup();
      if (var184 != null) {
         var184.updateScope(SearchScreenKt::SearchScreen_lLK_IhM$lambda$5);
      }
   }

   private static final List<SearchSection> searchSections(List<? extends SearchResult> rows, SearchFilter filter) {
      if (filter != SearchFilter.ALL) {
         return CollectionsKt.listOf(new SearchSection(null, rows));
      }

      SearchSection[] $this$filter$iv = new SearchSection[5];
      Iterable $i$f$filter = rows;
      String var14 = "Songs";
      byte var13 = 0;
      SearchSection[] var12 = $this$filter$iv;
      int $i$f$filterIsInstance = 0;
      Collection destination$iv$iv = $i$f$filter;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         if (element$iv$iv instanceof Track) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      List var15 = (List)destination$iv$ivx;
      List var16 = var15;
      String var17 = var14;
      var12[var13] = new SearchSection(var17, var16);
      $i$f$filter = rows;
      var14 = "Artists";
      var13 = 1;
      var12 = $this$filter$iv;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         if (element$iv$iv instanceof Browse) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      $i$f$filter = var15;
      var14 = var14;
      var13 = var13;
      var12 = var12;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         Browse it = (Browse)element$iv$iv;
         int var11/* $VF was: $i$a$-filter-SearchScreenKt$searchSections$1 */ = 0;
         if (it.getItem().getType() == BrowseType.ARTIST) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      List var18 = var15;
      String var19 = var14;
      var12[var13] = new SearchSection(var19, var18);
      $i$f$filter = rows;
      var14 = "Albums";
      var13 = 2;
      var12 = $this$filter$iv;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         if (element$iv$iv instanceof Browse) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      $i$f$filter = var15;
      var14 = var14;
      var13 = var13;
      var12 = var12;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         Browse it = (Browse)element$iv$iv;
         int var94/* $VF was: $i$a$-filter-SearchScreenKt$searchSections$2 */ = 0;
         if (it.getItem().getType() == BrowseType.ALBUM) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      List var20 = var15;
      String var21 = var14;
      var12[var13] = new SearchSection(var21, var20);
      $i$f$filter = rows;
      var14 = "Playlists";
      var13 = 3;
      var12 = $this$filter$iv;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         if (element$iv$iv instanceof Browse) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      $i$f$filter = var15;
      var14 = var14;
      var13 = var13;
      var12 = var12;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         Browse it = (Browse)element$iv$iv;
         int var95/* $VF was: $i$a$-filter-SearchScreenKt$searchSections$3 */ = 0;
         if (it.getItem().getType() == BrowseType.PLAYLIST) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      List var22 = var15;
      String var23 = var14;
      var12[var13] = new SearchSection(var23, var22);
      $i$f$filter = rows;
      var14 = "More";
      var13 = 4;
      var12 = $this$filter$iv;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         if (element$iv$iv instanceof Browse) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      $i$f$filter = var15;
      var14 = var14;
      var13 = var13;
      var12 = var12;
      $i$f$filterIsInstance = 0;
      destination$iv$iv = $i$f$filter;
      destination$iv$ivx = new ArrayList();
      $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : destination$iv$iv) {
         Browse it = (Browse)element$iv$iv;
         int var96/* $VF was: $i$a$-filter-SearchScreenKt$searchSections$4 */ = 0;
         if (it.getItem().getType() == BrowseType.OTHER) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var15 = (List)destination$iv$ivx;
      List var24 = var15;
      String var25 = var14;
      var12[var13] = new SearchSection(var25, var24);
      Iterable var26 = CollectionsKt.listOf($this$filter$iv);
      int $i$f$filterx = 0;
      Iterable var44 = var26;
      destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var44) {
         SearchSection it = (SearchSection)element$iv$iv;
         int var93/* $VF was: $i$a$-filter-SearchScreenKt$searchSections$5 */ = 0;
         if (!it.getRows().isEmpty()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<SearchSection>)destination$iv$iv;
   }

   private static final void librarySearchResults(
      LazyListScope $this$librarySearchResults,
      String query,
      UiState<? extends List<Song>> results,
      Song currentSong,
      boolean isPlaying,
      Function2<? super List<Song>, ? super Integer, Unit> onSongClick,
      Function1<? super Song, Unit> onSongLongPress,
      Function1<? super Song, Unit> onSongSwipe
   ) {
      UiState var8 = results;
      if (var8 == null) {
         LazyListScope.item$default(
            $this$librarySearchResults,
            "library:empty",
            null,
            ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$_1160046083$sharedUi/* $VF was: getLambda$-1160046083$sharedUi */(),
            2,
            null
         );
      } else if (Intrinsics.areEqual(var8, Loading.INSTANCE)) {
         SkeletonsKt.songListSkeleton$default($this$librarySearchResults, 0, "skeleton:search:library", false, 0.0F, 13, null);
      } else if (var8 instanceof Error) {
         LazyListScope.item$default(
            $this$librarySearchResults,
            "library:error",
            null,
            ComposableLambdaKt.composableLambdaInstance(-804098315, true, SearchScreenKt::librarySearchResults$lambda$0),
            2,
            null
         );
      } else {
         if (!(var8 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         if (((List)((Success)results).getData()).isEmpty()) {
            LazyListScope.item$default(
               $this$librarySearchResults,
               "library:no-match",
               null,
               ComposableLambdaKt.composableLambdaInstance(-158114181, true, SearchScreenKt::librarySearchResults$lambda$1),
               2,
               null
            );
         } else {
            List tracks = (List)((Success)results).getData();
            LazyListScope $this$itemsIndexed_u24default$iv = $this$librarySearchResults;
            List items$iv = tracks;
            Function2 key$iv = SearchScreenKt::librarySearchResults$lambda$2;
            int $i$f$itemsIndexed = 0;
            $this$itemsIndexed_u24default$iv.items(
               items$iv.size(),
               key$iv != null ? new SearchScreenKt$librarySearchResults$$inlined$itemsIndexed$default$1(key$iv, items$iv) : null,
               new SearchScreenKt$librarySearchResults$$inlined$itemsIndexed$default$2(items$iv),
               ComposableLambdaKt.composableLambdaInstance(
                  2039820996,
                  true,
                  new SearchScreenKt$librarySearchResults$$inlined$itemsIndexed$default$3(
                     items$iv, currentSong, isPlaying, onSongClick, tracks, onSongLongPress, onSongSwipe
                  )
               )
            );
         }
      }
   }

   @FunctionKeyMeta(key = 1346843291, startOffset = 22122, endOffset = 25461)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TopResultCard(
      Song song, Function0<Unit> onPlay, Function0<Unit> onPlaylist, Function0<Unit> onLongPress, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(1346843291);
      ComposerKt.sourceInformation($composer, "C(TopResultCard)N(song,onPlay,onPlaylist,onLongPress)460@22412L67,456@22246L3213:SearchScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onPlaylist) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1346843291, $dirty, -1, "com.music.bitchord.ui.screens.TopResultCard (SearchScreen.kt:455)");
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float verticalArrangement$iv = CommonKt.getPAGE_GUTTER();
         float horizontalAlignment$iv = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         float $composer$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 8;
         int $i$f$getDpx = 0;
         float var103 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         modifier$iv = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, verticalArrangement$iv, $composer$iv, horizontalAlignment$iv, var103),
               onPlay,
               onLongPress,
               false,
               false,
               $composer,
               112 & $dirty | 896 & $dirty >> 3,
               12
            ),
            onLongPress
         );
         Composer var102 = $composer;
         byte var104 = 0;
         $i$f$getDp = 0;
         ComposerKt.sourceInformationMarkerStart(
            var102, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var102, 14 & var104 >> 3 | 112 & var104 >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var102;
         int $changed$iv$iv = 112 & var104 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var104 >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$TopResultCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-SearchScreenKt$TopResultCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            593333625,
            "C464@22561L37,465@22634L10,466@22691L11,463@22536L187,468@22732L30,469@22771L1780,508@24560L30,509@24599L854:SearchScreen.kt#kqus16"
         );
         String modifier$ivx = StringResourcesKt.stringResource(String1_commonMainKt.getTop_result(Res.string.INSTANCE), $composerx, 0);
         TextStyle horizontalArrangement$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelLarge();
         long var37 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            modifier$ivx, null, var37, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, horizontalArrangement$iv, $composerx, 0, 0, 65530
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxx = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivx, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$ivx = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivxx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var60/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$TopResultCard_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Row-SearchScreenKt$TopResultCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 4289402, "C470@22837L784,484@23634L29,485@23676L691,504@24471L11,502@24380L161:SearchScreen.kt#kqus16"
         );
         String var165 = song.getThumbnailUrl();
         String $this$dp$ivxx = var165 != null ? ModelsKt.artworkAt(var165, 160) : null;
         ContentScale $i$f$getDpxxx = ContentScale.Companion.getCrop();
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 72;
         int $i$f$getDpxxxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         $this$dp$ivxxx = 10;
         $i$f$getDpxxxx = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 10;
         $i$f$getDpxxxx = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 10;
         $i$f$getDpxxxx = 0;
         Modifier horizontalAlignment$ivxx = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            $this$dp$ivxx, null, horizontalAlignment$ivxx, null, null, null, $i$f$getDpxxx, 0.0F, null, 0, false, $composerxx, 1572912, 0, 1976
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 14;
         int $i$f$getDpxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerxx, 6
         );
         Modifier var145 = RowScope.weight$default($this$TopResultCard_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var153 = $composerxx;
         $i$f$getDpxxxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var153, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivxxx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivxxx, var153, 14 & $i$f$getDpxxxx >> 3 | 112 & $i$f$getDpxxxx >> 3
         );
         Modifier modifier$iv$ivxx = var145;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var153;
         int $changed$iv$ivxx = 112 & $i$f$getDpxxxx << 3;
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
         int var85/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
         int var88/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $i$f$getDpxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$TopResultCard_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var92/* $VF was: $i$a$-Column-SearchScreenKt$TopResultCard$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxx, 1189893505, "C488@23809L10,489@23874L11,486@23722L280,493@24019L29,496@24153L10,497@24218L11,494@24065L288:SearchScreen.kt#kqus16"
         );
         String $this$dp$ivxxxxx = song.getTitle();
         TextStyle $i$f$getDpxxxxxx = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getTitleLarge();
         long var95 = MaterialTheme.INSTANCE.getColorScheme($composerxxx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */();
         int var97 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxxxxx, null, var95, 0L, null, null, null, 0L, null, null, 0L, var97, false, 2, 0, null, $i$f$getDpxxxxxx, $composerxxx, 0, 3120, 55290
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxxx = 4;
         int $i$f$getDpxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx)),
            $composerxxx,
            6
         );
         $this$dp$ivxxxxx = song.getArtist();
         $i$f$getDpxxxxxx = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodyMedium();
         var95 = MaterialTheme.INSTANCE
            .getColorScheme($composerxxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         var97 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxxxxx, null, var95, 0L, null, null, null, 0L, null, null, 0L, var97, false, 1, 0, null, $i$f$getDpxxxxxx, $composerxxx, 0, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var153);
         long var10002 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */();
         int $this$dp$ivxxxxxxx = 24;
         int $i$f$getDpxxxxxxxx = 0;
         CommonKt.RowMoreButton_MBs18nI/* $VF was: RowMoreButton-MBs18nI */(
            onLongPress, null, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx), $composerxx, 3072 | 14 & $dirty >> 9, 2
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxxxxx = 12;
         int $i$f$getDpxxxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)),
            $composerx,
            6
         );
         int $this$dp$ivxxxxxxxxx = 10;
         int $i$f$getDpxxxxxxxxxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var116 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxx));
         $composer$ivxx = $composerx;
         $changed$ivx = 48;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxxx = Modifier.Companion;
         verticalAlignment$iv = Alignment.Companion.getTop();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(var116, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
         modifier$iv$ivx = modifier$ivxxx;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         var57/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var60/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivx >> 6;
         $composerxx = $composer$ivxxx;
         $this$TopResultCard_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         var64/* $VF was: $i$a$-Row-SearchScreenKt$TopResultCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -1454471628, "C512@24810L11,512@24760L72,510@24670L365,520@25192L11,520@25142L72,518@25048L395:SearchScreen.kt#kqus16"
         );
         ButtonKt.OutlinedButton(
            onPlay,
            null,
            false,
            null,
            ButtonDefaults.INSTANCE
               .outlinedButtonColors_ro_MJ88/* $VF was: outlinedButtonColors-ro_MJ88 */(
                  0L,
                  MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */(),
                  0L,
                  0L,
                  $composerxx,
                  ButtonDefaults.$stable << 12,
                  13
               ),
            null,
            null,
            null,
            null,
            ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$_635550024$sharedUi/* $VF was: getLambda$-635550024$sharedUi */(),
            $composerxx,
            805306368 | 14 & $dirty >> 3,
            494
         );
         ButtonKt.OutlinedButton(
            onPlaylist,
            null,
            false,
            null,
            ButtonDefaults.INSTANCE
               .outlinedButtonColors_ro_MJ88/* $VF was: outlinedButtonColors-ro_MJ88 */(
                  0L,
                  MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */(),
                  0L,
                  0L,
                  $composerxx,
                  ButtonDefaults.$stable << 12,
                  13
               ),
            null,
            null,
            null,
            null,
            ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$_220908511$sharedUi/* $VF was: getLambda$-220908511$sharedUi */(),
            $composerxx,
            805306368 | 14 & $dirty >> 6,
            494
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
         ComposerKt.sourceInformationMarkerEnd(var102);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var173 = $composer.endRestartGroup();
      if (var173 != null) {
         var173.updateScope(SearchScreenKt::TopResultCard$lambda$1);
      }
   }

   private static final void searchSuggestions(
      LazyListScope $this$searchSuggestions, List<String> suggestions, Function1<? super String, Unit> onClick, Function1<? super String, Unit> onFill
   ) {
      LazyListScope.item$default(
         $this$searchSuggestions,
         "suggestions:top-inset",
         null,
         ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$_571716416$sharedUi/* $VF was: getLambda$-571716416$sharedUi */(),
         2,
         null
      );
      LazyListScope $this$itemsIndexed_u24default$iv = $this$searchSuggestions;
      List items$iv = CollectionsKt.take(CollectionsKt.drop(suggestions, 1), 3);
      Function2 key$iv = SearchScreenKt::searchSuggestions$lambda$0;
      int $i$f$itemsIndexed = 0;
      $this$itemsIndexed_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new SearchScreenKt$searchSuggestions$$inlined$itemsIndexed$default$1(key$iv, items$iv) : null,
         new SearchScreenKt$searchSuggestions$$inlined$itemsIndexed$default$2(items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996, true, new SearchScreenKt$searchSuggestions$$inlined$itemsIndexed$default$3(items$iv, onFill, onClick)
         )
      );
   }

   @FunctionKeyMeta(key = 248268019, startOffset = 27006, endOffset = 29176)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SuggestionRow(
      String term, boolean isQueryAction, Function0<Unit> onFill, Function0<Unit> onClick, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(248268019);
      ComposerKt.sourceInformation($composer, "C(SuggestionRow)N(term,isQueryAction,onFill,onClick)574@27131L2043:SearchScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(term) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isQueryAction) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onFill) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(248268019, $dirty, -1, "com.music.bitchord.ui.screens.SuggestionRow (SearchScreen.kt:573)");
         }

         Modifier modifier$iv = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, null, null, null, onClick, 15, null
         );
         float horizontalArrangement$iv = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float verticalAlignment$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 6;
         int $i$f$getDpx = 0;
         float var79 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 6;
         int $i$f$getDpxx = 0;
         float var82 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         modifier$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, horizontalArrangement$iv, var79, verticalAlignment$iv, var82);
         androidx.compose.ui.Alignment.Vertical var78 = Alignment.Companion.getCenterVertically();
         Composer var80 = $composer;
         short var83 = 384;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var80, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var78, var80, 14 & var83 >> 3 | 112 & var83 >> 3);
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var80;
         int $changed$iv$iv = 112 & var83 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var83 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$SuggestionRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-SearchScreenKt$SuggestionRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1676199345, "C589@27579L11,586@27467L196,592@27672L29,598@28077L10,599@28135L11,593@27710L576:SearchScreen.kt#kqus16"
         );
         ImageVector $this$dp$ivx = SearchKt.getSearch(Rounded.INSTANCE);
         long var36 = MaterialTheme.INSTANCE
            .getColorScheme($composerx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivxx = 22;
         int $i$f$getDpxxx = 0;
         Modifier $composer$ivx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, null, $composer$ivx, var36, $composerx, 432, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 16;
         int $i$f$getDpxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         String var103;
         if (isQueryAction) {
            $composerx.startReplaceGroup(-1439529471);
            ComposerKt.sourceInformation($composerx, "597@27986L33");
            String var97 = StringResourcesKt.stringResource(String1_commonMainKt.getSearch(Res.string.INSTANCE), $composerx, 0) + " \"" + term + "\"";
            $composerx.endReplaceGroup();
            var103 = var97;
         } else {
            $composerx.startReplaceGroup(-1439527725);
            $composerx.endReplaceGroup();
            var103 = term;
         }

         String var88 = var103;
         TextStyle var98 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         long var42 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         $this$dp$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var94 = RowScope.weight$default($this$SuggestionRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var88, var94, var42, 0L, null, null, null, 0L, null, null, 0L, $this$dp$ivxx, false, 1, 0, null, var98, $composerx, 0, 3120, 55288
         );
         if (onFill != null) {
            $composerx.startReplaceGroup(-1675393129);
            ComposerKt.sourceInformation($composerx, "605@28329L548");
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxx = 40;
            $i$f$getDpxxxx = 0;
            Modifier var90 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               false,
               null,
               null,
               null,
               onFill,
               15,
               null
            );
            Alignment var100 = Alignment.Companion.getCenter();
            Composer var96 = $composerx;
            byte var93 = 48;
            $i$f$getDpxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var96, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var100, propagateMinConstraints$iv);
            Modifier modifier$iv$ivx = var90;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var96;
            int $changed$iv$ivx = 112 & var93 << 3;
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
            int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & var93 >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$SuggestionRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
            int var66/* $VF was: $i$a$-Box-SearchScreenKt$SuggestionRow$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -891238057, "C614@28669L51,615@28763L11,612@28577L286:SearchScreen.kt#kqus16");
            ImageVector var67 = NorthWestKt.getNorthWest(Rounded.INSTANCE);
            StringResource var105 = String1_commonMainKt.getRecent_search_edit(Res.string.INSTANCE);
            Object[] var68 = new Object[]{term};
            String var69 = StringResourcesKt.stringResource(var105, var68, $composerxx, 0);
            long var70 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxx = 18;
            int $i$f$getDpxxxxx = 0;
            Modifier var74 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var67, var69, var74, var70, $composerxx, 384, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var96);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1674828960);
            ComposerKt.sourceInformation($composerx, "623@29130L28");
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxx = 40;
            $i$f$getDpxxxx = 0;
            SpacerKt.Spacer(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var80);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var108 = $composer.endRestartGroup();
      if (var108 != null) {
         var108.updateScope(SearchScreenKt::SuggestionRow$lambda$1);
      }
   }

   private static final void searchTypeaheadDropdown(
      LazyListScope $this$searchTypeaheadDropdown,
      List<? extends SearchResult> typeaheadResults,
      Function1<? super Song, Unit> onSongClick,
      Function1<? super Song, Unit> onSongLongPress,
      Function1<? super BrowseItem, Unit> onBrowseClick,
      Song currentSong,
      boolean isPlaying
   ) {
      LazyListScope.item$default(
         $this$searchTypeaheadDropdown,
         "typeahead:divider",
         null,
         ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$_422090891$sharedUi/* $VF was: getLambda$-422090891$sharedUi */(),
         2,
         null
      );
      LazyListScope $this$items_u24default$iv = $this$searchTypeaheadDropdown;
      List items$iv = typeaheadResults;
      Function1 key$iv = SearchScreenKt::searchTypeaheadDropdown$lambda$0;
      Function1 contentType$iv = SearchScreenKt$searchTypeaheadDropdown$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new SearchScreenKt$searchTypeaheadDropdown$$inlined$items$default$2(key$iv, items$iv) : null,
         new SearchScreenKt$searchTypeaheadDropdown$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new SearchScreenKt$searchTypeaheadDropdown$$inlined$items$default$4(items$iv, onSongClick, onSongLongPress, currentSong, isPlaying, onBrowseClick)
         )
      );
   }

   @FunctionKeyMeta(key = 713587887, startOffset = 31484, endOffset = 33297)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TypeaheadSongRow(
      Song song, Function0<Unit> onClick, Function0<Unit> onLongPress, boolean isCurrent, boolean isPlaying, Composer $composer, int $changed, int var7
   ) {
      $composer = $composer.startRestartGroup(713587887);
      ComposerKt.sourceInformation(
         $composer, "C(TypeaheadSongRow)N(song,onClick,onLongPress,isCurrent,isPlaying)694@31732L68,691@31658L1637:SearchScreen.kt#kqus16"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            onLongPress = null;
         }

         if ((var7 & 8) != 0) {
            isCurrent = false;
         }

         if ((var7 & 16) != 0) {
            isPlaying = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(713587887, $dirty, -1, "com.music.bitchord.ui.screens.TypeaheadSongRow (SearchScreen.kt:690)");
         }

         Modifier var10000 = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
               onClick,
               onLongPress,
               false,
               false,
               $composer,
               6 | 112 & $dirty | 896 & $dirty,
               12
            ),
            onLongPress
         );
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         Modifier var76 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var76;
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
         RowScope $this$TypeaheadSongRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-SearchScreenKt$TypeaheadSongRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -167685200, "C699@31977L565,712@32551L29,713@32589L700:SearchScreen.kt#kqus16");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 52;
         int $i$f$getDpx = 0;
         Modifier var78 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var60/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$TypeaheadSongRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Box-SearchScreenKt$TypeaheadSongRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 341615207, "C700@32017L423:SearchScreen.kt#kqus16");
         String $this$dp$ivxx = ModelsKt.artworkAt(song, 160);
         ContentScale $i$f$getDpxx = ContentScale.Companion.getCrop();
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 52;
         int $i$f$getDpxxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         Modifier var69 = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            $this$dp$ivxx, null, var69, null, null, null, $i$f$getDpxx, 0.0F, null, 0, false, $composerxx, 1572912, 0, 1976
         );
         if (isCurrent && isPlaying) {
            $composerxx.startReplaceGroup(-1374439092);
            ComposerKt.sourceInformation($composerxx, "710@32481L51");
            CommonKt.SearchPlayingBars($this$TypeaheadSongRow_u24lambda_u240_u240.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(342110121);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 14;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var80 = RowScope.weight$default($this$TypeaheadSongRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         modifier$iv$ivx = var80;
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
         var57/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var60/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         ColumnScope $this$TypeaheadSongRow_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
         var64/* $VF was: $i$a$-Box-SearchScreenKt$TypeaheadSongRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 642094098, "C716@32710L10,714@32631L294,721@32938L29,724@33095L10,725@33156L11,722@32980L299:SearchScreen.kt#kqus16"
         );
         $this$dp$ivxx = song.getTitle();
         TextStyle var113 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var130;
         if (isCurrent) {
            $composerxx.startReplaceGroup(297811286);
            $composerxx.endReplaceGroup();
            var130 = CommonKt.getPlayingAccent();
         } else {
            $composerxx.startReplaceGroup(297812725);
            ComposerKt.sourceInformation($composerxx, "717@32806L11");
            long var70 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            $composerxx.endReplaceGroup();
            var130 = var70;
         }

         long var72 = var130;
         int var74 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxx, null, var72, 0L, null, null, null, 0L, null, null, 0L, var74, false, 1, 0, null, var113, $composerxx, 0, 3120, 55290
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 2;
         int $i$f$getDpxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerxx, 6
         );
         $this$dp$ivxx = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(song.getArtist()), " · ", null, null, 0, null, null, 62, null);
         TextStyle var115 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var72 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         var74 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxx, null, var72, 0L, null, null, null, 0L, null, null, 0L, var74, false, 1, 0, null, var115, $composerxx, 0, 3120, 55290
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

      ScopeUpdateScope var132 = $composer.endRestartGroup();
      if (var132 != null) {
         var132.updateScope(SearchScreenKt::TypeaheadSongRow$lambda$1);
      }
   }

   private static final void recentSearches(
      LazyListScope $this$recentSearches,
      List<SearchHistoryEntity> history,
      Song currentSong,
      boolean isPlaying,
      Function1<? super SearchHistoryEntity, Unit> onClick,
      Function1<? super String, Unit> onRemove,
      Function0<Unit> onClear
   ) {
      LazyListScope.item$default(
         $this$recentSearches,
         "recent:header",
         null,
         ComposableLambdaKt.composableLambdaInstance(373483093, true, SearchScreenKt::recentSearches$lambda$0),
         2,
         null
      );
      LazyListScope $this$items_u24default$iv = $this$recentSearches;
      List items$iv = history;
      Function1 key$iv = SearchScreenKt::recentSearches$lambda$1;
      Function1 contentType$iv = SearchScreenKt$recentSearches$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new SearchScreenKt$recentSearches$$inlined$items$default$2(key$iv, items$iv) : null,
         new SearchScreenKt$recentSearches$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new SearchScreenKt$recentSearches$$inlined$items$default$4(items$iv, currentSong, isPlaying, onClick, onRemove)
         )
      );
   }

   @FunctionKeyMeta(key = 1358334763, startOffset = 35272, endOffset = 37628)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void RecentSearchEntityRow(
      SearchHistoryEntity entity, boolean isCurrent, boolean isPlaying, Function0<Unit> onClick, Function0<Unit> onRemove, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(1358334763);
      ComposerKt.sourceInformation($composer, "C(RecentSearchEntityRow)N(entity,isCurrent,isPlaying,onClick,onRemove)793@35439L2187:SearchScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(entity) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRemove) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1358334763, $dirty, -1, "com.music.bitchord.ui.screens.RecentSearchEntityRow (SearchScreen.kt:792)");
         }

         Modifier modifier$iv = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, null, null, null, onClick, 15, null
         );
         float horizontalArrangement$iv = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float verticalAlignment$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 6;
         int $i$f$getDpx = 0;
         float var85 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 6;
         int $i$f$getDpxx = 0;
         float var88 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         modifier$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, horizontalArrangement$iv, var85, verticalAlignment$iv, var88);
         androidx.compose.ui.Alignment.Vertical var84 = Alignment.Companion.getCenterVertically();
         Composer var86 = $composer;
         short var89 = 384;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var86, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var84, var86, 14 & var89 >> 3 | 112 & var89 >> 3);
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var86;
         int $changed$iv$iv = 112 & var89 << 3;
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
         int $changedx = 6 | 112 & var89 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$RecentSearchEntityRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-SearchScreenKt$RecentSearchEntityRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1312585776, "C800@35696L588,815@36293L29,816@36331L776,833@37116L504:SearchScreen.kt#kqus16");
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 52;
         int $i$f$getDpxxx = 0;
         Modifier var93 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var93;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         int var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$RecentSearchEntityRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Box-SearchScreenKt$RecentSearchEntityRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1010527796, "C801@35736L414:SearchScreen.kt#kqus16");
         String $this$dp$ivxx = entity.getArtworkUrl();
         ContentScale $i$f$getDpxxxx = ContentScale.Companion.getCrop();
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 52;
         int $i$f$getDpxxxxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         $this$dp$ivxxx = 8;
         $i$f$getDpxxxxx = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 8;
         $i$f$getDpxxxxx = 0;
         var10000 = SongTextKt.thumbnailBorder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         $this$dp$ivxxx = 8;
         $i$f$getDpxxxxx = 0;
         Modifier var68 = SongTextKt.thumbnailPlaceholder(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            )
         );
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            $this$dp$ivxx, null, var68, null, null, null, $i$f$getDpxxxx, 0.0F, null, 0, false, $composerxx, 1572912, 0, 1976
         );
         if (isCurrent && isPlaying) {
            $composerxx.startReplaceGroup(1010965050);
            ComposerKt.sourceInformation($composerxx, "812@36209L51");
            CommonKt.SearchPlayingBars(
               $this$RecentSearchEntityRow_u24lambda_u240_u240.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(1011044813);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 14;
         $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var95 = RowScope.weight$default($this$RecentSearchEntityRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         $composer$ivx = $composerx;
         $changed$ivx = 0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         modifier$iv$ivx = var95;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivx;
         $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var59/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivx >> 6;
         $composerxx = $composer$ivxx;
         ColumnScope $this$RecentSearchEntityRow_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
         var63/* $VF was: $i$a$-Box-SearchScreenKt$RecentSearchEntityRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -806093238, "C819@36454L10,817@36373L296,824@36682L29,827@36913L10,828@36974L11,825@36724L373:SearchScreen.kt#kqus16"
         );
         $this$dp$ivxx = entity.getTitle();
         TextStyle var159 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var184;
         if (isCurrent) {
            $composerxx.startReplaceGroup(805284882);
            $composerxx.endReplaceGroup();
            var184 = CommonKt.getPlayingAccent();
         } else {
            $composerxx.startReplaceGroup(805286321);
            ComposerKt.sourceInformation($composerxx, "820@36550L11");
            long var69 = MaterialTheme.INSTANCE
               .getColorScheme($composerxx, MaterialTheme.$stable)
               .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
            $composerxx.endReplaceGroup();
            var184 = var69;
         }

         long var71 = var184;
         int $i$f$getDpxxxxxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxx, null, var71, 0L, null, null, null, 0L, null, null, 0L, $i$f$getDpxxxxxx, false, 1, 0, null, var159, $composerxx, 0, 3120, 55290
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 2;
         int $i$f$getDpxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerxx, 6
         );
         CharSequence var161 = entity.getSubtitle();
         CharSequence var190;
         if (StringsKt.isBlank(var161)) {
            int var74/* $VF was: $i$a$-ifBlank-SearchScreenKt$RecentSearchEntityRow$1$2$1 */ = 0;
            String var75 = entity.getEntityType().name();
            Locale var186 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var187 = var75.toLowerCase(var186);
            Intrinsics.checkNotNullExpressionValue(var187, "toLowerCase(...)");
            var75 = var187;
            if (var75.length() > 0) {
               StringBuilder var188 = new StringBuilder();
               char var172 = var75.charAt(0);
               StringBuilder var76 = var188;
               int var77/* $VF was: $i$a$-replaceFirstCharWithCharSequence-SearchScreenKt$RecentSearchEntityRow$1$2$1$1 */ = 0;
               Locale var10001 = Locale.ROOT;
               Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
               StringBuilder var189 = var76.append((Object)CharsKt.uppercase(var172, var10001));
               String var173 = var75;
               byte var178 = 1;
               String var195 = var173.substring(var178);
               Intrinsics.checkNotNullExpressionValue(var195, "substring(...)");
               var190 = var189.append(var195).toString();
            } else {
               var190 = var75;
            }
         } else {
            var190 = var161;
         }

         $this$dp$ivxx = (String)var190;
         TextStyle var162 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var71 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         $i$f$getDpxxxxxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $this$dp$ivxx, null, var71, 0L, null, null, null, 0L, null, null, 0L, $i$f$getDpxxxxxx, false, 1, 0, null, var162, $composerxx, 0, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 40;
         $i$f$getDpxxx = 0;
         Modifier var97 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               RoundedCornerShapeKt.getCircleShape()
            ),
            false,
            null,
            null,
            null,
            onRemove,
            15,
            null
         );
         Alignment var102 = Alignment.Companion.getCenter();
         $composer$ivx = $composerx;
         byte var106 = 48;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         propagateMinConstraints$iv = false;
         measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var102, propagateMinConstraints$iv);
         modifier$iv$ivx = var97;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivx;
         $changed$iv$ivx = 112 & var106 << 3;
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
         var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var59/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxx = 6 | 112 & var106 >> 6;
         $composerxx = $composer$ivxx;
         $this$RecentSearchEntityRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         var63/* $VF was: $i$a$-Box-SearchScreenKt$RecentSearchEntityRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1484268839, "C842@37418L61,843@37518L11,840@37338L272:SearchScreen.kt#kqus16");
         ImageVector var158 = CloseKt.getClose(Rounded.INSTANCE);
         StringResource var192 = String1_commonMainKt.getRecent_search_remove(Res.string.INSTANCE);
         Object[] var163 = new Object[]{entity.getTitle()};
         String var167 = StringResourcesKt.stringResource(var192, var163, $composerxx, 0);
         long var78 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxx = 18;
         $i$f$getDpxxxxxx = 0;
         Modifier var176 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var158, var167, var176, var78, $composerxx, 384, 0);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var86);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var194 = $composer.endRestartGroup();
      if (var194 != null) {
         var194.updateScope(SearchScreenKt::RecentSearchEntityRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1506079049, startOffset = 37691, endOffset = 39583)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void BrowseRow(BrowseItem item, Function0<Unit> onClick, Function0<Unit> onLongPress, Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(1506079049);
      ComposerKt.sourceInformation($composer, "C(BrowseRow)N(item,onClick,onLongPress)856@37859L68,853@37785L1796:SearchScreen.kt#kqus16");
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
         $dirty |= $composer.changedInstance(onLongPress) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 4) != 0) {
            onLongPress = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1506079049, $dirty, -1, "com.music.bitchord.ui.screens.BrowseRow (SearchScreen.kt:852)");
         }

         Modifier var10000 = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
               onClick,
               onLongPress,
               false,
               false,
               $composer,
               6 | 112 & $dirty | 896 & $dirty,
               12
            ),
            onLongPress
         );
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var73 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var73;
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
         RowScope $this$BrowseRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-SearchScreenKt$BrowseRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1407299167, "C861@38104L736,880@38849L29,881@38887L688:SearchScreen.kt#kqus16");
         String modifier$iv = ModelsKt.artworkAt(item.getThumbnailUrl(), 160);
         ContentScale verticalArrangement$iv = ContentScale.Companion.getCrop();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 52;
         int $i$f$getDpx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         RoundedCornerShape var108;
         if (item.getType() == BrowseType.ARTIST) {
            var108 = RoundedCornerShapeKt.getCircleShape();
         } else {
            $this$dp$ivx = 8;
            $i$f$getDpx = 0;
            var108 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         var10000 = ClipKt.clip(var10000, var108);
         RoundedCornerShape var109;
         if (item.getType() == BrowseType.ARTIST) {
            var109 = RoundedCornerShapeKt.getCircleShape();
         } else {
            $this$dp$ivx = 8;
            $i$f$getDpx = 0;
            var109 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         var10000 = SongTextKt.thumbnailBorder(var10000, var109);
         RoundedCornerShape var110;
         if (item.getType() == BrowseType.ARTIST) {
            var110 = RoundedCornerShapeKt.getCircleShape();
         } else {
            $this$dp$ivx = 8;
            $i$f$getDpx = 0;
            var110 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         Modifier horizontalAlignment$iv = SongTextKt.thumbnailPlaceholder(var10000, var110);
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            modifier$iv, null, horizontalAlignment$iv, null, null, null, verticalArrangement$iv, 0.0F, null, 0, false, $composerx, 1572912, 0, 1976
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         Modifier var76 = RowScope.weight$default($this$BrowseRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var82 = $composerx;
         $i$f$getDpx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var82, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var82, 14 & $i$f$getDpx >> 3 | 112 & $i$f$getDpx >> 3
         );
         Modifier modifier$iv$ivx = var76;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var82;
         int $changed$iv$ivx = 112 & $i$f$getDpx << 3;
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
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $i$f$getDpx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$BrowseRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-SearchScreenKt$BrowseRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 4731448, "C884@39008L10,885@39070L11,882@38929L260,891@39381L10,892@39442L11,889@39202L363:SearchScreen.kt#kqus16"
         );
         String var63 = item.getTitle();
         TextStyle var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var65 = MaterialTheme.INSTANCE.getColorScheme($composerxx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         int it = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var63, null, var65, 0L, null, null, null, 0L, null, null, 0L, it, false, 1, 0, null, var64, $composerxx, 0, 3120, 55290
         );
         CharSequence var89 = item.getSubtitle();
         CharSequence var106;
         if (StringsKt.isBlank(var89)) {
            int var68/* $VF was: $i$a$-ifBlank-SearchScreenKt$BrowseRow$1$1$1 */ = 0;
            String var69 = item.getType().name();
            Locale var102 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var103 = var69.toLowerCase(var102);
            Intrinsics.checkNotNullExpressionValue(var103, "toLowerCase(...)");
            var69 = var103;
            if (var69.length() > 0) {
               StringBuilder var104 = new StringBuilder();
               char var92 = var69.charAt(0);
               StringBuilder var70 = var104;
               int var71/* $VF was: $i$a$-replaceFirstCharWithCharSequence-SearchScreenKt$BrowseRow$1$1$1$1 */ = 0;
               Locale var111 = Locale.ROOT;
               Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
               StringBuilder var105 = var70.append((Object)CharsKt.uppercase(var92, var111));
               String var93 = var69;
               byte var96 = 1;
               String var112 = var93.substring(var96);
               Intrinsics.checkNotNullExpressionValue(var112, "substring(...)");
               var106 = var105.append(var112).toString();
            } else {
               var106 = var69;
            }
         } else {
            var106 = var89;
         }

         var63 = (String)var106;
         var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var65 = MaterialTheme.INSTANCE
            .getColorScheme($composerxx, MaterialTheme.$stable)
            .getOnSurfaceVariant_0d7_KjU/* $VF was: getOnSurfaceVariant-0d7_KjU */();
         it = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var63, null, var65, 0L, null, null, null, 0L, null, null, 0L, it, false, 1, 0, null, var64, $composerxx, 0, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var82);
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

      ScopeUpdateScope var107 = $composer.endRestartGroup();
      if (var107 != null) {
         var107.updateScope(SearchScreenKt::BrowseRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1284041463, startOffset = 39855, endOffset = 41512)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SearchFilterTabs(SearchFilter filter, Function1<? super SearchFilter, Unit> onFilterChange, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1284041463);
      ComposerKt.sourceInformation($composer, "C(SearchFilterTabs)N(filter,onFilterChange)907@39958L17,911@40071L21,908@39980L1530:SearchScreen.kt#kqus16");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(filter.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onFilterChange) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1284041463, $dirty, -1, "com.music.bitchord.ui.screens.SearchFilterTabs (SearchScreen.kt:906)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         Modifier var10000 = ScrollKt.horizontalScroll$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null
         );
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         Modifier var84 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $i$f$getDp = 8;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var86 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         androidx.compose.ui.Alignment.Vertical var87 = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var86, var87, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var84;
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
         RowScope $this$SearchFilterTabs_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-SearchScreenKt$SearchFilterTabs$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1455742101, "C:SearchScreen.kt#kqus16");
         $composerx.startReplaceGroup(-1432432093);
         ComposerKt.sourceInformation($composerx, "*928@40938L136,918@40386L1108");
         Iterable $this$forEach$iv = SearchFilter.getEntries();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            SearchFilter entry = (SearchFilter)element$iv;
            int var39/* $VF was: $i$a$-forEach-SearchScreenKt$SearchFilterTabs$1$1 */ = 0;
            boolean selected = entry == filter;
            var10000 = ClipKt.clip(Modifier.Companion, FILTER_PILL_SHAPE);
            long var107;
            if (selected) {
               $composerx.startReplaceGroup(1498376710);
               ComposerKt.sourceInformation($composerx, "922@40557L11");
               long var41 = MaterialTheme.INSTANCE
                  .getColorScheme($composerx, MaterialTheme.$stable)
                  .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
               $composerx.endReplaceGroup();
               var107 = var41;
            } else {
               $composerx.startReplaceGroup(1498378888);
               ComposerKt.sourceInformation($composerx, "923@40625L11");
               long var88 = MaterialTheme.INSTANCE
                  .getColorScheme($composerx, MaterialTheme.$stable)
                  .getSurfaceVariant_0d7_KjU/* $VF was: getSurfaceVariant-0d7_KjU */();
               $composerx.endReplaceGroup();
               var107 = var88;
            }

            var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(var10000, var107, null, 2, null);
            boolean var108 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 1498388642, "CC(remember):SearchScreen.kt#9igjgp");
            Composer contentAlignment$iv = $composerx;
            boolean invalid$iv = $composer.changed(selected) | $composer.changed(haptics) | ($dirty & 112) == 32 | $composer.changed(entry.ordinal());
            int $i$f$cache = 0;
            Object it$iv = contentAlignment$iv.rememberedValue();
            int var47/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Object var48 = null;
               Object var49 = null;
               Object var50 = null;
               boolean var51 = false;
               Modifier var52 = var10000;
               int var53/* $VF was: $i$a$-cache-SearchScreenKt$SearchFilterTabs$1$1$1 */ = 0;
               Function0 var54 = SearchScreenKt::SearchFilterTabs$lambda$0$0$0$0;
               var10000 = var52;
               var108 = var51;
               var10002 = var50;
               var10003 = var49;
               var10004 = var48;
               Object value$iv = var54;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 modifier$iv = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var10000, var108, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, modifier$iv, 15, null
            );
            int $this$dp$ivx = 12;
            int $i$f$getDpxx = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            int $this$dp$ivxx = 6;
            int $i$f$getDpxxx = 0;
            Modifier var100 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            );
            Composer var93 = $composerx;
            it$iv = 0;
            var47/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var93, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            invalid$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
            Modifier var97 = var100;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var93;
            int $changed$iv$ivx = 112 & it$iv << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var97);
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
            int var72/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$iv >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$SearchFilterTabs_u24lambda_u240_u240_u241 = BoxScopeInstance.INSTANCE;
            int var76/* $VF was: $i$a$-Box-SearchScreenKt$SearchFilterTabs$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -1236176579, "C936@41262L10,934@41174L306:SearchScreen.kt#kqus16");
            String var77 = entry.getLabel();
            TextStyle var78 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelLarge();
            long var105;
            if (selected) {
               $composerxx.startReplaceGroup(2038338750);
               ComposerKt.sourceInformation($composerxx, "937@41341L11");
               long var79 = MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getBackground_0d7_KjU/* $VF was: getBackground-0d7_KjU */();
               $composerxx.endReplaceGroup();
               var105 = var79;
            } else {
               $composerxx.startReplaceGroup(2038340736);
               ComposerKt.sourceInformation($composerxx, "938@41403L11");
               long var101 = MaterialTheme.INSTANCE
                  .getColorScheme($composerxx, MaterialTheme.$stable)
                  .getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
               $composerxx.endReplaceGroup();
               var105 = var101;
            }

            long var81 = var105;
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var77, null, var81, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, var78, $composerxx, 0, 3072, 57338
            );
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var93);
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

      ScopeUpdateScope var106 = $composer.endRestartGroup();
      if (var106 != null) {
         var106.updateScope(SearchScreenKt::SearchFilterTabs$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -794144163, startOffset = 10496, endOffset = 10677)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SearchScreen_lLK_IhM$lambda$4$0$0(
      Function2 $sourceSwitcher, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
      ComposerKt.sourceInformation($composer, "C222@10518L141:SearchScreen.kt#kqus16");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -794144163, $changed, -1, "com.music.bitchord.ui.screens.SearchScreen.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:222)"
         );
      }

      Modifier var10000 = Modifier.Companion;
      float var10001 = CommonKt.getPAGE_GUTTER();
      float var10003 = CommonKt.getPAGE_GUTTER();
      int $this$dp$iv = 4;
      int $i$f$getDp = 0;
      Modifier var32 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
         var10000, var10001, 0.0F, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 2, null
      );
      Composer $composer$iv = $composer;
      int $changed$iv = 6;
      int $i$f$Box = 0;
      ComposerKt.sourceInformationMarkerStart(
         $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
      boolean propagateMinConstraints$iv = false;
      MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
      Modifier modifier$iv$iv = var32;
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
      int var27/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
      ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      int $changedx = 6 | 112 & $changed$iv >> 6;
      Composer $composerx = $composer$ivx;
      BoxScope $this$SearchScreen_lLK_IhM_u24lambda_u244_u240_u240_u240 = BoxScopeInstance.INSTANCE;
      int var31/* $VF was: $i$a$-Box-SearchScreenKt$SearchScreen$4$1$1$1 */ = 0;
      ComposerKt.sourceInformationMarkerStart($composerx, -426768196, "C223@10621L16:SearchScreen.kt#kqus16");
      $sourceSwitcher.invoke($composerx, 0);
      ComposerKt.sourceInformationMarkerEnd($composerx);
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

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$5$0$0(Function1 $onTopResultPlay, TopTrack $topResult) {
      $onTopResultPlay.invoke($topResult.getSong());
      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$5$1$0(Function1 $onTopResultPlaylist, TopTrack $topResult) {
      $onTopResultPlaylist.invoke($topResult.getSong());
      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$5$2$0(Function1 $onSongLongPress, TopTrack $topResult) {
      $onSongLongPress.invoke($topResult.getSong());
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1455967963, startOffset = 14993, endOffset = 15640)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$6$0$0(String $title, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C319@15473L10,320@15554L11,311@15027L583:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1455967963,
               $changed,
               -1,
               "com.music.bitchord.ui.screens.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:311)"
            );
         }

         Companion var5 = Modifier.Companion;
         float var6 = CommonKt.getPAGE_GUTTER();
         float var7 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var8 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 6;
         int $i$f$getDpx = 0;
         float var14 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         Modifier var4 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var5, var6, var8, var7, var14);
         TextStyle var12 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall();
         long var13 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface_0d7_KjU/* $VF was: getOnSurface-0d7_KjU */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            $title, var4, var13, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var12, $composer, 0, 0, 65528
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object SearchScreen_lLK_IhM$lambda$4$1$0$6$1(int index, SearchResult row) {
      Intrinsics.checkNotNullParameter(row, "row");
      SearchResult var2 = row;
      String var10000;
      if (var2 instanceof TopTrack) {
         var10000 = "top_" + ((TopTrack)row).getSong().getVideoId() + "_" + index;
      } else if (var2 instanceof Track) {
         var10000 = "track_" + ((Track)row).getSong().getVideoId() + "_" + index;
      } else {
         if (!(var2 instanceof Browse)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = "browse_" + ((Browse)row).getItem().getBrowseId() + "_" + index;
      }

      return var10000;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$0(Function1 $onSuggestionClick, FocusManager $focusManager, String term) {
      Intrinsics.checkNotNullParameter(term, "term");
      $onSuggestionClick.invoke(term);
      FocusManager.clearFocus$default($focusManager, false, 1, null);
      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$1(Function1 $onTopResultPlay, Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      $onTopResultPlay.invoke(song);
      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$2(Function1 $onBrowseClick, BrowseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      $onBrowseClick.invoke(item);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 381081354, startOffset = 13669, endOffset = 13702)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$3(UiState $results, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C288@13671L29:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               381081354, $changed, -1, "com.music.bitchord.ui.screens.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:288)"
            );
         }

         CommonKt.MessageState(((Error)$results).getMessage(), null, null, null, $composer, 0, 14);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1594906352, startOffset = 14372, endOffset = 14774)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0$5(
      TopTrack $topResult,
      Function1 $onTopResultPlay,
      Function1 $onTopResultPlaylist,
      Function1 $onSongLongPress,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C302@14513L35,303@14595L39,304@14682L35,300@14402L346:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1594906352, $changed, -1, "com.music.bitchord.ui.screens.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:300)"
            );
         }

         Song var10000 = $topResult.getSong();
         ComposerKt.sourceInformationMarkerStart($composer, 598324947, "CC(remember):SearchScreen.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onTopResultPlay) | $composer.changedInstance($topResult);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var39;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var39 = (Function0)it$iv;
         } else {
            Song var15 = var10000;
            int var13/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$4$2$1$5$1 */ = 0;
            var39 = SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$5$0$0;
            var10000 = var15;
            Object value$iv = var39;
            $this$cache$iv.updateRememberedValue(value$iv);
            var39 = (Function0)value$iv;
         }

         Function0 var7 = var39;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var39 = var7;
         ComposerKt.sourceInformationMarkerStart($composer, 598327575, "CC(remember):SearchScreen.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onTopResultPlaylist) | $composer.changedInstance($topResult);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = (Function0)it$iv;
         } else {
            Function0 var16 = var7;
            Song var35 = var10000;
            int var31/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$4$2$1$5$2 */ = 0;
            Function0 var17 = SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$5$1$0;
            var10000 = var35;
            var39 = var16;
            Object value$iv = var17;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = (Function0)value$iv;
         }

         var7 = var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10002 = var7;
         ComposerKt.sourceInformationMarkerStart($composer, 598330355, "CC(remember):SearchScreen.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onSongLongPress) | $composer.changedInstance($topResult);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            Function0 var38 = var7;
            Function0 var37 = var39;
            Song var36 = var10000;
            int var32/* $VF was: $i$a$-cache-SearchScreenKt$SearchScreen$4$2$1$5$3 */ = 0;
            Function0 var18 = SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$5$2$0;
            var10000 = var36;
            var39 = var37;
            var10002 = var38;
            Object value$iv = var18;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         var7 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         TopResultCard(var10000, var39, var10002, var7, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$4$1$0(
      boolean $searchingLibrary,
      String $query,
      UiState $libraryResults,
      Song $currentSong,
      boolean $isPlaying,
      Function2 $onLibrarySongClick,
      Function1 $onSongLongPress,
      Function1 $onSongSwipe,
      boolean $suggesting,
      List $suggestions,
      Function1 $onQueryChange,
      boolean $showTypeahead,
      List $typeaheadResults,
      Function1 $onTypeaheadLongPress,
      UiState $results,
      List $history,
      Function1 $onHistoryClick,
      Function1 $onHistoryRemove,
      Function0 $onHistoryClear,
      SearchFilter $filter,
      boolean $loadingMore,
      Function1 $onSuggestionClick,
      FocusManager $focusManager,
      Function1 $onTopResultPlay,
      Function1 $onBrowseClick,
      Function1 $onTopResultPlaylist,
      Function2 $onSongClick,
      Function1 $onBrowseLongPress,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if ($searchingLibrary) {
         librarySearchResults(
            $this$LazyColumn, StringsKt.trim($query).toString(), $libraryResults, $currentSong, $isPlaying, $onLibrarySongClick, $onSongLongPress, $onSongSwipe
         );
      } else if ($suggesting) {
         searchSuggestions($this$LazyColumn, $suggestions, SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$0, $onQueryChange);
         if ($showTypeahead) {
            searchTypeaheadDropdown(
               $this$LazyColumn,
               $typeaheadResults,
               SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$1,
               $onTypeaheadLongPress,
               SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$2,
               $currentSong,
               $isPlaying
            );
         }
      } else if ($results == null) {
         if ($history.isEmpty()) {
            LazyListScope.item$default($this$LazyColumn, null, null, ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$911313037$sharedUi(), 3, null);
         } else {
            recentSearches($this$LazyColumn, $history, $currentSong, $isPlaying, $onHistoryClick, $onHistoryRemove, $onHistoryClear);
         }
      } else if ($results instanceof Loading) {
         SkeletonsKt.songListSkeleton$default($this$LazyColumn, 0, null, $filter == SearchFilter.ARTISTS, 0.0F, 11, null);
      } else if ($results instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(381081354, true, SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$3),
            3,
            null
         );
      } else if ($results instanceof Success) {
         Iterable topResult = (Iterable)((Success)$results).getData();
         int $i$f$mapNotNull = 0;
         Iterable $i$f$forEach = topResult;
         var destination$iv$iv = new ArrayList();
         int $i$f$mapNotNullTo = 0;
         Iterable $this$forEach$iv$iv$iv = $i$f$forEach;
         int $i$f$forEachx = 0;

         for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Object element$iv$iv = element$iv$iv$iv;
            int var40/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
            SearchResult row = (SearchResult)element$iv$iv;
            int var42/* $VF was: $i$a$-mapNotNull-SearchScreenKt$SearchScreen$4$2$1$tracks$1 */ = 0;
            SearchResult var43 = row;
            Song var10000 = var43 instanceof TopTrack
               ? ((TopTrack)row).getSong()
               : (var43 instanceof Track ? ((Track)row).getSong() : (var43 instanceof Browse ? null : null));
            if (var10000 != null) {
               Object it$iv$iv = var10000;
               int var45/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         List tracks = (List)destination$iv$iv;
         Iterable $this$filterIsInstance$iv = (Iterable)((Success)$results).getData();
         int $i$f$filterIsInstance = 0;
         Iterable var51 = $this$filterIsInstance$iv;
         var destination$iv$ivx = new ArrayList();
         int $i$f$filterIsInstanceTo = 0;

         for (Object element$iv$iv : var51) {
            if (element$iv$iv instanceof TopTrack) {
               destination$iv$ivx.add(element$iv$iv);
            }
         }

         TopTrack topResultx = CollectionsKt.firstOrNull((List<? extends TopTrack>)destination$iv$ivx);
         if ($filter == SearchFilter.ALL && topResultx != null) {
            LazyListScope.item$default(
               $this$LazyColumn,
               "search:top-result:" + topResultx.getSong().getVideoId(),
               null,
               ComposableLambdaKt.composableLambdaInstance(-1594906352, true, SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$5),
               2,
               null
            );
         }

         Iterable $this$forEach$iv = searchSections((List<? extends SearchResult>)((Success)$results).getData(), $filter);
         int $i$f$forEachxx = 0;

         for (Object element$iv : $this$forEach$iv) {
            SearchSection section = (SearchSection)element$iv;
            $i$f$forEachx = 0;
            String var66 = section.getTitle();
            if (var66 != null) {
               String title = var66;
               int var62/* $VF was: $i$a$-let-SearchScreenKt$SearchScreen$4$2$1$6$1 */ = 0;
               LazyListScope.item$default(
                  $this$LazyColumn,
                  "search-section:" + title,
                  null,
                  ComposableLambdaKt.composableLambdaInstance(-1455967963, true, SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$6$0$0),
                  2,
                  null
               );
            }

            LazyListScope var63 = $this$LazyColumn;
            List var64 = section.getRows();
            Function2 var61 = SearchScreenKt::SearchScreen_lLK_IhM$lambda$4$1$0$6$1;
            int $i$f$itemsIndexed = 0;
            var63.items(
               var64.size(),
               var61 != null ? new SearchScreenKt$SearchScreen_lLK_IhM$lambda$4$1$0$6$$inlined$itemsIndexed$default$1(var61, var64) : null,
               new SearchScreenKt$SearchScreen_lLK_IhM$lambda$4$1$0$6$$inlined$itemsIndexed$default$2(var64),
               ComposableLambdaKt.composableLambdaInstance(
                  2039820996,
                  true,
                  new SearchScreenKt$SearchScreen_lLK_IhM$lambda$4$1$0$6$$inlined$itemsIndexed$default$3(
                     var64, $currentSong, $isPlaying, $onSongClick, tracks, $onSongLongPress, $onSongSwipe, $onBrowseClick, $onBrowseLongPress, section
                  )
               )
            );
         }

         if ($loadingMore) {
            SkeletonsKt.songListSkeleton$default($this$LazyColumn, 3, "skeleton:search:more", $filter == SearchFilter.ARTISTS, 0.0F, 8, null);
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit SearchScreen_lLK_IhM$lambda$5(
      String $query,
      Function1 $onQueryChange,
      SearchFilter $filter,
      Song $currentSong,
      boolean $isPlaying,
      Function1 $onFilterChange,
      UiState $results,
      boolean $loadingMore,
      Function0 $onLoadMore,
      LazyListState $listState,
      int $scrollResetTrigger,
      boolean $focusRequested,
      Function0 $onFocusHandled,
      Function2 $onSongClick,
      Function1 $onSongLongPress,
      Function1 $onSongSwipe,
      Function1 $onTopResultPlay,
      Function1 $onTopResultPlaylist,
      Function1 $onBrowseClick,
      Function1 $onBrowseLongPress,
      List $history,
      List $suggestions,
      List $typeaheadResults,
      Function0 $onSubmit,
      Function1 $onSuggestionClick,
      Function1 $onHistoryClick,
      Function1 $onHistoryRemove,
      Function0 $onHistoryClear,
      Function1 $onTypeaheadLongPress,
      Modifier $modifier,
      PaddingValues $contentPadding,
      float $topPadding,
      boolean $showField,
      boolean $searchingLibrary,
      UiState $libraryResults,
      Function2 $onLibrarySongClick,
      Function2 $sourceSwitcher,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$changed3,
      int $$default,
      int $$default1,
      Composer $composer,
      int $force
   ) {
      SearchScreen_lLK_IhM/* $VF was: SearchScreen-lLK_IhM */(
         $query,
         $onQueryChange,
         $filter,
         $currentSong,
         $isPlaying,
         $onFilterChange,
         $results,
         $loadingMore,
         $onLoadMore,
         $listState,
         $scrollResetTrigger,
         $focusRequested,
         $onFocusHandled,
         $onSongClick,
         $onSongLongPress,
         $onSongSwipe,
         $onTopResultPlay,
         $onTopResultPlaylist,
         $onBrowseClick,
         $onBrowseLongPress,
         $history,
         $suggestions,
         $typeaheadResults,
         $onSubmit,
         $onSuggestionClick,
         $onHistoryClick,
         $onHistoryRemove,
         $onHistoryClear,
         $onTypeaheadLongPress,
         $modifier,
         $contentPadding,
         $topPadding,
         $showField,
         $searchingLibrary,
         $libraryResults,
         $onLibrarySongClick,
         $sourceSwitcher,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         RecomposeScopeImplKt.updateChangedFlags($$changed3),
         $$default,
         $$default1
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -804098315, startOffset = 20666, endOffset = 20699)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit librarySearchResults$lambda$0(UiState $results, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C416@20668L29:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-804098315, $changed, -1, "com.music.bitchord.ui.screens.librarySearchResults.<anonymous> (SearchScreen.kt:416)");
         }

         CommonKt.MessageState(((Error)$results).getMessage(), null, null, null, $composer, 0, 14);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -158114181, startOffset = 20803, endOffset = 20908)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit librarySearchResults$lambda$1(String $query, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C419@20834L59,419@20821L73:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-158114181, $changed, -1, "com.music.bitchord.ui.screens.librarySearchResults.<anonymous> (SearchScreen.kt:419)");
         }

         StringResource var10000 = String1_commonMainKt.getSearch_library_no_results(Res.string.INSTANCE);
         Object[] var4 = new Object[]{$query};
         CommonKt.MessageState(StringResourcesKt.stringResource(var10000, var4, $composer, 0), null, null, null, $composer, 0, 14);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object librarySearchResults$lambda$2(int index, Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      return "library_" + song.getVideoId() + "_" + index;
   }

   private static final Unit TopResultCard$lambda$1(
      Song $song, Function0 $onPlay, Function0 $onPlaylist, Function0 $onLongPress, int $$changed, Composer $composer, int $force
   ) {
      TopResultCard($song, $onPlay, $onPlaylist, $onLongPress, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Object searchSuggestions$lambda$0(int var0, String term) {
      Intrinsics.checkNotNullParameter(term, "term");
      return "suggest:" + term;
   }

   private static final Unit SuggestionRow$lambda$1(
      String $term, boolean $isQueryAction, Function0 $onFill, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      SuggestionRow($term, $isQueryAction, $onFill, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Object searchTypeaheadDropdown$lambda$0(SearchResult result) {
      Intrinsics.checkNotNullParameter(result, "result");
      SearchResult var1 = result;
      String var10000;
      if (var1 instanceof Track) {
         var10000 = "ta:track:" + ((Track)result).getSong().getVideoId();
      } else if (var1 instanceof Browse) {
         var10000 = "ta:browse:" + ((Browse)result).getItem().getBrowseId();
      } else {
         if (!(var1 instanceof TopTrack)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = "ta:top:" + ((TopTrack)result).getSong().getVideoId();
      }

      return var10000;
   }

   private static final Unit TypeaheadSongRow$lambda$1(
      Song $song,
      Function0 $onClick,
      Function0 $onLongPress,
      boolean $isCurrent,
      boolean $isPlaying,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      TypeaheadSongRow($song, $onClick, $onLongPress, $isCurrent, $isPlaying, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 373483093, startOffset = 33785, endOffset = 34720)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit recentSearches$lambda$0(Function0 $onClear, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C747@33795L919:SearchScreen.kt#kqus16");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(373483093, $changed, -1, "com.music.bitchord.ui.screens.recentSearches.<anonymous> (SearchScreen.kt:747)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float var10001 = CommonKt.getPAGE_GUTTER();
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         Modifier var39 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         RowScope $this$recentSearches_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-SearchScreenKt$recentSearches$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -637226428,
            "C754@34047L42,755@34129L10,756@34194L11,753@34018L263,760@34323L32,761@34395L10,762@34457L11,759@34294L410:SearchScreen.kt#kqus16"
         );
         String var32 = StringResourcesKt.stringResource(String1_commonMainKt.getRecent_searches(Res.string.INSTANCE), $composerx, 0);
         TextStyle var33 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getHeadlineMedium();
         long var34 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getOnBackground_0d7_KjU/* $VF was: getOnBackground-0d7_KjU */();
         Modifier var36 = RowScope.weight$default($this$recentSearches_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var32, var36, var34, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var33, $composerx, 0, 0, 65528
         );
         var32 = StringResourcesKt.stringResource(String0_commonMainKt.getClear(Res.string.INSTANCE), $composerx, 0);
         var33 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         var34 = MaterialTheme.INSTANCE.getColorScheme($composerx, MaterialTheme.$stable).getPrimary_0d7_KjU/* $VF was: getPrimary-0d7_KjU */();
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), false, null, null, null, $onClear, 15, null
         );
         int $this$dp$ivx = 10;
         int $i$f$getDpx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 4;
         $i$f$getDpx = 0;
         var36 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var32, var36, var34, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var33, $composerx, 0, 0, 65528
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

   private static final Object recentSearches$lambda$1(SearchHistoryEntity it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return "recent:" + it.getId();
   }

   private static final Unit RecentSearchEntityRow$lambda$1(
      SearchHistoryEntity $entity,
      boolean $isCurrent,
      boolean $isPlaying,
      Function0 $onClick,
      Function0 $onRemove,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      RecentSearchEntityRow($entity, $isCurrent, $isPlaying, $onClick, $onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit BrowseRow$lambda$1(
      BrowseItem $item, Function0 $onClick, Function0 $onLongPress, int $$changed, int $$default, Composer $composer, int $force
   ) {
      BrowseRow($item, $onClick, $onLongPress, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit SearchFilterTabs$lambda$0$0$0$0(boolean $selected, Haptics $haptics, Function1 $onFilterChange, SearchFilter $entry) {
      if (!$selected) {
         $haptics.play(Haptic.Select);
      }

      $onFilterChange.invoke($entry);
      return Unit.INSTANCE;
   }

   private static final Unit SearchFilterTabs$lambda$1(SearchFilter $filter, Function1 $onFilterChange, int $$changed, Composer $composer, int $force) {
      SearchFilterTabs($filter, $onFilterChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 12;
      int $i$f$getDp = 0;
      FILTER_PILL_SHAPE = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
      );
   }
}
