package com.music.bitchord.desktop;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.HoverInteractionKt;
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
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.GridCells.Fixed;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.MoodGenre;
import com.music.bitchord.data.model.MoodGenreSection;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.components.LongPressOriginKt;
import com.music.bitchord.ui.components.SkeletonsKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000Ü\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a³\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010\u0019\u001aT\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0002\u001a\f\u0010\u001d\u001a\u00020\u0015*\u00020\u0007H\u0000\u001a\f\u0010\u001e\u001a\u00020\u0015*\u00020\u0007H\u0000\u001a\f\u0010\u001f\u001a\u00020\u0015*\u00020\u0007H\u0002\u001a^\u0010 \u001a\u00020\u0001*\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0002\u001aS\u0010\"\u001a\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0002\u0010&\u001a6\u0010'\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020)2\u0013\b\u0002\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b+H\u0001¢\u0006\u0004\b,\u0010-\u001a\u0016\u00104\u001a\u0004\u0018\u000105*\u00020\u00072\u0006\u00106\u001a\u00020\u0015H\u0000\u001a\u001f\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u00020)H\u0000¢\u0006\u0004\b>\u0010?\u001a'\u0010@\u001a\u00020)2\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u00020)2\u0006\u0010A\u001a\u00020;H\u0000¢\u0006\u0004\bB\u0010C\u001a1\u0010D\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010E\u001a\u00020F2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0001¢\u0006\u0002\u0010H\u001a\u007f\u0010I\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00062\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00010\u00122\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\b\b\u0002\u0010N\u001a\u00020\u00152\b\b\u0002\u0010O\u001a\u00020)2\b\b\u0002\u0010P\u001a\u00020;2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0001¢\u0006\u0004\bR\u0010S\u001a3\u0010T\u001a\u00020\u00012\u0006\u0010U\u001a\u00020K2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0002\u0010W\u001a\u0087\u0001\u0010X\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010<\u001a\u0002052\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\b\b\u0002\u0010N\u001a\u00020\u00152\b\b\u0002\u0010O\u001a\u00020)2\b\b\u0002\u0010P\u001a\u00020;2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0001¢\u0006\u0004\bZ\u0010[\u001a}\u0010\\\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010<\u001a\u0002052\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\b\b\u0002\u0010N\u001a\u00020\u00152\b\b\u0002\u0010O\u001a\u00020)2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0001¢\u0006\u0004\b]\u0010^\u001aU\u0010_\u001a\u00020\u00012\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010`\u001a\u00020a2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0001¢\u0006\u0002\u0010b\u001aQ\u0010c\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\u0006\u0010<\u001a\u0002052\u0006\u0010e\u001a\u00020)2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0003¢\u0006\u0004\bf\u0010g\u001a3\u0010h\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0002\u0010i\u001aE\u0010j\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)2\u0006\u0010k\u001a\u00020/2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0004\bl\u0010m\u001aE\u0010n\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)2\u0006\u0010k\u001a\u00020/2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0004\bo\u0010m\u001a3\u0010p\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0002\u0010i\u001a=\u0010q\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0003¢\u0006\u0004\br\u0010s\u001aE\u0010t\u001a\u00020\u00012\u0006\u0010u\u001a\u00020\u00072\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010v\u001aú\u0001\u0010w\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010x\u001a\u0004\u0018\u00010\u00032\b\u0010y\u001a\u0004\u0018\u00010\u00032\b\u0010z\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\u00152\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u0016\b\u0002\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\u001c\b\u0002\u0010~\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u007f\u001a\u00020\u0015H\u0001¢\u0006\u0003\u0010\u0080\u0001\u001aH\u0010\u0081\u0001\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010x\u001a\u0004\u0018\u00010\u00032\b\u0010y\u001a\u0004\u0018\u00010\u00032\b\u0010z\u001a\u0004\u0018\u00010\u00032\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00032\u0006\u0010{\u001a\u00020\u0015H\u0003¢\u0006\u0003\u0010\u0083\u0001\u001a0\u0010\u0084\u0001\u001a\u00020\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u00032\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0003\u0010\u0088\u0001\u001a0\u0010\u0089\u0001\u001a\u00020\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u00032\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0003\u0010\u0088\u0001\u001a&\u0010\u008a\u0001\u001a\u00020\u00012\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\b\u0002\u0010\u007f\u001a\u00020\u0015H\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001aI\u0010\u008f\u0001\u001a\u00020\u0001*\u00030\u0090\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u00032\u0007\u0010\u0091\u0001\u001a\u00020/2\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\b\u0002\u0010E\u001a\u00020F2\n\b\u0002\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0003¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u009e\u0001\u0010\u0096\u0001\u001a\u00020\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u000e2\u0007\u0010\u0098\u0001\u001a\u00020\u00032\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00122\u0016\b\u0002\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\b\b\u0002\u0010\u007f\u001a\u00020\u00152\u001c\b\u0002\u0010~\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rH\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001aF\u0010\u009b\u0001\u001a\u00020\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00032\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u00152\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010E\u001a\u00020FH\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u001b\u0010 \u0001\u001a\u00020\u00032\n\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0002¢\u0006\u0003\u0010£\u0001\u001a\u001c\u0010¤\u0001\u001a\u00020\u00032\u0007\u0010¥\u0001\u001a\u00020;2\b\u0010¦\u0001\u001a\u00030¢\u0001H\u0000\u001a\u000f\u0010°\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010±\u0001\u001a5\u0010²\u0001\u001a\u00020\u00012\u000e\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030´\u00010\u00062\u0014\u0010µ\u0001\u001a\u000f\u0012\u0005\u0012\u00030´\u0001\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0003\u0010¶\u0001\u001a \u0010·\u0001\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0007\u0010¸\u0001\u001a\u00020\u0003H\u0003¢\u0006\u0003\u0010¹\u0001\u001a:\u0010º\u0001\u001a\u00020\u00012\r\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0006\u0010A\u001a\u00020;2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0003\u0010¼\u0001\u001a&\u0010½\u0001\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\t\b\u0002\u0010¾\u0001\u001a\u00020\u0015H\u0003¢\u0006\u0003\u0010¿\u0001\u001a\u0017\u0010À\u0001\u001a\u00020\u00012\u0006\u0010A\u001a\u00020;H\u0003¢\u0006\u0003\u0010Á\u0001\u001a&\u0010Â\u0001\u001a\u00020\u00012\u0007\u0010Ã\u0001\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0003\u0010Ä\u0001\u001a\u0018\u0010Å\u0001\u001a\u00020\u00012\u0007\u0010Ã\u0001\u001a\u00020\u0003H\u0003¢\u0006\u0003\u0010Æ\u0001\u001a\r\u0010Ç\u0001\u001a\u00020\u0015*\u00020\u0003H\u0000\u001a\r\u0010È\u0001\u001a\u00020\u0015*\u00020\u0003H\u0002\u001a\r\u0010É\u0001\u001a\u00020\u0015*\u00020\u0003H\u0000\u001a\u0018\u0010Ê\u0001\u001a\u00030\u008c\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0003\u0010Ë\u0001\"\u000e\u0010.\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u00100\u001a\u00020)X\u0080\u0004¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102\"\u0018\u00107\u001a\u00020)*\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u001b\u0010§\u0001\u001a\u00030\u008c\u0001X\u0080\u0004¢\u0006\r\n\u0003\u0010ª\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u000f\u0010«\u0001\u001a\u00020;X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010¬\u0001\u001a\u00020)X\u0080\u0004¢\u0006\u000b\n\u0002\u00103\u001a\u0005\b\u00ad\u0001\u00102\"\u000f\u0010®\u0001\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010¯\u0001\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006Ì\u0001²\u0006\u0018\u0010Í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030Î\u0001X\u008a\u0084\u0002²\u0006\u0013\u0010Ï\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010X\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000b\u0010Ñ\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000e\u0010Ò\u0001\u001a\u0005\u0018\u00010Ó\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000b\u0010Ô\u0001\u001a\u00020/X\u008a\u0084\u0002²\u0006\u000b\u0010Ð\u0001\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u000b\u0010Õ\u0001\u001a\u00020;X\u008a\u008e\u0002",
   d2 = {
         "DesktopAppleFeedPage",
         "",
         "title",
         "",
         "state",
         "Lcom/music/bitchord/data/model/UiState;",
         "",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "onItemClick",
         "Lkotlin/Function2;",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "onRetry",
         "Lkotlin/Function0;",
         "onItemMenu",
         "Lkotlin/Function1;",
         "onLoadMore",
         "loadingMore",
         "",
         "recentlyPlayedLoading",
         "playingRadioKey",
         "gridded",
         "(Ljava/lang/String;Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZLjava/lang/String;ZLandroidx/compose/runtime/Composer;III)V",
         "appleBrowseHomeShelves",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "shelves",
         "isApplePicksShelf",
         "isAppleMoodsShelf",
         "wearsPortrait",
         "appleBrowseNewShelves",
         "source",
         "DesktopAppleCategories",
         "Lcom/music/bitchord/data/model/MoodGenreSection;",
         "onCategoryClick",
         "Lcom/music/bitchord/data/model/MoodGenre;",
         "(Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowsePageTitle",
         "bottomPadding",
         "Landroidx/compose/ui/unit/Dp;",
         "trailing",
         "Landroidx/compose/runtime/Composable;",
         "AppleBrowsePageTitle-uFdPcIQ",
         "(Ljava/lang/String;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "APPLE_FEED_SIDEBAR",
         "",
         "AppleShelfGap",
         "getAppleShelfGap",
         "()F",
         "F",
         "feedLayout",
         "Lcom/music/bitchord/desktop/AppleFeedLayout;",
         "circles",
         "xsWidth",
         "getXsWidth",
         "(Lcom/music/bitchord/desktop/AppleFeedLayout;)F",
         "appleFeedColumns",
         "",
         "layout",
         "contentWidth",
         "appleFeedColumns-3ABfNKs",
         "(Lcom/music/bitchord/desktop/AppleFeedLayout;F)I",
         "appleFeedTileWidth",
         "columns",
         "appleFeedTileWidth-lG28NQ4",
         "(Lcom/music/bitchord/desktop/AppleFeedLayout;FI)F",
         "AppleFeedShelfHeading",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "onClick",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "AppleFeedTracksShelf",
         "lines",
         "Lcom/music/bitchord/desktop/AppleSongLine;",
         "onPlay",
         "onOpenMenu",
         "showHeading",
         "topPadding",
         "rows",
         "onOpenHeading",
         "AppleFeedTracksShelf-eHTjO5g",
         "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZFILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "AppleFeedTrackRow",
         "line",
         "onMenu",
         "(Lcom/music/bitchord/desktop/AppleSongLine;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleFeedCoverShelf",
         "items",
         "AppleFeedCoverShelf-V-95POc",
         "(Ljava/lang/String;Lcom/music/bitchord/desktop/AppleFeedLayout;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZFILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "AppleFeedCoverGrid",
         "AppleFeedCoverGrid-0vH8DBg",
         "(Ljava/lang/String;Lcom/music/bitchord/desktop/AppleFeedLayout;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "AppleFeedLazyCoverGrid",
         "gridState",
         "Landroidx/compose/foundation/lazy/grid/LazyGridState;",
         "(Ljava/util/List;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "AppleFeedCoverCell",
         "item",
         "width",
         "AppleFeedCoverCell-942rkJo",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lcom/music/bitchord/desktop/AppleFeedLayout;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "AppleFeedHorizontalRow",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleFeedArtCard",
         "aspect",
         "AppleFeedArtCard-DzVHIIc",
         "(Lcom/music/bitchord/data/model/ShelfItem;FFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleFeedCover",
         "AppleFeedCover-DzVHIIc",
         "AppleFeedMoodArt",
         "AppleFeedCircle",
         "AppleFeedCircle-uFdPcIQ",
         "(Lcom/music/bitchord/data/model/ShelfItem;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseRecentShelf",
         "shelf",
         "(Lcom/music/bitchord/data/model/HomeShelf;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleCollectionPage",
         "credit",
         "coverUrl",
         "appleId",
         "animatedCanvas",
         "onShuffle",
         "onArtistClick",
         "onAlbumByName",
         "showsAlbum",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/data/model/UiState;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/Composer;III)V",
         "AppleReleaseCover",
         "firstArtist",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V",
         "AppleReleasePlay",
         "label",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleReleaseRound",
         "AppleTrackTableHead",
         "tint",
         "Landroidx/compose/ui/graphics/Color;",
         "AppleTrackTableHead-3J-VO9M",
         "(JZLandroidx/compose/runtime/Composer;II)V",
         "AppleTrackHeading",
         "Landroidx/compose/foundation/layout/RowScope;",
         "share",
         "align",
         "Landroidx/compose/ui/text/style/TextAlign;",
         "AppleTrackHeading-RbZftIg",
         "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;FJLandroidx/compose/ui/Modifier;ILandroidx/compose/runtime/Composer;II)V",
         "AppleTrackTableRow",
         "track",
         "shelfTitle",
         "AppleTrackTableRow-lVb_Clg",
         "(Lcom/music/bitchord/data/model/ShelfItem;Ljava/lang/String;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "AppleTableLink",
         "text",
         "canOpen",
         "AppleTableLink-8V94_ZQ",
         "(Ljava/lang/String;JZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "appleTrackTime",
         "durationMs",
         "",
         "(Ljava/lang/Long;)Ljava/lang/String;",
         "appleReleaseFooter",
         "songs",
         "totalMs",
         "AppleReleaseMeta",
         "getAppleReleaseMeta",
         "()J",
         "J",
         "TRACK_REVEAL_MS",
         "TRACK_ROW_HEIGHT",
         "getTRACK_ROW_HEIGHT",
         "APPLE_ROW_WASH_ALPHA",
         "TABULAR_FIGURES",
         "AppleBrowseTrackRowSkeleton",
         "(Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseStations",
         "seeds",
         "Lcom/music/bitchord/data/model/Song;",
         "onStartStation",
         "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseCaptions",
         "subtitle",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseCategoryRow",
         "row",
         "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseShelfSkeleton",
         "landscape",
         "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V",
         "AppleBrowseCategorySkeleton",
         "(ILandroidx/compose/runtime/Composer;I)V",
         "AppleBrowseError",
         "message",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AppleBrowseEmpty",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "isAppleBrowseRecent",
         "isAppleBrowseDropped",
         "isQuietShelfTitle",
         "appleBrowseCategoryColor",
         "(Ljava/lang/String;)J",
         "desktopApp",
         "hiddenStations",
         "",
         "loadMore",
         "hovered",
         "animated",
         "canvas",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "reveal",
         "artPx"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAppleBrowsePages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleBrowsePages.kt\ncom/music/bitchord/desktop/DesktopAppleBrowsePagesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 14 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 15 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 16 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1507:1\n1128#2,3:1508\n1131#2,3:1525\n1128#2,6:1528\n1128#2,6:1534\n1128#2,6:1634\n1128#2,6:1715\n1128#2,6:1722\n1128#2,6:1948\n1128#2,6:1954\n1128#2,6:1960\n1128#2,6:1966\n1128#2,6:1972\n1128#2,6:1978\n1128#2,6:1984\n1128#2,6:1990\n1128#2,6:1996\n1128#2,6:2002\n1128#2,6:2008\n1128#2,6:2086\n1128#2,6:2200\n1128#2,6:2212\n1128#2,6:2219\n1128#2,6:2293\n1128#2,6:2308\n1128#2,6:2314\n1128#2,6:2356\n1128#2,6:2362\n1128#2,6:2517\n1128#2,6:2523\n1128#2,6:2562\n1128#2,6:2707\n1128#2,6:2715\n1128#2,6:2804\n1128#2,6:2918\n1128#2,6:2963\n1128#2,6:2970\n1128#2,6:2976\n1128#2,6:3060\n1128#2,6:3182\n1128#2,6:3188\n1128#2,6:3228\n1128#2,6:3248\n1128#2,6:3268\n1128#2,6:3370\n1795#3,10:1511\n2068#3:1521\n2069#3:1523\n1805#3:1524\n777#3:1540\n873#3,2:1541\n777#3:1543\n873#3,2:1544\n777#3:1546\n873#3,2:1547\n832#3:1549\n862#3,2:1550\n2068#3,2:1552\n2068#3,2:1554\n2068#3,2:1556\n296#3,2:1558\n2068#3,2:1560\n2077#3,3:1562\n2945#3,3:1565\n2945#3,3:1568\n2077#3,3:1572\n1739#3:2304\n1814#3,3:2305\n1544#3:2320\n1633#3,5:2321\n777#3:2326\n873#3,2:2327\n1739#3:2329\n1814#3,2:2330\n832#3:2332\n862#3,2:2333\n1816#3:2335\n777#3:2336\n873#3,2:2337\n1960#3,3:2339\n1795#3,10:2342\n2068#3:2352\n2069#3:2354\n1805#3:2355\n2068#3:2962\n2069#3:3019\n1544#3:3200\n1633#3,5:3201\n1849#3,8:3206\n2068#3:3306\n2068#3,2:3340\n2069#3:3346\n2077#3,3:3541\n1#4:1522\n1#4:1571\n1#4:2353\n1#4:2714\n122#5:1575\n122#5:1576\n122#5:1613\n122#5:1614\n122#5:1615\n122#5:1616\n122#5:1617\n122#5:1618\n122#5:1619\n122#5:1620\n122#5:1633\n122#5:1640\n122#5:1673\n122#5:1678\n122#5:1721\n122#5:1728\n122#5:1729\n122#5:1758\n122#5:1791\n122#5:1792\n122#5:1824\n122#5:1833\n122#5:1874\n122#5:1911\n122#5:2014\n122#5:2043\n122#5:2044\n122#5:2085\n122#5:2124\n122#5:2125\n122#5:2158\n122#5:2199\n122#5:2206\n122#5:2207\n122#5:2218\n122#5:2299\n122#5:2368\n122#5:2405\n122#5:2434\n122#5:2435\n122#5:2440\n122#5:2472\n122#5:2477\n122#5:2510\n122#5:2511\n122#5:2512\n127#5:2561\n122#5:2600\n122#5:2629\n122#5:2693\n122#5:2702\n122#5:2713\n122#5:2721\n122#5:2754\n122#5:2755\n122#5:2787\n122#5:2842\n122#5:2871\n122#5:2872\n122#5:2877\n122#5:2878\n122#5:2883\n122#5:2916\n122#5:2917\n122#5:2928\n122#5:2929\n122#5:2930\n122#5:2969\n122#5:3014\n122#5:3024\n122#5:3057\n122#5:3058\n122#5:3059\n122#5:3070\n122#5:3071\n122#5:3103\n122#5:3108\n122#5:3141\n122#5:3146\n122#5:3147\n122#5:3148\n122#5:3227\n122#5:3274\n122#5:3369\n122#5:3410\n122#5:3443\n122#5:3476\n122#5:3477\n122#5:3478\n122#5:3526\n122#5:3566\n122#5:3599\n122#5:3600\n122#5:3601\n122#5:3602\n122#5:3607\n122#5:3608\n99#6:1577\n96#6,9:1578\n106#6:1612\n99#6:1641\n96#6,9:1642\n106#6:1677\n99#6,6:1730\n106#6:1873\n99#6,6:2015\n106#6:2084\n99#6,6:2406\n106#6:2439\n99#6:2478\n96#6,9:2479\n106#6:2516\n99#6:2568\n96#6,9:2569\n99#6,6:2601\n106#6:2706\n106#6:2799\n99#6:2810\n96#6,9:2811\n99#6,6:2843\n106#6:2876\n106#6:2882\n99#6:2931\n97#6,8:2932\n106#6:3023\n99#6:3072\n97#6,8:3073\n106#6:3107\n99#6:3307\n95#6,10:3308\n106#6:3345\n99#6:3411\n96#6,9:3412\n99#6:3479\n97#6,8:3480\n106#6:3513\n106#6:3521\n81#7,6:1587\n88#7,6:1602\n96#7:1611\n81#7,6:1651\n88#7,6:1666\n96#7:1676\n81#7,6:1689\n88#7,6:1704\n96#7:1713\n81#7,6:1736\n88#7,6:1751\n81#7,6:1769\n88#7,6:1784\n81#7,6:1802\n88#7,6:1817\n96#7:1827\n96#7:1831\n81#7,6:1844\n88#7,6:1859\n96#7:1868\n96#7:1872\n81#7,6:1885\n88#7,6:1900\n96#7:1909\n81#7,6:1922\n88#7,6:1937\n96#7:1946\n81#7,6:2021\n88#7,6:2036\n81#7,6:2055\n88#7,6:2070\n96#7:2079\n96#7:2083\n81#7,6:2102\n88#7,6:2117\n81#7,6:2136\n88#7,6:2151\n96#7:2161\n96#7:2165\n81#7,6:2177\n88#7,6:2192\n96#7:2210\n81#7,6:2235\n88#7,6:2250\n96#7:2259\n81#7,6:2271\n88#7,6:2286\n96#7:2302\n81#7,6:2379\n88#7,6:2394\n96#7:2403\n81#7,6:2412\n88#7,6:2427\n96#7:2438\n81#7,6:2450\n88#7,6:2465\n96#7:2475\n81#7,6:2488\n88#7,6:2503\n96#7:2515\n81#7,6:2539\n88#7,6:2554\n81#7,6:2578\n88#7,6:2593\n81#7,6:2607\n88#7,6:2622\n81#7,6:2640\n88#7,6:2655\n81#7,6:2671\n88#7,6:2686\n96#7:2696\n96#7:2700\n96#7:2705\n81#7,6:2732\n88#7,6:2747\n81#7,6:2765\n88#7,6:2780\n96#7:2790\n96#7:2794\n96#7:2798\n96#7:2802\n81#7,6:2820\n88#7,6:2835\n81#7,6:2849\n88#7,6:2864\n96#7:2875\n96#7:2881\n81#7,6:2894\n88#7,6:2909\n96#7:2926\n81#7,6:2940\n88#7,6:2955\n81#7,6:2992\n88#7,6:3007\n96#7:3017\n96#7:3022\n81#7,6:3035\n88#7,6:3050\n96#7:3068\n81#7,6:3081\n88#7,6:3096\n96#7:3106\n81#7,6:3119\n88#7,6:3134\n96#7:3144\n81#7,6:3160\n88#7,6:3175\n96#7:3196\n81#7,6:3284\n88#7,6:3299\n81#7,6:3318\n88#7,6:3333\n96#7:3344\n96#7:3349\n81#7,6:3388\n88#7,6:3403\n81#7,6:3421\n88#7,6:3436\n81#7,6:3454\n88#7,6:3469\n81#7,6:3488\n88#7,6:3503\n96#7:3512\n96#7:3516\n96#7:3520\n96#7:3524\n81#7,6:3577\n88#7,6:3592\n96#7:3605\n391#8,9:1593\n400#8,3:1608\n391#8,9:1657\n400#8:1672\n401#8,2:1674\n391#8,9:1695\n400#8,3:1710\n391#8,9:1742\n400#8:1757\n391#8,9:1775\n400#8:1790\n391#8,9:1808\n400#8:1823\n401#8,2:1825\n401#8,2:1829\n391#8,9:1850\n400#8,3:1865\n401#8,2:1870\n391#8,9:1891\n400#8,3:1906\n391#8,9:1928\n400#8,3:1943\n391#8,9:2027\n400#8:2042\n391#8,9:2061\n400#8,3:2076\n401#8,2:2081\n391#8,9:2108\n400#8:2123\n391#8,9:2142\n400#8:2157\n401#8,2:2159\n401#8,2:2163\n391#8,9:2183\n400#8:2198\n401#8,2:2208\n391#8,9:2241\n400#8,3:2256\n391#8,9:2277\n400#8:2292\n401#8,2:2300\n391#8,9:2385\n400#8,3:2400\n391#8,9:2418\n400#8:2433\n401#8,2:2436\n391#8,9:2456\n400#8:2471\n401#8,2:2473\n391#8,9:2494\n400#8:2509\n401#8,2:2513\n391#8,9:2545\n400#8:2560\n391#8,9:2584\n400#8:2599\n391#8,9:2613\n400#8:2628\n391#8,9:2646\n400#8:2661\n391#8,9:2677\n400#8:2692\n401#8,2:2694\n401#8,2:2698\n401#8,2:2703\n391#8,9:2738\n400#8:2753\n391#8,9:2771\n400#8:2786\n401#8,2:2788\n401#8,2:2792\n401#8,2:2796\n401#8,2:2800\n391#8,9:2826\n400#8:2841\n391#8,9:2855\n400#8:2870\n401#8,2:2873\n401#8,2:2879\n391#8,9:2900\n400#8:2915\n401#8,2:2924\n391#8,9:2946\n400#8:2961\n391#8,9:2998\n400#8:3013\n401#8,2:3015\n401#8,2:3020\n391#8,9:3041\n400#8:3056\n401#8,2:3066\n391#8,9:3087\n400#8:3102\n401#8,2:3104\n391#8,9:3125\n400#8:3140\n401#8,2:3142\n391#8,9:3166\n400#8:3181\n401#8,2:3194\n391#8,9:3290\n400#8:3305\n391#8,9:3324\n400#8:3339\n401#8,2:3342\n401#8,2:3347\n391#8,9:3394\n400#8:3409\n391#8,9:3427\n400#8:3442\n391#8,9:3460\n400#8:3475\n391#8,9:3494\n400#8,3:3509\n401#8,2:3514\n401#8,2:3518\n401#8,2:3522\n391#8,9:3583\n400#8:3598\n401#8,2:3603\n68#9:1621\n52#9:1622\n68#9:1623\n52#9,9:1624\n49#9:3149\n49#9:3527\n87#10:1679\n84#10,9:1680\n94#10:1714\n87#10:1834\n84#10,9:1835\n94#10:1869\n87#10:1875\n84#10,9:1876\n94#10:1910\n87#10:1912\n84#10,9:1913\n94#10:1947\n87#10:2045\n84#10,9:2046\n94#10:2080\n87#10:2126\n84#10,9:2127\n94#10:2162\n87#10:2167\n84#10,9:2168\n94#10:2211\n87#10:2261\n84#10,9:2262\n94#10:2303\n87#10:2529\n84#10,9:2530\n94#10:2803\n87#10:2884\n84#10,9:2885\n94#10:2927\n87#10:3025\n84#10,9:3026\n94#10:3069\n87#10:3109\n84#10,9:3110\n94#10:3145\n87#10:3275\n85#10,8:3276\n94#10:3350\n87#10:3444\n84#10,9:3445\n94#10:3517\n87#10:3567\n84#10,9:3568\n94#10:3606\n70#11:1759\n67#11,9:1760\n70#11:1793\n68#11,8:1794\n77#11:1828\n77#11:1832\n70#11:2092\n67#11,9:2093\n77#11:2166\n70#11:2225\n67#11,9:2226\n77#11:2260\n70#11:2369\n67#11,9:2370\n77#11:2404\n70#11:2441\n68#11,8:2442\n77#11:2476\n70#11:2630\n67#11,9:2631\n70#11:2662\n68#11,8:2663\n77#11:2697\n77#11:2701\n70#11:2722\n67#11,9:2723\n70#11:2756\n68#11,8:2757\n77#11:2791\n77#11:2795\n70#11:2982\n67#11,9:2983\n77#11:3018\n70#11:3150\n67#11,9:3151\n77#11:3197\n70#11:3378\n67#11,9:3379\n77#11:3525\n85#12:3198\n85#12:3199\n85#12:3234\n85#12:3254\n85#12:3376\n85#12:3377\n85#12:3544\n85#12:3545\n85#12:3546\n85#12:3547\n85#12:3563\n117#12,2:3564\n168#13,13:3214\n168#13,13:3235\n168#13,13:3255\n168#13,13:3528\n168#13,13:3548\n561#14,18:3351\n54#15:3561\n85#16:3562\n*S KotlinDebug\n*F\n+ 1 DesktopAppleBrowsePages.kt\ncom/music/bitchord/desktop/DesktopAppleBrowsePagesKt\n*L\n89#1:1508,3\n89#1:1525,3\n98#1:1528,6\n136#1:1534,6\n393#1:1634,6\n476#1:1715,6\n480#1:1722,6\n651#1:1948,6\n652#1:1954,6\n659#1:1960,6\n660#1:1966,6\n665#1:1972,6\n666#1:1978,6\n670#1:1984,6\n671#1:1990,6\n677#1:1996,6\n678#1:2002,6\n696#1:2008,6\n745#1:2086,6\n803#1:2200,6\n838#1:2212,6\n847#1:2219,6\n868#1:2293,6\n895#1:2308,6\n896#1:2314,6\n948#1:2356,6\n1039#1:2362,6\n1146#1:2517,6\n1154#1:2523,6\n1166#1:2562,6\n1207#1:2707,6\n1221#1:2715,6\n1284#1:2804,6\n1349#1:2918,6\n1389#1:2963,6\n1396#1:2970,6\n1397#1:2976,6\n1431#1:3060,6\n125#1:3182,6\n126#1:3188,6\n256#1:3228,6\n452#1:3248,6\n547#1:3268,6\n629#1:3370,6\n90#1:1511,10\n90#1:1521\n90#1:1523\n90#1:1524\n156#1:1540\n156#1:1541,2\n157#1:1543\n157#1:1544,2\n158#1:1546\n158#1:1547,2\n159#1:1549\n159#1:1550,2\n164#1:1552,2\n169#1:1554,2\n175#1:1556,2\n185#1:1558,2\n187#1:1560,2\n197#1:1562,3\n219#1:1565,3\n220#1:1568,3\n232#1:1572,3\n894#1:2304\n894#1:2305,3\n933#1:2320\n933#1:2321,5\n933#1:2326\n933#1:2327,2\n936#1:2329\n936#1:2330,2\n936#1:2332\n936#1:2333,2\n936#1:2335\n937#1:2336\n937#1:2337,2\n940#1:2339,3\n943#1:2342,10\n943#1:2352\n943#1:2354\n943#1:2355\n1382#1:2962\n1382#1:3019\n267#1:3200\n267#1:3201,5\n267#1:3206,8\n595#1:3306\n597#1:3340,2\n595#1:3346\n1019#1:3541,3\n90#1:1522\n943#1:2353\n282#1:1575\n288#1:1576\n340#1:1613\n341#1:1614\n342#1:1615\n343#1:1616\n344#1:1617\n345#1:1618\n346#1:1619\n365#1:1620\n389#1:1633\n396#1:1640\n415#1:1673\n433#1:1678\n479#1:1721\n482#1:1728\n484#1:1729\n486#1:1758\n487#1:1791\n490#1:1792\n494#1:1824\n498#1:1833\n521#1:1874\n576#1:1911\n698#1:2014\n702#1:2043\n706#1:2044\n743#1:2085\n750#1:2124\n761#1:2125\n781#1:2158\n801#1:2199\n804#1:2206\n814#1:2207\n843#1:2218\n879#1:2299\n1052#1:2368\n1069#1:2405\n1074#1:2434\n1075#1:2435\n1083#1:2440\n1087#1:2472\n1094#1:2477\n1097#1:2510\n1098#1:2511\n1100#1:2512\n1160#1:2561\n1173#1:2600\n1175#1:2629\n1186#1:2693\n1198#1:2702\n1208#1:2713\n1236#1:2721\n1248#1:2754\n1253#1:2755\n1262#1:2787\n1335#1:2842\n1337#1:2871\n1338#1:2872\n1340#1:2877\n1341#1:2878\n1347#1:2883\n1348#1:2916\n1349#1:2917\n1369#1:2928\n1379#1:2929\n1380#1:2930\n1394#1:2969\n1415#1:3014\n1425#1:3024\n1427#1:3057\n1429#1:3058\n1431#1:3059\n1449#1:3070\n1450#1:3071\n1453#1:3103\n1460#1:3108\n1462#1:3141\n1471#1:3146\n101#1:3147\n122#1:3148\n251#1:3227\n593#1:3274\n627#1:3369\n962#1:3410\n966#1:3443\n986#1:3476\n990#1:3477\n991#1:3478\n1016#1:3526\n1433#1:3566\n1435#1:3599\n1436#1:3600\n1438#1:3601\n1439#1:3602\n315#1:3607\n1320#1:3608\n285#1:1577\n285#1:1578,9\n285#1:1612\n395#1:1641\n395#1:1642,9\n395#1:1677\n478#1:1730,6\n478#1:1873\n693#1:2015,6\n693#1:2084\n1068#1:2406,6\n1068#1:2439\n1093#1:2478\n1093#1:2479,9\n1093#1:2516\n1162#1:2568\n1162#1:2569,9\n1170#1:2601,6\n1170#1:2706\n1162#1:2799\n1328#1:2810\n1328#1:2811,9\n1332#1:2843,6\n1332#1:2876\n1328#1:2882\n1378#1:2931\n1378#1:2932,8\n1378#1:3023\n1448#1:3072\n1448#1:3073,8\n1448#1:3107\n596#1:3307\n596#1:3308,10\n596#1:3345\n961#1:3411\n961#1:3412,9\n989#1:3479\n989#1:3480,8\n989#1:3513\n961#1:3521\n285#1:1587,6\n285#1:1602,6\n285#1:1611\n395#1:1651,6\n395#1:1666,6\n395#1:1676\n440#1:1689,6\n440#1:1704,6\n440#1:1713\n478#1:1736,6\n478#1:1751,6\n486#1:1769,6\n486#1:1784,6\n489#1:1802,6\n489#1:1817,6\n489#1:1827\n486#1:1831\n498#1:1844,6\n498#1:1859,6\n498#1:1868\n478#1:1872\n528#1:1885,6\n528#1:1900,6\n528#1:1909\n580#1:1922,6\n580#1:1937,6\n580#1:1946\n693#1:2021,6\n693#1:2036,6\n706#1:2055,6\n706#1:2070,6\n706#1:2079\n693#1:2083\n742#1:2102,6\n742#1:2117,6\n761#1:2136,6\n761#1:2151,6\n761#1:2161\n742#1:2165\n795#1:2177,6\n795#1:2192,6\n795#1:2210\n842#1:2235,6\n842#1:2250,6\n842#1:2259\n863#1:2271,6\n863#1:2286,6\n863#1:2302\n1052#1:2379,6\n1052#1:2394,6\n1052#1:2403\n1068#1:2412,6\n1068#1:2427,6\n1068#1:2438\n1082#1:2450,6\n1082#1:2465,6\n1082#1:2475\n1093#1:2488,6\n1093#1:2503,6\n1093#1:2515\n1156#1:2539,6\n1156#1:2554,6\n1162#1:2578,6\n1162#1:2593,6\n1170#1:2607,6\n1170#1:2622,6\n1175#1:2640,6\n1175#1:2655,6\n1178#1:2671,6\n1178#1:2686,6\n1178#1:2696\n1175#1:2700\n1170#1:2705\n1239#1:2732,6\n1239#1:2747,6\n1252#1:2765,6\n1252#1:2780,6\n1252#1:2790\n1239#1:2794\n1162#1:2798\n1156#1:2802\n1328#1:2820,6\n1328#1:2835,6\n1332#1:2849,6\n1332#1:2864,6\n1332#1:2875\n1328#1:2881\n1347#1:2894,6\n1347#1:2909,6\n1347#1:2926\n1378#1:2940,6\n1378#1:2955,6\n1390#1:2992,6\n1390#1:3007,6\n1390#1:3017\n1378#1:3022\n1425#1:3035,6\n1425#1:3050,6\n1425#1:3068\n1448#1:3081,6\n1448#1:3096,6\n1448#1:3106\n1460#1:3119,6\n1460#1:3134,6\n1460#1:3144\n122#1:3160,6\n122#1:3175,6\n122#1:3196\n591#1:3284,6\n591#1:3299,6\n596#1:3318,6\n596#1:3333,6\n596#1:3344\n591#1:3349\n952#1:3388,6\n952#1:3403,6\n961#1:3421,6\n961#1:3436,6\n967#1:3454,6\n967#1:3469,6\n989#1:3488,6\n989#1:3503,6\n989#1:3512\n967#1:3516\n961#1:3520\n952#1:3524\n1433#1:3577,6\n1433#1:3592,6\n1433#1:3605\n285#1:1593,9\n285#1:1608,3\n395#1:1657,9\n395#1:1672\n395#1:1674,2\n440#1:1695,9\n440#1:1710,3\n478#1:1742,9\n478#1:1757\n486#1:1775,9\n486#1:1790\n489#1:1808,9\n489#1:1823\n489#1:1825,2\n486#1:1829,2\n498#1:1850,9\n498#1:1865,3\n478#1:1870,2\n528#1:1891,9\n528#1:1906,3\n580#1:1928,9\n580#1:1943,3\n693#1:2027,9\n693#1:2042\n706#1:2061,9\n706#1:2076,3\n693#1:2081,2\n742#1:2108,9\n742#1:2123\n761#1:2142,9\n761#1:2157\n761#1:2159,2\n742#1:2163,2\n795#1:2183,9\n795#1:2198\n795#1:2208,2\n842#1:2241,9\n842#1:2256,3\n863#1:2277,9\n863#1:2292\n863#1:2300,2\n1052#1:2385,9\n1052#1:2400,3\n1068#1:2418,9\n1068#1:2433\n1068#1:2436,2\n1082#1:2456,9\n1082#1:2471\n1082#1:2473,2\n1093#1:2494,9\n1093#1:2509\n1093#1:2513,2\n1156#1:2545,9\n1156#1:2560\n1162#1:2584,9\n1162#1:2599\n1170#1:2613,9\n1170#1:2628\n1175#1:2646,9\n1175#1:2661\n1178#1:2677,9\n1178#1:2692\n1178#1:2694,2\n1175#1:2698,2\n1170#1:2703,2\n1239#1:2738,9\n1239#1:2753\n1252#1:2771,9\n1252#1:2786\n1252#1:2788,2\n1239#1:2792,2\n1162#1:2796,2\n1156#1:2800,2\n1328#1:2826,9\n1328#1:2841\n1332#1:2855,9\n1332#1:2870\n1332#1:2873,2\n1328#1:2879,2\n1347#1:2900,9\n1347#1:2915\n1347#1:2924,2\n1378#1:2946,9\n1378#1:2961\n1390#1:2998,9\n1390#1:3013\n1390#1:3015,2\n1378#1:3020,2\n1425#1:3041,9\n1425#1:3056\n1425#1:3066,2\n1448#1:3087,9\n1448#1:3102\n1448#1:3104,2\n1460#1:3125,9\n1460#1:3140\n1460#1:3142,2\n122#1:3166,9\n122#1:3181\n122#1:3194,2\n591#1:3290,9\n591#1:3305\n596#1:3324,9\n596#1:3339\n596#1:3342,2\n591#1:3347,2\n952#1:3394,9\n952#1:3409\n961#1:3427,9\n961#1:3442\n967#1:3460,9\n967#1:3475\n989#1:3494,9\n989#1:3509,3\n967#1:3514,2\n961#1:3518,2\n952#1:3522,2\n1433#1:3583,9\n1433#1:3598\n1433#1:3603,2\n366#1:1621\n366#1:1622\n367#1:1623\n367#1:1624,9\n122#1:3149\n1016#1:3527\n440#1:1679\n440#1:1680,9\n440#1:1714\n498#1:1834\n498#1:1835,9\n498#1:1869\n528#1:1875\n528#1:1876,9\n528#1:1910\n580#1:1912\n580#1:1913,9\n580#1:1947\n706#1:2045\n706#1:2046,9\n706#1:2080\n761#1:2126\n761#1:2127,9\n761#1:2162\n795#1:2167\n795#1:2168,9\n795#1:2211\n863#1:2261\n863#1:2262,9\n863#1:2303\n1156#1:2529\n1156#1:2530,9\n1156#1:2803\n1347#1:2884\n1347#1:2885,9\n1347#1:2927\n1425#1:3025\n1425#1:3026,9\n1425#1:3069\n1460#1:3109\n1460#1:3110,9\n1460#1:3145\n591#1:3275\n591#1:3276,8\n591#1:3350\n967#1:3444\n967#1:3445,9\n967#1:3517\n1433#1:3567\n1433#1:3568,9\n1433#1:3606\n486#1:1759\n486#1:1760,9\n489#1:1793\n489#1:1794,8\n489#1:1828\n486#1:1832\n742#1:2092\n742#1:2093,9\n742#1:2166\n842#1:2225\n842#1:2226,9\n842#1:2260\n1052#1:2369\n1052#1:2370,9\n1052#1:2404\n1082#1:2441\n1082#1:2442,8\n1082#1:2476\n1175#1:2630\n1175#1:2631,9\n1178#1:2662\n1178#1:2663,8\n1178#1:2697\n1175#1:2701\n1239#1:2722\n1239#1:2723,9\n1252#1:2756\n1252#1:2757,8\n1252#1:2791\n1239#1:2795\n1390#1:2982\n1390#1:2983,9\n1390#1:3018\n122#1:3150\n122#1:3151,9\n122#1:3197\n952#1:3378\n952#1:3379,9\n952#1:3525\n88#1:3198\n134#1:3199\n394#1:3234\n477#1:3254\n839#1:3376\n840#1:3377\n1039#1:3544\n1147#1:3545\n1148#1:3546\n1285#1:3547\n1389#1:3563\n1389#1:3564,2\n268#1:3214,13\n453#1:3235,13\n549#1:3255,13\n1005#1:3528,13\n1350#1:3548,13\n630#1:3351,18\n1397#1:3561\n1397#1:3562\n*E\n"
)
public final class DesktopAppleBrowsePagesKt {
   private static final float APPLE_FEED_SIDEBAR = 260.0F;
   private static final float AppleShelfGap;
   private static final long AppleReleaseMeta = ColorKt.Color(4288782758L);
   private static final int TRACK_REVEAL_MS = 140;
   private static final float TRACK_ROW_HEIGHT;
   private static final float APPLE_ROW_WASH_ALPHA = 0.045F;
   @NotNull
   private static final String TABULAR_FIGURES = "tnum";

   @FunctionKeyMeta(key = -963893706, startOffset = 3033, endOffset = 6697)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleFeedPage(
      @NotNull String title,
      @NotNull UiState<? extends List<HomeShelf>> state,
      @NotNull final LazyListState listState,
      @NotNull PaddingValues contentPadding,
      @NotNull Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      @NotNull Function0<Unit> onRetry,
      @NotNull Function1<? super ShelfItem, Unit> onItemMenu,
      @Nullable Function0<Unit> onLoadMore,
      final boolean loadingMore,
      boolean recentlyPlayedLoading,
      @Nullable String playingRadioKey,
      boolean gridded,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var15
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      Intrinsics.checkNotNullParameter(onItemMenu, "onItemMenu");
      $composer = $composer.startRestartGroup(-963893706);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleFeedPage)N(title,state,listState,contentPadding,onItemClick,onRetry,onItemMenu,onLoadMore,loadingMore,recentlyPlayedLoading,playingRadioKey,gridded)87@4022L16,88@4057L220,95@4374L19,97@4443L1749,93@4282L1910,133@6213L32:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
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
         $dirty |= $composer.changed(contentPadding) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onItemMenu) ? 1048576 : 524288;
      }

      if ((var15 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onLoadMore) ? 8388608 : 4194304;
      }

      if ((var15 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(loadingMore) ? 67108864 : 33554432;
      }

      if ((var15 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(recentlyPlayedLoading) ? 536870912 : 268435456;
      }

      if ((var15 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(playingRadioKey) ? 4 : 2;
      }

      if ((var15 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(gridded) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 19) != 18, $dirty & 1)) {
         if ((var15 & 128) != 0) {
            onLoadMore = null;
         }

         if ((var15 & 256) != 0) {
            loadingMore = false;
         }

         if ((var15 & 512) != 0) {
            recentlyPlayedLoading = false;
         }

         if ((var15 & 1024) != 0) {
            playingRadioKey = null;
         }

         if ((var15 & 2048) != 0) {
            gridded = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-963893706, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopAppleFeedPage (DesktopAppleBrowsePages.kt:82)");
         }

         boolean isNew = StringsKt.equals(title, "New", true);
         State hiddenStations$delegate = SnapshotStateKt.collectAsState(DesktopRadioVisibility.INSTANCE.getHidden(), null, $composer, 0, 1);
         Map loadMore$delegate = DesktopAppleFeedPage$lambda$0(hiddenStations$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1411117458, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(state) | $composer.changed(loadMore$delegate);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var77;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var77 = it$iv;
         } else {
            int var28/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$shelves$1 */ = 0;
            List var10000 = (state instanceof Success ? (Success)state : null) != null
               ? (List)(state instanceof Success ? (Success)state : null).getData()
               : null;
            if (var10000 == null) {
               var10000 = CollectionsKt.emptyList();
            }

            Iterable value$iv = var10000;
            int $i$f$mapNotNull = 0;
            Iterable $this$mapNotNullTo$iv$iv = value$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            int $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               Object element$iv$iv = element$iv$iv$iv;
               int var39/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
               HomeShelf shelf = (HomeShelf)element$iv$iv;
               int var41/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$shelves$1$1 */ = 0;
               HomeShelf var76 = DesktopAppleBrowseClientKt.isAppleRadioShelf(shelf) ? DesktopRadioClient.INSTANCE.playableStations(shelf) : shelf;
               if (var76 != null) {
                  Object it$iv$iv = var76;
                  int var43/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            Object value$ivx = (List)destination$iv$iv;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var77 = value$ivx;
         }

         List var22 = (List)var77;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List shelves = var22;
         Modifier var78 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.DesktopPageGround($composer, 0), null, 2, null
         );
         LazyListState var10001 = listState;
         PaddingValues var10002 = contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1411131339, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = ($dirty & 14) == 4
            | $composer.changedInstance(state)
            | $composer.changed(isNew)
            | ($dirty & 458752) == 131072
            | ($dirty & 1879048192) == 536870912
            | $composer.changedInstance(shelves)
            | ($dirty & 57344) == 16384
            | ($dirty & 3670016) == 1048576
            | ($dirty1 & 14) == 4
            | ($dirty1 & 112) == 32
            | $composer.changed(hiddenStations$delegate)
            | ($dirty & 234881024) == 67108864;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var53 = null;
            boolean var52 = false;
            Object var51 = null;
            Object var50 = null;
            Object var49 = null;
            boolean var48 = false;
            PaddingValues var47 = contentPadding;
            LazyListState var46 = listState;
            Modifier var45 = var78;
            int var69/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$1 */ = 0;
            Function1 var54 = DesktopAppleBrowsePagesKt::DesktopAppleFeedPage$lambda$2$0;
            var78 = var45;
            var10001 = var46;
            var10002 = var47;
            var10003 = var48;
            var10004 = var49;
            var10005 = var50;
            var10006 = var51;
            var10007 = var52;
            var10008 = var53;
            Object value$iv = var54;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var57 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var78,
            var10001,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var57,
            $composer,
            112 & $dirty >> 3 | 896 & $dirty >> 3,
            504
         );
         final State loadMore$delegatex = SnapshotStateKt.rememberUpdatedState(onLoadMore, $composer, 14 & $dirty >> 21);
         if (onLoadMore != null && state instanceof Success) {
            $composer.startReplaceGroup(797200643);
            ComposerKt.sourceInformation($composer, "135@6351L338,135@6312L377");
            LazyListState var79 = listState;
            Boolean var81 = loadingMore;
            ComposerKt.sourceInformationMarkerStart($composer, 1411190984, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            $this$cache$iv = $composer;
            invalid$iv = ($dirty & 896) == 256 | ($dirty & 234881024) == 67108864 | $composer.changed(loadMore$delegatex);
            $i$f$cache = 0;
            it$iv = $this$cache$iv.rememberedValue();
            var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var82;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var82 = it$iv;
            } else {
               Boolean var74 = var81;
               LazyListState var73 = listState;
               int var70/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$2 */ = 0;
               Function2 var75 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           Flow var10000 = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                           FlowCollector var10001x = new FlowCollector() {
                              public final Object emit(Pair<Integer, Integer> var1, Continuation<? super Unit> $completionx) {
                                 int lastVisible = ((Number)var1.component1()).intValue();
                                 int total = ((Number)var1.component2()).intValue();
                                 if (!loadingMore && total > 0 && lastVisible >= total - 3) {
                                    Function0 var10000x = DesktopAppleBrowsePagesKt.DesktopAppleFeedPage$lambda$3(loadMore$delegate);
                                    if (var10000x != null) {
                                       var10000x.invoke();
                                    }
                                 }

                                 return Unit.INSTANCE;
                              }
                           };
                           Continuation var10002x = this;
                           this.label = 1;
                           if (var10000.collect(var10001x, var10002x) == var2) {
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
                     LazyListItemInfo var10000 = CollectionsKt.lastOrNull(layout.getVisibleItemsInfo());
                     return TuplesKt.to(var10000 != null ? var10000.getIndex() : -1, layout.getTotalItemsCount());
                  }
               });
               var79 = var73;
               var81 = var74;
               Object value$iv = var75;
               $this$cache$iv.updateRememberedValue(value$iv);
               var82 = value$iv;
            }

            Function2 var58 = (Function2)var82;
            ComposerKt.sourceInformationMarkerEnd($composer);
            EffectsKt.LaunchedEffect(var79, var81, var58, $composer, 14 & $dirty >> 6 | 112 & $dirty >> 21);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(797578316);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var80 = $composer.endRestartGroup();
      if (var80 != null) {
         var80.updateScope(DesktopAppleBrowsePagesKt::DesktopAppleFeedPage$lambda$5);
      }
   }

   private static final void appleBrowseHomeShelves(
      LazyListScope $this$appleBrowseHomeShelves,
      List<HomeShelf> shelves,
      Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemMenu,
      boolean gridded
   ) {
      Iterable $this$filter$iv = shelves;
      int $i$f$filter = 0;
      Iterable $this$filter$ivx = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filter$ivx) {
         HomeShelf it = (HomeShelf)element$iv$iv;
         int var14/* $VF was: $i$a$-filter-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$picks$1 */ = 0;
         if (isApplePicksShelf(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List picks = (List)destination$iv$iv;
      Iterable $this$filter$ivxx = shelves;
      int $i$f$filterx = 0;
      Iterable $this$filterNot$iv = $this$filter$ivxx;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterTox = 0;

      for (Object element$iv$iv : $this$filterNot$iv) {
         HomeShelf it = (HomeShelf)element$iv$iv;
         int var15/* $VF was: $i$a$-filter-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$recents$1 */ = 0;
         if (isAppleBrowseRecent(it.getTitle())) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      $this$filter$iv = (List)destination$iv$ivx;
      $this$filter$ivx = shelves;
      int $i$f$filterxx = 0;
      Iterable var33 = $this$filter$ivx;
      var destination$iv$ivxx = new ArrayList();
      int $i$f$filterToxx = 0;

      for (Object element$iv$iv : var33) {
         HomeShelf it = (HomeShelf)element$iv$iv;
         int var16/* $VF was: $i$a$-filter-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$moods$1 */ = 0;
         if (isAppleMoodsShelf(it)) {
            destination$iv$ivxx.add(element$iv$iv);
         }
      }

      List moods = (List)destination$iv$ivxx;
      $this$filterNot$iv = shelves;
      $i$f$filterTo = 0;
      Iterable var42 = $this$filterNot$iv;
      var destination$iv$ivxxx = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : var42) {
         HomeShelf it = (HomeShelf)element$iv$iv;
         int var17/* $VF was: $i$a$-filterNot-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$rest$1 */ = 0;
         if (!isApplePicksShelf(it) && !isAppleMoodsShelf(it) && !isAppleBrowseRecent(it.getTitle()) && !isAppleBrowseDropped(it.getTitle())) {
            destination$iv$ivxxx.add(element$iv$iv);
         }
      }

      $this$filter$ivx = (List)destination$iv$ivxxx;
      if (!gridded) {
         $this$filterNot$iv = picks;
         $i$f$filterTo = 0;

         for (Object element$iv : $this$filterNot$iv) {
            HomeShelf shelf = (HomeShelf)element$iv;
            int var70/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$1 */ = 0;
            LazyListScope.item$default(
               $this$appleBrowseHomeShelves,
               "home:picks:" + shelf.getTitle(),
               null,
               ComposableLambdaKt.composableLambdaInstance(-1450492703, true, DesktopAppleBrowsePagesKt::appleBrowseHomeShelves$lambda$4$0),
               2,
               null
            );
         }

         $this$filterNot$iv = $this$filter$iv;
         $i$f$filterTo = 0;

         for (Object element$iv : $this$filterNot$iv) {
            HomeShelf shelf = (HomeShelf)element$iv;
            int var71/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$2 */ = 0;
            LazyListScope.item$default(
               $this$appleBrowseHomeShelves,
               "home:recent:" + shelf.getTitle(),
               null,
               ComposableLambdaKt.composableLambdaInstance(-64760296, true, DesktopAppleBrowsePagesKt::appleBrowseHomeShelves$lambda$5$0),
               2,
               null
            );
         }

         $this$filterNot$iv = moods;
         $i$f$filterTo = 0;

         for (Object element$iv : $this$filterNot$iv) {
            HomeShelf shelf = (HomeShelf)element$iv;
            int var72/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$3 */ = 0;
            LazyListScope.item$default(
               $this$appleBrowseHomeShelves,
               "home:moods:" + shelf.getTitle(),
               null,
               ComposableLambdaKt.composableLambdaInstance(-767356135, true, DesktopAppleBrowsePagesKt::appleBrowseHomeShelves$lambda$6$0),
               2,
               null
            );
         }
      }

      Iterable $this$firstOrNull$iv = CollectionsKt.withIndex($this$filter$ivx);
      $i$f$filterToxx = 0;
      Iterator var64 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var64.hasNext()) {
            Object element$iv = var64.next();
            IndexedValue var78 = (IndexedValue)element$iv;
            int var82/* $VF was: $i$a$-firstOrNull-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$portraitAt$1 */ = 0;
            HomeShelf shelf = (HomeShelf)var78.component2();
            if (!wearsPortrait(shelf)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      Integer portraitAt = (IndexedValue)var10000 != null ? ((IndexedValue)var10000).getIndex() : null;
      if (gridded) {
         Iterable $this$forEach$iv = CollectionsKt.plus(picks, moods);
         $i$f$filterTox = 0;

         for (Object element$iv : $this$forEach$iv) {
            HomeShelf shelf = (HomeShelf)element$iv;
            int var79/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$4 */ = 0;
            LazyListScope.item$default(
               $this$appleBrowseHomeShelves,
               "home:shelf:" + shelf.getTitle(),
               null,
               ComposableLambdaKt.composableLambdaInstance(1643299864, true, DesktopAppleBrowsePagesKt::appleBrowseHomeShelves$lambda$8$0),
               2,
               null
            );
         }
      }

      Iterable $this$forEachIndexed$iv = $this$filter$ivx;
      $i$f$filterTox = 0;
      $i$f$filterToxx = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int var80 = $i$f$filterToxx++;
         if (var80 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         HomeShelf var83 = (HomeShelf)item$iv;
         int index = var80;
         int var18/* $VF was: $i$a$-forEachIndexed-DesktopAppleBrowsePagesKt$appleBrowseHomeShelves$5 */ = 0;
         LazyListScope.item$default(
            $this$appleBrowseHomeShelves,
            "home:" + index,
            null,
            ComposableLambdaKt.composableLambdaInstance(1747959052, true, DesktopAppleBrowsePagesKt::appleBrowseHomeShelves$lambda$9$0),
            2,
            null
         );
      }
   }

   public static final boolean isApplePicksShelf(@NotNull HomeShelf $this$isApplePicksShelf) {
      Intrinsics.checkNotNullParameter($this$isApplePicksShelf, "<this>");
      return Intrinsics.areEqual($this$isApplePicksShelf.getLayout(), "portraitLockup");
   }

   public static final boolean isAppleMoodsShelf(@NotNull HomeShelf $this$isAppleMoodsShelf) {
      Intrinsics.checkNotNullParameter($this$isAppleMoodsShelf, "<this>");
      return Intrinsics.areEqual($this$isAppleMoodsShelf.getLayout(), "moodLockup");
   }

   private static final boolean wearsPortrait(HomeShelf $this$wearsPortrait) {
      if (!$this$wearsPortrait.getItems().isEmpty()
         && !DesktopAppleBrowseClientKt.isAppleRadioShelf($this$wearsPortrait)
         && !StringsKt.contains($this$wearsPortrait.getTitle(), "video", true)) {
         var $this$none$iv = $this$wearsPortrait.getItems();
         int $i$f$none = 0;
         boolean var10000;
         if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
            var10000 = true;
         } else {
            Iterator var3 = $this$none$iv.iterator();

            while (true) {
               if (!var3.hasNext()) {
                  var10000 = true;
                  break;
               }

               Object element$iv = var3.next();
               ShelfItem it = (ShelfItem)element$iv;
               int var6/* $VF was: $i$a$-none-DesktopAppleBrowsePagesKt$wearsPortrait$1 */ = 0;
               if (DesktopAppleBrowseClientKt.isSongLine(it) || DesktopRadioClient.INSTANCE.isStation(it)) {
                  var10000 = false;
                  break;
               }
            }
         }

         if (var10000) {
            $this$none$iv = $this$wearsPortrait.getItems();
            $i$f$none = 0;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
               var10000 = true;
            } else {
               label101: {
                  for (Object element$iv : $this$none$iv) {
                     ShelfItem it = (ShelfItem)element$iv;
                     int var14/* $VF was: $i$a$-none-DesktopAppleBrowsePagesKt$wearsPortrait$2 */ = 0;
                     String var15 = it.getBrowseId();
                     if (var15 != null ? StringsKt.startsWith$default(var15, "UC", false, 2, null) : false) {
                        var10000 = false;
                        break label101;
                     }
                  }

                  var10000 = true;
               }
            }

            if (var10000) {
               AppleFeedLayout it = feedLayout($this$wearsPortrait, false);
               int var11/* $VF was: $i$a$-let-DesktopAppleBrowsePagesKt$wearsPortrait$3 */ = 0;
               if (it == null || it == AppleFeedLayout.Square) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static final void appleBrowseNewShelves(
      LazyListScope $this$appleBrowseNewShelves,
      List<HomeShelf> source,
      Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemMenu,
      String playingRadioKey,
      boolean gridded
   ) {
      Iterable $this$forEachIndexed$iv = source;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int var11 = index$iv++;
         if (var11 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         HomeShelf shelf = (HomeShelf)item$iv;
         int index = var11;
         int var14/* $VF was: $i$a$-forEachIndexed-DesktopAppleBrowsePagesKt$appleBrowseNewShelves$1 */ = 0;
         if (!isAppleBrowseRecent(shelf.getTitle()) && !isAppleBrowseDropped(shelf.getTitle())) {
            LazyListScope.item$default(
               $this$appleBrowseNewShelves,
               "new:" + index,
               null,
               ComposableLambdaKt.composableLambdaInstance(1174589848, true, DesktopAppleBrowsePagesKt::appleBrowseNewShelves$lambda$0$0),
               2,
               null
            );
         }
      }
   }

   @FunctionKeyMeta(key = 226085731, startOffset = 10882, endOffset = 12278)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleCategories(
      @NotNull UiState<? extends List<MoodGenreSection>> state,
      @NotNull LazyListState listState,
      @NotNull PaddingValues contentPadding,
      @NotNull Function1<? super MoodGenre, Unit> onCategoryClick,
      @NotNull Function0<Unit> onRetry,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      $composer = $composer.startRestartGroup(226085731);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleCategories)N(state,listState,contentPadding,onCategoryClick,onRetry)249@11147L19,249@11169L1107,249@11094L1182:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(listState) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onCategoryClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(226085731, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleCategories (DesktopAppleBrowsePages.kt:248)");
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.DesktopPageGround($composer, 0), null, 2, null
            ),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(264985549, true, DesktopAppleBrowsePagesKt::DesktopAppleCategories$lambda$0, $composer, 54),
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
         var10000.updateScope(DesktopAppleBrowsePagesKt::DesktopAppleCategories$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -35644700, startOffset = 12301, endOffset = 13029)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void AppleBrowsePageTitle_uFdPcIQ/* $VF was: AppleBrowsePageTitle-uFdPcIQ */(
      @NotNull String title,
      float bottomPadding,
      @Nullable Function2<? super Composer, ? super Integer, Unit> trailing,
      @Nullable Composer $composer,
      int $changed,
      int var5
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      $composer = $composer.startRestartGroup(-35644700);
      ComposerKt.sourceInformation(
         $composer, "C(AppleBrowsePageTitle)N(title,bottomPadding:c#ui.unit.Dp,trailing)284@12522L505:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(bottomPadding) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(trailing) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            int $this$dp$iv = 18;
            int $i$f$getDp = 0;
            bottomPadding = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var5 & 4) != 0) {
            trailing = ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$1449568058$desktopApp();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-35644700, $dirty, -1, "com.music.bitchord.desktop.AppleBrowsePageTitle (DesktopAppleBrowsePages.kt:283)");
         }

         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         Modifier var45 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, bottomPadding, 5, null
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
         Modifier modifier$iv$iv = var45;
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
         RowScope $this$AppleBrowsePageTitle_uFdPcIQ_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleBrowsePageTitle$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 148780212, "C290@12782L220,298@13011L10:DesktopAppleBrowsePages.kt#crriy5");
         long var35 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var37 = TextUnitKt.getSp(34);
         long var39 = TextUnitKt.getSp(41);
         FontWeight var41 = FontWeight.Companion.getBold();
         Modifier var42 = RowScope.weight$default($this$AppleBrowsePageTitle_uFdPcIQ_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            var42,
            var35,
            null,
            var37,
            null,
            var41,
            null,
            0L,
            null,
            null,
            var39,
            0,
            false,
            0,
            0,
            null,
            null,
            $composerx,
            1597824 | 14 & $dirty,
            48,
            260008
         );
         trailing.invoke($composerx, 14 & $dirty >> 6);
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
         var48.updateScope(DesktopAppleBrowsePagesKt::AppleBrowsePageTitle_uFdPcIQ$lambda$1);
      }
   }

   public static final float getAppleShelfGap() {
      return AppleShelfGap;
   }

   @Nullable
   public static final AppleFeedLayout feedLayout(@NotNull HomeShelf $this$feedLayout, boolean circles) {
      Intrinsics.checkNotNullParameter($this$feedLayout, "<this>");
      String var2 = $this$feedLayout.getLayout();
      switch (var2.hashCode()) {
         case -1749548470:
            if (var2.equals("horizontalLockup")) {
               return AppleFeedLayout.Horizontal;
            }
            break;
         case -1437241213:
            if (var2.equals("squareLockup")) {
               return circles ? AppleFeedLayout.Circle : AppleFeedLayout.Square;
            }
            break;
         case -515418108:
            if (var2.equals("flowcaseLockup")) {
               return AppleFeedLayout.Editorial;
            }
            break;
         case -477902837:
            if (var2.equals("verticalVideoLockup")) {
               return AppleFeedLayout.Video;
            }
            break;
         case 853572737:
            if (var2.equals("portraitLockup")) {
               return AppleFeedLayout.Portrait;
            }
            break;
         case 1049472561:
            if (var2.equals("trackLockup")) {
               return AppleFeedLayout.Tracks;
            }
      }

      return null;
   }

   private static final float getXsWidth(AppleFeedLayout $this$xsWidth) {
      return switch ($this$xsWidth) {
         case Tracks -> {
            int $this$dp$iv = 270;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Square -> {
            int $this$dp$iv = 144;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Circle -> {
            int $this$dp$iv = 118;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Video -> {
            int $this$dp$iv = 200;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Editorial -> {
            int $this$dp$iv = 298;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Horizontal -> {
            int $this$dp$iv = 298;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         case Portrait -> {
            int $this$dp$iv = 262;
            int $i$f$getDp = 0;
            yield Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public static final int appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(@NotNull AppleFeedLayout layout, float contentWidth) {
      Intrinsics.checkNotNullParameter(layout, "layout");
      float viewport = contentWidth + 260.0F;

      return switch (layout) {
         case Tracks -> viewport < 1260.0F ? 2 : (viewport < 1580.0F ? 3 : 4);
         case Square -> viewport < 1260.0F ? 4 : (viewport < 1580.0F ? 5 : 6);
         case Circle -> viewport < 1260.0F ? 6 : (viewport < 1580.0F ? 8 : 10);
         case Video -> viewport < 1260.0F ? 3 : (viewport < 1580.0F ? 4 : 5);
         case Editorial -> viewport < 1580.0F ? 2 : 3;
         case Horizontal -> viewport < 1260.0F ? 2 : (viewport < 1580.0F ? 3 : 4);
         case Portrait -> viewport < 1260.0F ? 2 : (viewport < 1580.0F ? 3 : 4);
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public static final float appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
      @NotNull AppleFeedLayout layout, float contentWidth, int columns
   ) {
      Intrinsics.checkNotNullParameter(layout, "layout");
      int $this$dp$iv = 1024;
      int $i$f$getDp = 0;
      if (Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(contentWidth, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) < 0) {
         return getXsWidth(layout);
      }

      float var9 = contentWidth;
      float other$iv = DesktopAppKt.getDesktopPageGutter();
      int other$ivx = 2;
      int var7/* $VF was: $i$f$times-u2uoSUM */ = 0;
      other$iv = Dp.constructor_impl/* $VF was: constructor-impl */(other$iv * other$ivx);
      other$ivx = 0;
      float available = Dp.constructor_impl/* $VF was: constructor-impl */(var9 - other$iv);
      float var10 = available;
      other$iv = AppleShelfGap;
      other$ivx = columns - 1;
      var7/* $VF was: $i$f$times-u2uoSUM */ = 0;
      other$iv = Dp.constructor_impl/* $VF was: constructor-impl */(other$iv * other$ivx);
      other$ivx = 0;
      float var11 = Dp.constructor_impl/* $VF was: constructor-impl */(var10 - other$iv);
      int other$ivxx = columns;
      other$ivx = 0;
      return RangesKt.coerceAtLeast(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var11 / other$ivxx)),
            Dp.box_impl/* $VF was: box-impl */(getXsWidth(layout))
         )
         .unbox_impl/* $VF was: unbox-impl */();
   }

   @FunctionKeyMeta(key = -22817557, startOffset = 16664, endOffset = 17981)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleFeedShelfHeading(
      @NotNull String title, @Nullable Modifier modifier, @Nullable Function0<Unit> onClick, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      $composer = $composer.startRestartGroup(-22817557);
      ComposerKt.sourceInformation(
         $composer, "C(AppleFeedShelfHeading)N(title,modifier,onClick)392@17111L39,393@17182L25,394@17212L767:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var5 & 4) != 0) {
            onClick = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-22817557, $dirty, -1, "com.music.bitchord.desktop.AppleFeedShelfHeading (DesktopAppleBrowsePages.kt:380)");
         }

         if (onClick == null) {
            $composer.startReplaceGroup(-1152855328);
            ComposerKt.sourceInformation($composer, "382@16819L248");
            long var53 = DesktopAppleArtistUiKt.getDesktopAppleText();
            long var57 = TextUnitKt.getSp(17);
            long var61 = TextUnitKt.getSp(22);
            FontWeight var64 = FontWeight.Companion.getBold();
            Modifier var74 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
            int $this$dp$iv = 14;
            int $i$f$getDp = 0;
            Modifier var67 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var74, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               title,
               var67,
               var53,
               null,
               var57,
               null,
               var64,
               null,
               0L,
               null,
               null,
               var61,
               0,
               false,
               0,
               0,
               null,
               null,
               $composer,
               1597824 | 14 & $dirty,
               48,
               260008
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var75 = $composer.endRestartGroup();
            if (var75 != null) {
               var75.updateScope(DesktopAppleBrowsePagesKt::AppleFeedShelfHeading$lambda$0);
            }

            return;
         }

         $composer.startReplaceGroup(-1152587209);
         $composer.endReplaceGroup();
         ComposerKt.sourceInformationMarkerStart($composer, -452821454, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedShelfHeading$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         int $this$dp$iv = 14;
         invalid$iv = (boolean)0;
         Modifier var56 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            HoverableKt.hoverable$default(
               PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  modifier, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
               ),
               interaction,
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
         androidx.compose.ui.Alignment.Vertical var60 = Alignment.Companion.getCenterVertically();
         it$iv = $composer;
         short var63 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var60, (Composer)it$iv, 14 & var63 >> 3 | 112 & var63 >> 3);
         Modifier modifier$iv$iv = var56;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var63 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var63 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$AppleFeedShelfHeading_u24lambda_u243 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleFeedShelfHeading$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -306808192, "C400@17441L306,410@17756L217:DesktopAppleBrowsePages.kt#crriy5");
         long var37 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var39 = TextUnitKt.getSp(17);
         long var41 = TextUnitKt.getSp(22);
         FontWeight var43 = FontWeight.Companion.getBold();
         int var44 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var45 = $this$AppleFeedShelfHeading_u24lambda_u243.weight(Modifier.Companion, 1.0F, false);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            var45,
            var37,
            null,
            var39,
            null,
            var43,
            null,
            0L,
            null,
            null,
            var41,
            var44,
            false,
            1,
            0,
            null,
            null,
            $composerx,
            1597824 | 14 & $dirty,
            25008,
            239528
         );
         ImageVector var46 = BitChordIcons.INSTANCE.getChevronRight();
         long var47 = AppleFeedShelfHeading$lambda$2(hovered$delegatex)
            ? DesktopAppleArtistUiKt.getDesktopAppleText()
            : DesktopAppleArtistUiKt.getDesktopAppleSecondary();
         Modifier var72 = Modifier.Companion;
         int $this$dp$ivx = 5;
         int $i$f$getDp = 0;
         var72 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var72, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 0.0F, 14, null
         );
         $this$dp$ivx = 15;
         $i$f$getDp = 0;
         Modifier var51 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var72, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var46, null, var51, var47, $composerx, 432, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var76 = $composer.endRestartGroup();
      if (var76 != null) {
         var76.updateScope(DesktopAppleBrowsePagesKt::AppleFeedShelfHeading$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 647359867, startOffset = 18290, endOffset = 19922)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleFeedTracksShelf_eHTjO5g/* $VF was: AppleFeedTracksShelf-eHTjO5g */(
      @NotNull String title,
      @NotNull List<AppleSongLine> lines,
      @NotNull Function1<? super Integer, Unit> onPlay,
      @Nullable Function1<? super Integer, Unit> onOpenMenu,
      boolean showHeading,
      float topPadding,
      int rows,
      @Nullable Function0<Unit> onOpenHeading,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(lines, "lines");
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      $composer = $composer.startRestartGroup(647359867);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleFeedTracksShelf)N(title,lines,onPlay,onOpenMenu,showHeading,topPadding:c#ui.unit.Dp,rows,onOpenHeading)439@18774L1146:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(lines) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(showHeading) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(topPadding) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(rows) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenHeading) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 16) != 0) {
            showHeading = true;
         }

         if ((var10 & 32) != 0) {
            int $this$dp$iv = 36;
            int $i$f$getDp = 0;
            topPadding = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var10 & 64) != 0) {
            rows = 4;
         }

         if ((var10 & 128) != 0) {
            onOpenHeading = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(647359867, $dirty, -1, "com.music.bitchord.desktop.AppleFeedTracksShelf (DesktopAppleBrowsePages.kt:437)");
         }

         if (lines.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopAppleBrowsePagesKt::AppleFeedTracksShelf_eHTjO5g$lambda$0);
            }

            return;
         }

         Modifier var41 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 0.0F, topPadding, 0.0F, 0.0F, 13, null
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
         Modifier modifier$iv$iv = var41;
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
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$AppleFeedTracksShelf_eHTjO5g_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedTracksShelf$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -58940158, "C447@19092L822,447@19048L866:DesktopAppleBrowsePages.kt#crriy5");
         if (showHeading) {
            $composerx.startReplaceGroup(-58950947);
            ComposerKt.sourceInformation($composerx, "441@18873L156");
            AppleFeedShelfHeading(
               title,
               PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null),
               onOpenHeading,
               $composerx,
               48 | 14 & $dirty | 896 & $dirty >> 15,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-58777967);
            $composerx.endReplaceGroup();
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(1370770759, true, DesktopAppleBrowsePagesKt::AppleFeedTracksShelf_eHTjO5g$lambda$1$0, $composerx, 54),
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(DesktopAppleBrowsePagesKt::AppleFeedTracksShelf_eHTjO5g$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 462293695, startOffset = 20034, endOffset = 21668)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedTrackRow(AppleSongLine line, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(462293695);
      ComposerKt.sourceInformation(
         $composer, "C(AppleFeedTrackRow)N(line,onClick,onMenu)475@20160L39,476@20231L25,477@20261L1405:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(line) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(462293695, $dirty, -1, "com.music.bitchord.desktop.AppleFeedTrackRow (DesktopAppleBrowsePages.kt:474)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1882613478, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$interaction$1 */ = 0;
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
         Modifier var179 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         invalid$iv = (boolean)55;
         $i$f$cache = 0;
         var179 = HoverableKt.hoverable$default(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var179, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv)),
            interaction,
            false,
            2,
            null
         );
         Modifier var10001;
         if (onMenu != null) {
            $composer.startReplaceGroup(1882620568);
            ComposerKt.sourceInformation($composer, "479@20395L12");
            var10001 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composer, 1882620971, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            it$iv = $composer;
            boolean invalid$ivx = ($dirty & 896) == 256;
            int $i$f$cachex = 0;
            Object it$ivx = it$iv.rememberedValue();
            int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10002;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var10002 = it$ivx;
            } else {
               Modifier var108 = var10001;
               Modifier var107 = var179;
               int var16/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$1 */ = 0;
               Function0 var109 = DesktopAppleBrowsePagesKt::AppleFeedTrackRow$lambda$2$0;
               var179 = var107;
               var10001 = var108;
               Object value$iv = var109;
               it$iv.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var118 = (Function0)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier var114 = ContextClick_jvmKt.contextClick(var10001, var118);
            $composer.endReplaceGroup();
            var10001 = var114;
         } else {
            $composer.startReplaceGroup(1882621543);
            $composer.endReplaceGroup();
            var10001 = Modifier.Companion;
         }

         var179 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var179.then(var10001), false, null, null, null, onClick, 15, null
         );
         invalid$iv = (boolean)14;
         $i$f$cache = 0;
         Modifier var112 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var179, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 0.0F, 11, null
         );
         androidx.compose.ui.Alignment.Vertical var116 = Alignment.Companion.getCenterVertically();
         int $this$dp$iv = 12;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         HorizontalOrVertical var120 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Modifier var123 = var112;
         androidx.compose.foundation.layout.Arrangement.Horizontal var126 = var120;
         androidx.compose.ui.Alignment.Vertical var129 = var116;
         Composer var130 = $composer;
         short var131 = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var130, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var126, var129, var130, 14 & var131 >> 3 | 112 & var131 >> 3);
         Modifier modifier$iv$iv = var123;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var130;
         int $changed$iv$iv = 112 & var131 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var131 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$AppleFeedTrackRow_u24lambda_u243 = RowScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 547705373, "C485@20633L562,497@21204L456:DesktopAppleBrowsePages.kt#crriy5");
         var179 = Modifier.Companion;
         int $this$dp$ivx = 40;
         int $i$f$getDp = 0;
         Modifier var134 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var179, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var134;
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
         int var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$AppleFeedTrackRow_u24lambda_u243_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 379042938, "C486@20673L94:DesktopAppleBrowsePages.kt#crriy5");
         String var183 = line.getArtworkUrl();
         var10001 = Modifier.Companion;
         int $this$dp$ivxx = 40;
         int $i$f$getDpx = 0;
         var10001 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $this$dp$ivxx = 5;
         $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var183,
            ClipKt.clip(
               var10001,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
               )
            ),
            null,
            null,
            160,
            $composerxx,
            24576,
            12
         );
         if (AppleFeedTrackRow$lambda$1(hovered$delegatex)) {
            $composerxx.startReplaceGroup(379158257);
            ComposerKt.sourceInformation($composerxx, "488@20811L360");
            var179 = $this$AppleFeedTrackRow_u24lambda_u243_u240.matchParentSize(Modifier.Companion);
            $this$dp$ivxx = 5;
            $i$f$getDpx = 0;
            Modifier var168 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var179,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
                  )
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            Alignment var173 = Alignment.Companion.getCenter();
            Composer $composer$ivxxx = $composerxx;
            byte $changed$ivxxx = 48;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var173, propagateMinConstraints$ivx);
            Modifier modifier$iv$ivxx = var168;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = $composer$ivxxx;
            int $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
            int var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
            int var90/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            BoxScope $this$AppleFeedTrackRow_u24lambda_u243_u240_u240 = BoxScopeInstance.INSTANCE;
            int var94/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$2$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 1314107485, "C493@21061L92:DesktopAppleBrowsePages.kt#crriy5");
            ImageVector var95 = BitChordIcons.INSTANCE.getTransportPlay();
            long var96 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var179 = Modifier.Companion;
            int $this$dp$ivxxx = 16;
            int $i$f$getDpxx = 0;
            Modifier var100 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var179, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var95, null, var100, var96, $composerxxx, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(379534969);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var179 = RowScope.weight$default($this$AppleFeedTrackRow_u24lambda_u243, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$ivx = 4;
         $i$f$getDp = 0;
         Modifier var136 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var179, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
         );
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
         modifier$iv$ivx = var136;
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
         var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivx >> 6;
         $composerxx = $composer$ivxx;
         ColumnScope $this$AppleFeedTrackRow_u24lambda_u243_u241 = ColumnScopeInstance.INSTANCE;
         var66/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleFeedTrackRow$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1372481969, "C498@21273L144:DesktopAppleBrowsePages.kt#crriy5");
         String var169 = line.getTitle();
         long var101 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var103 = TextUnitKt.getSp(13);
         long var105 = TextUnitKt.getSp(16);
         int var174 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var169, null, var101, null, var103, null, null, null, 0L, null, null, var105, var174, false, 1, 0, null, null, $composerxx, 24960, 25008, 239594
         );
         if (!StringsKt.isBlank(line.getSubtitle())) {
            $composerxx.startReplaceGroup(1372680461);
            ComposerKt.sourceInformation($composerxx, "501@21480L156");
            String var170 = line.getSubtitle();
            var101 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var103 = TextUnitKt.getSp(12);
            var105 = TextUnitKt.getSp(15);
            var174 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var170, null, var101, null, var103, null, null, null, 0L, null, null, var105, var174, false, 1, 0, null, null, $composerxx, 24960, 25008, 239594
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(1372844265);
            $composerxx.endReplaceGroup();
         }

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
         ComposerKt.sourceInformationMarkerEnd(var130);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var187 = $composer.endRestartGroup();
      if (var187 != null) {
         var187.updateScope(DesktopAppleBrowsePagesKt::AppleFeedTrackRow$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -693386196, startOffset = 21852, endOffset = 24002)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleFeedCoverShelf_V_95POc/* $VF was: AppleFeedCoverShelf-V-95POc */(
      @NotNull String title,
      @NotNull AppleFeedLayout layout,
      @NotNull List<ShelfItem> items,
      @NotNull Function1<? super ShelfItem, Unit> onClick,
      @Nullable Function1<? super ShelfItem, Unit> onMenu,
      boolean showHeading,
      float topPadding,
      int rows,
      @Nullable Function0<Unit> onOpenHeading,
      @Nullable Composer $composer,
      int $changed,
      int var11
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(layout, "layout");
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-693386196);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleFeedCoverShelf)N(title,layout,items,onClick,onMenu,showHeading,topPadding:c#ui.unit.Dp,rows,onOpenHeading)527@22380L1620:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(layout.ordinal()) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(items) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ((var11 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(showHeading) ? 131072 : 65536;
      }

      if ((var11 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(topPadding) ? 1048576 : 524288;
      }

      if ((var11 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(rows) ? 8388608 : 4194304;
      }

      if ((var11 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onOpenHeading) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if ((var11 & 32) != 0) {
            showHeading = true;
         }

         if ((var11 & 64) != 0) {
            int $this$dp$iv = 36;
            int $i$f$getDp = 0;
            topPadding = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var11 & 128) != 0) {
            rows = 1;
         }

         if ((var11 & 256) != 0) {
            onOpenHeading = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-693386196, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCoverShelf (DesktopAppleBrowsePages.kt:525)");
         }

         if (items.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCoverShelf_V_95POc$lambda$0);
            }

            return;
         }

         Modifier var42 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 0.0F, topPadding, 0.0F, 0.0F, 13, null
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$AppleFeedCoverShelf_V_95POc_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedCoverShelf$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -390287037, "C535@22698L1296,535@22654L1340:DesktopAppleBrowsePages.kt#crriy5");
         if (showHeading) {
            $composerx.startReplaceGroup(-390312520);
            ComposerKt.sourceInformation($composerx, "529@22479L156");
            AppleFeedShelfHeading(
               title,
               PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null),
               onOpenHeading,
               $composerx,
               48 | 14 & $dirty | 896 & $dirty >> 18,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-390139540);
            $composerx.endReplaceGroup();
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(761287392, true, DesktopAppleBrowsePagesKt::AppleFeedCoverShelf_V_95POc$lambda$1$0, $composerx, 54),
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

      ScopeUpdateScope var44 = $composer.endRestartGroup();
      if (var44 != null) {
         var44.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCoverShelf_V_95POc$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -424807693, startOffset = 24296, endOffset = 25564)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleFeedCoverGrid_0vH8DBg/* $VF was: AppleFeedCoverGrid-0vH8DBg */(
      @NotNull String title,
      @NotNull AppleFeedLayout layout,
      @NotNull List<ShelfItem> items,
      @NotNull Function1<? super ShelfItem, Unit> onClick,
      @Nullable Function1<? super ShelfItem, Unit> onMenu,
      boolean showHeading,
      float topPadding,
      @Nullable Function0<Unit> onOpenHeading,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(layout, "layout");
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-424807693);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleFeedCoverGrid)N(title,layout,items,onClick,onMenu,showHeading,topPadding:c#ui.unit.Dp,onOpenHeading)579@24608L954:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(layout.ordinal()) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(items) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(showHeading) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(topPadding) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenHeading) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 32) != 0) {
            showHeading = true;
         }

         if ((var10 & 64) != 0) {
            int $this$dp$iv = 36;
            int $i$f$getDp = 0;
            topPadding = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var10 & 128) != 0) {
            onOpenHeading = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-424807693, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCoverGrid (DesktopAppleBrowsePages.kt:577)");
         }

         if (items.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCoverGrid_0vH8DBg$lambda$0);
            }

            return;
         }

         Modifier var41 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 0.0F, topPadding, 0.0F, 0.0F, 13, null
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
         Modifier modifier$iv$iv = var41;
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
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$AppleFeedCoverGrid_0vH8DBg_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedCoverGrid$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 767246538, "C587@24926L630,587@24882L674:DesktopAppleBrowsePages.kt#crriy5");
         if (showHeading) {
            $composerx.startReplaceGroup(767241701);
            ComposerKt.sourceInformation($composerx, "581@24707L156");
            AppleFeedShelfHeading(
               title,
               PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null),
               onOpenHeading,
               $composerx,
               48 | 14 & $dirty | 896 & $dirty >> 15,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(767414681);
            $composerx.endReplaceGroup();
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-924843073, true, DesktopAppleBrowsePagesKt::AppleFeedCoverGrid_0vH8DBg$lambda$1$0, $composerx, 54),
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCoverGrid_0vH8DBg$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -698189210, startOffset = 25865, endOffset = 26975)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleFeedLazyCoverGrid(
      @NotNull List<ShelfItem> items,
      @NotNull LazyGridState gridState,
      @NotNull PaddingValues contentPadding,
      @NotNull Function1<? super ShelfItem, Unit> onClick,
      @Nullable Function1<? super ShelfItem, Unit> onMenu,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(gridState, "gridState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-698189210);
      ComposerKt.sourceInformation(
         $composer, "C(AppleFeedLazyCoverGrid)N(items,gridState,contentPadding,onClick,onMenu)618@26139L834,618@26096L877:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(items) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(gridState) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-698189210, $dirty, -1, "com.music.bitchord.desktop.AppleFeedLazyCoverGrid (DesktopAppleBrowsePages.kt:616)");
         }

         if (items.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopAppleBrowsePagesKt::AppleFeedLazyCoverGrid$lambda$0);
            }

            return;
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-1233202628, true, DesktopAppleBrowsePagesKt::AppleFeedLazyCoverGrid$lambda$1, $composer, 54),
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

      ScopeUpdateScope var9 = $composer.endRestartGroup();
      if (var9 != null) {
         var9.updateScope(DesktopAppleBrowsePagesKt::AppleFeedLazyCoverGrid$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -1948341365, startOffset = 26997, endOffset = 28441)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedCoverCell_942rkJo/* $VF was: AppleFeedCoverCell-942rkJo */(
      ShelfItem item,
      AppleFeedLayout layout,
      float width,
      Function1<? super ShelfItem, Unit> onClick,
      Function1<? super ShelfItem, Unit> onMenu,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-1948341365);
      ComposerKt.sourceInformation($composer, "C(AppleFeedCoverCell)N(item,layout,width:c#ui.unit.Dp,onClick,onMenu):DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(layout.ordinal()) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(width) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1948341365, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCoverCell (DesktopAppleBrowsePages.kt:646)");
         }

         switch (layout) {
            case Circle:
               $composer.startReplaceGroup(249696388);
               ComposerKt.sourceInformation($composer, "650@27278L17,648@27214L153");
               ShelfItem var149 = item;
               float var157 = width;
               ComposerKt.sourceInformationMarkerStart($composer, 249698300, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer var39 = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = var39.rememberedValue();
               int var69/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var161;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var161 = (Function0)it$iv;
               } else {
                  float var124 = width;
                  ShelfItem var116 = item;
                  int var78/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$1 */ = 0;
                  Function0 var132 = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$0$0;
                  var149 = var116;
                  var157 = var124;
                  Object value$iv = var132;
                  var39.updateRememberedValue(value$iv);
                  var161 = (Function0)value$iv;
               }

               Function0 var34 = var161;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var161 = var34;
               Function0 var168;
               if (onMenu == null) {
                  $composer.startReplaceGroup(-849239272);
                  $composer.endReplaceGroup();
                  var168 = null;
               } else {
                  $composer.startReplaceGroup(-849239271);
                  ComposerKt.sourceInformation($composer, "*651@27340L14");
                  Function1 var52 = onMenu;
                  Function0 var133 = var34;
                  float var125 = var157;
                  ShelfItem var117 = var149;
                  it$iv = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 227680152, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
                  Composer var70 = $composer;
                  boolean invalid$ivx = $composer.changed(var52) | $composer.changedInstance(item);
                  int $i$f$cachex = 0;
                  Object it$ivx = var70.rememberedValue();
                  int var96/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var150;
                  if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                     var150 = it$ivx;
                  } else {
                     int var100/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$2$1 */ = 0;
                     Object value$iv = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$1$0$0;
                     var70.updateRememberedValue(value$iv);
                     var150 = value$iv;
                  }

                  Function0 var108 = (Function0)var150;
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Function0 var139 = var108;
                  var149 = var117;
                  var157 = var125;
                  var161 = var133;
                  var34 = var139;
                  $composer.endReplaceGroup();
                  var168 = var34;
               }

               AppleFeedCircle_uFdPcIQ/* $VF was: AppleFeedCircle-uFdPcIQ */(var149, var157, var161, var168, $composer, 14 & $dirty | 112 & $dirty >> 3);
               $composer.endReplaceGroup();
               break;
            case Video:
            default:
               $composer.startReplaceGroup(249727772);
               ComposerKt.sourceInformation($composer, "676@28344L17,672@28192L241");
               ShelfItem var147 = item;
               float var156 = width;
               float var160 = layout == AppleFeedLayout.Square ? 1.0F : 1.7777778F;
               ComposerKt.sourceInformationMarkerStart($composer, 249732412, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer var38 = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = var38.rememberedValue();
               int var67/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var166;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var166 = (Function0)it$iv;
               } else {
                  float var130 = var160;
                  float var122 = width;
                  ShelfItem var114 = item;
                  int var76/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$9 */ = 0;
                  Function0 var137 = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$8$0;
                  var147 = var114;
                  var156 = var122;
                  var160 = var130;
                  Object value$iv = var137;
                  var38.updateRememberedValue(value$iv);
                  var166 = (Function0)value$iv;
               }

               Function0 var32 = var166;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var166 = var32;
               Function0 var170;
               if (onMenu == null) {
                  $composer.startReplaceGroup(-848181800);
                  $composer.endReplaceGroup();
                  var170 = null;
               } else {
                  $composer.startReplaceGroup(-848181799);
                  ComposerKt.sourceInformation($composer, "*677@28406L14");
                  Function1 var50 = onMenu;
                  Function0 var138 = var32;
                  float var131 = var160;
                  float var123 = var156;
                  ShelfItem var115 = var147;
                  it$iv = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1279529987, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
                  Composer var68 = $composer;
                  boolean invalid$ivx = $composer.changed(var50) | $composer.changedInstance(item);
                  int $i$f$cachex = 0;
                  Object it$ivx = var68.rememberedValue();
                  int var95/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var148;
                  if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                     var148 = it$ivx;
                  } else {
                     int var99/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$10$1 */ = 0;
                     Object value$iv = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$9$0$0;
                     var68.updateRememberedValue(value$iv);
                     var148 = value$iv;
                  }

                  Function0 var107 = (Function0)var148;
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Function0 var141 = var107;
                  var147 = var115;
                  var156 = var123;
                  var160 = var131;
                  var166 = var138;
                  var32 = var141;
                  $composer.endReplaceGroup();
                  var170 = var32;
               }

               AppleFeedCover_DzVHIIc/* $VF was: AppleFeedCover-DzVHIIc */(var147, var156, var160, var166, var170, $composer, 14 & $dirty | 112 & $dirty >> 3);
               $composer.endReplaceGroup();
               break;
            case Editorial:
               $composer.startReplaceGroup(249715108);
               ComposerKt.sourceInformation($composer, "664@27894L17,661@27798L185");
               ShelfItem var145 = item;
               float var155 = width;
               float var159 = 1.7777778F;
               ComposerKt.sourceInformationMarkerStart($composer, 249718012, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer var37 = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = var37.rememberedValue();
               int var65/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var164;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var164 = (Function0)it$iv;
               } else {
                  float var128 = 1.7777778F;
                  float var120 = width;
                  ShelfItem var112 = item;
                  int var74/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$5 */ = 0;
                  Function0 var135 = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$4$0;
                  var145 = var112;
                  var155 = var120;
                  var159 = var128;
                  Object value$iv = var135;
                  var37.updateRememberedValue(value$iv);
                  var164 = (Function0)value$iv;
               }

               Function0 var30 = var164;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var164 = var30;
               Function0 var169;
               if (onMenu == null) {
                  $composer.startReplaceGroup(-848628200);
                  $composer.endReplaceGroup();
                  var169 = null;
               } else {
                  $composer.startReplaceGroup(-848628199);
                  ComposerKt.sourceInformation($composer, "*665@27956L14");
                  Function1 var48 = onMenu;
                  Function0 var136 = var30;
                  float var129 = var159;
                  float var121 = var155;
                  ShelfItem var113 = var145;
                  it$iv = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -852853416, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
                  Composer var66 = $composer;
                  boolean invalid$ivx = $composer.changed(var48) | $composer.changedInstance(item);
                  int $i$f$cachex = 0;
                  Object it$ivx = var66.rememberedValue();
                  int var94/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var146;
                  if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                     var146 = it$ivx;
                  } else {
                     int var98/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$6$1 */ = 0;
                     Object value$iv = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$5$0$0;
                     var66.updateRememberedValue(value$iv);
                     var146 = value$iv;
                  }

                  Function0 var106 = (Function0)var146;
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Function0 var140 = var106;
                  var145 = var113;
                  var155 = var121;
                  var159 = var129;
                  var164 = var136;
                  var30 = var140;
                  $composer.endReplaceGroup();
                  var169 = var30;
               }

               AppleFeedArtCard_DzVHIIc/* $VF was: AppleFeedArtCard-DzVHIIc */(
                  var145, var155, var159, var164, var169, $composer, 384 | 14 & $dirty | 112 & $dirty >> 3
               );
               $composer.endReplaceGroup();
               break;
            case Horizontal:
               $composer.startReplaceGroup(249722244);
               ComposerKt.sourceInformation($composer, "669@28086L17,667@28022L153");
               ShelfItem var143 = item;
               ComposerKt.sourceInformationMarkerStart($composer, 249724156, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer var36 = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = var36.rememberedValue();
               int var63/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var153;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var153 = (Function0)it$iv;
               } else {
                  ShelfItem var110 = item;
                  int var72/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$7 */ = 0;
                  var153 = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$6$0;
                  var143 = var110;
                  Object value$iv = var153;
                  var36.updateRememberedValue(value$iv);
                  var153 = (Function0)value$iv;
               }

               Function0 var28 = var153;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var153 = var28;
               Function0 var158;
               if (onMenu == null) {
                  $composer.startReplaceGroup(-848437736);
                  $composer.endReplaceGroup();
                  var158 = null;
               } else {
                  $composer.startReplaceGroup(-848437735);
                  ComposerKt.sourceInformation($composer, "*670@28148L14");
                  Function1 var46 = onMenu;
                  Function0 var119 = var28;
                  ShelfItem var111 = var143;
                  it$iv = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -782616072, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
                  Composer var64 = $composer;
                  boolean invalid$ivx = $composer.changed(var46) | $composer.changedInstance(item);
                  int $i$f$cachex = 0;
                  Object it$ivx = var64.rememberedValue();
                  int var93/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var144;
                  if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                     var144 = it$ivx;
                  } else {
                     int var97/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$8$1 */ = 0;
                     Object value$iv = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$7$0$0;
                     var64.updateRememberedValue(value$iv);
                     var144 = value$iv;
                  }

                  Function0 var105 = (Function0)var144;
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Function0 var127 = var105;
                  var143 = var111;
                  var153 = var119;
                  var28 = var127;
                  $composer.endReplaceGroup();
                  var158 = var28;
               }

               AppleFeedHorizontalRow(var143, var153, var158, $composer, 14 & $dirty);
               $composer.endReplaceGroup();
               break;
            case Portrait:
               $composer.startReplaceGroup(249708003);
               ComposerKt.sourceInformation($composer, "658@27671L17,655@27576L184");
               ShelfItem var10000 = item;
               float var10001 = width;
               float var10002 = 0.75F;
               ComposerKt.sourceInformationMarkerStart($composer, 249710876, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer $this$cache$iv = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(item);
               int $i$f$cache = 0;
               Object it$iv = $this$cache$iv.rememberedValue();
               int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10003;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10003 = (Function0)it$iv;
               } else {
                  float var23 = 0.75F;
                  float var22 = width;
                  ShelfItem var21 = item;
                  int var14/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$3 */ = 0;
                  Function0 var24 = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$2$0;
                  var10000 = var21;
                  var10001 = var22;
                  var10002 = var23;
                  Object value$iv = var24;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10003 = (Function0)value$iv;
               }

               Function0 var8 = var10003;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var10003 = var8;
               Function0 var10004;
               if (onMenu == null) {
                  $composer.startReplaceGroup(-848849416);
                  $composer.endReplaceGroup();
                  var10004 = null;
               } else {
                  $composer.startReplaceGroup(-848849415);
                  ComposerKt.sourceInformation($composer, "*659@27733L14");
                  Function1 var44 = onMenu;
                  Function0 var134 = var8;
                  float var126 = var10002;
                  float var118 = var10001;
                  ShelfItem var109 = var10000;
                  it$iv = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -720529671, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
                  Composer var62 = $composer;
                  boolean invalid$ivx = $composer.changed(var44) | $composer.changedInstance(item);
                  int $i$f$cachex = 0;
                  Object it$ivx = var62.rememberedValue();
                  int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var142;
                  if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                     var142 = it$ivx;
                  } else {
                     int var18/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverCell$4$1 */ = 0;
                     Object value$iv = DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$3$0$0;
                     var62.updateRememberedValue(value$iv);
                     var142 = value$iv;
                  }

                  Function0 var20 = (Function0)var142;
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Function0 var25 = var20;
                  var10000 = var109;
                  var10001 = var118;
                  var10002 = var126;
                  var10003 = var134;
                  var8 = var25;
                  $composer.endReplaceGroup();
                  var10004 = var8;
               }

               AppleFeedArtCard_DzVHIIc/* $VF was: AppleFeedArtCard-DzVHIIc */(
                  var10000, var10001, var10002, var10003, var10004, $composer, 384 | 14 & $dirty | 112 & $dirty >> 3
               );
               $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var151 = $composer.endRestartGroup();
      if (var151 != null) {
         var151.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCoverCell_942rkJo$lambda$10);
      }
   }

   @FunctionKeyMeta(key = 1817962220, startOffset = 28613, endOffset = 29922)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedHorizontalRow(ShelfItem item, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1817962220);
      ComposerKt.sourceInformation($composer, "C(AppleFeedHorizontalRow)N(item,onClick,onMenu)692@28722L1198:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1817962220, $dirty, -1, "com.music.bitchord.desktop.AppleFeedHorizontalRow (DesktopAppleBrowsePages.kt:691)");
         }

         Modifier var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, null, null, null, onClick, 15, null
         );
         Modifier var102;
         if (onMenu == null) {
            $composer.startReplaceGroup(-989988812);
            $composer.endReplaceGroup();
            var102 = Modifier.Companion;
         } else {
            $composer.startReplaceGroup(-989988059);
            ComposerKt.sourceInformation($composer, "695@28875L12");
            var102 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composer, -989987656, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer modifier$iv = $composer;
            boolean invalid$iv = ($dirty & 896) == 256;
            int $i$f$cache = 0;
            Object it$iv = modifier$iv.rememberedValue();
            int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               Modifier var74 = var102;
               Modifier var73 = var10000;
               int var14/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedHorizontalRow$1 */ = 0;
               Function0 var75 = DesktopAppleBrowsePagesKt::AppleFeedHorizontalRow$lambda$0$0;
               var10000 = var73;
               var102 = var74;
               Object value$iv = var75;
               modifier$iv.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var8 = (Function0)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier var7 = ContextClick_jvmKt.contextClick(var102, var8);
            $composer.endReplaceGroup();
            var102 = var7;
         }

         Modifier var6 = var10000.then(var102);
         androidx.compose.ui.Alignment.Vertical var77 = Alignment.Companion.getCenterVertically();
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         HorizontalOrVertical var78 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Modifier var80 = var6;
         androidx.compose.foundation.layout.Arrangement.Horizontal var82 = var78;
         androidx.compose.ui.Alignment.Vertical var83 = var77;
         Composer var84 = $composer;
         short var85 = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var84, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var82, var83, var84, 14 & var85 >> 3 | 112 & var85 >> 3);
         Modifier modifier$iv$iv = var80;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var84;
         int $changed$iv$iv = 112 & var85 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var85 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$AppleFeedHorizontalRow_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleFeedHorizontalRow$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1833774688, "C702@29151L22,699@29023L212,705@29244L670:DesktopAppleBrowsePages.kt#crriy5");
         String var99 = item.getThumbnailUrl();
         var102 = Modifier.Companion;
         int $this$dp$ivx = 97;
         int $i$f$getDpx = 0;
         var102 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var102, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 5;
         $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var99,
            ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               DesktopHoverKt.desktopArtHoverShade(
                  ClipKt.clip(
                     var102,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                     )
                  ),
                  $composerx,
                  0
               ),
               false,
               null,
               null,
               null,
               onClick,
               15,
               null
            ),
            null,
            null,
            400,
            $composerx,
            24576,
            12
         );
         var10000 = RowScope.weight$default($this$AppleFeedHorizontalRow_u24lambda_u241, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$ivx = 4;
         $i$f$getDpx = 0;
         Modifier var90 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
         );
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$ivx = var90;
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
         int var57/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var60/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$AppleFeedHorizontalRow_u24lambda_u241_u240 = ColumnScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedHorizontalRow$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -2035007678, "C706@29313L239:DesktopAppleBrowsePages.kt#crriy5");
         String var65 = item.getTitle();
         long var66 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var68 = TextUnitKt.getSp(15);
         long var70 = TextUnitKt.getSp(20);
         int var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var65, null, var66, null, var68, null, null, null, 0L, null, null, var70, var72, false, 1, 0, null, null, $composerxx, 24960, 25008, 239594
         );
         if (!StringsKt.isBlank(item.getSubtitle())) {
            $composerxx.startReplaceGroup(-2034717891);
            ComposerKt.sourceInformation($composerxx, "715@29615L275");
            var65 = item.getSubtitle();
            var66 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var68 = TextUnitKt.getSp(12);
            var70 = TextUnitKt.getSp(15);
            var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var65, null, var66, null, var68, null, null, null, 0L, null, null, var70, var72, false, 1, 0, null, null, $composerxx, 24960, 25008, 239594
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-2034439728);
            $composerxx.endReplaceGroup();
         }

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
         ComposerKt.sourceInformationMarkerEnd(var84);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var101 = $composer.endRestartGroup();
      if (var101 != null) {
         var101.updateScope(DesktopAppleBrowsePagesKt::AppleFeedHorizontalRow$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 512766357, startOffset = 30202, endOffset = 31894)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedArtCard_DzVHIIc/* $VF was: AppleFeedArtCard-DzVHIIc */(
      ShelfItem item, float width, float aspect, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(512766357);
      ComposerKt.sourceInformation(
         $composer, "C(AppleFeedArtCard)N(item,width:c#ui.unit.Dp,aspect,onClick,onMenu)743@30439L22,741@30339L1553:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(width) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(aspect) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(512766357, $dirty, -1, "com.music.bitchord.desktop.AppleFeedArtCard (DesktopAppleBrowsePages.kt:740)");
         }

         Modifier var10000 = AspectRatioKt.aspectRatio$default(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width), aspect, false, 2, null
         );
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopArtHoverShade(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               $composer,
               0
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         Modifier var108;
         if (onMenu == null) {
            $composer.startReplaceGroup(-1152759491);
            $composer.endReplaceGroup();
            var108 = Modifier.Companion;
         } else {
            $composer.startReplaceGroup(-1152758738);
            ComposerKt.sourceInformation($composer, "744@30565L12");
            var108 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composer, -1152758335, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer propagateMinConstraints$iv = $composer;
            boolean invalid$iv = ($dirty & 57344) == 16384;
            int $i$f$cache = 0;
            Object it$iv = propagateMinConstraints$iv.rememberedValue();
            int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               Modifier var77 = var108;
               Modifier var76 = var10000;
               int var15/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedArtCard$1 */ = 0;
               Function0 var78 = DesktopAppleBrowsePagesKt::AppleFeedArtCard_DzVHIIc$lambda$0$0;
               var10000 = var76;
               var108 = var77;
               Object value$iv = var78;
               propagateMinConstraints$iv.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var82 = (Function0)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier var80 = ContextClick_jvmKt.contextClick(var108, var82);
            $composer.endReplaceGroup();
            var108 = var80;
         }

         Modifier var81 = var10000.then(var108);
         Composer var85 = $composer;
         byte var86 = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var85, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var89 = var81;
         MeasurePolicy var90 = measurePolicy$iv;
         Composer $composer$iv$iv = var85;
         int $changed$iv$iv = 112 & var86 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var89);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var90, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var86 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$AppleFeedArtCard_DzVHIIc_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleFeedArtCard$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 883691262, "C746@30596L147,751@30752L291,760@31052L834:DesktopAppleBrowsePages.kt#crriy5");
         String var103 = item.getThumbnailUrl();
         var108 = $this$AppleFeedArtCard_DzVHIIc_u24lambda_u241.matchParentSize(Modifier.Companion);
         int $this$dp$ivx = 240;
         int $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var103,
            var108,
            null,
            null,
            Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(width, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)) > 0 ? 800 : 500,
            $composerx,
            0,
            12
         );
         var10000 = $this$AppleFeedArtCard_DzVHIIc_u24lambda_u241.matchParentSize(Modifier.Companion);
         Companion var110 = Brush.Companion;
         Pair[] var91 = new Pair[]{
            TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
            TuplesKt.to(0.45F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
            TuplesKt.to(
               1.0F,
               Color.box_impl/* $VF was: box-impl */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.82F, 0.0F, 0.0F, 0.0F, 14, null
                  )
               )
            )
         };
         BoxKt.Box(
            BackgroundKt.background$default(
               var10000,
               Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(var110, var91, 0.0F, 0.0F, 0, 14, null),
               null,
               0.0F,
               6,
               null
            ),
            $composerx,
            0
         );
         var10000 = $this$AppleFeedArtCard_DzVHIIc_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getBottomStart());
         $this$dp$ivx = 16;
         $i$f$getDpx = 0;
         Modifier var93 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$iv = var93;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$iv);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$AppleFeedArtCard_DzVHIIc_u24lambda_u241_u240 = ColumnScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedArtCard$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1884864197, "C772@31539L337:DesktopAppleBrowsePages.kt#crriy5");
         if (!StringsKt.isBlank(item.getSubtitle())) {
            $composerxx.startReplaceGroup(1884900962);
            ComposerKt.sourceInformation($composerxx, "762@31177L335");
            String var64 = item.getSubtitle();
            long var65 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.72F, 0.0F, 0.0F, 0.0F, 14, null
            );
            long var67 = TextUnitKt.getSp(11);
            long var69 = TextUnitKt.getSp(14);
            FontWeight var71 = FontWeight.Companion.getBold();
            int var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var64, null, var65, null, var67, null, var71, null, 0L, null, null, var69, var72, false, 1, 0, null, null, $composerxx, 1597824, 25008, 239530
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(1885236785);
            $composerxx.endReplaceGroup();
         }

         String var96 = item.getTitle();
         long var97 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         long var98 = TextUnitKt.getSp(15);
         long var99 = TextUnitKt.getSp(19);
         FontWeight var100 = FontWeight.Companion.getBold();
         int var101 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 3;
         int $i$f$getDpxx = 0;
         Modifier var75 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var96, var75, var97, null, var98, null, var100, null, 0L, null, null, var99, var101, false, 2, 0, null, null, $composerxx, 1597872, 25008, 239528
         );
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
         ComposerKt.sourceInformationMarkerEnd(var85);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var107 = $composer.endRestartGroup();
      if (var107 != null) {
         var107.updateScope(DesktopAppleBrowsePagesKt::AppleFeedArtCard_DzVHIIc$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -939439631, startOffset = 31916, endOffset = 33183)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedCover_DzVHIIc/* $VF was: AppleFeedCover-DzVHIIc */(
      ShelfItem item, float width, float aspect, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-939439631);
      ComposerKt.sourceInformation(
         $composer, "C(AppleFeedCover)N(item,width:c#ui.unit.Dp,aspect,onClick,onMenu)794@32051L1130:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(width) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(aspect) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-939439631, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCover (DesktopAppleBrowsePages.kt:793)");
         }

         Modifier modifier$iv = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width);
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
         ColumnScope $this$AppleFeedCover_DzVHIIc_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedCover$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -198988736, "C806@32599L264:DesktopAppleBrowsePages.kt#crriy5");
         if (DesktopAppleBrowseClientKt.isAppleMoodTile(item)) {
            $composerx.startReplaceGroup(-198992612);
            ComposerKt.sourceInformation($composerx, "796@32133L39");
            AppleFeedMoodArt(item, onClick, onMenu, $composerx, 14 & $dirty | 112 & $dirty >> 6 | 896 & $dirty >> 6);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-198913655);
            ComposerKt.sourceInformation($composerx, "801@32363L22,798@32202L378");
            String var10000 = item.getThumbnailUrl();
            Modifier var10001 = AspectRatioKt.aspectRatio$default(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width), aspect, false, 2, null
            );
            int $this$dp$iv = 7;
            int $i$f$getDp = 0;
            var10001 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               DesktopHoverKt.desktopArtHoverShade(
                  ClipKt.clip(
                     var10001,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                     )
                  ),
                  $composerx,
                  0
               ),
               false,
               null,
               null,
               null,
               onClick,
               15,
               null
            );
            Modifier var10002;
            if (onMenu == null) {
               $composerx.startReplaceGroup(-1530428881);
               $composerx.endReplaceGroup();
               var10002 = Modifier.Companion;
            } else {
               $composerx.startReplaceGroup(-1530428128);
               ComposerKt.sourceInformation($composerx, "802@32497L12");
               var10002 = Modifier.Companion;
               ComposerKt.sourceInformationMarkerStart($composerx, -1530427725, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
               Composer $this$cache$iv = $composerx;
               boolean invalid$iv = ($dirty & 57344) == 16384;
               int $i$f$cache = 0;
               Object it$iv = $this$cache$iv.rememberedValue();
               int var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10003;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10003 = it$iv;
               } else {
                  Modifier var43 = var10002;
                  Modifier var44 = var10001;
                  String var45 = var10000;
                  int var46/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCover$1$1 */ = 0;
                  Function0 var47 = DesktopAppleBrowsePagesKt::AppleFeedCover_DzVHIIc$lambda$0$0$0;
                  var10000 = var45;
                  var10001 = var44;
                  var10002 = var43;
                  Object value$iv = var47;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10003 = value$iv;
               }

               Function0 var62 = (Function0)var10003;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               Modifier var58 = ContextClick_jvmKt.contextClick(var10002, var62);
               $composerx.endReplaceGroup();
               var10002 = var58;
            }

            var10001 = var10001.then(var10002);
            $this$dp$iv = 240;
            $i$f$getDp = 0;
            DesktopArtworkKt.DesktopArtwork(
               var10000,
               var10001,
               null,
               null,
               Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(width, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) > 0 ? 800 : 400,
               $composerx,
               0,
               12
            );
            $composerx.endReplaceGroup();
         }

         String var60 = item.getTitle();
         long var49 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var51 = TextUnitKt.getSp(12);
         long var53 = TextUnitKt.getSp(15);
         int var64 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var70 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var66 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var70, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var60, var66, var49, null, var51, null, null, null, 0L, null, null, var53, var64, false, 1, 0, null, null, $composerx, 25008, 25008, 239592
         );
         if (!StringsKt.isBlank(item.getSubtitle())) {
            $composerx.startReplaceGroup(-198194300);
            ComposerKt.sourceInformation($composerx, "816@32918L247");
            var60 = item.getSubtitle();
            var49 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var51 = TextUnitKt.getSp(12);
            var53 = TextUnitKt.getSp(15);
            var64 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var60, null, var49, null, var51, null, null, null, 0L, null, null, var53, var64, false, 1, 0, null, null, $composerx, 24960, 25008, 239594
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-197947013);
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

      ScopeUpdateScope var71 = $composer.endRestartGroup();
      if (var71 != null) {
         var71.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCover_DzVHIIc$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -497512766, startOffset = 33534, endOffset = 34436)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedMoodArt(ShelfItem item, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-497512766);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleFeedMoodArt)N(item,onClick,onMenu)837@33640L39,838@33711L25,839@33794L16,845@34089L24,841@33895L539:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-497512766, $dirty, -1, "com.music.bitchord.desktop.AppleFeedMoodArt (DesktopAppleBrowsePages.kt:836)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1368394839, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer animated$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = animated$delegate.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedMoodArt$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            animated$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State animated$delegatex = SnapshotStateKt.collectAsState(DesktopPlayerSettings.INSTANCE.getAnimatedCanvas(), null, $composer, 0, 1);
         String clip = AppleFeedMoodArt$lambda$2(animated$delegatex) ? DesktopApplePersonalFeed.INSTANCE.motionFor(item) : null;
         Modifier var61 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
         $i$f$cache = 7;
         it$iv = 0;
         var61 = DesktopHoverKt.desktopArtShade(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               HoverableKt.hoverable$default(
                  ClipKt.clip(
                     var61,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache)
                     )
                  ),
                  interaction,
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
            ),
            AppleFeedMoodArt$lambda$1(hovered$delegatex),
            $composer,
            0
         );
         Modifier var64;
         if (onMenu == null) {
            $composer.startReplaceGroup(-1368378486);
            $composer.endReplaceGroup();
            var64 = Modifier.Companion;
         } else {
            $composer.startReplaceGroup(-1368377733);
            ComposerKt.sourceInformation($composer, "846@34188L12");
            var64 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composer, -1368377330, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer var51 = $composer;
            boolean invalid$ivx = ($dirty & 896) == 256;
            int $i$f$cachex = 0;
            Object it$ivx = var51.rememberedValue();
            int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10002;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var10002 = it$ivx;
            } else {
               Modifier var39 = var64;
               Modifier var38 = var61;
               int var17/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedMoodArt$1 */ = 0;
               Function0 var40 = DesktopAppleBrowsePagesKt::AppleFeedMoodArt$lambda$3$0;
               var61 = var38;
               var64 = var39;
               Object value$iv = var40;
               var51.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            it$iv = (Function0)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier var46 = ContextClick_jvmKt.contextClick(var64, (Function0<Unit>)it$iv);
            $composer.endReplaceGroup();
            var64 = var46;
         }

         Modifier var47 = var61.then(var64);
         Composer var55 = $composer;
         byte var56 = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var55, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var59 = var47;
         MeasurePolicy var60 = measurePolicy$iv;
         Composer $composer$iv$iv = var55;
         int $changed$iv$iv = 112 & var56 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var59);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var60, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var56 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$AppleFeedMoodArt_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleFeedMoodArt$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1137051414, "C848@34219L71:DesktopAppleBrowsePages.kt#crriy5");
         DesktopArtworkKt.DesktopArtwork(
            item.getThumbnailUrl(), $this$AppleFeedMoodArt_u24lambda_u244.matchParentSize(Modifier.Companion), null, null, 400, $composerx, 24576, 12
         );
         if (AppleFeedMoodArt$lambda$1(hovered$delegatex) && clip != null) {
            $composerx.startReplaceGroup(1137156162);
            ComposerKt.sourceInformation($composerx, "850@34342L76");
            DesktopCanvasKt.DesktopCanvasView(
               clip, $this$AppleFeedMoodArt_u24lambda_u244.matchParentSize(Modifier.Companion), false, null, null, 0, false, $composerx, 1572864, 60
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1137252262);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var55);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var63 = $composer.endRestartGroup();
      if (var63 != null) {
         var63.updateScope(DesktopAppleBrowsePagesKt::AppleFeedMoodArt$lambda$5);
      }
   }

   @FunctionKeyMeta(key = -1360302316, startOffset = 34458, endOffset = 35297)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleFeedCircle_uFdPcIQ/* $VF was: AppleFeedCircle-uFdPcIQ */(
      ShelfItem item, float width, Function0<Unit> onClick, Function0<Unit> onMenu, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-1360302316);
      ComposerKt.sourceInformation($composer, "C(AppleFeedCircle)N(item,width:c#ui.unit.Dp,onClick,onMenu)862@34575L720:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(width) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onMenu) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1360302316, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCircle (DesktopAppleBrowsePages.kt:861)");
         }

         Modifier modifier$iv = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width);
         Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         Composer $composer$iv = $composer;
         int $changed$iv = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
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
         ColumnScope $this$AppleFeedCircle_uFdPcIQ_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedCircle$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1239901815, "C866@34782L22,863@34667L291,870@34967L322:DesktopAppleBrowsePages.kt#crriy5");
         String var10000 = item.getThumbnailUrl();
         Modifier var10001 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopArtHoverShade(
               ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, width), RoundedCornerShapeKt.getCircleShape()), $composerx, 0
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         Modifier var63;
         if (onMenu == null) {
            $composerx.startReplaceGroup(-652733754);
            $composerx.endReplaceGroup();
            var63 = Modifier.Companion;
         } else {
            $composerx.startReplaceGroup(-652733001);
            ComposerKt.sourceInformation($composerx, "867@34912L12");
            var63 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composerx, -652732598, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer $this$cache$iv = $composerx;
            boolean invalid$iv = ($dirty & 7168) == 2048;
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               Modifier var40 = var63;
               Modifier var41 = var10001;
               String var42 = var10000;
               int var43/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCircle$1$1 */ = 0;
               Function0 var44 = DesktopAppleBrowsePagesKt::AppleFeedCircle_uFdPcIQ$lambda$0$0$0;
               var10000 = var42;
               var10001 = var41;
               var63 = var40;
               Object value$iv = var44;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var46 = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var47 = ContextClick_jvmKt.contextClick(var63, var46);
            $composerx.endReplaceGroup();
            var63 = var47;
         }

         DesktopArtworkKt.DesktopArtwork(var10000, var10001.then(var63), null, null, 400, $composerx, 24576, 12);
         String var60 = item.getTitle();
         long var48 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var50 = TextUnitKt.getSp(13);
         long var52 = TextUnitKt.getSp(16);
         int var58 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         int var59 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         Modifier var61 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         Modifier var56 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var61, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var60,
            var56,
            var48,
            null,
            var50,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var59),
            var52,
            var58,
            false,
            1,
            0,
            null,
            null,
            $composerx,
            25008,
            25008,
            238568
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

      ScopeUpdateScope var62 = $composer.endRestartGroup();
      if (var62 != null) {
         var62.updateScope(DesktopAppleBrowsePagesKt::AppleFeedCircle_uFdPcIQ$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1104643222, startOffset = 35319, endOffset = 35889)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseRecentShelf(
      HomeShelf shelf,
      Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemMenu,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-1104643222);
      ComposerKt.sourceInformation(
         $composer, "C(AppleBrowseRecentShelf)N(shelf,onItemClick,onItemMenu)894@35757L57,895@35837L43,891@35598L289:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shelf) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemMenu) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1104643222, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseRecentShelf (DesktopAppleBrowsePages.kt:888)");
         }

         Iterable $this$map$iv = shelf.getItems();
         String var15 = shelf.getTitle();
         int $i$f$map = 0;
         Iterable invalid$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : invalid$iv) {
            ShelfItem value$iv = (ShelfItem)item$iv$iv;
            Collection var16 = destination$iv$iv;
            int var14/* $VF was: $i$a$-map-DesktopAppleBrowsePagesKt$AppleBrowseRecentShelf$1 */ = 0;
            var16.add(new AppleSongLine(value$iv.getTitle(), value$iv.getSubtitle(), value$iv.getThumbnailUrl()));
         }

         List var10001 = (List)destination$iv$iv;
         String var10000 = var15;
         ComposerKt.sourceInformationMarkerStart($composer, -705200157, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var22 = $composer;
         boolean invalid$ivx = ($dirty & 112) == 32 | $composer.changedInstance(shelf);
         int $i$f$cache = 0;
         $i$f$mapTo = (int)var22.rememberedValue();
         int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$ivx && $i$f$mapTo != Composer.Companion.getEmpty()) {
            var10002 = $i$f$mapTo;
         } else {
            List var38 = var10001;
            var15 = var15;
            int var32/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseRecentShelf$2 */ = 0;
            Function1 var17 = DesktopAppleBrowsePagesKt::AppleBrowseRecentShelf$lambda$1$0;
            var10000 = var15;
            var10001 = var38;
            Object value$iv = var17;
            var22.updateRememberedValue(value$iv);
            var10002 = (Function1)value$iv;
         }

         Function1 var20 = var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10002 = var20;
         ComposerKt.sourceInformationMarkerStart($composer, -705197611, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var23 = $composer;
         boolean invalid$ivxx = ($dirty & 896) == 256 | $composer.changedInstance(shelf);
         int $i$f$cachex = 0;
         $i$f$mapTo = (int)var23.rememberedValue();
         var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$ivxx && $i$f$mapTo != Composer.Companion.getEmpty()) {
            var10003 = $i$f$mapTo;
         } else {
            Function1 var40 = var20;
            List var39 = var10001;
            var15 = var10000;
            int var33/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseRecentShelf$3 */ = 0;
            Function1 var18 = DesktopAppleBrowsePagesKt::AppleBrowseRecentShelf$lambda$2$0;
            var10000 = var15;
            var10001 = var39;
            var10002 = var40;
            Object value$iv = var18;
            var23.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function1 var21 = (Function1)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         AppleFeedTracksShelf_eHTjO5g/* $VF was: AppleFeedTracksShelf-eHTjO5g */(var10000, var10001, var10002, var21, false, 0.0F, 0, null, $composer, 0, 240);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var41 = $composer.endRestartGroup();
      if (var41 != null) {
         var41.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseRecentShelf$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 1353622413, startOffset = 36275, endOffset = 42439)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleCollectionPage(
      @NotNull String title,
      @Nullable String credit,
      @Nullable String coverUrl,
      @Nullable String appleId,
      @NotNull UiState<? extends List<HomeShelf>> state,
      @NotNull LazyListState listState,
      @NotNull PaddingValues contentPadding,
      boolean animatedCanvas,
      @NotNull Function0<Unit> onPlay,
      @NotNull Function0<Unit> onShuffle,
      @NotNull Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      @NotNull Function1<? super ShelfItem, Unit> onItemMenu,
      @NotNull Function0<Unit> onRetry,
      @Nullable Function1<? super String, Unit> onArtistClick,
      @Nullable Function2<? super String, ? super String, Unit> onAlbumByName,
      boolean showsAlbum,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var19
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(listState, "listState");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      Intrinsics.checkNotNullParameter(onShuffle, "onShuffle");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      Intrinsics.checkNotNullParameter(onItemMenu, "onItemMenu");
      Intrinsics.checkNotNullParameter(onRetry, "onRetry");
      $composer = $composer.startRestartGroup(1353622413);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleCollectionPage)N(title,credit,coverUrl,appleId,state,listState,contentPadding,animatedCanvas,onPlay,onShuffle,onItemClick,onItemMenu,onRetry,onArtistClick,onAlbumByName,showsAlbum)937@37777L36,945@38365L19,947@38434L4003,943@38273L4164:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(credit) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(coverUrl) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(appleId) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(state) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(listState) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(animatedCanvas) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onShuffle) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onItemClick) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onItemMenu) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onRetry) ? 256 : 128;
      }

      if ((var19 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onArtistClick) ? 2048 : 1024;
      }

      if ((var19 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onAlbumByName) ? 16384 : 8192;
      }

      if ((var19 & 32768) != 0) {
         $dirty1 |= 196608;
      } else if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(showsAlbum) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 74899) != 74898, $dirty & 1)) {
         if ((var19 & 8192) != 0) {
            onArtistClick = null;
         }

         if ((var19 & 16384) != 0) {
            onAlbumByName = null;
         }

         if ((var19 & 32768) != 0) {
            showsAlbum = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1353622413, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopAppleCollectionPage (DesktopAppleBrowsePages.kt:930)");
         }

         List var10000 = (state instanceof Success ? (Success)state : null) != null ? (List)(state instanceof Success ? (Success)state : null).getData() : null;
         if (var10000 == null) {
            var10000 = CollectionsKt.emptyList();
         }

         List shelves = var10000;
         Iterable $this$flatMap$iv = shelves;
         int $i$f$flatMap = 0;
         Iterable $i$f$filter = $this$flatMap$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$flatMapTo = 0;

         for (Object element$iv$iv : $i$f$filter) {
            HomeShelf it = (HomeShelf)element$iv$iv;
            int var32/* $VF was: $i$a$-flatMap-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$tracks$1 */ = 0;
            Iterable list$iv$iv = it.getItems();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
         }

         $this$flatMap$iv = (Iterable & List)destination$iv$iv;
         $i$f$flatMap = 0;
         $i$f$filter = $this$flatMap$iv;
         destination$iv$iv = new ArrayList();
         $i$f$flatMapTo = 0;

         for (Object element$iv$iv : $i$f$filter) {
            ShelfItem it = (ShelfItem)element$iv$iv;
            int var91/* $VF was: $i$a$-filter-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$tracks$2 */ = 0;
            if (DesktopAppleBrowseClientKt.isAppleSong(it)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List tracks = (List)destination$iv$iv;
         Iterable $this$map$iv = shelves;
         int $i$f$map = 0;
         Iterable var67 = $this$map$iv;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : var67) {
            HomeShelf var92 = (HomeShelf)item$iv$iv;
            Collection var46 = destination$iv$ivx;
            int var33/* $VF was: $i$a$-map-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$extras$1 */ = 0;
            Iterable $i$f$cache = var92.getItems();
            Object it$iv = null;
            HomeShelf var36 = var92;
            int $i$f$filterNot = 0;
            Iterable value$iv = $i$f$cache;
            var destination$iv$ivxx = new ArrayList();
            int $i$f$filterNotTo = 0;

            for (Object element$iv$iv : value$iv) {
               ShelfItem it = (ShelfItem)element$iv$iv;
               int var44/* $VF was: $i$a$-filterNot-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$extras$1$1 */ = 0;
               if (!DesktopAppleBrowseClientKt.isAppleSong(it)) {
                  destination$iv$ivxx.add(element$iv$iv);
               }
            }

            List var45 = (List)destination$iv$ivxx;
            var46.add(HomeShelf.copy$default(var36, (String)it$iv, var45, null, null, null, null, 0, 125, null));
         }

         var var61 = (Iterable & List)destination$iv$ivx;
         int $i$f$filterx = 0;
         var67 = var61;
         var destination$iv$ivxx = new ArrayList();
         $i$f$mapTo = 0;

         for (Object element$iv$iv : var67) {
            HomeShelf it = (HomeShelf)element$iv$iv;
            int var97/* $VF was: $i$a$-filter-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$extras$2 */ = 0;
            if (!it.getItems().isEmpty()) {
               destination$iv$ivxx.add(element$iv$iv);
            }
         }

         label341: {
            $this$flatMap$iv = (List)destination$iv$ivxx;
            tint = DesktopArtworkPaletteKt.rememberDesktopArtworkTint(coverUrl, $composer, 14 & $dirty >> 6);
            if (showsAlbum) {
               var $this$any$iv = tracks;
               $i$f$mapTo = 0;
               boolean var120;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var120 = false;
               } else {
                  label442: {
                     for (Object element$iv : $this$any$iv) {
                        ShelfItem it = (ShelfItem)element$iv;
                        int var98/* $VF was: $i$a$-any-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$albumColumn$1 */ = 0;
                        DesktopAppleBrowseClient.TrackDetail var119 = DesktopAppleBrowseClient.INSTANCE.trackDetail(it);
                        CharSequence var101 = var119 != null ? var119.getAlbum() : null;
                        if (var101 != null && !StringsKt.isBlank(var101)) {
                           var120 = true;
                           break label442;
                        }
                     }

                     var120 = false;
                  }
               }

               if (var120) {
                  var121 = true;
                  break label341;
               }
            }

            var121 = false;
         }

         boolean albumColumn = var121;
         Iterable $this$mapNotNull$iv = tracks;
         int $i$f$mapNotNull = 0;
         Iterable var95 = $this$mapNotNull$iv;
         var destination$iv$ivxxx = new ArrayList();
         int $i$f$mapNotNullTo = 0;
         Iterable $this$forEach$iv$iv$iv = var95;
         int $i$f$forEach = 0;

         for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Object element$iv$iv = element$iv$iv$iv;
            int var113/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
            ShelfItem it = (ShelfItem)element$iv$iv;
            int var115/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$totalMs$1 */ = 0;
            DesktopAppleBrowseClient.TrackDetail var122 = DesktopAppleBrowseClient.INSTANCE.trackDetail(it);
            Long var123 = var122 != null ? var122.getDurationMs() : null;
            if (var123 != null) {
               Object it$iv$iv = var123;
               int var117/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
               destination$iv$ivxxx.add(it$iv$iv);
            }
         }

         long totalMs = CollectionsKt.sumOfLong(destination$iv$ivxxx);
         Modifier var124 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.DesktopPageGround($composer, 0), null, 2, null
         );
         LazyListState var10001 = listState;
         PaddingValues var10002 = contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -543878704, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var96 = $composer;
         boolean invalid$iv = $composer.changed(tint)
            | ($dirty & 14) == 4
            | ($dirty & 112) == 32
            | ($dirty & 896) == 256
            | ($dirty & 7168) == 2048
            | $composer.changedInstance(tracks)
            | ($dirty & 29360128) == 8388608
            | ($dirty & 234881024) == 67108864
            | ($dirty & 1879048192) == 536870912
            | $composer.changedInstance(state)
            | ($dirty1 & 896) == 256
            | $composer.changed(albumColumn)
            | ($dirty1 & 14) == 4
            | ($dirty1 & 112) == 32
            | ($dirty1 & 7168) == 2048
            | ($dirty1 & 57344) == 16384
            | $composer.changed(totalMs)
            | $composer.changedInstance($this$flatMap$iv);
         $i$f$mapNotNullTo = 0;
         $this$forEach$iv$iv$iv = (Iterable)var96.rememberedValue();
         $i$f$forEach = 0;
         Object var10009;
         if (!invalid$iv && $this$forEach$iv$iv$iv != Composer.Companion.getEmpty()) {
            var10009 = $this$forEach$iv$iv$iv;
         } else {
            Object var54 = null;
            boolean var53 = false;
            Object var52 = null;
            Object var51 = null;
            Object var50 = null;
            boolean var49 = false;
            PaddingValues var48 = contentPadding;
            LazyListState var47 = listState;
            Modifier var118 = var124;
            int var109/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1 */ = 0;
            Function1 var55 = DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0;
            var124 = var118;
            var10001 = var47;
            var10002 = var48;
            var10003 = var49;
            var10004 = var50;
            var10005 = var51;
            var10006 = var52;
            var10007 = var53;
            var10008 = var54;
            Object value$iv = var55;
            var96.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var90 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var124,
            var10001,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var90,
            $composer,
            112 & $dirty >> 12 | 896 & $dirty >> 12,
            504
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var125 = $composer.endRestartGroup();
      if (var125 != null) {
         var125.updateScope(DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$7);
      }
   }

   @FunctionKeyMeta(key = 581540140, startOffset = 42461, endOffset = 43679)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleReleaseCover(
      final String title,
      final String credit,
      String coverUrl,
      final String appleId,
      final String firstArtist,
      final boolean animatedCanvas,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(581540140);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleReleaseCover)N(title,credit,coverUrl,appleId,firstArtist,animatedCanvas)1038@43002L341,1038@42920L423,1051@43348L329:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(credit) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(coverUrl) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(appleId) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(firstArtist) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(animatedCanvas) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(581540140, $dirty, -1, "com.music.bitchord.desktop.AppleReleaseCover (DesktopAppleBrowsePages.kt:1034)");
         }

         Modifier var10000 = null;
         Object[] modifier$iv = new Object[]{title, credit, appleId, animatedCanvas};
         Object[] var10001 = modifier$iv;
         ComposerKt.sourceInformationMarkerStart($composer, 514343713, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = ($dirty & 458752) == 131072 | ($dirty & 14) == 4 | ($dirty & 112) == 32 | ($dirty & 57344) == 16384 | ($dirty & 7168) == 2048;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Object[] var42 = modifier$iv;
            Object var41 = null;
            int var16/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleReleaseCover$canvas$2 */ = 0;
            Function2 var43 = (Function2)(new Function2<ProduceStateScope<DesktopCanvasArtwork>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope var5;
                  DesktopCanvasArtwork var8;
                  label18: {
                     ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                     Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     ProduceStateScope var3x;
                     Object var10000x;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var5 = $this$produceState;
                           if (!animatedCanvas) {
                              var8 = null;
                              break label18;
                           }

                           var3x = $this$produceState;
                           CoroutineContext var6 = Dispatchers.getIO();
                           Function2 var10001x = (Function2)(new Function2<CoroutineScope, Continuation<? super DesktopCanvasArtwork>, Object>(null) {
                              int label;

                              @Override
                              public final Object invokeSuspend(Object $result) {
                                 Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 Object var10000;
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       var10000 = DesktopCanvasClient.INSTANCE;
                                       String var10001 = title;
                                       String var10002 = credit;
                                       if (credit == null) {
                                          var10002 = "";
                                       }

                                       CharSequence var2 = var10002;
                                       String var3 = firstArtist;
                                       if (StringsKt.isBlank(var2)) {
                                          String var6 = var10001;
                                          DesktopCanvasClient var5 = var10000;
                                          int var4/* $VF was: $i$a$-ifBlank-DesktopAppleBrowsePagesKt$AppleReleaseCover$canvas$2$1$1$1 */ = 0;
                                          String var10 = var3;
                                          if (var3 == null) {
                                             var10 = "";
                                          }

                                          String var7 = var10;
                                          var10000 = var5;
                                          var10001 = var6;
                                          var10002 = var7;
                                       } else {
                                          var10002 = var2;
                                       }

                                       var10002 = var10002;
                                       String var10003 = appleId;
                                       Continuation var10004 = this;
                                       this.label = 1;
                                       var10000 = (DesktopCanvasClient)var10000.lookupAlbum(var10001, var10002, var10003, var10004);
                                       if (var10000 == var8) {
                                          return var8;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure($result);
                                       var10000 = (DesktopCanvasClient)$result;
                                       break;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 return var10000;
                              }

                              @Override
                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return new <anonymous constructor>($completion);
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super DesktopCanvasArtwork> p2) {
                                 return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                              }
                           });
                           Continuation var10002x = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                           this.L$1 = var3x;
                           this.label = 1;
                           var10000x = BuildersKt.withContext(var6, var10001x, var10002x);
                           if (var10000x == var4) {
                              return var4;
                           }
                           break;
                        case 1:
                           var3x = (ProduceStateScope)this.L$1;
                           ResultKt.throwOnFailure($result);
                           var10000x = $result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = var3x;
                     var8 = (DesktopCanvasArtwork)var10000x;
                  }

                  var5.setValue(var8);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>((boolean)$completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<DesktopCanvasArtwork> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var10000 = (Modifier)var41;
            var10001 = var42;
            Object value$iv = var43;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var45 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State canvas$delegate = SnapshotStateKt.produceState(var10000, var10001, var45, $composer, 6);
         var10000 = Modifier.Companion;
         int $this$dp$iv = 238;
         int $i$f$getDp = 0;
         Modifier var47 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Composer var51 = $composer;
         it$iv = 6;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var51, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
         Modifier var55 = var47;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var51;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var55);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$AppleReleaseCover_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleReleaseCover$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 2042671935, "C1052@43385L58:DesktopAppleBrowsePages.kt#crriy5");
         DesktopArtworkKt.DesktopArtwork(
            coverUrl, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, 600, $composerx, 24624 | 14 & $dirty >> 6, 12
         );
         DesktopCanvasArtwork var38 = AppleReleaseCover$lambda$1(canvas$delegate);
         if (var38 == null) {
            $composerx.startReplaceGroup(2042744008);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(2042744009);
            ComposerKt.sourceInformation($composerx, "*1054@43478L183");
            DesktopCanvasArtwork it = var38;
            int var40/* $VF was: $i$a$-let-DesktopAppleBrowsePagesKt$AppleReleaseCover$1$1 */ = 0;
            DesktopCanvasKt.DesktopCanvasView(
               it.getUrl(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), false, null, it.getFallbackUrl(), 0, false, $composerx, 1572912, 44
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var51);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var57 = $composer.endRestartGroup();
      if (var57 != null) {
         var57.updateScope(DesktopAppleBrowsePagesKt::AppleReleaseCover$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -2062364261, startOffset = 43797, endOffset = 44357)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleReleasePlay(
      @NotNull String label, @NotNull ImageVector icon, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-2062364261);
      ComposerKt.sourceInformation($composer, "C(AppleReleasePlay)N(label,icon,onClick)1067@43879L476:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(icon) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2062364261, $dirty, -1, "com.music.bitchord.desktop.AppleReleasePlay (DesktopAppleBrowsePages.kt:1066)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 130;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 36;
         $i$f$getDp = 0;
         Modifier var45 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
         androidx.compose.foundation.layout.Arrangement.Horizontal var47 = Arrangement.INSTANCE.getCenter();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var47, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var45;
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
         RowScope $this$AppleReleasePlay_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleReleasePlay$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1288425766, "C1073@44147L70,1074@44226L123:DesktopAppleBrowsePages.kt#crriy5");
         long var34 = Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         Modifier var38 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, label, var38, var34, $composerx, 3456 | 14 & $dirty >> 3 | 112 & $dirty << 3, 0);
         var34 = Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */();
         long var39 = TextUnitKt.getSp(15);
         FontWeight var49 = FontWeight.Companion.getW600();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 0.0F, 14, null
            ),
            var34,
            null,
            var39,
            null,
            var49,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            null,
            $composerx,
            1597872 | 14 & $dirty,
            0,
            262056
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

      ScopeUpdateScope var52 = $composer.endRestartGroup();
      if (var52 != null) {
         var52.updateScope(DesktopAppleBrowsePagesKt::AppleReleasePlay$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -383639657, startOffset = 44462, endOffset = 44850)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleReleaseRound(
      @NotNull String label, @NotNull ImageVector icon, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-383639657);
      ComposerKt.sourceInformation($composer, "C(AppleReleaseRound)N(label,icon,onClick)1081@44545L303:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(icon) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-383639657, $dirty, -1, "com.music.bitchord.desktop.AppleReleaseRound (DesktopAppleBrowsePages.kt:1080)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         Modifier var40 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.04F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            false,
            label,
            null,
            null,
            onClick,
            13,
            null
         );
         Alignment var41 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var41, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var40;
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
         BoxScope $this$AppleReleaseRound_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleReleaseRound$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 506673639, "C1086@44767L75:DesktopAppleBrowsePages.kt#crriy5");
         long var34 = DesktopAppleArtistUiKt.getDesktopAppleText();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 17;
         int $i$f$getDpx = 0;
         Modifier var38 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, label, var38, var34, $composerx, 3456 | 14 & $dirty >> 3 | 112 & $dirty << 3, 0);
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(DesktopAppleBrowsePagesKt::AppleReleaseRound$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1103785017, startOffset = 44873, endOffset = 45506)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleTrackTableHead_3J_VO9M/* $VF was: AppleTrackTableHead-3J-VO9M */(
      long tint, boolean showsAlbum, @Nullable Composer $composer, int $changed, int var5
   ) {
      $composer = $composer.startRestartGroup(1103785017);
      ComposerKt.sourceInformation($composer, "C(AppleTrackTableHead)N(tint:c#ui.graphics.Color,showsAlbum)1092@44945L559:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(tint) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(showsAlbum) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            showsAlbum = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1103785017, $dirty, -1, "com.music.bitchord.desktop.AppleTrackTableHead (DesktopAppleBrowsePages.kt:1091)");
         }

         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         Modifier var38 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         RowScope $this$AppleTrackTableHead_3J_VO9M_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleTrackTableHead$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 729352225, "C1096@45109L93,1097@45211L94,1099@45376L122:DesktopAppleBrowsePages.kt#crriy5");
         float var10002 = showsAlbum ? 42.0F : 50.0F;
         Modifier var10004 = Modifier.Companion;
         int $this$dp$ivx = 7;
         int $i$f$getDpx = 0;
         AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
            $this$AppleTrackTableHead_3J_VO9M_u24lambda_u240,
            "Song",
            var10002,
            tint,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10004, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 0.0F, 14, null
            ),
            0,
            $composerx,
            24624 | 14 & $changedx | 7168 & $dirty << 9,
            16
         );
         var10002 = showsAlbum ? 26.0F : 32.0F;
         var10004 = Modifier.Companion;
         $this$dp$ivx = 10;
         $i$f$getDpx = 0;
         AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
            $this$AppleTrackTableHead_3J_VO9M_u24lambda_u240,
            "Artist",
            var10002,
            tint,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10004, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 11, null
            ),
            0,
            $composerx,
            24624 | 14 & $changedx | 7168 & $dirty << 9,
            16
         );
         if (showsAlbum) {
            $composerx.startReplaceGroup(-1084844446);
            ComposerKt.sourceInformation($composerx, "1098@45330L37");
            AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
               $this$AppleTrackTableHead_3J_VO9M_u24lambda_u240, "Album", 20.0F, tint, null, 0, $composerx, 432 | 14 & $changedx | 7168 & $dirty << 9, 24
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(729596101);
            $composerx.endReplaceGroup();
         }

         var10002 = showsAlbum ? 12.0F : 18.0F;
         var10004 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$ivx = 18;
         $i$f$getDpx = 0;
         AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
            $this$AppleTrackTableHead_3J_VO9M_u24lambda_u240,
            "Time",
            var10002,
            tint,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10004, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 11, null
            ),
            TextAlign.Companion.getEnd_e0LSkKk/* $VF was: getEnd-e0LSkKk */(),
            $composerx,
            24624 | 14 & $changedx | 7168 & $dirty << 9,
            0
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

      ScopeUpdateScope var44 = $composer.endRestartGroup();
      if (var44 != null) {
         var44.updateScope(DesktopAppleBrowsePagesKt::AppleTrackTableHead_3J_VO9M$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -475337907, startOffset = 45528, endOffset = 46182)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
      RowScope $this$AppleTrackHeading_u2dRbZftIg,
      String label,
      float share,
      long tint,
      Modifier modifier,
      int align,
      Composer $composer,
      int $changed,
      int var9
   ) {
      $composer = $composer.startRestartGroup(-475337907);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleTrackHeading)N(label,share,tint:c#ui.graphics.Color,modifier,align:c#ui.text.style.TextAlign)1112@45785L395:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$AppleTrackHeading_u2dRbZftIg) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(share) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(tint) ? 2048 : 1024;
      }

      if ((var9 & 8) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= (var9 & 16) == 0 && $composer.changed(align) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var9 & 16) != 0) {
               $dirty &= -458753;
            }
         } else {
            if ((var9 & 8) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var9 & 16) != 0) {
               align = TextAlign.Companion.getStart_e0LSkKk/* $VF was: getStart-e0LSkKk */();
               $dirty &= -458753;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-475337907, $dirty, -1, "com.music.bitchord.desktop.AppleTrackHeading (DesktopAppleBrowsePages.kt:1111)");
         }

         long var11 = TextUnitKt.getSp(12);
         long var13 = TextUnitKt.getSp(15);
         FontWeight var15 = FontWeight.Companion.getW600();
         Modifier var16 = RowScope.weight$default($this$AppleTrackHeading_u2dRbZftIg, Modifier.Companion, share, false, 2, null).then(modifier);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
            var16,
            tint,
            null,
            var11,
            null,
            var15,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(align),
            var13,
            0,
            false,
            1,
            0,
            null,
            null,
            $composer,
            1597440 | 14 & $dirty >> 3 | 896 & $dirty >> 3,
            24624 | 14 & $dirty >> 15,
            242600
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopAppleBrowsePagesKt::AppleTrackHeading_RbZftIg$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 1269115481, startOffset = 46658, endOffset = 52930)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleTrackTableRow_lVb_Clg/* $VF was: AppleTrackTableRow-lVb_Clg */(
      ShelfItem track,
      String shelfTitle,
      long tint,
      Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      Function1<? super ShelfItem, Unit> onItemMenu,
      Function1<? super String, Unit> onArtistClick,
      boolean showsAlbum,
      Function2<? super String, ? super String, Unit> onAlbumByName,
      Composer $composer,
      int $changed,
      int var11
   ) {
      $composer = $composer.startRestartGroup(1269115481);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleTrackTableRow)N(track,shelfTitle,tint:c#ui.graphics.Color,onItemClick,onItemMenu,onArtistClick,showsAlbum,onAlbumByName)1145@46990L39,1146@47061L25,1147@47105L152,1153@47334L21,1155@47396L5532:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(track) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(shelfTitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(tint) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onItemMenu) ? 16384 : 8192;
      }

      if ((var11 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onArtistClick) ? 131072 : 65536;
      }

      if ((var11 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(showsAlbum) ? 1048576 : 524288;
      }

      if ((var11 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onAlbumByName) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var11 & 32) != 0) {
            onArtistClick = null;
         }

         if ((var11 & 64) != 0) {
            showsAlbum = false;
         }

         if ((var11 & 128) != 0) {
            onAlbumByName = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1269115481, $dirty, -1, "com.music.bitchord.desktop.AppleTrackTableRow (DesktopAppleBrowsePages.kt:1144)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -150724160, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer reveal$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = reveal$delegate.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTrackTableRow$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            reveal$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State reveal$delegatex = AnimateAsStateKt.animateFloatAsState(
            AppleTrackTableRow_lVb_Clg$lambda$1(hovered$delegatex) ? 1.0F : 0.0F,
            AnimationSpecKt.tween$default(140, 0, null, 6, null),
            0.0F,
            "trackReveal",
            null,
            $composer,
            3120,
            20
         );
         DesktopAppleBrowseClient.TrackDetail detail = DesktopAppleBrowseClient.INSTANCE.trackDetail(track);
         ComposerKt.sourceInformationMarkerStart($composer, -150713170, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var197 = $composer;
         boolean invalid$ivx = ($dirty & 57344) == 16384 | $composer.changedInstance(track);
         int $i$f$cachex = 0;
         Object it$ivx = var197.rememberedValue();
         int var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10000 = it$ivx;
         } else {
            int var24/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTrackTableRow$menu$1 */ = 0;
            Object value$iv = DesktopAppleBrowsePagesKt::AppleTrackTableRow_lVb_Clg$lambda$3$0;
            var197.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         it$iv = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function0 menu = (Function0)it$iv;
         it$iv = track.getSubtitle();
         Modifier var198 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            Modifier.Companion, DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         it$ivx = $composer;
         var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv,
            horizontalAlignment$iv,
            (Composer)it$ivx,
            14 & var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3 | 112 & var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3
         );
         Modifier modifier$iv$iv = var198;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$ivx;
         int $changed$iv$iv = 112 & var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 3;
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
         int var39/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var42/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
         int var46/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1033262157, "C1158@47609L126,1165@47985L34,1165@47952L88,1161@47744L5178:DesktopAppleBrowsePages.kt#crriy5"
         );
         Modifier var332 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         double $this$dp$iv = 0.5;
         int $i$f$getDp = 0;
         BoxKt.Box(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var332, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$iv)),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  0.12F * (1.0F - AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex)),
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
            $composerx,
            0
         );
         var332 = HoverableKt.hoverable$default(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), TRACK_ROW_HEIGHT),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  0.045F * AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex),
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
            interaction,
            false,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, 1490696369, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer horizontalArrangement$iv = $composerx;
         boolean invalid$ivxx = ($dirty & 7168) == 2048 | $composer.changedInstance(track) | ($dirty & 112) == 32;
         int $i$f$cachexx = 0;
         Object it$ivxx = horizontalArrangement$iv.rememberedValue();
         int var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10001;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = it$ivxx;
         } else {
            Modifier var54 = var332;
            int var55/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$1 */ = 0;
            Function0 var56 = DesktopAppleBrowsePagesKt::AppleTrackTableRow_lVb_Clg$lambda$4$0$0;
            var332 = var54;
            Object value$iv = var56;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function0 modifier$iv = (Function0)var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var215 = ContextClick_jvmKt.contextClick(
            LongPressOriginKt.longPressMenuClickable(var332, modifier$iv, menu, false, false, $composerx, 0, 12), menu
         );
         androidx.compose.ui.Alignment.Vertical var208 = Alignment.Companion.getCenterVertically();
         Composer var210 = $composerx;
         it$ivxx = 384;
         var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var210, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var208, var210, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
         Modifier var214 = var215;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var210;
         int $changed$iv$ivx = 112 & it$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var214);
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
         int var71/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var74/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxx = $composer$ivx;
         RowScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241 = RowScopeInstance.INSTANCE;
         int var78/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 1433066594, "C1169@48162L1411,1206@49923L37,1202@49755L315,1238@51569L1343:DesktopAppleBrowsePages.kt#crriy5"
         );
         Modifier modifier$ivx = RowScope.weight$default(
            $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241, Modifier.Companion, showsAlbum ? 42.0F : 50.0F, false, 2, null
         );
         androidx.compose.ui.Alignment.Vertical contentAlignment$iv = Alignment.Companion.getCenterVertically();
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         HorizontalOrVertical propagateMinConstraints$iv = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Modifier var225 = modifier$ivx;
         androidx.compose.foundation.layout.Arrangement.Horizontal var230 = propagateMinConstraints$iv;
         androidx.compose.ui.Alignment.Vertical $i$f$Box = contentAlignment$iv;
         Composer measurePolicy$ivxx = $composerxx;
         int $i$f$cachexxx = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            measurePolicy$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(var230, $i$f$Box, measurePolicy$ivxx, 14 & $i$f$cachexxx >> 3 | 112 & $i$f$cachexxx >> 3);
         Modifier $changed$iv$ivxx = var225;
         Object value$iv = measurePolicy$ivxxx;
         Composer compositeKeyHash$iv$ivxx = measurePolicy$ivxx;
         int localMap$iv$ivxx = 112 & $i$f$cachexxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            compositeKeyHash$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(compositeKeyHash$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxxx = compositeKeyHash$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(compositeKeyHash$iv$ivxx, $changed$iv$ivxx);
         Function0 $i$f$ReusableComposeNodexx = ComposeUiNode.Companion.getConstructor();
         Composer $this$Layout_u24lambda_u240$iv$ivxx = compositeKeyHash$iv$ivxx;
         int var99/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 6 | 896 & localMap$iv$ivxx << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$Layout_u24lambda_u240$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($this$Layout_u24lambda_u240$iv$ivxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $this$Layout_u24lambda_u240$iv$ivxx.startReusableNode();
         if ($this$Layout_u24lambda_u240$iv$ivxx.getInserting()) {
            $this$Layout_u24lambda_u240$iv$ivxx.createNode($i$f$ReusableComposeNodexx);
         } else {
            $this$Layout_u24lambda_u240$iv$ivxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($this$Layout_u24lambda_u240$iv$ivxx);
         int var102/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changedxxx = 14 & var99/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ >> 6;
         Composer $composer$ivxx = $this$Layout_u24lambda_u240$iv$ivxx;
         int var105/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var106/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$4 */ = 6 | 112 & $i$f$cachexxx >> 6;
         Composer modifier$ivxx = $composer$ivxx;
         RowScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u240 = RowScopeInstance.INSTANCE;
         int var109/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(modifier$ivxx, -374225984, "C1174@48395L807,1190@49219L340:DesktopAppleBrowsePages.kt#crriy5");
         var332 = Modifier.Companion;
         int $this$dp$ivxx = 7;
         int $i$f$getDpxx = 0;
         var332 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var332, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 0.0F, 14, null
         );
         $this$dp$ivxx = 40;
         $i$f$getDpxx = 0;
         var332 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var332, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $this$dp$ivxx = 5;
         $i$f$getDpxx = 0;
         Modifier var280 = ClipKt.clip(
            var332,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            )
         );
         Composer $i$f$Boxx = modifier$ivxx;
         int $changed$ivxx = 0;
         int $i$f$Boxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$Boxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = (boolean)0;
         MeasurePolicy measurePolicy$ivxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
         Modifier contentAlignment$ivxx = var280;
         MeasurePolicy $composer$ivxxx = measurePolicy$ivxxxx;
         Composer $changed$ivxxx = $i$f$Boxx;
         int $i$f$getDpxxx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $changed$ivxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($changed$ivxxx, 0));
         CompositionLocalMap localMap$iv$ivxxxx = $changed$ivxxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($changed$ivxxx, contentAlignment$ivxx);
         Function0 materialized$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
         Composer factory$iv$iv$ivxx = $changed$ivxxx;
         int $composer$iv$iv$ivxx = 6 | 896 & $i$f$getDpxxx << 6;
         int $i$f$ReusableComposeNodexxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            factory$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!(factory$iv$iv$ivxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         factory$iv$iv$ivxx.startReusableNode();
         if (factory$iv$iv$ivxx.getInserting()) {
            factory$iv$iv$ivxx.createNode(materialized$iv$ivxxxx);
         } else {
            factory$iv$iv$ivxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(factory$iv$iv$ivxx);
         int var130/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, $composer$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int var131/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxxx */ = 14 & $composer$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxx = factory$iv$iv$ivxx;
         int var133/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int var134/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 6 | 112 & $changed$ivxx >> 6;
         Composer $changedxxxx = $composer$ivxxxx;
         BoxScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u240_u240 = BoxScopeInstance.INSTANCE;
         int var137/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($changedxxxx, -1177634602, "C1175@48496L68:DesktopAppleBrowsePages.kt#crriy5");
         DesktopArtworkKt.DesktopArtwork(
            track.getThumbnailUrl(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, 160, $changedxxxx, 24624, 12
         );
         if (AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex) > 0.01F) {
            $changedxxxx.startReplaceGroup(-1177529854);
            ComposerKt.sourceInformation($changedxxxx, "1177@48631L531");
            Modifier var138 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(),
                  0.45F * AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex),
                  0.0F,
                  0.0F,
                  0.0F,
                  14,
                  null
               ),
               null,
               2,
               null
            );
            Alignment contentAlignment$ivxxx = Alignment.Companion.getCenter();
            Composer $composer$ivxxxxx = $changedxxxx;
            byte $changed$ivxxxx = 48;
            int $i$f$Boxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivxx = false;
            MeasurePolicy measurePolicy$ivxxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxxx, propagateMinConstraints$ivxx);
            Modifier modifier$iv$ivx = var138;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxxxxx;
            Composer $composer$iv$ivxx = $composer$ivxxxxx;
            int $changed$iv$ivxxx = 112 & $changed$ivxxxx << 3;
            int $i$f$Layoutxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxxxxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivx);
            Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxxx = $composer$iv$ivxx;
            int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxxx << 6;
            int $i$f$ReusableComposeNodexxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($composer$iv$iv$ivxxx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $composer$iv$iv$ivxxx.startReusableNode();
            if ($composer$iv$iv$ivxxx.getInserting()) {
               $composer$iv$iv$ivxxx.createNode(factory$iv$iv$ivxxx);
            } else {
               $composer$iv$iv$ivxxx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxxx);
            int var158/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy()
            );
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxxxx = $composer$iv$iv$ivxxx;
            int var161/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxxxx = 6 | 112 & $changed$ivxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxxxx;
            BoxScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u240_u240_u240 = BoxScopeInstance.INSTANCE;
            int var165/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -912814477, "C1181@48862L274:DesktopAppleBrowsePages.kt#crriy5");
            ImageVector var166 = BitChordIcons.INSTANCE.getTransportPlay();
            long var167 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            );
            var332 = Modifier.Companion;
            int $this$dp$ivxxx = 16;
            int $i$f$getDpxxxx = 0;
            Modifier var171 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var332, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var166, "Play", var171, var167, $composerxxx, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxx);
            $composer$iv$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
            $changedxxxx.endReplaceGroup();
         } else {
            $changedxxxx.startReplaceGroup(-1176973435);
            $changedxxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($changedxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         factory$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd(factory$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($changed$ivxxx);
         ComposerKt.sourceInformationMarkerEnd($i$f$Boxx);
         String var281 = track.getTitle();
         long var172 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var174 = TextUnitKt.getSp(13);
         long var176 = TextUnitKt.getSp(16);
         int var295 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var332 = RowScope.weight$default($this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u240, Modifier.Companion, 1.0F, false, 2, null);
         int $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         Modifier var299 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var332, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.0F, 11, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var281,
            var299,
            var172,
            null,
            var174,
            null,
            null,
            null,
            0L,
            null,
            null,
            var176,
            var295,
            false,
            1,
            0,
            null,
            null,
            modifier$ivxx,
            24960,
            25008,
            239592
         );
         ComposerKt.sourceInformationMarkerEnd(modifier$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $this$Layout_u24lambda_u240$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(compositeKeyHash$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(measurePolicy$ivxx);
         String var339 = (String)it$iv;
         long var346 = tint;
         boolean var10002 = onArtistClick != null && !StringsKt.isBlank((CharSequence)it$iv);
         ComposerKt.sourceInformationMarkerStart($composerxx, -1616288392, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var220 = $composerxx;
         boolean invalid$ivxxx = ($dirty & 458752) == 131072 | $composer.changed(it$iv);
         $this$dp$ivx = 0;
         $i$f$getDpx = (int)var220.rememberedValue();
         int var240/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object var10003;
         if (!invalid$ivxxx && $i$f$getDpx != Composer.Companion.getEmpty()) {
            var10003 = $i$f$getDpx;
         } else {
            boolean var178 = var10002;
            long var179 = tint;
            String var181 = (String)it$iv;
            int var244/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$2 */ = 0;
            Function0 var182 = DesktopAppleBrowsePagesKt::AppleTrackTableRow_lVb_Clg$lambda$4$1$1$0;
            var339 = var181;
            var346 = var179;
            var10002 = var178;
            Object value$ivx = var182;
            var220.updateRememberedValue(value$ivx);
            var10003 = value$ivx;
         }

         Function0 var216 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier var10004 = RowScope.weight$default(
            $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241, Modifier.Companion, showsAlbum ? 26.0F : 32.0F, false, 2, null
         );
         int $this$dp$ivxxxx = 10;
         int $i$f$getDpxxxx = 0;
         AppleTableLink_8V94_ZQ/* $VF was: AppleTableLink-8V94_ZQ */(
            var339,
            var346,
            var10002,
            var216,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10004, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx), 0.0F, 11, null
            ),
            $composerxx,
            112 & $dirty >> 3,
            0
         );
         if (!showsAlbum) {
            $composerxx.startReplaceGroup(1436286191);
            $composerxx.endReplaceGroup();
         } else {
            label307: {
               $composerxx.startReplaceGroup(1434886014);
               ComposerKt.sourceInformation($composerxx, "1220@50724L725,1216@50541L1001");
               if (detail != null) {
                  String var222 = detail.getAlbum();
                  if (var222 != null) {
                     String var237 = var222;
                     String p0 = var237;
                     $i$f$getDpx = 0;
                     var340 = !StringsKt.isBlank(p0) ? var237 : null;
                     break label307;
                  }
               }

               var340 = null;
            }

            String album = var340;
            String albumUrl = detail != null ? detail.getAlbumUrl() : null;
            Function2 openByName = onAlbumByName;
            boolean byName = album != null && albumUrl == null && openByName != null;
            String var341 = album;
            if (album == null) {
               var341 = "—";
            }

            var346 = tint;
            var10002 = album != null && albumUrl != null || byName;
            ComposerKt.sourceInformationMarkerStart($composerxx, -1616262072, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer var241 = $composerxx;
            boolean invalid$ivxxxx = $composer.changed(album)
               | $composer.changed(albumUrl)
               | ($dirty & 7168) == 2048
               | $composer.changed(it$iv)
               | $composer.changedInstance(track)
               | ($dirty & 112) == 32
               | $composer.changed(byName)
               | ($dirty & 29360128) == 8388608;
            $i$f$cachexxx = 0;
            $i$f$Row = (int)var241.rememberedValue();
            int var252/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (!invalid$ivxxxx && $i$f$Row != Composer.Companion.getEmpty()) {
               var10003 = $i$f$Row;
            } else {
               boolean var327 = var10002;
               long var328 = tint;
               String var329 = var341;
               int var254/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$3 */ = 0;
               Function0 var330 = DesktopAppleBrowsePagesKt::AppleTrackTableRow_lVb_Clg$lambda$4$1$2$0;
               var341 = var329;
               var346 = var328;
               var10002 = var327;
               value$iv = var330;
               var241.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var233 = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            var10004 = RowScope.weight$default($this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241, Modifier.Companion, 20.0F, false, 2, null);
            $i$f$getDpx = 10;
            int $i$f$getDpxxxxx = 0;
            AppleTableLink_8V94_ZQ/* $VF was: AppleTableLink-8V94_ZQ */(
               var341,
               var346,
               var10002,
               var233,
               PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10004, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx), 0.0F, 11, null
               ),
               $composerxx,
               112 & $dirty >> 3,
               0
            );
            $composerxx.endReplaceGroup();
         }

         modifier$ivx = SizeKt.fillMaxHeight$default(
            RowScope.weight$default($this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241, Modifier.Companion, showsAlbum ? 12.0F : 18.0F, false, 2, null),
            0.0F,
            1,
            null
         );
         Composer var229 = $composerxx;
         $i$f$getDpx = 0;
         int $i$f$Boxxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var229, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivxxx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivxx = false;
         MeasurePolicy measurePolicy$ivxxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxxx, propagateMinConstraints$ivxx);
         Modifier var249 = modifier$ivx;
         MeasurePolicy var251 = measurePolicy$ivxxxxx;
         Composer var253 = var229;
         int var255 = 112 & $i$f$getDpx << 3;
         value$iv = 0;
         ComposerKt.sourceInformationMarkerStart(var253, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var253, 0));
         CompositionLocalMap localMap$iv$ivxxxxx = var253.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier(var253, var249);
         Function0 var261 = ComposeUiNode.Companion.getConstructor();
         Composer var262 = var253;
         int var263 = 6 | 896 & var255 << 6;
         int $i$f$ReusableComposeNodexxxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var262, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var262.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var262.startReusableNode();
         if (var262.getInserting()) {
            var262.createNode(var261);
         } else {
            var262.useNode();
         }

         $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var262);
         var99/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var251, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier());
         $i$f$ReusableComposeNodexxx = 14 & var263 >> 6;
         $this$Layout_u24lambda_u240$iv$ivxxx = var262;
         var102/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart($this$Layout_u24lambda_u240$iv$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxxx = 6 | 112 & $i$f$getDpx >> 6;
         $composer$ivxx = $this$Layout_u24lambda_u240$iv$ivxxx;
         BoxScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u243 = BoxScopeInstance.INSTANCE;
         var106/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, -1573283826, "C1239@51654L498:DesktopAppleBrowsePages.kt#crriy5");
         String var274 = appleTrackTime(detail != null ? detail.getDurationMs() : null);
         long var183 = TextUnitKt.getSp(13);
         long var185 = TextUnitKt.getSp(16);
         TextStyle var285 = new TextStyle(
            0L, 0L, null, null, null, null, "tnum", 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777151, null
         );
         $changed$ivxx = TextAlign.Companion.getEnd_e0LSkKk/* $VF was: getEnd-e0LSkKk */();
         var332 = SizeKt.fillMaxWidth$default(
            $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u243.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0F, 1, null
         );
         $i$f$Boxxx = 18;
         propagateMinConstraints$ivx = (boolean)0;
         Modifier var293 = AlphaKt.alpha(
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var332, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Boxxx), 0.0F, 11, null
            ),
            1.0F - AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex)
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var274,
            var293,
            tint,
            null,
            var183,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */($changed$ivxx),
            var185,
            0,
            false,
            1,
            0,
            null,
            var285,
            $composer$ivxx,
            24576 | 896 & $dirty,
            12607536,
            111592
         );
         if (AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex) > 0.01F) {
            $composer$ivxx.startReplaceGroup(-1572769692);
            ComposerKt.sourceInformation($composer$ivxx, "1251@52211L669");
            var332 = $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u243.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
            int $this$dp$ivxxxxx = 10;
            int $i$f$getDpxxxxx = 0;
            var332 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var332, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx), 0.0F, 11, null
            );
            int $this$dp$ivxxxxxx = 28;
            int $i$f$getDpxxxxxx = 0;
            Modifier var277 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var332, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx)),
                     RoundedCornerShapeKt.getCircleShape()
                  ),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                     0.07F * AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex),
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
               false,
               "Song menu",
               null,
               null,
               menu,
               13,
               null
            );
            Alignment var298 = Alignment.Companion.getCenter();
            Composer var300 = $composer$ivxx;
            byte var302 = 48;
            int $i$f$Boxxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var300, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivxxx = false;
            MeasurePolicy measurePolicy$ivxxxxxx = BoxKt.maybeCachedBoxMeasurePolicy(var298, propagateMinConstraints$ivxxx);
            Modifier var294 = var277;
            MeasurePolicy var290 = measurePolicy$ivxxxxxx;
            Composer var292 = var300;
            $i$f$Layoutxxx = 112 & var302 << 3;
            compositeKeyHash$iv$ivxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var292, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxxxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var292, 0));
            CompositionLocalMap localMap$iv$ivxxxxxx = var292.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxxxxx = ComposedModifierKt.materializeModifier(var292, var294);
            Function0 var310 = ComposeUiNode.Companion.getConstructor();
            Composer var311 = var292;
            $i$f$ReusableComposeNodexxxx = 6 | 896 & $i$f$Layoutxxx << 6;
            int $i$f$ReusableComposeNodexxxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var311, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var311.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var311.startReusableNode();
            if (var311.getInserting()) {
               var311.createNode(var310);
            } else {
               var311.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var311);
            var131/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, var290, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxxxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxxx, ComposeUiNode.Companion.getSetModifier());
            int var316 = 14 & $i$f$ReusableComposeNodexxxx >> 6;
            Composer $composer$ivxxxxx = var311;
            var134/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var319 = 6 | 112 & var302 >> 6;
            Composer var320 = $composer$ivxxxxx;
            BoxScope $this$AppleTrackTableRow_lVb_Clg_u24lambda_u244_u241_u243_u240 = BoxScopeInstance.INSTANCE;
            int var322/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleTrackTableRow$1$2$4$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var320, -1972466071, "C1257@52602L256:DesktopAppleBrowsePages.kt#crriy5");
            ImageVector var323 = BitChordIcons.INSTANCE.getEllipsis();
            long var187 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               DesktopAccentKt.getDesktopAccent(), AppleTrackTableRow_lVb_Clg$lambda$2(reveal$delegatex), 0.0F, 0.0F, 0.0F, 14, null
            );
            var332 = Modifier.Companion;
            int $this$dp$ivxxxxxxx = 18;
            int $i$f$getDpxxxxxxx = 0;
            Modifier var326 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var332, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var323, "Song menu", var326, var187, var320, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(var320);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
            var311.endNode();
            ComposerKt.sourceInformationMarkerEnd(var311);
            ComposerKt.sourceInformationMarkerEnd(var292);
            ComposerKt.sourceInformationMarkerEnd(var300);
            $composer$ivxx.endReplaceGroup();
         } else {
            $composer$ivxx.startReplaceGroup(-1572088343);
            $composer$ivxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxxx);
         var262.endNode();
         ComposerKt.sourceInformationMarkerEnd(var262);
         ComposerKt.sourceInformationMarkerEnd(var253);
         ComposerKt.sourceInformationMarkerEnd(var229);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var210);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var190 = $composer.endRestartGroup();
      if (var190 != null) {
         var190.updateScope(DesktopAppleBrowsePagesKt::AppleTrackTableRow_lVb_Clg$lambda$5);
      }
   }

   @FunctionKeyMeta(key = 1581061402, startOffset = 53221, endOffset = 53991)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void AppleTableLink_8V94_ZQ/* $VF was: AppleTableLink-8V94_ZQ */(
      @NotNull String text,
      long tint,
      boolean canOpen,
      @NotNull Function0<Unit> onClick,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var8
   ) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1581061402);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleTableLink)N(text,tint:c#ui.graphics.Color,canOpen,onClick,modifier)1283@53384L39,1284@53455L25,1286@53518L471:DesktopAppleBrowsePages.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(tint) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(canOpen) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var8 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1581061402, $dirty, -1, "com.music.bitchord.desktop.AppleTableLink (DesktopAppleBrowsePages.kt:1282)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1018410207, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer lit = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = lit.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleTableLink$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            lit.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         boolean litx = AppleTableLink_8V94_ZQ$lambda$1(hovered$delegatex) && canOpen;
         long var25 = litx ? DesktopAppleArtistUiKt.getDesktopAppleText() : tint;
         it$iv = TextUnitKt.getSp(13);
         long var28 = TextUnitKt.getSp(16);
         int var19 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextDecoration var20 = litx ? TextDecoration.Companion.getUnderline() : null;
         Modifier var21 = canOpen
            ? ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               HoverableKt.hoverable$default(modifier, interaction, false, 2, null), interaction, null, false, null, null, onClick, 28, null
            )
            : modifier;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            text,
            var21,
            var25,
            null,
            (long)it$iv,
            null,
            null,
            null,
            0L,
            var20,
            null,
            var28,
            var19,
            false,
            1,
            0,
            null,
            null,
            $composer,
            24576 | 14 & $dirty,
            25008,
            239080
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var29 = $composer.endRestartGroup();
      if (var29 != null) {
         var29.updateScope(DesktopAppleBrowsePagesKt::AppleTableLink_8V94_ZQ$lambda$2);
      }
   }

   private static final String appleTrackTime(Long durationMs) {
      if (durationMs != null) {
         long it = durationMs.longValue();
         int var7/* $VF was: $i$a$-let-DesktopAppleBrowsePagesKt$appleTrackTime$seconds$1 */ = 0;
         long seconds = it / 1000L;
         long var10000 = seconds / 60;
         String var3 = "%02d";
         Object[] var4 = new Object[]{seconds % 60};
         var4 = var4;
         String var10001 = String.format(var3, Arrays.copyOf(var4, var4.length));
         Intrinsics.checkNotNullExpressionValue(var10001, "format(...)");
         return var10000 + ":" + var10001;
      } else {
         return "";
      }
   }

   @NotNull
   public static final String appleReleaseFooter(int songs, long totalMs) {
      int minutes = (int)((totalMs + 30000L) / 60000L);
      return songs + " " + (songs == 1 ? "song" : "songs") + ", " + minutes + " " + (minutes == 1 ? "minute" : "minutes");
   }

   public static final long getAppleReleaseMeta() {
      return AppleReleaseMeta;
   }

   public static final float getTRACK_ROW_HEIGHT() {
      return TRACK_ROW_HEIGHT;
   }

   @FunctionKeyMeta(key = -569004567, startOffset = 55001, endOffset = 55696)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseTrackRowSkeleton(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-569004567);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseTrackRowSkeleton)1327@55041L653:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-569004567, $changed, -1, "com.music.bitchord.desktop.AppleBrowseTrackRowSkeleton (DesktopAppleBrowsePages.kt:1326)");
         }

         Modifier modifier$iv = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), TRACK_ROW_HEIGHT),
            DesktopAppKt.getDesktopPageGutter(),
            0.0F,
            2,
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
         int var22/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var25/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$AppleBrowseTrackRowSkeleton_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var29/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleBrowseTrackRowSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -876935482, "C1331@55216L341,1339@55566L46,1340@55621L67:DesktopAppleBrowsePages.kt#crriy5");
         Modifier $this$dp$iv = RowScope.weight$default($this$AppleBrowseTrackRowSkeleton_u24lambda_u240, Modifier.Companion, 50.0F, false, 2, null);
         androidx.compose.ui.Alignment.Vertical $i$f$getDp = Alignment.Companion.getCenterVertically();
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         HorizontalOrVertical var34 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Modifier var70 = $this$dp$iv;
         androidx.compose.foundation.layout.Arrangement.Horizontal var71 = var34;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = $i$f$getDp;
         Composer $composer$ivxx = $composerx;
         short $changed$ivxx = 432;
         int $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            var71, verticalAlignment$ivx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var56/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$AppleBrowseTrackRowSkeleton_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var60/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleBrowseTrackRowSkeleton$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1156863789, "C1336@55404L85,1337@55502L45:DesktopAppleBrowsePages.kt#crriy5");
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivxx = 7;
         int $i$f$getDpxx = 0;
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 0.0F, 14, null
         );
         $this$dp$ivxx = 40;
         $i$f$getDpxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $this$dp$ivxx = 5;
         $i$f$getDpxx = 0;
         SkeletonsKt.ShimmerBox(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
               )
            ),
            null,
            $composerxx,
            0,
            2
         );
         var10000 = RowScope.weight$default($this$AppleBrowseTrackRowSkeleton_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$ivxx = 12;
         $i$f$getDpxx = 0;
         SkeletonsKt.ShimmerBox(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
            null,
            $composerxx,
            0,
            2
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = RowScope.weight$default($this$AppleBrowseTrackRowSkeleton_u24lambda_u240, Modifier.Companion, 32.0F, false, 2, null);
         int $this$dp$ivxxx = 12;
         int $i$f$getDpxxx = 0;
         SkeletonsKt.ShimmerBox(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
            null,
            $composerx,
            0,
            2
         );
         var10000 = RowScope.weight$default($this$AppleBrowseTrackRowSkeleton_u24lambda_u240, Modifier.Companion, 18.0F, false, 2, null);
         int $this$dp$ivxxxx = 12;
         int $i$f$getDpxxxx = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx));
         int $this$dp$ivxxxxx = 18;
         int $i$f$getDpxxxxx = 0;
         SkeletonsKt.ShimmerBox(
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx), 0.0F, 11, null
            ),
            null,
            $composerx,
            0,
            2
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
         var84.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseTrackRowSkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1761052911, startOffset = 55718, endOffset = 56569)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseStations(List<Song> seeds, Function1<? super Song, Unit> onStartStation, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1761052911);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseStations)N(seeds,onStartStation)1346@55799L768:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(seeds) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onStartStation) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1761052911, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseStations (DesktopAppleBrowsePages.kt:1345)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var46 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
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
         Modifier modifier$iv$iv = var46;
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
         ColumnScope $this$AppleBrowseStations_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleBrowseStations$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 443060525, "C1347@55862L107,1348@56016L545,1348@55978L583:DesktopAppleBrowsePages.kt#crriy5");
         Modifier var10001 = Modifier.Companion;
         var10002 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         DesktopAppleArtistUiKt.DesktopAppleHeading(
            "Stations for You",
            PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var10001, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
            $composerx,
            54,
            0
         );
         float var53 = 0.0F;
         $this$dp$ivx = 20;
         $i$f$getDpx = 0;
         float var55 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         ComposerKt.sourceInformationMarkerStart($composerx, -955534276, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var52 = $composerx;
         boolean invalid$iv = $composer.changedInstance(seeds) | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var52.rememberedValue();
         int var38/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var57;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var57 = it$iv;
         } else {
            float var39 = var55;
            float var40 = 0.0F;
            int var41/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseStations$1$1 */ = 0;
            Function1 var42 = DesktopAppleBrowsePagesKt::AppleBrowseStations$lambda$0$0$0;
            var53 = var40;
            var55 = var39;
            Object value$iv = var42;
            var52.updateRememberedValue(value$iv);
            var57 = value$iv;
         }

         Function1 var50 = (Function1)var57;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var53, var55, var50, $composerx, 48, 1);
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
         var54.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseStations$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1295046054, startOffset = 56591, endOffset = 57083)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseCaptions(String title, String subtitle, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1295046054);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseCaptions)N(title,subtitle)1367@56654L204:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1295046054, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseCaptions (DesktopAppleBrowsePages.kt:1366)");
         }

         long var5 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var7 = TextUnitKt.getSp(12);
         long var9 = TextUnitKt.getSp(15);
         FontWeight var11 = FontWeight.Companion.getNormal();
         int var12 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var13 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            var13,
            var5,
            null,
            var7,
            null,
            var11,
            null,
            0L,
            null,
            null,
            var9,
            var12,
            false,
            1,
            0,
            null,
            null,
            $composer,
            1597872 | 14 & $dirty,
            25008,
            239528
         );
         if (!StringsKt.isBlank(subtitle)) {
            $composer.startReplaceGroup(974537209);
            ComposerKt.sourceInformation($composer, "1370@56900L175");
            var5 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var7 = TextUnitKt.getSp(12);
            var9 = TextUnitKt.getSp(15);
            var11 = FontWeight.Companion.getNormal();
            var12 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               subtitle,
               null,
               var5,
               null,
               var7,
               null,
               var11,
               null,
               0L,
               null,
               null,
               var9,
               var12,
               false,
               1,
               0,
               null,
               null,
               $composer,
               1597824 | 14 & $dirty >> 3,
               25008,
               239530
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(974711336);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var22 = $composer.endRestartGroup();
      if (var22 != null) {
         var22.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseCaptions$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 2086464067, startOffset = 57105, endOffset = 59289)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseCategoryRow(
      List<MoodGenre> row, int columns, Function1<? super MoodGenre, Unit> onCategoryClick, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(2086464067);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseCategoryRow)N(row,columns,onCategoryClick)1377@57212L2075:DesktopAppleBrowsePages.kt#crriy5");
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
            ComposerKt.traceEventStart(2086464067, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseCategoryRow (DesktopAppleBrowsePages.kt:1376)");
         }

         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         Modifier var92 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         $i$f$getDp = 20;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var94 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var94, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var92;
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
         RowScope $this$AppleBrowseCategoryRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1830146150, "C:DesktopAppleBrowsePages.kt#crriy5");
         $composerx.startReplaceGroup(1742078402);
         ComposerKt.sourceInformation($composerx, "*1388@57936L30,1395@58206L29,1396@58271L41,1389@57979L1225");
         Iterable $this$forEach$iv = row;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            MoodGenre category = (MoodGenre)element$iv;
            int var39/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1 */ = 0;
            Long var129 = category.getStripeColor();
            long var130;
            if (var129 != null) {
               long it = var129.longValue();
               int var42/* $VF was: $i$a$-let-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1$tone$1 */ = 0;
               var130 = ColorKt.Color((int)it);
            } else {
               var130 = appleBrowseCategoryColor(category.getTitle());
            }

            long tone = var130;
            ComposerKt.sourceInformationMarkerStart($composerx, -159484518, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            Composer contentAlignment$iv = $composerx;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = contentAlignment$iv.rememberedValue();
            int var99/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var131;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var49/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1$artPx$2 */ = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
               contentAlignment$iv.updateRememberedValue(value$iv);
               var131 = value$iv;
            } else {
               var131 = it$iv;
            }

            MutableState modifier$iv = (MutableState)var131;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            MutableState artPx$delegate = modifier$iv;
            Modifier var132 = AspectRatioKt.aspectRatio$default(
               RowScope.weight$default($this$AppleBrowseCategoryRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), 1.7777778F, false, 2, null
            );
            int $this$dp$ivx = 10;
            int $i$f$getDpxx = 0;
            var132 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var132,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               tone,
               null,
               2,
               null
            );
            boolean var10001 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, -159475879, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            contentAlignment$iv = $composerx;
            invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(category);
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var99/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Object var52 = null;
               Object var53 = null;
               Object var54 = null;
               boolean var55 = false;
               Modifier var56 = var132;
               int var117/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1$1 */ = 0;
               Function0 var57 = DesktopAppleBrowsePagesKt::AppleBrowseCategoryRow$lambda$0$0$4$0;
               var132 = var56;
               var10001 = var55;
               var10002 = var54;
               var10003 = var53;
               var10004 = var52;
               Object value$iv = var57;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var121 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var132 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var132, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var121, 15, null
            );
            ComposerKt.sourceInformationMarkerStart($composerx, -159473787, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
            contentAlignment$iv = $composerx;
            invalid$iv = false;
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var99/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var139;
            if (it$iv == Composer.Companion.getEmpty()) {
               Modifier var124 = var132;
               int var118/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1$2 */ = 0;
               var139 = DesktopAppleBrowsePagesKt::AppleBrowseCategoryRow$lambda$0$0$5$0;
               var132 = var124;
               Object value$iv = var139;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var139 = (Function1)value$iv;
            } else {
               var139 = (Function1)it$iv;
            }

            Function1 var122 = var139;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var123 = OnRemeasuredModifierKt.onSizeChanged(var132, var122);
            Composer var112 = $composerx;
            it$iv = 0;
            var99/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var112, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            invalid$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
            Modifier var126 = var123;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var112;
            int $changed$iv$ivx = 112 & it$iv << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var126);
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
            int var71/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var74/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$iv >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$AppleBrowseCategoryRow_u24lambda_u240_u240_u246 = BoxScopeInstance.INSTANCE;
            int var78/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$1$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 188230613, "C1404@58727L22,1401@58533L235,1406@58785L405:DesktopAppleBrowsePages.kt#crriy5");
            String var79 = category.getThumbnailUrl();
            if (var79 != null && !StringsKt.isBlank(var79) && AppleBrowseCategoryRow$lambda$0$0$2(artPx$delegate) > 0) {
               $composerxx.startReplaceGroup(188264495);
               ComposerKt.sourceInformation($composerxx, "1399@58425L73");
               DesktopArtworkKt.DesktopArtwork(
                  category.getThumbnailUrl(),
                  SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
                  null,
                  null,
                  AppleBrowseCategoryRow$lambda$0$0$2(artPx$delegate),
                  $composerxx,
                  48,
                  12
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(188373088);
               $composerxx.endReplaceGroup();
            }

            var132 = $this$AppleBrowseCategoryRow_u24lambda_u240_u240_u246.matchParentSize(Modifier.Companion);
            Companion var140 = Brush.Companion;
            Color[] var127 = new Color[]{
               Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()),
               Color.box_impl/* $VF was: box-impl */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.65F, 0.0F, 0.0F, 0.0F, 14, null
                  )
               )
            };
            BoxKt.Box(
               DesktopHoverKt.desktopArtHoverShade(
                  BackgroundKt.background$default(
                     var132,
                     Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
                        var140, CollectionsKt.listOf(var127), 0.0F, 0.0F, 0, 14, null
                     ),
                     null,
                     0.0F,
                     6,
                     null
                  ),
                  $composerxx,
                  0
               ),
               $composerxx,
               0
            );
            var79 = category.getTitle();
            long var80 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            long var82 = TextUnitKt.getSp(15);
            long var84 = TextUnitKt.getSp(19);
            FontWeight var86 = FontWeight.Companion.getSemiBold();
            int var87 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            var132 = $this$AppleBrowseCategoryRow_u24lambda_u240_u240_u246.align(Modifier.Companion, Alignment.Companion.getBottomStart());
            int $this$dp$ivxx = 14;
            int $i$f$getDpxxx = 0;
            Modifier var90 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var132, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var79, var90, var80, null, var82, null, var86, null, 0L, null, null, var84, var87, false, 2, 0, null, null, $composerxx, 1597824, 25008, 239528
            );
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var112);
         }

         $composerx.endReplaceGroup();
         $composerx.startReplaceGroup(1742135137);
         ComposerKt.sourceInformation($composerx, "*1418@59252L27");
         int var96 = columns - row.size();

         for (int it = 0; it < var96; it++) {
            int var98/* $VF was: $i$a$-repeat-DesktopAppleBrowsePagesKt$AppleBrowseCategoryRow$1$2 */ = 0;
            SpacerKt.Spacer(RowScope.weight$default($this$AppleBrowseCategoryRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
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

      ScopeUpdateScope var137 = $composer.endRestartGroup();
      if (var137 != null) {
         var137.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseCategoryRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -731864537, startOffset = 59311, endOffset = 60317)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseShelfSkeleton(String title, boolean landscape, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-731864537);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseShelfSkeleton)N(title,landscape)1424@59397L918:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if ((var4 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if ((var4 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(landscape) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 1) != 0) {
            title = null;
         }

         if ((var4 & 2) != 0) {
            landscape = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-731864537, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseShelfSkeleton (DesktopAppleBrowsePages.kt:1423)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var47 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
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
         Modifier modifier$iv$iv = var47;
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
         int var29/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$AppleBrowseShelfSkeleton_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleBrowseShelfSkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 783371605, "C1430@59773L536,1430@59735L574:DesktopAppleBrowsePages.kt#crriy5");
         if (title != null) {
            $composerx.startReplaceGroup(783367791);
            ComposerKt.sourceInformation($composerx, "1426@59493L94");
            Modifier var10001 = Modifier.Companion;
            var10002 = DesktopAppKt.getDesktopPageGutter();
            int $this$dp$ivx = 12;
            int $i$f$getDpx = 0;
            DesktopAppleArtistUiKt.DesktopAppleHeading(
               title,
               PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var10001, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               $composerx,
               48 | 14 & $dirty,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(783490954);
            ComposerKt.sourceInformation($composerx, "1428@59617L99");
            var10000 = Modifier.Companion;
            float var65 = DesktopAppKt.getDesktopPageGutter();
            int $this$dp$ivx = 16;
            int $i$f$getDpx = 0;
            var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, var65, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 6, null
            );
            $this$dp$ivx = 160;
            $i$f$getDpx = 0;
            var10000 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            $this$dp$ivx = 18;
            $i$f$getDpx = 0;
            SkeletonsKt.ShimmerBox(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               null,
               $composerx,
               6,
               2
            );
            $composerx.endReplaceGroup();
         }

         float var63 = 0.0F;
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         float var66 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         ComposerKt.sourceInformationMarkerStart($composerx, -1775835563, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer var59 = $composerx;
         boolean invalid$iv = ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var59.rememberedValue();
         int var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var68;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var68 = it$iv;
         } else {
            float var40 = var66;
            float var41 = 0.0F;
            int var42/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleBrowseShelfSkeleton$1$1 */ = 0;
            Function1 var43 = DesktopAppleBrowsePagesKt::AppleBrowseShelfSkeleton$lambda$0$0$0;
            var63 = var41;
            var66 = var40;
            Object value$iv = var43;
            var59.updateRememberedValue(value$iv);
            var68 = value$iv;
         }

         Function1 var54 = (Function1)var68;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var63, var66, var54, $composerx, 48, 1);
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
         var64.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseShelfSkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 578116731, startOffset = 60339, endOffset = 60698)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseCategorySkeleton(int columns, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(578116731);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseCategorySkeleton)N(columns)1447@60391L305:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(columns) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(578116731, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseCategorySkeleton (DesktopAppleBrowsePages.kt:1446)");
         }

         Modifier var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         Modifier var38 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         $i$f$getDp = 20;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var40 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var40, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         RowScope $this$AppleBrowseCategorySkeleton_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleBrowseCategorySkeleton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 795381516, "C:DesktopAppleBrowsePages.kt#crriy5");
         $composerx.startReplaceGroup(-1221268521);
         ComposerKt.sourceInformation($composerx, "*1452@60600L80");

         for (int it = 0; it < columns; it++) {
            int var34/* $VF was: $i$a$-repeat-DesktopAppleBrowsePagesKt$AppleBrowseCategorySkeleton$1$1 */ = 0;
            var10000 = AspectRatioKt.aspectRatio$default(
               RowScope.weight$default($this$AppleBrowseCategorySkeleton_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), 1.7777778F, false, 2, null
            );
            int $this$dp$ivx = 10;
            int $i$f$getDpxx = 0;
            SkeletonsKt.ShimmerBox(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               ),
               $composerx,
               0,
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseCategorySkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1723105158, startOffset = 60720, endOffset = 61141)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseError(String message, Function0<Unit> onRetry, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1723105158);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseError)N(message,onRetry)1459@60785L354:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(message) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onRetry) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1723105158, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseError (DesktopAppleBrowsePages.kt:1458)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float var10001 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$iv = 28;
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
         ColumnScope $this$AppleBrowseError_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleBrowseError$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1224149425, "C1460@60885L62,1461@60956L177:DesktopAppleBrowsePages.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            message,
            null,
            DesktopAppleArtistUiKt.getDesktopAppleSecondary(),
            null,
            TextUnitKt.getSp(13),
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            null,
            $composerx,
            24960 | 14 & $dirty,
            0,
            262122
         );
         Modifier var39 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDpx = 0;
         ButtonKt.TextButton(
            onRetry,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var39, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
            ),
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$378352953$desktopApp(),
            $composerx,
            805306416 | 14 & $dirty >> 3,
            508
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

      ScopeUpdateScope var38 = $composer.endRestartGroup();
      if (var38 != null) {
         var38.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseError$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -144854699, startOffset = 61163, endOffset = 61358)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleBrowseEmpty(String message, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-144854699);
      ComposerKt.sourceInformation($composer, "C(AppleBrowseEmpty)N(message)1469@61207L149:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(message) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-144854699, $dirty, -1, "com.music.bitchord.desktop.AppleBrowseEmpty (DesktopAppleBrowsePages.kt:1468)");
         }

         long var4 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
         long var6 = TextUnitKt.getSp(13);
         Modifier var10000 = Modifier.Companion;
         float var10001 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var8 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            message, var8, var4, null, var6, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 25008 | 14 & $dirty, 0, 262120
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var12 = $composer.endRestartGroup();
      if (var12 != null) {
         var12.updateScope(DesktopAppleBrowsePagesKt::AppleBrowseEmpty$lambda$0);
      }
   }

   public static final boolean isAppleBrowseRecent(@NotNull String $this$isAppleBrowseRecent) {
      Intrinsics.checkNotNullParameter($this$isAppleBrowseRecent, "<this>");
      String[] var1 = new String[]{"recents", "recently played", "recentlyplayed", "gần đây", "最近"};
      Set var10000 = SetsKt.setOf(var1);
      String var2 = StringsKt.trim($this$isAppleBrowseRecent).toString();
      Locale var10001 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var3 = var2.toLowerCase(var10001);
      Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
      return var10000.contains(var3);
   }

   private static final boolean isAppleBrowseDropped(String $this$isAppleBrowseDropped) {
      String var2 = StringsKt.trim($this$isAppleBrowseDropped).toString();
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var3 = var2.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
      String value = var3;
      return StringsKt.contains$default(value, "fresh finds", false, 2, null)
         || StringsKt.contains$default(value, "old favourite", false, 2, null)
         || StringsKt.contains$default(value, "old favorite", false, 2, null);
   }

   public static final boolean isQuietShelfTitle(@NotNull String $this$isQuietShelfTitle) {
      Intrinsics.checkNotNullParameter($this$isQuietShelfTitle, "<this>");
      String var2 = StringsKt.trim($this$isQuietShelfTitle).toString();
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var3 = var2.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
      String value = StringsKt.replace$default(var3, " ", "", false, 4, null);
      return Intrinsics.areEqual(value, "new")
         || Intrinsics.areEqual(value, "albums&singles")
         || Intrinsics.areEqual(value, "newalbum&singles")
         || Intrinsics.areEqual(value, "newalbums&singles");
   }

   private static final long appleBrowseCategoryColor(String title) {
      return switch ((title.hashCode() & 2147483647) % 6) {
         case 0 -> ColorKt.Color(4288042861L);
         case 1 -> ColorKt.Color(4282871187L);
         case 2 -> ColorKt.Color(4286407070L);
         case 3 -> ColorKt.Color(4287131716L);
         case 4 -> ColorKt.Color(4283399285L);
         default -> ColorKt.Color(4288436302L);
      };
   }

   @FunctionKeyMeta(key = -1065072127, startOffset = 4632, endOffset = 4685)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFeedPage$lambda$2$0$0(String $title, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C100@4634L49:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1065072127,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFeedPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:100)"
            );
         }

         int $this$dp$iv = 0;
         int $i$f$getDp = 0;
         AppleBrowsePageTitle_uFdPcIQ/* $VF was: AppleBrowsePageTitle-uFdPcIQ */(
            $title, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), null, $composer, 48, 4
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -791701568, startOffset = 4977, endOffset = 5021)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFeedPage$lambda$2$0$1(UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C107@4979L40:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -791701568, $changed, -1, "com.music.bitchord.desktop.DesktopAppleFeedPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:107)"
            );
         }

         AppleBrowseError(((Error)$state).getMessage(), $onRetry, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1699454381, startOffset = 5683, endOffset = 6093)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFeedPage$lambda$2$0$2(State $hiddenStations$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C121@5705L370:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1699454381, $changed, -1, "com.music.bitchord.desktop.DesktopAppleFeedPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:121)"
            );
         }

         Modifier var10000 = Modifier.Companion;
         float modifier$iv = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float var46 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */(modifier$iv + var46);
         int $this$dp$ivx = 18;
         $this$dp$iv = 0;
         Modifier var45 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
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
         Modifier modifier$iv$iv = var45;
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
         BoxScope $this$DesktopAppleFeedPage_u24lambda_u242_u240_u242_u240 = BoxScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$1$1$3$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -701225367, "C124@5925L28,125@5995L31,122@5810L243:DesktopAppleBrowsePages.kt#crriy5");
         Map var61 = DesktopAppleFeedPage$lambda$0($hiddenStations$delegate);
         DesktopRadioVisibility var32 = DesktopRadioVisibility.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composerx, -853900701, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$iv = $composerx.changedInstance(var32);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var63;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var63 = (KFunction)it$iv;
         } else {
            Map var38 = var61;
            int var39/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$1$1$3$1$1 */ = 0;
            var63 = new Function1<String, Unit>(var32) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopRadioVisibility)this.receiver).show(p0);
               }
            };
            var61 = var38;
            Object value$iv = var63;
            $this$cache$iv.updateRememberedValue(value$iv);
            var63 = (KFunction)value$iv;
         }

         KFunction var41 = var63;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Function1 var64 = (Function1)var41;
         var32 = DesktopRadioVisibility.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composerx, -853898458, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$iv = $composerx.changedInstance(var32);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Function1 var42 = var64;
            Map var57 = var61;
            int var58/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleFeedPage$1$1$3$1$2 */ = 0;
            KFunction var43 = new Function0<Unit>(var32) {
               public final void invoke() {
                  ((DesktopRadioVisibility)this.receiver).showAll();
               }
            };
            var61 = var57;
            var64 = var42;
            Object value$iv = var43;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         var41 = (KFunction)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopHiddenRestoreRow(var61, var64, (Function0<Unit>)var41, $composerx, 0);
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

   private static final Unit DesktopAppleFeedPage$lambda$2$0(
      UiState $state,
      boolean $isNew,
      boolean $recentlyPlayedLoading,
      List $shelves,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $gridded,
      boolean $loadingMore,
      String $title,
      Function0 $onRetry,
      State $hiddenStations$delegate,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1065072127, true, DesktopAppleBrowsePagesKt::DesktopAppleFeedPage$lambda$2$0$0),
         3,
         null
      );
      UiState var13 = $state;
      if (Intrinsics.areEqual(var13, Loading.INSTANCE)) {
         if (!$isNew) {
            LazyListScope.item$default(
               $this$LazyColumn,
               null,
               null,
               ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$_992939378$desktopApp/* $VF was: getLambda$-992939378$desktopApp */(),
               3,
               null
            );
         }

         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$_1012997879$desktopApp/* $VF was: getLambda$-1012997879$desktopApp */(),
            3,
            null
         );
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$1614880306$desktopApp(), 3, null
         );
      } else if (var13 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-791701568, true, DesktopAppleBrowsePagesKt::DesktopAppleFeedPage$lambda$2$0$1),
            3,
            null
         );
      } else {
         if (!(var13 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         if ($recentlyPlayedLoading && !$isNew) {
            LazyListScope.item$default(
               $this$LazyColumn, null, null, ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$1851041350$desktopApp(), 3, null
            );
         }

         if ($isNew) {
            appleBrowseNewShelves($this$LazyColumn, $shelves, $onItemClick, $onItemMenu, $playingRadioKey, $gridded);
         } else {
            appleBrowseHomeShelves($this$LazyColumn, $shelves, $onItemClick, $onItemMenu, $gridded);
         }

         if ($shelves.isEmpty() && !$recentlyPlayedLoading) {
            LazyListScope.item$default(
               $this$LazyColumn, null, null, ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$828632782$desktopApp(), 3, null
            );
         }

         if ($isNew && !DesktopAppleFeedPage$lambda$0($hiddenStations$delegate).isEmpty()) {
            LazyListScope.item$default(
               $this$LazyColumn,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(1699454381, true, DesktopAppleBrowsePagesKt::DesktopAppleFeedPage$lambda$2$0$2),
               3,
               null
            );
         }

         if ($loadingMore) {
            LazyListScope.item$default(
               $this$LazyColumn,
               null,
               null,
               ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$_1724691316$desktopApp/* $VF was: getLambda$-1724691316$desktopApp */(),
               3,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final Map<String, String> DesktopAppleFeedPage$lambda$0(State<? extends Map<String, String>> $hiddenStations$delegate) {
      State $this$getValue$iv = $hiddenStations$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Map<String, String>)$this$getValue$iv.getValue();
   }

   private static final Function0<Unit> DesktopAppleFeedPage$lambda$3(State<? extends Function0<Unit>> $loadMore$delegate) {
      State $this$getValue$iv = $loadMore$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopAppleFeedPage$lambda$5(
      String $title,
      UiState $state,
      LazyListState $listState,
      PaddingValues $contentPadding,
      Function2 $onItemClick,
      Function0 $onRetry,
      Function1 $onItemMenu,
      Function0 $onLoadMore,
      boolean $loadingMore,
      boolean $recentlyPlayedLoading,
      String $playingRadioKey,
      boolean $gridded,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleFeedPage(
         $title,
         $state,
         $listState,
         $contentPadding,
         $onItemClick,
         $onRetry,
         $onItemMenu,
         $onLoadMore,
         $loadingMore,
         $recentlyPlayedLoading,
         $playingRadioKey,
         $gridded,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1450492703, startOffset = 7638, endOffset = 7736)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseHomeShelves$lambda$4$0(
      HomeShelf $shelf, Function2 $onItemClick, Function1 $onItemMenu, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C165@7656L66:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1450492703, $changed, -1, "com.music.bitchord.desktop.appleBrowseHomeShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:165)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf($shelf, $onItemClick, $onItemMenu, null, false, true, false, $composer, 196608, 88);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -64760296, startOffset = 7835, endOffset = 7921)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseHomeShelves$lambda$5$0(
      HomeShelf $shelf, Function2 $onItemClick, Function1 $onItemMenu, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C170@7853L54:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -64760296, $changed, -1, "com.music.bitchord.desktop.appleBrowseHomeShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:170)"
            );
         }

         AppleBrowseRecentShelf($shelf, $onItemClick, $onItemMenu, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -767356135, startOffset = 8113, endOffset = 8188)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseHomeShelves$lambda$6$0(
      HomeShelf $shelf, Function2 $onItemClick, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C176@8131L43:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -767356135, $changed, -1, "com.music.bitchord.desktop.appleBrowseHomeShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:176)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf($shelf, $onItemClick, null, null, false, false, false, $composer, 384, 120);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1643299864, startOffset = 8811, endOffset = 9028)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseHomeShelves$lambda$8$0(
      HomeShelf $shelf, Function2 $onItemClick, Function1 $onItemMenu, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C188@8829L185:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1643299864, $changed, -1, "com.music.bitchord.desktop.appleBrowseHomeShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:188)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf(
            $shelf, $onItemClick, isAppleMoodsShelf($shelf) ? null : $onItemMenu, null, false, false, true, $composer, 1572864, 56
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1747959052, startOffset = 9121, endOffset = 9320)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseHomeShelves$lambda$9$0(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      boolean $gridded,
      int $index,
      Integer $portraitAt,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C198@9135L175:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1747959052, $changed, -1, "com.music.bitchord.desktop.appleBrowseHomeShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:198)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf(
            $shelf, $onItemClick, $onItemMenu, null, false, !$gridded && $portraitAt != null && $index == $portraitAt, $gridded, $composer, 0, 24
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1174589848, startOffset = 10742, endOffset = 10851)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit appleBrowseNewShelves$lambda$0$0(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $gridded,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C236@10756L85:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1174589848, $changed, -1, "com.music.bitchord.desktop.appleBrowseNewShelves.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:236)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf($shelf, $onItemClick, $onItemMenu, $playingRadioKey, false, false, $gridded, $composer, 0, 48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1137217289, startOffset = 11687, endOffset = 11727)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCategories$lambda$0$0$0$0(int $columns, LazyItemScope $this$items, int it, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(it)263@11689L36:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 129) != 128, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1137217289,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCategories.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:263)"
            );
         }

         AppleBrowseCategorySkeleton($columns, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1453284265, startOffset = 11769, endOffset = 11813)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCategories$lambda$0$0$0$1(
      UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C264@11771L40:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1453284265,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCategories.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:264)"
            );
         }

         AppleBrowseError(((Error)$state).getMessage(), $onRetry, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCategories$lambda$0$0$0(
      UiState $state, int $columns, Function0 $onRetry, Function1 $onCategoryClick, LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn, null, null, ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$1151249432$desktopApp(), 3, null
      );
      UiState var5 = $state;
      if (Intrinsics.areEqual(var5, Loading.INSTANCE)) {
         LazyListScope.items$default(
            $this$LazyColumn,
            4,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-1137217289, true, DesktopAppleBrowsePagesKt::DesktopAppleCategories$lambda$0$0$0$0),
            6,
            null
         );
      } else if (var5 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-1453284265, true, DesktopAppleBrowsePagesKt::DesktopAppleCategories$lambda$0$0$0$1),
            3,
            null
         );
      } else {
         if (!(var5 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         Iterable $this$flatMap$iv = (Iterable)((Success)$state).getData();
         int $i$f$flatMap = 0;
         HashSet set$iv = $this$flatMap$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$flatMapTo = 0;

         for (Object element$iv$iv : set$iv) {
            MoodGenreSection it = (MoodGenreSection)element$iv$iv;
            int var15/* $VF was: $i$a$-flatMap-DesktopAppleBrowsePagesKt$DesktopAppleCategories$1$1$1$categories$1 */ = 0;
            Iterable list$iv$iv = it.getItems();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
         }

         $this$flatMap$iv = (Iterable & List)destination$iv$iv;
         $i$f$flatMap = 0;
         set$iv = new HashSet();
         destination$iv$iv = new ArrayList();

         for (Object e$iv : $this$flatMap$iv) {
            MoodGenre it = (MoodGenre)e$iv;
            int var30/* $VF was: $i$a$-distinctBy-DesktopAppleBrowsePagesKt$DesktopAppleCategories$1$1$1$categories$2 */ = 0;
            Object key$iv = TuplesKt.to(it.getBrowseId(), it.getParams());
            if (set$iv.add(key$iv)) {
               destination$iv$iv.add(e$iv);
            }
         }

         List categories = (List)destination$iv$iv;
         LazyListScope var17 = $this$LazyColumn;
         List items$iv = CollectionsKt.chunked(categories, $columns);
         Function1 key$iv = null;
         Function1 contentType$iv = DesktopAppleBrowsePagesKt$DesktopAppleCategories$lambda$0$0$0$$inlined$items$default$1.INSTANCE;
         $i$f$flatMapTo = 0;
         var17.items(
            items$iv.size(),
            null,
            new DesktopAppleBrowsePagesKt$DesktopAppleCategories$lambda$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
            ComposableLambdaKt.composableLambdaInstance(
               802480018,
               true,
               new DesktopAppleBrowsePagesKt$DesktopAppleCategories$lambda$0$0$0$$inlined$items$default$4(items$iv, $columns, $onCategoryClick)
            )
         );
         if (categories.isEmpty()) {
            LazyListScope.item$default(
               $this$LazyColumn, null, null, ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$1206072285$desktopApp(), 3, null
            );
         }
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 264985549, startOffset = 11169, endOffset = 12276)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCategories$lambda$0(
      LazyListState $listState,
      PaddingValues $contentPadding,
      UiState $state,
      Function0 $onRetry,
      Function1 $onCategoryClick,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C255@11378L892,251@11233L1037:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(264985549, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleCategories.<anonymous> (DesktopAppleBrowsePages.kt:250)");
         }

         float var10000 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         int $this$dp$iv = 650;
         int $i$f$getDp = 0;
         int columns = Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) < 0
            ? 2
            : 3;
         Modifier var30 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         LazyListState var10001 = $listState;
         PaddingValues var10002 = $contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1248049705, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance($state)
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
            Modifier var19 = var30;
            int var17/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$DesktopAppleCategories$1$1 */ = 0;
            Function1 var28 = DesktopAppleBrowsePagesKt::DesktopAppleCategories$lambda$0$0$0;
            var30 = var19;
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

         Function1 var29 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var30,
            var10001,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var29,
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

   private static final Unit DesktopAppleCategories$lambda$1(
      UiState $state,
      LazyListState $listState,
      PaddingValues $contentPadding,
      Function1 $onCategoryClick,
      Function0 $onRetry,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAppleCategories($state, $listState, $contentPadding, $onCategoryClick, $onRetry, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowsePageTitle_uFdPcIQ$lambda$1(
      String $title, float $bottomPadding, Function2 $trailing, int $$changed, int $$default, Composer $composer, int $force
   ) {
      AppleBrowsePageTitle_uFdPcIQ/* $VF was: AppleBrowsePageTitle-uFdPcIQ */(
         $title, $bottomPadding, $trailing, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedShelfHeading$lambda$0(
      String $title, Modifier $modifier, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force
   ) {
      AppleFeedShelfHeading($title, $modifier, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean AppleFeedShelfHeading$lambda$2(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit AppleFeedShelfHeading$lambda$4(
      String $title, Modifier $modifier, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force
   ) {
      AppleFeedShelfHeading($title, $modifier, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedTracksShelf_eHTjO5g$lambda$1$0$0$0(
      List $chunks, float $width, List $lines, Function1 $onPlay, Function1 $onOpenMenu, LazyListScope $this$DesktopScrollableRow
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = $chunks;
      Function1 key$iv = null;
      Function1 contentType$iv = DesktopAppleBrowsePagesKt$AppleFeedTracksShelf_eHTjO5g$lambda$1$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new DesktopAppleBrowsePagesKt$AppleFeedTracksShelf_eHTjO5g$lambda$1$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopAppleBrowsePagesKt$AppleFeedTracksShelf_eHTjO5g$lambda$1$0$0$0$$inlined$items$default$4(items$iv, $width, $lines, $onPlay, $onOpenMenu)
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1370770759, startOffset = 19092, endOffset = 19914)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AppleFeedTracksShelf_eHTjO5g$lambda$1$0(
      List $lines, int $rows, Function1 $onPlay, Function1 $onOpenMenu, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C451@19411L493,451@19337L567:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1370770759, $dirty, -1, "com.music.bitchord.desktop.AppleFeedTracksShelf.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:448)"
            );
         }

         int columns = appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(
            AppleFeedLayout.Tracks, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float width = appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
            AppleFeedLayout.Tracks, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), columns
         );
         List chunks = CollectionsKt.chunked(CollectionsKt.getIndices($lines), RangesKt.coerceIn($rows, 1, 8));
         float var10000 = DesktopAppKt.getDesktopPageGutter();
         float var10001 = AppleShelfGap;
         ComposerKt.sourceInformationMarkerStart($composer, -1244249772, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance(chunks)
            | $composer.changed(width)
            | $composer.changedInstance($lines)
            | $composer.changed($onPlay)
            | $composer.changed($onOpenMenu);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            float var20 = var10001;
            float var19 = var10000;
            int var17/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedTracksShelf$2$1$1 */ = 0;
            Function1 var21 = DesktopAppleBrowsePagesKt::AppleFeedTracksShelf_eHTjO5g$lambda$1$0$0$0;
            var10000 = var19;
            var10001 = var20;
            Object value$iv = var21;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var11 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var10000, var10001, var11, $composer, 54, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedTracksShelf_eHTjO5g$lambda$0(
      String $title,
      List $lines,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      boolean $showHeading,
      float $topPadding,
      int $rows,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedTracksShelf_eHTjO5g/* $VF was: AppleFeedTracksShelf-eHTjO5g */(
         $title,
         $lines,
         $onPlay,
         $onOpenMenu,
         $showHeading,
         $topPadding,
         $rows,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedTracksShelf_eHTjO5g$lambda$2(
      String $title,
      List $lines,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      boolean $showHeading,
      float $topPadding,
      int $rows,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedTracksShelf_eHTjO5g/* $VF was: AppleFeedTracksShelf-eHTjO5g */(
         $title,
         $lines,
         $onPlay,
         $onOpenMenu,
         $showHeading,
         $topPadding,
         $rows,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedTrackRow$lambda$2$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final boolean AppleFeedTrackRow$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit AppleFeedTrackRow$lambda$4(
      AppleSongLine $line, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedTrackRow($line, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverShelf_V_95POc$lambda$1$0$0$0(
      List $items, int $depth, AppleFeedLayout $layout, float $width, Function1 $onClick, Function1 $onMenu, LazyListScope $this$DesktopScrollableRow
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = CollectionsKt.chunked($items, $depth);
      Function1 key$iv = null;
      Function1 contentType$iv = DesktopAppleBrowsePagesKt$AppleFeedCoverShelf_V_95POc$lambda$1$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new DesktopAppleBrowsePagesKt$AppleFeedCoverShelf_V_95POc$lambda$1$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopAppleBrowsePagesKt$AppleFeedCoverShelf_V_95POc$lambda$1$0$0$0$$inlined$items$default$4(
               items$iv, $depth, $layout, $width, $onClick, $onMenu
            )
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 761287392, startOffset = 22698, endOffset = 23994)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AppleFeedCoverShelf_V_95POc$lambda$1$0(
      AppleFeedLayout $layout,
      int $rows,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C546@23390L594,546@23316L668:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               761287392, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCoverShelf.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:536)"
            );
         }

         int columns = appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(
            $layout, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float width = appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
            $layout, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), columns
         );

         int depth = switch ($layout) {
            case Horizontal -> RangesKt.coerceAtLeast($rows, 2);
            case Portrait -> 1;
            default -> RangesKt.coerceAtLeast($rows, 1);
         };
         float var23 = DesktopAppKt.getDesktopPageGutter();
         float var10001 = AppleShelfGap;
         ComposerKt.sourceInformationMarkerStart($composer, 1452766130, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance($items)
            | $composer.changed(depth)
            | $composer.changed($layout.ordinal())
            | $composer.changed(width)
            | $composer.changed($onClick)
            | $composer.changed($onMenu);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            float var21 = var10001;
            float var20 = var23;
            int var18/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedCoverShelf$2$1$1 */ = 0;
            Function1 var22 = DesktopAppleBrowsePagesKt::AppleFeedCoverShelf_V_95POc$lambda$1$0$0$0;
            var23 = var20;
            var10001 = var21;
            Object value$iv = var22;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var12 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var23, var10001, var12, $composer, 54, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverShelf_V_95POc$lambda$0(
      String $title,
      AppleFeedLayout $layout,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      boolean $showHeading,
      float $topPadding,
      int $rows,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedCoverShelf_V_95POc/* $VF was: AppleFeedCoverShelf-V-95POc */(
         $title,
         $layout,
         $items,
         $onClick,
         $onMenu,
         $showHeading,
         $topPadding,
         $rows,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverShelf_V_95POc$lambda$2(
      String $title,
      AppleFeedLayout $layout,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      boolean $showHeading,
      float $topPadding,
      int $rows,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedCoverShelf_V_95POc/* $VF was: AppleFeedCoverShelf-V-95POc */(
         $title,
         $layout,
         $items,
         $onClick,
         $onMenu,
         $showHeading,
         $topPadding,
         $rows,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -924843073, startOffset = 24926, endOffset = 25556)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AppleFeedCoverGrid_0vH8DBg$lambda$1$0(
      AppleFeedLayout $layout,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C590@25071L475:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -924843073, $dirty, -1, "com.music.bitchord.desktop.AppleFeedCoverGrid.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:588)"
            );
         }

         int columns = appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(
            $layout, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float width = appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
            $layout, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), columns
         );
         Modifier modifier$iv = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         Vertical var78 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var78, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         ColumnScope $this$AppleFeedCoverGrid_0vH8DBg_u24lambda_u241_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleFeedCoverGrid$2$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 23929341, "C:DesktopAppleBrowsePages.kt#crriy5");
         $composerx.startReplaceGroup(-137774705);
         ComposerKt.sourceInformation($composerx, "*595@25320L194");
         Iterable $this$forEach$iv = CollectionsKt.chunked($items, columns);
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            List line = (List)element$iv;
            int var43/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$AppleFeedCoverGrid$2$1$1$1 */ = 0;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(AppleShelfGap);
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
            int var64/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var67/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            RowScope $this$AppleFeedCoverGrid_0vH8DBg_u24lambda_u241_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var71/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$AppleFeedCoverGrid$2$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1466104804, "C:DesktopAppleBrowsePages.kt#crriy5");
            $composerxx.startReplaceGroup(-229800806);
            ComposerKt.sourceInformation($composerxx, "*596@25434L56");
            Iterable $this$forEach$ivx = line;
            int $i$f$forEachx = 0;

            for (Object element$ivx : $this$forEach$ivx) {
               ShelfItem item = (ShelfItem)element$ivx;
               int var77/* $VF was: $i$a$-forEach-DesktopAppleBrowsePagesKt$AppleFeedCoverGrid$2$1$1$1$1$1 */ = 0;
               AppleFeedCoverCell_942rkJo/* $VF was: AppleFeedCoverCell-942rkJo */(item, $layout, width, $onClick, $onMenu, $composerxx, 0);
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

   private static final Unit AppleFeedCoverGrid_0vH8DBg$lambda$0(
      String $title,
      AppleFeedLayout $layout,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      boolean $showHeading,
      float $topPadding,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedCoverGrid_0vH8DBg/* $VF was: AppleFeedCoverGrid-0vH8DBg */(
         $title,
         $layout,
         $items,
         $onClick,
         $onMenu,
         $showHeading,
         $topPadding,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverGrid_0vH8DBg$lambda$2(
      String $title,
      AppleFeedLayout $layout,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      boolean $showHeading,
      float $topPadding,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleFeedCoverGrid_0vH8DBg/* $VF was: AppleFeedCoverGrid-0vH8DBg */(
         $title,
         $layout,
         $items,
         $onClick,
         $onMenu,
         $showHeading,
         $topPadding,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Object AppleFeedLazyCoverGrid$lambda$1$0$0$0(int index, ShelfItem item) {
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

   private static final Unit AppleFeedLazyCoverGrid$lambda$1$0$0(
      List $items, float $width, Function1 $onClick, Function1 $onMenu, LazyGridScope $this$LazyVerticalGrid
   ) {
      Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
      LazyGridScope $this$itemsIndexed_u24default$iv = $this$LazyVerticalGrid;
      List items$iv = $items;
      Function2 key$iv = DesktopAppleBrowsePagesKt::AppleFeedLazyCoverGrid$lambda$1$0$0$0;
      Function3 span$iv = null;
      int $i$f$itemsIndexed = 0;
      $this$itemsIndexed_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopAppleBrowsePagesKt$AppleFeedLazyCoverGrid$lambda$1$0$0$$inlined$itemsIndexed$default$1(key$iv, items$iv) : null,
         null,
         new DesktopAppleBrowsePagesKt$AppleFeedLazyCoverGrid$lambda$1$0$0$$inlined$itemsIndexed$default$3(items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            -1942245546,
            true,
            new DesktopAppleBrowsePagesKt$AppleFeedLazyCoverGrid$lambda$1$0$0$$inlined$itemsIndexed$default$4(items$iv, $width, $onClick, $onMenu)
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedLazyCoverGrid$lambda$0(
      List $items,
      LazyGridState $gridState,
      PaddingValues $contentPadding,
      Function1 $onClick,
      Function1 $onMenu,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      AppleFeedLazyCoverGrid($items, $gridState, $contentPadding, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1233202628, startOffset = 26139, endOffset = 26973)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AppleFeedLazyCoverGrid$lambda$1(
      LazyGridState $gridState,
      PaddingValues $contentPadding,
      List $items,
      Function1 $onClick,
      Function1 $onMenu,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C628@26679L288,621@26304L663:DesktopAppleBrowsePages.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1233202628, $dirty, -1, "com.music.bitchord.desktop.AppleFeedLazyCoverGrid.<anonymous> (DesktopAppleBrowsePages.kt:619)"
            );
         }

         int columns = appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(
            AppleFeedLayout.Square, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float width = appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
            AppleFeedLayout.Square, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), columns
         );
         Fixed var11 = new Fixed(columns);
         HorizontalOrVertical var12 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(AppleShelfGap);
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         HorizontalOrVertical var13 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Modifier var34 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         GridCells var10000 = var11;
         Modifier var10001 = var34;
         LazyGridState var10002 = $gridState;
         PaddingValues var10003 = $contentPadding;
         boolean var10004 = false;
         Vertical var10005 = var13;
         androidx.compose.foundation.layout.Arrangement.Horizontal var10006 = var12;
         Object var10007 = null;
         boolean var10008 = false;
         Object var10009 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 303265756, "CC(remember):DesktopAppleBrowsePages.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance($items) | $composer.changed(width) | $composer.changed($onClick) | $composer.changed($onMenu);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10010;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10010 = it$iv;
         } else {
            Object var32 = null;
            boolean var31 = false;
            Object var30 = null;
            androidx.compose.foundation.layout.Arrangement.Horizontal var29 = var10006;
            Vertical var28 = var10005;
            boolean var27 = false;
            PaddingValues var26 = $contentPadding;
            LazyGridState var25 = $gridState;
            Modifier var24 = var34;
            GridCells var23 = var10000;
            int var21/* $VF was: $i$a$-cache-DesktopAppleBrowsePagesKt$AppleFeedLazyCoverGrid$2$1 */ = 0;
            Function1 var33 = DesktopAppleBrowsePagesKt::AppleFeedLazyCoverGrid$lambda$1$0$0;
            var10000 = var23;
            var10001 = var24;
            var10002 = var25;
            var10003 = var26;
            var10004 = var27;
            var10005 = var28;
            var10006 = var29;
            var10007 = var30;
            var10008 = var31;
            var10009 = var32;
            Object value$iv = var33;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10010 = value$iv;
         }

         Function1 var35 = (Function1)var10010;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyGridDslKt.LazyVerticalGrid(
            var10000,
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            (FlingBehavior)var10007,
            var10008,
            (OverscrollEffect)var10009,
            var35,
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

   private static final Unit AppleFeedLazyCoverGrid$lambda$2(
      List $items,
      LazyGridState $gridState,
      PaddingValues $contentPadding,
      Function1 $onClick,
      Function1 $onMenu,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      AppleFeedLazyCoverGrid($items, $gridState, $contentPadding, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$0$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$1$0$0(Function1 $menu, ShelfItem $item) {
      $menu.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$2$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$3$0$0(Function1 $menu, ShelfItem $item) {
      $menu.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$4$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$5$0$0(Function1 $menu, ShelfItem $item) {
      $menu.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$6$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$7$0$0(Function1 $menu, ShelfItem $item) {
      $menu.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$8$0(Function1 $onClick, ShelfItem $item) {
      $onClick.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$9$0$0(Function1 $menu, ShelfItem $item) {
      $menu.invoke($item);
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCoverCell_942rkJo$lambda$10(
      ShelfItem $item, AppleFeedLayout $layout, float $width, Function1 $onClick, Function1 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedCoverCell_942rkJo/* $VF was: AppleFeedCoverCell-942rkJo */(
         $item, $layout, $width, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedHorizontalRow$lambda$0$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedHorizontalRow$lambda$2(
      ShelfItem $item, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedHorizontalRow($item, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedArtCard_DzVHIIc$lambda$0$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedArtCard_DzVHIIc$lambda$2(
      ShelfItem $item, float $width, float $aspect, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedArtCard_DzVHIIc/* $VF was: AppleFeedArtCard-DzVHIIc */(
         $item, $width, $aspect, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCover_DzVHIIc$lambda$0$0$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCover_DzVHIIc$lambda$1(
      ShelfItem $item, float $width, float $aspect, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedCover_DzVHIIc/* $VF was: AppleFeedCover-DzVHIIc */(
         $item, $width, $aspect, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedMoodArt$lambda$3$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final boolean AppleFeedMoodArt$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean AppleFeedMoodArt$lambda$2(State<Boolean> $animated$delegate) {
      State $this$getValue$iv = $animated$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit AppleFeedMoodArt$lambda$5(ShelfItem $item, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force) {
      AppleFeedMoodArt($item, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCircle_uFdPcIQ$lambda$0$0$0(Function0 $onMenu) {
      $onMenu.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit AppleFeedCircle_uFdPcIQ$lambda$1(
      ShelfItem $item, float $width, Function0 $onClick, Function0 $onMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleFeedCircle_uFdPcIQ/* $VF was: AppleFeedCircle-uFdPcIQ */(
         $item, $width, $onClick, $onMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseRecentShelf$lambda$1$0(Function2 $onItemClick, HomeShelf $shelf, int index) {
      $onItemClick.invoke($shelf.getItems().get(index), $shelf.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseRecentShelf$lambda$2$0(Function1 $onItemMenu, HomeShelf $shelf, int index) {
      $onItemMenu.invoke($shelf.getItems().get(index));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseRecentShelf$lambda$3(
      HomeShelf $shelf, Function2 $onItemClick, Function1 $onItemMenu, int $$changed, Composer $composer, int $force
   ) {
      AppleBrowseRecentShelf($shelf, $onItemClick, $onItemMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1094391458, startOffset = 42336, endOffset = 42389)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionPage$lambda$6$0$6$0(
      HomeShelf $shelf, Function2 $onItemClick, Function1 $onItemMenu, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C1019@42338L49:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1094391458,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCollectionPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:1019)"
            );
         }

         DesktopAppleArtistUiKt.DesktopAppleShelf($shelf, $onItemClick, $onItemMenu, null, false, false, false, $composer, 0, 120);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 296606104, startOffset = 38473, endOffset = 41046)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionPage$lambda$6$0$0(
      long $tint,
      String $title,
      String $credit,
      String $coverUrl,
      String $appleId,
      List $tracks,
      boolean $animatedCanvas,
      Function0 $onPlay,
      Function0 $onShuffle,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C951@38667L2369:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               296606104,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCollectionPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:951)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         Companion var10001 = Brush.Companion;
         Color[] modifier$iv = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($tint, 0.5F, 0.0F, 0.0F, 0.0F, 14, null)),
            Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($tint, 0.0F, 0.0F, 0.0F, 0.0F, 14, null))
         };
         Modifier var139 = BackgroundKt.background$default(
            var10000,
            Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
               var10001, CollectionsKt.listOf(modifier$iv), 0.0F, 0.0F, 0, 14, null
            ),
            null,
            0.0F,
            6,
            null
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var139;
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopAppleCollectionPage_u24lambda_u246_u240_u240_u240 = BoxScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Box-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 481541059, "C960@39120L1902:DesktopAppleBrowsePages.kt#crriy5");
         var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null
         );
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 30;
         $i$f$getDp = 0;
         Modifier var141 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getBottom();
         Composer $composer$ivxx = $composerx;
         short $changed$ivxx = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var141;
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
         int var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var64/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$DesktopAppleCollectionPage_u24lambda_u246_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var68/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -205004806, "C964@39345L99,965@39465L29,966@39515L1489:DesktopAppleBrowsePages.kt#crriy5");
         ShelfItem var10004 = CollectionsKt.firstOrNull($tracks);
         AppleReleaseCover($title, $credit, $coverUrl, $appleId, var10004 != null ? var10004.getSubtitle() : null, $animatedCanvas, $composerxx, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 50;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
         );
         Modifier var144 = RowScope.weight$default(
            $this$DesktopAppleCollectionPage_u24lambda_u246_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null
         );
         Composer $composer$ivxxxx = $composerxx;
         int $changed$ivxxxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxxxx, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier modifier$iv$ivxx = var144;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxxx;
         int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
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
         int var89/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var92/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         ColumnScope $this$DesktopAppleCollectionPage_u24lambda_u246_u240_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var96/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -198438362, "C967@39569L376,988@40563L419:DesktopAppleBrowsePages.kt#crriy5");
         long var97 = DesktopAppleArtistUiKt.getDesktopAppleText();
         long var99 = TextUnitKt.getSp(26);
         long var101 = TextUnitKt.getSp(30);
         FontWeight $changed$ivxxxxxx = FontWeight.Companion.getW700();
         int $i$f$Rowx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $title,
            null,
            var97,
            null,
            var99,
            null,
            $changed$ivxxxxxx,
            null,
            0L,
            null,
            null,
            var101,
            $i$f$Rowx,
            false,
            2,
            0,
            null,
            null,
            $composerxxx,
            1597824,
            25008,
            239530
         );
         String var105 = $credit;
         if (var105 != null && !StringsKt.isBlank(var105)) {
            $composerxxx.startReplaceGroup(-198010873);
            ComposerKt.sourceInformation($composerxxx, "977@40029L483");
            var105 = $credit;
            long var106 = AppleReleaseMeta;
            long var108 = TextUnitKt.getSp(12);
            long var110 = TextUnitKt.getSp(15);
            FontWeight var147 = FontWeight.Companion.getW600();
            int measurePolicy$ivxxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 12;
            int $i$f$getDpxx = 0;
            Modifier modifier$iv$ivxxx = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var105,
               modifier$iv$ivxxx,
               var106,
               null,
               var108,
               null,
               var147,
               null,
               0L,
               null,
               null,
               var110,
               measurePolicy$ivxxx,
               false,
               1,
               0,
               null,
               null,
               $composerxxx,
               1597872,
               25008,
               239528
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-197520918);
            $composerxxx.endReplaceGroup();
         }

         int $this$dp$ivxx = 12;
         int $i$f$getDpxx = 0;
         HorizontalOrVertical var150 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         var10000 = Modifier.Companion;
         $i$f$getDpxx = 32;
         int $i$f$getDpxxx = 0;
         Modifier var156 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx), 0.0F, 0.0F, 13, null
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var157 = var150;
         Composer $composer$ivxxxxxx = $composerxxx;
         byte var146 = 54;
         $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxxxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(var157, verticalAlignment$ivx, $composer$ivxxxxxx, 14 & var146 >> 3 | 112 & var146 >> 3);
         Modifier var154 = var156;
         MeasurePolicy var152 = measurePolicy$ivxxx;
         Composer var153 = $composer$ivxxxxxx;
         int $changed$iv$ivxxx = 112 & var146 << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var153, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var153, 0));
         CompositionLocalMap localMap$iv$ivxxx = var153.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(var153, var154);
         Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxxx = var153;
         int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxxx.startReusableNode();
         if ($composer$iv$iv$ivxxx.getInserting()) {
            $composer$iv$iv$ivxxx.createNode(factory$iv$iv$ivxxx);
         } else {
            $composer$iv$iv$ivxxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxxx);
         int var131/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, var152, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
         Composer $composer$ivxxxxxxx = $composer$iv$iv$ivxxx;
         int var134/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxxx = 6 | 112 & var146 >> 6;
         Composer $composerxxxx = $composer$ivxxxxxxx;
         RowScope $this$DesktopAppleCollectionPage_u24lambda_u246_u240_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var138/* $VF was: $i$a$-Row-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxxx, -1293138726, "C992@40775L71,993@40875L81:DesktopAppleBrowsePages.kt#crriy5");
         AppleReleasePlay("Play", BitChordIcons.INSTANCE.getTransportPlay(), $onPlay, $composerxxxx, 6);
         AppleReleaseRound("Shuffle", BitChordIcons.INSTANCE.getTransportShuffle(), $onShuffle, $composerxxxx, 6);
         ComposerKt.sourceInformationMarkerEnd($composerxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxx);
         $composer$iv$iv$ivxxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd(var153);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxx);
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1314556055, startOffset = 41181, endOffset = 41225)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionPage$lambda$6$0$1(
      UiState $state, Function0 $onRetry, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C1001@41183L40:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1314556055,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCollectionPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:1001)"
            );
         }

         AppleBrowseError(((Error)$state).getMessage(), $onRetry, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1229746584, startOffset = 41303, endOffset = 41345)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionPage$lambda$6$0$2(
      long $tint, boolean $albumColumn, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C1003@41305L38:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1229746584,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCollectionPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:1003)"
            );
         }

         AppleTrackTableHead_3J_VO9M/* $VF was: AppleTrackTableHead-3J-VO9M */($tint, $albumColumn, $composer, 0, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object DesktopAppleCollectionPage$lambda$6$0$3(ShelfItem it) {
      Intrinsics.checkNotNullParameter(it, "it");
      String var10000 = it.getBrowseId();
      if (var10000 == null) {
         var10000 = "";
      }

      return var10000 + "|" + it.getTitle();
   }

   @FunctionKeyMeta(key = -340228602, startOffset = 41839, endOffset = 42224)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionPage$lambda$6$0$5(
      List $tracks, long $totalMs, long $tint, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C1010@41861L345:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -340228602,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleCollectionPage.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:1010)"
            );
         }

         String var8 = appleReleaseFooter($tracks.size(), $totalMs);
         long var9 = TextUnitKt.getSp(13);
         long var11 = TextUnitKt.getSp(16);
         Modifier var10000 = Modifier.Companion;
         float $this$dp$iv = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$ivx = 7;
         int $i$f$getDp = 0;
         float var19 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv + var19), 0.0F, 2, null
         );
         int $this$dp$ivxx = 20;
         $this$dp$ivx = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         int $this$dp$ivxxx = 8;
         $this$dp$ivx = 0;
         Modifier var13 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 5, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var8, var13, $tint, null, var9, null, null, null, 0L, null, null, var11, 0, false, 0, 0, null, null, $composer, 24624, 48, 260072
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionPage$lambda$6$0(
      UiState $state,
      List $tracks,
      List $extras,
      long $tint,
      String $title,
      String $credit,
      String $coverUrl,
      String $appleId,
      boolean $animatedCanvas,
      Function0 $onPlay,
      Function0 $onShuffle,
      Function0 $onRetry,
      boolean $albumColumn,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      Function1 $onArtistClick,
      Function2 $onAlbumByName,
      long $totalMs,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         "release-header",
         null,
         ComposableLambdaKt.composableLambdaInstance(296606104, true, DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$0),
         2,
         null
      );
      UiState var21 = $state;
      if (Intrinsics.areEqual(var21, Loading.INSTANCE)) {
         LazyListScope.items$default(
            $this$LazyColumn,
            8,
            null,
            null,
            ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$_506454729$desktopApp/* $VF was: getLambda$-506454729$desktopApp */(),
            6,
            null
         );
      } else if (var21 instanceof Error) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(1314556055, true, DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$1),
            3,
            null
         );
      } else {
         if (!(var21 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
         }

         LazyListScope.item$default(
            $this$LazyColumn,
            "table-head",
            null,
            ComposableLambdaKt.composableLambdaInstance(1229746584, true, DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$2),
            2,
            null
         );
         LazyListScope $this$forEachIndexed$iv = $this$LazyColumn;
         List $i$f$forEachIndexed = $tracks;
         Function1 key$iv = DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$3;
         Function1 contentType$iv = DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$lambda$6$0$$inlined$items$default$1.INSTANCE;
         int $i$f$items = 0;
         $this$forEachIndexed$iv.items(
            $i$f$forEachIndexed.size(),
            key$iv != null ? new DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$lambda$6$0$$inlined$items$default$2(key$iv, $i$f$forEachIndexed) : null,
            new DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$lambda$6$0$$inlined$items$default$3(contentType$iv, $i$f$forEachIndexed),
            ComposableLambdaKt.composableLambdaInstance(
               802480018,
               true,
               new DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$lambda$6$0$$inlined$items$default$4(
                  $i$f$forEachIndexed, $title, $tint, $onItemClick, $onItemMenu, $onArtistClick, $albumColumn, $onAlbumByName
               )
            )
         );
         if ($tracks.isEmpty()) {
            LazyListScope.item$default(
               $this$LazyColumn,
               null,
               null,
               ComposableSingletons$DesktopAppleBrowsePagesKt.INSTANCE.getLambda$_907145315$desktopApp/* $VF was: getLambda$-907145315$desktopApp */(),
               3,
               null
            );
         }

         if (!$tracks.isEmpty()) {
            LazyListScope.item$default(
               $this$LazyColumn,
               "release-footer",
               null,
               ComposableLambdaKt.composableLambdaInstance(-340228602, true, DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$5),
               2,
               null
            );
         }

         Iterable $this$forEachIndexed$ivx = $extras;
         int $i$f$forEachIndexedx = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$ivx) {
            int var27 = index$iv++;
            if (var27 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            HomeShelf shelf = (HomeShelf)item$iv;
            int index = var27;
            int var30/* $VF was: $i$a$-forEachIndexed-DesktopAppleBrowsePagesKt$DesktopAppleCollectionPage$1$1$7 */ = 0;
            LazyListScope.item$default(
               $this$LazyColumn,
               "release-extra:" + index,
               null,
               ComposableLambdaKt.composableLambdaInstance(-1094391458, true, DesktopAppleBrowsePagesKt::DesktopAppleCollectionPage$lambda$6$0$6$0),
               2,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionPage$lambda$7(
      String $title,
      String $credit,
      String $coverUrl,
      String $appleId,
      UiState $state,
      LazyListState $listState,
      PaddingValues $contentPadding,
      boolean $animatedCanvas,
      Function0 $onPlay,
      Function0 $onShuffle,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      Function0 $onRetry,
      Function1 $onArtistClick,
      Function2 $onAlbumByName,
      boolean $showsAlbum,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleCollectionPage(
         $title,
         $credit,
         $coverUrl,
         $appleId,
         $state,
         $listState,
         $contentPadding,
         $animatedCanvas,
         $onPlay,
         $onShuffle,
         $onItemClick,
         $onItemMenu,
         $onRetry,
         $onArtistClick,
         $onAlbumByName,
         $showsAlbum,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final DesktopCanvasArtwork AppleReleaseCover$lambda$1(State<DesktopCanvasArtwork> $canvas$delegate) {
      State $this$getValue$iv = $canvas$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopCanvasArtwork)$this$getValue$iv.getValue();
   }

   private static final Unit AppleReleaseCover$lambda$3(
      String $title,
      String $credit,
      String $coverUrl,
      String $appleId,
      String $firstArtist,
      boolean $animatedCanvas,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      AppleReleaseCover($title, $credit, $coverUrl, $appleId, $firstArtist, $animatedCanvas, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleReleasePlay$lambda$1(String $label, ImageVector $icon, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      AppleReleasePlay($label, $icon, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleReleaseRound$lambda$1(String $label, ImageVector $icon, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      AppleReleaseRound($label, $icon, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackTableHead_3J_VO9M$lambda$1(long $tint, boolean $showsAlbum, int $$changed, int $$default, Composer $composer, int $force) {
      AppleTrackTableHead_3J_VO9M/* $VF was: AppleTrackTableHead-3J-VO9M */(
         $tint, $showsAlbum, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackHeading_RbZftIg$lambda$0(
      RowScope $this_AppleTrackHeading,
      String $label,
      float $share,
      long $tint,
      Modifier $modifier,
      int $align,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleTrackHeading_RbZftIg/* $VF was: AppleTrackHeading-RbZftIg */(
         $this_AppleTrackHeading, $label, $share, $tint, $modifier, $align, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackTableRow_lVb_Clg$lambda$3$0(Function1 $onItemMenu, ShelfItem $track) {
      $onItemMenu.invoke($track);
      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackTableRow_lVb_Clg$lambda$4$0$0(Function2 $onItemClick, ShelfItem $track, String $shelfTitle) {
      $onItemClick.invoke($track, $shelfTitle);
      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackTableRow_lVb_Clg$lambda$4$1$1$0(Function1 $onArtistClick, String $artistName) {
      if ($onArtistClick != null) {
         $onArtistClick.invoke($artistName);
      }

      return Unit.INSTANCE;
   }

   private static final Unit AppleTrackTableRow_lVb_Clg$lambda$4$1$2$0(
      String $album, String $albumUrl, Function2 $onItemClick, String $artistName, ShelfItem $track, String $shelfTitle, boolean $byName, Function2 $openByName
   ) {
      if ($album != null && $albumUrl != null) {
         $onItemClick.invoke(new ShelfItem($album, $artistName, $track.getThumbnailUrl(), null, "apple-page:" + $albumUrl), $shelfTitle);
      } else if ($byName) {
         if ($openByName != null) {
            String var10001 = $album;
            if ($album == null) {
               var10001 = "";
            }

            $openByName.invoke(var10001, $artistName);
         }
      }

      return Unit.INSTANCE;
   }

   private static final boolean AppleTrackTableRow_lVb_Clg$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float AppleTrackTableRow_lVb_Clg$lambda$2(State<Float> $reveal$delegate) {
      State $this$getValue$iv = $reveal$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit AppleTrackTableRow_lVb_Clg$lambda$5(
      ShelfItem $track,
      String $shelfTitle,
      long $tint,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      Function1 $onArtistClick,
      boolean $showsAlbum,
      Function2 $onAlbumByName,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      AppleTrackTableRow_lVb_Clg/* $VF was: AppleTrackTableRow-lVb_Clg */(
         $track,
         $shelfTitle,
         $tint,
         $onItemClick,
         $onItemMenu,
         $onArtistClick,
         $showsAlbum,
         $onAlbumByName,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean AppleTableLink_8V94_ZQ$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit AppleTableLink_8V94_ZQ$lambda$2(
      String $text, long $tint, boolean $canOpen, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      AppleTableLink_8V94_ZQ/* $VF was: AppleTableLink-8V94_ZQ */(
         $text, $tint, $canOpen, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseTrackRowSkeleton$lambda$1(int $$changed, Composer $composer, int $force) {
      AppleBrowseTrackRowSkeleton($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Object AppleBrowseStations$lambda$0$0$0$0(Song it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getVideoId();
   }

   private static final Unit AppleBrowseStations$lambda$0$0$0(List $seeds, Function1 $onStartStation, LazyListScope $this$DesktopScrollableRow) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = $seeds;
      Function1 key$iv = DesktopAppleBrowsePagesKt::AppleBrowseStations$lambda$0$0$0$0;
      Function1 contentType$iv = DesktopAppleBrowsePagesKt$AppleBrowseStations$lambda$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopAppleBrowsePagesKt$AppleBrowseStations$lambda$0$0$0$$inlined$items$default$2(key$iv, items$iv) : null,
         new DesktopAppleBrowsePagesKt$AppleBrowseStations$lambda$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new DesktopAppleBrowsePagesKt$AppleBrowseStations$lambda$0$0$0$$inlined$items$default$4(items$iv, $onStartStation)
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseStations$lambda$1(List $seeds, Function1 $onStartStation, int $$changed, Composer $composer, int $force) {
      AppleBrowseStations($seeds, $onStartStation, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseCaptions$lambda$0(String $title, String $subtitle, int $$changed, Composer $composer, int $force) {
      AppleBrowseCaptions($title, $subtitle, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseCategoryRow$lambda$0$0$4$0(Function1 $onCategoryClick, MoodGenre $category) {
      $onCategoryClick.invoke($category);
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseCategoryRow$lambda$0$0$5$0(MutableState $artPx$delegate, IntSize it) {
      long var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = it.unbox_impl/* $VF was: unbox-impl */();
      int var4/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt1 = 0;
      AppleBrowseCategoryRow$lambda$0$0$3($artPx$delegate, ((int)(value$iv$iv >> 32) + 99) / 100 * 100);
      return Unit.INSTANCE;
   }

   private static final int AppleBrowseCategoryRow$lambda$0$0$2(MutableState<Integer> $artPx$delegate) {
      State $this$getValue$iv = $artPx$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final void AppleBrowseCategoryRow$lambda$0$0$3(MutableState<Integer> $artPx$delegate, int var1) {
      MutableState $this$setValue$iv = $artPx$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit AppleBrowseCategoryRow$lambda$1(List $row, int $columns, Function1 $onCategoryClick, int $$changed, Composer $composer, int $force) {
      AppleBrowseCategoryRow($row, $columns, $onCategoryClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -875053375, startOffset = 59818, endOffset = 60299)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AppleBrowseShelfSkeleton$lambda$0$0$0$0(boolean $landscape, LazyItemScope $this$items, int it, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(it)1432@59836L449:DesktopAppleBrowsePages.kt#crriy5");
      if ($composer.shouldExecute(($changed & 129) != 128, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -875053375,
               $changed,
               -1,
               "com.music.bitchord.desktop.AppleBrowseShelfSkeleton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleBrowsePages.kt:1432)"
            );
         }

         Modifier var10000 = Modifier.Companion;
         float var10001;
         if ($landscape) {
            int $this$dp$iv = 457;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 172;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         Modifier var36 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, var10001);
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
         ColumnScope $this$AppleBrowseShelfSkeleton_u24lambda_u240_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAppleBrowsePagesKt$AppleBrowseShelfSkeleton$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1545111725, "C1433@59916L174,1437@60111L68,1438@60200L67:DesktopAppleBrowsePages.kt#crriy5");
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         if ($landscape) {
            int $this$dp$iv = 261;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 172;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, var10001);
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         SkeletonsKt.ShimmerBox(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            ),
            $composerx,
            0,
            0
         );
         var10000 = Modifier.Companion;
         $this$dp$iv = 9;
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         $this$dp$iv = 132;
         $i$f$getDp = 0;
         var10000 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         SkeletonsKt.ShimmerBox(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            null,
            $composerx,
            6,
            2
         );
         var10000 = Modifier.Companion;
         $this$dp$iv = 5;
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         $this$dp$iv = 92;
         $i$f$getDp = 0;
         var10000 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         SkeletonsKt.ShimmerBox(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            null,
            $composerx,
            6,
            2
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

   private static final Unit AppleBrowseShelfSkeleton$lambda$0$0$0(boolean $landscape, LazyListScope $this$DesktopScrollableRow) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope.items$default(
         $this$DesktopScrollableRow,
         $landscape ? 3 : 6,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-875053375, true, DesktopAppleBrowsePagesKt::AppleBrowseShelfSkeleton$lambda$0$0$0$0),
         6,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseShelfSkeleton$lambda$1(String $title, boolean $landscape, int $$changed, int $$default, Composer $composer, int $force) {
      AppleBrowseShelfSkeleton($title, $landscape, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseCategorySkeleton$lambda$1(int $columns, int $$changed, Composer $composer, int $force) {
      AppleBrowseCategorySkeleton($columns, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseError$lambda$1(String $message, Function0 $onRetry, int $$changed, Composer $composer, int $force) {
      AppleBrowseError($message, $onRetry, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AppleBrowseEmpty$lambda$0(String $message, int $$changed, Composer $composer, int $force) {
      AppleBrowseEmpty($message, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 20;
      int $i$f$getDp = 0;
      AppleShelfGap = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 54;
      $i$f$getDp = 0;
      TRACK_ROW_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
