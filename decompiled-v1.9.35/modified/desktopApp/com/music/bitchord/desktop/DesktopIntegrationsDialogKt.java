package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\u001aY\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\u000b\u001aW\u0010\f\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u0012\u001a)\u0010\u0013\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0014\u001aY\u0010\u0015\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\"\u001aB\u0010#\u001a\u00020\u00012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010&\u001a\u00020\u00192\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b(H\u0003¢\u0006\u0002\u0010)\u001aW\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010/\u001a\u00020\u00192\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u00101\u001a+\u00102\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u00104\u001a3\u00105\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00192\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u00107\u001aW\u00108\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u00103\u001a\u00020:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0<2\u0006\u0010=\u001a\u00020>2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010@\u001aU\u0010A\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u00052\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u00052\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010H¨\u0006I²\u0006\f\u0010J\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010K\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010O\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010R\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010T\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010W\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010X\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010Y\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010[\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\\\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010]\u001a\u00020>X\u008a\u0084\u0002²\u0006\n\u0010^\u001a\u00020:X\u008a\u0084\u0002²\u0006\n\u0010_\u001a\u00020>X\u008a\u0084\u0002",
   d2 = {
         "DesktopIntegrationsDialog",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "audioQuality",
         "",
         "onOpenLastfm",
         "Lkotlin/Function0;",
         "onOpenListenBrainz",
         "onOpenDiscordToken",
         "onDismiss",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DiscordSection",
         "onChoose",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/desktop/DiscordChoice;",
         "onEdit",
         "Lcom/music/bitchord/desktop/DiscordField;",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "ScrobblingSection",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "RichPresencePreview",
         "heading",
         "verb",
         "useDetails",
         "",
         "largeText",
         "button1Text",
         "button1Visible",
         "button2Text",
         "button2Visible",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLandroidx/compose/runtime/Composer;I)V",
         "PreviewButton",
         "label",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "PanelGroup",
         "header",
         "footer",
         "boxed",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "PanelSwitchRow",
         "title",
         "subtitle",
         "checked",
         "onCheckedChange",
         "enabled",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "PanelValueRow",
         "value",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PanelActionRow",
         "destructive",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PanelSliderRow",
         "readout",
         "",
         "range",
         "Lkotlin/ranges/ClosedFloatingPointRange;",
         "steps",
         "",
         "onValueChange",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "DesktopChoiceDialog",
         "message",
         "options",
         "",
         "Lcom/music/bitchord/desktop/DesktopDiscordSettings$Choice;",
         "selected",
         "onSelect",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "choosing",
         "editing",
         "local",
         "token",
         "username",
         "rpcEnabled",
         "advanced",
         "status",
         "activityType",
         "activityName",
         "showAudioQuality",
         "lastfmEnabled",
         "lastfmUser",
         "lastfmSession",
         "lbEnabled",
         "lbToken",
         "primaryOnly",
         "scrobble",
         "nowPlaying",
         "minDuration",
         "delayPercent",
         "delaySeconds"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopIntegrationsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopIntegrationsDialog.kt\ncom/music/bitchord/desktop/DesktopIntegrationsDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,704:1\n1128#2,6:705\n1128#2,6:711\n1128#2,6:717\n1128#2,6:723\n1128#2,6:729\n1128#2,6:735\n1128#2,6:741\n1128#2,6:1017\n1128#2,6:1358\n1128#2,6:1418\n1128#2,6:1424\n1128#2,6:1430\n1128#2,6:1436\n1128#2,6:1442\n1128#2,6:1448\n1128#2,6:1454\n1128#2,6:1460\n1128#2,6:1466\n1128#2,6:1472\n1128#2,6:1478\n1128#2,6:1484\n1128#2,6:1499\n1128#2,6:1505\n1128#2,6:1511\n1128#2,6:1517\n1128#2,6:1523\n1128#2,6:1529\n1128#2,6:1535\n1128#2,6:1544\n1128#2,6:1550\n1128#2,6:1556\n1128#2,6:1601\n122#3:747\n122#3:780\n122#3:814\n122#3:815\n122#3:816\n122#3:817\n122#3:858\n122#3:859\n122#3:902\n122#3:903\n122#3:941\n122#3:974\n122#3:975\n122#3:1012\n122#3:1023\n122#3:1092\n122#3:1097\n122#3:1134\n122#3:1207\n122#3:1313\n122#3:1324\n122#3:1357\n122#3:1368\n122#3:1562\n122#3:1595\n122#3:1607\n122#3:1676\n122#3:1682\n87#4:748\n84#4,9:749\n87#4:818\n84#4,9:819\n94#4:853\n94#4:901\n87#4:942\n84#4,9:943\n87#4:976\n84#4,9:977\n94#4:1011\n94#4:1016\n87#4:1056\n84#4,9:1057\n94#4:1091\n87#4:1167\n84#4,9:1168\n94#4:1202\n87#4:1208\n84#4,9:1209\n87#4:1273\n84#4,9:1274\n94#4:1308\n94#4:1317\n87#4:1325\n84#4,9:1326\n94#4:1367\n87#4:1563\n84#4,9:1564\n94#4:1599\n87#4:1640\n84#4,9:1641\n94#4:1675\n81#5,6:758\n88#5,6:773\n81#5,6:792\n88#5,6:807\n81#5,6:828\n88#5,6:843\n96#5:852\n96#5:856\n81#5,6:871\n88#5,6:886\n96#5:896\n96#5:900\n81#5,6:914\n88#5,6:929\n96#5:938\n81#5,6:952\n88#5,6:967\n81#5,6:986\n88#5,6:1001\n96#5:1010\n96#5:1015\n81#5,6:1034\n88#5,6:1049\n81#5,6:1066\n88#5,6:1081\n96#5:1090\n96#5:1095\n81#5,6:1108\n88#5,6:1123\n96#5:1132\n81#5,6:1145\n88#5,6:1160\n81#5,6:1177\n88#5,6:1192\n96#5:1201\n96#5:1205\n81#5,6:1218\n88#5,6:1233\n81#5,6:1251\n88#5,6:1266\n81#5,6:1283\n88#5,6:1298\n96#5:1307\n96#5:1311\n96#5:1316\n81#5,6:1335\n88#5,6:1350\n96#5:1366\n81#5,6:1378\n88#5,6:1393\n96#5:1402\n81#5,6:1573\n88#5,6:1588\n96#5:1598\n81#5,6:1618\n88#5,6:1633\n81#5,6:1650\n88#5,6:1665\n96#5:1674\n96#5:1679\n81#5,6:1692\n88#5,6:1707\n96#5:1716\n391#6,9:764\n400#6:779\n391#6,9:798\n400#6:813\n391#6,9:834\n400#6,3:849\n401#6,2:854\n391#6,9:877\n400#6:892\n401#6,2:894\n401#6,2:898\n391#6,9:920\n400#6,3:935\n391#6,9:958\n400#6:973\n391#6,9:992\n400#6,3:1007\n401#6,2:1013\n391#6,9:1040\n400#6:1055\n391#6,9:1072\n400#6,3:1087\n401#6,2:1093\n391#6,9:1114\n400#6,3:1129\n391#6,9:1151\n400#6:1166\n391#6,9:1183\n400#6,3:1198\n401#6,2:1203\n391#6,9:1224\n400#6:1239\n391#6,9:1257\n400#6:1272\n391#6,9:1289\n400#6,3:1304\n401#6,2:1309\n401#6,2:1314\n391#6,9:1341\n400#6:1356\n401#6,2:1364\n391#6,9:1384\n400#6,3:1399\n391#6,9:1579\n400#6:1594\n401#6,2:1596\n391#6,9:1624\n400#6:1639\n391#6,9:1656\n400#6,3:1671\n401#6,2:1677\n391#6,9:1698\n400#6,3:1713\n99#7:781\n95#7,10:782\n106#7:857\n99#7:860\n95#7,10:861\n106#7:897\n99#7:1024\n96#7,9:1025\n106#7:1096\n99#7:1098\n96#7,9:1099\n106#7:1133\n99#7:1135\n96#7,9:1136\n106#7:1206\n99#7:1240\n95#7,10:1241\n106#7:1312\n99#7:1369\n97#7,8:1370\n106#7:1403\n99#7:1608\n96#7,9:1609\n106#7:1680\n99#7:1683\n97#7,8:1684\n106#7:1717\n1#8:893\n70#9:904\n67#9,9:905\n77#9:939\n75#10:940\n85#11:1318\n117#11,2:1319\n85#11:1321\n117#11,2:1322\n85#11:1404\n85#11:1405\n85#11:1406\n85#11:1407\n85#11:1408\n85#11:1409\n85#11:1410\n85#11:1411\n85#11:1412\n85#11:1413\n85#11:1414\n85#11:1415\n85#11:1416\n85#11:1417\n85#11:1490\n85#11:1491\n85#11:1492\n85#11:1493\n85#11:1494\n85#11:1495\n85#11:1496\n85#11:1497\n85#11:1498\n85#11:1541\n85#11:1542\n85#11:1543\n2068#12:1600\n2069#12:1681\n*S KotlinDebug\n*F\n+ 1 DesktopIntegrationsDialog.kt\ncom/music/bitchord/desktop/DesktopIntegrationsDialogKt\n*L\n62#1:705,6\n63#1:711,6\n94#1:717,6\n95#1:723,6\n104#1:729,6\n105#1:735,6\n132#1:741,6\n590#1:1017,6\n76#1:1358,6\n151#1:1418,6\n159#1:1424,6\n170#1:1430,6\n178#1:1436,6\n184#1:1442,6\n196#1:1448,6\n208#1:1454,6\n235#1:1460,6\n236#1:1466,6\n253#1:1472,6\n254#1:1478,6\n302#1:1484,6\n328#1:1499,6\n341#1:1505,6\n352#1:1511,6\n355#1:1517,6\n373#1:1523,6\n380#1:1529,6\n387#1:1535,6\n404#1:1544,6\n413#1:1550,6\n422#1:1556,6\n685#1:1601,6\n442#1:747\n449#1:780\n451#1:814\n453#1:815\n455#1:816\n457#1:817\n489#1:858\n490#1:859\n516#1:902\n518#1:903\n555#1:941\n561#1:974\n565#1:975\n572#1:1012\n591#1:1023\n600#1:1092\n608#1:1097\n619#1:1134\n639#1:1207\n652#1:1313\n67#1:1324\n74#1:1357\n81#1:1368\n669#1:1562\n675#1:1595\n686#1:1607\n694#1:1676\n699#1:1682\n442#1:748\n442#1:749,9\n458#1:818\n458#1:819,9\n458#1:853\n442#1:901\n555#1:942\n555#1:943,9\n564#1:976\n564#1:977,9\n564#1:1011\n555#1:1016\n594#1:1056\n594#1:1057,9\n594#1:1091\n622#1:1167\n622#1:1168,9\n622#1:1202\n639#1:1208\n639#1:1209,9\n641#1:1273\n641#1:1274,9\n641#1:1308\n639#1:1317\n66#1:1325\n66#1:1326,9\n66#1:1367\n668#1:1563\n668#1:1564,9\n668#1:1599\n689#1:1640\n689#1:1641,9\n689#1:1675\n442#1:758,6\n442#1:773,6\n450#1:792,6\n450#1:807,6\n458#1:828,6\n458#1:843,6\n458#1:852\n450#1:856\n490#1:871,6\n490#1:886,6\n490#1:896\n442#1:900\n514#1:914,6\n514#1:929,6\n514#1:938\n555#1:952,6\n555#1:967,6\n564#1:986,6\n564#1:1001,6\n564#1:1010\n555#1:1015\n587#1:1034,6\n587#1:1049,6\n594#1:1066,6\n594#1:1081,6\n594#1:1090\n587#1:1095\n607#1:1108,6\n607#1:1123,6\n607#1:1132\n618#1:1145,6\n618#1:1160,6\n622#1:1177,6\n622#1:1192,6\n622#1:1201\n618#1:1205\n639#1:1218,6\n639#1:1233,6\n640#1:1251,6\n640#1:1266,6\n641#1:1283,6\n641#1:1298,6\n641#1:1307\n640#1:1311\n639#1:1316\n66#1:1335,6\n66#1:1350,6\n66#1:1366\n80#1:1378,6\n80#1:1393,6\n80#1:1402\n668#1:1573,6\n668#1:1588,6\n668#1:1598\n682#1:1618,6\n682#1:1633,6\n689#1:1650,6\n689#1:1665,6\n689#1:1674\n682#1:1679\n699#1:1692,6\n699#1:1707,6\n699#1:1716\n442#1:764,9\n442#1:779\n450#1:798,9\n450#1:813\n458#1:834,9\n458#1:849,3\n450#1:854,2\n490#1:877,9\n490#1:892\n490#1:894,2\n442#1:898,2\n514#1:920,9\n514#1:935,3\n555#1:958,9\n555#1:973\n564#1:992,9\n564#1:1007,3\n555#1:1013,2\n587#1:1040,9\n587#1:1055\n594#1:1072,9\n594#1:1087,3\n587#1:1093,2\n607#1:1114,9\n607#1:1129,3\n618#1:1151,9\n618#1:1166\n622#1:1183,9\n622#1:1198,3\n618#1:1203,2\n639#1:1224,9\n639#1:1239\n640#1:1257,9\n640#1:1272\n641#1:1289,9\n641#1:1304,3\n640#1:1309,2\n639#1:1314,2\n66#1:1341,9\n66#1:1356\n66#1:1364,2\n80#1:1384,9\n80#1:1399,3\n668#1:1579,9\n668#1:1594\n668#1:1596,2\n682#1:1624,9\n682#1:1639\n689#1:1656,9\n689#1:1671,3\n682#1:1677,2\n699#1:1698,9\n699#1:1713,3\n450#1:781\n450#1:782,10\n450#1:857\n490#1:860\n490#1:861,10\n490#1:897\n587#1:1024\n587#1:1025,9\n587#1:1096\n607#1:1098\n607#1:1099,9\n607#1:1133\n618#1:1135\n618#1:1136,9\n618#1:1206\n640#1:1240\n640#1:1241,10\n640#1:1312\n80#1:1369\n80#1:1370,8\n80#1:1403\n682#1:1608\n682#1:1609,9\n682#1:1680\n699#1:1683\n699#1:1684,8\n699#1:1717\n514#1:904\n514#1:905,9\n514#1:939\n554#1:940\n62#1:1318\n62#1:1319,2\n63#1:1321\n63#1:1322,2\n118#1:1404\n119#1:1405\n120#1:1406\n121#1:1407\n122#1:1408\n123#1:1409\n124#1:1410\n125#1:1411\n126#1:1412\n127#1:1413\n128#1:1414\n129#1:1415\n130#1:1416\n131#1:1417\n336#1:1490\n365#1:1491\n366#1:1492\n367#1:1493\n313#1:1494\n314#1:1495\n315#1:1496\n316#1:1497\n317#1:1498\n393#1:1541\n394#1:1542\n395#1:1543\n680#1:1600\n680#1:1681\n*E\n"
)
public final class DesktopIntegrationsDialogKt {
   @FunctionKeyMeta(key = 1978394769, startOffset = 2208, endOffset = 4315)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopIntegrationsDialog(
      @Nullable Song song,
      @Nullable String audioQuality,
      @NotNull Function0<Unit> onOpenLastfm,
      @NotNull Function0<Unit> onOpenListenBrainz,
      @NotNull Function0<Unit> onOpenDiscordToken,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(onOpenLastfm, "onOpenLastfm");
      Intrinsics.checkNotNullParameter(onOpenListenBrainz, "onOpenListenBrainz");
      Intrinsics.checkNotNullParameter(onOpenDiscordToken, "onOpenDiscordToken");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(1978394769);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopIntegrationsDialog)N(song,audioQuality,onOpenLastfm,onOpenListenBrainz,onOpenDiscordToken,onDismiss)61@2436L49,62@2505L48,64@2617L1025,64@2559L1083:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(audioQuality) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenLastfm) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenListenBrainz) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onOpenDiscordToken) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1978394769, $dirty, -1, "com.music.bitchord.desktop.DesktopIntegrationsDialog (DesktopIntegrationsDialog.kt:60)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1433131774, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$choosing$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState editing$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState choosing$delegate = editing$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1433129567, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var34 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var34.rememberedValue();
         int var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$editing$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var34.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var31 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         editing$delegate = var31;
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            460,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(-877262446, true, DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$6, $composer, 54),
            $composer,
            24624 | 14 & $dirty >> 15,
            12
         );
         DiscordChoice var32 = DesktopIntegrationsDialog$lambda$1(choosing$delegate);
         if (var32 == null) {
            $composer.startReplaceGroup(-1476191346);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1476191345);
            ComposerKt.sourceInformation($composer, "*93@3878L40,94@3944L19,88@3682L292");
            DiscordChoice choice = var32;
            it$iv = 0;
            String var89 = choice.getTitle();
            String var10001 = choice.getMessage();
            List var10002 = choice.getOptions();
            String var10003 = choice.getSelected().invoke();
            ComposerKt.sourceInformationMarkerStart($composer, -1624050431, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var42 = $composer;
            boolean invalid$ivxx = $composer.changedInstance(choice);
            int $i$f$cachex = 0;
            Object it$ivx = var42.rememberedValue();
            int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            Object var10004;
            if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
               var10004 = (Function1)it$ivx;
            } else {
               String var20 = var10003;
               List var21 = var10002;
               String var22 = var10001;
               String var23 = var89;
               int var24/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$2$1 */ = 0;
               Function1 var25 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$7$0$0;
               var89 = var23;
               var10001 = var22;
               var10002 = var21;
               var10003 = var20;
               Object value$iv = var25;
               var42.updateRememberedValue(value$iv);
               var10004 = (Function1)value$iv;
            }

            Function1 var27 = var10004;
            ComposerKt.sourceInformationMarkerEnd($composer);
            var10004 = var27;
            ComposerKt.sourceInformationMarkerStart($composer, -1624048340, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var43 = $composer;
            invalid$ivxx = false;
            $i$f$cachex = 0;
            it$ivx = var43.rememberedValue();
            var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            Object var10005;
            if (it$ivx == Composer.Companion.getEmpty()) {
               Function1 var78 = var27;
               String var63 = var10003;
               List var66 = var10002;
               String var69 = var10001;
               String var72 = var89;
               int var75/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$2$2 */ = 0;
               Function0 var28 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$7$1$0;
               var89 = var72;
               var10001 = var69;
               var10002 = var66;
               var10003 = var63;
               var10004 = var78;
               Object value$iv = var28;
               var43.updateRememberedValue(value$iv);
               var10005 = value$iv;
            } else {
               var10005 = it$ivx;
            }

            Function0 var84 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopChoiceDialog(var89, var10001, var10002, var10003, var10004, var84, $composer, 196608);
            $composer.endReplaceGroup();
         }

         DiscordField var33 = DesktopIntegrationsDialog$lambda$4(editing$delegate);
         if (var33 == null) {
            $composer.startReplaceGroup(-1475858127);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1475858126);
            ComposerKt.sourceInformation($composer, "*103@4216L36,104@4278L18,98@4017L290");
            DiscordField field = var33;
            it$iv = 0;
            String var90 = field.getTitle();
            String var92 = field.getMessage();
            String var93 = field.getInitial().invoke();
            String var94 = field.getPlaceholder();
            ComposerKt.sourceInformationMarkerStart($composer, 648391563, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var44 = $composer;
            boolean invalid$ivxx = $composer.changed(field);
            int $i$f$cachex = 0;
            Object it$ivx = var44.rememberedValue();
            int var61/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            Object var96;
            if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
               var96 = (Function1)it$ivx;
            } else {
               String var64 = var94;
               String var67 = var93;
               String var70 = var92;
               String var73 = var90;
               int var76/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$3$1 */ = 0;
               Function1 var79 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$8$0$0;
               var90 = var73;
               var92 = var70;
               var93 = var67;
               var94 = var64;
               Object value$iv = var79;
               var44.updateRememberedValue(value$iv);
               var96 = (Function1)value$iv;
            }

            Function1 var85 = var96;
            ComposerKt.sourceInformationMarkerEnd($composer);
            var96 = var85;
            ComposerKt.sourceInformationMarkerStart($composer, 648393529, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var45 = $composer;
            invalid$ivxx = false;
            $i$f$cachex = 0;
            it$ivx = var45.rememberedValue();
            var61/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            Object var98;
            if (it$ivx == Composer.Companion.getEmpty()) {
               Function1 var80 = var85;
               String var65 = var94;
               String var68 = var93;
               String var71 = var92;
               String var74 = var90;
               int var77/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$3$2 */ = 0;
               Function0 var87 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$8$1$0;
               var90 = var74;
               var92 = var71;
               var93 = var68;
               var94 = var65;
               var96 = var80;
               Object value$iv = var87;
               var45.updateRememberedValue(value$iv);
               var98 = value$iv;
            } else {
               var98 = it$ivx;
            }

            Function0 var86 = (Function0)var98;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopIntegrationsUiKt.DesktopTextValueDialog(var90, var92, var93, var94, var96, var86, $composer, 196608);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var91 = $composer.endRestartGroup();
      if (var91 != null) {
         var91.updateScope(DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$9);
      }
   }

   @FunctionKeyMeta(key = -661840327, startOffset = 4337, endOffset = 13599)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DiscordSection(
      Song song,
      String audioQuality,
      Function0<Unit> onOpenDiscordToken,
      Function1<? super DiscordChoice, Unit> onChoose,
      Function1<? super DiscordField, Unit> onEdit,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-661840327);
      ComposerKt.sourceInformation(
         $composer,
         "C(DiscordSection)N(song,audioQuality,onOpenDiscordToken,onChoose,onEdit)117@4563L16,118@4621L16,119@4685L16,120@4750L16,121@4823L16,122@4896L16,123@4961L16,124@5038L16,125@5115L16,126@5190L16,127@5271L16,128@5346L16,129@5427L16,130@5512L16,131@5554L42,131@5533L63,139@5840L1826,135@5651L2015,272@12204L511,268@12049L666:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(audioQuality) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenDiscordToken) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onChoose) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onEdit) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-661840327, $dirty, -1, "com.music.bitchord.desktop.DiscordSection (DesktopIntegrationsDialog.kt:116)");
         }

         State local$delegate = SnapshotStateKt.collectAsState(DesktopDiscordRpc.INSTANCE.getLocalClient(), null, $composer, 0, 1);
         State token$delegate = SnapshotStateKt.collectAsState(DesktopDiscordRpc.INSTANCE.getToken(), null, $composer, 0, 1);
         State username$delegate = SnapshotStateKt.collectAsState(DesktopDiscordRpc.INSTANCE.getUsername(), null, $composer, 0, 1);
         State rpcEnabled$delegate = SnapshotStateKt.collectAsState(DesktopDiscordRpc.INSTANCE.getEnabled(), null, $composer, 0, 1);
         State useDetails$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getUseDetails(), null, $composer, 0, 1);
         State advanced$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getAdvancedMode(), null, $composer, 0, 1);
         State status$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getStatus(), null, $composer, 0, 1);
         State activityType$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getActivityType(), null, $composer, 0, 1);
         State activityName$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getActivityName(), null, $composer, 0, 1);
         State button1Text$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getButton1Text(), null, $composer, 0, 1);
         State button1Visible$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getButton1Visible(), null, $composer, 0, 1);
         State button2Text$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getButton2Text(), null, $composer, 0, 1);
         State button2Visible$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getButton2Visible(), null, $composer, 0, 1);
         State showAudioQuality$delegate = SnapshotStateKt.collectAsState(DesktopDiscordSettings.INSTANCE.getShowAudioQuality(), null, $composer, 0, 1);
         Unit var10000 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -373355453, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var35;
         if (it$iv == Composer.Companion.getEmpty()) {
            Unit var29 = var10000;
            int var28/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$1 */ = 0;
            var35 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        DesktopDiscordRpc.INSTANCE.refreshLocalClient();
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var10000 = var29;
            Object value$iv = var35;
            $this$cache$iv.updateRememberedValue(value$iv);
            var35 = (Function2)value$iv;
         } else {
            var35 = (Function2)it$iv;
         }

         Function2 connected = var35;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var10000, connected, $composer, 6);
         boolean connectedx = DiscordSection$lambda$0(local$delegate) || !StringsKt.isBlank(DiscordSection$lambda$1(token$delegate));
         PanelGroup(
            "Rich presence",
            "The card updates when the track, position or playback state changes. It clears when playback stops.",
            false,
            ComposableLambdaKt.rememberComposableLambda(-375253778, true, DesktopIntegrationsDialogKt::DiscordSection$lambda$15, $composer, 54),
            $composer,
            3078,
            4
         );
         if (connectedx && DiscordSection$lambda$3(rpcEnabled$delegate) && DiscordSection$lambda$5(advanced$delegate)) {
            $composer.startReplaceGroup(1313157503);
            ComposerKt.sourceInformation($composer, "182@7755L2067,182@7723L2099,229@10088L1949,225@9832L2205");
            PanelGroup(
               "Presence",
               null,
               false,
               ComposableLambdaKt.rememberComposableLambda(-1334377933, true, DesktopIntegrationsDialogKt::DiscordSection$lambda$16, $composer, 54),
               $composer,
               3078,
               6
            );
            PanelGroup(
               "Buttons",
               "{song_name}, {artist_name} and {album_name} are replaced with the track. The first button opens the song on YouTube Music and the second opens this project.",
               false,
               ComposableLambdaKt.rememberComposableLambda(420119260, true, DesktopIntegrationsDialogKt::DiscordSection$lambda$17, $composer, 54),
               $composer,
               3078,
               4
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1317318633);
            $composer.endReplaceGroup();
         }

         String var32 = song == null ? "Play something to fill in the preview." : null;
         PanelGroup(
            "Preview",
            var32,
            true,
            ComposableLambdaKt.rememberComposableLambda(435528919, true, DesktopIntegrationsDialogKt::DiscordSection$lambda$18, $composer, 54),
            $composer,
            3462,
            0
         );
         if (!DiscordSection$lambda$0(local$delegate)) {
            $composer.startReplaceGroup(1318154827);
            ComposerKt.sourceInformation($composer, "292@13080L511,289@12873L718");
            PanelGroup(
               null,
               "Signing in with a token grants full account access, and account automation is against Discord's terms. Use it only if you accept that risk.",
               false,
               ComposableLambdaKt.rememberComposableLambda(2135184604, true, DesktopIntegrationsDialogKt::DiscordSection$lambda$19, $composer, 54),
               $composer,
               3072,
               5
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1318860201);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var34 = $composer.endRestartGroup();
      if (var34 != null) {
         var34.updateScope(DesktopIntegrationsDialogKt::DiscordSection$lambda$20);
      }
   }

   @FunctionKeyMeta(key = 1827688380, startOffset = 13621, endOffset = 19201)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ScrobblingSection(Function0<Unit> onOpenLastfm, Function0<Unit> onOpenListenBrainz, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1827688380);
      ComposerKt.sourceInformation(
         $composer,
         "C(ScrobblingSection)N(onOpenLastfm,onOpenListenBrainz)312@13777L16,313@13855L16,314@13938L16,315@14020L16,316@14098L16,322@14286L3567,319@14166L3687:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onOpenLastfm) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onOpenListenBrainz) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1827688380, $dirty, -1, "com.music.bitchord.desktop.ScrobblingSection (DesktopIntegrationsDialog.kt:311)");
         }

         State lastfmEnabled$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmEnabled(), null, $composer, 0, 1);
         State lastfmUser$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmUsername(), null, $composer, 0, 1);
         State lastfmSession$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmSessionKey(), null, $composer, 0, 1);
         State lbEnabled$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getListenBrainzEnabled(), null, $composer, 0, 1);
         State lbToken$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getListenBrainzToken(), null, $composer, 0, 1);
         boolean signedIn = !StringsKt.isBlank(ScrobblingSection$lambda$2(lastfmSession$delegate));
         PanelGroup(
            "Scrobbling",
            "Scrobble your listens to Last.fm and ListenBrainz.",
            false,
            ComposableLambdaKt.rememberComposableLambda(-2004151513, true, DesktopIntegrationsDialogKt::ScrobblingSection$lambda$5, $composer, 54),
            $composer,
            3126,
            4
         );
         if (ScrobblingSection$lambda$0(lastfmEnabled$delegate) && signedIn) {
            $composer.startReplaceGroup(1368392617);
            ComposerKt.sourceInformation($composer, "392@17955L16,393@18037L16,394@18119L16,395@18183L1010,395@18144L1049");
            State minDuration$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getMinDuration(), null, $composer, 0, 1);
            State delayPercent$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getDelayPercent(), null, $composer, 0, 1);
            State delaySeconds$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getDelaySeconds(), null, $composer, 0, 1);
            PanelGroup(
               "Scrobble timing",
               null,
               false,
               ComposableLambdaKt.rememberComposableLambda(2070989314, true, DesktopIntegrationsDialogKt::ScrobblingSection$lambda$9, $composer, 54),
               $composer,
               3078,
               6
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1369650566);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopIntegrationsDialogKt::ScrobblingSection$lambda$10);
      }
   }

   @FunctionKeyMeta(key = -1469333869, startOffset = 19307, endOffset = 22530)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void RichPresencePreview(
      Song song,
      String heading,
      String verb,
      boolean useDetails,
      String largeText,
      String button1Text,
      boolean button1Visible,
      String button2Text,
      boolean button2Visible,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-1469333869);
      ComposerKt.sourceInformation(
         $composer,
         "C(RichPresencePreview)N(song,heading,verb,useDetails,largeText,button1Text,button1Visible,button2Text,button2Visible)441@19639L2889:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(heading) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(verb) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(useDetails) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(largeText) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(button1Text) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(button1Visible) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(button2Text) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(button2Visible) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1469333869, $dirty, -1, "com.music.bitchord.desktop.RichPresencePreview (DesktopIntegrationsDialog.kt:438)");
         }

         String var10000;
         label213: {
            if (song != null) {
               var10000 = song.getTitle();
               if (var10000 != null) {
                  break label213;
               }
            }

            var10000 = "Song title";
         }

         String title;
         label208: {
            title = var10000;
            if (song != null) {
               var10000 = song.getArtist();
               if (var10000 != null) {
                  break label208;
               }
            }

            var10000 = "Artist";
         }

         String artist = var10000;
         Modifier var172 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var112 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var172, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var112;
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
         int var37/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$RichPresencePreview_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$RichPresencePreview$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -939161776, "C444@19789L10,442@19696L200,448@19905L30,449@19944L1677:DesktopIntegrationsDialog.kt#crriy5"
         );
         String horizontalArrangement$iv = verb + " " + heading;
         Locale var173 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         var10000 = horizontalArrangement$iv.toUpperCase(var173);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         String modifier$iv = var10000;
         TextStyle var114 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall();
         FontWeight verticalAlignment$iv = FontWeight.Companion.getW700();
         long var45 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            modifier$iv,
            null,
            var45,
            null,
            0L,
            null,
            verticalAlignment$iv,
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
            var114,
            $composerx,
            1573248,
            0,
            131002
         );
         Modifier var175 = Modifier.Companion;
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var175, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         androidx.compose.ui.Alignment.Vertical var124 = Alignment.Companion.getTop();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivx, var124, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var67/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$RichPresencePreview_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var71/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$RichPresencePreview$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 157977896, "C456@20302L29,457@20344L1267:DesktopIntegrationsDialog.kt#crriy5");
         int $this$dp$ivxx = 6;
         int $i$f$getDpxx = 0;
         RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
         );
         if ((song != null ? song.getThumbnailUrl() : null) != null) {
            $composerxx.startReplaceGroup(158011592);
            ComposerKt.sourceInformation($composerxx, "452@20096L77");
            var10000 = song.getThumbnailUrl();
            Modifier var10001 = Modifier.Companion;
            $this$dp$ivxx = 84;
            $i$f$getDpxx = 0;
            DesktopArtworkKt.DesktopArtwork(
               var10000,
               ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), shape),
               null,
               null,
               240,
               $composerxx,
               24576,
               12
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(158125269);
            ComposerKt.sourceInformation($composerxx, "454@20211L64");
            Modifier var177 = Modifier.Companion;
            $this$dp$ivxx = 84;
            $i$f$getDpxx = 0;
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var177, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), shape),
                  DesktopAppKt.getDesktopDivider(),
                  null,
                  2,
                  null
               ),
               $composerxx,
               0
            );
            $composerxx.endReplaceGroup();
         }

         Modifier var178 = Modifier.Companion;
         $this$dp$ivxx = 12;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var178, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
         );
         Modifier var155 = RowScope.weight$default($this$RichPresencePreview_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxxxx = $composerxx;
         int $changed$ivxxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxxxx, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier modifier$iv$ivxx = var155;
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
         int var93/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         int var96/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         ColumnScope $this$RichPresencePreview_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var100/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$RichPresencePreview$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxx, -734728202, "C462@20606L10,460@20531L353,470@20977L10,468@20901L355:DesktopIntegrationsDialog.kt#crriy5"
         );
         TextStyle var101 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodyLarge(),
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
         FontWeight it = useDetails ? FontWeight.Companion.getW700() : FontWeight.Companion.getW400();
         long var103 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var105 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title, null, var103, null, 0L, null, it, null, 0L, null, null, 0L, var105, false, 1, 0, null, var101, $composerxxx, 384, 24960, 110522
         );
         var101 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodyMedium(),
            0L,
            TextUnitKt.getSp(14),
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
         it = useDetails ? FontWeight.Companion.getW400() : FontWeight.Companion.getW700();
         var103 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         var105 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            artist, null, var103, null, 0L, null, it, null, 0L, null, null, 0L, var105, false, 1, 0, null, var101, $composerxxx, 384, 24960, 110522
         );
         if (largeText == null) {
            $composerxxx.startReplaceGroup(-734004571);
            $composerxxx.endReplaceGroup();
            var10000 = null;
         } else {
            $composerxxx.startReplaceGroup(-734004570);
            ComposerKt.sourceInformation($composerxxx, "*479@21390L10,477@21310L269");
            String itx = largeText;
            int var106/* $VF was: $i$a$-let-DesktopIntegrationsDialogKt$RichPresencePreview$1$1$1$1 */ = 0;
            TextStyle var107 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            long var108 = DesktopAppKt.getDesktopSecondary();
            int var110 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               itx, null, var108, null, 0L, null, null, null, 0L, null, null, 0L, var110, false, 1, 0, null, var107, $composerxxx, 384, 24960, 110586
            );
            $composerxxx.endReplaceGroup();
         }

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
         if (!button1Visible && !button2Visible) {
            $composerx.startReplaceGroup(-936445991);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-937266685);
            ComposerKt.sourceInformation($composerx, "488@21682L30,489@21725L787");
            Modifier var180 = Modifier.Companion;
            int $this$dp$ivxxx = 10;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var180, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
            );
            int $this$dp$ivxxxx = 8;
            int $i$f$getDpxxxx = 0;
            androidx.compose.foundation.layout.Arrangement.Horizontal var119 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx));
            $composer$ivxx = $composerx;
            $changed$ivxx = 48;
            $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$ivxx = Modifier.Companion;
            androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
            measurePolicy$ivx = RowKt.rowMeasurePolicy(var119, verticalAlignment$ivx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
            modifier$iv$ivx = modifier$ivxx;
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
            var64/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            var67/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changedxx = 6 | 112 & $changed$ivxx >> 6;
            $composerxx = $composer$ivxxx;
            $this$RichPresencePreview_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            var71/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$RichPresencePreview$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -865605856, "C:DesktopIntegrationsDialog.kt#crriy5");
            if (button1Visible) {
               $composerxx.startReplaceGroup(-865597735);
               ComposerKt.sourceInformation($composerxx, "491@21841L281");
               DesktopDiscordSettings var181 = DesktopDiscordSettings.INSTANCE;
               CharSequence var156 = button1Text;
               CharSequence var184;
               if (var156.length() == 0) {
                  DesktopDiscordSettings var162 = var181;
                  int var164/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$RichPresencePreview$1$2$1 */ = 0;
                  var184 = "Listen on YouTube Music";
                  var181 = var162;
               } else {
                  var184 = var156;
               }

               PreviewButton(var181.resolveVariables((String)var184, title, artist, song != null ? song.getAlbumName() : null), $composerxx, 0);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-865289254);
               $composerxx.endReplaceGroup();
            }

            if (button2Visible) {
               $composerxx.startReplaceGroup(-865242599);
               ComposerKt.sourceInformation($composerxx, "499@22199L281");
               DesktopDiscordSettings var182 = DesktopDiscordSettings.INSTANCE;
               CharSequence var157 = button2Text;
               CharSequence var185;
               if (var157.length() == 0) {
                  DesktopDiscordSettings var163 = var182;
                  int var165/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$RichPresencePreview$1$2$2 */ = 0;
                  var185 = "Visit BitChord";
                  var182 = var163;
               } else {
                  var185 = var157;
               }

               PreviewButton(var182.resolveVariables((String)var185, title, artist, song != null ? song.getAlbumName() : null), $composerxx, 0);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-864934118);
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

      ScopeUpdateScope var183 = $composer.endRestartGroup();
      if (var183 != null) {
         var183.updateScope(DesktopIntegrationsDialogKt::RichPresencePreview$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -721640039, startOffset = 22552, endOffset = 22994)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PreviewButton(String label, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-721640039);
      ComposerKt.sourceInformation($composer, "C(PreviewButton)N(label)513@22591L401:DesktopIntegrationsDialog.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-721640039, $dirty, -1, "com.music.bitchord.desktop.PreviewButton (DesktopIntegrationsDialog.kt:512)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 7;
         $i$f$getDp = 0;
         Modifier var39 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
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
         int var27/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$PreviewButton_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Box-DesktopIntegrationsDialogKt$PreviewButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -50913941, "C521@22848L10,519@22789L197:DesktopIntegrationsDialog.kt#crriy5");
         TextStyle var32 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
         long var33 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var35 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var33, null, 0L, null, null, null, 0L, null, null, 0L, var35, false, 1, 0, null, var32, $composerx, 384 | 14 & $dirty, 24960, 110586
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
         var44.updateScope(DesktopIntegrationsDialogKt::PreviewButton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -993218380, startOffset = 23391, endOffset = 24520)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void PanelGroup(
      String header, String footer, boolean boxed, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int var6
   ) {
      $composer = $composer.startRestartGroup(-993218380);
      ComposerKt.sourceInformation(
         $composer, "C(PanelGroup)N(header,footer,boxed,content)553@23655L7,554@23719L17,554@23667L851:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(header) ? 4 : 2;
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(footer) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(boxed) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(content) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 1) != 0) {
            header = null;
         }

         if ((var6 & 2) != 0) {
            footer = null;
         }

         if ((var6 & 4) != 0) {
            boxed = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-993218380, $dirty, -1, "com.music.bitchord.desktop.PanelGroup (DesktopIntegrationsDialog.kt:552)");
         }

         CompositionLocal modifier$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer verticalArrangement$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(verticalArrangement$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object $changed$ivx = verticalArrangement$iv.consume(modifier$iv);
         ComposerKt.sourceInformationMarkerEnd(verticalArrangement$iv);
         boolean page = (Boolean)$changed$ivx;
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var71 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         Composer var75 = $composer;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var75, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var75, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$iv = var71;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var75;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$PanelGroup_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelGroup$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1724645738, "C563@24058L161:DesktopIntegrationsDialog.kt#crriy5");
         if (header == null) {
            $composerx.startReplaceGroup(1724639071);
            $composerx.endReplaceGroup();
            Object var105 = null;
         } else {
            $composerx.startReplaceGroup(1724639072);
            ComposerKt.sourceInformation($composerx, "*558@23862L10,560@23979L16,556@23775L264");
            String it = header;
            int var38/* $VF was: $i$a$-let-DesktopIntegrationsDialogKt$PanelGroup$1$1 */ = 0;
            String $composer$ivx = it;
            Locale var106 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var107 = $composer$ivx.toUpperCase(var106);
            Intrinsics.checkNotNullExpressionValue(var107, "toUpperCase(...)");
            String $changed$ivxxxx = var107;
            TextStyle var82 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall();
            long var41 = DesktopAppKt.getDesktopSecondary();
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 6;
            int $i$f$getDpx = 0;
            float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), $composerx, 6
            );
            $this$dp$ivx = 14;
            $i$f$getDpx = 0;
            float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            $this$dp$ivx = 6;
            $i$f$getDpx = 0;
            Modifier $composer$iv$ivx = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, var10001, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 4, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $changed$ivxxxx,
               $composer$iv$ivx,
               var41,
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
               var82,
               $composerx,
               384,
               0,
               131064
            );
            $composerx.endReplaceGroup();
         }

         if (page && !boxed) {
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         } else {
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 12;
            int $i$f$getDpx = 0;
            var10000 = DesktopSurfacesKt.desktopCardInset(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            );
         }

         Modifier var99 = var10000;
         Composer var83 = $composerx;
         byte var85 = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var83, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivx, var83, 14 & var85 >> 3 | 112 & var85 >> 3
         );
         Modifier var88 = var99;
         MeasurePolicy var93 = measurePolicy$ivx;
         Composer var97 = var83;
         int $i$f$getDpx = 112 & var85 << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var97, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var97, 0));
         CompositionLocalMap localMap$iv$ivx = var97.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var97, var88);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = var97;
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
         int var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var93, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var62/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & var85 >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$PanelGroup_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelGroup$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -508152942, "C565@24208L9:DesktopIntegrationsDialog.kt#crriy5");
         content.invoke($composerxx, 14 & $dirty >> 9);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var97);
         ComposerKt.sourceInformationMarkerEnd(var83);
         if (footer == null) {
            $composerx.startReplaceGroup(1725113743);
            $composerx.endReplaceGroup();
            Object var111 = null;
         } else {
            $composerx.startReplaceGroup(1725113744);
            ComposerKt.sourceInformation($composerx, "*569@24318L10,571@24434L16,571@24458L16,567@24254L248");
            String it = footer;
            int var81/* $VF was: $i$a$-let-DesktopIntegrationsDialogKt$PanelGroup$1$3 */ = 0;
            TextStyle var84 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
            long var67 = DesktopAppKt.getDesktopSecondary();
            Companion var100 = Modifier.Companion;
            int $this$dp$ivx = 6;
            int $i$f$getDpxx = 0;
            float var98 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), $composerx, 6
            );
            int $this$dp$ivxx = 6;
            $i$f$getDpx = 0;
            float var90 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), $composerx, 6
            );
            $i$f$getDpx = 6;
            $i$f$Layoutx = 0;
            float var96 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
            Modifier var104 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var100, var98, var96, var90, 0.0F, 8, null);
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it, var104, var67, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var84, $composerx, 384, 0, 131064
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var75);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var112 = $composer.endRestartGroup();
      if (var112 != null) {
         var112.updateScope(DesktopIntegrationsDialogKt::PanelGroup$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -820739343, startOffset = 24542, endOffset = 25457)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PanelSwitchRow(
      String title,
      String subtitle,
      boolean checked,
      Function1<? super Boolean, Unit> onCheckedChange,
      boolean enabled,
      Function0<Unit> onClick,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(-820739343);
      ComposerKt.sourceInformation(
         $composer,
         "C(PanelSwitchRow)N(title,subtitle,checked,onCheckedChange,enabled,onClick)589@24840L50,589@24801L89,590@24925L17,586@24738L717:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(checked) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onCheckedChange) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(enabled) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 16) != 0) {
            enabled = true;
         }

         if ((var8 & 32) != 0) {
            onClick = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-820739343, $dirty, -1, "com.music.bitchord.desktop.PanelSwitchRow (DesktopIntegrationsDialog.kt:585)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         boolean var10001 = enabled;
         ComposerKt.sourceInformationMarkerStart($composer, 1543483427, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer horizontalArrangement$iv = $composer;
         boolean invalid$iv = ($dirty & 458752) == 131072 | ($dirty & 7168) == 2048 | ($dirty & 896) == 256;
         int $i$f$cache = 0;
         Object it$iv = horizontalArrangement$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            boolean var72 = enabled;
            Modifier var71 = var10000;
            int var16/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$PanelSwitchRow$1 */ = 0;
            Function0 var73 = DesktopIntegrationsDialogKt::PanelSwitchRow$lambda$0$0;
            var10000 = var71;
            var10001 = var72;
            Object value$iv = var73;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function0 modifier$iv = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = DesktopSurfacesKt.desktopRowClickable(var10000, var10001, modifier$iv, $composer, 6 | 112 & $dirty >> 9, 0);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var93 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         int $this$dp$ivx = 11;
         int $i$f$getDpx = 0;
         Modifier var77 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var93, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
         );
         androidx.compose.ui.Alignment.Vertical var81 = Alignment.Companion.getCenterVertically();
         Composer var82 = $composer;
         it$iv = 384;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var82, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var81, var82, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var86 = var77;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var82;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var86);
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
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$PanelSwitchRow_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$PanelSwitchRow$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1966767432, "C593@25035L256,599@25300L29,600@25427L21,600@25338L111:DesktopIntegrationsDialog.kt#crriy5"
         );
         Modifier $this$dp$ivxx = RowScope.weight$default($this$PanelSwitchRow_u24lambda_u241, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier modifier$iv$iv = $this$dp$ivxx;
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
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$PanelSwitchRow_u24lambda_u241_u240 = ColumnScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelSwitchRow$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1071745856, "C594@25077L67:DesktopIntegrationsDialog.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            enabled ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary(),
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
            null,
            $composerxx,
            14 & $dirty,
            0,
            262138
         );
         if (subtitle == null) {
            $composerxx.startReplaceGroup(-1071659368);
            $composerxx.endReplaceGroup();
            Object var90 = null;
         } else {
            $composerxx.startReplaceGroup(-1071659367);
            ComposerKt.sourceInformation($composerxx, "*596@25220L10,596@25189L78");
            String it = subtitle;
            int var67/* $VF was: $i$a$-let-DesktopIntegrationsDialogKt$PanelSwitchRow$2$1$1 */ = 0;
            TextStyle var68 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            long var69 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it, null, var69, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var68, $composerxx, 384, 0, 131066
            );
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         SwitchKt.Switch(
            checked,
            onCheckedChange,
            null,
            null,
            enabled,
            DesktopAppKt.desktopSwitchColors($composerx, 0),
            null,
            $composerx,
            14 & $dirty >> 6 | 112 & $dirty >> 6 | 57344 & $dirty,
            76
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var82);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var92 = $composer.endRestartGroup();
      if (var92 != null) {
         var92.updateScope(DesktopIntegrationsDialogKt::PanelSwitchRow$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -1610549573, startOffset = 25479, endOffset = 25927)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PanelValueRow(String title, String value, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1610549573);
      ComposerKt.sourceInformation(
         $composer, "C(PanelValueRow)N(title,value,onClick)607@25591L38,607@25651L17,606@25554L371:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(value) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1610549573, $dirty, -1, "com.music.bitchord.desktop.PanelValueRow (DesktopIntegrationsDialog.kt:605)");
         }

         Modifier var10000 = DesktopSurfacesKt.desktopRowClickable(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, onClick, $composer, 6 | 896 & $dirty, 1
         );
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 13;
         $i$f$getDp = 0;
         Modifier var39 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         RowScope $this$PanelValueRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$PanelValueRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -309594778, "C610@25761L64,611@25834L85:DesktopIntegrationsDialog.kt#crriy5");
         long var34 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            RowScope.weight$default($this$PanelValueRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null),
            var34,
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
            null,
            $composerx,
            384 | 14 & $dirty,
            0,
            262136
         );
         var34 = DesktopAppKt.getDesktopSecondary();
         int var36 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            value,
            null,
            var34,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var36,
            false,
            1,
            0,
            null,
            null,
            $composerx,
            384 | 14 & $dirty >> 3,
            24960,
            241658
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
         var43.updateScope(DesktopIntegrationsDialogKt::PanelValueRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1021333946, startOffset = 25949, endOffset = 26487)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PanelActionRow(String title, String subtitle, boolean destructive, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1021333946);
      ComposerKt.sourceInformation(
         $composer, "C(PanelActionRow)N(title,subtitle,destructive,onClick)618@26087L38,618@26147L17,617@26050L435:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(destructive) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1021333946, $dirty, -1, "com.music.bitchord.desktop.PanelActionRow (DesktopIntegrationsDialog.kt:616)");
         }

         Modifier var10000 = DesktopSurfacesKt.desktopRowClickable(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, onClick, $composer, 6 | 896 & $dirty >> 3, 1
         );
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 11;
         $i$f$getDp = 0;
         Modifier var68 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var68;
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
         RowScope $this$PanelActionRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$PanelActionRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -549677821, "C621@26257L222:DesktopIntegrationsDialog.kt#crriy5");
         Modifier modifier$iv = RowScope.weight$default($this$PanelActionRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         ColumnScope $this$PanelActionRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelActionRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 723372973, "C622@26299L73,623@26422L10,623@26385L84:DesktopIntegrationsDialog.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            destructive ? DesktopAppKt.getDesktopDestructive() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
            null,
            $composerxx,
            14 & $dirty,
            0,
            262138
         );
         TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long var64 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle, null, var64, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384 | 14 & $dirty >> 3, 0, 131066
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

      ScopeUpdateScope var71 = $composer.endRestartGroup();
      if (var71 != null) {
         var71.updateScope(DesktopIntegrationsDialogKt::PanelActionRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -746647359, startOffset = 26509, endOffset = 27413)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PanelSliderRow(
      String title,
      String subtitle,
      String readout,
      float value,
      ClosedFloatingPointRange<Float> range,
      int steps,
      Function1<? super Float, Unit> onValueChange,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-746647359);
      ComposerKt.sourceInformation(
         $composer, "C(PanelSliderRow)N(title,subtitle,readout,value,range,steps,onValueChange)638@26765L17,638@26713L698:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(readout) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(value) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(range) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(steps) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-746647359, $dirty, -1, "com.music.bitchord.desktop.PanelSliderRow (DesktopIntegrationsDialog.kt:637)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 9;
         $i$f$getDp = 0;
         Modifier var99 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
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
         Modifier modifier$iv$iv = var99;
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
         ColumnScope $this$PanelSliderRow_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelSliderRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 294668455, "C639@26812L365,646@27186L219:DesktopIntegrationsDialog.kt#crriy5");
         androidx.compose.ui.Alignment.Vertical $i$f$getDpx = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, $i$f$getDpx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var61/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$PanelSliderRow_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$PanelSliderRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -177168453, "C640@26878L193,644@27146L10,644@27084L83:DesktopIntegrationsDialog.kt#crriy5");
         Modifier modifier$ivx = RowScope.weight$default($this$PanelSliderRow_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxxxx = $composerxx;
         int $changed$ivxxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxxxx, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier modifier$iv$ivxx = modifier$ivx;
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
         int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var89/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         ColumnScope $this$PanelSliderRow_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var93/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$PanelSliderRow$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -623116979, "C641@26924L32,642@27010L10,642@26973L84:DesktopIntegrationsDialog.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
            null,
            $composerxxx,
            384 | 14 & $dirty,
            0,
            262138
         );
         TextStyle var94 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
         long var95 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle, null, var95, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var94, $composerxxx, 384 | 14 & $dirty >> 3, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            readout,
            null,
            DesktopAppKt.getDesktopSecondary(),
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
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall(),
            $composerxx,
            384 | 14 & $dirty >> 6,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivx = 26;
         int $i$f$getDpxx = 0;
         modifier$iv = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         DesktopAppKt.DesktopBareSlider(
            value,
            onValueChange,
            modifier$iv,
            range,
            steps,
            null,
            $composerx,
            384 | 14 & $dirty >> 9 | 112 & $dirty >> 15 | 7168 & $dirty >> 3 | 57344 & $dirty >> 3,
            32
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

      ScopeUpdateScope var106 = $composer.endRestartGroup();
      if (var106 != null) {
         var106.updateScope(DesktopIntegrationsDialogKt::PanelSliderRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -308497741, startOffset = 27498, endOffset = 29395)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopChoiceDialog(
      @NotNull String title,
      @NotNull String message,
      @NotNull List<DesktopDiscordSettings.Choice> options,
      @NotNull String selected,
      @NotNull Function1<? super String, Unit> onSelect,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(options, "options");
      Intrinsics.checkNotNullParameter(selected, "selected");
      Intrinsics.checkNotNullParameter(onSelect, "onSelect");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-308497741);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopChoiceDialog)N(title,message,options,selected,onSelect,onDismiss)666@27774L1619,666@27702L1691:DesktopIntegrationsDialog.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(message) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(options) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(selected) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onSelect) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-308497741, $dirty, -1, "com.music.bitchord.desktop.DesktopChoiceDialog (DesktopIntegrationsDialog.kt:665)");
         }

         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            380,
            true,
            false,
            ComposableLambdaKt.rememberComposableLambda(-2032693964, true, DesktopIntegrationsDialogKt::DesktopChoiceDialog$lambda$0, $composer, 54),
            $composer,
            25008 | 14 & $dirty >> 15,
            8
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopIntegrationsDialogKt::DesktopChoiceDialog$lambda$1);
      }
   }

   private static final Unit DesktopIntegrationsDialog$lambda$6$0$0$0(MutableState $choosing$delegate, DiscordChoice it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopIntegrationsDialog$lambda$2($choosing$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$6$0$1$0(MutableState $editing$delegate, DiscordField it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopIntegrationsDialog$lambda$5($editing$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$7$0$0(DiscordChoice $choice, MutableState $choosing$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $choice.getOnSelect().invoke(it);
      DesktopIntegrationsDialog$lambda$2($choosing$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$7$1$0(MutableState $choosing$delegate) {
      DesktopIntegrationsDialog$lambda$2($choosing$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$8$0$0(DiscordField $field, MutableState $editing$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $field.getOnSave().invoke(it);
      DesktopIntegrationsDialog$lambda$5($editing$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$8$1$0(MutableState $editing$delegate) {
      DesktopIntegrationsDialog$lambda$5($editing$delegate, null);
      return Unit.INSTANCE;
   }

   private static final DiscordChoice DesktopIntegrationsDialog$lambda$1(MutableState<DiscordChoice> $choosing$delegate) {
      State $this$getValue$iv = $choosing$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DiscordChoice)$this$getValue$iv.getValue();
   }

   private static final void DesktopIntegrationsDialog$lambda$2(MutableState<DiscordChoice> $choosing$delegate, DiscordChoice var1) {
      MutableState $this$setValue$iv = $choosing$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final DiscordField DesktopIntegrationsDialog$lambda$4(MutableState<DiscordField> $editing$delegate) {
      State $this$getValue$iv = $editing$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DiscordField)$this$getValue$iv.getValue();
   }

   private static final void DesktopIntegrationsDialog$lambda$5(MutableState<DiscordField> $editing$delegate, DiscordField var1) {
      MutableState $this$setValue$iv = $editing$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -877262446, startOffset = 2617, endOffset = 3642)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopIntegrationsDialog$lambda$6(
      Song $song,
      String $audioQuality,
      Function0 $onOpenDiscordToken,
      Function0 $onOpenLastfm,
      Function0 $onOpenListenBrainz,
      MutableState $choosing$delegate,
      MutableState $editing$delegate,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C66@2647L34,66@2697L21,65@2627L692,78@3328L17,80@3416L17,79@3354L282:DesktopIntegrationsDialog.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -877262446, $dirty, -1, "com.music.bitchord.desktop.DesktopIntegrationsDialog.<anonymous> (DesktopIntegrationsDialog.kt:65)"
            );
         }

         int $this$dp$iv = 620;
         int $i$f$getDp = 0;
         Modifier var60 = ScrollKt.verticalScroll$default(
            DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
               $this$DesktopDialogPanel, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, false, $composer, 48 | 14 & $dirty, 6
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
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
         Modifier modifier$iv$iv = var60;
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
         ColumnScope $this$DesktopIntegrationsDialog_u24lambda_u246_u240 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            1636381959,
            "C70@2871L10,73@3034L17,73@3059L17,68@2745L376,75@3200L17,75@3228L16,75@3134L111,76@3258L51:DesktopIntegrationsDialog.kt#crriy5"
         );
         String var40 = DesktopStrings.INSTANCE.get("account_integrations", "Account & integrations");
         TextStyle $this$cache$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         FontWeight invalid$iv = FontWeight.Companion.getSemiBold();
         long var43 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Companion var45 = Modifier.Companion;
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         float value$iv = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), $composerx, 6
         );
         $i$f$getDpx = 20;
         int $i$f$getDpxx = 0;
         float var102 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx), $composerx, 6
         );
         $i$f$getDpxx = 18;
         int $i$f$getDpxxx = 0;
         float var104 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $i$f$getDpxxx = 12;
         int $i$f$getDpxxxx = 0;
         float var108 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxx);
         Modifier var52 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var45, value$iv, var104, var102, var108);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var40, var52, var43, null, 0L, null, invalid$iv, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$cache$iv, $composerx, 1573248, 0, 131000
         );
         Song var10000 = $song;
         String var10001 = $audioQuality;
         Function0 var10002 = $onOpenDiscordToken;
         ComposerKt.sourceInformationMarkerStart($composerx, 1438273849, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var96 = $composerx;
         boolean invalid$ivx = false;
         int $i$f$cache = 0;
         Object it$iv = var96.rememberedValue();
         int var110/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (it$iv == Composer.Companion.getEmpty()) {
            Function0 var55 = $onOpenDiscordToken;
            String var56 = $audioQuality;
            Song var57 = $song;
            int var100/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$1$1$1 */ = 0;
            Function1 var58 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$6$0$0$0;
            var10000 = var57;
            var10001 = var56;
            var10002 = var55;
            Object value$ivx = var58;
            var96.updateRememberedValue(value$ivx);
            var10003 = (Function1)value$ivx;
         } else {
            var10003 = (Function1)it$iv;
         }

         Function1 var94 = var10003;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var10003 = var94;
         ComposerKt.sourceInformationMarkerStart($composerx, 1438274744, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var97 = $composerx;
         boolean invalid$ivxx = false;
         $i$f$cache = 0;
         it$iv = var97.rememberedValue();
         int var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10004;
         if (it$iv == Composer.Companion.getEmpty()) {
            Function1 var117 = var94;
            Function0 var114 = var10002;
            String var115 = var10001;
            Song var116 = var10000;
            int var101/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$1$1$2 */ = 0;
            Function1 var59 = DesktopIntegrationsDialogKt::DesktopIntegrationsDialog$lambda$6$0$1$0;
            var10000 = var116;
            var10001 = var115;
            var10002 = var114;
            var10003 = var117;
            Object value$ivx = var59;
            var97.updateRememberedValue(value$ivx);
            var10004 = value$ivx;
         } else {
            var10004 = it$iv;
         }

         Function1 var95 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DiscordSection(var10000, var10001, var10002, var10003, var95, $composerx, 27648);
         ScrobblingSection($onOpenLastfm, $onOpenListenBrainz, $composerx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         Modifier var118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         float var119 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var63 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var118, var119, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var67 = Arrangement.INSTANCE.getEnd();
         $composer$iv = $composer;
         $changed$iv = 48;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         measurePolicy$iv = RowKt.rowMeasurePolicy(var67, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         modifier$iv$iv = var63;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = $composer$iv;
         $changed$iv$iv = 112 & $changed$iv << 3;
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
         var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var35/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$ivx;
         RowScope $this$DesktopIntegrationsDialog_u24lambda_u246_u241 = RowScopeInstance.INSTANCE;
         var39/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$DesktopIntegrationsDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -177390834, "C83@3531L95:DesktopIntegrationsDialog.kt#crriy5");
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
            ComposableSingletons$DesktopIntegrationsDialogKt.INSTANCE.getLambda$_1741731277$desktopApp/* $VF was: getLambda$-1741731277$desktopApp */(),
            $composerx,
            805306368,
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

      return Unit.INSTANCE;
   }

   private static final Unit DesktopIntegrationsDialog$lambda$9(
      Song $song,
      String $audioQuality,
      Function0 $onOpenLastfm,
      Function0 $onOpenListenBrainz,
      Function0 $onOpenDiscordToken,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopIntegrationsDialog(
         $song,
         $audioQuality,
         $onOpenLastfm,
         $onOpenListenBrainz,
         $onOpenDiscordToken,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final String DiscordSection$lambda$16$0$0$0(State $status$delegate) {
      return DiscordSection$lambda$6($status$delegate);
   }

   private static final Unit DiscordSection$lambda$16$0$0(Function1 $onChoose, State $status$delegate) {
      $onChoose.invoke(
         new DiscordChoice(
            DesktopStrings.INSTANCE.get("status", "Status"),
            DesktopStrings.INSTANCE.get("status_dialog_message", "What your account shows while presence is active."),
            DesktopDiscordSettings.INSTANCE.getStatuses(),
            DesktopIntegrationsDialogKt::DiscordSection$lambda$16$0$0$0,
            (Function1<? super String, Unit>)(new Function1<String, Unit>(DesktopDiscordSettings.INSTANCE) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopDiscordSettings)this.receiver).setStatus(p0);
               }
            })
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DiscordSection$lambda$16$1$0$0(State $activityType$delegate) {
      return DiscordSection$lambda$7($activityType$delegate);
   }

   private static final Unit DiscordSection$lambda$16$1$0(Function1 $onChoose, State $activityType$delegate) {
      $onChoose.invoke(
         new DiscordChoice(
            DesktopStrings.INSTANCE.get("activity", "Activity"),
            DesktopStrings.INSTANCE.get("activity_dialog_message", "The verb shown above the card."),
            DesktopDiscordSettings.INSTANCE.getActivities(),
            DesktopIntegrationsDialogKt::DiscordSection$lambda$16$1$0$0,
            (Function1<? super String, Unit>)(new Function1<String, Unit>(DesktopDiscordSettings.INSTANCE) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopDiscordSettings)this.receiver).setActivityType(p0);
               }
            })
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DiscordSection$lambda$16$3$0$0(State $activityName$delegate) {
      return DiscordSection$lambda$8($activityName$delegate);
   }

   private static final Unit DiscordSection$lambda$16$3$0(Function1 $onEdit, State $activityName$delegate) {
      String var10003 = DesktopStrings.INSTANCE.get("name", "Name");
      DesktopStrings var10004 = DesktopStrings.INSTANCE;
      Object[] var2 = new Object[]{"BitChord"};
      $onEdit.invoke(
         new DiscordField(
            var10003,
            var10004.format("d_what_follows_the_verb_on_the_profile", var2, "What follows the verb on the profile. Leave it empty to use %1$s."),
            "BitChord",
            DesktopIntegrationsDialogKt::DiscordSection$lambda$16$3$0$0,
            (Function1<? super String, Unit>)(new Function1<String, Unit>(DesktopDiscordSettings.INSTANCE) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopDiscordSettings)this.receiver).setActivityName(p0);
               }
            })
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DiscordSection$lambda$17$2$0$0(State $button1Text$delegate) {
      return DiscordSection$lambda$9($button1Text$delegate);
   }

   private static final Unit DiscordSection$lambda$17$2$0(Function1 $onEdit, State $button1Text$delegate) {
      $onEdit.invoke(
         new DiscordField(
            DesktopStrings.INSTANCE.get("first_button", "First button"),
            DesktopStrings.INSTANCE.get("discord_button_variables", "{song_name}, {artist_name} and {album_name} are replaced with the current track."),
            "Listen on YouTube Music",
            DesktopIntegrationsDialogKt::DiscordSection$lambda$17$2$0$0,
            (Function1<? super String, Unit>)(new Function1<String, Unit>(DesktopDiscordSettings.INSTANCE) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopDiscordSettings)this.receiver).setButton1Text(p0);
               }
            })
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DiscordSection$lambda$17$5$0$0(State $button2Text$delegate) {
      return DiscordSection$lambda$11($button2Text$delegate);
   }

   private static final Unit DiscordSection$lambda$17$5$0(Function1 $onEdit, State $button2Text$delegate) {
      $onEdit.invoke(
         new DiscordField(
            DesktopStrings.INSTANCE.get("second_button", "Second button"),
            DesktopStrings.INSTANCE.get("discord_button_variables", "{song_name}, {artist_name} and {album_name} are replaced with the current track."),
            "Visit BitChord",
            DesktopIntegrationsDialogKt::DiscordSection$lambda$17$5$0$0,
            (Function1<? super String, Unit>)(new Function1<String, Unit>(DesktopDiscordSettings.INSTANCE) {
               public final void invoke(String p0) {
                  Intrinsics.checkNotNullParameter(p0, "p0");
                  ((DesktopDiscordSettings)this.receiver).setButton2Text(p0);
               }
            })
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit DiscordSection$lambda$19$0$0(Function0 $onOpenDiscordToken, State $token$delegate) {
      if (StringsKt.isBlank(DiscordSection$lambda$1($token$delegate))) {
         $onOpenDiscordToken.invoke();
      } else {
         DesktopDiscordRpc.INSTANCE.signOut();
      }

      return Unit.INSTANCE;
   }

   private static final boolean DiscordSection$lambda$0(State<Boolean> $local$delegate) {
      State $this$getValue$iv = $local$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$1(State<String> $token$delegate) {
      State $this$getValue$iv = $token$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$2(State<String> $username$delegate) {
      State $this$getValue$iv = $username$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$3(State<Boolean> $rpcEnabled$delegate) {
      State $this$getValue$iv = $rpcEnabled$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$4(State<Boolean> $useDetails$delegate) {
      State $this$getValue$iv = $useDetails$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$5(State<Boolean> $advanced$delegate) {
      State $this$getValue$iv = $advanced$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$6(State<String> $status$delegate) {
      State $this$getValue$iv = $status$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$7(State<String> $activityType$delegate) {
      State $this$getValue$iv = $activityType$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$8(State<String> $activityName$delegate) {
      State $this$getValue$iv = $activityName$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$9(State<String> $button1Text$delegate) {
      State $this$getValue$iv = $button1Text$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$10(State<Boolean> $button1Visible$delegate) {
      State $this$getValue$iv = $button1Visible$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String DiscordSection$lambda$11(State<String> $button2Text$delegate) {
      State $this$getValue$iv = $button2Text$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$12(State<Boolean> $button2Visible$delegate) {
      State $this$getValue$iv = $button2Visible$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DiscordSection$lambda$13(State<Boolean> $showAudioQuality$delegate) {
      State $this$getValue$iv = $showAudioQuality$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = -375253778, startOffset = 5840, endOffset = 7666)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DiscordSection$lambda$15(
      boolean $connected,
      State $local$delegate,
      State $username$delegate,
      State $rpcEnabled$delegate,
      State $useDetails$delegate,
      State $showAudioQuality$delegate,
      State $advanced$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer,
         "C150@6331L29,140@5850L521,152@6380L17,158@6732L37,153@6406L374,160@6789L17,169@7218L43,161@6815L457,171@7281L17,177@7610L39,172@7307L353:DesktopIntegrationsDialog.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-375253778, $changed, -1, "com.music.bitchord.desktop.DiscordSection.<anonymous> (DesktopIntegrationsDialog.kt:140)");
         }

         String var9 = DesktopStrings.INSTANCE.get("show_what_playing", "Show what I am playing");
         String var10 = !$connected
            ? "Connect an account first"
            : (
               DiscordSection$lambda$0($local$delegate)
                  ? "Sharing through the Discord app on this computer"
                  : (!StringsKt.isBlank(DiscordSection$lambda$2($username$delegate)) ? "Sharing as @" + DiscordSection$lambda$2($username$delegate) : null)
            );
         boolean var11 = DiscordSection$lambda$3($rpcEnabled$delegate) && $connected;
         DesktopDiscordRpc var13 = DesktopDiscordRpc.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 158387947, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance(var13);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var20/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$2$1 */ = 0;
            Object value$iv = new Function1<Boolean, Unit>(var13) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordRpc)this.receiver).setEnabled(p0);
               }
            };
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         KFunction var14 = (KFunction)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         KFunction var12 = var14;
         PanelSwitchRow(var9, var10, var11, (Function1<? super Boolean, Unit>)var12, $connected, null, $composer, 0, 32);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var9 = DesktopStrings.INSTANCE.get("lead_with_song", "Lead with the song");
         var10 = DesktopStrings.INSTANCE.get("lead_with_song_subtitle", "Puts the title on the bold line instead of the artist");
         var11 = DiscordSection$lambda$4($useDetails$delegate);
         boolean var32 = $connected && DiscordSection$lambda$3($rpcEnabled$delegate);
         DesktopDiscordSettings var38 = DesktopDiscordSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 158400787, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var44 = $composer;
         boolean invalid$ivx = $composer.changedInstance(var38);
         it$iv = 0;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var44.rememberedValue();
         int var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10000 = var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var59/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$2$2 */ = 0;
            Object value$iv = new Function1<Boolean, Unit>(var38) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordSettings)this.receiver).setUseDetails(p0);
               }
            };
            var44.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         KFunction var41 = (KFunction)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         KFunction var35 = var41;
         PanelSwitchRow(var9, var10, var11, (Function1<? super Boolean, Unit>)var35, var32, null, $composer, 0, 32);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var9 = DesktopStrings.INSTANCE.get("discord_show_audio_quality", "Show audio quality");
         var10 = DesktopStrings.INSTANCE.get("discord_show_audio_quality_subtitle", "Hi-Res, lossless and Dolby specs on the presence card");
         var11 = DiscordSection$lambda$13($showAudioQuality$delegate);
         boolean var33 = $connected && DiscordSection$lambda$3($rpcEnabled$delegate);
         DesktopDiscordSettings var39 = DesktopDiscordSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 158416345, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var45 = $composer;
         invalid$ivx = $composer.changedInstance(var39);
         it$iv = 0;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var45.rememberedValue();
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10000 = var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var60/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$2$3 */ = 0;
            Object value$iv = new Function1<Boolean, Unit>(var39) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordSettings)this.receiver).setShowAudioQuality(p0);
               }
            };
            var45.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         KFunction var42 = (KFunction)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         KFunction var36 = var42;
         PanelSwitchRow(var9, var10, var11, (Function1<? super Boolean, Unit>)var36, var33, null, $composer, 0, 32);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var9 = DesktopStrings.INSTANCE.get("customize_card", "Customize the card");
         var10 = DesktopStrings.INSTANCE.get("customize_card_subtitle", "Status, wording and both buttons");
         var11 = DiscordSection$lambda$5($advanced$delegate);
         boolean var34 = $connected && DiscordSection$lambda$3($rpcEnabled$delegate);
         DesktopDiscordSettings var40 = DesktopDiscordSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 158428885, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var46 = $composer;
         invalid$ivx = $composer.changedInstance(var40);
         it$iv = 0;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var46.rememberedValue();
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10000 = var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var61/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$2$4 */ = 0;
            Object value$iv = new Function1<Boolean, Unit>(var40) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordSettings)this.receiver).setAdvancedMode(p0);
               }
            };
            var46.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         KFunction var43 = (KFunction)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         KFunction var37 = var43;
         PanelSwitchRow(var9, var10, var11, (Function1<? super Boolean, Unit>)var37, var34, null, $composer, 0, 32);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1334377933, startOffset = 7755, endOffset = 9822)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DiscordSection$lambda$16(
      Function1 $onChoose,
      State $status$delegate,
      State $activityType$delegate,
      Function1 $onEdit,
      State $activityName$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer,
         "C183@7837L497,183@7769L565,194@8347L17,195@8455L498,195@8377L576,206@8966L17,207@9076L736,207@8996L816:DesktopIntegrationsDialog.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1334377933, $changed, -1, "com.music.bitchord.desktop.DiscordSection.<anonymous> (DesktopIntegrationsDialog.kt:183)");
         }

         String var10000 = "Status";
         String var10001 = DesktopDiscordSettings.INSTANCE.statusLabel(DiscordSection$lambda$6($status$delegate));
         ComposerKt.sourceInformationMarkerStart($composer, 1858031012, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onChoose) | $composer.changed($status$delegate);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var16 = var10001;
            String var15 = "Status";
            int var13/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$3$1 */ = 0;
            Function0 var17 = DesktopIntegrationsDialogKt::DiscordSection$lambda$16$0$0;
            var10000 = var15;
            var10001 = var16;
            Object value$iv = var17;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function0 var7 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelValueRow(var10000, var10001, var7, $composer, 6);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = "Activity";
         var10001 = DesktopDiscordSettings.INSTANCE.activityLabel(DiscordSection$lambda$7($activityType$delegate));
         ComposerKt.sourceInformationMarkerStart($composer, 1858050789, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onChoose) | $composer.changed($activityType$delegate);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var39 = var10001;
            String var36 = "Activity";
            int var32/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$3$2 */ = 0;
            Function0 var41 = DesktopIntegrationsDialogKt::DiscordSection$lambda$16$1$0;
            var10000 = var36;
            var10001 = var39;
            Object value$iv = var41;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         var7 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelValueRow(var10000, var10001, var7, $composer, 6);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = "Name";
         CharSequence var19 = DiscordSection$lambda$8($activityName$delegate);
         if (var19.length() == 0) {
            String var37 = "Name";
            int var22/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$DiscordSection$3$3 */ = 0;
            var10001 = "BitChord";
            var10000 = var37;
         } else {
            var10001 = var19;
         }

         var10001 = var10001;
         ComposerKt.sourceInformationMarkerStart($composer, 1858070899, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onEdit) | $composer.changed($activityName$delegate);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var40 = var10001;
            String var38 = var10000;
            int var33/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$3$4 */ = 0;
            Function0 var42 = DesktopIntegrationsDialogKt::DiscordSection$lambda$16$3$0;
            var10000 = var38;
            var10001 = var40;
            Object value$iv = var42;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         var7 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelValueRow(var10000, var10001, var7, $composer, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 420119260, startOffset = 10088, endOffset = 12037)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DiscordSection$lambda$17(
      Function1 $onEdit,
      State $button1Text$delegate,
      State $button2Text$delegate,
      State $button1Visible$delegate,
      State $button2Visible$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer, "C234@10358L41,235@10427L599,230@10102L939,247@11054L17,252@11342L41,253@11411L601,248@11084L943:DesktopIntegrationsDialog.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(420119260, $changed, -1, "com.music.bitchord.desktop.DiscordSection.<anonymous> (DesktopIntegrationsDialog.kt:230)");
         }

         String var10000 = DesktopStrings.INSTANCE.get("first_button", "First button");
         CharSequence var7 = DiscordSection$lambda$9($button1Text$delegate);
         CharSequence var10001;
         if (var7.length() == 0) {
            String var16 = var10000;
            int var8/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$DiscordSection$4$1 */ = 0;
            var10001 = "Listen on YouTube Music";
            var10000 = var16;
         } else {
            var10001 = var7;
         }

         var10001 = var10001;
         boolean var10002 = DiscordSection$lambda$10($button1Visible$delegate);
         DesktopDiscordSettings var22 = DesktopDiscordSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 7691717, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer invalid$iv = $composer;
         boolean invalid$ivx = $composer.changedInstance(var22);
         int $i$f$cache = 0;
         Object it$iv = invalid$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var18 = var10002;
            String var17 = var10001;
            String var51 = var10000;
            int var14/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$4$2 */ = 0;
            KFunction var19 = new Function1<Boolean, Unit>(var22) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordSettings)this.receiver).setButton1Visible(p0);
               }
            };
            var10000 = var51;
            var10001 = var17;
            var10002 = var18;
            Object value$iv = var19;
            invalid$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         KFunction var27 = (KFunction)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function1 var72 = (Function1)var27;
         boolean var10004 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 7694483, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var28 = $composer;
         boolean invalid$ivxx = $composer.changed($onEdit) | $composer.changed($button1Text$delegate);
         invalid$ivx = (boolean)0;
         $i$f$cache = (int)var28.rememberedValue();
         it$iv = 0;
         Object var10005;
         if (!invalid$ivxx && $i$f$cache != Composer.Companion.getEmpty()) {
            var10005 = $i$f$cache;
         } else {
            boolean var20 = false;
            Function1 var62 = var72;
            boolean var59 = var10002;
            String var56 = var10001;
            String var52 = var10000;
            var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Function0 var21 = DesktopIntegrationsDialogKt::DiscordSection$lambda$17$2$0;
            var10000 = var52;
            var10001 = var56;
            var10002 = var59;
            var72 = var62;
            var10004 = var20;
            Object value$iv = var21;
            var28.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var23 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSwitchRow(var10000, var10001, var10002, var72, var10004, var23, $composer, 0, 16);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = DesktopStrings.INSTANCE.get("second_button", "Second button");
         var7 = DiscordSection$lambda$11($button2Text$delegate);
         if (var7.length() == 0) {
            String var53 = var10000;
            int var29/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$DiscordSection$4$4 */ = 0;
            var10001 = "Visit BitChord";
            var10000 = var53;
         } else {
            var10001 = var7;
         }

         var10001 = var10001;
         var10002 = DiscordSection$lambda$12($button2Visible$delegate);
         DesktopDiscordSettings var25 = DesktopDiscordSettings.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 7723205, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         invalid$iv = $composer;
         boolean invalid$ivxxx = $composer.changedInstance(var25);
         $i$f$cache = 0;
         it$iv = invalid$iv.rememberedValue();
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var73;
         if (!invalid$ivxxx && it$iv != Composer.Companion.getEmpty()) {
            var73 = it$iv;
         } else {
            boolean var60 = var10002;
            String var57 = var10001;
            String var54 = var10000;
            int var48/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$4$5 */ = 0;
            KFunction var63 = new Function1<Boolean, Unit>(var25) {
               public final void invoke(boolean p0) {
                  ((DesktopDiscordSettings)this.receiver).setButton2Visible(p0);
               }
            };
            var10000 = var54;
            var10001 = var57;
            var10002 = var60;
            Object value$iv = var63;
            invalid$iv.updateRememberedValue(value$iv);
            var73 = value$iv;
         }

         var27 = (KFunction)var73;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function1 var74 = (Function1)var27;
         var10004 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 7725973, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer var31 = $composer;
         boolean invalid$ivxxxx = $composer.changed($onEdit) | $composer.changed($button2Text$delegate);
         invalid$ivxxx = (boolean)0;
         $i$f$cache = (int)var31.rememberedValue();
         it$iv = 0;
         if (!invalid$ivxxxx && $i$f$cache != Composer.Companion.getEmpty()) {
            var10005 = $i$f$cache;
         } else {
            boolean var65 = false;
            Function1 var64 = var74;
            boolean var61 = var10002;
            String var58 = var10001;
            String var55 = var10000;
            var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Function0 var66 = DesktopIntegrationsDialogKt::DiscordSection$lambda$17$5$0;
            var10000 = var55;
            var10001 = var58;
            var10002 = var61;
            var74 = var64;
            var10004 = var65;
            Object value$iv = var66;
            var31.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var26 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSwitchRow(var10000, var10001, var10002, var74, var10004, var26, $composer, 0, 16);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 435528919, startOffset = 12204, endOffset = 12715)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DiscordSection$lambda$18(
      Song $song,
      String $audioQuality,
      State $activityName$delegate,
      State $activityType$delegate,
      State $useDetails$delegate,
      State $showAudioQuality$delegate,
      State $button1Text$delegate,
      State $button1Visible$delegate,
      State $button2Text$delegate,
      State $button2Visible$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C273@12214L495:DesktopIntegrationsDialog.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(435528919, $changed, -1, "com.music.bitchord.desktop.DiscordSection.<anonymous> (DesktopIntegrationsDialog.kt:273)");
         }

         Song var10000 = $song;
         CharSequence var12 = DiscordSection$lambda$8($activityName$delegate);
         CharSequence var10001;
         if (var12.length() == 0) {
            Song var16 = $song;
            int var13/* $VF was: $i$a$-ifEmpty-DesktopIntegrationsDialogKt$DiscordSection$5$1 */ = 0;
            var10001 = "BitChord";
            var10000 = var16;
         } else {
            var10001 = var12;
         }

         var10001 = var10001;
         String var10002 = DesktopDiscordSettings.INSTANCE.activityVerb(DiscordSection$lambda$7($activityType$delegate));
         boolean var10003 = DiscordSection$lambda$4($useDetails$delegate);
         String var21 = $audioQuality;
         boolean var19 = var10003;
         String var18 = var10002;
         String var17 = var10001;
         Song var22 = var10000;
         int var15/* $VF was: $i$a$-takeIf-DesktopIntegrationsDialogKt$DiscordSection$5$2 */ = 0;
         boolean var20 = DiscordSection$lambda$13($showAudioQuality$delegate);
         String var10004 = var20 ? var21 : null;
         if ((var20 ? var21 : null) == null) {
            var10004 = $song != null ? $song.getAlbumName() : null;
         }

         RichPresencePreview(
            var22,
            var17,
            var18,
            var19,
            var10004,
            DiscordSection$lambda$9($button1Text$delegate),
            DiscordSection$lambda$10($button1Visible$delegate),
            DiscordSection$lambda$11($button2Text$delegate),
            DiscordSection$lambda$12($button2Visible$delegate),
            $composer,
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

   @FunctionKeyMeta(key = 2135184604, startOffset = 13080, endOffset = 13591)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DiscordSection$lambda$19(
      State $token$delegate, Function0 $onOpenDiscordToken, State $username$delegate, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C301@13488L78,293@13094L487:DesktopIntegrationsDialog.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2135184604, $changed, -1, "com.music.bitchord.desktop.DiscordSection.<anonymous> (DesktopIntegrationsDialog.kt:293)");
         }

         String var10000 = StringsKt.isBlank(DiscordSection$lambda$1($token$delegate)) ? "Enter a token instead" : "Disconnect";
         String var10001 = StringsKt.isBlank(DiscordSection$lambda$1($token$delegate))
            ? "Use this if Discord is not running on this computer"
            : "Signed in as @" + DiscordSection$lambda$2($username$delegate);
         boolean var10002 = !StringsKt.isBlank(DiscordSection$lambda$1($token$delegate));
         ComposerKt.sourceInformationMarkerStart($composer, -1081949910, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($token$delegate) | $composer.changed($onOpenDiscordToken);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var15 = var10002;
            String var14 = var10001;
            String var13 = var10000;
            int var11/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DiscordSection$6$1 */ = 0;
            Function0 var16 = DesktopIntegrationsDialogKt::DiscordSection$lambda$19$0$0;
            var10000 = var13;
            var10001 = var14;
            var10002 = var15;
            Object value$iv = var16;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function0 var5 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelActionRow(var10000, var10001, var10002, var5, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DiscordSection$lambda$20(
      Song $song, String $audioQuality, Function0 $onOpenDiscordToken, Function1 $onChoose, Function1 $onEdit, int $$changed, Composer $composer, int $force
   ) {
      DiscordSection($song, $audioQuality, $onOpenDiscordToken, $onChoose, $onEdit, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$5$0$0(Function0 $onOpenListenBrainz, State $lbToken$delegate, boolean checked) {
      if (checked && StringsKt.isBlank(ScrobblingSection$lambda$4($lbToken$delegate))) {
         $onOpenListenBrainz.invoke();
      } else {
         DesktopScrobbleSettings.INSTANCE.setListenBrainzEnabled(checked);
      }

      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$5$3$0(boolean $signedIn, Function0 $onOpenLastfm, boolean checked) {
      if (checked && !$signedIn) {
         $onOpenLastfm.invoke();
      } else {
         DesktopScrobbleSettings.INSTANCE.setLastfmEnabled(checked);
      }

      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$5$4$0(boolean $signedIn, Function0 $onOpenLastfm) {
      if ($signedIn) {
         DesktopScrobbleSettings.INSTANCE.signOutOfLastfm();
      } else {
         $onOpenLastfm.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final boolean ScrobblingSection$lambda$5$1(State<Boolean> $primaryOnly$delegate) {
      State $this$getValue$iv = $primaryOnly$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean ScrobblingSection$lambda$5$5(State<Boolean> $scrobble$delegate) {
      State $this$getValue$iv = $scrobble$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean ScrobblingSection$lambda$5$6(State<Boolean> $nowPlaying$delegate) {
      State $this$getValue$iv = $nowPlaying$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean ScrobblingSection$lambda$5$7(State<Boolean> $primaryOnly$delegate) {
      State $this$getValue$iv = $primaryOnly$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit ScrobblingSection$lambda$9$0$0(float it) {
      DesktopScrobbleSettings.INSTANCE.setMinDuration(MathKt.roundToInt(it));
      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$9$1$0(float it) {
      DesktopScrobbleSettings.INSTANCE.setDelayPercent(it);
      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$9$2$0(float it) {
      DesktopScrobbleSettings.INSTANCE.setDelaySeconds(MathKt.roundToInt(it));
      return Unit.INSTANCE;
   }

   private static final boolean ScrobblingSection$lambda$0(State<Boolean> $lastfmEnabled$delegate) {
      State $this$getValue$iv = $lastfmEnabled$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String ScrobblingSection$lambda$1(State<String> $lastfmUser$delegate) {
      State $this$getValue$iv = $lastfmUser$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String ScrobblingSection$lambda$2(State<String> $lastfmSession$delegate) {
      State $this$getValue$iv = $lastfmSession$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final boolean ScrobblingSection$lambda$3(State<Boolean> $lbEnabled$delegate) {
      State $this$getValue$iv = $lbEnabled$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String ScrobblingSection$lambda$4(State<String> $lbToken$delegate) {
      State $this$getValue$iv = $lbToken$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = -2004151513, startOffset = 14286, endOffset = 17853)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ScrobblingSection$lambda$5(
      State $lbToken$delegate,
      Function0 $onOpenListenBrainz,
      boolean $signedIn,
      Function0 $onOpenLastfm,
      State $lbEnabled$delegate,
      State $lastfmUser$delegate,
      State $lastfmEnabled$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer, "C327@14517L174,323@14296L448,343@15368L17,351@15649L138,354@15811L107,344@15394L535:DesktopIntegrationsDialog.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2004151513, $changed, -1, "com.music.bitchord.desktop.ScrobblingSection.<anonymous> (DesktopIntegrationsDialog.kt:323)");
         }

         String var10000 = "ListenBrainz";
         String var10001 = ScrobblingSection$lambda$3($lbEnabled$delegate) && !StringsKt.isBlank(ScrobblingSection$lambda$4($lbToken$delegate))
            ? "Connected"
            : "Enter a token to enable";
         boolean var10002 = ScrobblingSection$lambda$3($lbEnabled$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -1844247819, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer nowPlaying$delegate = $composer;
         boolean invalid$iv = $composer.changed($lbToken$delegate) | $composer.changed($onOpenListenBrainz);
         int $i$f$cache = 0;
         Object it$iv = nowPlaying$delegate.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = (Function1)it$iv;
         } else {
            boolean var23 = var10002;
            String var22 = var10001;
            String var21 = "ListenBrainz";
            int var15/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$1 */ = 0;
            Function1 var24 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$5$0$0;
            var10000 = var21;
            var10001 = var22;
            var10002 = var23;
            Object value$iv = var24;
            nowPlaying$delegate.updateRememberedValue(value$iv);
            var10003 = (Function1)value$iv;
         }

         Function1 scrobble$delegate = var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSwitchRow(var10000, var10001, var10002, scrobble$delegate, false, $onOpenListenBrainz, $composer, 6, 16);
         if (ScrobblingSection$lambda$3($lbEnabled$delegate) && !StringsKt.isBlank(ScrobblingSection$lambda$4($lbToken$delegate))) {
            $composer.startReplaceGroup(-1336822556);
            ComposerKt.sourceInformation($composer, "334@14806L17,335@14909L16,340@15277L57,336@14938L411");
            DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
            State primaryOnly$delegate = SnapshotStateKt.collectAsState(
               DesktopScrobbleSettings.INSTANCE.getListenBrainzPrimaryArtistOnly(), null, $composer, 0, 1
            );
            var10000 = DesktopStrings.INSTANCE.get("scrobble_primary_artist_only", "Only scrobble primary artist");
            var10001 = DesktopStrings.INSTANCE.get("scrobble_primary_artist_only_subtitle", "Use the first artist when a track credits multiple artists");
            var10002 = ScrobblingSection$lambda$5$1(primaryOnly$delegate);
            DesktopScrobbleSettings var31 = DesktopScrobbleSettings.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1844223616, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var39 = $composer;
            it$iv = $composer.changedInstance(var31);
            var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object it$ivx = var39.rememberedValue();
            int var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
               var10003 = it$ivx;
            } else {
               boolean var91 = var10002;
               String var85 = var10001;
               String var79 = var10000;
               int var17/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$2 */ = 0;
               KFunction var97 = new Function1<Boolean, Unit>(var31) {
                  public final void invoke(boolean p0) {
                     ((DesktopScrobbleSettings)this.receiver).setListenBrainzPrimaryArtistOnly(p0);
                  }
               };
               var10000 = var79;
               var10001 = var85;
               var10002 = var91;
               Object value$iv = var97;
               var39.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            KFunction var35 = (KFunction)var10003;
            ComposerKt.sourceInformationMarkerEnd($composer);
            PanelSwitchRow(var10000, var10001, var10002, (Function1<? super Boolean, Unit>)var35, false, null, $composer, 0, 48);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1336277669);
            $composer.endReplaceGroup();
         }

         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = "Last.fm";
         var10001 = $signedIn ? "Signed in as " + ScrobblingSection$lambda$1($lastfmUser$delegate) : "Tap to sign in";
         var10002 = ScrobblingSection$lambda$0($lastfmEnabled$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -1844211631, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         nowPlaying$delegate = $composer;
         invalid$iv = $composer.changed($signedIn) | $composer.changed($onOpenLastfm);
         $i$f$cache = 0;
         it$iv = nowPlaying$delegate.rememberedValue();
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var92 = var10002;
            String var86 = var10001;
            String var80 = "Last.fm";
            int var58/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$3 */ = 0;
            Function1 var98 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$5$3$0;
            var10000 = var80;
            var10001 = var86;
            var10002 = var92;
            Object value$iv = var98;
            nowPlaying$delegate.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         scrobble$delegate = (Function1)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10003 = scrobble$delegate;
         boolean var10004 = false;
         ComposerKt.sourceInformationMarkerStart($composer, -1844206478, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         nowPlaying$delegate = $composer;
         invalid$iv = $composer.changed($signedIn) | $composer.changed($onOpenLastfm);
         $i$f$cache = 0;
         it$iv = nowPlaying$delegate.rememberedValue();
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            boolean var25 = false;
            Function1 var99 = scrobble$delegate;
            boolean var93 = var10002;
            String var87 = var10001;
            String var81 = var10000;
            int var59/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$4 */ = 0;
            Function0 var26 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$5$4$0;
            var10000 = var81;
            var10001 = var87;
            var10002 = var93;
            var10003 = var99;
            var10004 = var25;
            Object value$iv = var26;
            nowPlaying$delegate.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var29 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSwitchRow(var10000, var10001, var10002, var10003, var10004, var29, $composer, 6, 16);
         if (ScrobblingSection$lambda$0($lastfmEnabled$delegate) && $signedIn) {
            $composer.startReplaceGroup(-1335234736);
            ComposerKt.sourceInformation(
               $composer,
               "364@16433L16,365@16521L16,366@16617L16,367@16646L17,372@16949L42,368@16676L330,374@17019L17,379@17388L51,375@17049L405,381@17467L17,386@17778L44,382@17497L340"
            );
            State scrobble$delegatex = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmScrobble(), null, $composer, 0, 1);
            State nowPlaying$delegatex = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmNowPlaying(), null, $composer, 0, 1);
            State primaryOnly$delegate = SnapshotStateKt.collectAsState(DesktopScrobbleSettings.INSTANCE.getLastfmPrimaryArtistOnly(), null, $composer, 0, 1);
            DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
            var10000 = DesktopStrings.INSTANCE.get("scrobble_tracks", "Scrobble tracks");
            var10001 = DesktopStrings.INSTANCE.get("scrobble_tracks_subtitle", "Log plays to your Last.fm timeline");
            var10002 = ScrobblingSection$lambda$5$5(scrobble$delegatex);
            DesktopScrobbleSettings var42 = DesktopScrobbleSettings.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1844170127, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var54 = $composer;
            boolean invalid$ivx = $composer.changedInstance(var42);
            int $i$f$cachex = 0;
            Object it$ivx = var54.rememberedValue();
            int var72/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var121;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var121 = it$ivx;
            } else {
               boolean var94 = var10002;
               String var88 = var10001;
               String var82 = var10000;
               int var19/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$5 */ = 0;
               KFunction var100 = new Function1<Boolean, Unit>(var42) {
                  public final void invoke(boolean p0) {
                     ((DesktopScrobbleSettings)this.receiver).setLastfmScrobble(p0);
                  }
               };
               var10000 = var82;
               var10001 = var88;
               var10002 = var94;
               Object value$iv = var100;
               var54.updateRememberedValue(value$iv);
               var121 = value$iv;
            }

            it$iv = (KFunction)var121;
            ComposerKt.sourceInformationMarkerEnd($composer);
            PanelSwitchRow(var10000, var10001, var10002, (Function1<? super Boolean, Unit>)it$iv, false, null, $composer, 0, 48);
            DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
            var10000 = DesktopStrings.INSTANCE.get("scrobble_primary_artist_only", "Only scrobble primary artist");
            var10001 = DesktopStrings.INSTANCE.get("scrobble_primary_artist_only_subtitle", "Use the first artist when a track credits multiple artists");
            var10002 = ScrobblingSection$lambda$5$7(primaryOnly$delegate);
            DesktopScrobbleSettings var43 = DesktopScrobbleSettings.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1844156070, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var55 = $composer;
            invalid$ivx = $composer.changedInstance(var43);
            $i$f$cachex = 0;
            it$ivx = var55.rememberedValue();
            var72/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var121 = it$ivx;
            } else {
               boolean var95 = var10002;
               String var89 = var10001;
               String var83 = var10000;
               int var75/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$6 */ = 0;
               KFunction var101 = new Function1<Boolean, Unit>(var43) {
                  public final void invoke(boolean p0) {
                     ((DesktopScrobbleSettings)this.receiver).setLastfmPrimaryArtistOnly(p0);
                  }
               };
               var10000 = var83;
               var10001 = var89;
               var10002 = var95;
               Object value$iv = var101;
               var55.updateRememberedValue(value$iv);
               var121 = value$iv;
            }

            KFunction var49 = (KFunction)var121;
            ComposerKt.sourceInformationMarkerEnd($composer);
            PanelSwitchRow(var10000, var10001, var10002, (Function1<? super Boolean, Unit>)var49, false, null, $composer, 0, 48);
            DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
            var10000 = DesktopStrings.INSTANCE.get("now_playing", "Now playing");
            var10001 = DesktopStrings.INSTANCE.get("lastfm_now_playing_subtitle", "Update Last.fm with what you are listening to");
            var10002 = ScrobblingSection$lambda$5$6(nowPlaying$delegatex);
            DesktopScrobbleSettings var44 = DesktopScrobbleSettings.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1844143597, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var56 = $composer;
            invalid$ivx = $composer.changedInstance(var44);
            $i$f$cachex = 0;
            it$ivx = var56.rememberedValue();
            var72/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var121 = it$ivx;
            } else {
               boolean var96 = var10002;
               String var90 = var10001;
               String var84 = var10000;
               int var76/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$1$7 */ = 0;
               KFunction var102 = new Function1<Boolean, Unit>(var44) {
                  public final void invoke(boolean p0) {
                     ((DesktopScrobbleSettings)this.receiver).setLastfmNowPlaying(p0);
                  }
               };
               var10000 = var84;
               var10001 = var90;
               var10002 = var96;
               Object value$iv = var102;
               var56.updateRememberedValue(value$iv);
               var121 = value$iv;
            }

            KFunction var50 = (KFunction)var121;
            ComposerKt.sourceInformationMarkerEnd($composer);
            PanelSwitchRow(var10000, var10001, var10002, (Function1<? super Boolean, Unit>)var50, false, null, $composer, 0, 48);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1333809573);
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

   private static final int ScrobblingSection$lambda$6(State<Integer> $minDuration$delegate) {
      State $this$getValue$iv = $minDuration$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final float ScrobblingSection$lambda$7(State<Float> $delayPercent$delegate) {
      State $this$getValue$iv = $delayPercent$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final int ScrobblingSection$lambda$8(State<Integer> $delaySeconds$delegate) {
      State $this$getValue$iv = $delaySeconds$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   @FunctionKeyMeta(key = 2070989314, startOffset = 18183, endOffset = 19193)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ScrobblingSection$lambda$9(
      State $minDuration$delegate, State $delayPercent$delegate, State $delaySeconds$delegate, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer,
         "C403@18440L59,396@18197L302,404@18512L17,412@18794L47,405@18542L299,413@18854L17,421@19123L60,414@18884L299:DesktopIntegrationsDialog.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2070989314, $changed, -1, "com.music.bitchord.desktop.ScrobblingSection.<anonymous> (DesktopIntegrationsDialog.kt:396)");
         }

         String var10000 = "Minimum song duration";
         String var10001 = "Shorter songs will not scrobble";
         String var10002 = ScrobblingSection$lambda$6($minDuration$delegate) + "s";
         float var10003 = ScrobblingSection$lambda$6($minDuration$delegate);
         ClosedFloatingPointRange var10004 = RangesKt.rangeTo(15.0F, 120.0F);
         byte var10005 = 20;
         ComposerKt.sourceInformationMarkerStart($composer, 1650880989, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10006;
         if (it$iv == Composer.Companion.getEmpty()) {
            byte var17 = 20;
            ClosedFloatingPointRange var16 = var10004;
            float var15 = var10003;
            String var14 = var10002;
            String var13 = "Shorter songs will not scrobble";
            String var12 = "Minimum song duration";
            int var11/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$2$1 */ = 0;
            Function1 var18 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$9$0$0;
            var10000 = var12;
            var10001 = var13;
            var10002 = var14;
            var10003 = var15;
            var10004 = var16;
            var10005 = var17;
            Object value$iv = var18;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$iv;
         }

         Function1 var5 = (Function1)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSliderRow(var10000, var10001, var10002, var10003, var10004, var10005, var5, $composer, 1769526);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = "Scrobble delay";
         var10001 = "How far into a song to scrobble it";
         var10002 = MathKt.roundToInt(ScrobblingSection$lambda$7($delayPercent$delegate) * 100) + "%";
         var10003 = ScrobblingSection$lambda$7($delayPercent$delegate);
         var10004 = RangesKt.rangeTo(0.1F, 1.0F);
         var10005 = 8;
         ComposerKt.sourceInformationMarkerStart($composer, 1650892305, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            byte var46 = 8;
            ClosedFloatingPointRange var44 = var10004;
            float var42 = var10003;
            String var40 = var10002;
            String var38 = "How far into a song to scrobble it";
            String var36 = "Scrobble delay";
            int var32/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$2$2 */ = 0;
            Function1 var48 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$9$1$0;
            var10000 = var36;
            var10001 = var38;
            var10002 = var40;
            var10003 = var42;
            var10004 = var44;
            var10005 = var46;
            Object value$iv = var48;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$iv;
         }

         var5 = (Function1)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSliderRow(var10000, var10001, var10002, var10003, var10004, var10005, var5, $composer, 1769526);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = "Maximum delay";
         var10001 = "Maximum scrobble delay in seconds";
         var10002 = ScrobblingSection$lambda$8($delaySeconds$delegate) + "s";
         var10003 = ScrobblingSection$lambda$8($delaySeconds$delegate);
         var10004 = RangesKt.rangeTo(30.0F, 300.0F);
         var10005 = 26;
         ComposerKt.sourceInformationMarkerStart($composer, 1650902846, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            byte var47 = 26;
            ClosedFloatingPointRange var45 = var10004;
            float var43 = var10003;
            String var41 = var10002;
            String var39 = "Maximum scrobble delay in seconds";
            String var37 = "Maximum delay";
            int var34/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$ScrobblingSection$2$3 */ = 0;
            Function1 var49 = DesktopIntegrationsDialogKt::ScrobblingSection$lambda$9$2$0;
            var10000 = var37;
            var10001 = var39;
            var10002 = var41;
            var10003 = var43;
            var10004 = var45;
            var10005 = var47;
            Object value$iv = var49;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$iv;
         }

         var5 = (Function1)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PanelSliderRow(var10000, var10001, var10002, var10003, var10004, var10005, var5, $composer, 1769526);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit ScrobblingSection$lambda$10(Function0 $onOpenLastfm, Function0 $onOpenListenBrainz, int $$changed, Composer $composer, int $force) {
      ScrobblingSection($onOpenLastfm, $onOpenListenBrainz, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit RichPresencePreview$lambda$1(
      Song $song,
      String $heading,
      String $verb,
      boolean $useDetails,
      String $largeText,
      String $button1Text,
      boolean $button1Visible,
      String $button2Text,
      boolean $button2Visible,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      RichPresencePreview(
         $song,
         $heading,
         $verb,
         $useDetails,
         $largeText,
         $button1Text,
         $button1Visible,
         $button2Text,
         $button2Visible,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit PreviewButton$lambda$1(String $label, int $$changed, Composer $composer, int $force) {
      PreviewButton($label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PanelGroup$lambda$1(
      String $header, String $footer, boolean $boxed, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PanelGroup($header, $footer, $boxed, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit PanelSwitchRow$lambda$0$0(Function0 $onClick, Function1 $onCheckedChange, boolean $checked) {
      if ($onClick != null) {
         $onClick.invoke();
      } else {
         $onCheckedChange.invoke(!$checked);
      }

      return Unit.INSTANCE;
   }

   private static final Unit PanelSwitchRow$lambda$2(
      String $title,
      String $subtitle,
      boolean $checked,
      Function1 $onCheckedChange,
      boolean $enabled,
      Function0 $onClick,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PanelSwitchRow(
         $title, $subtitle, $checked, $onCheckedChange, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit PanelValueRow$lambda$1(String $title, String $value, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      PanelValueRow($title, $value, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PanelActionRow$lambda$1(
      String $title, String $subtitle, boolean $destructive, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      PanelActionRow($title, $subtitle, $destructive, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PanelSliderRow$lambda$1(
      String $title,
      String $subtitle,
      String $readout,
      float $value,
      ClosedFloatingPointRange $range,
      int $steps,
      Function1 $onValueChange,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      PanelSliderRow($title, $subtitle, $readout, $value, $range, $steps, $onValueChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopChoiceDialog$lambda$0$1$0$0(Function1 $onSelect, DesktopDiscordSettings.Choice $option) {
      $onSelect.invoke($option.getId());
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -2032693964, startOffset = 27774, endOffset = 29393)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopChoiceDialog$lambda$0(
      List $options,
      String $title,
      String $message,
      Function1 $onSelect,
      String $selected,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C667@27784L517,697@29119L17,698@29145L242:DesktopIntegrationsDialog.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2032693964, $changed, -1, "com.music.bitchord.desktop.DesktopChoiceDialog.<anonymous> (DesktopIntegrationsDialog.kt:667)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var84 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Horizontal verticalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         Composer $composer$iv = $composer;
         int $changed$iv = 390;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var84;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 6;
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
         int compositeKeyHash$iv$ivx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopChoiceDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$DesktopChoiceDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1414822033, "C671@27997L10,671@27963L112,675@28214L10,672@28088L203:DesktopIntegrationsDialog.kt#crriy5"
         );
         TextStyle $composer$iv$iv$ivx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         FontWeight $changed$iv$iv$ivx = FontWeight.Companion.getSemiBold();
         long $i$f$ReusableComposeNodex = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $title,
            null,
            $i$f$ReusableComposeNodex,
            null,
            0L,
            null,
            $changed$iv$iv$ivx,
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
            $composer$iv$iv$ivx,
            $composerx,
            1573248,
            0,
            131002
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 5;
         int $i$f$getDpx = 0;
         Modifier var159 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
         );
         TextStyle var162 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         $i$f$ReusableComposeNodex = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $message,
            var159,
            $i$f$ReusableComposeNodex,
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
            var162,
            $composerx,
            432,
            0,
            131064
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer.startReplaceGroup(791238476);
         ComposerKt.sourceInformation($composer, "*680@28350L17,684@28477L23,681@28380L720");
         Iterable $this$forEach$iv = $options;
         $i$f$getDp = 0;

         for (Object element$iv : $this$forEach$iv) {
            DesktopDiscordSettings.Choice option = (DesktopDiscordSettings.Choice)element$iv;
            $i$f$Column = 0;
            DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            boolean var177 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composer, 869592331, "CC(remember):DesktopIntegrationsDialog.kt#9igjgp");
            Composer var103 = $composer;
            boolean invalid$iv = $composer.changed($onSelect) | $composer.changed(option);
            int $i$f$cache = 0;
            Object it$iv = var103.rememberedValue();
            var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               $i$f$Layout = null;
               Object var122 = null;
               localMap$iv$iv = null;
               boolean var126 = false;
               Modifier var128 = var10000;
               int var130/* $VF was: $i$a$-cache-DesktopIntegrationsDialogKt$DesktopChoiceDialog$1$2$1 */ = 0;
               Function0 var133 = DesktopIntegrationsDialogKt::DesktopChoiceDialog$lambda$0$1$0$0;
               var10000 = var128;
               var177 = var126;
               var10002 = localMap$iv$iv;
               var10003 = var122;
               var10004 = $i$f$Layout;
               Object value$iv = var133;
               var103.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var138 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composer);
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var10000, var177, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var138, 15, null
            );
            int $this$dp$ivxx = 20;
            int $i$f$getDpxx = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
            int $this$dp$ivxxx = 12;
            int $i$f$getDpxxx = 0;
            Modifier var141 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            );
            androidx.compose.ui.Alignment.Vertical var109 = Alignment.Companion.getCenterVertically();
            Composer var112 = $composer;
            it$iv = 384;
            var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var112, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var109, var112, 14 & it$iv >> 3 | 112 & it$iv >> 3);
            Modifier var136 = var141;
            MeasurePolicy var143 = measurePolicy$ivx;
            Composer var145 = var112;
            int var147 = 112 & it$iv << 3;
            var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(var145, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var145, 0));
            CompositionLocalMap localMap$iv$ivx = var145.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var145, var136);
            Function0 var157 = ComposeUiNode.Companion.getConstructor();
            Composer var160 = var145;
            int var163 = 6 | 896 & var147 << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var160, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var160.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var160.startReusableNode();
            if (var160.getInserting()) {
               var160.createNode(var157);
            } else {
               var160.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var160);
            $i$f$getDpx = 0;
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
            int $changed$ivxx = 14 & var163 >> 6;
            Composer $composer$ivxx = var160;
            int var44/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedx = 6 | 112 & it$iv >> 6;
            Composer $composerxx = $composer$ivxx;
            RowScope $this$DesktopChoiceDialog_u24lambda_u240_u241_u241 = RowScopeInstance.INSTANCE;
            int var48/* $VF was: $i$a$-Row-DesktopIntegrationsDialogKt$DesktopChoiceDialog$1$2$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 327239566, "C688@28665L217:DesktopIntegrationsDialog.kt#crriy5");
            Modifier modifier$iv = RowScope.weight$default($this$DesktopChoiceDialog_u24lambda_u240_u241_u241, Modifier.Companion, 1.0F, false, 2, null);
            Composer $composer$ivxxx = $composerxx;
            int $changed$ivxxx = 0;
            int $i$f$Columnx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
            Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx, horizontalAlignment$iv, $composer$ivxxx, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
            );
            Modifier modifier$iv$ivx = modifier$iv;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
            Composer $composer$iv$ivx = $composer$ivxxx;
            int $changed$iv$iv = 112 & $changed$ivxxx << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
            Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxx = $composer$iv$ivx;
            int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$iv << 6;
            int $i$f$ReusableComposeNodexxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $composer$iv$iv$ivxx.startReusableNode();
            if ($composer$iv$iv$ivxx.getInserting()) {
               $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivx);
            } else {
               $composer$iv$iv$ivxx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
            int var69/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var72/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            ColumnScope $this$DesktopChoiceDialog_u24lambda_u240_u241_u241_u240 = ColumnScopeInstance.INSTANCE;
            int var76/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$DesktopChoiceDialog$1$2$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -1546158572, "C689@28715L39,690@28817L10,690@28775L89:DesktopIntegrationsDialog.kt#crriy5");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               option.getLabel(),
               null,
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
               null,
               $composerxxx,
               384,
               0,
               262138
            );
            String var77 = option.getDetail();
            TextStyle var78 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            long var79 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var77, null, var79, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var78, $composerxxx, 384, 0, 131066
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            if (Intrinsics.areEqual(option.getId(), $selected)) {
               $composerxx.startReplaceGroup(327510970);
               ComposerKt.sourceInformation($composerxx, "693@28948L120");
               ImageVector var167 = BitChordIcons.INSTANCE.getCheck();
               String var170 = DesktopStrings.INSTANCE.get("selected", "Selected");
               long var81 = DesktopAccentKt.getDesktopAccent();
               var10000 = Modifier.Companion;
               $i$f$Columnx = 18;
               int $i$f$getDpxxxx = 0;
               Modifier var168 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Columnx));
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var167, var170, var168, var81, $composerxx, 384, 0);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(327644146);
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            var160.endNode();
            ComposerKt.sourceInformationMarkerEnd(var160);
            ComposerKt.sourceInformationMarkerEnd(var145);
            ComposerKt.sourceInformationMarkerEnd(var112);
         }

         $composer.endReplaceGroup();
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var88 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var94 = Arrangement.INSTANCE.getEnd();
         $composer$iv = $composer;
         $changed$iv = 54;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         measurePolicy$iv = RowKt.rowMeasurePolicy(var94, verticalAlignment$ivx, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         modifier$iv$iv = var88;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = $composer$iv;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$iv = $composer$iv$iv;
         $changed$iv$iv$iv = 6 | 896 & var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 6;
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
         var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         compositeKeyHash$iv$ivx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$ivx;
         RowScope $this$DesktopChoiceDialog_u24lambda_u240_u242 = RowScopeInstance.INSTANCE;
         var36/* $VF was: $i$a$-Column-DesktopIntegrationsDialogKt$DesktopChoiceDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 806536965, "C699@29275L102:DesktopIntegrationsDialog.kt#crriy5");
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
            ComposableSingletons$DesktopIntegrationsDialogKt.INSTANCE.getLambda$_1984170155$desktopApp/* $VF was: getLambda$-1984170155$desktopApp */(),
            $composerx,
            805306368,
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

      return Unit.INSTANCE;
   }

   private static final Unit DesktopChoiceDialog$lambda$1(
      String $title, String $message, List $options, String $selected, Function1 $onSelect, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DesktopChoiceDialog($title, $message, $options, $selected, $onSelect, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
