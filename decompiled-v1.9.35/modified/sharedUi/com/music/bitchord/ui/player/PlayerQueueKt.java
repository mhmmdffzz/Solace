package com.music.bitchord.ui.player;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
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
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.DragHandleKt;
import androidx.compose.material.icons.rounded.GraphicEqKt;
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
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.Modifier.Companion;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.Velocity;
import coil3.compose.SingletonAsyncImageKt;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.components.AppleScrollbar_jvmKt;
import com.music.bitchord.ui.components.SongTextKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Intrinsics.Kotlin;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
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
   d1 = "\u0000\u009e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0014\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a'\u0010\u0007\u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\f\u0010\u0015\u001a\u00020\b*\u00020\u0016H\u0002\u001aã\u0001\u0010\u0017\u001a\u00020\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u001d2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u001d2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u001d2\b\b\u0002\u0010%\u001a\u00020\u001a2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\b\b\u0002\u0010(\u001a\u00020\bH\u0001¢\u0006\u0002\u0010)\u001aZ\u0010*\u001a\u00020\u0018*\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00112\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u001dH\u0002\u001a4\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u0002052\b\b\u0002\u0010(\u001a\u00020\b2\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00180\"¢\u0006\u0002\b7H\u0003¢\u0006\u0002\u00108\u001a+\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020;2\u0006\u00102\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0003¢\u0006\u0002\u0010<\u001a\u001f\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u001a2\b\b\u0002\u0010(\u001a\u00020\bH\u0003¢\u0006\u0002\u0010?\u001a6\u0010C\u001a\u00020D2\u0006\u0010\t\u001a\u00020D2\u0006\u0010\u000b\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020D2\u0006\u0010H\u001a\u00020D\u001aK\u0010I\u001a\u0002012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u000f2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180 2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u001dH\u0003¢\u0006\u0002\u0010L\u001a\u0099\u0001\u0010M\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u001a2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\"2\b\b\u0002\u0010(\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u001a2\b\b\u0002\u0010Q\u001a\u00020\u001a2\b\b\u0002\u0010R\u001a\u00020\u001a2\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0014\b\u0002\u0010T\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00180\u001d2\u000e\b\u0002\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0003¢\u0006\u0002\u0010V\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010A\"\u0010\u0010B\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010A¨\u0006W²\u0006\n\u0010X\u001a\u00020\u001aX\u008a\u008e\u0002",
   d2 = {
         "keepScrollInList",
         "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "QUEUE_ROW_MOTION",
         "Landroidx/compose/animation/core/TweenSpec;",
         "Landroidx/compose/ui/unit/IntOffset;",
         "fadingEdges",
         "Landroidx/compose/ui/Modifier;",
         "top",
         "Landroidx/compose/ui/unit/Dp;",
         "bottom",
         "fadingEdges-VpY3zN4",
         "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;",
         "splitQueue",
         "Lcom/music/bitchord/ui/player/QueueTracks;",
         "queue",
         "",
         "Lcom/music/bitchord/data/model/Song;",
         "currentIndex",
         "",
         "queueMotion",
         "Landroidx/compose/foundation/lazy/LazyItemScope;",
         "InlineQueue",
         "",
         "autoplayEnabled",
         "",
         "controlsLocked",
         "onJumpTo",
         "Lkotlin/Function1;",
         "onRemove",
         "onMove",
         "Lkotlin/Function2;",
         "onClear",
         "Lkotlin/Function0;",
         "onScrollingChange",
         "onDragActiveChange",
         "collapsePlayerOnScroll",
         "onRevealPlayer",
         "onHidePlayer",
         "modifier",
         "(Ljava/util/List;IZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V",
         "queueSection",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "rows",
         "Lcom/music/bitchord/ui/player/QueueTrack;",
         "section",
         "Lcom/music/bitchord/ui/player/QueueSection;",
         "drag",
         "Lcom/music/bitchord/ui/player/QueueDrag;",
         "locked",
         "QueueHeading",
         "title",
         "",
         "trailing",
         "Landroidx/compose/runtime/Composable;",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "QueueClearButton",
         "style",
         "Landroidx/compose/ui/text/TextStyle;",
         "(Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "AutoplayHeading",
         "hasTracks",
         "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "QUEUE_EDGE_SCROLL_ZONE",
         "F",
         "QUEUE_EDGE_SCROLL_SPEED",
         "edgeScrollSpeed",
         "",
         "viewportStart",
         "viewportEnd",
         "zone",
         "speed",
         "rememberQueueDrag",
         "tracks",
         "onActiveChange",
         "(Landroidx/compose/foundation/lazy/LazyListState;Lcom/music/bitchord/ui/player/QueueTracks;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/ui/player/QueueDrag;",
         "InlineQueueRow",
         "song",
         "isCurrent",
         "onClick",
         "draggable",
         "lifted",
         "onDragStart",
         "onDrag",
         "onDragEnd",
         "(Lcom/music/bitchord/data/model/Song;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V",
         "sharedUi",
         "hasScrolledOnce"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQueue.kt\ncom/music/bitchord/ui/player/PlayerQueueKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,879:1\n122#2:880\n122#2:1016\n122#2:1166\n122#2:1167\n122#2:1200\n122#2:1201\n122#2:1274\n122#2:1275\n122#2:1308\n122#2:1309\n122#2:1316\n122#2:1317\n122#2:1318\n122#2:1319\n122#2:1320\n122#2:1357\n122#2:1358\n122#2:1359\n122#2:1391\n122#2:1418\n122#2:1419\n122#2:1438\n122#2:1439\n1#3:881\n1128#4,6:882\n1128#4,6:888\n1128#4,6:894\n1128#4,6:900\n1128#4,6:906\n1128#4,6:912\n1128#4,6:918\n1128#4,6:924\n1128#4,6:930\n1128#4,6:936\n1128#4,6:942\n1128#4,6:1049\n1128#4,6:1087\n1128#4,6:1093\n1128#4,6:1099\n1128#4,6:1243\n1128#4,6:1250\n1128#4,6:1256\n1128#4,6:1262\n1128#4,6:1268\n1128#4,6:1310\n1128#4,6:1406\n1128#4,6:1412\n87#5:948\n84#5,9:949\n94#5:1116\n87#5:1202\n83#5,10:1203\n94#5:1238\n87#5:1321\n84#5,9:1322\n94#5:1356\n81#6,6:958\n88#6,6:973\n81#6,6:990\n88#6,6:1005\n96#6:1014\n81#6,6:1027\n88#6,6:1042\n81#6,6:1065\n88#6,6:1080\n96#6:1107\n96#6:1111\n96#6:1115\n81#6,6:1140\n88#6,6:1155\n96#6:1164\n81#6,6:1178\n88#6,6:1193\n81#6,6:1213\n88#6,6:1228\n96#6:1237\n96#6:1241\n81#6,6:1286\n88#6,6:1301\n81#6,6:1331\n88#6,6:1346\n96#6:1355\n81#6,6:1369\n88#6,6:1384\n96#6:1394\n96#6:1398\n391#7,9:964\n400#7:979\n391#7,9:996\n400#7,3:1011\n391#7,9:1033\n400#7:1048\n391#7,9:1071\n400#7:1086\n401#7,2:1105\n401#7,2:1109\n401#7,2:1113\n391#7,9:1146\n400#7,3:1161\n391#7,9:1184\n400#7:1199\n391#7,9:1219\n400#7,3:1234\n401#7,2:1239\n391#7,9:1292\n400#7:1307\n391#7,9:1337\n400#7,3:1352\n391#7,9:1375\n400#7:1390\n401#7,2:1392\n401#7,2:1396\n99#8:980\n96#8,9:981\n106#8:1015\n99#8:1130\n96#8,9:1131\n106#8:1165\n99#8:1168\n96#8,9:1169\n106#8:1242\n99#8:1276\n96#8,9:1277\n106#8:1399\n70#9:1017\n67#9,9:1018\n70#9:1055\n67#9,9:1056\n77#9:1108\n77#9:1112\n70#9:1360\n68#9,8:1361\n77#9:1395\n168#10,13:1117\n168#10,13:1420\n75#11:1249\n61#12:1400\n61#12:1403\n70#13:1401\n70#13:1404\n80#13:1434\n22#14:1402\n22#14:1405\n32#15:1433\n85#16:1435\n117#16,2:1436\n*S KotlinDebug\n*F\n+ 1 PlayerQueue.kt\ncom/music/bitchord/ui/player/PlayerQueueKt\n*L\n137#1:880\n339#1:1016\n510#1:1166\n519#1:1167\n526#1:1200\n528#1:1201\n796#1:1274\n801#1:1275\n810#1:1308\n813#1:1309\n826#1:1316\n832#1:1317\n833#1:1318\n834#1:1319\n837#1:1320\n857#1:1357\n859#1:1358\n864#1:1359\n873#1:1391\n398#1:1418\n413#1:1419\n556#1:1438\n557#1:1439\n244#1:882,6\n245#1:888,6\n248#1:894,6\n249#1:900,6\n253#1:906,6\n256#1:912,6\n262#1:918,6\n270#1:924,6\n278#1:930,6\n308#1:936,6\n310#1:942,6\n356#1:1049,6\n437#1:1087,6\n433#1:1093,6\n434#1:1099,6\n599#1:1243,6\n611#1:1250,6\n789#1:1256,6\n790#1:1262,6\n791#1:1268,6\n814#1:1310,6\n387#1:1406,6\n388#1:1412,6\n324#1:948\n324#1:949,9\n324#1:1116\n529#1:1202\n529#1:1203,10\n529#1:1238\n838#1:1321\n838#1:1322,9\n838#1:1356\n324#1:958,6\n324#1:973,6\n325#1:990,6\n325#1:1005,6\n325#1:1014\n340#1:1027,6\n340#1:1042,6\n429#1:1065,6\n429#1:1080,6\n429#1:1107\n340#1:1111\n324#1:1115\n490#1:1140,6\n490#1:1155,6\n490#1:1164\n516#1:1178,6\n516#1:1193,6\n529#1:1213,6\n529#1:1228,6\n529#1:1237\n516#1:1241\n793#1:1286,6\n793#1:1301,6\n838#1:1331,6\n838#1:1346,6\n838#1:1355\n862#1:1369,6\n862#1:1384,6\n862#1:1394\n793#1:1398\n324#1:964,9\n324#1:979\n325#1:996,9\n325#1:1011,3\n340#1:1033,9\n340#1:1048\n429#1:1071,9\n429#1:1086\n429#1:1105,2\n340#1:1109,2\n324#1:1113,2\n490#1:1146,9\n490#1:1161,3\n516#1:1184,9\n516#1:1199\n529#1:1219,9\n529#1:1234,3\n516#1:1239,2\n793#1:1292,9\n793#1:1307\n838#1:1337,9\n838#1:1352,3\n862#1:1375,9\n862#1:1390\n862#1:1392,2\n793#1:1396,2\n325#1:980\n325#1:981,9\n325#1:1015\n490#1:1130\n490#1:1131,9\n490#1:1165\n516#1:1168\n516#1:1169,9\n516#1:1242\n793#1:1276\n793#1:1277,9\n793#1:1399\n340#1:1017\n340#1:1018,9\n429#1:1055\n429#1:1056,9\n429#1:1108\n340#1:1112\n862#1:1360\n862#1:1361,8\n862#1:1395\n462#1:1117,13\n364#1:1420,13\n603#1:1249\n157#1:1400\n158#1:1403\n157#1:1401\n158#1:1404\n437#1:1434\n157#1:1402\n158#1:1405\n437#1:1433\n308#1:1435\n308#1:1436,2\n*E\n"
)
public final class PlayerQueueKt {
   @NotNull
   private static final TweenSpec<IntOffset> QUEUE_ROW_MOTION = AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
   private static final float QUEUE_EDGE_SCROLL_ZONE;
   private static final float QUEUE_EDGE_SCROLL_SPEED;

   @NotNull
   public static final NestedScrollConnection keepScrollInList(@NotNull final LazyListState listState) {
      Intrinsics.checkNotNullParameter(listState, "listState");
      return new NestedScrollConnection() {
         @Override
         public long onPostScroll_DzOQY0M/* $VF was: onPostScroll-DzOQY0M */(long consumed, long available, int source) {
            return available;
         }

         @Override
         public Object onPreFling_QWom1Mo/* $VF was: onPreFling-QWom1Mo */(long available, Continuation<? super Velocity> $completion) {
            return Velocity.box_impl/* $VF was: box-impl */(
               Velocity.getY_impl/* $VF was: getY-impl */(available) > 0.0F && !listState.getCanScrollBackward()
                  ? available
                  : Velocity.Companion.getZero_9UxMQ8M/* $VF was: getZero-9UxMQ8M */()
            );
         }

         @Override
         public Object onPostFling_RZ2iAVY/* $VF was: onPostFling-RZ2iAVY */(long consumed, long available, Continuation<? super Velocity> $completion) {
            return Velocity.box_impl/* $VF was: box-impl */(available);
         }
      };
   }

   @NotNull
   public static final Modifier fadingEdges_VpY3zN4/* $VF was: fadingEdges-VpY3zN4 */(@NotNull Modifier $this$fadingEdges_u2dVpY3zN4, float top, float bottom) {
      Intrinsics.checkNotNullParameter($this$fadingEdges_u2dVpY3zN4, "$this$fadingEdges");
      return DrawModifierKt.drawWithContent(
         GraphicsLayerModifierKt.graphicsLayer__6ThJ44$default/* $VF was: graphicsLayer-_6ThJ44$default */(
            $this$fadingEdges_u2dVpY3zN4,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0L,
            null,
            false,
            null,
            0L,
            0L,
            CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */(),
            0,
            null,
            458751,
            null
         ),
         PlayerQueueKt::fadingEdges_VpY3zN4$lambda$0
      );
   }

   private static final QueueTracks splitQueue(List<Song> queue, int currentIndex) {
      if (0 <= currentIndex ? currentIndex >= queue.size() : true) {
         return QueueTracks.Companion.getEMPTY();
      }

      HashMap seen = new HashMap();
      int played = 0;
      int user = queue.size();
      int[] context = new int[user];

      while (played < user) {
         int autoplay = played;
         String id = ((Song)queue.get(autoplay)).getVideoId();
         Object var10 = seen.getOrDefault(id, 0);
         Integer it = (Integer)var10;
         int var14 = autoplay;
         int[] var13 = context;
         int var12/* $VF was: $i$a$-also-PlayerQueueKt$splitQueue$occurrence$1$1 */ = 0;
         seen.put(id, it + 1);
         Unit var15 = Unit.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var10, "also(...)");
         var13[var14] = ((Number)var10).intValue();
         played++;
      }

      int[] occurrence = context;
      ArrayList playedx = new ArrayList();
      ArrayList userx = new ArrayList();
      ArrayList contextx = new ArrayList();
      ArrayList autoplay = new ArrayList();

      for (int index = 0; index < currentIndex; index++) {
         playedx.add(splitQueue$track(queue, occurrence, index, "played"));
      }

      int index = currentIndex + 1;

      for (int var9 = queue.size(); index < var9; index++) {
         switch (((Song)queue.get(index)).getQueueTier()) {
            case USER_QUEUE:
               userx.add(splitQueue$track(queue, occurrence, index, "user"));
               break;
            case CONTEXT:
               contextx.add(splitQueue$track(queue, occurrence, index, "context"));
               break;
            case AUTOPLAY:
               autoplay.add(splitQueue$track(queue, occurrence, index, "autoplay"));
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }

      return new QueueTracks(splitQueue$track(queue, occurrence, currentIndex, "np"), playedx, userx, contextx, autoplay);
   }

   private static final Modifier queueMotion(LazyItemScope $this$queueMotion) {
      Companion var1 = Modifier.Companion;
      TweenSpec var2 = QUEUE_ROW_MOTION;
      return $this$queueMotion.animateItem(var1, null, var2, null);
   }

   @FunctionKeyMeta(key = 1307340360, startOffset = 10267, endOffset = 20606)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void InlineQueue(
      @NotNull List<Song> queue,
      int currentIndex,
      boolean autoplayEnabled,
      boolean controlsLocked,
      @NotNull Function1<? super Integer, Unit> onJumpTo,
      @NotNull Function1<? super Integer, Unit> onRemove,
      @NotNull Function2<? super Integer, ? super Integer, Unit> onMove,
      @NotNull Function0<Unit> onClear,
      @Nullable final Function1<? super Boolean, Unit> onScrollingChange,
      @Nullable Function1<? super Boolean, Unit> onDragActiveChange,
      boolean collapsePlayerOnScroll,
      @Nullable Function0<Unit> onRevealPlayer,
      @Nullable Function0<Unit> onHidePlayer,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var17
   ) {
      Intrinsics.checkNotNullParameter(queue, "queue");
      Intrinsics.checkNotNullParameter(onJumpTo, "onJumpTo");
      Intrinsics.checkNotNullParameter(onRemove, "onRemove");
      Intrinsics.checkNotNullParameter(onMove, "onMove");
      Intrinsics.checkNotNullParameter(onClear, "onClear");
      $composer = $composer.startRestartGroup(1307340360);
      ComposerKt.sourceInformation(
         $composer,
         "C(InlineQueue)N(queue,currentIndex,autoplayEnabled,controlsLocked,onJumpTo,onRemove,onMove,onClear,onScrollingChange,onDragActiveChange,collapsePlayerOnScroll,onRevealPlayer,onHidePlayer,modifier)243@10710L2,244@10758L2,247@10922L2,248@10957L2,251@11020L23,252@11074L88,252@11048L114,255@11184L51,256@11263L145,261@11426L65,262@11507L64,269@11948L34,277@12482L888,307@14015L34,309@14157L493,309@14128L522,323@14656L5948:PlayerQueue.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(queue) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(currentIndex) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(autoplayEnabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(controlsLocked) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onJumpTo) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onRemove) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onMove) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onClear) ? 8388608 : 4194304;
      }

      if ((var17 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onScrollingChange) ? 67108864 : 33554432;
      }

      if ((var17 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onDragActiveChange) ? 536870912 : 268435456;
      }

      if ((var17 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(collapsePlayerOnScroll) ? 4 : 2;
      }

      if ((var17 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onRevealPlayer) ? 32 : 16;
      }

      if ((var17 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onHidePlayer) ? 256 : 128;
      }

      if ((var17 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 1171) != 1170, $dirty & 1)) {
         if ((var17 & 256) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -2071317590, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer keepScroll = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = keepScroll.rememberedValue();
            int var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var26/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$1 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueue$lambda$0$0;
               keepScroll.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function1 listState = (Function1)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onScrollingChange = listState;
         }

         if ((var17 & 512) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -2071316054, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var156 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var156.rememberedValue();
            int var180/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var328;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var188/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$2 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueue$lambda$1$0;
               var156.updateRememberedValue(value$iv);
               var328 = value$iv;
            } else {
               var328 = it$iv;
            }

            Function1 var151 = (Function1)var328;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onDragActiveChange = var151;
         }

         if ((var17 & 1024) != 0) {
            collapsePlayerOnScroll = false;
         }

         if ((var17 & 2048) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -2071310806, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var157 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var157.rememberedValue();
            int var181/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var329;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var190/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$3 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueue$lambda$2$0;
               var157.updateRememberedValue(value$iv);
               var329 = value$iv;
            } else {
               var329 = it$iv;
            }

            Function0 var152 = (Function0)var329;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onRevealPlayer = var152;
         }

         if ((var17 & 4096) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -2071309686, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var158 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var158.rememberedValue();
            int var182/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var330;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var192/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$4 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueue$lambda$3$0;
               var158.updateRememberedValue(value$iv);
               var330 = value$iv;
            } else {
               var330 = it$iv;
            }

            Function0 var153 = (Function0)var330;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onHidePlayer = var153;
         }

         if ((var17 & 8192) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1307340360, $dirty, $dirty1, "com.music.bitchord.ui.player.InlineQueue (PlayerQueue.kt:250)");
         }

         final LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
         Modifier var331 = listState;
         ComposerKt.sourceInformationMarkerStart($composer, -2071305856, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var164 = $composer;
         boolean invalid$iv = $composer.changed(listState) | ($dirty & 234881024) == 67108864;
         int $i$f$cache = 0;
         Object it$iv = var164.rememberedValue();
         int var194/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10001;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10001 = it$iv;
         } else {
            LazyListState var147 = listState;
            int var27/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$5 */ = 0;
            Function2 var148 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           Flow var10000 = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                           Function1 var2 = onScrollingChange;
                           FlowCollector var10001x = new FlowCollector(var2) {
                              {
                                 this.$tmp0 = $tmp0;
                              }

                              public final Object emit(boolean p0, Continuation<? super Unit> $completionx) {
                                 Object var10000x = <unrepresentable>.invokeSuspend$suspendConversion0(this.$tmp0, p0, $completionx);
                                 return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
                              }

                              @Override
                              public final Function<?> getFunctionDelegate() {
                                 return new FunctionReferenceImpl(
                                    2,
                                    this.$tmp0,
                                    Kotlin.class,
                                    "suspendConversion0",
                                    "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
                                    0
                                 );
                              }

                              @Override
                              public final boolean equals(Object other) {
                                 return other instanceof FlowCollector
                                    ? (
                                       other instanceof FunctionAdapter
                                          ? Intrinsics.areEqual(this.getFunctionDelegate(), ((FunctionAdapter)other).getFunctionDelegate())
                                          : false
                                    )
                                    : false;
                              }

                              @Override
                              public final int hashCode() {
                                 return this.getFunctionDelegate().hashCode();
                              }
                           };
                           Continuation var10002 = this;
                           this.label = 1;
                           if (var10000.collect(var10001x, var10002) == var3) {
                              return var3;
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

                  private static final boolean invokeSuspend$lambda$0(LazyListState $listState) {
                     return $listState.isScrollInProgress();
                  }
               }
            );
            var331 = var147;
            Object value$iv = var148;
            var164.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var159 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var331, var159, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, -2071302373, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var171 = $composer;
         boolean invalid$ivx = $composer.changed(listState);
         it$iv = 0;
         var194/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var171.rememberedValue();
         int var198/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var194/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var331 = var194/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var202/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$keepScroll$1 */ = 0;
            Object value$iv = keepScrollInList(listState);
            var171.updateRememberedValue(value$iv);
            var331 = (NestedScrollConnection)value$iv;
         }

         NestedScrollConnection var165 = var331;
         ComposerKt.sourceInformationMarkerEnd($composer);
         NestedScrollConnection keepScroll = var165;
         NestedScrollConnection controlsOnScroll = PlayerLyricsKt.rememberPlayerControlsOnScroll(
            collapsePlayerOnScroll, onRevealPlayer, onHidePlayer, $composer, 14 & $dirty1 | 112 & $dirty1 | 896 & $dirty1, 0
         );
         ComposerKt.sourceInformationMarkerStart($composer, -2071294615, "CC(remember):PlayerQueue.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = $composer.changed(queue) | ($dirty & 112) == 32;
         var198/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var206/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var331 = (QueueTracks)it$ivx;
         } else {
            int var30/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$tracks$1 */ = 0;
            Object value$iv = splitQueue(queue, currentIndex);
            it$iv.updateRememberedValue(value$iv);
            var331 = (QueueTracks)value$iv;
         }

         QueueTracks var178 = var331;
         ComposerKt.sourceInformationMarkerEnd($composer);
         QueueTracks tracks = var178;
         final QueueDrag drag = rememberQueueDrag(listState, tracks, onMove, onDragActiveChange, $composer, 896 & $dirty >> 12 | 7168 & $dirty >> 18);
         final QueueTrack nowPlaying = tracks.getNowPlaying();
         ComposerKt.sourceInformationMarkerStart($composer, -2071277942, "CC(remember):PlayerQueue.kt#9igjgp");
         it$ivx = $composer;
         boolean invalid$ivxxx = false;
         int $i$f$cachex = 0;
         final Object it$ivxx = it$ivx.rememberedValue();
         final int var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            int var33/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$playedRevealed$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            it$ivx.updateRememberedValue(value$iv);
            var331 = (MutableState)value$iv;
         } else {
            var331 = (MutableState)it$ivxx;
         }

         MutableState var200 = var331;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState playedRevealed = var200;
         boolean playedShown = !tracks.getPlayed().isEmpty() && (Boolean)playedRevealed.getValue();
         var331 = Modifier.Companion;
         Function1 var346 = listState;
         ComposerKt.sourceInformationMarkerStart($composer, -2071260000, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var211 = $composer;
         it$ivxx = $composer.changed(listState);
         var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object it$ivxxx = var211.rememberedValue();
         int var34/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object var10002;
         if (!it$ivxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxxx;
         } else {
            LazyListState var326 = listState;
            Modifier var324 = var331;
            int var35/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$revealPlayed$1 */ = 0;
            PointerInputEventHandler var149 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000 = $this$pointerInput.awaitPointerEventScope(
                     (Function2)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitPointerEventScope = (AwaitPointerEventScope)this.L$0;
                              Object var23 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              Object var10000x;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    PointerEventPass var10001 = PointerEventPass.Initial;
                                    Continuation var10002 = this;
                                    this.L$0 = $this$awaitPointerEventScope;
                                    this.label = 1;
                                    var10000x = $this$awaitPointerEventScope.awaitPointerEvent(var10001, var10002);
                                    if (var10000x == var23) {
                                       return var23;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    var10000x = $result;
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              do {
                                 PointerEvent event = (PointerEvent)var10000x;
                                 int var5 = event.getType_7fucELk/* $VF was: getType-7fucELk */();
                                 float var46;
                                 if (PointerEventType.equals_impl0/* $VF was: equals-impl0 */(
                                    var5, PointerEventType.Companion.getScroll_7fucELk/* $VF was: getScroll-7fucELk */()
                                 )) {
                                    Iterable var24 = event.getChanges();
                                    float initial$iv = 0.0F;
                                    int $i$f$fold = 0;
                                    float accumulator$iv = initial$iv;

                                    for (Object element$iv : var24) {
                                       PointerInputChange var30 = (PointerInputChange)element$iv;
                                       float total = accumulator$iv;
                                       int var32/* $VF was: $i$a$-fold-PlayerQueueKt$InlineQueue$revealPlayed$1$1$1$pulled$1 */ = 0;
                                       long var34/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = var30.getScrollDelta_F1C5BW0/* $VF was: getScrollDelta-F1C5BW0 */();
                                       int var36/* $VF was: $i$f$getY-impl */ = 0;
                                       long value$iv$iv = var34/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                       int $i$f$unpackFloat2 = 0;
                                       int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                                       int $i$f$floatFromBits = 0;
                                       accumulator$iv = total + Float.intBitsToFloat(bits$iv$iv$iv);
                                    }

                                    var46 = accumulator$iv;
                                 } else if (!PointerEventType.equals_impl0/* $VF was: equals-impl0 */(
                                    var5, PointerEventType.Companion.getMove_7fucELk/* $VF was: getMove-7fucELk */()
                                 )) {
                                    var46 = 0.0F;
                                 } else {
                                    Iterable $this$fold$iv = event.getChanges();
                                    float initial$iv = 0.0F;
                                    int $i$f$fold = 0;
                                    float accumulator$iv = initial$iv;

                                    for (Object element$iv : $this$fold$iv) {
                                       PointerInputChange change = (PointerInputChange)element$iv;
                                       float total = accumulator$iv;
                                       int var14/* $VF was: $i$a$-fold-PlayerQueueKt$InlineQueue$revealPlayed$1$1$1$pulled$2 */ = 0;
                                       if (change.getPressed()) {
                                          long var15/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                          int var17/* $VF was: $i$f$getY-impl */ = 0;
                                          long value$iv$iv = var15/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                          int $i$f$unpackFloat2 = 0;
                                          int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                                          int $i$f$floatFromBits = 0;
                                          float var47 = Float.intBitsToFloat(bits$iv$iv$iv);
                                          var15/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = change.getPreviousPosition_F1C5BW0/* $VF was: getPreviousPosition-F1C5BW0 */();
                                          var17/* $VF was: $i$f$getY-impl */ = 0;
                                          value$iv$iv = var15/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                          $i$f$unpackFloat2 = 0;
                                          bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                                          $i$f$floatFromBits = 0;
                                          var46 = total + (var47 - Float.intBitsToFloat(bits$iv$iv$iv));
                                       } else {
                                          var46 = total;
                                       }

                                       accumulator$iv = var46;
                                    }

                                    var46 = accumulator$iv;
                                 }

                                 float pulled = var46;
                                 if (pulled > 1.0F && !(Boolean)playedRevealed.getValue() && !listState.getCanScrollBackward()) {
                                    playedRevealed.setValue(Boxing.boxBoolean(true));
                                 }

                                 PointerEventPass var48 = PointerEventPass.Initial;
                                 Continuation var49 = this;
                                 this.L$0 = $this$awaitPointerEventScope;
                                 this.label = 1;
                                 var10000x = $this$awaitPointerEventScope.awaitPointerEvent(var48, var49);
                              } while (var10000x != var23);

                              return var23;
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                              Function2 var3 = new <anonymous constructor>($completionx);
                              var3.L$0 = value;
                              return (Continuation<Unit>)var3;
                           }

                           public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
               }
            };
            var331 = var324;
            var346 = var326;
            Object value$iv = var149;
            var211.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         label500: {
            PointerInputEventHandler var208 = (PointerInputEventHandler)var10002;
            ComposerKt.sourceInformationMarkerEnd($composer);
            revealPlayed = SuspendingPointerInputFilterKt.pointerInput(var331, var346, var208);
            QueueTrack var212 = CollectionsKt.firstOrNull(tracks.getContext());
            Song contextSong = var212 != null ? var212.getSong() : null;
            if (contextSong != null) {
               it$ivxx = contextSong.getPlaybackSource();
               if (it$ivxx != null) {
                  it$ivxxx = it$ivxx;
                  String it = (String)it$ivxxx;
                  int var235/* $VF was: $i$a$-takeIf-PlayerQueueKt$InlineQueue$contextTitle$1 */ = 0;
                  String var219 = (String)(!StringsKt.isBlank(it) ? it$ivxxx : null);
                  var331 = var219;
                  if (var219 != null) {
                     break label500;
                  }
               }
            }

            label434: {
               if (contextSong != null) {
                  String var230 = contextSong.getAlbumName();
                  if (var230 != null) {
                     String var236 = var230;
                     String it = var236;
                     int var37/* $VF was: $i$a$-takeIf-PlayerQueueKt$InlineQueue$contextTitle$2 */ = 0;
                     var331 = !StringsKt.isBlank(it) ? var236 : null;
                     break label434;
                  }
               }

               var331 = null;
            }

            it$ivxxx = var331;
            var331 = (String)it$ivxxx;
            if (it$ivxxx == null) {
               label428: {
                  if (nowPlaying != null) {
                     Song var237 = nowPlaying.getSong();
                     if (var237 != null) {
                        String var243 = var237.getPlaybackSource();
                        if (var243 != null) {
                           String var248 = var243;
                           String it = var248;
                           int var39/* $VF was: $i$a$-takeIf-PlayerQueueKt$InlineQueue$contextTitle$3 */ = 0;
                           var331 = !StringsKt.isBlank(it) ? var248 : null;
                           break label428;
                        }
                     }
                  }

                  var331 = null;
               }

               String var231 = var331;
               var331 = var231;
               label417:
               if (var231 == null) {
                  if (nowPlaying != null) {
                     Song var238 = nowPlaying.getSong();
                     if (var238 != null) {
                        String var244 = var238.getAlbumName();
                        if (var244 != null) {
                           String var249 = var244;
                           String it = var249;
                           int var258/* $VF was: $i$a$-takeIf-PlayerQueueKt$InlineQueue$contextTitle$4 */ = 0;
                           var331 = !StringsKt.isBlank(it) ? var249 : null;
                           break label417;
                        }
                     }
                  }

                  var331 = null;
               }
            }
         }

         String contextTitle = var331;
         ComposerKt.sourceInformationMarkerStart($composer, -2071211798, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var226 = $composer;
         boolean invalid$ivxxxx = false;
         int $i$f$cachexx = 0;
         Object it$ivxxxx = var226.rememberedValue();
         int var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (it$ivxxxx == Composer.Companion.getEmpty()) {
            int var254/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$hasScrolledOnce$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var226.updateRememberedValue(value$iv);
            var331 = (MutableState)value$iv;
         } else {
            var331 = (MutableState)it$ivxxxx;
         }

         MutableState var220 = var331;
         ComposerKt.sourceInformationMarkerEnd($composer);
         it$ivxx = var220;
         var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = playedShown ? tracks.getPlayed().size() + 1 : 0;
         Integer var340 = currentIndex;
         ComposerKt.sourceInformationMarkerStart($composer, -2071206795, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var233 = $composer;
         boolean invalid$ivxxxxx = $composer.changed(listState)
            | $composer.changed(var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */)
            | $composer.changedInstance(drag)
            | $composer.changedInstance(nowPlaying);
         it$ivxxxx = 0;
         var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)var233.rememberedValue();
         int var256/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxxx && var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ != Composer.Companion.getEmpty()) {
            var346 = var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         } else {
            Integer var325 = var340;
            int var259/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$6 */ = 0;
            Function2 var327 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int I$0;
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0: {
                           ResultKt.throwOnFailure($result);
                           playedRevealed.setValue(Boxing.boxBoolean(false));
                           boolean scrolledAway = listState.getFirstVisibleItemIndex() != var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */
                              || listState.getFirstVisibleItemScrollOffset() != 0;
                           if (drag.getHeld() != null || nowPlaying == null || scrolledAway == 0) {
                              return Unit.INSTANCE;
                           }

                           if (PlayerQueueKt.InlineQueue$lambda$14((MutableState<Boolean>)it$iv)) {
                              LazyListState var6 = listState;
                              int var7 = var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
                              Continuation var8 = this;
                              this.I$0 = scrolledAway;
                              this.label = 1;
                              if (LazyListState.animateScrollToItem$default(var6, var7, 0, var8, 2, null) == var3) {
                                 return var3;
                              }

                              return Unit.INSTANCE;
                           }

                           LazyListState var10000 = listState;
                           int var10001 = var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
                           Continuation var10003 = this;
                           this.I$0 = scrolledAway;
                           this.label = 2;
                           if (LazyListState.scrollToItem$default(var10000, var10001, 0, var10003, 2, null) == var3) {
                              return var3;
                           }
                           break;
                        }
                        case 1: {
                           boolean scrolledAway = (boolean)this.I$0;
                           ResultKt.throwOnFailure($result);
                           return Unit.INSTANCE;
                        }
                        case 2: {
                           boolean scrolledAway = (boolean)this.I$0;
                           ResultKt.throwOnFailure($result);
                           break;
                        }
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     PlayerQueueKt.InlineQueue$lambda$15((MutableState<Boolean>)it$iv, true);
                     return Unit.INSTANCE;
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return new <anonymous constructor>($completion);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var340 = var325;
            Object value$iv = var327;
            var233.updateRememberedValue(value$iv);
            var346 = (Function2)value$iv;
         }

         Function2 var227 = var346;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var340, var227, $composer, 14 & $dirty >> 3);
         Modifier var228 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         it$ivxxxx = $composer;
         var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         var256/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivxxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv,
            horizontalAlignment$iv,
            (Composer)it$ivxxxx,
            14 & var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ >> 3 | 112 & var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ >> 3
         );
         Modifier var261 = var228;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$ivxxxx;
         int $changed$iv$iv = 112 & var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var261);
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
         int var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var56/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var250/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$InlineQueue_u24lambda_u2417 = ColumnScopeInstance.INSTANCE;
         int var60/* $VF was: $i$a$-Column-PlayerQueueKt$InlineQueue$7 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 574196793, "C324@14698L523,338@15230L29,339@15268L5330:PlayerQueue.kt#weqrxu");
         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.ui.Alignment.Vertical propagateMinConstraints$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivx = $composerx;
         short $changed$ivx = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, propagateMinConstraints$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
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
         int var81/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var84/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$InlineQueue_u24lambda_u2417_u240 = RowScopeInstance.INSTANCE;
         int var88/* $VF was: $i$a$-Row-PlayerQueueKt$InlineQueue$7$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1337404695, "C329@14864L32,330@14936L10,328@14835L222:PlayerQueue.kt#weqrxu");
         String var89 = StringResourcesKt.stringResource(String1_commonMainKt.getQueue(Res.string.INSTANCE), $composerxx, 0);
         TextStyle var90 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleLarge();
         long var91 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Modifier $composer$ivxxx = RowScope.weight$default($this$InlineQueue_u24lambda_u2417_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var89, $composer$ivxxx, var91, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var90, $composerxx, 384, 0, 65528
         );
         if (!tracks.getUser().isEmpty()) {
            $composerxx.startReplaceGroup(-1337150031);
            ComposerKt.sourceInformation($composerxx, "335@15149L10,335@15118L79");
            QueueClearButton(
               MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium(),
               controlsLocked,
               onClear,
               $composerxx,
               112 & $dirty >> 6 | 896 & $dirty >> 15
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1337043360);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var331 = Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var331, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         modifier$iv = fadingEdges_VpY3zN4$default/* $VF was: fadingEdges-VpY3zN4$default */(
            PlayerControlsKt.bleedHorizontally_3ABfNKs/* $VF was: bleedHorizontally-3ABfNKs */(
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null).then(revealPlayed), NowPlayingScreenKt.getPLAYER_GUTTER()
            ),
            0.0F,
            0.0F,
            3,
            null
         );
         $composer$ivx = $composerx;
         byte var266 = 0;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = false;
         measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$ivx);
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivx;
         $changed$iv$ivx = 112 & var266 << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$iv);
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
         var81/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var84/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxx = 6 | 112 & var266 >> 6;
         $composerxx = $composer$ivxx;
         BoxScope $this$InlineQueue_u24lambda_u2417_u241 = BoxScopeInstance.INSTANCE;
         var88/* $VF was: $i$a$-Row-PlayerQueueKt$InlineQueue$7$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1193760682, "C355@16001L3540,346@15479L4062,442@20510L78:PlayerQueue.kt#weqrxu");
         Modifier var292 = NestedScrollModifierKt.nestedScroll$default(
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), keepScroll, null, 2, null
            )
            .then(
               collapsePlayerOnScroll ? NestedScrollModifierKt.nestedScroll$default(Modifier.Companion, controlsOnScroll, null, 2, null) : Modifier.Companion
            );
         PaddingValues var294 = PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(
            NowPlayingScreenKt.getPLAYER_GUTTER(), 0.0F, 2, null
         );
         var331 = var292;
         LazyListState var348 = listState;
         PaddingValues var352 = var294;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerxx, 38523544, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer var94 = $composerxx;
         boolean invalid$ivxxxxxx = $composer.changed(playedShown)
            | $composer.changedInstance(tracks)
            | ($dirty & 57344) == 16384
            | ($dirty & 7168) == 2048
            | $composer.changedInstance(nowPlaying)
            | ($dirty & 458752) == 131072
            | ($dirty & 29360128) == 8388608
            | $composer.changedInstance(drag)
            | $composer.changed(contextTitle)
            | ($dirty & 896) == 256;
         int $i$f$cachexxx = 0;
         Object it$ivxxxxx = var94.rememberedValue();
         int var97/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
         Object var10009;
         if (!invalid$ivxxxxxx && it$ivxxxxx != Composer.Companion.getEmpty()) {
            var10009 = it$ivxxxxx;
         } else {
            Object var98 = null;
            boolean var99 = false;
            Object var100 = null;
            Object var101 = null;
            Object var102 = null;
            boolean var103 = false;
            PaddingValues var104 = var294;
            LazyListState var105 = listState;
            Modifier var106 = var292;
            int var107/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$1 */ = 0;
            Function1 var108 = PlayerQueueKt::InlineQueue$lambda$17$1$0$0;
            var331 = var106;
            var348 = var105;
            var352 = var104;
            var10003 = var103;
            var10004 = var102;
            var10005 = var101;
            var10006 = var100;
            var10007 = var99;
            var10008 = var98;
            Object value$iv = var108;
            var94.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 held = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         LazyDslKt.LazyColumn(
            var331,
            var348,
            var352,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            held,
            $composerxx,
            384,
            504
         );
         QueueTrack var293 = drag.getHeld();
         if (var293 == null) {
            $composerxx.startReplaceGroup(1197886253);
            $composerxx.endReplaceGroup();
            var331 = null;
         } else {
            $composerxx.startReplaceGroup(1197886254);
            ComposerKt.sourceInformation($composerxx, "*428@19811L484");
            QueueTrack heldx = var293;
            int var297/* $VF was: $i$a$-let-PlayerQueueKt$InlineQueue$7$2$2 */ = 0;
            Modifier var298 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               $this$InlineQueue_u24lambda_u2417_u241.matchParentSize(Modifier.Companion), NowPlayingScreenKt.getPLAYER_GUTTER(), 0.0F, 2, null
            );
            Composer var296 = $composerxx;
            it$ivxxxxx = 0;
            var97/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var296, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivxx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivxx);
            Modifier modifier$iv$ivx = var298;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = var296;
            int $changed$iv$ivxx = 112 & it$ivxxxxx << 3;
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
            int var125/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
            int var128/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxx = 6 | 112 & it$ivxxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            BoxScope $this$InlineQueue_u24lambda_u2417_u241_u241_u240 = BoxScopeInstance.INSTANCE;
            int var132/* $VF was: $i$a$-Box-PlayerQueueKt$InlineQueue$7$2$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 650813442, "C436@20211L43,432@20036L2,433@20075L2,429@19901L376:PlayerQueue.kt#weqrxu");
            Song var133 = heldx.getSong();
            var331 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -948827756, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer $this$cache$iv = $composerxxx;
            boolean invalid$ivxxxxxxx = $composerxxx.changedInstance(drag);
            int $i$f$cachexxxx = 0;
            Object it$ivxxxxxx = $this$cache$iv.rememberedValue();
            int var138/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            if (!invalid$ivxxxxxxx && it$ivxxxxxx != Composer.Companion.getEmpty()) {
               var346 = (Function1)it$ivxxxxxx;
            } else {
               Modifier var139 = var331;
               int var140/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$2$1$1 */ = 0;
               var346 = PlayerQueueKt::InlineQueue$lambda$17$1$1$0$0$0;
               var331 = var139;
               Object value$iv = var346;
               $this$cache$iv.updateRememberedValue(value$iv);
               var346 = (Function1)value$iv;
            }

            Function1 var142 = var346;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            Modifier var143 = OffsetKt.offset(var331, var142);
            Song var344 = var133;
            boolean var351 = false;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -948833397, "CC(remember):PlayerQueue.kt#9igjgp");
            $this$cache$iv = $composerxxx;
            invalid$ivxxxxxxx = false;
            $i$f$cachexxxx = 0;
            it$ivxxxxxx = $this$cache$iv.rememberedValue();
            var138/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var353;
            if (it$ivxxxxxx == Composer.Companion.getEmpty()) {
               boolean var144 = false;
               Song var314 = var133;
               int var316/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$2$1$2 */ = 0;
               Function0 var145 = PlayerQueueKt::InlineQueue$lambda$17$1$1$0$1$0;
               var344 = var314;
               var351 = var144;
               Object value$iv = var145;
               $this$cache$iv.updateRememberedValue(value$iv);
               var353 = (Function0)value$iv;
            } else {
               var353 = (Function0)it$ivxxxxxx;
            }

            Function0 var320 = var353;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            var353 = var320;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -948832149, "CC(remember):PlayerQueue.kt#9igjgp");
            $this$cache$iv = $composerxxx;
            invalid$ivxxxxxxx = false;
            $i$f$cachexxxx = 0;
            it$ivxxxxxx = $this$cache$iv.rememberedValue();
            var138/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var355;
            if (it$ivxxxxxx == Composer.Companion.getEmpty()) {
               Function0 var323 = var320;
               boolean var322 = var351;
               Song var315 = var344;
               int var318/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$2$1$3 */ = 0;
               Function0 var146 = PlayerQueueKt::InlineQueue$lambda$17$1$1$0$2$0;
               var344 = var315;
               var351 = var322;
               var353 = var323;
               Object value$iv = var146;
               $this$cache$iv.updateRememberedValue(value$iv);
               var355 = value$iv;
            } else {
               var355 = it$ivxxxxxx;
            }

            Function0 var321 = (Function0)var355;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            InlineQueueRow(var344, var351, var353, var321, var143, false, true, true, null, null, null, $composerxxx, 14159280, 0, 1824);
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var296);
            $composerxx.endReplaceGroup();
         }

         AppleScrollbar_jvmKt.AppleScrollbar(
            listState,
            SizeKt.fillMaxHeight$default($this$InlineQueue_u24lambda_u2417_u241.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0F, 1, null),
            $composerxx,
            0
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
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivxxxx);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var155 = $composer.endRestartGroup();
      if (var155 != null) {
         var155.updateScope(PlayerQueueKt::InlineQueue$lambda$18);
      }
   }

   private static final void queueSection(
      LazyListScope $this$queueSection,
      List<QueueTrack> rows,
      QueueSection section,
      QueueDrag drag,
      boolean locked,
      Function1<? super Integer, Unit> onJumpTo,
      Function1<? super Integer, Unit> onRemove
   ) {
      LazyListScope $this$items_u24default$iv = $this$queueSection;
      List items$iv = rows;
      Function1 key$iv = PlayerQueueKt::queueSection$lambda$0;
      Function1 contentType$iv = PlayerQueueKt$queueSection$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new PlayerQueueKt$queueSection$$inlined$items$default$2(key$iv, items$iv) : null,
         new PlayerQueueKt$queueSection$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new PlayerQueueKt$queueSection$$inlined$items$default$4(items$iv, drag, locked, onJumpTo, onRemove, section)
         )
      );
   }

   @FunctionKeyMeta(key = 1005944966, startOffset = 21930, endOffset = 22363)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void QueueHeading(
      String title, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> trailing, Composer $composer, int $changed, int var5
   ) {
      $composer = $composer.startRestartGroup(1005944966);
      ComposerKt.sourceInformation($composer, "C(QueueHeading)N(title,modifier,trailing)489@22053L308:PlayerQueue.kt#weqrxu");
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
         $dirty |= $composer.changedInstance(trailing) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var5 & 4) != 0) {
            trailing = ComposableSingletons$PlayerQueueKt.INSTANCE.getLambda$1197170140$sharedUi();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1005944966, $dirty, -1, "com.music.bitchord.ui.player.QueueHeading (PlayerQueue.kt:488)");
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384;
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
         RowScope $this$QueueHeading_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-PlayerQueueKt$QueueHeading$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 888653546, "C492@22206L10,490@22140L196,496@22345L10:PlayerQueue.kt#weqrxu");
         TextStyle var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         long var36 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.75F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var38 = RowScope.weight$default($this$QueueHeading_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            title, var38, var36, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var35, $composerx, 384 | 14 & $dirty, 0, 65528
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerQueueKt::QueueHeading$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1559705758, startOffset = 22385, endOffset = 22824)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void QueueClearButton(TextStyle style, boolean locked, Function0<Unit> onClear, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1559705758);
      ComposerKt.sourceInformation($composer, "C(QueueClearButton)N(style,locked,onClear)503@22489L32,502@22468L354:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(style) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(locked) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClear) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1559705758, $dirty, -1, "com.music.bitchord.ui.player.QueueClearButton (PlayerQueue.kt:501)");
         }

         String var6 = StringResourcesKt.stringResource(String0_commonMainKt.getClear(Res.string.INSTANCE), $composer, 0);
         long var7 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), locked ? 0.25F : 0.75F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), !locked, null, null, null, onClear, 14, null
         );
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         Modifier var9 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var6, var9, var7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, style, $composer, 0, 3670016 & $dirty << 18, 65528
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var15 = $composer.endRestartGroup();
      if (var15 != null) {
         var15.updateScope(PlayerQueueKt::QueueClearButton$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 484751088, startOffset = 22846, endOffset = 23871)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AutoplayHeading(boolean hasTracks, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(484751088);
      ComposerKt.sourceInformation($composer, "C(AutoplayHeading)N(hasTracks,modifier)515@22923L946:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(hasTracks) ? 4 : 2;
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
            ComposerKt.traceEventStart(484751088, $dirty, -1, "com.music.bitchord.ui.player.AutoplayHeading (PlayerQueue.kt:514)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         Modifier var69 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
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
         Modifier modifier$iv$iv = var69;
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
         RowScope $this$AutoplayHeading_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-PlayerQueueKt$AutoplayHeading$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -279803112, "C521@23096L187,527@23292L28,528@23329L534:PlayerQueue.kt#weqrxu");
         ImageVector modifier$iv = BitChordIcons.INSTANCE.getInfinity();
         long var35 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.75F, 0.0F, 0.0F, 0.0F, 14, null
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         Modifier $composer$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$iv, null, $composer$ivxx, var35, $composerx, 3504, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         Composer var75 = $composerx;
         byte var73 = 0;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var75, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var75, 14 & var73 >> 3 | 112 & var73 >> 3
         );
         Modifier modifier$iv$ivx = modifier$ivx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var75;
         int $changed$iv$ivx = 112 & var73 << 3;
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
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & var73 >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$AutoplayHeading_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Column-PlayerQueueKt$AutoplayHeading$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -788623466, "C530@23379L35,531@23454L10,529@23350L178,535@23570L150,538@23760L10,534@23541L312:PlayerQueue.kt#weqrxu"
         );
         String var64 = StringResourcesKt.stringResource(String0_commonMainKt.getAutoplay(Res.string.INSTANCE), $composerxx, 0);
         TextStyle var65 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var66 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var64, null, var66, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var65, $composerxx, 384, 0, 65530
         );
         var64 = StringResourcesKt.stringResource(
            hasTracks
               ? String0_commonMainKt.getAutoplay_queue_description(Res.string.INSTANCE)
               : String0_commonMainKt.getAutoplay_empty_description(Res.string.INSTANCE),
            $composerxx,
            0
         );
         var65 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var66 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var64, null, var66, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var65, $composerxx, 384, 0, 65530
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var75);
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

      ScopeUpdateScope var82 = $composer.endRestartGroup();
      if (var82 != null) {
         var82.updateScope(PlayerQueueKt::AutoplayHeading$lambda$1);
      }
   }

   public static final float edgeScrollSpeed(float top, float bottom, int viewportStart, int viewportEnd, float zone, float speed) {
      if (zone <= 0.0F) {
         return 0.0F;
      }

      float intoStart = viewportStart + zone - top;
      float intoEnd = bottom - (viewportEnd - zone);
      float var10000;
      if (intoStart > 0.0F && intoEnd <= 0.0F) {
         var10000 = -intoStart;
      } else {
         if (!(intoEnd > 0.0F) || !(intoStart <= 0.0F)) {
            return 0.0F;
         }

         var10000 = intoEnd;
      }

      float reach = var10000;
      float ramp = speed * (0.2F + 0.8F * RangesKt.coerceAtMost(Math.abs(reach) / zone, 1.0F));
      return reach < 0.0F ? -ramp : ramp;
   }

   @FunctionKeyMeta(key = -1460982394, startOffset = 25826, endOffset = 27246)
   @Composable
   private static final QueueDrag rememberQueueDrag(
      final LazyListState listState,
      QueueTracks tracks,
      Function2<? super Integer, ? super Integer, Unit> onMove,
      Function1<? super Boolean, Unit> onActiveChange,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         -1460982394,
         "C(rememberQueueDrag)N(listState,tracks,onMove,onActiveChange)598@26005L44,602@26163L7,610@26606L622,610@26574L654:PlayerQueue.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1460982394, $changed, -1, "com.music.bitchord.ui.player.rememberQueueDrag (PlayerQueue.kt:597)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 450230930, "CC(remember):PlayerQueue.kt#9igjgp");
      Composer $this$rememberQueueDrag_u24lambda_u241 = $composer;
      boolean invalid$iv = ($changed & 14 ^ 6) > 4 && $composer.changed(listState) || ($changed & 6) == 4;
      int $i$f$cache = 0;
      Object it$iv = $this$rememberQueueDrag_u24lambda_u241.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var13/* $VF was: $i$a$-cache-PlayerQueueKt$rememberQueueDrag$drag$1 */ = 0;
         Object value$iv = new QueueDrag(listState);
         $this$rememberQueueDrag_u24lambda_u241.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      QueueDrag direction = (QueueDrag)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final QueueDrag drag = direction;
      drag.setTracks(tracks);
      drag.setOnMove(onMove);
      drag.setOnActiveChange(onActiveChange);
      CompositionLocal var19 = CompositionLocalsKt.getLocalDensity();
      $this$rememberQueueDrag_u24lambda_u241 = $composer;
      invalid$iv = (boolean)0;
      $i$f$cache = 0;
      ComposerKt.sourceInformationMarkerStart($this$rememberQueueDrag_u24lambda_u241, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      it$iv = $this$rememberQueueDrag_u24lambda_u241.consume(var19);
      ComposerKt.sourceInformationMarkerEnd($this$rememberQueueDrag_u24lambda_u241);
      Density $this$rememberQueueDrag_u24lambda_u241x = (Density)it$iv;
      invalid$iv = (boolean)0;
      drag.setEdgeZone($this$rememberQueueDrag_u24lambda_u241x.toPx_0680j_4/* $VF was: toPx-0680j_4 */(QUEUE_EDGE_SCROLL_ZONE));
      drag.setEdgeSpeed($this$rememberQueueDrag_u24lambda_u241x.toPx_0680j_4/* $VF was: toPx-0680j_4 */(QUEUE_EDGE_SCROLL_SPEED));
      final int directionx = drag.getAutoScrollDir();
      QueueDrag var34 = drag;
      Integer var10001 = directionx;
      ComposerKt.sourceInformationMarkerStart($composer, 450250740, "CC(remember):PlayerQueue.kt#9igjgp");
      Composer var26 = $composer;
      boolean invalid$ivx = $composer.changed(directionx)
         | (($changed & 14 ^ 6) > 4 && $composer.changed(listState) || ($changed & 6) == 4)
         | $composer.changedInstance(drag);
      it$iv = 0;
      var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var26.rememberedValue();
      int var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var10002;
      if (!invalid$ivx && var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
         var10002 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
      } else {
         Integer var17 = var10001;
         QueueDrag var16 = drag;
         int var33/* $VF was: $i$a$-cache-PlayerQueueKt$rememberQueueDrag$2 */ = 0;
         Function2 var18 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     if (direction == 0) {
                        return Unit.INSTANCE;
                     }

                     ScrollableState var10000x = listState;
                     Function2 var10002x = (Function2)(new Function2<ScrollScope, Continuation<? super Unit>, Object>(null) {
                        long J$0;
                        int label;

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        @Override
                        public final Object invokeSuspend(Object $result) {
                           ScrollScope $this$scroll = (ScrollScope)this.L$0;
                           Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           long previous;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 Function1 var10000 = <unrepresentable>::invokeSuspend$lambda$0;
                                 Continuation var10001 = this;
                                 this.L$0 = $this$scroll;
                                 this.label = 1;
                                 Object var12 = MonotonicFrameClockKt.withFrameNanos(var10000, var10001);
                                 if (var12 == var8) {
                                    return var8;
                                 }

                                 previous = ((Number)var12).longValue();
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 previous = ((Number)$result).longValue();
                                 break;
                              case 2:
                                 previous = this.J$0;
                                 ResultKt.throwOnFailure($result);
                                 long now = ((Number)$result).longValue();
                                 float seconds = RangesKt.coerceAtMost((float)(now - previous) / 1.0E9F, 0.033333335F);
                                 previous = now;
                                 if ($this$scroll.scrollBy(drag.getAutoScrollSpeed() * seconds) == 0.0F) {
                                    return Unit.INSTANCE;
                                 }

                                 drag.scrolled();
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           while (true) {
                              Function1 var13 = <unrepresentable>::invokeSuspend$lambda$1;
                              Continuation var15 = this;
                              this.L$0 = $this$scroll;
                              this.J$0 = previous;
                              this.label = 2;
                              Object var14 = MonotonicFrameClockKt.withFrameNanos(var13, var15);
                              if (var14 == var8) {
                                 return var8;
                              }

                              long now = ((Number)var14).longValue();
                              float seconds = RangesKt.coerceAtMost((float)(now - previous) / 1.0E9F, 0.033333335F);
                              previous = now;
                              if ($this$scroll.scrollBy(drag.getAutoScrollSpeed() * seconds) == 0.0F) {
                                 return Unit.INSTANCE;
                              }

                              drag.scrolled();
                           }
                        }

                        @Override
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                           Function2 var3 = new <anonymous constructor>($completion);
                           var3.L$0 = value;
                           return (Continuation<Unit>)var3;
                        }

                        public final Object invoke(ScrollScope p1, Continuation<? super Unit> p2) {
                           return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }

                        private static final long invokeSuspend$lambda$0(long it) {
                           return it;
                        }

                        private static final long invokeSuspend$lambda$1(long it) {
                           return it;
                        }
                     });
                     Continuation var10003 = this;
                     this.label = 1;
                     if (ScrollableState.scroll$default(var10000x, null, var10002x, var10003, 1, null) == var2) {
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
               return new <anonymous constructor>((int)$completion);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         });
         var34 = var16;
         var10001 = var17;
         Object value$iv = var18;
         var26.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      Function2 var23 = (Function2)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.LaunchedEffect(var34, var10001, var23, $composer, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return drag;
   }

   @FunctionKeyMeta(key = -542796583, startOffset = 33079, endOffset = 37032)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void InlineQueueRow(
      Song song,
      boolean isCurrent,
      Function0<Unit> onClick,
      Function0<Unit> onRemove,
      Modifier modifier,
      boolean locked,
      boolean draggable,
      boolean lifted,
      final Function0<Unit> onDragStart,
      final Function1<? super Float, Unit> onDrag,
      final Function0<Unit> onDragEnd,
      Composer $composer,
      int $changed,
      int $changed1,
      int var14
   ) {
      $composer = $composer.startRestartGroup(-542796583);
      ComposerKt.sourceInformation(
         $composer,
         "C(InlineQueueRow)N(song,isCurrent,onClick,onRemove,modifier,locked,draggable,lifted,onDragStart,onDrag,onDragEnd)788@33595L2,789@33629L2,790@33661L2,792@33673L3357:PlayerQueue.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isCurrent) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onRemove) ? 2048 : 1024;
      }

      if ((var14 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var14 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(locked) ? 131072 : 65536;
      }

      if ((var14 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(draggable) ? 1048576 : 524288;
      }

      if ((var14 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(lifted) ? 8388608 : 4194304;
      }

      if ((var14 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onDragStart) ? 67108864 : 33554432;
      }

      if ((var14 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onDrag) ? 536870912 : 268435456;
      }

      if ((var14 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onDragEnd) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if ((var14 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var14 & 32) != 0) {
            locked = false;
         }

         if ((var14 & 64) != 0) {
            draggable = false;
         }

         if ((var14 & 128) != 0) {
            lifted = false;
         }

         if ((var14 & 256) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -1936456933, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer horizontalArrangement$iv = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = horizontalArrangement$iv.rememberedValue();
            int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var23/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueueRow$1 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueueRow$lambda$0$0;
               horizontalArrangement$iv.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 modifier$iv = (Function0)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onDragStart = modifier$iv;
         }

         if ((var14 & 512) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -1936455845, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var91 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var91.rememberedValue();
            int var105/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var181;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var109/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueueRow$2 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueueRow$lambda$1$0;
               var91.updateRememberedValue(value$iv);
               var181 = value$iv;
            } else {
               var181 = it$iv;
            }

            Function1 var86 = (Function1)var181;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onDrag = var86;
         }

         if ((var14 & 1024) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -1936454821, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var92 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var92.rememberedValue();
            int var106/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var182;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var111/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueueRow$3 */ = 0;
               Object value$iv = PlayerQueueKt::InlineQueueRow$lambda$2$0;
               var92.updateRememberedValue(value$iv);
               var182 = value$iv;
            } else {
               var182 = it$iv;
            }

            Function0 var87 = (Function0)var182;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onDragEnd = var87;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-542796583, $dirty, $dirty1, "com.music.bitchord.ui.player.InlineQueueRow (PlayerQueue.kt:791)");
         }

         Modifier var183 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         var183 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var183,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               lifted
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
               null,
               2,
               null
            ),
            !locked,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var90 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var183, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         androidx.compose.ui.Alignment.Vertical var98 = Alignment.Companion.getCenterVertically();
         Composer var101 = $composer;
         short var104 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var101, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var98, var101, 14 & var104 >> 3 | 112 & var104 >> 3);
         Modifier modifier$iv$iv = var90;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var101;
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
         int var37/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var40/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var104 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$InlineQueueRow_u24lambda_u243 = RowScopeInstance.INSTANCE;
         int var44/* $VF was: $i$a$-Row-PlayerQueueKt$InlineQueueRow$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1156786864, "C828@35231L30,827@35199L342,836@35550L29,837@35588L530:PlayerQueue.kt#weqrxu");
         if (draggable) {
            $composerx.startReplaceGroup(-1156829304);
            ComposerKt.sourceInformation($composerx, "806@34292L42,813@34667L457,804@34207L932,825@35152L28");
            ImageVector modifier$iv = DragHandleKt.getDragHandle(Rounded.INSTANCE);
            String contentAlignment$iv = StringResourcesKt.stringResource(String0_commonMainKt.getDrag_to_reorder(Res.string.INSTANCE), $composerx, 0);
            long var47 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null
            );
            var183 = Modifier.Companion;
            int $this$dp$ivx = 20;
            int $i$f$getDpx = 0;
            var183 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            $this$dp$ivx = -4;
            $i$f$getDpx = 0;
            var183 = OffsetKt.offset_VpY3zN4$default/* $VF was: offset-VpY3zN4$default */(
               var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            Unit var10001 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composerx, 378339550, "CC(remember):PlayerQueue.kt#9igjgp");
            Composer var141 = $composerx;
            boolean invalid$iv = ($dirty & 234881024) == 67108864 | ($dirty1 & 14) == 4 | ($dirty & 1879048192) == 536870912;
            int $i$f$cache = 0;
            Object it$iv = var141.rememberedValue();
            int var54/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               Unit var55 = var10001;
               Modifier var56 = var183;
               int var57/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueueRow$4$1 */ = 0;
               PointerInputEventHandler var58 = new PointerInputEventHandler() {
                  @Override
                  public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                     Object var10000 = DragGestureDetectorKt.detectDragGestures(
                        $this$pointerInput,
                        <unrepresentable>::invoke$lambda$0,
                        <unrepresentable>::invoke$lambda$1,
                        <unrepresentable>::invoke$lambda$2,
                        <unrepresentable>::invoke$lambda$3,
                        $completion
                     );
                     return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
                  }

                  private static final Unit invoke$lambda$0(Function0 $onDragStart, Offset it) {
                     $onDragStart.invoke();
                     return Unit.INSTANCE;
                  }

                  private static final Unit invoke$lambda$1(Function0 $onDragEnd) {
                     $onDragEnd.invoke();
                     return Unit.INSTANCE;
                  }

                  private static final Unit invoke$lambda$2(Function0 $onDragEnd) {
                     $onDragEnd.invoke();
                     return Unit.INSTANCE;
                  }

                  private static final Unit invoke$lambda$3(Function1 $onDrag, PointerInputChange change, Offset amount) {
                     Intrinsics.checkNotNullParameter(change, "change");
                     change.consume();
                     long var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = amount.unbox_impl/* $VF was: unbox-impl */();
                     int var5/* $VF was: $i$f$getY-impl */ = 0;
                     long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                     int $i$f$unpackFloat2 = 0;
                     int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                     int $i$f$floatFromBits = 0;
                     $onDrag.invoke(Float.intBitsToFloat(bits$iv$iv$iv));
                     return Unit.INSTANCE;
                  }
               };
               var183 = var56;
               var10001 = var55;
               Object value$iv = var58;
               var141.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            PointerInputEventHandler var136 = (PointerInputEventHandler)var10002;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier $changed$ivx = SuspendingPointerInputFilterKt.pointerInput(var183, var10001, var136);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$iv, contentAlignment$iv, $changed$ivx, var47, $composerx, 3072, 0);
            var183 = Modifier.Companion;
            int $this$dp$ivxx = 4;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1155871187);
            $composerx.endReplaceGroup();
         }

         String var189 = PlayerHostKt.rememberRemoteArtworkUrl(song, $composerx, 14 & $dirty);
         Modifier var196 = Modifier.Companion;
         int $this$dp$ivx = 44;
         int $i$f$getDpx = 0;
         var196 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var196, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 6;
         $i$f$getDpx = 0;
         var196 = ClipKt.clip(
            var196,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            )
         );
         $this$dp$ivx = 6;
         $i$f$getDpx = 0;
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            var189,
            null,
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SongTextKt.thumbnailBorder(
                  var196,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            null,
            null,
            null,
            null,
            0.0F,
            null,
            0,
            false,
            $composerx,
            48,
            0,
            2040
         );
         var183 = Modifier.Companion;
         $this$dp$ivx = 12;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var119 = RowScope.weight$default($this$InlineQueueRow_u24lambda_u243, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier var145 = var119;
         MeasurePolicy var147 = measurePolicy$ivx;
         Composer var149 = $composer$ivx;
         int var151 = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var149, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var149, 0));
         CompositionLocalMap localMap$iv$ivx = var149.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var149, var145);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = var149;
         int $changed$iv$iv$ivx = 6 | 896 & var151 << 6;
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
         int var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var147, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var73/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$InlineQueueRow_u24lambda_u243_u241 = ColumnScopeInstance.INSTANCE;
         int var77/* $VF was: $i$a$-Column-PlayerQueueKt$InlineQueueRow$4$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -223460218, "C840@35716L10,838@35630L212,845@35935L10,843@35855L253:PlayerQueue.kt#weqrxu");
         SongTextKt.ExplicitSongTitle_cf5BqRc/* $VF was: ExplicitSongTitle-cf5BqRc */(
            song,
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium(),
            isCurrent
               ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */()
               : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
               ),
            null,
            $composerxx,
            14 & $dirty,
            8
         );
         String var78 = song.getArtist();
         TextStyle var79 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var80 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         int $this$dp$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var78, null, var80, 0L, null, null, null, 0L, null, null, 0L, $this$dp$ivxx, false, 1, 0, null, var79, $composerxx, 384, 3120, 55290
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var149);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         if (isCurrent) {
            $composerx.startReplaceGroup(-1154917875);
            ComposerKt.sourceInformation($composerx, "854@36240L38,852@36156L222,858@36391L29");
            ImageVector var120 = GraphicEqKt.getGraphicEq(Rounded.INSTANCE);
            String var130 = StringResourcesKt.stringResource(String0_commonMainKt.getNow_playing(Res.string.INSTANCE), $composerx, 0);
            long var134 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var183 = Modifier.Companion;
            $i$f$Column = 18;
            int $i$f$getDpxx = 0;
            Modifier var158 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var120, var130, var158, var134, $composerx, 3456, 0);
            var183 = Modifier.Companion;
            $this$dp$ivx = 10;
            $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1154641107);
            $composerx.endReplaceGroup();
         }

         if (!locked && onRemove != null) {
            $composerx.startReplaceGroup(-1154582331);
            ComposerKt.sourceInformation($composerx, "861@36486L528");
            var183 = Modifier.Companion;
            $this$dp$ivx = 32;
            $i$f$getDpx = 0;
            Modifier var123 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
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
            Alignment var133 = Alignment.Companion.getCenter();
            $composer$ivx = $composerx;
            byte var159 = 48;
            $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var133, propagateMinConstraints$iv);
            var145 = var123;
            var147 = measurePolicy$ivx;
            var149 = $composer$ivx;
            var151 = 112 & var159 << 3;
            $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(var149, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var149, 0));
            localMap$iv$ivx = var149.getCurrentCompositionLocalMap();
            materialized$iv$ivx = ComposedModifierKt.materializeModifier(var149, var145);
            factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$ivx = var149;
            $changed$iv$iv$ivx = 6 | 896 & var151 << 6;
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
            var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var147, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivxx = $composer$iv$iv$ivx;
            var73/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedxx = 6 | 112 & var159 >> 6;
            $composerxx = $composer$ivxx;
            BoxScope $this$InlineQueueRow_u24lambda_u243_u242 = BoxScopeInstance.INSTANCE;
            var77/* $VF was: $i$a$-Column-PlayerQueueKt$InlineQueueRow$4$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1659883711, "C870@36824L44,868@36736L264:PlayerQueue.kt#weqrxu");
            ImageVector var177 = CloseKt.getClose(Rounded.INSTANCE);
            String var178 = StringResourcesKt.stringResource(String1_commonMainKt.getRemove_from_queue(Res.string.INSTANCE), $composerxx, 0);
            var80 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
            );
            var183 = Modifier.Companion;
            $this$dp$ivxx = 18;
            int $i$f$getDpxx = 0;
            Modifier var84 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var183, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var177, var178, var84, var80, $composerxx, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var149);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1154051859);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var101);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var195 = $composer.endRestartGroup();
      if (var195 != null) {
         var195.updateScope(PlayerQueueKt::InlineQueueRow$lambda$4);
      }
   }

   private static final Unit fadingEdges_VpY3zN4$lambda$0(float $top, float $bottom, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      float topPx = $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */($top);
      if (topPx > 0.0F) {
         DrawScope var10000 = $this$drawWithContent;
         androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
         Color[] bottomPx = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()),
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */())
         };
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
            var10000,
            androidx.compose.ui.graphics.Brush.Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
               var10001, CollectionsKt.listOf(bottomPx), 0.0F, topPx, 0, 8, null
            ),
            0L,
            0L,
            0.0F,
            null,
            null,
            BlendMode.Companion.getDstIn_0nO6VwU/* $VF was: getDstIn-0nO6VwU */(),
            62,
            null
         );
      }

      float bottomPx = $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */($bottom);
      if (bottomPx > 0.0F) {
         DrawScope var21 = $this$drawWithContent;
         androidx.compose.ui.graphics.Brush.Companion var22 = Brush.Companion;
         Color[] var5 = new Color[]{
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */()),
            Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())
         };
         List var10002 = CollectionsKt.listOf(var5);
         long var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var7/* $VF was: $i$f$getHeight-impl */ = 0;
         long value$iv$iv = var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat2 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
         int $i$f$floatFromBits = 0;
         float var10003 = Float.intBitsToFloat(bits$iv$iv$iv) - bottomPx;
         long var15/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         var7/* $VF was: $i$f$getHeight-impl */ = 0;
         value$iv$iv = var15/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
         $i$f$unpackFloat2 = 0;
         bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
         $i$f$floatFromBits = 0;
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
            var21,
            androidx.compose.ui.graphics.Brush.Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
               var22, var10002, var10003, Float.intBitsToFloat(bits$iv$iv$iv), 0, 8, null
            ),
            0L,
            0L,
            0.0F,
            null,
            null,
            BlendMode.Companion.getDstIn_0nO6VwU/* $VF was: getDstIn-0nO6VwU */(),
            62,
            null
         );
      }

      return Unit.INSTANCE;
   }

   private static final QueueTrack splitQueue$track(List<Song> $queue, int[] occurrence, int index, String prefix) {
      Song song = (Song)$queue.get(index);
      QueueTrack var10000 = new QueueTrack;
      String var10005 = song.getQueueEntryId();
      if (var10005 == null) {
         var10005 = song.getVideoId() + "#" + occurrence[index];
      }

      var10000./* $VF: Unable to resugar constructor */<init>(index, song, prefix + "_" + var10005);
      return var10000;
   }

   private static final Unit InlineQueue$lambda$0$0(boolean it) {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$1$0(boolean it) {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$2$0() {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$3$0() {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$17$1$0$0$2$0$0(Function1 $onJumpTo, QueueTrack $nowPlaying) {
      $onJumpTo.invoke($nowPlaying.getTimelineIndex());
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$17$1$0$0$2$1$0(Function1 $onRemove, QueueTrack $nowPlaying) {
      $onRemove.invoke($nowPlaying.getTimelineIndex());
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1722096940, startOffset = 18155, endOffset = 18289)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit InlineQueue$lambda$17$1$0$0$3$0(boolean $controlsLocked, Function0 $onClear, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C399@18216L10,399@18185L78:PlayerQueue.kt#weqrxu");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1722096940,
               $changed,
               -1,
               "com.music.bitchord.ui.player.InlineQueue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerQueue.kt:399)"
            );
         }

         QueueClearButton(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $controlsLocked, $onClear, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object InlineQueue$lambda$17$1$0$0$0(QueueTrack it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getKey();
   }

   @FunctionKeyMeta(key = -1922994910, startOffset = 17336, endOffset = 17787)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit InlineQueue$lambda$17$1$0$0$2(
      QueueTrack $nowPlaying, Function1 $onJumpTo, Function1 $onRemove, boolean $controlsLocked, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C386@17514L38,387@17593L38,383@17362L403:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$item) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1922994910,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.InlineQueue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerQueue.kt:383)"
            );
         }

         Song var8 = $nowPlaying.getSong();
         Modifier var9 = queueMotion($this$item);
         Song var10000 = var8;
         boolean var10001 = true;
         ComposerKt.sourceInformationMarkerStart($composer, -1162165496, "CC(remember):PlayerQueue.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onJumpTo) | $composer.changedInstance($nowPlaying);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = (Function0)it$iv;
         } else {
            boolean var19 = true;
            Song var18 = var8;
            int var16/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$1$1$3$1 */ = 0;
            Function0 var20 = PlayerQueueKt::InlineQueue$lambda$17$1$0$0$2$0$0;
            var10000 = var18;
            var10001 = var19;
            Object value$iv = var20;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = (Function0)value$iv;
         }

         Function0 var10 = var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10002 = var10;
         ComposerKt.sourceInformationMarkerStart($composer, -1162162968, "CC(remember):PlayerQueue.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onRemove) | $composer.changedInstance($nowPlaying);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            Function0 var32 = var10;
            boolean var31 = var10001;
            Song var30 = var10000;
            int var28/* $VF was: $i$a$-cache-PlayerQueueKt$InlineQueue$7$2$1$1$3$2 */ = 0;
            Function0 var21 = PlayerQueueKt::InlineQueue$lambda$17$1$0$0$2$1$0;
            var10000 = var30;
            var10001 = var31;
            var10002 = var32;
            Object value$iv = var21;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         var10 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         InlineQueueRow(var10000, var10001, var10002, var10, var9, $controlsLocked, false, false, null, null, null, $composer, 48, 0, 1984);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -2064731028, startOffset = 17906, endOffset = 18311)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit InlineQueue$lambda$17$1$0$0$3(
      boolean $controlsLocked, Function0 $onClear, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C396@17982L40,398@18155L134,395@17932L357:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$item) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2064731028,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.InlineQueue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerQueue.kt:395)"
            );
         }

         String var10000 = StringResourcesKt.stringResource(String0_commonMainKt.getNext_in_queue(Res.string.INSTANCE), $composer, 0);
         Modifier var10001 = Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         QueueHeading(
            var10000,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10001, 0.0F, var10003, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
               )
               .then(queueMotion($this$item)),
            ComposableLambdaKt.rememberComposableLambda(1722096940, true, PlayerQueueKt::InlineQueue$lambda$17$1$0$0$3$0, $composer, 54),
            $composer,
            384,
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

   @FunctionKeyMeta(key = 1319356525, startOffset = 18537, endOffset = 19009)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit InlineQueue$lambda$17$1$0$0$4(String $contextTitle, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C406@18563L424:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$item) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1319356525,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.InlineQueue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerQueue.kt:406)"
            );
         }

         String var12;
         if ($contextTitle != null) {
            $composer.startReplaceGroup(1704615299);
            ComposerKt.sourceInformation($composer, "408@18673L50");
            StringResource var10000 = String0_commonMainKt.getNext_from(Res.string.INSTANCE);
            Object[] $i$f$getDp = new Object[]{$contextTitle};
            String $this$dp$iv = StringResourcesKt.stringResource(var10000, $i$f$getDp, $composer, 0);
            $composer.endReplaceGroup();
            var12 = $this$dp$iv;
         } else {
            $composer.startReplaceGroup(1704733781);
            ComposerKt.sourceInformation($composer, "410@18793L32");
            String var7 = StringResourcesKt.stringResource(String1_commonMainKt.getQueue(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var12 = var7;
         }

         Modifier var10001 = Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         QueueHeading(
            var12,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10001, 0.0F, var10003, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
               )
               .then(queueMotion($this$item)),
            null,
            $composer,
            0,
            4
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 408476782, startOffset = 19263, endOffset = 19394)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit InlineQueue$lambda$17$1$0$0$5(QueueTracks $tracks, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C419@19289L83:PlayerQueue.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$item) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               408476782,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.InlineQueue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerQueue.kt:419)"
            );
         }

         AutoplayHeading(!$tracks.getAutoplay().isEmpty(), queueMotion($this$item), $composer, 0, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$17$1$0$0(
      boolean $playedShown,
      QueueTracks $tracks,
      QueueTrack $nowPlaying,
      QueueDrag $drag,
      boolean $controlsLocked,
      Function1 $onJumpTo,
      Function1 $onRemove,
      boolean $autoplayEnabled,
      Function0 $onClear,
      String $contextTitle,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if ($playedShown) {
         LazyListScope.item$default(
            $this$LazyColumn, "header-played", null, ComposableSingletons$PlayerQueueKt.INSTANCE.getLambda$2097718260$sharedUi(), 2, null
         );
         LazyListScope $this$items_u24default$iv = $this$LazyColumn;
         List items$iv = $tracks.getPlayed();
         Function1 key$iv = PlayerQueueKt::InlineQueue$lambda$17$1$0$0$0;
         Function1 contentType$iv = PlayerQueueKt$InlineQueue$lambda$17$1$0$0$$inlined$items$default$1.INSTANCE;
         int $i$f$items = 0;
         $this$items_u24default$iv.items(
            items$iv.size(),
            key$iv != null ? new PlayerQueueKt$InlineQueue$lambda$17$1$0$0$$inlined$items$default$2(key$iv, items$iv) : null,
            new PlayerQueueKt$InlineQueue$lambda$17$1$0$0$$inlined$items$default$3(contentType$iv, items$iv),
            ComposableLambdaKt.composableLambdaInstance(
               802480018, true, new PlayerQueueKt$InlineQueue$lambda$17$1$0$0$$inlined$items$default$4(items$iv, $onJumpTo, $controlsLocked)
            )
         );
      }

      if ($nowPlaying != null) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "header-now-playing",
            null,
            ComposableSingletons$PlayerQueueKt.INSTANCE.getLambda$_1153851285$sharedUi/* $VF was: getLambda$-1153851285$sharedUi */(),
            2,
            null
         );
         LazyListScope.item$default(
            $this$LazyColumn,
            $nowPlaying.getKey(),
            null,
            ComposableLambdaKt.composableLambdaInstance(-1922994910, true, PlayerQueueKt::InlineQueue$lambda$17$1$0$0$2),
            2,
            null
         );
      }

      if (!$tracks.getUser().isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "header-user-queue",
            null,
            ComposableLambdaKt.composableLambdaInstance(-2064731028, true, PlayerQueueKt::InlineQueue$lambda$17$1$0$0$3),
            2,
            null
         );
         queueSection($this$LazyColumn, $tracks.getUser(), QueueSection.USER, $drag, $controlsLocked, $onJumpTo, $onRemove);
      }

      if (!$tracks.getContext().isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "header-context",
            null,
            ComposableLambdaKt.composableLambdaInstance(1319356525, true, PlayerQueueKt::InlineQueue$lambda$17$1$0$0$4),
            2,
            null
         );
         queueSection($this$LazyColumn, $tracks.getContext(), QueueSection.CONTEXT, $drag, $controlsLocked, $onJumpTo, $onRemove);
      }

      if ($autoplayEnabled || !$tracks.getAutoplay().isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "autoplay-heading",
            null,
            ComposableLambdaKt.composableLambdaInstance(408476782, true, PlayerQueueKt::InlineQueue$lambda$17$1$0$0$5),
            2,
            null
         );
         queueSection($this$LazyColumn, $tracks.getAutoplay(), QueueSection.AUTOPLAY, $drag, $controlsLocked, $onJumpTo, $onRemove);
      }

      return Unit.INSTANCE;
   }

   private static final IntOffset InlineQueue$lambda$17$1$1$0$0$0(QueueDrag $drag, Density $this$offset) {
      Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
      byte x$iv = 0;
      int y$iv = MathKt.roundToInt($drag.getHeldTop());
      int $i$f$IntOffset = 0;
      byte val1$iv$iv = x$iv;
      int val2$iv$iv = y$iv;
      int $i$f$packInts = 0;
      return IntOffset.box_impl/* $VF was: box-impl */(
         IntOffset.constructor_impl/* $VF was: constructor-impl */((long)val1$iv$iv << 32 | val2$iv$iv & 4294967295L)
      );
   }

   private static final Unit InlineQueue$lambda$17$1$1$0$1$0() {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueue$lambda$17$1$1$0$2$0() {
      return Unit.INSTANCE;
   }

   private static final boolean InlineQueue$lambda$14(MutableState<Boolean> $hasScrolledOnce$delegate) {
      State $this$getValue$iv = $hasScrolledOnce$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void InlineQueue$lambda$15(MutableState<Boolean> $hasScrolledOnce$delegate, boolean var1) {
      MutableState $this$setValue$iv = $hasScrolledOnce$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit InlineQueue$lambda$18(
      List $queue,
      int $currentIndex,
      boolean $autoplayEnabled,
      boolean $controlsLocked,
      Function1 $onJumpTo,
      Function1 $onRemove,
      Function2 $onMove,
      Function0 $onClear,
      Function1 $onScrollingChange,
      Function1 $onDragActiveChange,
      boolean $collapsePlayerOnScroll,
      Function0 $onRevealPlayer,
      Function0 $onHidePlayer,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      InlineQueue(
         $queue,
         $currentIndex,
         $autoplayEnabled,
         $controlsLocked,
         $onJumpTo,
         $onRemove,
         $onMove,
         $onClear,
         $onScrollingChange,
         $onDragActiveChange,
         $collapsePlayerOnScroll,
         $onRevealPlayer,
         $onHidePlayer,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Object queueSection$lambda$0(QueueTrack it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getKey();
   }

   private static final Unit QueueHeading$lambda$1(
      String $title, Modifier $modifier, Function2 $trailing, int $$changed, int $$default, Composer $composer, int $force
   ) {
      QueueHeading($title, $modifier, $trailing, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit QueueClearButton$lambda$0(TextStyle $style, boolean $locked, Function0 $onClear, int $$changed, Composer $composer, int $force) {
      QueueClearButton($style, $locked, $onClear, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit AutoplayHeading$lambda$1(boolean $hasTracks, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      AutoplayHeading($hasTracks, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueueRow$lambda$0$0() {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueueRow$lambda$1$0(float it) {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueueRow$lambda$2$0() {
      return Unit.INSTANCE;
   }

   private static final Unit InlineQueueRow$lambda$4(
      Song $song,
      boolean $isCurrent,
      Function0 $onClick,
      Function0 $onRemove,
      Modifier $modifier,
      boolean $locked,
      boolean $draggable,
      boolean $lifted,
      Function0 $onDragStart,
      Function1 $onDrag,
      Function0 $onDragEnd,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      InlineQueueRow(
         $song,
         $isCurrent,
         $onClick,
         $onRemove,
         $modifier,
         $locked,
         $draggable,
         $lifted,
         $onDragStart,
         $onDrag,
         $onDragEnd,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 40;
      int $i$f$getDp = 0;
      QUEUE_EDGE_SCROLL_ZONE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 340;
      $i$f$getDp = 0;
      QUEUE_EDGE_SCROLL_SPEED = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
