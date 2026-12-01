package com.music.bitchord.desktop;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import com.music.bitchord.playback.EqLayout;
import com.music.bitchord.playback.EqualizerPreset;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.Arrays;
import java.util.Iterator;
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
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a)\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a+\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u001a\u001a7\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u001fH\u0003¢\u0006\u0002\u0010 \u001a;\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+\u001a\r\u0010,\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010\u001a?\u0010-\u001a\u00020\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020(0/2\b\b\u0002\u00100\u001a\u0002012\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0/\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u00102\u001a)\u00103\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020(2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u00104\u001a\u001f\u00105\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u0002062\b\b\u0002\u00100\u001a\u000201H\u0003¢\u0006\u0002\u00107\u001a)\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020(2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u00104\u001a\u0018\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020(2\u0006\u0010<\u001a\u00020(H\u0002\u001a\u0010\u0010=\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020(H\u0002\u001a\u0010\u0010>\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020(H\u0002\u001a\u0010\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020(H\u0002\u001a\u0010\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u000206H\u0002\"\u0010\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010F\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010G\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010H\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u000e\u0010I\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000¨\u0006K²\u0006\n\u0010L\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010O\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010R\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010T\u001a\u00020(X\u008a\u0084\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020(0/X\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020(X\u008a\u0084\u0002",
   d2 = {
         "DesktopEqualizerDialog",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "ModeTabs",
         "mode",
         "Lcom/music/bitchord/desktop/DesktopEqualizerMode;",
         "onSelect",
         "Lkotlin/Function1;",
         "(Lcom/music/bitchord/desktop/DesktopEqualizerMode;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "SectionLabel",
         "text",
         "",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "DynamicTab",
         "(Landroidx/compose/runtime/Composer;I)V",
         "Readout",
         "label",
         "value",
         "",
         "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V",
         "WidthChoice",
         "selected",
         "",
         "onClick",
         "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "TonePad",
         "x",
         "y",
         "onChange",
         "Lkotlin/Function2;",
         "(IILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "stepAt",
         "Lkotlin/Pair;",
         "offset",
         "Landroidx/compose/ui/geometry/Offset;",
         "size",
         "Landroidx/compose/ui/geometry/Size;",
         "inset",
         "",
         "steps",
         "stepAt-fk0IrS8",
         "(JJFI)Lkotlin/Pair;",
         "ManualTab",
         "BandSliders",
         "bands",
         "",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V",
         "BandFader",
         "(FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "PresetList",
         "Lcom/music/bitchord/playback/EqualizerPreset;",
         "(Lcom/music/bitchord/playback/EqualizerPreset;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "BalanceControl",
         "balance",
         "snapGain",
         "raw",
         "range",
         "formatGain",
         "trimGain",
         "formatFrequency",
         "hz",
         "presetLabel",
         "preset",
         "PUCK_RADIUS",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "DOT_RADIUS",
         "TRACK_WIDTH",
         "KNOB_RADIUS",
         "ZERO_DETENT_DB",
         "BALANCE_DETENT",
         "desktopApp",
         "enabled",
         "limiter",
         "vocalRemoval",
         "alpha",
         "focused",
         "latestX",
         "latestY",
         "animatedX",
         "animatedY",
         "latest"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopEqualizerUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEqualizerUi.kt\ncom/music/bitchord/desktop/DesktopEqualizerUiKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 18 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 19 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 20 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,754:1\n122#2:755\n122#2:756\n122#2:757\n122#2:758\n122#2:791\n122#2:798\n122#2:839\n122#2:846\n122#2:878\n122#2:883\n122#2:931\n122#2:965\n122#2:970\n122#2:971\n122#2:1004\n122#2:1005\n122#2:1010\n122#2:1011\n122#2:1036\n122#2:1075\n122#2:1076\n122#2:1081\n122#2:1190\n122#2:1197\n122#2:1207\n122#2:1208\n122#2:1221\n122#2:1255\n122#2:1262\n122#2:1295\n122#2:1305\n122#2:1375\n122#2:1377\n122#2:1401\n122#2:1492\n122#2:1525\n122#2:1538\n122#2:1539\n122#2:1572\n122#2:1583\n122#2:1616\n122#2:1627\n122#2:1632\n122#2:1733\n122#2:1782\n127#2:1783\n122#2:1784\n122#2:1785\n99#3:759\n97#3,8:760\n106#3:838\n99#3:847\n97#3,8:848\n106#3:882\n99#3:884\n97#3,8:885\n106#3:930\n99#3:932\n95#3,10:933\n106#3:969\n99#3:972\n96#3,9:973\n106#3:1009\n99#3:1037\n96#3,9:1038\n106#3:1080\n99#3:1082\n96#3,9:1083\n106#3:1123\n99#3:1124\n97#3,8:1125\n106#3:1206\n99#3:1263\n96#3,9:1264\n106#3:1299\n99#3:1338\n95#3,10:1339\n106#3:1374\n99#3:1402\n96#3,9:1403\n106#3:1479\n99#3:1540\n96#3,9:1541\n106#3:1582\n99#3:1584\n96#3,9:1585\n106#3:1626\n99#3:1633\n96#3,9:1634\n106#3:1668\n81#4,6:768\n88#4,6:783\n81#4,6:808\n88#4,6:823\n96#4:832\n96#4:837\n81#4,6:856\n88#4,6:871\n96#4:881\n81#4,6:893\n88#4,6:908\n96#4:929\n81#4,6:943\n88#4,6:958\n96#4:968\n81#4,6:982\n88#4,6:997\n96#4:1008\n81#4,6:1047\n88#4,6:1062\n96#4:1079\n81#4,6:1092\n88#4,6:1107\n96#4:1122\n81#4,6:1133\n88#4,6:1148\n81#4,6:1168\n88#4,6:1183\n96#4:1200\n96#4:1205\n81#4,6:1232\n88#4,6:1247\n81#4,6:1273\n88#4,6:1288\n96#4:1298\n96#4:1303\n81#4,6:1316\n88#4,6:1331\n81#4,6:1349\n88#4,6:1364\n96#4:1373\n96#4:1393\n81#4,6:1412\n88#4,6:1427\n81#4,6:1444\n88#4,6:1459\n96#4:1468\n96#4:1478\n81#4,6:1503\n88#4,6:1518\n81#4,6:1550\n88#4,6:1565\n96#4:1581\n81#4,6:1594\n88#4,6:1609\n96#4:1625\n96#4:1630\n81#4,6:1643\n88#4,6:1658\n96#4:1667\n391#5,9:774\n400#5:789\n391#5,9:814\n400#5,3:829\n401#5,2:835\n391#5,9:862\n400#5:877\n401#5,2:879\n391#5,9:899\n400#5:914\n401#5,2:927\n391#5,9:949\n400#5:964\n401#5,2:966\n391#5,9:988\n400#5:1003\n401#5,2:1006\n391#5,9:1053\n400#5:1068\n401#5,2:1077\n391#5,9:1098\n400#5:1113\n401#5,2:1120\n391#5,9:1139\n400#5:1154\n391#5,9:1174\n400#5:1189\n401#5,2:1198\n401#5,2:1203\n391#5,9:1238\n400#5:1253\n391#5,9:1279\n400#5:1294\n401#5,2:1296\n401#5,2:1301\n391#5,9:1322\n400#5:1337\n391#5,9:1355\n400#5,3:1370\n401#5,2:1391\n391#5,9:1418\n400#5:1433\n391#5,9:1450\n400#5,3:1465\n401#5,2:1476\n391#5,9:1509\n400#5:1524\n391#5,9:1556\n400#5:1571\n401#5,2:1579\n391#5,9:1600\n400#5:1615\n401#5,2:1623\n401#5,2:1628\n391#5,9:1649\n400#5,3:1664\n2068#6:790\n2069#6:834\n2068#6:1254\n2069#6:1300\n1128#7,6:792\n1128#7,6:840\n1128#7,6:915\n1128#7,6:921\n1128#7,6:1012\n1128#7,6:1018\n1128#7,6:1069\n1128#7,6:1114\n1128#7,6:1191\n1128#7,6:1209\n1128#7,6:1215\n1128#7,6:1256\n1128#7,6:1379\n1128#7,6:1385\n1128#7,6:1470\n1128#7,6:1480\n1128#7,6:1486\n1128#7,6:1526\n1128#7,6:1532\n1128#7,6:1573\n1128#7,6:1617\n70#8:799\n68#8,8:800\n77#8:833\n57#9:1024\n61#9:1027\n57#9:1672\n61#9:1675\n61#9:1695\n57#9:1698\n57#9:1743\n61#9:1746\n60#10:1025\n70#10:1028\n60#10:1031\n70#10:1034\n60#10:1673\n70#10:1676\n53#10,3:1679\n53#10,3:1683\n70#10:1687\n70#10:1696\n60#10:1699\n53#10,3:1702\n53#10,3:1706\n53#10,3:1710\n53#10,3:1714\n53#10,3:1718\n53#10,3:1722\n53#10,3:1726\n53#10,3:1730\n53#10,3:1735\n53#10,3:1739\n60#10:1744\n70#10:1747\n53#10,3:1750\n53#10,3:1754\n53#10,3:1758\n53#10,3:1762\n53#10,3:1766\n53#10,3:1770\n53#10,3:1774\n53#10,3:1778\n22#11:1026\n22#11:1029\n22#11:1032\n22#11:1035\n22#11:1674\n22#11:1677\n22#11:1688\n22#11:1697\n22#11:1700\n22#11:1745\n22#11:1748\n65#12:1030\n69#12:1033\n69#12:1686\n15216#13,2:1155\n15218#13:1202\n1#14:1157\n87#15:1158\n84#15,9:1159\n94#15:1201\n87#15:1222\n84#15,9:1223\n94#15:1304\n87#15:1306\n84#15,9:1307\n94#15:1394\n87#15:1434\n84#15,9:1435\n94#15:1469\n87#15:1493\n84#15,9:1494\n94#15:1631\n68#16:1376\n49#16:1378\n85#17:1395\n85#17:1396\n85#17:1397\n85#17:1398\n85#17:1399\n85#17:1400\n85#17:1669\n85#17:1670\n85#17:1671\n85#17:1689\n85#17:1690\n85#17:1691\n85#17:1692\n85#17:1693\n85#17:1694\n85#17:1742\n85#17:1781\n30#18:1678\n30#18:1682\n30#18:1701\n30#18:1713\n30#18:1725\n30#18:1729\n30#18:1734\n30#18:1738\n30#18:1749\n30#18:1761\n30#18:1773\n30#18:1777\n33#19:1705\n33#19:1717\n33#19:1753\n33#19:1765\n33#20:1709\n33#20:1721\n33#20:1757\n33#20:1769\n*S KotlinDebug\n*F\n+ 1 DesktopEqualizerUi.kt\ncom/music/bitchord/desktop/DesktopEqualizerUiKt\n*L\n198#1:755\n200#1:756\n202#1:757\n203#1:758\n210#1:791\n213#1:798\n236#1:839\n251#1:846\n255#1:878\n258#1:883\n274#1:931\n282#1:965\n295#1:970\n298#1:971\n307#1:1004\n308#1:1005\n343#1:1010\n344#1:1011\n432#1:1036\n434#1:1075\n437#1:1076\n440#1:1081\n475#1:1190\n479#1:1197\n499#1:1207\n500#1:1208\n571#1:1221\n579#1:1255\n584#1:1262\n595#1:1295\n611#1:1305\n623#1:1375\n627#1:1377\n86#1:1401\n115#1:1492\n118#1:1525\n132#1:1538\n139#1:1539\n152#1:1572\n164#1:1583\n177#1:1616\n184#1:1627\n187#1:1632\n558#1:1733\n744#1:1782\n745#1:1783\n746#1:1784\n747#1:1785\n196#1:759\n196#1:760,8\n196#1:838\n250#1:847\n250#1:848,8\n250#1:882\n258#1:884\n258#1:885,8\n258#1:930\n280#1:932\n280#1:933,10\n280#1:969\n293#1:972\n293#1:973,9\n293#1:1009\n432#1:1037\n432#1:1038,9\n432#1:1080\n439#1:1082\n439#1:1083,9\n439#1:1123\n465#1:1124\n465#1:1125,8\n465#1:1206\n576#1:1263\n576#1:1264,9\n576#1:1299\n612#1:1338\n612#1:1339,10\n612#1:1374\n85#1:1402\n85#1:1403,9\n85#1:1479\n136#1:1540\n136#1:1541,9\n136#1:1582\n161#1:1584\n161#1:1585,9\n161#1:1626\n187#1:1633\n187#1:1634,9\n187#1:1668\n196#1:768,6\n196#1:783,6\n207#1:808,6\n207#1:823,6\n207#1:832\n196#1:837\n250#1:856,6\n250#1:871,6\n250#1:881\n258#1:893,6\n258#1:908,6\n258#1:929\n280#1:943,6\n280#1:958,6\n280#1:968\n293#1:982,6\n293#1:997,6\n293#1:1008\n432#1:1047,6\n432#1:1062,6\n432#1:1079\n439#1:1092,6\n439#1:1107,6\n439#1:1122\n465#1:1133,6\n465#1:1148,6\n468#1:1168,6\n468#1:1183,6\n468#1:1200\n465#1:1205\n571#1:1232,6\n571#1:1247,6\n576#1:1273,6\n576#1:1288,6\n576#1:1298\n571#1:1303\n611#1:1316,6\n611#1:1331,6\n612#1:1349,6\n612#1:1364,6\n612#1:1373\n611#1:1393\n85#1:1412,6\n85#1:1427,6\n89#1:1444,6\n89#1:1459,6\n89#1:1468\n85#1:1478\n111#1:1503,6\n111#1:1518,6\n136#1:1550,6\n136#1:1565,6\n136#1:1581\n161#1:1594,6\n161#1:1609,6\n161#1:1625\n111#1:1630\n187#1:1643,6\n187#1:1658,6\n187#1:1667\n196#1:774,9\n196#1:789\n207#1:814,9\n207#1:829,3\n196#1:835,2\n250#1:862,9\n250#1:877\n250#1:879,2\n258#1:899,9\n258#1:914\n258#1:927,2\n280#1:949,9\n280#1:964\n280#1:966,2\n293#1:988,9\n293#1:1003\n293#1:1006,2\n432#1:1053,9\n432#1:1068\n432#1:1077,2\n439#1:1098,9\n439#1:1113\n439#1:1120,2\n465#1:1139,9\n465#1:1154\n468#1:1174,9\n468#1:1189\n468#1:1198,2\n465#1:1203,2\n571#1:1238,9\n571#1:1253\n576#1:1279,9\n576#1:1294\n576#1:1296,2\n571#1:1301,2\n611#1:1322,9\n611#1:1337\n612#1:1355,9\n612#1:1370,3\n611#1:1391,2\n85#1:1418,9\n85#1:1433\n89#1:1450,9\n89#1:1465,3\n85#1:1476,2\n111#1:1509,9\n111#1:1524\n136#1:1556,9\n136#1:1571\n136#1:1579,2\n161#1:1600,9\n161#1:1615\n161#1:1623,2\n111#1:1628,2\n187#1:1649,9\n187#1:1664,3\n205#1:790\n205#1:834\n572#1:1254\n572#1:1300\n212#1:792,6\n249#1:840,6\n259#1:915,6\n262#1:921,6\n345#1:1012,6\n374#1:1018,6\n433#1:1069,6\n449#1:1114,6\n476#1:1191,6\n501#1:1209,6\n531#1:1215,6\n581#1:1256,6\n628#1:1379,6\n658#1:1385,6\n103#1:1470,6\n113#1:1480,6\n114#1:1486,6\n119#1:1526,6\n127#1:1532,6\n155#1:1573,6\n180#1:1617,6\n207#1:799\n207#1:800,8\n207#1:833\n415#1:1024\n416#1:1027\n376#1:1672\n377#1:1675\n533#1:1695\n536#1:1698\n660#1:1743\n661#1:1746\n415#1:1025\n416#1:1028\n417#1:1031\n418#1:1034\n376#1:1673\n377#1:1676\n388#1:1679,3\n396#1:1683,3\n406#1:1687\n533#1:1696\n536#1:1699\n541#1:1702,3\n542#1:1706,3\n543#1:1710,3\n548#1:1714,3\n549#1:1718,3\n550#1:1722,3\n556#1:1726,3\n557#1:1730,3\n563#1:1735,3\n565#1:1739,3\n660#1:1744\n661#1:1747\n668#1:1750,3\n669#1:1754,3\n670#1:1758,3\n675#1:1762,3\n676#1:1766,3\n677#1:1770,3\n683#1:1774,3\n685#1:1778,3\n415#1:1026\n416#1:1029\n417#1:1032\n418#1:1035\n376#1:1674\n377#1:1677\n406#1:1688\n533#1:1697\n536#1:1700\n660#1:1745\n661#1:1748\n417#1:1030\n418#1:1033\n406#1:1686\n466#1:1155,2\n466#1:1202\n468#1:1158\n468#1:1159,9\n468#1:1201\n571#1:1222\n571#1:1223,9\n571#1:1304\n611#1:1306\n611#1:1307,9\n611#1:1394\n89#1:1434\n89#1:1435,9\n89#1:1469\n111#1:1493\n111#1:1494,9\n111#1:1631\n627#1:1376\n627#1:1378\n110#1:1395\n78#1:1396\n79#1:1397\n80#1:1398\n81#1:1399\n82#1:1400\n244#1:1669\n245#1:1670\n246#1:1671\n324#1:1689\n325#1:1690\n329#1:1691\n334#1:1692\n428#1:1693\n429#1:1694\n495#1:1742\n610#1:1781\n388#1:1678\n396#1:1682\n541#1:1701\n548#1:1713\n556#1:1725\n557#1:1729\n563#1:1734\n565#1:1738\n668#1:1749\n675#1:1761\n683#1:1773\n685#1:1777\n542#1:1705\n549#1:1717\n669#1:1753\n676#1:1765\n543#1:1709\n550#1:1721\n670#1:1757\n677#1:1769\n*E\n"
)
public final class DesktopEqualizerUiKt {
   private static final float PUCK_RADIUS;
   private static final float DOT_RADIUS;
   private static final float TRACK_WIDTH;
   private static final float KNOB_RADIUS;
   private static final float ZERO_DETENT_DB = 0.6F;
   private static final float BALANCE_DETENT = 0.04F;

   @FunctionKeyMeta(key = -1691901735, startOffset = 3496, endOffset = 8804)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopEqualizerDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-1691901735);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopEqualizerDialog)N(onDismiss)77@3600L16,78@3663L16,79@3732L16,80@3805L16,81@3884L16,83@3964L4838,83@3906L4896:DesktopEqualizerUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1691901735, $dirty, -1, "com.music.bitchord.desktop.DesktopEqualizerDialog (DesktopEqualizerUi.kt:76)");
         }

         State enabled$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getEnabled(), null, $composer, 0, 1);
         State mode$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getMode(), null, $composer, 0, 1);
         State balance$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getBalance(), null, $composer, 0, 1);
         State limiter$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getPeakLimiter(), null, $composer, 0, 1);
         State vocalRemoval$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getVocalRemoval(), null, $composer, 0, 1);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            560,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(264753242, true, DesktopEqualizerUiKt::DesktopEqualizerDialog$lambda$5, $composer, 54),
            $composer,
            24624 | 14 & $dirty,
            12
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopEqualizerUiKt::DesktopEqualizerDialog$lambda$6);
      }
   }

   @FunctionKeyMeta(key = 1901176470, startOffset = 8826, endOffset = 10235)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ModeTabs(DesktopEqualizerMode mode, Function1<? super DesktopEqualizerMode, Unit> onSelect, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1901176470);
      ComposerKt.sourceInformation($composer, "C(ModeTabs)N(mode,onSelect)197@8971L17,195@8915L1318:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(mode.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onSelect) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1901176470, $dirty, -1, "com.music.bitchord.desktop.ModeTabs (DesktopEqualizerUi.kt:194)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         var10000 = SizeKt.fillMaxWidth$default(
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000,
               DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
               ),
               0.0F,
               2,
               null
            ),
            0.0F,
            1,
            null
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         Modifier var82 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $i$f$getDp = 4;
         int $i$f$getDpx = 0;
         Horizontal var86 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var86, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var82;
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
         RowScope $this$ModeTabs_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$ModeTabs$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 244275270, "C:DesktopEqualizerUi.kt#crriy5");
         $composerx.startReplaceGroup(1808996064);
         ComposerKt.sourceInformation($composerx, "*211@9574L20,206@9327L890");
         Iterable $this$forEach$iv = DesktopEqualizerMode.getEntries();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            DesktopEqualizerMode option = (DesktopEqualizerMode)element$iv;
            int var38/* $VF was: $i$a$-forEach-DesktopEqualizerUiKt$ModeTabs$1$1 */ = 0;
            boolean selected = option == mode;
            var10000 = RowScope.weight$default($this$ModeTabs_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
            int $this$dp$ivx = 7;
            int $i$f$getDpxx = 0;
            var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               selected
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
               null,
               2,
               null
            );
            boolean var10001 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, -1988455282, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
            Composer var91 = $composerx;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changed(option.ordinal());
            int $i$f$cache = 0;
            Object it$iv = var91.rememberedValue();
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
               int var51/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$ModeTabs$1$1$1 */ = 0;
               Function0 var52 = DesktopEqualizerUiKt::ModeTabs$lambda$0$0$0$0;
               var10000 = var50;
               var10001 = var49;
               var10002 = var48;
               var10003 = var47;
               var10004 = var46;
               Object value$iv = var52;
               var91.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var88 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var88, 15, null
            );
            $this$dp$ivx = 7;
            $i$f$getDpxx = 0;
            Modifier var90 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
            );
            Alignment var93 = Alignment.Companion.getCenter();
            Composer var95 = $composerx;
            it$iv = 48;
            var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var95, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            invalid$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var93, invalid$iv);
            Modifier var99 = var90;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var95;
            int $changed$iv$ivx = 112 & it$iv << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var99);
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

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
            int var66/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
            int $changed$iv = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$iv = $composer$iv$iv$ivx;
            int var69/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changed = 6 | 112 & it$iv >> 6;
            Composer $composer = $composer$iv;
            BoxScope $this$ModeTabs_u24lambda_u240_u240_u241 = BoxScopeInstance.INSTANCE;
            int var73/* $VF was: $i$a$-Box-DesktopEqualizerUiKt$ModeTabs$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 359720839, "C220@10037L10,215@9727L476:DesktopEqualizerUi.kt#crriy5");

            String var74 = switch (option) {
               case DYNAMIC -> DesktopStrings.INSTANCE.get("equalizer_dynamic", "Dynamic");
               case MANUAL -> DesktopStrings.INSTANCE.get("equalizer_manual", "Manual");
               default -> throw new NoWhenBranchMatchedException();
            };
            TextStyle var75 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge();
            FontWeight var76 = FontWeight.Companion.getSemiBold();
            long var77 = selected
               ? Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */()
               : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var74, null, var77, null, 0L, null, var76, null, 0L, null, null, 0L, 0, false, 0, 0, null, var75, $composer, 1572864, 0, 131002
            );
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var95);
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
         var106.updateScope(DesktopEqualizerUiKt::ModeTabs$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -325251559, startOffset = 10257, endOffset = 10523)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SectionLabel(String text, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-325251559);
      ComposerKt.sourceInformation($composer, "C(SectionLabel)N(text)233@10367L10,235@10468L17,231@10294L227:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-325251559, $dirty, -1, "com.music.bitchord.desktop.SectionLabel (DesktopEqualizerUi.kt:230)");
         }

         String var5 = text;
         Locale var10000 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         String var17 = var5.toUpperCase(var10000);
         Intrinsics.checkNotNullExpressionValue(var17, "toUpperCase(...)");
         String var4 = var17;
         TextStyle var12 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         long var6 = DesktopAppKt.getDesktopSecondary();
         Modifier var18 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var8 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var18, var10001, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 4, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var4, var8, var6, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var12, $composer, 384, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var19 = $composer.endRestartGroup();
      if (var19 != null) {
         var19.updateScope(DesktopEqualizerUiKt::SectionLabel$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 28356465, startOffset = 10626, endOffset = 12344)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DynamicTab(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(28356465);
      ComposerKt.sourceInformation(
         $composer,
         "C(DynamicTab)243@10689L16,244@10750L16,245@10819L16,247@10841L54,248@10914L33,248@10900L48,249@10953L294,257@11286L17,257@11252L397,271@12195L10,273@12300L17,265@11654L688:DesktopEqualizerUi.kt#crriy5"
      );
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(28356465, $changed, -1, "com.music.bitchord.desktop.DynamicTab (DesktopEqualizerUi.kt:242)");
         }

         State x$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getToneX(), null, $composer, 0, 1);
         State y$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getToneY(), null, $composer, 0, 1);
         State focused$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getFocused(), null, $composer, 0, 1);
         SectionLabel(DesktopStrings.INSTANCE.get("equalizer_tone", "Tone"), $composer, 0);
         int var10000 = DynamicTab$lambda$0(x$delegate);
         int var10001 = DynamicTab$lambda$1(y$delegate);
         DesktopEqualizerSettings modifier$iv = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 1480768338, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer verticalAlignment$iv = $composer;
         boolean invalid$iv = $composer.changedInstance(modifier$iv);
         int $i$f$cache = 0;
         Object it$iv = verticalAlignment$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            int var44 = var10001;
            int var43 = var10000;
            int var12/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DynamicTab$1 */ = 0;
            KFunction var45 = new Function2<Integer, Integer, Unit>(modifier$iv) {
               public final void invoke(int p0, int p1) {
                  ((DesktopEqualizerSettings)this.receiver).setTone(p0, p1);
               }
            };
            var10000 = var43;
            var10001 = var44;
            Object value$iv = var45;
            verticalAlignment$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         KFunction horizontalArrangement$iv = (KFunction)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         TonePad(var10000, var10001, (Function2<? super Integer, ? super Integer, Unit>)horizontalArrangement$iv, $composer, 0);
         Modifier var112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         Modifier var48 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var112, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         Horizontal var53 = Arrangement.INSTANCE.getCenter();
         Composer var62 = $composer;
         int $changed$iv = 54;
         it$iv = 0;
         ComposerKt.sourceInformationMarkerStart(
            var62, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var53, verticalAlignment$ivx, var62, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier var75 = var48;
         MeasurePolicy var77 = measurePolicy$iv;
         Composer $composer$iv$iv = var62;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var75);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var77, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DynamicTab_u24lambda_u244 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DynamicTab$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -199543527, "C253@11084L52,254@11145L29,255@11183L58:DesktopEqualizerUi.kt#crriy5");
         Readout(DesktopStrings.INSTANCE.get("equalizer_tilt", "Tilt"), DynamicTab$lambda$0(x$delegate), $composerx, 0);
         Modifier var113 = Modifier.Companion;
         int $this$dp$ivx = 28;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var113, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Readout(DesktopStrings.INSTANCE.get("equalizer_contour", "Contour"), DynamicTab$lambda$1(y$delegate), $composerx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var62);
         Modifier var114 = Modifier.Companion;
         int $this$dp$ivxx = 22;
         int $i$f$getDpxx = 0;
         Modifier var50 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var114,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), $composer, 6
            ),
            0.0F,
            2,
            null
         );
         int $this$dp$ivxxx = 8;
         int $i$f$getDpxxx = 0;
         Horizontal var56 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         Composer var63 = $composer;
         $changed$iv = 48;
         it$iv = 0;
         ComposerKt.sourceInformationMarkerStart(
            var63, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Vertical verticalAlignment$ivxx = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var56, verticalAlignment$ivxx, var63, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         var75 = var50;
         var77 = measurePolicy$ivx;
         $composer$iv$iv = var63;
         $changed$iv$iv = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var75);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$iv = $composer$iv$iv;
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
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

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var77, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var28/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$iv;
         $this$DynamicTab_u24lambda_u244 = RowScopeInstance.INSTANCE;
         var32/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DynamicTab$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -715001318, "C258@11434L66,258@11368L132,261@11578L65,261@11509L134:DesktopEqualizerUi.kt#crriy5");
         String var115 = DesktopStrings.INSTANCE.get("equalizer_broad", "Broad");
         boolean var119 = !DynamicTab$lambda$2(focused$delegate);
         ComposerKt.sourceInformationMarkerStart($composerx, -300157320, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var98 = $composerx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = var98.rememberedValue();
         int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            boolean var38 = var119;
            String var39 = var115;
            int var40/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DynamicTab$3$1 */ = 0;
            Function0 var41 = DesktopEqualizerUiKt::DynamicTab$lambda$5$0$0;
            var115 = var39;
            var119 = var38;
            Object value$iv = var41;
            var98.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$ivx;
         }

         Function0 var42 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         WidthChoice(var115, var119, var42, $composerx, 384);
         String var116 = DesktopStrings.INSTANCE.get("equalizer_focused", "Focused");
         var119 = DynamicTab$lambda$2(focused$delegate);
         ComposerKt.sourceInformationMarkerStart($composerx, -300152713, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var99 = $composerx;
         invalid$ivx = false;
         $i$f$cachex = 0;
         it$ivx = var99.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            boolean var105 = var119;
            String var106 = var116;
            int var108/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DynamicTab$3$2 */ = 0;
            Function0 var110 = DesktopEqualizerUiKt::DynamicTab$lambda$5$1$0;
            var116 = var106;
            var119 = var105;
            Object value$iv = var110;
            var99.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$ivx;
         }

         var42 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         WidthChoice(var116, var119, var42, $composerx, 384);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var63);
         String var51 = DynamicTab$lambda$2(focused$delegate)
            ? DesktopStrings.INSTANCE
               .get(
                  "equalizer_focused_footer",
                  "Drag left for a warmer sound and right for a brighter one; down scoops the middle, up brings it forward. Focused works on narrower stretches, so it changes less around what it moves."
               )
            : DesktopStrings.INSTANCE
               .get(
                  "equalizer_broad_footer",
                  "Drag left for a warmer sound and right for a brighter one; down scoops the middle, up brings it forward. Broad moves wide stretches of the spectrum at once."
               );
         TextStyle var57 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
         long var61 = DesktopAppKt.getDesktopSecondary();
         Modifier var117 = Modifier.Companion;
         it$iv = 22;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         float var121 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */(it$iv), $composer, 6
         );
         it$iv = 8;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Modifier var66 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var117, var121, Dp.constructor_impl/* $VF was: constructor-impl */(it$iv));
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var51, var66, var61, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var57, $composer, 384, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var118 = $composer.endRestartGroup();
      if (var118 != null) {
         var118.updateScope(DesktopEqualizerUiKt::DynamicTab$lambda$6);
      }
   }

   @FunctionKeyMeta(key = 1357325859, startOffset = 12366, endOffset = 12772)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void Readout(String label, int value, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1357325859);
      ComposerKt.sourceInformation($composer, "C(Readout)N(label,value)279@12411L359:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(value) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1357325859, $dirty, -1, "com.music.bitchord.desktop.Readout (DesktopEqualizerUi.kt:278)");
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
         RowScope $this$Readout_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$Readout$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1646221287, "C280@12507L10,280@12473L81,281@12563L28,284@12700L10,282@12600L164:DesktopEqualizerUi.kt#crriy5"
         );
         TextStyle $this$dp$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         long var34 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var34, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$dp$iv, $composerx, 384 | 14 & $dirty, 0, 131066
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         String var41 = value > 0 ? "+" + value : String.valueOf(value);
         TextStyle var42 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyLarge();
         long var37 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var41, null, var37, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var42, $composerx, 384, 0, 131066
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
         var43.updateScope(DesktopEqualizerUiKt::Readout$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1188755213, startOffset = 12794, endOffset = 13546)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WidthChoice(String label, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1188755213);
      ComposerKt.sourceInformation($composer, "C(WidthChoice)N(label,selected,onClick)292@12871L673:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(selected) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1188755213, $dirty, -1, "com.music.bitchord.desktop.WidthChoice (DesktopEqualizerUi.kt:291)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               selected
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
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
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 7;
         $i$f$getDp = 0;
         Modifier var44 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         RowScope $this$WidthChoice_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$WidthChoice$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1155060444, "C302@13263L10,300@13204L160:DesktopEqualizerUi.kt#crriy5");
         TextStyle $this$dp$ivx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelLarge();
         long var35 = selected ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var35, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$dp$ivx, $composerx, 14 & $dirty, 0, 131066
         );
         if (selected) {
            $composerx.startReplaceGroup(-1154884582);
            ComposerKt.sourceInformation($composerx, "306@13401L28,307@13442L86");
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 6;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            ImageVector var49 = BitChordIcons.INSTANCE.getCheck();
            var35 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            int $this$dp$ivxxx = 15;
            int $i$f$getDpxx = 0;
            Modifier var40 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var49, null, var40, var35, $composerx, 432, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1154739471);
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

      ScopeUpdateScope var54 = $composer.endRestartGroup();
      if (var54 != null) {
         var54.updateScope(DesktopEqualizerUiKt::WidthChoice$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 473947978, startOffset = 13790, endOffset = 17515)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TonePad(int x, int y, final Function2<? super Integer, ? super Integer, Unit> onChange, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(473947978);
      ComposerKt.sourceInformation(
         $composer,
         "C(TonePad)N(x,y,onChange)323@14099L23,324@14142L23,328@14313L147,333@14482L147,342@14722L17,344@14802L1225,373@16035L1478,339@14635L2878:DesktopEqualizerUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(x) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(y) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onChange) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(473947978, $dirty, -1, "com.music.bitchord.desktop.TonePad (DesktopEqualizerUi.kt:319)");
         }

         final int steps = 5;
         final State latestX$delegate = SnapshotStateKt.rememberUpdatedState(x, $composer, 14 & $dirty);
         final State latestY$delegate = SnapshotStateKt.rememberUpdatedState(y, $composer, 14 & $dirty >> 3);
         State animatedX$delegate = AnimateAsStateKt.animateFloatAsState(
            x, AnimationSpecKt.spring$default(0.75F, 10000.0F, null, 4, null), 0.0F, "tonePadX", null, $composer, 3120, 20
         );
         State animatedY$delegate = AnimateAsStateKt.animateFloatAsState(
            y, AnimationSpecKt.spring$default(0.75F, 10000.0F, null, 4, null), 0.0F, "tonePadY", null, $composer, 3120, 20
         );
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         $this$dp$iv = 200;
         $i$f$getDp = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Function1 var10001 = steps;
         ComposerKt.sourceInformationMarkerStart($composer, 197507091, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var27 = $composer;
         boolean invalid$iv = $composer.changed(latestX$delegate) | $composer.changed(latestY$delegate) | ($dirty & 896) == 256;
         int $i$f$cache = 0;
         Object it$iv = var27.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Integer var20 = var10001;
            Modifier var19 = var10000;
            int var17/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$TonePad$1 */ = 0;
            PointerInputEventHandler var21 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = ForEachGestureKt.awaitEachGesture(
                     $this$pointerInput,
                     (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           Object L$2;
                           Object L$3;
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitEachGesture;
                              PointerInputChange down;
                              IntRef lastX;
                              IntRef lastY;
                              Iterator var10;
                              Object var14;
                              label79: {
                                 $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                                 var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       Continuation var10003 = this;
                                       this.L$0 = $this$awaitEachGesture;
                                       this.label = 1;
                                       Object var10000x = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 2, null);
                                       if (var10000x == var14) {
                                          return var14;
                                       }

                                       down = (PointerInputChange)var10000x;
                                       down.consume();
                                       lastX = new IntRef();
                                       lastX.element = DesktopEqualizerUiKt.TonePad$lambda$0(latestX$delegate);
                                       lastY = new IntRef();
                                       lastY.element = DesktopEqualizerUiKt.TonePad$lambda$1(latestY$delegate);
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, steps, lastX, lastY, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure($result);
                                       down = (PointerInputChange)$result;
                                       down.consume();
                                       lastX = new IntRef();
                                       lastX.element = DesktopEqualizerUiKt.TonePad$lambda$0(latestX$delegate);
                                       lastY = new IntRef();
                                       lastY.element = DesktopEqualizerUiKt.TonePad$lambda$1(latestY$delegate);
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, steps, lastX, lastY, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                       break;
                                    case 2:
                                       lastY = (IntRef)this.L$3;
                                       lastX = (IntRef)this.L$2;
                                       down = (PointerInputChange)this.L$1;
                                       ResultKt.throwOnFailure($result);
                                       PointerEvent event = (PointerEvent)$result;
                                       Iterable $this$firstOrNull$iv = event.getChanges();
                                       boolean $i$f$firstOrNull = false;
                                       var10 = $this$firstOrNull$iv.iterator();
                                       break label79;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 Continuation var10002x = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.L$2 = lastX;
                                 this.L$3 = lastY;
                                 this.label = 2;
                                 Object var25 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002x, 1, null);
                                 if (var25 == var14) {
                                    return var14;
                                 }

                                 PointerEvent event = (PointerEvent)var25;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 int $i$f$firstOrNull = 0;
                                 var10 = $this$firstOrNull$iv.iterator();
                              }

                              while (true) {
                                 while (!var10.hasNext()) {
                                    PointerInputChange var26 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange change = var26;
                                    if (!change.getPressed()) {
                                       change.consume();
                                       return Unit.INSTANCE;
                                    }

                                    if (PointerEventKt.positionChanged(change)) {
                                       change.consume();
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, steps, lastX, lastY, onChange, change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                    }

                                    Continuation var30 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = lastX;
                                    this.L$3 = lastY;
                                    this.label = 2;
                                    Object var27x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var30, 1, null);
                                    if (var27x == var14) {
                                       return var14;
                                    }

                                    PointerEvent var16 = (PointerEvent)var27x;
                                    Iterable var20x = var16.getChanges();
                                    boolean var23 = false;
                                    var10 = var20x.iterator();
                                 }

                                 Object element$iv = var10.next();
                                 PointerInputChange it = (PointerInputChange)element$iv;
                                 int var13/* $VF was: $i$a$-firstOrNull-DesktopEqualizerUiKt$TonePad$1$1$1$change$1 */ = 0;
                                 if (PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                    it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                 )) {
                                    PointerInputChange var28 = (PointerInputChange)element$iv;
                                    if ((PointerInputChange)element$iv == null) {
                                       break;
                                    }

                                    PointerInputChange var18 = var28;
                                    if (!var18.getPressed()) {
                                       var18.consume();
                                       break;
                                    }

                                    if (PointerEventKt.positionChanged(var18)) {
                                       var18.consume();
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, steps, lastX, lastY, onChange, var18.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                    }

                                    Continuation var31 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = lastX;
                                    this.L$3 = lastY;
                                    this.label = 2;
                                    Object var29 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var31, 1, null);
                                    if (var29 == var14) {
                                       return var14;
                                    }

                                    PointerEvent var17 = (PointerEvent)var29;
                                    Iterable var21x = var17.getChanges();
                                    boolean var24 = false;
                                    var10 = var21x.iterator();
                                 }
                              }

                              return Unit.INSTANCE;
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

                           private static final void invokeSuspend$report(
                              AwaitPointerEventScope $this$awaitEachGesture,
                              int stepsx,
                              IntRef lastX,
                              IntRef lastY,
                              Function2<? super Integer, ? super Integer, Unit> $onChange,
                              long offset
                           ) {
                              Pair var7 = DesktopEqualizerUiKt.stepAt_fk0IrS8/* $VF was: stepAt-fk0IrS8 */(
                                 offset,
                                 IntSizeKt.toSize_ozmzZPI/* $VF was: toSize-ozmzZPI */($this$awaitEachGesture.getSize_YbymL2g/* $VF was: getSize-YbymL2g */()),
                                 $this$awaitEachGesture.toPx_0680j_4/* $VF was: toPx-0680j_4 */(DesktopEqualizerUiKt.PUCK_RADIUS),
                                 steps
                              );
                              int newX = ((Number)var7.component1()).intValue();
                              int newY = ((Number)var7.component2()).intValue();
                              if (newX != lastX.element || newY != lastY.element) {
                                 lastX.element = newX;
                                 lastY.element = newY;
                                 $onChange.invoke(newX, newY);
                              }
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }
            };
            var10000 = var19;
            var10001 = var20;
            Object value$iv = var21;
            var27.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var24 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var24);
         ComposerKt.sourceInformationMarkerStart($composer, 197546800, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var28 = $composer;
         invalid$iv = $composer.changed(animatedX$delegate) | $composer.changed(animatedY$delegate);
         $i$f$cache = 0;
         it$iv = var28.rememberedValue();
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$iv;
         } else {
            Modifier var35 = var10000;
            int var33/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$TonePad$2 */ = 0;
            var10001 = DesktopEqualizerUiKt::TonePad$lambda$5$0;
            var10000 = var35;
            Object value$iv = var10001;
            var28.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var25 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CanvasKt.Canvas(var10000, var25, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var39 = $composer.endRestartGroup();
      if (var39 != null) {
         var39.updateScope(DesktopEqualizerUiKt::TonePad$lambda$6);
      }
   }

   private static final Pair<Integer, Integer> stepAt_fk0IrS8/* $VF was: stepAt-fk0IrS8 */(long offset, long size, float inset, int steps) {
      long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = size;
      int var9/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float usableWidth = RangesKt.coerceAtLeast(Float.intBitsToFloat(bits$iv$iv$iv) - inset * 2, 1.0F);
      long var8/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = size;
      int var22/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var8/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      float usableHeight = RangesKt.coerceAtLeast(Float.intBitsToFloat($i$f$floatFromBits) - inset * 2, 1.0F);
      long var20/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = offset;
      int var25/* $VF was: $i$f$getX-impl */ = 0;
      long value$iv$ivxx = var20/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
      $i$f$floatFromBits = 0;
      $i$f$floatFromBitsx = (int)(value$iv$ivxx >> 32);
      int $i$f$floatFromBitsxx = 0;
      float fractionX = RangesKt.coerceIn((Float.intBitsToFloat($i$f$floatFromBitsx) - inset) / usableWidth, 0.0F, 1.0F);
      value$iv$iv = offset;
      $i$f$unpackFloat1 = 0;
      long value$iv$ivxxx = value$iv$iv;
      $i$f$floatFromBitsx = 0;
      $i$f$floatFromBitsxx = (int)(value$iv$ivxxx & 4294967295L);
      int $i$f$floatFromBitsxxx = 0;
      float fractionY = RangesKt.coerceIn((Float.intBitsToFloat($i$f$floatFromBitsxx) - inset) / usableHeight, 0.0F, 1.0F);
      int x = MathKt.roundToInt(fractionX * steps * 2) - steps;
      return TuplesKt.to(x, steps - MathKt.roundToInt(fractionY * steps * 2));
   }

   @FunctionKeyMeta(key = -25487762, startOffset = 18248, endOffset = 19558)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ManualTab(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-25487762);
      ComposerKt.sourceInformation(
         $composer, "C(ManualTab)427@18314L16,428@18381L16,430@18403L56,431@18513L17,431@18464L436,439@18963L17,438@18905L651:DesktopEqualizerUi.kt#crriy5"
      );
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-25487762, $changed, -1, "com.music.bitchord.desktop.ManualTab (DesktopEqualizerUi.kt:426)");
         }

         State bands$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getBands(), null, $composer, 0, 1);
         State preset$delegate = SnapshotStateKt.collectAsState(DesktopEqualizerSettings.INSTANCE.getPreset(), null, $composer, 0, 1);
         SectionLabel(DesktopStrings.INSTANCE.get("equalizer_bands", "Bands"), $composer, 0);
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var43 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         int var27/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$ManualTab_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$ManualTab$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1632875314, "C432@18583L41,432@18543L81,433@18633L29,436@18852L42:DesktopEqualizerUi.kt#crriy5");
         List var94 = ManualTab$lambda$0(bands$delegate);
         Modifier var10001 = RowScope.weight$default($this$ManualTab_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         ComposerKt.sourceInformationMarkerStart($composerx, -85872965, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer $i$f$getDpx = $composerx;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $i$f$getDpx.rememberedValue();
         int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier invalid$ivx = var10001;
            List $i$f$cachex = var94;
            int var39/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$ManualTab$1$1 */ = 0;
            Function1 value$iv = DesktopEqualizerUiKt::ManualTab$lambda$2$0$0;
            var94 = $i$f$cachex;
            var10001 = invalid$ivx;
            Object value$ivx = value$iv;
            $i$f$getDpx.updateRememberedValue(value$ivx);
            var10002 = value$ivx;
         } else {
            var10002 = it$iv;
         }

         Function1 $this$dp$ivx = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BandSliders(var94, var10001, $this$dp$ivx, $composerx, 384, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         EqualizerPreset var96 = ManualTab$lambda$1(preset$delegate);
         var10001 = Modifier.Companion;
         int $this$dp$ivxxx = 168;
         int $i$f$getDpxxx = 0;
         PresetList(
            var96,
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
            $composerx,
            48,
            0
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         float var101 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var46 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var101, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         $composer$iv = $composer;
         short var53 = 384;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$iv, $composer$iv, 14 & var53 >> 3 | 112 & var53 >> 3);
         modifier$iv$iv = var46;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = $composer$iv;
         $changed$iv$iv = 112 & var53 << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$iv = $composer$iv$iv;
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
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

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var27/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & var53 >> 6;
         $composerx = $composer$ivx;
         $this$ManualTab_u24lambda_u242 = RowScopeInstance.INSTANCE;
         var31/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$ManualTab$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -877600516, "C444@19240L10,442@19072L281,448@19383L60,448@19362L188:DesktopEqualizerUi.kt#crriy5");
         String var79 = DesktopStrings.INSTANCE.get("equalizer_bands_footer", "Moving a band leaves the preset behind and the curve becomes your own.");
         TextStyle var81 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         long var83 = DesktopAppKt.getDesktopSecondary();
         Modifier var84 = RowScope.weight$default($this$ManualTab_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var79, var84, var83, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var81, $composerx, 384, 0, 131064
         );
         ComposerKt.sourceInformationMarkerStart($composerx, 1218625829, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var82 = $composerx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         var36/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var82.rememberedValue();
         int var89/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var98;
         if (var36/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var90/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$ManualTab$2$1 */ = 0;
            Object value$iv = DesktopEqualizerUiKt::ManualTab$lambda$3$0$0;
            var82.updateRememberedValue(value$iv);
            var98 = value$iv;
         } else {
            var98 = var36/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         Function0 var80 = (Function0)var98;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ButtonKt.TextButton(
            var80,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopEqualizerUiKt.INSTANCE.getLambda$_2073214138$desktopApp/* $VF was: getLambda$-2073214138$desktopApp */(),
            $composerx,
            805306374,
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

      ScopeUpdateScope var99 = $composer.endRestartGroup();
      if (var99 != null) {
         var99.updateScope(DesktopEqualizerUiKt::ManualTab$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -867941156, startOffset = 19977, endOffset = 21171)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void BandSliders(
      List<Float> bands, Modifier modifier, Function1<? super List<Float>, Unit> onChange, Composer $composer, int $changed, int var5
   ) {
      $composer = $composer.startRestartGroup(-867941156);
      ComposerKt.sourceInformation($composer, "C(BandSliders)N(bands,modifier,onChange)464@20083L1086:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(bands) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onChange) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-867941156, $dirty, -1, "com.music.bitchord.desktop.BandSliders (DesktopEqualizerUi.kt:463)");
         }

         Modifier modifier$iv = modifier;
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
         Composer $composer$iv = $composer;
         int $changed$iv = 48 | 14 & $dirty >> 3;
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
         RowScope $this$BandSliders_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$BandSliders$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 422485661, "C:DesktopEqualizerUi.kt#crriy5");
         $composerx.startReplaceGroup(429271341);
         ComposerKt.sourceInformation($composerx, "*467@20278L875");
         float[] $this$forEachIndexed$iv = EqLayout.INSTANCE.getMANUAL_BANDS_HZ();
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;
         int var38 = 0;

         for (int var39 = $this$forEachIndexed$iv.length; var38 < var39; var38++) {
            float item$iv = $this$forEachIndexed$iv[var38];
            int var10000 = index$iv++;
            float hz = item$iv;
            int index = var10000;
            int var43/* $VF was: $i$a$-forEachIndexed-DesktopEqualizerUiKt$BandSliders$1$1 */ = 0;
            List modifier$ivx = bands;
            Object var98;
            if (0 <= index ? index < modifier$ivx.size() : false) {
               var98 = modifier$ivx.get(index);
            } else {
               int var46/* $VF was: $i$a$-getOrElse-DesktopEqualizerUiKt$BandSliders$1$1$value$1 */ = 0;
               var98 = 0.0F;
            }

            float value = ((Number)var98).floatValue();
            Modifier var86 = RowScope.weight$default($this$BandSliders_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
            androidx.compose.ui.Alignment.Horizontal var87 = Alignment.Companion.getCenterHorizontally();
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 384;
            int $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$iv, var87, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            Modifier modifier$iv$ivx = var86;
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
            int var65/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var68/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            ColumnScope $this$BandSliders_u24lambda_u240_u240_u241 = ColumnScopeInstance.INSTANCE;
            int var72/* $VF was: $i$a$-Column-DesktopEqualizerUiKt$BandSliders$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerxx,
               -1508260315,
               "C470@20463L10,468@20376L250,474@20643L29,475@20706L111,475@20689L128,478@20834L29,481@20969L10,479@20880L259:DesktopEqualizerUi.kt#crriy5"
            );
            String $this$dp$iv = formatGain(value);
            TextStyle $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall();
            long var75 = Math.abs(value) < 0.05F ? DesktopAppKt.getDesktopSecondary() : DesktopAccentKt.getDesktopAccent();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$dp$iv, null, var75, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, $i$f$getDp, $composerxx, 0, 24576, 114682
            );
            Modifier var99 = Modifier.Companion;
            int $this$dp$ivx = 6;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var99, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
            );
            float var100 = value;
            ComposerKt.sourceInformationMarkerStart($composerxx, 644093010, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
            Composer var93 = $composerxx;
            boolean invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(bands) | $composer.changed(index);
            int $i$f$cache = 0;
            Object it$iv = var93.rememberedValue();
            int var80/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10001;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10001 = it$iv;
            } else {
               float var81 = value;
               int var82/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$BandSliders$1$1$1$1 */ = 0;
               Function1 var83 = DesktopEqualizerUiKt::BandSliders$lambda$0$0$1$0$0;
               var100 = var81;
               Object value$iv = var83;
               var93.updateRememberedValue(value$iv);
               var10001 = value$iv;
            }

            Function1 var89 = (Function1)var10001;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            BandFader(var100, var89, $composerxx, 0);
            var99 = Modifier.Companion;
            int $this$dp$ivxx = 6;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var99, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
            );
            $this$dp$iv = formatFrequency(hz);
            $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall();
            var75 = DesktopAppKt.getDesktopSecondary();
            it$iv = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$dp$iv,
               null,
               var75,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */((int)it$iv),
               0L,
               0,
               false,
               1,
               0,
               null,
               $i$f$getDp,
               $composerxx,
               384,
               24576,
               113658
            );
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

      ScopeUpdateScope var102 = $composer.endRestartGroup();
      if (var102 != null) {
         var102.updateScope(DesktopEqualizerUiKt::BandSliders$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 417376289, startOffset = 21193, endOffset = 24244)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void BandFader(float value, final Function1<? super Float, Unit> onChange, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(417376289);
      ComposerKt.sourceInformation(
         $composer, "C(BandFader)N(value,onChange)494@21309L27,500@21453L1345,530@22806L1436,496@21342L2900:DesktopEqualizerUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(value) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onChange) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(417376289, $dirty, -1, "com.music.bitchord.desktop.BandFader (DesktopEqualizerUi.kt:492)");
         }

         final float range = 12.0F;
         final State latest$delegate = SnapshotStateKt.rememberUpdatedState(value, $composer, 14 & $dirty);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 30;
         int $i$f$getDp = 0;
         var10000 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 150;
         $i$f$getDp = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Function1 var10001 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 1666664866, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var23 = $composer;
         boolean invalid$iv = $composer.changed(latest$delegate) | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var23.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Unit var16 = var10001;
            Modifier var15 = var10000;
            int var13/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$BandFader$1 */ = 0;
            PointerInputEventHandler var17 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = ForEachGestureKt.awaitEachGesture(
                     $this$pointerInput,
                     (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           Object L$2;
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                              Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              PointerInputChange down;
                              FloatRef last;
                              Iterator var9;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Continuation var10003 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.label = 1;
                                    Object var24 = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 2, null);
                                    if (var24 == var13) {
                                       return var13;
                                    }

                                    down = (PointerInputChange)var24;
                                    down.consume();
                                    last = new FloatRef();
                                    last.element = DesktopEqualizerUiKt.BandFader$lambda$0(latest$delegate);
                                    invokeSuspend$report(
                                       $this$awaitEachGesture, range, last, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                    );
                                    Continuation var29 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = last;
                                    this.label = 2;
                                    var24 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var29, 1, null);
                                    if (var24 == var13) {
                                       return var13;
                                    }

                                    PointerEvent var15x = (PointerEvent)var24;
                                    Iterable var19 = var15x.getChanges();
                                    boolean var22 = false;
                                    var9 = var19.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    down.consume();
                                    last = new FloatRef();
                                    last.element = DesktopEqualizerUiKt.BandFader$lambda$0(latest$delegate);
                                    invokeSuspend$report(
                                       $this$awaitEachGesture, range, last, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                    );
                                    Continuation var10002x = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = last;
                                    this.label = 2;
                                    Object var10000x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002x, 1, null);
                                    if (var10000x == var13) {
                                       return var13;
                                    }

                                    PointerEvent var14 = (PointerEvent)var10000x;
                                    Iterable var18 = var14.getChanges();
                                    boolean var21 = false;
                                    var9 = var18.iterator();
                                    break;
                                 case 2:
                                    last = (FloatRef)this.L$2;
                                    down = (PointerInputChange)this.L$1;
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    boolean $i$f$firstOrNull = false;
                                    var9 = $this$firstOrNull$iv.iterator();
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              while (true) {
                                 while (true) {
                                    if (var9.hasNext()) {
                                       Object element$iv = var9.next();
                                       PointerInputChange it = (PointerInputChange)element$iv;
                                       int var12/* $VF was: $i$a$-firstOrNull-DesktopEqualizerUiKt$BandFader$1$1$1$change$1 */ = 0;
                                       if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                          it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                       )) {
                                          continue;
                                       }

                                       PointerInputChange var27 = (PointerInputChange)element$iv;
                                       if ((PointerInputChange)element$iv == null) {
                                          return Unit.INSTANCE;
                                       }

                                       PointerInputChange var17x = var27;
                                       if (!var17x.getPressed()) {
                                          var17x.consume();
                                          return Unit.INSTANCE;
                                       }

                                       if (PointerEventKt.positionChanged(var17x)) {
                                          var17x.consume();
                                          invokeSuspend$report(
                                             $this$awaitEachGesture, range, last, onChange, var17x.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                          );
                                       }
                                       break;
                                    }

                                    PointerInputChange var26 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange change = var26;
                                    if (!change.getPressed()) {
                                       change.consume();
                                       return Unit.INSTANCE;
                                    }

                                    if (PointerEventKt.positionChanged(change)) {
                                       change.consume();
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, range, last, onChange, change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                    }
                                    break;
                                 }

                                 Continuation var30 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.L$2 = last;
                                 this.label = 2;
                                 Object var28 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var30, 1, null);
                                 if (var28 == var13) {
                                    return var13;
                                 }

                                 PointerEvent event = (PointerEvent)var28;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 int $i$f$firstOrNull = 0;
                                 var9 = $this$firstOrNull$iv.iterator();
                              }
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

                           private static final void invokeSuspend$report(
                              AwaitPointerEventScope $this$awaitEachGesture, float rangex, FloatRef last, Function1<? super Float, Unit> $onChange, long offset
                           ) {
                              float inset = $this$awaitEachGesture.toPx_0680j_4/* $VF was: toPx-0680j_4 */(DesktopEqualizerUiKt.KNOB_RADIUS);
                              long var8/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $this$awaitEachGesture.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
                              int var10/* $VF was: $i$f$getHeight-impl */ = 0;
                              long value$iv$iv = var8/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                              int $i$f$unpackInt2 = 0;
                              float usable = RangesKt.coerceAtLeast((int)(value$iv$iv & 4294967295L) - inset * 2, 1.0F);
                              long var9/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = offset;
                              int var19/* $VF was: $i$f$getY-impl */ = 0;
                              long value$iv$ivx = var9/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                              int $i$f$unpackFloat2 = 0;
                              int bits$iv$iv$iv = (int)(value$iv$ivx & 4294967295L);
                              int $i$f$floatFromBits = 0;
                              float fraction = RangesKt.coerceIn((Float.intBitsToFloat(bits$iv$iv$iv) - inset) / usable, 0.0F, 1.0F);
                              float snapped = DesktopEqualizerUiKt.snapGain((1.0F - fraction * 2.0F) * range, range);
                              if (Math.abs(snapped - last.element) > 0.001F) {
                                 last.element = snapped;
                                 $onChange.invoke(snapped);
                              }
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }
            };
            var10000 = var15;
            var10001 = var16;
            Object value$iv = var17;
            var23.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var20 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var20);
         ComposerKt.sourceInformationMarkerStart($composer, 1666708253, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var24 = $composer;
         invalid$iv = ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$iv = var24.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$iv;
         } else {
            Modifier var31 = var10000;
            int var29/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$BandFader$2 */ = 0;
            var10001 = DesktopEqualizerUiKt::BandFader$lambda$2$0;
            var10000 = var31;
            Object value$iv = var10001;
            var24.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var21 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CanvasKt.Canvas(var10000, var21, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var35 = $composer.endRestartGroup();
      if (var35 != null) {
         var35.updateScope(DesktopEqualizerUiKt::BandFader$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 1686845286, startOffset = 24266, endOffset = 25765)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PresetList(EqualizerPreset selected, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(1686845286);
      ComposerKt.sourceInformation($composer, "C(PresetList)N(selected,modifier)570@24399L21,570@24345L1418:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(selected.ordinal()) ? 4 : 2;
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
            ComposerKt.traceEventStart(1686845286, $dirty, -1, "com.music.bitchord.desktop.PresetList (DesktopEqualizerUi.kt:569)");
         }

         int $this$dp$iv = 186;
         int $i$f$getDp = 0;
         Modifier var86 = ScrollKt.verticalScroll$default(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var86;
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
         ColumnScope $this$PresetList_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopEqualizerUiKt$PresetList$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1204579175, "C:DesktopEqualizerUi.kt#crriy5");
         $composerx.startReplaceGroup(-653878524);
         ComposerKt.sourceInformation($composerx, "*580@25014L90,575@24721L1026");
         Iterable $this$forEach$iv = EqualizerPreset.getEntries();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            EqualizerPreset preset = (EqualizerPreset)element$iv;
            int var39/* $VF was: $i$a$-forEach-DesktopEqualizerUiKt$PresetList$1$1 */ = 0;
            if (preset != EqualizerPreset.CUSTOM || selected == EqualizerPreset.CUSTOM) {
               boolean chosen = preset == selected;
               Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               int $this$dp$ivx = 7;
               int $i$f$getDpx = 0;
               var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var10000,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                     )
                  ),
                  chosen
                     ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.09F, 0.0F, 0.0F, 0.0F, 14, null
                     )
                     : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
                  null,
                  2,
                  null
               );
               boolean var10001 = preset != EqualizerPreset.CUSTOM;
               Object var10002 = null;
               Object var10003 = null;
               Object var10004 = null;
               ComposerKt.sourceInformationMarkerStart($composerx, 1783767280, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
               Composer var92 = $composerx;
               boolean invalid$iv = $composerx.changed(preset.ordinal());
               int $i$f$cache = 0;
               Object it$iv = var92.rememberedValue();
               int var46/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10005;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10005 = it$iv;
               } else {
                  Object var47 = null;
                  Object var48 = null;
                  Object var49 = null;
                  boolean var50 = var10001;
                  Modifier var51 = var10000;
                  int var52/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$PresetList$1$1$1 */ = 0;
                  Function0 var53 = DesktopEqualizerUiKt::PresetList$lambda$0$0$0$0;
                  var10000 = var51;
                  var10001 = var50;
                  var10002 = var49;
                  var10003 = var48;
                  var10004 = var47;
                  Object value$iv = var53;
                  var92.updateRememberedValue(value$iv);
                  var10005 = value$iv;
               }

               Function0 var88 = (Function0)var10005;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
                  var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var88, 14, null
               );
               $this$dp$ivx = 10;
               $i$f$getDpx = 0;
               float var108 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
               $this$dp$ivx = 7;
               $i$f$getDpx = 0;
               Modifier var91 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
                  var10000, var108, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               );
               Vertical var96 = Alignment.Companion.getCenterVertically();
               Composer var97 = $composerx;
               it$iv = 384;
               var46/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var97, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
               );
               Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
               MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var96, var97, 14 & it$iv >> 3 | 112 & it$iv >> 3);
               Modifier var101 = var91;
               MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
               Composer $composer$iv$ivx = var97;
               int $changed$iv$ivx = 112 & it$iv << 3;
               int $i$f$Layoutx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
               CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
               Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var101);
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
               int var67/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
               int var70/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
               int $changedxx = 6 | 112 & it$iv >> 6;
               Composer $composerxx = $composer$ivxx;
               RowScope $this$PresetList_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
               int var74/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$PresetList$1$1$2 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerxx, -885671104, "C588@25357L10,586@25268L310:DesktopEqualizerUi.kt#crriy5");
               String var75 = presetLabel(preset);
               TextStyle var76 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
               FontWeight var77 = chosen ? FontWeight.Companion.getSemiBold() : FontWeight.Companion.getNormal();
               long var78 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
               Modifier $i$f$getDpxx = RowScope.weight$default($this$PresetList_u24lambda_u240_u240_u241, Modifier.Companion, 1.0F, false, 2, null);
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var75, $i$f$getDpxx, var78, null, 0L, null, var77, null, 0L, null, null, 0L, 0, false, 0, 0, null, var76, $composerxx, 384, 0, 131000
               );
               if (chosen) {
                  $composerxx.startReplaceGroup(-885324742);
                  ComposerKt.sourceInformation($composerxx, "594@25629L86");
                  ImageVector var102 = BitChordIcons.INSTANCE.getCheck();
                  long var81 = DesktopAccentKt.getDesktopAccent();
                  var10000 = Modifier.Companion;
                  int $this$dp$ivxx = 14;
                  int $i$f$getDpxxx = 0;
                  Modifier var84 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
                  IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var102, null, var84, var81, $composerxx, 432, 0);
                  $composerxx.endReplaceGroup();
               } else {
                  $composerxx.startReplaceGroup(-885224240);
                  $composerxx.endReplaceGroup();
               }

               ComposerKt.sourceInformationMarkerEnd($composerxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
               $composer$iv$iv$ivx.endNode();
               ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
               ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
               ComposerKt.sourceInformationMarkerEnd(var97);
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

      ScopeUpdateScope var107 = $composer.endRestartGroup();
      if (var107 != null) {
         var107.updateScope(DesktopEqualizerUiKt::PresetList$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1969883931, startOffset = 26048, endOffset = 29749)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void BalanceControl(float balance, final Function1<? super Float, Unit> onChange, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1969883931);
      ComposerKt.sourceInformation($composer, "C(BalanceControl)N(balance,onChange)609@26130L29,610@26201L17,610@26164L3583:DesktopEqualizerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(balance) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onChange) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1969883931, $dirty, -1, "com.music.bitchord.desktop.BalanceControl (DesktopEqualizerUi.kt:608)");
         }

         final State latest$delegate = SnapshotStateKt.rememberUpdatedState(balance, $composer, 14 & $dirty);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         Modifier var74 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var74;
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
         ColumnScope $this$BalanceControl_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopEqualizerUiKt$BalanceControl$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 284460434, "C611@26231L614,622@26854L29,627@27037L1462,657@28511L1230,623@26892L2849:DesktopEqualizerUi.kt#crriy5"
         );
         Vertical invalid$iv = Alignment.Companion.getCenterVertically();
         Composer $i$f$cache = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$cache, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, invalid$iv, $i$f$cache, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier value$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $i$f$cache;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, value$iv);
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
         RowScope $this$BalanceControl_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$BalanceControl$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 1952294986, "C612@26371L10,612@26297L117,615@26532L10,613@26427L277,620@26792L10,620@26717L118:DesktopEqualizerUi.kt#crriy5"
         );
         String var62 = DesktopStrings.INSTANCE.get("equalizer_balance_left", "L");
         TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var64 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var62, null, var64, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384, 0, 131066
         );
         Locale var66 = Locale.ROOT;
         String var67 = "%.2f";
         Object[] var68 = new Object[]{balance};
         var68 = var68;
         String var111 = String.format(var66, var67, Arrays.copyOf(var68, var68.length));
         Intrinsics.checkNotNullExpressionValue(var111, "format(...)");
         var62 = var111;
         var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var64 = DesktopAppKt.getDesktopSecondary();
         int var109 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         Modifier var69 = RowScope.weight$default($this$BalanceControl_u24lambda_u241_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var62,
            var69,
            var64,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var109),
            0L,
            0,
            false,
            0,
            0,
            null,
            var63,
            $composerxx,
            384,
            0,
            130040
         );
         var62 = DesktopStrings.INSTANCE.get("equalizer_balance_right", "R");
         var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var64 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var62, null, var64, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($i$f$cache);
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 6;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float var88 = KNOB_RADIUS;
         int other$iv = 2;
         int var76/* $VF was: $i$f$times-u2uoSUM */ = 0;
         float var89 = Dp.constructor_impl/* $VF was: constructor-impl */(var88 * other$iv);
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         float var95 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         int var78/* $VF was: $i$f$plus-5rwHm24 */ = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */(var89 + var95));
         Function1 var10001 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composerx, -2069010095, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var96 = $composerx;
         boolean invalid$ivx = $composer.changed(latest$delegate) | ($dirty & 112) == 32;
         int $i$f$cachex = 0;
         $changed$ivxx = (int)var96.rememberedValue();
         $i$f$Row = 0;
         Object var10002;
         if (!invalid$ivx && $changed$ivxx != Composer.Companion.getEmpty()) {
            var10002 = $changed$ivxx;
         } else {
            Unit var70 = var10001;
            Modifier var71 = var10000;
            int var98/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$BalanceControl$1$2 */ = 0;
            PointerInputEventHandler var72 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = ForEachGestureKt.awaitEachGesture(
                     $this$pointerInput,
                     (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           Object L$2;
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                              Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              PointerInputChange down;
                              FloatRef last;
                              Iterator var9;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Continuation var10003 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.label = 1;
                                    Object var24 = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 2, null);
                                    if (var24 == var13) {
                                       return var13;
                                    }

                                    down = (PointerInputChange)var24;
                                    down.consume();
                                    last = new FloatRef();
                                    last.element = DesktopEqualizerUiKt.BalanceControl$lambda$0(latest$delegate);
                                    invokeSuspend$report($this$awaitEachGesture, last, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */());
                                    Continuation var29 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = last;
                                    this.label = 2;
                                    var24 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var29, 1, null);
                                    if (var24 == var13) {
                                       return var13;
                                    }

                                    PointerEvent var15 = (PointerEvent)var24;
                                    Iterable var19 = var15.getChanges();
                                    boolean var22 = false;
                                    var9 = var19.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    down.consume();
                                    last = new FloatRef();
                                    last.element = DesktopEqualizerUiKt.BalanceControl$lambda$0(latest$delegate);
                                    invokeSuspend$report($this$awaitEachGesture, last, onChange, down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */());
                                    Continuation var10002x = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.L$2 = last;
                                    this.label = 2;
                                    Object var10000x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002x, 1, null);
                                    if (var10000x == var13) {
                                       return var13;
                                    }

                                    PointerEvent var14 = (PointerEvent)var10000x;
                                    Iterable var18 = var14.getChanges();
                                    boolean var21 = false;
                                    var9 = var18.iterator();
                                    break;
                                 case 2:
                                    last = (FloatRef)this.L$2;
                                    down = (PointerInputChange)this.L$1;
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    boolean $i$f$firstOrNull = false;
                                    var9 = $this$firstOrNull$iv.iterator();
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              while (true) {
                                 while (true) {
                                    if (var9.hasNext()) {
                                       Object element$iv = var9.next();
                                       PointerInputChange it = (PointerInputChange)element$iv;
                                       int var12/* $VF was: $i$a$-firstOrNull-DesktopEqualizerUiKt$BalanceControl$1$2$1$1$change$1 */ = 0;
                                       if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                          it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                       )) {
                                          continue;
                                       }

                                       PointerInputChange var27 = (PointerInputChange)element$iv;
                                       if ((PointerInputChange)element$iv == null) {
                                          return Unit.INSTANCE;
                                       }

                                       PointerInputChange var17 = var27;
                                       if (!var17.getPressed()) {
                                          var17.consume();
                                          return Unit.INSTANCE;
                                       }

                                       if (PointerEventKt.positionChanged(var17)) {
                                          var17.consume();
                                          invokeSuspend$report(
                                             $this$awaitEachGesture, last, onChange, var17.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                          );
                                       }
                                       break;
                                    }

                                    PointerInputChange var26 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange change = var26;
                                    if (!change.getPressed()) {
                                       change.consume();
                                       return Unit.INSTANCE;
                                    }

                                    if (PointerEventKt.positionChanged(change)) {
                                       change.consume();
                                       invokeSuspend$report(
                                          $this$awaitEachGesture, last, onChange, change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */()
                                       );
                                    }
                                    break;
                                 }

                                 Continuation var30 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.L$2 = last;
                                 this.label = 2;
                                 Object var28 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var30, 1, null);
                                 if (var28 == var13) {
                                    return var13;
                                 }

                                 PointerEvent event = (PointerEvent)var28;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 int $i$f$firstOrNull = 0;
                                 var9 = $this$firstOrNull$iv.iterator();
                              }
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

                           private static final void invokeSuspend$report(
                              AwaitPointerEventScope $this$awaitEachGesture, FloatRef last, Function1<? super Float, Unit> $onChange, long offset
                           ) {
                              float inset = $this$awaitEachGesture.toPx_0680j_4/* $VF was: toPx-0680j_4 */(DesktopEqualizerUiKt.KNOB_RADIUS);
                              long var7/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $this$awaitEachGesture.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
                              int var9/* $VF was: $i$f$getWidth-impl */ = 0;
                              long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                              int $i$f$unpackInt1 = 0;
                              float usable = RangesKt.coerceAtLeast((int)(value$iv$iv >> 32) - inset * 2, 1.0F);
                              long var8/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = offset;
                              int var18/* $VF was: $i$f$getX-impl */ = 0;
                              long value$iv$ivx = var8/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                              int $i$f$unpackFloat1 = 0;
                              int bits$iv$iv$iv = (int)(value$iv$ivx >> 32);
                              int $i$f$floatFromBits = 0;
                              float raw = RangesKt.coerceIn((Float.intBitsToFloat(bits$iv$iv$iv) - inset) / usable, 0.0F, 1.0F) * 2.0F - 1.0F;
                              float snapped = Math.abs(raw) < 0.04F ? 0.0F : raw;
                              if (Math.abs(snapped - last.element) > 0.004F) {
                                 last.element = snapped;
                                 $onChange.invoke(snapped);
                              }
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }
            };
            var10000 = var71;
            var10001 = var70;
            Object value$ivx = var72;
            var96.updateRememberedValue(value$ivx);
            var10002 = value$ivx;
         }

         PointerInputEventHandler var90 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var10000 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var90);
         ComposerKt.sourceInformationMarkerStart($composerx, -2068963159, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var97 = $composerx;
         boolean invalid$ivxx = ($dirty & 14) == 4;
         int $i$f$cachexx = 0;
         $changed$ivxx = (int)var97.rememberedValue();
         $i$f$Row = 0;
         if (!invalid$ivxx && $changed$ivxx != Composer.Companion.getEmpty()) {
            var10001 = $changed$ivxx;
         } else {
            Modifier var110 = var10000;
            int var99/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$BalanceControl$1$3 */ = 0;
            var10001 = DesktopEqualizerUiKt::BalanceControl$lambda$1$2$0;
            var10000 = var110;
            Object value$ivx = var10001;
            var97.updateRememberedValue(value$ivx);
            var10001 = (Function1)value$ivx;
         }

         Function1 var91 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         CanvasKt.Canvas(var10000, var91, $composerx, 0);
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
         var116.updateScope(DesktopEqualizerUiKt::BalanceControl$lambda$2);
      }
   }

   private static final float snapGain(float raw, float range) {
      return Math.abs(raw) < 0.6F ? 0.0F : RangesKt.coerceIn(MathKt.roundToInt(raw * 2.0F) / 2.0F, -range, range);
   }

   private static final String formatGain(float value) {
      return Math.abs(value) < 0.05F ? "0" : (value > 0.0F ? "+" + trimGain(value) : trimGain(value));
   }

   private static final String trimGain(float value) {
      String var10000;
      if (Math.abs(value - MathKt.roundToInt(value)) < 0.05F) {
         var10000 = String.valueOf(MathKt.roundToInt(value));
      } else {
         Locale var1 = Locale.ROOT;
         String var2 = "%.1f";
         Object[] var3 = new Object[]{value};
         var3 = var3;
         var10000 = String.format(var1, var2, Arrays.copyOf(var3, var3.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private static final String formatFrequency(float hz) {
      String var10000;
      if (hz < 1000.0F) {
         var10000 = String.valueOf(MathKt.roundToInt(hz));
      } else if (hz % 1000.0F == 0.0F) {
         var10000 = MathKt.roundToInt(hz / 1000.0F) + "k";
      } else {
         Locale var1 = Locale.ROOT;
         String var2 = "%.1fk";
         Object[] var3 = new Object[]{hz / 1000.0F};
         var3 = var3;
         var10000 = String.format(var1, var2, Arrays.copyOf(var3, var3.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private static final String presetLabel(EqualizerPreset preset) {
      return switch (preset) {
         case FLAT -> DesktopStrings.INSTANCE.get("eq_preset_flat", "Flat");
         case ACOUSTIC -> DesktopStrings.INSTANCE.get("eq_preset_acoustic", "Acoustic");
         case BASS_BOOST -> DesktopStrings.INSTANCE.get("eq_preset_bass_boost", "Bass boost");
         case BASS_CUT -> DesktopStrings.INSTANCE.get("eq_preset_bass_cut", "Bass cut");
         case VOCAL -> DesktopStrings.INSTANCE.get("eq_preset_vocal", "Vocal");
         case TREBLE_BOOST -> DesktopStrings.INSTANCE.get("eq_preset_treble_boost", "Treble boost");
         case TREBLE_CUT -> DesktopStrings.INSTANCE.get("eq_preset_treble_cut", "Treble cut");
         case LOUDNESS -> DesktopStrings.INSTANCE.get("eq_preset_loudness", "Loudness");
         case SPOKEN_WORD -> DesktopStrings.INSTANCE.get("eq_preset_spoken_word", "Spoken word");
         case ELECTRONIC -> DesktopStrings.INSTANCE.get("eq_preset_electronic", "Electronic");
         case ROCK -> DesktopStrings.INSTANCE.get("eq_preset_rock", "Rock");
         case HIP_HOP -> DesktopStrings.INSTANCE.get("eq_preset_hip_hop", "Hip-hop");
         case JAZZ -> DesktopStrings.INSTANCE.get("eq_preset_jazz", "Jazz");
         case CLASSICAL -> DesktopStrings.INSTANCE.get("eq_preset_classical", "Classical");
         case SMALL_SPEAKERS -> DesktopStrings.INSTANCE.get("eq_preset_small_speakers", "Small speakers");
         case LATE_NIGHT -> DesktopStrings.INSTANCE.get("eq_preset_late_night", "Late night");
         case CUSTOM -> DesktopStrings.INSTANCE.get("eq_preset_custom", "Custom");
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final Unit DesktopEqualizerDialog$lambda$5$2$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(DesktopEqualizerDialog$lambda$5$1($alpha$delegate));
      return Unit.INSTANCE;
   }

   private static final float DesktopEqualizerDialog$lambda$5$1(State<Float> $alpha$delegate) {
      State $this$getValue$iv = $alpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean DesktopEqualizerDialog$lambda$0(State<Boolean> $enabled$delegate) {
      State $this$getValue$iv = $enabled$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final DesktopEqualizerMode DesktopEqualizerDialog$lambda$1(State<? extends DesktopEqualizerMode> $mode$delegate) {
      State $this$getValue$iv = $mode$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopEqualizerMode)$this$getValue$iv.getValue();
   }

   private static final float DesktopEqualizerDialog$lambda$2(State<Float> $balance$delegate) {
      State $this$getValue$iv = $balance$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean DesktopEqualizerDialog$lambda$3(State<Boolean> $limiter$delegate) {
      State $this$getValue$iv = $limiter$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopEqualizerDialog$lambda$4(State<Boolean> $vocalRemoval$delegate) {
      State $this$getValue$iv = $vocalRemoval$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = 264753242, startOffset = 3964, endOffset = 8802)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopEqualizerDialog$lambda$5(
      State $enabled$delegate,
      State $mode$delegate,
      State $balance$delegate,
      State $limiter$delegate,
      State $vocalRemoval$delegate,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer,
         "C85@4031L17,85@4056L17,84@3974L937,109@5125L75,112@5269L22,114@5395L34,115@5463L21,110@5209L3331,186@8599L17,186@8550L246:DesktopEqualizerUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(264753242, $dirty, -1, "com.music.bitchord.desktop.DesktopEqualizerDialog.<anonymous> (DesktopEqualizerUi.kt:84)");
         }

         Modifier alpha$delegate = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float modifier$iv = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $i$f$getDp = 18;
         int $i$f$getDpx = 0;
         float var98 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp), $composer, 6
         );
         $i$f$getDpx = 18;
         int $i$f$getDpxx = 0;
         float var108 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var115 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         alpha$delegate = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(alpha$delegate, modifier$iv, var108, var98, var115);
         Vertical var99 = Alignment.Companion.getCenterVertically();
         Composer var109 = $composer;
         int $i$f$cache = 384;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var109, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var99, var109, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         Modifier measurePolicy$ivx = alpha$delegate;
         Object value$iv = measurePolicy$iv;
         Composer measurePolicy$iv$iv = var109;
         int $composer$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            measurePolicy$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(measurePolicy$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = measurePolicy$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(measurePolicy$iv$iv, measurePolicy$ivx);
         Function0 materialized$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer factory$iv$iv$iv = measurePolicy$iv$iv;
         int $composer$iv$iv$iv = 6 | 896 & $composer$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            factory$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!(factory$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         factory$iv$iv$iv.startReusableNode();
         if (factory$iv$iv$iv.getInserting()) {
            factory$iv$iv$iv.createNode(materialized$iv$ivx);
         } else {
            factory$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(factory$iv$iv$iv);
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 14 & $composer$iv$iv$iv >> 6;
         Composer $composer$iv = factory$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 6 | 112 & $i$f$cache >> 6;
         Composer $changedx = $composer$iv;
         RowScope $this$DesktopEqualizerDialog_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($changedx, -947486692, "C88@4188L524,102@4802L36,103@4865L21,100@4725L176:DesktopEqualizerUi.kt#crriy5");
         Modifier var38 = RowScope.weight$default($this$DesktopEqualizerDialog_u24lambda_u245_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $this$dp$ivx = $changedx;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$dp$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $this$dp$ivx, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier measurePolicy$ivxxx = var38;
         Object value$ivx = measurePolicy$ivxx;
         Composer modifier$iv$iv = $this$dp$ivx;
         int measurePolicy$iv$ivx = 112 & $changed$iv << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            modifier$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(modifier$iv$iv, 0));
         CompositionLocalMap localMap$iv$ivx = modifier$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(modifier$iv$iv, measurePolicy$ivxxx);
         Function0 $changed$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $i$f$Layoutxx = modifier$iv$iv;
         int compositeKeyHash$iv$ivxx = 6 | 896 & measurePolicy$iv$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart($i$f$Layoutxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!($i$f$Layoutxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $i$f$Layoutxx.startReusableNode();
         if ($i$f$Layoutxx.getInserting()) {
            $i$f$Layoutxx.createNode($changed$iv$iv);
         } else {
            $i$f$Layoutxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($i$f$Layoutxx);
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)value$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $composer$iv$iv$ivx = 14 & compositeKeyHash$iv$ivxx >> 6;
         Composer $composer$ivx = $i$f$Layoutxx;
         int var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $this$Layout_u24lambda_u240$iv$ivxx = 6 | 112 & $changed$iv >> 6;
         Composer var63 = $composer$ivx;
         ColumnScope $this$DesktopEqualizerDialog_u24lambda_u245_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Column-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var63, -1601980865, "C91@4344L10,89@4234L191,96@4613L10,94@4442L256:DesktopEqualizerUi.kt#crriy5");
         String var66 = DesktopStrings.INSTANCE.get("equalizer", "Equalizer");
         TextStyle $changedxx = MaterialTheme.INSTANCE.getTypography(var63, MaterialTheme.$stable).getTitleLarge();
         long $composerx = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var66, null, $composerx, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $changedxx, var63, 384, 0, 131066
         );
         var66 = DesktopStrings.INSTANCE.get("equalizer_footer", "Shapes the sound inside BitChord, before it reaches the system.");
         $changedxx = MaterialTheme.INSTANCE.getTypography(var63, MaterialTheme.$stable).getBodySmall();
         $composerx = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var66, null, $composerx, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $changedxx, var63, 384, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd(var63);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $i$f$Layoutxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($i$f$Layoutxx);
         ComposerKt.sourceInformationMarkerEnd(modifier$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($this$dp$ivx);
         boolean var10000 = DesktopEqualizerDialog$lambda$0($enabled$delegate);
         DesktopEqualizerSettings var179 = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($changedx, 2047664866, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var216 = $changedx;
         boolean invalid$iv = $changedx.changedInstance(var179);
         $changed$iv = 0;
         $i$f$Column = (int)var216.rememberedValue();
         int var222/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10001;
         if (!invalid$iv && $i$f$Column != Composer.Companion.getEmpty()) {
            var10001 = $i$f$Column;
         } else {
            boolean var70 = var10000;
            int var229/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$1$2 */ = 0;
            KFunction $this$dp$ivxx = new Function1<Boolean, Unit>(var179) {
               public final void invoke(boolean p0) {
                  ((DesktopEqualizerSettings)this.receiver).setEnabled(p0);
               }
            };
            var10000 = var70;
            value$ivx = $this$dp$ivxx;
            var216.updateRememberedValue(value$ivx);
            var10001 = value$ivx;
         }

         KFunction var211 = (KFunction)var10001;
         ComposerKt.sourceInformationMarkerEnd($changedx);
         SwitchKt.Switch(
            var10000, (Function1<? super Boolean, Unit>)var211, null, null, false, DesktopAppKt.desktopSwitchColors($changedx, 0), null, $changedx, 0, 92
         );
         ComposerKt.sourceInformationMarkerEnd($changedx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         factory$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd(factory$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(measurePolicy$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var109);
         State alpha$delegatex = AnimateAsStateKt.animateFloatAsState(
            DesktopEqualizerDialog$lambda$0($enabled$delegate) ? 1.0F : 0.38F, null, 0.0F, "equalizerEnabled", null, $composer, 3072, 22
         );
         Modifier var314 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composer, 1024836880, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var100 = $composer;
         boolean invalid$ivx = $composer.changed(alpha$delegatex);
         $i$f$cache = 0;
         $i$f$getDpxx = (int)var100.rememberedValue();
         $i$f$getDpxxx = 0;
         if (!invalid$ivx && $i$f$getDpxx != Composer.Companion.getEmpty()) {
            var10001 = $i$f$getDpxx;
         } else {
            Modifier var84 = var314;
            int var132/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$2 */ = 0;
            Function1 var85 = DesktopEqualizerUiKt::DesktopEqualizerDialog$lambda$5$2$0;
            var314 = var84;
            value$iv = var85;
            var100.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function1 var91 = (Function1)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var315 = GraphicsLayerModifierKt.graphicsLayer(var314, var91);
         Modifier var330;
         if (DesktopEqualizerDialog$lambda$0($enabled$delegate)) {
            $composer.startReplaceGroup(1024838722);
            $composer.endReplaceGroup();
            var330 = Modifier.Companion;
         } else {
            $composer.startReplaceGroup(1024839471);
            ComposerKt.sourceInformation($composer, "113@5369L2");
            var330 = Modifier.Companion;
            Unit var10002 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1024840060, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
            Composer var111 = $composer;
            boolean invalid$ivxx = false;
            $i$f$getDpxx = 0;
            $i$f$getDpxxx = (int)var111.rememberedValue();
            int var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10003;
            if ($i$f$getDpxxx == Composer.Companion.getEmpty()) {
               Unit var86 = var10002;
               Modifier var313 = var330;
               Modifier var312 = var315;
               value$iv = 0;
               PointerInputEventHandler var87 = <unrepresentable>.INSTANCE;
               var315 = var312;
               var330 = var313;
               var10002 = var86;
               value$iv = var87;
               var111.updateRememberedValue(value$iv);
               var10003 = value$iv;
            } else {
               var10003 = $i$f$getDpxxx;
            }

            PointerInputEventHandler var101 = (PointerInputEventHandler)var10003;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier var92 = SuspendingPointerInputFilterKt.pointerInput(var330, var10002, var101);
            $composer.endReplaceGroup();
            var330 = var92;
         }

         Modifier var316 = var315.then(var330);
         int $this$dp$ivxx = 520;
         $this$dp$iv = 0;
         Modifier var94 = ScrollKt.verticalScroll$default(
            var316.then(
               DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
                  $this$DesktopDialogPanel, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, false, $composer, 48 | 14 & $dirty, 6
               )
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         Composer var119 = $composer;
         int $changed$ivx = 0;
         $i$f$getDpxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var119, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxxxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var119, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         value$iv = var94;
         MeasurePolicy var141 = measurePolicy$ivxxxx;
         Composer var143 = var119;
         $i$f$Layout = 112 & $changed$ivx << 3;
         compositeKeyHash$iv$iv = 0;
         ComposerKt.sourceInformationMarkerStart(var143, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var143, 0));
         CompositionLocalMap localMap$iv$ivxx = var143.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(var143, (Modifier)value$iv);
         Function0 var155 = ComposeUiNode.Companion.getConstructor();
         Composer var157 = var143;
         $i$f$ReusableComposeNode = 6 | 896 & $i$f$Layout << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(var157, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var157.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var157.startReusableNode();
         if (var157.getInserting()) {
            var157.createNode(var155);
         } else {
            var157.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var157);
         var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, var141, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int var167 = 14 & $i$f$ReusableComposeNode >> 6;
         Composer $composer$ivxx = var157;
         var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int var173 = 6 | 112 & $changed$ivx >> 6;
         Composer var175 = $composer$ivxx;
         ColumnScope $this$DesktopEqualizerDialog_u24lambda_u245_u244 = ColumnScopeInstance.INSTANCE;
         int var180/* $VF was: $i$a$-Column-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var175,
            -1425181816,
            "C117@5511L30,118@5569L33,118@5554L49,125@5778L60,126@5875L36,126@5851L61,129@6090L10,131@6211L17,127@5925L336,134@6275L65,138@6461L17,135@6353L1034,159@7401L64,163@7586L17,160@7478L1010,183@8501L29:DesktopEqualizerUi.kt#crriy5"
         );
         Modifier var317 = Modifier.Companion;
         int $this$dp$ivxxx = 14;
         $changed$iv = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var317, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), var175, 6
         );
         DesktopEqualizerMode var318 = DesktopEqualizerDialog$lambda$1($mode$delegate);
         DesktopEqualizerSettings var184 = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(var175, -2124184719, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var207 = var175;
         boolean invalid$ivxx = var175.changedInstance(var184);
         int $i$f$cachex = 0;
         measurePolicy$ivxx = (MeasurePolicy)var207.rememberedValue();
         int var230/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var333;
         if (!invalid$ivxx && measurePolicy$ivxx != Composer.Companion.getEmpty()) {
            var333 = measurePolicy$ivxx;
         } else {
            value$ivx = var318;
            int var239/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$1 */ = 0;
            var333 = new Function1<DesktopEqualizerMode, Unit>(var184) {
               public final void invoke(DesktopEqualizerMode p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopEqualizerSettings)this.receiver).setMode(p0);
               }
            };
            var318 = (DesktopEqualizerMode)value$ivx;
            Object value$ivxx = var333;
            var207.updateRememberedValue(value$ivxx);
            var333 = (KFunction)value$ivxx;
         }

         KFunction var196 = var333;
         ComposerKt.sourceInformationMarkerEnd(var175);
         ModeTabs(var318, (Function1<? super DesktopEqualizerMode, Unit>)var196, var175, 0);
         switch (DesktopEqualizerDialog$lambda$1($mode$delegate)) {
            case DYNAMIC:
               var175.startReplaceGroup(-2124181220);
               ComposerKt.sourceInformation(var175, "121@5679L12");
               DynamicTab(var175, 0);
               var175.endReplaceGroup();
               break;
            case MANUAL:
               var175.startReplaceGroup(-2124179301);
               ComposerKt.sourceInformation(var175, "122@5739L11");
               ManualTab(var175, 0);
               var175.endReplaceGroup();
               break;
            default:
               var175.startReplaceGroup(-2124183069);
               var175.endReplaceGroup();
               throw new NoWhenBranchMatchedException();
         }

         SectionLabel(DesktopStrings.INSTANCE.get("equalizer_balance", "Balance"), var175, 0);
         float var319 = DesktopEqualizerDialog$lambda$2($balance$delegate);
         DesktopEqualizerSettings var185 = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(var175, -2124174924, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer var208 = var175;
         boolean invalid$ivxxx = var175.changedInstance(var185);
         int $i$f$cachexx = 0;
         measurePolicy$ivxx = (MeasurePolicy)var208.rememberedValue();
         int var231/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxxx && measurePolicy$ivxx != Composer.Companion.getEmpty()) {
            var333 = measurePolicy$ivxx;
         } else {
            float var238 = var319;
            int var240/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$2 */ = 0;
            KFunction var247 = new Function1<Float, Unit>(var185) {
               public final void invoke(float p0) {
                  ((DesktopEqualizerSettings)this.receiver).setBalance(p0);
               }
            };
            var319 = var238;
            Object value$ivxx = var247;
            var208.updateRememberedValue(value$ivxx);
            var333 = (KFunction)value$ivxx;
         }

         KFunction var197 = var333;
         ComposerKt.sourceInformationMarkerEnd(var175);
         BalanceControl(var319, (Function1<? super Float, Unit>)var197, var175, 0);
         String var186 = DesktopStrings.INSTANCE.get("equalizer_balance_footer", "Shifts the sound towards one ear by quietening the other.");
         TextStyle var198 = MaterialTheme.INSTANCE.getTypography(var175, MaterialTheme.$stable).getBodySmall();
         long var248 = DesktopAppKt.getDesktopSecondary();
         Modifier var320 = Modifier.Companion;
         int $this$dp$ivxxxx = 22;
         int $i$f$getDpxxxx = 0;
         float var335 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx), var175, 6
         );
         int $this$dp$ivxxxxx = 6;
         int $i$f$getDpxxxxx = 0;
         Modifier var219 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var320, var335, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var186, var219, var248, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var198, var175, 384, 0, 131064
         );
         SectionLabel(DesktopStrings.INSTANCE.get("equalizer_limiter", "Peak limiter"), var175, 0);
         Modifier var321 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxxx = 22;
         $changed$iv = 0;
         float var336 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), var175, 6
         );
         int $this$dp$ivxxxxxxx = 2;
         $changed$iv = 0;
         Modifier var189 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var321, var336, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)
         );
         Vertical var209 = Alignment.Companion.getCenterVertically();
         Composer var214 = var175;
         short var220 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var214, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxxxxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var209, var214, 14 & var220 >> 3 | 112 & var220 >> 3);
         Modifier var241 = var189;
         MeasurePolicy var245 = measurePolicy$ivxxxxx;
         Composer var249 = var214;
         int var251 = 112 & var220 << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var249, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var249, 0));
         CompositionLocalMap localMap$iv$ivxxx = var249.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxx = ComposedModifierKt.materializeModifier(var249, var241);
         Function0 var261 = ComposeUiNode.Companion.getConstructor();
         Composer var263 = var249;
         int var265 = 6 | 896 & var251 << 6;
         var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var263, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var263.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var263.startReusableNode();
         if (var263.getInserting()) {
            var263.createNode(var261);
         } else {
            var263.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var263);
         int var271/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, var245, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxxx, ComposeUiNode.Companion.getSetModifier());
         int var273 = 14 & var265 >> 6;
         Composer $composer$ivxxx = var263;
         int var278/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var281 = 6 | 112 & var220 >> 6;
         Composer var284 = $composer$ivxxx;
         RowScope $this$DesktopEqualizerDialog_u24lambda_u245_u244_u242 = RowScopeInstance.INSTANCE;
         int var287/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var284, -1953122332, "C147@6977L10,141@6594L520,151@7131L29,154@7262L40,155@7333L21,152@7177L196:DesktopEqualizerUi.kt#crriy5"
         );
         String var289 = DesktopStrings.INSTANCE
            .get(
               "equalizer_limiter_footer",
               "Lets a boost stay a boost, catching the peaks instead of turning everything down. Off, the whole curve is quietly lowered to leave the boost room, as on the phone."
            );
         TextStyle $i$f$getDpxxxxxx = MaterialTheme.INSTANCE.getTypography(var284, MaterialTheme.$stable).getBodySmall();
         long var73 = DesktopAppKt.getDesktopSecondary();
         Modifier $i$f$cachexxx = RowScope.weight$default($this$DesktopEqualizerDialog_u24lambda_u245_u244_u242, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var289, $i$f$cachexxx, var73, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$getDpxxxxxx, var284, 384, 0, 131064
         );
         Modifier var322 = Modifier.Companion;
         int $this$dp$ivxxxxxxxx = 14;
         int $i$f$getDpxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var322, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)), var284, 6
         );
         var10000 = DesktopEqualizerDialog$lambda$3($limiter$delegate);
         DesktopEqualizerSettings var291 = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(var284, 1322490012, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         Composer $this$cache$iv = var284;
         boolean invalid$ivxxxx = var284.changedInstance(var291);
         int $i$f$cachexxxx = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var79/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxxxx && it$iv != Composer.Companion.getEmpty()) {
            var333 = (KFunction)it$iv;
         } else {
            boolean var80 = var10000;
            int var81/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$3$1 */ = 0;
            KFunction var82 = new Function1<Boolean, Unit>(var291) {
               public final void invoke(boolean p0) {
                  ((DesktopEqualizerSettings)this.receiver).setPeakLimiter(p0);
               }
            };
            var10000 = var80;
            Object value$ivxx = var82;
            $this$cache$iv.updateRememberedValue(value$ivxx);
            var333 = (KFunction)value$ivxx;
         }

         KFunction var296 = var333;
         ComposerKt.sourceInformationMarkerEnd(var284);
         SwitchKt.Switch(
            var10000, (Function1<? super Boolean, Unit>)var296, null, null, false, DesktopAppKt.desktopSwitchColors(var284, 0), null, var284, 0, 92
         );
         ComposerKt.sourceInformationMarkerEnd(var284);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var263.endNode();
         ComposerKt.sourceInformationMarkerEnd(var263);
         ComposerKt.sourceInformationMarkerEnd(var249);
         ComposerKt.sourceInformationMarkerEnd(var214);
         SectionLabel(DesktopStrings.INSTANCE.get("d_vocal_remover", "Vocal remover"), var175, 0);
         Modifier var324 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxxxxxx = 22;
         $changed$iv = 0;
         float var338 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxx), var175, 6
         );
         int $this$dp$ivxxxxxxxxxx = 2;
         $changed$iv = 0;
         Modifier var192 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var324, var338, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxx)
         );
         Vertical var210 = Alignment.Companion.getCenterVertically();
         Composer var215 = var175;
         short var221 = 384;
         int $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var215, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivxx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxxxxxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivxx, var210, var215, 14 & var221 >> 3 | 112 & var221 >> 3);
         Modifier var242 = var192;
         MeasurePolicy var246 = measurePolicy$ivxxxxxx;
         Composer var250 = var215;
         int var252 = 112 & var221 << 3;
         int $i$f$Layoutxxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var250, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var250, 0));
         CompositionLocalMap localMap$iv$ivxxxx = var250.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier(var250, var242);
         Function0 var262 = ComposeUiNode.Companion.getConstructor();
         Composer var264 = var250;
         int var266 = 6 | 896 & var252 << 6;
         var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var264, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var264.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var264.startReusableNode();
         if (var264.getInserting()) {
            var264.createNode(var262);
         } else {
            var264.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var264);
         int var272/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, var246, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier());
         int var274 = 14 & var266 >> 6;
         Composer $composer$ivxxxx = var264;
         int var279/* $VF was: $i$a$-Layout-RowKt$Row$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var282 = 6 | 112 & var221 >> 6;
         Composer var285 = $composer$ivxxxx;
         $this$DesktopEqualizerDialog_u24lambda_u245_u244_u242 = RowScopeInstance.INSTANCE;
         var287/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var285, 1075254309, "C172@8072L10,166@7719L490,176@8226L29,179@8362L41,180@8434L21,177@8272L202:DesktopEqualizerUi.kt#crriy5"
         );
         var289 = DesktopStrings.INSTANCE
            .get(
               "d_vocal_remover_footer",
               "Cancels the centre of the stereo field, where a lead vocal usually sits. Bass and kick are often centred too, so they thin out with it."
            );
         $i$f$getDpxxxxxx = MaterialTheme.INSTANCE.getTypography(var285, MaterialTheme.$stable).getBodySmall();
         var73 = DesktopAppKt.getDesktopSecondary();
         $i$f$cachexxx = RowScope.weight$default($this$DesktopEqualizerDialog_u24lambda_u245_u244_u242, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var289, $i$f$cachexxx, var73, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$getDpxxxxxx, var285, 384, 0, 131064
         );
         Modifier var325 = Modifier.Companion;
         int $this$dp$ivxxxxxxxxxxx = 14;
         int $i$f$getDpxxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var325, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxx)), var285, 6
         );
         var10000 = DesktopEqualizerDialog$lambda$4($vocalRemoval$delegate);
         DesktopEqualizerSettings var294 = DesktopEqualizerSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(var285, -796578508, "CC(remember):DesktopEqualizerUi.kt#9igjgp");
         $this$cache$iv = var285;
         invalid$ivxxxx = var285.changedInstance(var294);
         int $i$f$cachexxxxx = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var79/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxxxx && it$iv != Composer.Companion.getEmpty()) {
            var333 = (KFunction)it$iv;
         } else {
            boolean var308 = var10000;
            int var309/* $VF was: $i$a$-cache-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$4$4$1 */ = 0;
            KFunction var310 = new Function1<Boolean, Unit>(var294) {
               public final void invoke(boolean p0) {
                  ((DesktopEqualizerSettings)this.receiver).setVocalRemoval(p0);
               }
            };
            var10000 = var308;
            Object value$ivxx = var310;
            $this$cache$iv.updateRememberedValue(value$ivxx);
            var333 = (KFunction)value$ivxx;
         }

         KFunction var299 = var333;
         ComposerKt.sourceInformationMarkerEnd(var285);
         SwitchKt.Switch(
            var10000, (Function1<? super Boolean, Unit>)var299, null, null, false, DesktopAppKt.desktopSwitchColors(var285, 0), null, var285, 0, 92
         );
         ComposerKt.sourceInformationMarkerEnd(var285);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         var264.endNode();
         ComposerKt.sourceInformationMarkerEnd(var264);
         ComposerKt.sourceInformationMarkerEnd(var250);
         ComposerKt.sourceInformationMarkerEnd(var215);
         Modifier var327 = Modifier.Companion;
         int $this$dp$ivxxxxxxxxxxxx = 8;
         $changed$iv = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var327, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxxx)), var175, 6
         );
         ComposerKt.sourceInformationMarkerEnd(var175);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var157.endNode();
         ComposerKt.sourceInformationMarkerEnd(var157);
         ComposerKt.sourceInformationMarkerEnd(var143);
         ComposerKt.sourceInformationMarkerEnd(var119);
         Modifier var328 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxxxxxxxxxx = 20;
         $this$dp$iv = 0;
         float var340 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxxxx), $composer, 6
         );
         int $this$dp$ivxxxxxxxxxxxxxx = 14;
         $this$dp$iv = 0;
         Modifier var97 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var328, var340, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxxxxx)
         );
         Composer var120 = $composer;
         $changed$ivx = 0;
         $i$f$getDpxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var120, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivxxx = Arrangement.INSTANCE.getStart();
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivxxxxxxx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivxxx, verticalAlignment$iv, var120, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         value$iv = var97;
         MeasurePolicy var142 = measurePolicy$ivxxxxxxx;
         Composer var144 = var120;
         $i$f$Layout = 112 & $changed$ivx << 3;
         compositeKeyHash$iv$iv = 0;
         ComposerKt.sourceInformationMarkerStart(var144, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var144, 0));
         CompositionLocalMap localMap$iv$ivxxxxx = var144.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxxxx = ComposedModifierKt.materializeModifier(var144, (Modifier)value$iv);
         Function0 var156 = ComposeUiNode.Companion.getConstructor();
         Composer var158 = var144;
         $i$f$ReusableComposeNode = 6 | 896 & $i$f$Layout << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(var158, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var158.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var158.startReusableNode();
         if (var158.getInserting()) {
            var158.createNode(var156);
         } else {
            var158.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var158);
         var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxxx, var142, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxxx, materialized$iv$ivxxxxxx, ComposeUiNode.Companion.getSetModifier());
         int var168 = 14 & $i$f$ReusableComposeNode >> 6;
         Composer $composer$ivxxxxx = var158;
         var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var174 = 6 | 112 & $changed$ivx >> 6;
         Composer var176 = $composer$ivxxxxx;
         RowScope $this$DesktopEqualizerDialog_u24lambda_u245_u245 = RowScopeInstance.INSTANCE;
         int var181/* $VF was: $i$a$-Row-DesktopEqualizerUiKt$DesktopEqualizerDialog$1$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var176, 529460167, "C187@8651L27,188@8691L95:DesktopEqualizerUi.kt#crriy5");
         SpacerKt.Spacer(RowScope.weight$default($this$DesktopEqualizerDialog_u24lambda_u245_u245, Modifier.Companion, 1.0F, false, 2, null), var176, 0);
         ButtonKt.TextButton(
            $onDismiss,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopEqualizerUiKt.INSTANCE.getLambda$_1658352846$desktopApp/* $VF was: getLambda$-1658352846$desktopApp */(),
            var176,
            805306368,
            510
         );
         ComposerKt.sourceInformationMarkerEnd(var176);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         var158.endNode();
         ComposerKt.sourceInformationMarkerEnd(var158);
         ComposerKt.sourceInformationMarkerEnd(var144);
         ComposerKt.sourceInformationMarkerEnd(var120);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopEqualizerDialog$lambda$6(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopEqualizerDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ModeTabs$lambda$0$0$0$0(Function1 $onSelect, DesktopEqualizerMode $option) {
      $onSelect.invoke($option);
      return Unit.INSTANCE;
   }

   private static final Unit ModeTabs$lambda$1(DesktopEqualizerMode $mode, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
      ModeTabs($mode, $onSelect, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit SectionLabel$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
      SectionLabel($text, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DynamicTab$lambda$5$0$0() {
      DesktopEqualizerSettings.INSTANCE.setFocused(false);
      return Unit.INSTANCE;
   }

   private static final Unit DynamicTab$lambda$5$1$0() {
      DesktopEqualizerSettings.INSTANCE.setFocused(true);
      return Unit.INSTANCE;
   }

   private static final int DynamicTab$lambda$0(State<Integer> $x$delegate) {
      State $this$getValue$iv = $x$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final int DynamicTab$lambda$1(State<Integer> $y$delegate) {
      State $this$getValue$iv = $y$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final boolean DynamicTab$lambda$2(State<Boolean> $focused$delegate) {
      State $this$getValue$iv = $focused$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DynamicTab$lambda$6(int $$changed, Composer $composer, int $force) {
      DynamicTab($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit Readout$lambda$1(String $label, int $value, int $$changed, Composer $composer, int $force) {
      Readout($label, $value, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit WidthChoice$lambda$1(String $label, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      WidthChoice($label, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit TonePad$lambda$5$0(int $steps, State $animatedX$delegate, State $animatedY$delegate, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float inset = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(PUCK_RADIUS);
      long var6/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var8/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var6/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float usableWidth = Float.intBitsToFloat(bits$iv$iv$iv) - inset * 2;
      long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var25/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      float usableHeight = Float.intBitsToFloat($i$f$floatFromBits) - inset * 2;
      int columns = $steps * 2;
      var8/* $VF was: $i$f$getWidth-impl */ = 0;
      if (var8/* $VF was: $i$f$getWidth-impl */ <= columns) {
         while (true) {
            int row = 0;
            if (row <= columns) {
               while (true) {
                  boolean onAxis = var8/* $VF was: $i$f$getWidth-impl */ == $steps || row == $steps;
                  long var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), onAxis ? 0.45F : 0.22F, 0.0F, 0.0F, 0.0F, 14, null
                  );
                  float var10002 = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(DOT_RADIUS);
                  float var30 = inset + usableWidth * var8/* $VF was: $i$f$getWidth-impl */ / columns;
                  float var34 = inset + usableHeight * row / columns;
                  $i$f$floatFromBits = 0;
                  float var40 = var30;
                  float val2$iv$iv = var34;
                  int $i$f$packFloats = 0;
                  long v1$iv$iv = Float.floatToRawIntBits(var40);
                  long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                  DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
                     $this$Canvas,
                     var10001,
                     var10002,
                     Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
                     0.0F,
                     null,
                     null,
                     0,
                     120,
                     null
                  );
                  if (row == columns) {
                     break;
                  }

                  row++;
               }
            }

            if (var8/* $VF was: $i$f$getWidth-impl */ == columns) {
               break;
            }

            var8/* $VF was: $i$f$getWidth-impl */++;
         }
      }

      float var28 = inset + usableWidth * (TonePad$lambda$2($animatedX$delegate) + $steps) / columns;
      float var31 = inset + usableHeight * ($steps - TonePad$lambda$3($animatedY$delegate)) / columns;
      bits$iv$iv$iv = 0;
      float var38 = var28;
      float val2$iv$iv = var31;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var38);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long centre = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);

      for (int ring = 3; 0 < ring; ring--) {
         long var48 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.16F / ring, 0.0F, 0.0F, 0.0F, 14, null
         );
         float var49 = inset + ring * 2.0F;
         long var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = centre;
         $i$f$floatFromBits = 0;
         long value$iv$ivxx = var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
         int $i$f$unpackFloat2 = 0;
         int bits$iv$iv$ivx = (int)(value$iv$ivxx & 4294967295L);
         int $i$f$floatFromBitsxx = 0;
         DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
            $this$Canvas,
            var48,
            var49,
            Offset.copy_dBAh8RU$default/* $VF was: copy-dBAh8RU$default */(centre, 0.0F, Float.intBitsToFloat(bits$iv$iv$ivx) + ring, 1, null),
            0.0F,
            null,
            null,
            0,
            120,
            null
         );
      }

      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas, Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), inset, centre, 0.0F, null, null, 0, 120, null
      );
      return Unit.INSTANCE;
   }

   private static final int TonePad$lambda$0(State<Integer> $latestX$delegate) {
      State $this$getValue$iv = $latestX$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final int TonePad$lambda$1(State<Integer> $latestY$delegate) {
      State $this$getValue$iv = $latestY$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final float TonePad$lambda$2(State<Float> $animatedX$delegate) {
      State $this$getValue$iv = $animatedX$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float TonePad$lambda$3(State<Float> $animatedY$delegate) {
      State $this$getValue$iv = $animatedY$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit TonePad$lambda$6(int $x, int $y, Function2 $onChange, int $$changed, Composer $composer, int $force) {
      TonePad($x, $y, $onChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ManualTab$lambda$2$0$0(List it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopEqualizerSettings.INSTANCE.setBands(it);
      return Unit.INSTANCE;
   }

   private static final Unit ManualTab$lambda$3$0$0() {
      DesktopEqualizerSettings.INSTANCE.setPreset(EqualizerPreset.FLAT);
      return Unit.INSTANCE;
   }

   private static final List<Float> ManualTab$lambda$0(State<? extends List<Float>> $bands$delegate) {
      State $this$getValue$iv = $bands$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<Float>)$this$getValue$iv.getValue();
   }

   private static final EqualizerPreset ManualTab$lambda$1(State<? extends EqualizerPreset> $preset$delegate) {
      State $this$getValue$iv = $preset$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (EqualizerPreset)$this$getValue$iv.getValue();
   }

   private static final Unit ManualTab$lambda$4(int $$changed, Composer $composer, int $force) {
      ManualTab($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit BandSliders$lambda$0$0$1$0$0(Function1 $onChange, List $bands, int $index, float updated) {
      List var4 = CollectionsKt.toMutableList($bands);
      List it = var4;
      Function1 var7 = $onChange;
      int var6/* $VF was: $i$a$-also-DesktopEqualizerUiKt$BandSliders$1$1$1$1$1$1 */ = 0;
      it.set($index, updated);
      var7.invoke(var4);
      return Unit.INSTANCE;
   }

   private static final Unit BandSliders$lambda$1(
      List $bands, Modifier $modifier, Function1 $onChange, int $$changed, int $$default, Composer $composer, int $force
   ) {
      BandSliders($bands, $modifier, $onChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit BandFader$lambda$2$0(float $value, float $range, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float inset = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(KNOB_RADIUS);
      long var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var7/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat2 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      int $i$f$floatFromBits = 0;
      float usable = Float.intBitsToFloat(bits$iv$iv$iv) - inset * 2;
      float centreY = inset + usable / 2;
      float trackWidth = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(TRACK_WIDTH);
      value$iv$iv = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$unpackFloat2 = 0;
      long value$iv$ivx = value$iv$iv;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$ivx = (int)(value$iv$ivx >> 32);
      int $i$f$floatFromBitsx = 0;
      float centreX = Float.intBitsToFloat(bits$iv$iv$ivx) / 2;
      float knobY = inset + usable * (1.0F - ($value / $range + 1.0F) / 2.0F);
      long var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float x$iv = centreX - trackWidth / 2;
      float y$iv = inset;
      bits$iv$iv$iv = 0;
      float var56 = x$iv;
      float val2$iv$iv = y$iv;
      bits$iv$iv$ivx = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var56);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      x$iv = trackWidth;
      float height$iv = usable;
      bits$iv$iv$iv = 0;
      float var57 = x$iv;
      float val2$iv$ivx = height$iv;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivx = Float.floatToRawIntBits(var57);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
      long var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivx << 32 | v2$iv$iv & 4294967295L);
      x$iv = trackWidth / 2;
      float y$ivx = x$iv;
      bits$iv$iv$iv = 0;
      float var58 = x$iv;
      float val2$iv$ivxx = y$ivx;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivxx = Float.floatToRawIntBits(var58);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxx);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$Canvas,
         var10001,
         var10002,
         var10003,
         CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxx << 32 | v2$iv$iv & 4294967295L),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      if (Math.abs($value) > 0.05F) {
         var10001 = DesktopAccentKt.getDesktopAccent();
         x$iv = centreX - trackWidth / 2;
         float var37 = Math.min(centreY, knobY);
         bits$iv$iv$iv = 0;
         float var59 = x$iv;
         float val2$iv$ivxxx = var37;
         bits$iv$iv$ivx = 0;
         long v1$iv$ivxxx = Float.floatToRawIntBits(var59);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxx);
         var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxx << 32 | v2$iv$iv & 4294967295L);
         x$iv = trackWidth;
         float var38 = Math.abs(centreY - knobY);
         bits$iv$iv$iv = 0;
         float var60 = x$iv;
         float val2$iv$ivxxxx = var38;
         bits$iv$iv$ivx = 0;
         long v1$iv$ivxxxx = Float.floatToRawIntBits(var60);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxx);
         var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxx << 32 | v2$iv$iv & 4294967295L);
         x$iv = trackWidth / 2;
         float y$ivxx = x$iv;
         bits$iv$iv$iv = 0;
         float var61 = x$iv;
         float val2$iv$ivxxxxx = y$ivxx;
         bits$iv$iv$ivx = 0;
         long v1$iv$ivxxxxx = Float.floatToRawIntBits(var61);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxxx);
         DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
            $this$Canvas,
            var10001,
            var10002,
            var10003,
            CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxx << 32 | v2$iv$iv & 4294967295L),
            null,
            0.0F,
            null,
            0,
            240,
            null
         );
      }

      var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
      );
      x$iv = centreX - trackWidth;
      float y$ivxx = centreY;
      bits$iv$iv$iv = 0;
      float var62 = x$iv;
      float val2$iv$ivxxx = y$ivxx;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivxxx = Float.floatToRawIntBits(var62);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxx);
      var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxx << 32 | v2$iv$iv & 4294967295L);
      x$iv = centreX + trackWidth;
      float y$ivxxx = centreY;
      bits$iv$iv$iv = 0;
      float var63 = x$iv;
      float val2$iv$ivxxxx = y$ivxxx;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivxxxx = Float.floatToRawIntBits(var63);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxx);
      var10003 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxx << 32 | v2$iv$iv & 4294967295L);
      int $this$dp$iv = 1;
      $i$f$unpackFloat2 = 0;
      DrawScope.drawLine_NGM6Ib0$default/* $VF was: drawLine-NGM6Ib0$default */(
         $this$Canvas,
         var10001,
         var10002,
         var10003,
         $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
         0,
         null,
         0.0F,
         null,
         0,
         496,
         null
      );
      var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.25F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float var111 = inset + 1.5F;
      x$iv = centreX;
      float y$ivxxxx = knobY + 1.5F;
      bits$iv$iv$iv = 0;
      float var64 = x$iv;
      float val2$iv$ivxxxxx = y$ivxxxx;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivxxxxx = Float.floatToRawIntBits(var64);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var10001,
         var111,
         Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxx << 32 | v2$iv$iv & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      var10001 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
      x$iv = centreX;
      float y$ivxxxxx = knobY;
      bits$iv$iv$iv = 0;
      float var65 = x$iv;
      float val2$iv$ivxxxxxx = y$ivxxxxx;
      bits$iv$iv$ivx = 0;
      long v1$iv$ivxxxxxx = Float.floatToRawIntBits(var65);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var10001,
         inset,
         Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxxxxxx << 32 | v2$iv$iv & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      return Unit.INSTANCE;
   }

   private static final float BandFader$lambda$0(State<Float> $latest$delegate) {
      State $this$getValue$iv = $latest$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit BandFader$lambda$3(float $value, Function1 $onChange, int $$changed, Composer $composer, int $force) {
      BandFader($value, $onChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PresetList$lambda$0$0$0$0(EqualizerPreset $preset) {
      DesktopEqualizerSettings.INSTANCE.setPreset($preset);
      return Unit.INSTANCE;
   }

   private static final Unit PresetList$lambda$1(EqualizerPreset $selected, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      PresetList($selected, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit BalanceControl$lambda$1$2$0(float $balance, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float inset = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(KNOB_RADIUS);
      long var4/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var6/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float usable = Float.intBitsToFloat(bits$iv$iv$iv) - inset * 2;
      long var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var21/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      float centreY = Float.intBitsToFloat($i$f$floatFromBits) / 2;
      float centreX = inset + usable / 2;
      float trackHeight = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(TRACK_WIDTH);
      float knobX = inset + usable * ($balance + 1.0F) / 2.0F;
      long var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float var23 = inset;
      float y$iv = centreY - trackHeight / 2;
      bits$iv$iv$iv = 0;
      float var49 = var23;
      float val2$iv$iv = y$iv;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var49);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var24 = usable;
      float height$iv = trackHeight;
      bits$iv$iv$iv = 0;
      float var50 = var24;
      float val2$iv$ivx = height$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var50);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
      long var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float x$iv = trackHeight / 2;
      float y$ivx = x$iv;
      bits$iv$iv$iv = 0;
      float var51 = x$iv;
      float val2$iv$ivxx = y$ivx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var51);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxx);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$Canvas,
         var10001,
         var10002,
         var10003,
         CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      if (Math.abs($balance) > 0.004F) {
         var10001 = DesktopAccentKt.getDesktopAccent();
         float var26 = Math.min(centreX, knobX);
         float y$ivxx = centreY - trackHeight / 2;
         bits$iv$iv$iv = 0;
         float var52 = var26;
         float val2$iv$ivxxx = y$ivxx;
         $i$f$packFloats = 0;
         v1$iv$iv = Float.floatToRawIntBits(var52);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxx);
         var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
         float var27 = Math.abs(centreX - knobX);
         float height$ivx = trackHeight;
         bits$iv$iv$iv = 0;
         float var53 = var27;
         float val2$iv$ivxxxx = height$ivx;
         $i$f$packFloats = 0;
         v1$iv$iv = Float.floatToRawIntBits(var53);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxx);
         var10003 = Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
         float x$ivx = trackHeight / 2;
         float y$ivxxx = x$ivx;
         bits$iv$iv$iv = 0;
         float var54 = x$ivx;
         float val2$iv$ivxxxxx = y$ivxxx;
         $i$f$packFloats = 0;
         v1$iv$iv = Float.floatToRawIntBits(var54);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxxx);
         DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
            $this$Canvas,
            var10001,
            var10002,
            var10003,
            CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
            null,
            0.0F,
            null,
            0,
            240,
            null
         );
      }

      var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.25F, 0.0F, 0.0F, 0.0F, 14, null
      );
      float var90 = inset + 1.5F;
      float var29 = knobX;
      float y$ivxx = centreY + 1.5F;
      bits$iv$iv$iv = 0;
      float var55 = var29;
      float val2$iv$ivxxx = y$ivxx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var55);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var10001,
         var90,
         Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      var10001 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
      float var30 = knobX;
      float y$ivxxx = centreY;
      bits$iv$iv$iv = 0;
      float var56 = var30;
      float val2$iv$ivxxxx = y$ivxxx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var56);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var10001,
         inset,
         Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      return Unit.INSTANCE;
   }

   private static final float BalanceControl$lambda$0(State<Float> $latest$delegate) {
      State $this$getValue$iv = $latest$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit BalanceControl$lambda$2(float $balance, Function1 $onChange, int $$changed, Composer $composer, int $force) {
      BalanceControl($balance, $onChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 16;
      int $i$f$getDp = 0;
      PUCK_RADIUS = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      double $this$dp$ivx = 2.2;
      int $i$f$getDpx = 0;
      DOT_RADIUS = Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx);
      $this$dp$iv = 5;
      $i$f$getDp = 0;
      TRACK_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 9;
      $i$f$getDp = 0;
      KNOB_RADIUS = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
