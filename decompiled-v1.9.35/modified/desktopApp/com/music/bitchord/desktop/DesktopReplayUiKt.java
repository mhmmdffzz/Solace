package com.music.bitchord.desktop;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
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
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.Color.Companion;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\u0015\u001aH\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0002\u001a+\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010#H\u0003¢\u0006\u0002\u0010$\u001a\u0015\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010'\u001a'\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0015\u00100\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u00101\u001a'\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\b\b\u0002\u00105\u001a\u000206H\u0003¢\u0006\u0002\u00107\u001a\u001f\u00108\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00072\b\b\u0002\u00105\u001a\u000206H\u0003¢\u0006\u0002\u00109\u001a\u0015\u0010:\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010;\u001a\u0017\u0010<\u001a\u00020\u00012\b\u0010=\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0002\u0010>\u001a\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u00032\u0006\u0010@\u001a\u00020\u001eH\u0000\u001a\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u00032\u0006\u0010@\u001a\u00020\u001eH\u0000\u001a\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u00032\u0006\u0010@\u001a\u00020\u001eH\u0000\u001a\u0014\u0010C\u001a\u00020\u001c*\u00020D2\u0006\u0010E\u001a\u00020\u001eH\u0002\u001a\u0012\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001b*\u00020\u0003H\u0000\u001a\u000e\u0010H\u001a\u0004\u0018\u00010\u0007*\u00020\u0003H\u0000\u001a\u0010\u0010I\u001a\u00020\u00072\u0006\u00104\u001a\u00020JH\u0000\u001a\u0010\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001eH\u0002\u001a\u0010\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020JH\u0000\u001a\u0010\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u001eH\u0002\u001a\u0010\u0010Q\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u0007H\u0002\"\u000e\u0010S\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010T\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010U\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010V\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010W¨\u0006X²\u0006\n\u0010Y\u001a\u00020ZX\u008a\u0084\u0002²\u0006\f\u0010[\u001a\u0004\u0018\u00010\\X\u008a\u0084\u0002",
   d2 = {
         "DesktopReplayPage",
         "",
         "summary",
         "Lcom/music/bitchord/desktop/DesktopReplaySummary;",
         "period",
         "Lcom/music/bitchord/desktop/DesktopReplayPeriod;",
         "holder",
         "",
         "onPeriodChange",
         "Lkotlin/Function1;",
         "onPlaySong",
         "Lcom/music/bitchord/data/model/Song;",
         "onOpenArtist",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "listState",
         "Landroidx/compose/foundation/lazy/LazyListState;",
         "(Lcom/music/bitchord/desktop/DesktopReplaySummary;Lcom/music/bitchord/desktop/DesktopReplayPeriod;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/Composer;I)V",
         "PeriodPicker",
         "selected",
         "onSelect",
         "(Lcom/music/bitchord/desktop/DesktopReplayPeriod;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "chart",
         "Landroidx/compose/foundation/lazy/LazyListScope;",
         "key",
         "title",
         "rows",
         "",
         "Lcom/music/bitchord/desktop/DesktopReplayRow;",
         "onClick",
         "",
         "circular",
         "",
         "ChartRow",
         "row",
         "Lkotlin/Function0;",
         "(Lcom/music/bitchord/desktop/DesktopReplayRow;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "RankBadge",
         "rank",
         "(ILandroidx/compose/runtime/Composer;I)V",
         "InitialTile",
         "text",
         "size",
         "Landroidx/compose/ui/unit/Dp;",
         "shape",
         "Landroidx/compose/ui/graphics/Shape;",
         "InitialTile-rAjV9yQ",
         "(Ljava/lang/String;FLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V",
         "Habits",
         "(Lcom/music/bitchord/desktop/DesktopReplaySummary;Landroidx/compose/runtime/Composer;I)V",
         "StatTile",
         "label",
         "value",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "Note",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "EmptyReplay",
         "(Lcom/music/bitchord/desktop/DesktopReplayPeriod;Landroidx/compose/runtime/Composer;I)V",
         "DesktopMesh",
         "url",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "songRows",
         "limit",
         "artistRows",
         "albumRows",
         "toRow",
         "Lcom/music/bitchord/desktop/DesktopRankedEntry;",
         "index",
         "heroCards",
         "Lcom/music/bitchord/desktop/DesktopReplayHeroCard;",
         "memberSince",
         "grouped",
         "",
         "plays",
         "count",
         "formatListening",
         "ms",
         "formatHour",
         "hour",
         "formatDay",
         "iso",
         "CHART_LENGTH",
         "ROW_ART_PX",
         "MESH_SOURCE_PX",
         "GUTTER",
         "F",
         "desktopApp",
         "background",
         "Landroidx/compose/ui/graphics/Color;",
         "mesh",
         "Landroidx/compose/ui/graphics/ImageBitmap;"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopReplayUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopReplayUi.kt\ncom/music/bitchord/desktop/DesktopReplayUiKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 16 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,548:1\n70#2:549\n67#2,9:550\n77#2:590\n70#2:730\n68#2,8:731\n77#2:764\n81#3,6:559\n88#3,6:574\n96#3:589\n81#3,6:603\n88#3,6:618\n96#3:637\n81#3,6:664\n88#3,6:679\n81#3,6:699\n88#3,6:714\n96#3:723\n96#3:727\n81#3,6:739\n88#3,6:754\n96#3:763\n81#3,6:775\n88#3,6:790\n81#3,6:810\n88#3,6:825\n96#3:834\n96#3:840\n81#3,6:854\n88#3,6:869\n96#3:878\n81#3,6:891\n88#3,6:906\n96#3:918\n81#3,6:973\n88#3,6:988\n81#3,6:1005\n88#3,6:1020\n96#3:1032\n96#3:1036\n391#4,9:565\n400#4:580\n401#4,2:587\n391#4,9:609\n400#4:624\n401#4,2:635\n391#4,9:670\n400#4:685\n391#4,9:705\n400#4,3:720\n401#4,2:725\n391#4,9:745\n400#4,3:760\n391#4,9:781\n400#4:796\n391#4,9:816\n400#4,3:831\n401#4,2:838\n391#4,9:860\n400#4,3:875\n391#4,9:897\n400#4:912\n401#4,2:916\n391#4,9:979\n400#4:994\n391#4,9:1011\n400#4:1026\n401#4,2:1030\n401#4,2:1034\n1128#5,6:581\n1128#5,6:627\n1128#5,6:920\n1128#5,6:926\n1128#5,6:1039\n122#6:591\n122#6:592\n122#6:593\n122#6:626\n122#6:633\n122#6:652\n122#6:653\n122#6:686\n122#6:687\n122#6:688\n122#6:729\n122#6:797\n122#6:798\n122#6:836\n122#6:837\n122#6:842\n122#6:843\n122#6:880\n122#6:913\n122#6:914\n122#6:915\n122#6:961\n122#6:1027\n122#6:1028\n122#6:1029\n122#6:1038\n122#6:1046\n99#7:594\n97#7,8:595\n106#7:638\n99#7:654\n96#7,9:655\n106#7:728\n99#7:799\n95#7,10:800\n106#7:835\n2068#8:625\n2069#8:634\n1749#8:932\n1782#8,3:933\n1785#8:937\n1749#8:938\n1782#8,4:939\n1749#8:943\n1782#8,4:944\n168#9,13:639\n168#9,13:948\n87#10:689\n84#10,9:690\n94#10:724\n87#10:765\n84#10,9:766\n94#10:841\n87#10:844\n84#10,9:845\n94#10:879\n87#10:881\n84#10,9:882\n94#10:919\n87#10:962\n83#10,10:963\n87#10:995\n84#10,9:996\n94#10:1033\n94#10:1037\n1#11:936\n85#12:1045\n85#12:1054\n57#13:1047\n61#13:1050\n60#14:1048\n70#14:1051\n80#14:1053\n22#15:1049\n30#16:1052\n*S KotlinDebug\n*F\n+ 1 DesktopReplayUi.kt\ncom/music/bitchord/desktop/DesktopReplayUiKt\n*L\n86#1:549\n86#1:550,9\n86#1:590\n281#1:730\n281#1:731,8\n281#1:764\n86#1:559,6\n86#1:574,6\n86#1:589\n163#1:603,6\n163#1:618,6\n163#1:637\n222#1:664,6\n222#1:679,6\n236#1:699,6\n236#1:714,6\n236#1:723\n222#1:727\n281#1:739,6\n281#1:754,6\n281#1:763\n299#1:775,6\n299#1:790,6\n307#1:810,6\n307#1:825,6\n307#1:834\n299#1:840\n325#1:854,6\n325#1:869,6\n325#1:878\n359#1:891,6\n359#1:906,6\n359#1:918\n92#1:973,6\n92#1:988,6\n93#1:1005,6\n93#1:1020,6\n93#1:1032\n92#1:1036\n86#1:565,9\n86#1:580\n86#1:587,2\n163#1:609,9\n163#1:624\n163#1:635,2\n222#1:670,9\n222#1:685\n236#1:705,9\n236#1:720,3\n222#1:725,2\n281#1:745,9\n281#1:760,3\n299#1:781,9\n299#1:796\n307#1:816,9\n307#1:831,3\n299#1:838,2\n325#1:860,9\n325#1:875,3\n359#1:897,9\n359#1:912\n359#1:916,2\n92#1:979,9\n92#1:994\n93#1:1011,9\n93#1:1026\n93#1:1030,2\n92#1:1034,2\n87#1:581,6\n185#1:627,6\n394#1:920,6\n405#1:926,6\n119#1:1039,6\n165#1:591\n167#1:592\n168#1:593\n183#1:626\n186#1:633\n221#1:652\n226#1:653\n231#1:686\n233#1:687\n235#1:688\n272#1:729\n305#1:797\n307#1:798\n313#1:836\n317#1:837\n327#1:842\n329#1:843\n360#1:880\n367#1:913\n369#1:914\n376#1:915\n91#1:961\n94#1:1027\n106#1:1028\n108#1:1029\n119#1:1038\n210#1:1046\n163#1:594\n163#1:595,8\n163#1:638\n222#1:654\n222#1:655,9\n222#1:728\n307#1:799\n307#1:800,10\n307#1:835\n170#1:625\n170#1:634\n436#1:932\n436#1:933,3\n436#1:937\n449#1:938\n449#1:939,4\n452#1:943\n452#1:944,4\n213#1:639,13\n120#1:948,13\n236#1:689\n236#1:690,9\n236#1:724\n299#1:765\n299#1:766,9\n299#1:841\n325#1:844\n325#1:845,9\n325#1:879\n359#1:881\n359#1:882,9\n359#1:919\n92#1:962\n92#1:963,10\n93#1:995\n93#1:996,9\n93#1:1033\n92#1:1037\n172#1:1045\n394#1:1054\n408#1:1047\n408#1:1050\n408#1:1048\n408#1:1051\n408#1:1053\n408#1:1049\n408#1:1052\n*E\n"
)
public final class DesktopReplayUiKt {
   private static final int CHART_LENGTH = 5;
   private static final int ROW_ART_PX = 120;
   private static final int MESH_SOURCE_PX = 120;
   private static final float GUTTER = DesktopAppKt.getDesktopPageGutter();

   @FunctionKeyMeta(key = 1611021783, startOffset = 3229, endOffset = 6712)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopReplayPage(
      @NotNull DesktopReplaySummary summary,
      @NotNull DesktopReplayPeriod period,
      @NotNull String holder,
      @NotNull Function1<? super DesktopReplayPeriod, Unit> onPeriodChange,
      @NotNull Function1<? super Song, Unit> onPlaySong,
      @NotNull Function1<? super String, Unit> onOpenArtist,
      @NotNull PaddingValues contentPadding,
      @NotNull LazyListState listState,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(summary, "summary");
      Intrinsics.checkNotNullParameter(period, "period");
      Intrinsics.checkNotNullParameter(holder, "holder");
      Intrinsics.checkNotNullParameter(onPeriodChange, "onPeriodChange");
      Intrinsics.checkNotNullParameter(onPlaySong, "onPlaySong");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      Intrinsics.checkNotNullParameter(listState, "listState");
      $composer = $composer.startRestartGroup(1611021783);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopReplayPage)N(summary,period,holder,onPeriodChange,onPlaySong,onOpenArtist,contentPadding,listState)85@3625L3085:DesktopReplayUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(summary) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(period.ordinal()) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(holder) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onPeriodChange) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onPlaySong) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onOpenArtist) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(listState) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1611021783, $dirty, -1, "com.music.bitchord.desktop.DesktopReplayPage (DesktopReplayUi.kt:83)");
         }

         Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var34/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopReplayPage_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Box-DesktopReplayUiKt$DesktopReplayPage$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 13661317, "C86@3750L2954,86@3663L3041:DesktopReplayUi.kt#crriy5");
         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         LazyListState var10001 = listState;
         PaddingValues var10002 = contentPadding;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, -1662124601, "CC(remember):DesktopReplayUi.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$iv = $composer.changedInstance(summary)
            | ($dirty & 112) == 32
            | ($dirty & 7168) == 2048
            | ($dirty & 896) == 256
            | ($dirty & 57344) == 16384
            | ($dirty & 458752) == 131072;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var43/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var44 = null;
            boolean var45 = false;
            Object var46 = null;
            Object var47 = null;
            Object var48 = null;
            boolean var49 = false;
            PaddingValues var50 = contentPadding;
            LazyListState var51 = listState;
            Modifier var52 = var10000;
            int var53/* $VF was: $i$a$-cache-DesktopReplayUiKt$DesktopReplayPage$1$1 */ = 0;
            Function1 var54 = DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0;
            var10000 = var52;
            var10001 = var51;
            var10002 = var50;
            var10003 = var49;
            var10004 = var48;
            var10005 = var47;
            var10006 = var46;
            var10007 = var45;
            var10008 = var44;
            Object value$iv = var54;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var56 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerx);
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
            var56,
            $composerx,
            6 | 112 & $dirty >> 18 | 896 & $dirty >> 12,
            504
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

      ScopeUpdateScope var58 = $composer.endRestartGroup();
      if (var58 != null) {
         var58.updateScope(DesktopReplayUiKt::DesktopReplayPage$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 15865150, startOffset = 6734, endOffset = 7888)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PeriodPicker(DesktopReplayPeriod selected, Function1<? super DesktopReplayPeriod, Unit> onSelect, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(15865150);
      ComposerKt.sourceInformation($composer, "C(PeriodPicker)N(selected,onSelect)162@6829L1057:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(selected.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onSelect) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(15865150, $dirty, -1, "com.music.bitchord.desktop.PeriodPicker (DesktopReplayUi.kt:161)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         Modifier var63 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $i$f$getDp = 2;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var66 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var66, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         RowScope $this$PeriodPicker_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopReplayUiKt$PeriodPicker$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 222065362, "C:DesktopReplayUi.kt#crriy5");
         $composerx.startReplaceGroup(-1793951051);
         ComposerKt.sourceInformation($composerx, "*171@7179L184,178@7449L10,184@7769L20,176@7376L494");
         Iterable $this$forEach$iv = DesktopReplayPeriod.getEntries();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            DesktopReplayPeriod period = (DesktopReplayPeriod)element$iv;
            int var38/* $VF was: $i$a$-forEach-DesktopReplayUiKt$PeriodPicker$1$1 */ = 0;
            boolean active = period == selected;
            State background$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
               active
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
               AnimationSpecKt.tween$default(160, 0, null, 6, null),
               "periodChip",
               null,
               $composerx,
               432,
               8
            );
            String var41 = period.getChip();
            TextStyle var42 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
            FontWeight var43 = FontWeight.Companion.getW700();
            long var44 = active
               ? Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */()
               : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.75F, 0.0F, 0.0F, 0.0F, 14, null
               );
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 10;
            int $i$f$getDpxx = 0;
            var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               PeriodPicker$lambda$0$0$0(background$delegate),
               null,
               2,
               null
            );
            boolean var10001 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, -1358861215, "CC(remember):DesktopReplayUi.kt#9igjgp");
            Composer var71 = $composerx;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changed(period.ordinal());
            int $i$f$cache = 0;
            Object it$iv = var71.rememberedValue();
            int var51/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Object var52 = null;
               Object var53 = null;
               Object var54 = null;
               boolean var55 = false;
               Modifier var56 = var10000;
               int var57/* $VF was: $i$a$-cache-DesktopReplayUiKt$PeriodPicker$1$1$1 */ = 0;
               Function0 var58 = DesktopReplayUiKt::PeriodPicker$lambda$0$0$1$0;
               var10000 = var56;
               var10001 = var55;
               var10002 = var54;
               var10003 = var53;
               var10004 = var52;
               Object value$iv = var58;
               var71.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var68 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var68, 15, null
            );
            $this$dp$ivx = 14;
            $i$f$getDpxx = 0;
            float var79 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            $this$dp$ivx = 8;
            $i$f$getDpxx = 0;
            Modifier var60 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var10000, var79, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var41, var60, var44, null, 0L, null, var43, null, 0L, null, null, 0L, 0, false, 0, 0, null, var42, $composerx, 1572864, 0, 131000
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

      ScopeUpdateScope var78 = $composer.endRestartGroup();
      if (var78 != null) {
         var78.updateScope(DesktopReplayUiKt::PeriodPicker$lambda$1);
      }
   }

   private static final void chart(
      LazyListScope $this$chart, String key, String title, List<DesktopReplayRow> rows, Function1<? super Integer, Unit> onClick, boolean circular
   ) {
      if (!rows.isEmpty()) {
         LazyListScope.item$default(
            $this$chart, key + "-title", null, ComposableLambdaKt.composableLambdaInstance(-1465796798, true, DesktopReplayUiKt::chart$lambda$0), 2, null
         );
         LazyListScope $this$items_u24default$iv = $this$chart;
         List items$iv = rows;
         Function1 key$iv = DesktopReplayUiKt::chart$lambda$1;
         Function1 contentType$iv = DesktopReplayUiKt$chart$$inlined$items$default$1.INSTANCE;
         int $i$f$items = 0;
         $this$items_u24default$iv.items(
            items$iv.size(),
            key$iv != null ? new DesktopReplayUiKt$chart$$inlined$items$default$2(key$iv, items$iv) : null,
            new DesktopReplayUiKt$chart$$inlined$items$default$3(contentType$iv, items$iv),
            ComposableLambdaKt.composableLambdaInstance(802480018, true, new DesktopReplayUiKt$chart$$inlined$items$default$4(items$iv, circular, onClick))
         );
         LazyListScope.item$default($this$chart, key + "-gap", null, ComposableSingletons$DesktopReplayUiKt.INSTANCE.getLambda$729263083$desktopApp(), 2, null);
      }
   }

   @FunctionKeyMeta(key = -1045129419, startOffset = 8753, endOffset = 10282)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ChartRow(DesktopReplayRow row, boolean circular, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1045129419);
      ComposerKt.sourceInformation($composer, "C(ChartRow)N(row,circular,onClick)221@8907L1373:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(row) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(circular) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1045129419, $dirty, -1, "com.music.bitchord.desktop.ChartRow (DesktopReplayUi.kt:219)");
         }

         RoundedCornerShape var10000;
         if (circular) {
            var10000 = RoundedCornerShapeKt.getCircleShape();
         } else {
            int $this$dp$iv = 6;
            int $i$f$getDp = 0;
            var10000 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            );
         }

         RoundedCornerShape shape = var10000;
         Modifier var90 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, null, null, null, onClick, 15, null
         );
         int $this$dp$iv = 7;
         int $i$f$getDp = 0;
         Modifier var76 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var90, GUTTER, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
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
         RowScope $this$ChartRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopReplayUiKt$ChartRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -310333453, "C228@9131L19,234@9367L29,235@9405L641:DesktopReplayUi.kt#crriy5");
         RankBadge(row.getRank(), $composerx, 0);
         if (row.getArtworkUrl() != null) {
            $composerx.startReplaceGroup(-310310080);
            ComposerKt.sourceInformation($composerx, "230@9201L81");
            String var91 = row.getArtworkUrl();
            Modifier var10001 = Modifier.Companion;
            int $this$dp$ivx = 48;
            int $i$f$getDpx = 0;
            DesktopArtworkKt.DesktopArtwork(
               var91,
               ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), shape),
               null,
               null,
               120,
               $composerx,
               24576,
               12
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-310201363);
            ComposerKt.sourceInformation($composerx, "232@9312L36");
            String var92 = row.getTitle();
            int $this$dp$ivx = 48;
            int $i$f$getDpx = 0;
            InitialTile_rAjV9yQ/* $VF was: InitialTile-rAjV9yQ */(
               var92, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), shape, $composerx, 48
            );
            $composerx.endReplaceGroup();
         }

         Modifier var93 = Modifier.Companion;
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var93, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var81 = RowScope.weight$default($this$ChartRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier modifier$iv$ivx = var81;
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
         ColumnScope $this$ChartRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopReplayUiKt$ChartRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -2110478553, "C238@9518L10,236@9447L269,246@9863L10,244@9729L307:DesktopReplayUi.kt#crriy5");
         String var63 = row.getTitle();
         TextStyle var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge();
         FontWeight var65 = FontWeight.Companion.getW600();
         long var66 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var68 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var63, null, var66, null, 0L, null, var65, null, 0L, null, null, 0L, var68, false, 1, 0, null, var64, $composerxx, 1573248, 24960, 110522
         );
         String[] var88 = new String[]{row.getSubtitle(), formatListening(row.getMs())};
         var63 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var88), " · ", null, null, 0, null, null, 62, null);
         var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var69 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         int var71 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var63, null, var69, null, 0L, null, null, null, 0L, null, null, 0L, var71, false, 1, 0, null, var64, $composerxx, 384, 24960, 110586
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (row.getPlays() > 0) {
            $composerx.startReplaceGroup(-309414087);
            ComposerKt.sourceInformation($composerx, "255@10170L10,253@10088L176");
            String var82 = String.valueOf(row.getPlays());
            TextStyle var86 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
            long var72 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var82, null, var72, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var86, $composerx, 384, 0, 131066
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-309235031);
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

      ScopeUpdateScope var94 = $composer.endRestartGroup();
      if (var94 != null) {
         var94.updateScope(DesktopReplayUiKt::ChartRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1385611608, startOffset = 10424, endOffset = 10766)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void RankBadge(int rank, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1385611608);
      ComposerKt.sourceInformation($composer, "C(RankBadge)N(rank)266@10455L309:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(rank) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1385611608, $dirty, -1, "com.music.bitchord.desktop.RankBadge (DesktopReplayUi.kt:265)");
         }

         String var4 = String.valueOf(rank);
         TextStyle var10000;
         if (rank == 1) {
            $composer.startReplaceGroup(-132889742);
            ComposerKt.sourceInformation($composer, "268@10531L10");
            TextStyle var6 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge();
            $composer.endReplaceGroup();
            var10000 = var6;
         } else {
            $composer.startReplaceGroup(-132888429);
            ComposerKt.sourceInformation($composer, "268@10572L10");
            TextStyle var13 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
            $composer.endReplaceGroup();
            var10000 = var13;
         }

         TextStyle var5 = var10000;
         FontWeight var14 = FontWeight.Companion.getW800();
         long var7 = rank == 1
            ? DesktopAccentKt.getDesktopAccent()
            : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null
            );
         Modifier var15 = Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var9 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var15, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var4, var9, var7, null, 0L, null, var14, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 1572912, 0, 131000
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var16 = $composer.endRestartGroup();
      if (var16 != null) {
         var16.updateScope(DesktopReplayUiKt::RankBadge$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 632002992, startOffset = 10874, endOffset = 11441)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void InitialTile_rAjV9yQ/* $VF was: InitialTile-rAjV9yQ */(String text, float size, Shape shape, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(632002992);
      ComposerKt.sourceInformation($composer, "C(InitialTile)N(text,size:c#ui.unit.Dp,shape)280@11042L397:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(size) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(shape) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(632002992, $dirty, -1, "com.music.bitchord.desktop.InitialTile (DesktopReplayUi.kt:277)");
         }

         float hue = (text.hashCode() % 360.0F + 360.0F) % 360.0F;
         long color = Companion.hsl_JlNiLsg$default/* $VF was: hsl-JlNiLsg$default */(Color.Companion, hue, 0.55F, 0.45F, 0.0F, null, 24, null);
         Modifier var10000 = ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size), shape);
         androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
         Color[] modifier$iv = new Color[]{
            Color.box_impl/* $VF was: box-impl */(color),
            Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.55F, 0.0F, 0.0F, 0.0F, 14, null))
         };
         Modifier var43 = BackgroundKt.background$default(
            var10000,
            androidx.compose.ui.graphics.Brush.Companion.linearGradient_mHitzGk$default/* $VF was: linearGradient-mHitzGk$default */(
               var10001, CollectionsKt.listOf(modifier$iv), 0L, 0L, 0, 14, null
            ),
            null,
            0.0F,
            6,
            null
         );
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var43;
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
         BoxScope $this$InitialTile_rAjV9yQ_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-DesktopReplayUiKt$InitialTile$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 213302665, "C287@11326L10,285@11237L196:DesktopReplayUi.kt#crriy5");
         String var37 = StringsKt.take(text, 1);
         Locale var45 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         String var46 = var37.toUpperCase(var45);
         Intrinsics.checkNotNullExpressionValue(var46, "toUpperCase(...)");
         String var38 = var46;
         TextStyle var44 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         FontWeight var39 = FontWeight.Companion.getW800();
         long var40 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var38, null, var40, null, 0L, null, var39, null, 0L, null, null, 0L, 0, false, 0, 0, null, var44, $composerx, 1573248, 0, 131002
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

      ScopeUpdateScope var47 = $composer.endRestartGroup();
      if (var47 != null) {
         var47.updateScope(DesktopReplayUiKt::InitialTile_rAjV9yQ$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1202103126, startOffset = 11544, endOffset = 12616)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void Habits(DesktopReplaySummary summary, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1202103126);
      ComposerKt.sourceInformation($composer, "C(Habits)N(summary)298@11592L1022:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(summary) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1202103126, $dirty, -1, "com.music.bitchord.desktop.Habits (DesktopReplayUi.kt:297)");
         }

         Modifier modifier$iv = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, GUTTER, 0.0F, 2, null);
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
         ColumnScope $this$Habits_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopReplayUiKt$Habits$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1353310153, "C301@11756L10,299@11648L287,306@11944L329:DesktopReplayUi.kt#crriy5");
         String modifier$ivx = DesktopStrings.INSTANCE.get("d_listening_shape", "Listening shape");
         TextStyle horizontalArrangement$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getHeadlineSmall();
         FontWeight it = FontWeight.Companion.getW800();
         long var35 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier $i$f$getDpx = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            modifier$ivx,
            $i$f$getDpx,
            var35,
            null,
            0L,
            null,
            it,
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
            horizontalArrangement$iv,
            $composerx,
            1573296,
            0,
            131000
         );
         int $this$dp$ivx = 10;
         int $i$f$getDpxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var67 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer var40 = $composerx;
         int $changed$ivxx = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var40, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxx = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var67, verticalAlignment$iv, var40, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
         Modifier var75 = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var40;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var75);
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
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var57/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$Habits_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Row-DesktopReplayUiKt$Habits$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1500391013, "C307@12015L72,308@12100L76,309@12189L74:DesktopReplayUi.kt#crriy5");
         StatTile(
            "SONGS",
            String.valueOf(summary.getDistinctSongs()),
            RowScope.weight$default($this$Habits_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            $composerxx,
            6,
            0
         );
         StatTile(
            "ARTISTS",
            String.valueOf(summary.getDistinctArtists()),
            RowScope.weight$default($this$Habits_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            $composerxx,
            6,
            0
         );
         StatTile(
            "ALBUMS",
            String.valueOf(summary.getDistinctAlbums()),
            RowScope.weight$default($this$Habits_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            $composerxx,
            6,
            0
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var40);
         Integer var64 = summary.getPeakHour();
         if (var64 == null) {
            $composerx.startReplaceGroup(-1352689411);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1352689410);
            ComposerKt.sourceInformation($composerx, "*312@12318L30,313@12361L49");
            int itx = var64.intValue();
            int var79/* $VF was: $i$a$-let-DesktopReplayUiKt$Habits$1$2 */ = 0;
            var10000 = Modifier.Companion;
            $changed$ivxx = 10;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivxx)), $composerx, 6
            );
            Note("You listen most around " + formatHour(itx) + ".", null, $composerx, 0, 2);
            $composerx.endReplaceGroup();
         }

         modifier$ivx = summary.getBusiestDay();
         if (modifier$ivx == null) {
            $composerx.startReplaceGroup(-1352540394);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1352540393);
            ComposerKt.sourceInformation($composerx, "*316@12467L29,317@12509L89");
            String itx = modifier$ivx;
            int var80/* $VF was: $i$a$-let-DesktopReplayUiKt$Habits$1$3 */ = 0;
            var10000 = Modifier.Companion;
            $changed$ivxx = 6;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivxx)), $composerx, 6
            );
            Note("Your biggest day was " + formatDay(itx) + " — " + formatListening(summary.getBusiestDayMs()) + ".", null, $composerx, 0, 2);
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

      ScopeUpdateScope var85 = $composer.endRestartGroup();
      if (var85 != null) {
         var85.updateScope(DesktopReplayUiKt::Habits$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -96005369, startOffset = 12638, endOffset = 13326)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void StatTile(String label, String value, Modifier modifier, Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(-96005369);
      ComposerKt.sourceInformation($composer, "C(StatTile)N(label,value,modifier)324@12718L606:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(value) ? 32 : 16;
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
            ComposerKt.traceEventStart(-96005369, $dirty, -1, "com.music.bitchord.desktop.StatTile (DesktopReplayUi.kt:323)");
         }

         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         Modifier var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               modifier,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.09F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Modifier var45 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         int var30/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$StatTile_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-DesktopReplayUiKt$StatTile$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 806766817, "C333@13020L10,331@12961L170,339@13199L10,337@13140L178:DesktopReplayUi.kt#crriy5");
         TextStyle var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getHeadlineMedium();
         FontWeight var36 = FontWeight.Companion.getW800();
         long var37 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            value, null, var37, null, 0L, null, var36, null, 0L, null, null, 0L, 0, false, 0, 0, null, var35, $composerx, 1573248 | 14 & $dirty >> 3, 0, 131002
         );
         var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall();
         long var39 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         long var41 = TextUnitKt.getSp(1);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var39, null, 0L, null, null, null, var41, null, null, 0L, 0, false, 0, 0, null, var35, $composerx, 100663680 | 14 & $dirty, 0, 130810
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

      ScopeUpdateScope var49 = $composer.endRestartGroup();
      if (var49 != null) {
         var49.updateScope(DesktopReplayUiKt::StatTile$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1690796578, startOffset = 13348, endOffset = 13565)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void Note(String text, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(1690796578);
      ComposerKt.sourceInformation($composer, "C(Note)N(text,modifier)350@13458L10,348@13408L155:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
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
            ComposerKt.traceEventStart(1690796578, $dirty, -1, "com.music.bitchord.desktop.Note (DesktopReplayUi.kt:347)");
         }

         TextStyle var6 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         long var7 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            text,
            modifier,
            var7,
            null,
            0L,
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
            var6,
            $composer,
            384 | 14 & $dirty | 112 & $dirty,
            0,
            131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopReplayUiKt::Note$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1097499590, startOffset = 13587, endOffset = 14709)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void EmptyReplay(DesktopReplayPeriod period, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1097499590);
      ComposerKt.sourceInformation($composer, "C(EmptyReplay)N(period)358@13638L1069:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(period.ordinal()) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1097499590, $dirty, -1, "com.music.bitchord.desktop.EmptyReplay (DesktopReplayUi.kt:357)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 48;
         $i$f$getDp = 0;
         Modifier var43 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         Composer $composer$iv = $composer;
         short $changed$iv = 390;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var43;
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
         ColumnScope $this$EmptyReplay_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopReplayUiKt$EmptyReplay$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1864716145, "C362@13801L183,368@13993L30,371@14152L10,369@14032L227,375@14268L29,381@14575L10,376@14306L395:DesktopReplayUi.kt#crriy5"
         );
         ImageVector $this$dp$ivx = BitChordIcons.INSTANCE.getClock();
         long var33 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 44;
         int $i$f$getDpx = 0;
         Modifier var37 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, null, var37, var33, $composerx, 3504, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 16;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         String var47 = DesktopStrings.INSTANCE.get("not_enough_listening", "Not enough listening yet");
         TextStyle var52 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         long var39 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         $this$dp$ivxx = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var47,
            null,
            var39,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */($this$dp$ivxx),
            0L,
            0,
            false,
            0,
            0,
            null,
            var52,
            $composerx,
            384,
            0,
            130042
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 8;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
         );
         String var49 = DesktopReplayUiKt.WhenMappings.$EnumSwitchMapping$0[period.ordinal()] == 1
            ? "Nothing this month. Play some music and it will fill up."
            : "Play some music and your Replay will build itself.";
         TextStyle var54 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         var39 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null
         );
         $this$dp$ivxx = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var49,
            null,
            var39,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */($this$dp$ivxx),
            0L,
            0,
            false,
            0,
            0,
            null,
            var54,
            $composerx,
            384,
            0,
            130042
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

      ScopeUpdateScope var59 = $composer.endRestartGroup();
      if (var59 != null) {
         var59.updateScope(DesktopReplayUiKt::EmptyReplay$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1516669738, startOffset = 14884, endOffset = 15574)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopMesh(@Nullable final String url, @Nullable Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1516669738);
      ComposerKt.sourceInformation($composer, "C(DesktopMesh)N(url)393@14992L213,393@14932L273,404@15378L194,404@15347L225:DesktopReplayUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(url) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1516669738, $dirty, -1, "com.music.bitchord.desktop.DesktopMesh (DesktopReplayUi.kt:392)");
         }

         ScopeUpdateScope var10000 = null;
         Function1 var10001 = url;
         ComposerKt.sourceInformationMarkerStart($composer, -1525701205, "CC(remember):DesktopReplayUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var15 = url;
            Object var14 = null;
            int var11/* $VF was: $i$a$-cache-DesktopReplayUiKt$DesktopMesh$mesh$2 */ = 0;
            Function2 var16 = (Function2)(new Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  ProduceStateScope var3x;
                  Object var10000x;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var3x = $this$produceState;
                        var10000x = Dispatchers.getIO();
                        Function2 var10001x = (Function2)(new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(null) {
                           int label;

                           @Override
                           public final Object invokeSuspend(Object $result) {
                              Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              Object var10000;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    DesktopArtworkCache var8 = DesktopArtworkCache.INSTANCE;
                                    String var10001 = ModelsKt.artworkAt(url, 120);
                                    if (var10001 == null) {
                                       var10001 = url;
                                    }

                                    Continuation var10002 = this;
                                    this.label = 1;
                                    var10000 = var8.load(var10001, var10002);
                                    if (var10000 == var7) {
                                       return var7;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    var10000 = $result;
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ImageBitmap var2 = (ImageBitmap)var10000;
                              ImageBitmap var9;
                              if (var2 != null) {
                                 ImageBitmap var3 = var2;
                                 String var4 = url;
                                 ImageBitmap it = var3;
                                 int var6/* $VF was: $i$a$-let-DesktopReplayUiKt$DesktopMesh$mesh$2$1$1$1 */ = 0;
                                 var9 = DesktopArtworkMesh.INSTANCE.of(it, var4 != null ? var4.hashCode() : 0);
                              } else {
                                 var9 = null;
                              }

                              return var9;
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              return new <anonymous constructor>($completion);
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        });
                        Continuation var10002x = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                        this.L$1 = var3x;
                        this.label = 1;
                        var10000x = (CoroutineContext)BuildersKt.withContext(var10000x, var10001x, var10002x);
                        if (var10000x == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        var3x = (ProduceStateScope)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var10000x = (CoroutineContext)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3x.setValue(var10000x);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<ImageBitmap> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var10000 = (ScopeUpdateScope)var14;
            var10001 = var15;
            Object value$iv = var16;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 texture = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State mesh$delegate = SnapshotStateKt.produceState(var10000, var10001, texture, $composer, 6 | 112 & $dirty << 3);
         ImageBitmap texturex = DesktopMesh$lambda$1(mesh$delegate);
         if (texturex == null) {
            $composer.startReplaceGroup(-51841068);
            ComposerKt.sourceInformation($composer, "401@15264L57");
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), DesktopAppKt.getDesktopBackground(), null, 2, null
               ),
               $composer,
               6
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopReplayUiKt::DesktopMesh$lambda$2);
            }

            return;
         }

         $composer.startReplaceGroup(-51756500);
         $composer.endReplaceGroup();
         Modifier var27 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, -1525688872, "CC(remember):DesktopReplayUi.kt#9igjgp");
         Composer var20 = $composer;
         boolean invalid$ivx = $composer.changedInstance(texturex);
         it$iv = 0;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var20.rememberedValue();
         int var24/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10001 = var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            Modifier var26 = var27;
            int var25/* $VF was: $i$a$-cache-DesktopReplayUiKt$DesktopMesh$2 */ = 0;
            var10001 = DesktopReplayUiKt::DesktopMesh$lambda$3$0;
            var27 = var26;
            Object value$iv = var10001;
            var20.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var19 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CanvasKt.Canvas(var27, var19, $composer, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var29 = $composer.endRestartGroup();
      if (var29 != null) {
         var29.updateScope(DesktopReplayUiKt::DesktopMesh$lambda$4);
      }
   }

   @NotNull
   public static final List<DesktopReplayRow> songRows(@NotNull DesktopReplaySummary $this$songRows, int limit) {
      Intrinsics.checkNotNullParameter($this$songRows, "<this>");
      Iterable $this$mapIndexed$iv = CollectionsKt.take($this$songRows.getSongs(), limit);
      int $i$f$mapIndexed = 0;
      Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
      int $i$f$mapIndexedTo = 0;
      int index$iv$iv = 0;

      for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
         int var10 = index$iv$iv++;
         if (var10 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         DesktopReplayEntry entry = (DesktopReplayEntry)item$iv$iv;
         int index = var10;
         Collection var20 = destination$iv$iv;
         int var13/* $VF was: $i$a$-mapIndexed-DesktopReplayUiKt$songRows$1 */ = 0;
         String var10000 = entry.getSong().getVideoId();
         int var29 = index + 1;
         String var10002 = entry.getSong().getTitle();
         CharSequence var14 = entry.getSong().getArtist();
         CharSequence var10003;
         if (StringsKt.isBlank(var14)) {
            String var15 = var10002;
            int var16 = var29;
            String var17 = var10000;
            int var18/* $VF was: $i$a$-ifBlank-DesktopReplayUiKt$songRows$1$1 */ = 0;
            Object var19 = null;
            var10000 = var17;
            var29 = var16;
            var10002 = var15;
            var10003 = (String)var19;
         } else {
            var10003 = var14;
         }

         var10003 = var10003;
         String var10004 = entry.getSong().getThumbnailUrl();
         int var21 = entry.getPlays();
         long var22 = entry.getListenedMs();
         String var24 = var10004;
         String var25 = var10003;
         String var26 = var10002;
         int var27 = var29;
         String var28 = var10000;
         var20.add(new DesktopReplayRow(var28, var27, var26, var25, var24, var22, var21));
      }

      return (List<DesktopReplayRow>)destination$iv$iv;
   }

   @NotNull
   public static final List<DesktopReplayRow> artistRows(@NotNull DesktopReplaySummary $this$artistRows, int limit) {
      Intrinsics.checkNotNullParameter($this$artistRows, "<this>");
      Iterable $this$mapIndexed$iv = CollectionsKt.take($this$artistRows.getArtists(), limit);
      int $i$f$mapIndexed = 0;
      Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
      int $i$f$mapIndexedTo = 0;
      int index$iv$iv = 0;

      for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
         int var10 = index$iv$iv++;
         if (var10 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         DesktopRankedEntry entry = (DesktopRankedEntry)item$iv$iv;
         int index = var10;
         Collection var14 = destination$iv$iv;
         int var13/* $VF was: $i$a$-mapIndexed-DesktopReplayUiKt$artistRows$1 */ = 0;
         var14.add(toRow(entry, index));
      }

      return (List<DesktopReplayRow>)destination$iv$iv;
   }

   @NotNull
   public static final List<DesktopReplayRow> albumRows(@NotNull DesktopReplaySummary $this$albumRows, int limit) {
      Intrinsics.checkNotNullParameter($this$albumRows, "<this>");
      Iterable $this$mapIndexed$iv = CollectionsKt.take($this$albumRows.getAlbums(), limit);
      int $i$f$mapIndexed = 0;
      Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
      int $i$f$mapIndexedTo = 0;
      int index$iv$iv = 0;

      for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
         int var10 = index$iv$iv++;
         if (var10 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         DesktopRankedEntry entry = (DesktopRankedEntry)item$iv$iv;
         int index = var10;
         Collection var14 = destination$iv$iv;
         int var13/* $VF was: $i$a$-mapIndexed-DesktopReplayUiKt$albumRows$1 */ = 0;
         var14.add(toRow(entry, index));
      }

      return (List<DesktopReplayRow>)destination$iv$iv;
   }

   private static final DesktopReplayRow toRow(DesktopRankedEntry $this$toRow, int index) {
      return new DesktopReplayRow(
         $this$toRow.getTitle(),
         index + 1,
         $this$toRow.getTitle(),
         $this$toRow.getSubtitle(),
         $this$toRow.getArtworkUrl(),
         $this$toRow.getMs(),
         $this$toRow.getPlays()
      );
   }

   @NotNull
   public static final List<DesktopReplayHeroCard> heroCards(@NotNull DesktopReplaySummary $this$heroCards) {
      Intrinsics.checkNotNullParameter($this$heroCards, "<this>");
      List var1 = CollectionsKt.createListBuilder();
      List $this$heroCards_u24lambda_u240 = var1;
      int var3/* $VF was: $i$a$-buildList-DesktopReplayUiKt$heroCards$1 */ = 0;
      List var10000 = $this$heroCards_u24lambda_u240;
      String var10001 = DesktopStrings.INSTANCE.get("minutes_listened", "Minutes listened");
      String var10002 = grouped($this$heroCards.getMinutes());
      String var10003 = plays($this$heroCards.getTotalPlays());
      CharSequence var4 = $this$heroCards.getLabel();
      CharSequence var10004;
      if (StringsKt.isBlank(var4)) {
         String var5 = var10003;
         String var6 = var10002;
         String var7 = var10001;
         List var8 = $this$heroCards_u24lambda_u240;
         int var9/* $VF was: $i$a$-ifBlank-DesktopReplayUiKt$heroCards$1$1 */ = 0;
         String var10 = $this$heroCards.getPeriod().getChip();
         var10000 = var8;
         var10001 = var7;
         var10002 = var6;
         var10003 = var5;
         var10004 = var10;
      } else {
         var10004 = var4;
      }

      label31: {
         var10003 = var10003 + " · " + var10004;
         DesktopReplayEntry var27 = CollectionsKt.firstOrNull($this$heroCards.getSongs());
         if (var27 != null) {
            Song var28 = var27.getSong();
            if (var28 != null) {
               var10004 = var28.getThumbnailUrl();
               break label31;
            }
         }

         var10004 = null;
      }

      String var14 = var10004;
      String var15 = var10003;
      String var16 = var10002;
      String var17 = var10001;
      var10000.add(new DesktopReplayHeroCard(var17, var16, var15, var14));
      DesktopRankedEntry var22 = CollectionsKt.firstOrNull($this$heroCards.getArtists());
      if (var22 != null) {
         DesktopRankedEntry it = var22;
         int var12/* $VF was: $i$a$-let-DesktopReplayUiKt$heroCards$1$2 */ = 0;
         $this$heroCards_u24lambda_u240.add(
            new DesktopReplayHeroCard(
               DesktopStrings.INSTANCE.get("top_artist", "Top artist"),
               it.getTitle(),
               formatListening(it.getMs()) + " · " + plays(it.getPlays()),
               it.getArtworkUrl()
            )
         );
      }

      DesktopReplayEntry var23 = CollectionsKt.firstOrNull($this$heroCards.getSongs());
      if (var23 != null) {
         DesktopReplayEntry it = var23;
         int var20/* $VF was: $i$a$-let-DesktopReplayUiKt$heroCards$1$3 */ = 0;
         $this$heroCards_u24lambda_u240.add(
            new DesktopReplayHeroCard(
               DesktopStrings.INSTANCE.get("top_song", "Top song"),
               it.getSong().getTitle(),
               it.getSong().getArtist() + " · " + plays(it.getPlays()),
               it.getSong().getThumbnailUrl()
            )
         );
      }

      DesktopRankedEntry var24 = CollectionsKt.firstOrNull($this$heroCards.getAlbums());
      if (var24 != null) {
         DesktopRankedEntry it = var24;
         int var21/* $VF was: $i$a$-let-DesktopReplayUiKt$heroCards$1$4 */ = 0;
         var10003 = DesktopStrings.INSTANCE.get("top_album", "Top album");
         String[] var13 = new String[]{it.getSubtitle(), formatListening(it.getMs())};
         $this$heroCards_u24lambda_u240.add(
            new DesktopReplayHeroCard(
               var10003,
               it.getTitle(),
               CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var13), " · ", null, null, 0, null, null, 62, null),
               it.getArtworkUrl()
            )
         );
      }

      return CollectionsKt.build(var1);
   }

   @Nullable
   public static final String memberSince(@NotNull DesktopReplaySummary $this$memberSince) {
      Intrinsics.checkNotNullParameter($this$memberSince, "<this>");
      String var1 = $this$memberSince.getSince();
      if (var1 != null) {
         String it = var1;
         int var4/* $VF was: $i$a$-let-DesktopReplayUiKt$memberSince$1 */ = 0;

         Object $this$memberSince_u24lambda_u240_u240;
         try {
            int var7/* $VF was: $i$a$-runCatching-DesktopReplayUiKt$memberSince$1$1 */ = 0;
            $this$memberSince_u24lambda_u240_u240 = (Object[])Result.constructor_impl/* $VF was: constructor-impl */(YearMonth.parse(it));
         } catch (Throwable var8) {
            $this$memberSince_u24lambda_u240_u240 = (Object[])Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
         }

         Object var5 = $this$memberSince_u24lambda_u240_u240;
         YearMonth var2 = (YearMonth)(Result.isFailure_impl/* $VF was: isFailure-impl */(var5) ? null : var5);
         if (var2 != null) {
            YearMonth itx = var2;
            var4/* $VF was: $i$a$-let-DesktopReplayUiKt$memberSince$1 */ = 0;
            String var11 = "%02d/%02d";
            $this$memberSince_u24lambda_u240_u240 = new Object[]{itx.getMonthValue(), itx.getYear() % 100};
            $this$memberSince_u24lambda_u240_u240 = (Object[])$this$memberSince_u24lambda_u240_u240;
            String var10000 = String.format(var11, Arrays.copyOf($this$memberSince_u24lambda_u240_u240, $this$memberSince_u24lambda_u240_u240.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
            return var10000;
         }
      }

      return null;
   }

   @NotNull
   public static final String grouped(long value) {
      Locale var2 = Locale.US;
      String var3 = "%,d";
      Object[] var4 = new Object[]{value};
      var4 = var4;
      String var10000 = String.format(var2, var3, Arrays.copyOf(var4, var4.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   private static final String plays(int count) {
      return count == 1 ? "1 play" : grouped(count) + " plays";
   }

   @NotNull
   public static final String formatListening(long ms) {
      long minutes = ms / 60000L;
      if (minutes < 60L) {
         return minutes == 1L ? "1 min" : minutes + " mins";
      }

      long hours = minutes / 60;
      long rest = minutes % 60;
      return rest == 0L ? grouped(hours) + " hr" : grouped(hours) + " hr " + rest + " min";
   }

   private static final String formatHour(int hour) {
      int var1 = hour;
      return var1 == 0 ? "midnight" : (var1 == 12 ? "midday" : ((1 <= var1 ? var1 < 12 : false) ? hour + " am" : hour - 12 + " pm"));
   }

   private static final String formatDay(String iso) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: No common supertype for ternary expression
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getExprType(FunctionExprent.java:224)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getInferredExprType(FunctionExprent.java:300)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getInferredExprType(FunctionExprent.java:243)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1002)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:85)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 00: nop
      // 01: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 04: pop
      // 05: bipush 0
      // 06: istore 1
      // 07: aload 0
      // 08: checkcast java/lang/CharSequence
      // 0b: invokestatic java/time/LocalDate.parse (Ljava/lang/CharSequence;)Ljava/time/LocalDate;
      // 0e: ldc_w "d MMMM"
      // 11: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 14: invokestatic java/time/format/DateTimeFormatter.ofPattern (Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;
      // 17: invokevirtual java/time/LocalDate.format (Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;
      // 1a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1d: astore 1
      // 1e: goto 2e
      // 21: astore 2
      // 22: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 25: pop
      // 26: aload 2
      // 27: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 2a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 2d: astore 1
      // 2e: aload 1
      // 2f: astore 1
      // 30: aload 1
      // 31: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 34: ifeq 3b
      // 37: aload 0
      // 38: goto 3c
      // 3b: aload 1
      // 3c: checkcast java/lang/String
      // 3f: areturn
      // try (0 -> 14): 15 java/lang/Throwable
   }

   private static final Object DesktopReplayPage$lambda$0$0$0$2$0$0$0(DesktopReplayHeroCard it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getLabel();
   }

   private static final Unit DesktopReplayPage$lambda$0$0$0$2$0$0(DesktopReplaySummary $summary, String $holder, LazyListScope $this$DesktopScrollableRow) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = heroCards($summary);
      Function1 key$iv = DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$2$0$0$0;
      Function1 contentType$iv = DesktopReplayUiKt$DesktopReplayPage$lambda$0$0$0$2$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopReplayUiKt$DesktopReplayPage$lambda$0$0$0$2$0$0$$inlined$items$default$2(key$iv, items$iv) : null,
         new DesktopReplayUiKt$DesktopReplayPage$lambda$0$0$0$2$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new DesktopReplayUiKt$DesktopReplayPage$lambda$0$0$0$2$0$0$$inlined$items$default$4(items$iv, $holder, $summary)
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -448422222, startOffset = 3780, endOffset = 4892)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReplayPage$lambda$0$0$0$0(
      DesktopReplaySummary $summary, DesktopReplayPeriod $period, Function1 $onPeriodChange, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C90@3922L29,91@3968L910:DesktopReplayUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -448422222, $changed, -1, "com.music.bitchord.desktop.DesktopReplayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopReplayUi.kt:90)"
            );
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composer, 6
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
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
         ColumnScope $this$DesktopReplayPage_u24lambda_u240_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopReplayUiKt$DesktopReplayPage$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 759541532, "C92@3997L863:DesktopReplayUi.kt#crriy5");
         Modifier modifier$ivx = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, GUTTER, 0.0F, 2, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var57/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$DesktopReplayPage_u24lambda_u240_u240_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Column-DesktopReplayUiKt$DesktopReplayPage$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx,
            -1647646844,
            "C93@4069L30,96@4244L10,94@4124L278,102@4550L10,100@4427L240,105@4692L30,106@4747L36,107@4808L30:DesktopReplayUi.kt#crriy5"
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
         );
         String var71 = DesktopStrings.INSTANCE.get("replay", "Replay");
         TextStyle var75 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getDisplayMedium();
         FontWeight var64 = FontWeight.Companion.getW800();
         long var65 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var71, null, var65, null, 0L, null, var64, null, 0L, null, null, 0L, 0, false, 0, 0, null, var75, $composerxx, 1573248, 0, 131002
         );
         CharSequence var76 = $summary.getLabel();
         CharSequence var82;
         if (StringsKt.isBlank(var76)) {
            int var80/* $VF was: $i$a$-ifBlank-DesktopReplayUiKt$DesktopReplayPage$1$1$1$1$1$1$1 */ = 0;
            var82 = $period.getChip();
         } else {
            var82 = var76;
         }

         String var72 = (String)var82;
         TextStyle var77 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         long var67 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var72, null, var67, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var77, $composerxx, 384, 0, 131066
         );
         var10000 = Modifier.Companion;
         $this$dp$ivx = 14;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
         );
         PeriodPicker($period, $onPeriodChange, $composerxx, 0);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 18;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -94915955, startOffset = 4959, endOffset = 4982)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReplayPage$lambda$0$0$0$1(DesktopReplayPeriod $period, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C113@4961L19:DesktopReplayUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -94915955, $changed, -1, "com.music.bitchord.desktop.DesktopReplayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopReplayUi.kt:113)"
            );
         }

         EmptyReplay($period, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 312363625, startOffset = 5058, endOffset = 5750)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReplayPage$lambda$0$0$0$2(
      DesktopReplaySummary $summary, String $holder, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C118@5131L605,118@5076L660:DesktopReplayUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               312363625, $changed, -1, "com.music.bitchord.desktop.DesktopReplayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopReplayUi.kt:118)"
            );
         }

         float var10000 = GUTTER;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         ComposerKt.sourceInformationMarkerStart($composer, -466264154, "CC(remember):DesktopReplayUi.kt#9igjgp");
         Composer var17 = $composer;
         boolean invalid$iv = $composer.changedInstance($summary) | $composer.changed($holder);
         int $i$f$cache = 0;
         Object it$iv = var17.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            float var14 = var10001;
            float var13 = var10000;
            int var11/* $VF was: $i$a$-cache-DesktopReplayUiKt$DesktopReplayPage$1$1$1$3$1 */ = 0;
            Function1 var15 = DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$2$0$0;
            var10000 = var13;
            var10001 = var14;
            Object value$iv = var15;
            var17.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var16 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var10000, var10001, var16, $composer, 54, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopReplayPage$lambda$0$0$0$3(DesktopReplaySummary $summary, Function1 $onPlaySong, int index) {
      DesktopReplayEntry var10000 = CollectionsKt.getOrNull($summary.getSongs(), index);
      if (var10000 != null) {
         DesktopReplayEntry it = var10000;
         int var4/* $VF was: $i$a$-let-DesktopReplayUiKt$DesktopReplayPage$1$1$1$4$1 */ = 0;
         $onPlaySong.invoke(it.getSong());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopReplayPage$lambda$0$0$0$4(DesktopReplaySummary $summary, Function1 $onOpenArtist, int index) {
      DesktopRankedEntry var10000 = CollectionsKt.getOrNull($summary.getArtists(), index);
      if (var10000 != null) {
         DesktopRankedEntry it = var10000;
         int var4/* $VF was: $i$a$-let-DesktopReplayUiKt$DesktopReplayPage$1$1$1$5$1 */ = 0;
         $onOpenArtist.invoke(it.getTitle());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopReplayPage$lambda$0$0$0$5(int it) {
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 760479210, startOffset = 6615, endOffset = 6634)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReplayPage$lambda$0$0$0$6(DesktopReplaySummary $summary, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C154@6617L15:DesktopReplayUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               760479210, $changed, -1, "com.music.bitchord.desktop.DesktopReplayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopReplayUi.kt:154)"
            );
         }

         Habits($summary, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopReplayPage$lambda$0$0$0(
      DesktopReplaySummary $summary,
      DesktopReplayPeriod $period,
      Function1 $onPeriodChange,
      String $holder,
      Function1 $onPlaySong,
      Function1 $onOpenArtist,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         "heading",
         null,
         ComposableLambdaKt.composableLambdaInstance(-448422222, true, DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$0),
         2,
         null
      );
      if ($summary.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "empty",
            null,
            ComposableLambdaKt.composableLambdaInstance(-94915955, true, DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$1),
            2,
            null
         );
         return Unit.INSTANCE;
      } else {
         LazyListScope.item$default(
            $this$LazyColumn,
            "cards",
            null,
            ComposableLambdaKt.composableLambdaInstance(312363625, true, DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$2),
            2,
            null
         );
         chart$default(
            $this$LazyColumn,
            "songs",
            DesktopStrings.INSTANCE.get("top_songs", "Top Songs"),
            songRows($summary, 5),
            DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$3,
            false,
            16,
            null
         );
         String var7 = DesktopStrings.INSTANCE.get("top_artists", "Top Artists");
         List var8 = artistRows($summary, 5);
         chart($this$LazyColumn, "artists", var7, var8, DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$4, true);
         chart$default(
            $this$LazyColumn,
            "albums",
            DesktopStrings.INSTANCE.get("top_albums", "Top Albums"),
            albumRows($summary, 5),
            DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$5,
            false,
            16,
            null
         );
         LazyListScope.item$default(
            $this$LazyColumn,
            "habits",
            null,
            ComposableLambdaKt.composableLambdaInstance(760479210, true, DesktopReplayUiKt::DesktopReplayPage$lambda$0$0$0$6),
            2,
            null
         );
         LazyListScope.item$default($this$LazyColumn, "tail", null, ComposableSingletons$DesktopReplayUiKt.INSTANCE.getLambda$1208594795$desktopApp(), 2, null);
         return Unit.INSTANCE;
      }
   }

   private static final Unit DesktopReplayPage$lambda$1(
      DesktopReplaySummary $summary,
      DesktopReplayPeriod $period,
      String $holder,
      Function1 $onPeriodChange,
      Function1 $onPlaySong,
      Function1 $onOpenArtist,
      PaddingValues $contentPadding,
      LazyListState $listState,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopReplayPage(
         $summary,
         $period,
         $holder,
         $onPeriodChange,
         $onPlaySong,
         $onOpenArtist,
         $contentPadding,
         $listState,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit PeriodPicker$lambda$0$0$1$0(Function1 $onSelect, DesktopReplayPeriod $period) {
      $onSelect.invoke($period);
      return Unit.INSTANCE;
   }

   private static final long PeriodPicker$lambda$0$0$0(State<Color> $background$delegate) {
      State $this$getValue$iv = $background$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final Unit PeriodPicker$lambda$1(DesktopReplayPeriod $selected, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
      PeriodPicker($selected, $onSelect, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1465796798, startOffset = 8272, endOffset = 8556)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit chart$lambda$0(String $title, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C206@8341L10,204@8282L268:DesktopReplayUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1465796798, $changed, -1, "com.music.bitchord.desktop.chart.<anonymous> (DesktopReplayUi.kt:204)");
         }

         TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall();
         FontWeight var5 = FontWeight.Companion.getW800();
         long var6 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         androidx.compose.ui.Modifier.Companion var9 = Modifier.Companion;
         float var10 = GUTTER;
         float var11 = GUTTER;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         float var12 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 10;
         int $i$f$getDpx = 0;
         float var16 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         Modifier var8 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var9, var10, var12, var11, var16);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $title, var8, var6, null, 0L, null, var5, null, 0L, null, null, 0L, 0, false, 0, 0, null, var4, $composer, 1573248, 0, 131000
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object chart$lambda$1(String $key, DesktopReplayRow it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return $key + "-" + it.getKey();
   }

   private static final Unit ChartRow$lambda$1(DesktopReplayRow $row, boolean $circular, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      ChartRow($row, $circular, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit RankBadge$lambda$0(int $rank, int $$changed, Composer $composer, int $force) {
      RankBadge($rank, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit InitialTile_rAjV9yQ$lambda$1(String $text, float $size, Shape $shape, int $$changed, Composer $composer, int $force) {
      InitialTile_rAjV9yQ/* $VF was: InitialTile-rAjV9yQ */($text, $size, $shape, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit Habits$lambda$1(DesktopReplaySummary $summary, int $$changed, Composer $composer, int $force) {
      Habits($summary, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit StatTile$lambda$1(String $label, String $value, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      StatTile($label, $value, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit Note$lambda$0(String $text, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      Note($text, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit EmptyReplay$lambda$1(DesktopReplayPeriod $period, int $$changed, Composer $composer, int $force) {
      EmptyReplay($period, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMesh$lambda$3$0(ImageBitmap $texture, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      long var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var4/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      int var11 = MathKt.roundToInt(Float.intBitsToFloat(bits$iv$iv$iv));
      long var3/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var14/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var3/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      int height$iv = MathKt.roundToInt(Float.intBitsToFloat($i$f$floatFromBits));
      var4/* $VF was: $i$f$getWidth-impl */ = 0;
      int var15 = var11;
      int val2$iv$iv = height$iv;
      $i$f$unpackFloat1 = 0;
      DrawScope.drawImage_AZ2fEMs$default/* $VF was: drawImage-AZ2fEMs$default */(
         $this$Canvas,
         $texture,
         0L,
         0L,
         0L,
         IntSize.constructor_impl/* $VF was: constructor-impl */((long)var15 << 32 | val2$iv$iv & 4294967295L),
         0.0F,
         null,
         null,
         0,
         FilterQuality.Companion.getLow_f_v9h1I/* $VF was: getLow-f-v9h1I */(),
         494,
         null
      );
      return Unit.INSTANCE;
   }

   private static final ImageBitmap DesktopMesh$lambda$1(State<? extends ImageBitmap> $mesh$delegate) {
      State $this$getValue$iv = $mesh$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopMesh$lambda$2(String $url, int $$changed, Composer $composer, int $force) {
      DesktopMesh($url, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMesh$lambda$4(String $url, int $$changed, Composer $composer, int $force) {
      DesktopMesh($url, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
