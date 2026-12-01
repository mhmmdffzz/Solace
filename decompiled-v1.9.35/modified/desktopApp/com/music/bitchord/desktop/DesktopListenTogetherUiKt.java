package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.listentogether.JamInvite;
import com.music.bitchord.data.listentogether.PartyActivity;
import com.music.bitchord.data.listentogether.PartyMember;
import com.music.bitchord.data.listentogether.PartyPreview;
import com.music.bitchord.data.listentogether.PartyPreviewMember;
import com.music.bitchord.data.listentogether.PartyTrack;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001añ\u0001\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001f\u001a:\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u0010#\u001a\u00020$2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b&H\u0003¢\u0006\u0002\u0010'\u001a_\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020*2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010-\u001a9\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010\u001b\u001a\u00020\u00032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u00105\u001a\u0015\u00106\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00107\u001a\u0015\u00108\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00107\u001a\u0015\u00109\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00107\u001a\u0015\u0010:\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00107\u001a\u0015\u0010;\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00107\u001a\u001b\u0010<\u001a\u00020\u00012\f\u0010=\u001a\b\u0012\u0004\u0012\u00020302H\u0003¢\u0006\u0002\u0010>\u001a3\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010E\u001a)\u0010F\u001a\u00020\u00012\b\u0010G\u001a\u0004\u0018\u00010\f2\u0006\u0010H\u001a\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\fH\u0003¢\u0006\u0002\u0010J\u001a+\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010N\u001a=\u0010O\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010P\u001a\u001d\u0010Q\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\f2\u0006\u0010S\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010T\u001a\u0015\u0010U\u001a\u00020\f2\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u0010V\u001a\u0010\u0010W\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u0017H\u0002¨\u0006Y²\u0006\n\u0010/\u001a\u000200X\u008a\u0084\u0002²\u0006\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010*X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010[\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002",
   d2 = {
         "DesktopListenTogetherDialog",
         "",
         "autoplayEnabled",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PartyLanding",
         "signedIn",
         "hasServer",
         "enabled",
         "avatarUrl",
         "",
         "nickname",
         "onNicknameChange",
         "Lkotlin/Function1;",
         "maxMembers",
         "",
         "onMaxMembersChange",
         "code",
         "onCodeChange",
         "server",
         "serverStatus",
         "Lcom/music/bitchord/desktop/DesktopListenTogether$ServerStatus;",
         "onServerChange",
         "onSaveServer",
         "onRefreshServer",
         "busy",
         "error",
         "onCreate",
         "onPreview",
         "(ZZZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopListenTogether$ServerStatus;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "PartyChoiceCard",
         "title",
         "subtitle",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "JoinConfirmation",
         "preview",
         "Lcom/music/bitchord/data/listentogether/PartyPreview;",
         "onBack",
         "onJoin",
         "(Lcom/music/bitchord/data/listentogether/PartyPreview;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PartyRoom",
         "state",
         "Lcom/music/bitchord/desktop/DesktopListenTogether$State;",
         "activity",
         "",
         "Lcom/music/bitchord/data/listentogether/PartyActivity;",
         "onLeave",
         "(Lcom/music/bitchord/desktop/DesktopListenTogether$State;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "RoomHero",
         "(Lcom/music/bitchord/desktop/DesktopListenTogether$State;Landroidx/compose/runtime/Composer;I)V",
         "NowPlayingCard",
         "QueueCard",
         "MembersCard",
         "HostControls",
         "ActivityCard",
         "entries",
         "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V",
         "MemberRow",
         "member",
         "Lcom/music/bitchord/data/listentogether/PartyMember;",
         "isYou",
         "canKick",
         "onKick",
         "(Lcom/music/bitchord/data/listentogether/PartyMember;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PartyAvatar",
         "url",
         "size",
         "fallback",
         "(Ljava/lang/String;ILjava/lang/String;Landroidx/compose/runtime/Composer;II)V",
         "Stepper",
         "label",
         "onClick",
         "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PrimaryButton",
         "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "Notice",
         "text",
         "destructive",
         "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V",
         "connectionLine",
         "(Lcom/music/bitchord/desktop/DesktopListenTogether$State;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "serverStatusLine",
         "status",
         "desktopApp",
         "serverDraft",
         "localError"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopListenTogetherUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopListenTogetherUi.kt\ncom/music/bitchord/desktop/DesktopListenTogetherUiKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 14 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,629:1\n599#2:630\n596#2,6:631\n1128#3,3:637\n1131#3,3:641\n1128#3,6:644\n1128#3,6:650\n1128#3,6:656\n1128#3,6:662\n1128#3,6:668\n1128#3,6:674\n1128#3,6:680\n1128#3,6:686\n1128#3,6:694\n1128#3,6:892\n1128#3,6:899\n1128#3,6:1013\n1128#3,6:1330\n1128#3,6:1446\n1128#3,6:1528\n1128#3,6:1535\n1128#3,6:1549\n1128#3,6:1891\n1128#3,6:1897\n1128#3,6:1903\n1128#3,6:1909\n1128#3,6:1915\n1128#3,6:1921\n1128#3,6:1927\n1128#3,6:1933\n1128#3,6:1939\n1128#3,6:1945\n1128#3,6:1951\n1128#3,6:1957\n1128#3,6:2075\n1128#3,6:2082\n1128#3,6:2241\n597#4:640\n122#5:692\n122#5:693\n122#5:700\n122#5:733\n122#5:734\n122#5:739\n122#5:768\n122#5:769\n122#5:770\n122#5:771\n122#5:811\n122#5:812\n122#5:814\n122#5:815\n122#5:816\n122#5:850\n122#5:859\n122#5:891\n122#5:898\n122#5:909\n122#5:974\n122#5:979\n122#5:1027\n122#5:1060\n122#5:1094\n122#5:1095\n122#5:1140\n122#5:1173\n122#5:1177\n122#5:1210\n122#5:1256\n122#5:1326\n122#5:1341\n122#5:1374\n122#5:1408\n122#5:1409\n122#5:1457\n122#5:1458\n122#5:1534\n122#5:1555\n122#5:1588\n122#5:1590\n122#5:1596\n122#5:1629\n122#5:1666\n122#5:1671\n122#5,6:1672\n132#5:1709\n122#5:1714\n122#5:1750\n122#5:1751\n122#5:1783\n122#5:1816\n122#5:2000\n122#5:2005\n122#5:2081\n122#5:2092\n122#5:2093\n122#5:2094\n122#5:2132\n122#5:2198\n122#5:2199\n122#5:2240\n122#5:2247\n122#5:2289\n87#6:701\n84#6,9:702\n94#6:738\n87#6,6:740\n94#6:858\n87#6:942\n84#6,9:943\n94#6:978\n87#6:980\n83#6,10:981\n94#6:1022\n87#6:1028\n84#6,9:1029\n87#6:1096\n84#6,9:1097\n94#6:1131\n94#6:1139\n87#6:1141\n84#6,9:1142\n87#6:1211\n84#6,9:1212\n94#6:1246\n94#6:1255\n87#6:1257\n84#6,9:1258\n94#6:1340\n87#6:1342\n84#6,9:1343\n87#6:1410\n84#6,9:1411\n94#6:1445\n87#6:1492\n84#6,9:1493\n94#6:1527\n94#6:1548\n87#6:1556\n84#6,9:1557\n94#6:1595\n87#6:1630\n84#6,9:1631\n94#6:1665\n87#6:1784\n84#6,9:1785\n87#6:1849\n84#6,9:1850\n94#6:1884\n94#6:1966\n87#6:2039\n84#6,9:2040\n94#6:2074\n87#6:2133\n84#6,9:2134\n87#6:2200\n84#6,9:2201\n94#6:2235\n94#6:2288\n81#7,6:711\n88#7,6:726\n96#7:737\n81#7,6:746\n88#7,6:761\n81#7,6:783\n88#7,6:798\n96#7:809\n81#7,6:828\n88#7,6:843\n96#7:853\n96#7:857\n81#7,6:869\n88#7,6:884\n96#7:907\n81#7,6:920\n88#7,6:935\n81#7,6:952\n88#7,6:967\n96#7:977\n81#7,6:991\n88#7,6:1006\n96#7:1021\n96#7:1025\n81#7,6:1038\n88#7,6:1053\n81#7,6:1072\n88#7,6:1087\n81#7,6:1106\n88#7,6:1121\n96#7:1130\n96#7:1134\n96#7:1138\n81#7,6:1151\n88#7,6:1166\n81#7,6:1188\n88#7,6:1203\n81#7,6:1221\n88#7,6:1236\n96#7:1245\n96#7:1249\n96#7:1254\n81#7,6:1267\n88#7,6:1282\n81#7,6:1300\n88#7,6:1315\n96#7:1324\n96#7:1339\n81#7,6:1352\n88#7,6:1367\n81#7,6:1386\n88#7,6:1401\n81#7,6:1420\n88#7,6:1435\n96#7:1444\n96#7:1454\n81#7,6:1470\n88#7,6:1485\n81#7,6:1502\n88#7,6:1517\n96#7:1526\n96#7:1543\n96#7:1547\n81#7,6:1566\n88#7,6:1581\n96#7:1594\n81#7,6:1607\n88#7,6:1622\n81#7,6:1640\n88#7,6:1655\n96#7:1664\n96#7:1669\n81#7,6:1687\n88#7,6:1702\n96#7:1712\n81#7,6:1724\n88#7,6:1739\n96#7:1748\n81#7,6:1794\n88#7,6:1809\n81#7,6:1827\n88#7,6:1842\n81#7,6:1859\n88#7,6:1874\n96#7:1883\n96#7:1888\n96#7:1965\n81#7,6:1978\n88#7,6:1993\n96#7:2003\n81#7,6:2017\n88#7,6:2032\n81#7,6:2049\n88#7,6:2064\n96#7:2073\n96#7:2090\n81#7,6:2106\n88#7,6:2121\n96#7:2130\n81#7,6:2143\n88#7,6:2158\n81#7,6:2176\n88#7,6:2191\n81#7,6:2210\n88#7,6:2225\n96#7:2234\n96#7:2238\n81#7,6:2259\n88#7,6:2274\n96#7:2283\n96#7:2287\n391#8,9:717\n400#8:732\n401#8,2:735\n391#8,9:752\n400#8:767\n391#8,9:789\n400#8:804\n401#8,2:807\n391#8,9:834\n400#8:849\n401#8,2:851\n401#8,2:855\n391#8,9:875\n400#8:890\n401#8,2:905\n391#8,9:926\n400#8:941\n391#8,9:958\n400#8:973\n401#8,2:975\n391#8,9:997\n400#8:1012\n401#8,2:1019\n401#8,2:1023\n391#8,9:1044\n400#8:1059\n391#8,9:1078\n400#8:1093\n391#8,9:1112\n400#8,3:1127\n401#8,2:1132\n401#8,2:1136\n391#8,9:1157\n400#8:1172\n391#8,9:1194\n400#8:1209\n391#8,9:1227\n400#8,3:1242\n401#8,2:1247\n401#8,2:1252\n391#8,9:1273\n400#8:1288\n391#8,9:1306\n400#8,3:1321\n401#8,2:1337\n391#8,9:1358\n400#8:1373\n391#8,9:1392\n400#8:1407\n391#8,9:1426\n400#8,3:1441\n401#8,2:1452\n391#8,9:1476\n400#8:1491\n391#8,9:1508\n400#8,3:1523\n401#8,2:1541\n401#8,2:1545\n391#8,9:1572\n400#8:1587\n401#8,2:1592\n391#8,9:1613\n400#8:1628\n391#8,9:1646\n400#8,3:1661\n401#8,2:1667\n391#8,9:1693\n400#8:1708\n401#8,2:1710\n391#8,9:1730\n400#8,3:1745\n391#8,9:1800\n400#8:1815\n391#8,9:1833\n400#8:1848\n391#8,9:1865\n400#8,3:1880\n401#8,2:1886\n401#8,2:1963\n391#8,9:1984\n400#8:1999\n401#8,2:2001\n391#8,9:2023\n400#8:2038\n391#8,9:2055\n400#8,3:2070\n401#8,2:2088\n391#8,9:2112\n400#8,3:2127\n391#8,9:2149\n400#8:2164\n391#8,9:2182\n400#8:2197\n391#8,9:2216\n400#8,3:2231\n401#8,2:2236\n391#8,9:2265\n400#8,3:2280\n401#8,2:2285\n99#9:772\n95#9,10:773\n106#9:810\n99#9:817\n95#9,10:818\n106#9:854\n99#9:860\n97#9,8:861\n106#9:908\n99#9:910\n96#9,9:911\n106#9:1026\n99#9:1061\n95#9,10:1062\n106#9:1135\n99#9:1178\n96#9,9:1179\n106#9:1250\n99#9:1289\n95#9,10:1290\n106#9:1325\n99#9:1375\n95#9,10:1376\n106#9:1455\n99#9:1459\n95#9,10:1460\n106#9:1544\n99#9:1597\n96#9,9:1598\n106#9:1670\n99#9:1817\n96#9,9:1818\n106#9:1889\n99#9:1967\n95#9,10:1968\n106#9:2004\n99#9:2006\n95#9,10:2007\n106#9:2091\n99#9:2095\n95#9,10:2096\n106#9:2131\n99#9:2165\n95#9,10:2166\n106#9:2239\n99#9:2248\n95#9,10:2249\n106#9:2284\n2068#10,2:805\n2077#10,2:1174\n2079#10:1251\n2077#10,2:1327\n2079#10:1336\n2068#10:1589\n2069#10:1591\n1#11:813\n75#12:1176\n75#12:1329\n75#12:1456\n75#12:1885\n75#12:1890\n70#13:1678\n68#13,8:1679\n77#13:1713\n70#13:1715\n68#13,8:1716\n77#13:1749\n437#14:1752\n513#14,5:1753\n85#15:1758\n85#15:1759\n85#15:1760\n85#15:1761\n85#15:1762\n117#15,2:1763\n85#15:1765\n117#15,2:1766\n85#15:1768\n117#15,2:1769\n85#15:1771\n117#15,2:1772\n85#15:1774\n117#15,2:1775\n85#15:1777\n117#15,2:1778\n85#15:1780\n117#15,2:1781\n*S KotlinDebug\n*F\n+ 1 DesktopListenTogetherUi.kt\ncom/music/bitchord/desktop/DesktopListenTogetherUiKt\n*L\n76#1:630\n76#1:631,6\n76#1:637,3\n76#1:641,3\n77#1:644,6\n78#1:650,6\n79#1:656,6\n80#1:662,6\n81#1:668,6\n82#1:674,6\n83#1:680,6\n85#1:686,6\n233#1:694,6\n392#1:892,6\n397#1:899,6\n425#1:1013,6\n487#1:1330,6\n506#1:1446,6\n518#1:1528,6\n520#1:1535,6\n527#1:1549,6\n120#1:1891,6\n131#1:1897,6\n137#1:1903,6\n138#1:1909,6\n154#1:1915,6\n159#1:1921,6\n161#1:1927,6\n168#1:1933,6\n169#1:1939,6\n179#1:1945,6\n182#1:1951,6\n191#1:1957,6\n258#1:2075,6\n260#1:2082,6\n308#1:2241,6\n76#1:640\n231#1:692\n232#1:693\n336#1:700\n338#1:733\n340#1:734\n356#1:739\n360#1:768\n361#1:769\n368#1:770\n369#1:771\n372#1:811\n378#1:812\n380#1:814\n381#1:815\n382#1:816\n384#1:850\n391#1:859\n392#1:891\n397#1:898\n414#1:909\n419#1:974\n423#1:979\n437#1:1027\n439#1:1060\n445#1:1094\n446#1:1095\n459#1:1140\n461#1:1173\n466#1:1177\n467#1:1210\n479#1:1256\n484#1:1326\n496#1:1341\n498#1:1374\n500#1:1408\n501#1:1409\n509#1:1457\n511#1:1458\n519#1:1534\n528#1:1555\n530#1:1588\n537#1:1590\n545#1:1596\n547#1:1629\n556#1:1666\n565#1:1671\n568#1:1672,6\n572#1:1709\n580#1:1714\n598#1:1750\n611#1:1751\n90#1:1783\n92#1:1816\n243#1:2000\n252#1:2005\n259#1:2081\n262#1:2092\n280#1:2093\n235#1:2094\n295#1:2132\n297#1:2198\n298#1:2199\n304#1:2240\n311#1:2247\n600#1:2289\n336#1:701\n336#1:702,9\n336#1:738\n355#1:740,6\n355#1:858\n415#1:942\n415#1:943,9\n415#1:978\n424#1:980\n424#1:981,10\n424#1:1022\n437#1:1028\n437#1:1029,9\n447#1:1096\n447#1:1097,9\n447#1:1131\n437#1:1139\n459#1:1141\n459#1:1142,9\n468#1:1211\n468#1:1212,9\n468#1:1246\n459#1:1255\n479#1:1257\n479#1:1258,9\n479#1:1340\n496#1:1342\n496#1:1343,9\n502#1:1410\n502#1:1411,9\n502#1:1445\n514#1:1492\n514#1:1493,9\n514#1:1527\n496#1:1548\n528#1:1556\n528#1:1557,9\n528#1:1595\n548#1:1630\n548#1:1631,9\n548#1:1665\n90#1:1784\n90#1:1785,9\n95#1:1849\n95#1:1850,9\n95#1:1884\n90#1:1966\n254#1:2039\n254#1:2040,9\n254#1:2074\n295#1:2133\n295#1:2134,9\n299#1:2200\n299#1:2201,9\n299#1:2235\n295#1:2288\n336#1:711,6\n336#1:726,6\n336#1:737\n355#1:746,6\n355#1:761,6\n369#1:783,6\n369#1:798,6\n369#1:809\n382#1:828,6\n382#1:843,6\n382#1:853\n355#1:857\n391#1:869,6\n391#1:884,6\n391#1:907\n414#1:920,6\n414#1:935,6\n415#1:952,6\n415#1:967,6\n415#1:977\n424#1:991,6\n424#1:1006,6\n424#1:1021\n414#1:1025\n437#1:1038,6\n437#1:1053,6\n444#1:1072,6\n444#1:1087,6\n447#1:1106,6\n447#1:1121,6\n447#1:1130\n444#1:1134\n437#1:1138\n459#1:1151,6\n459#1:1166,6\n466#1:1188,6\n466#1:1203,6\n468#1:1221,6\n468#1:1236,6\n468#1:1245\n466#1:1249\n459#1:1254\n479#1:1267,6\n479#1:1282,6\n480#1:1300,6\n480#1:1315,6\n480#1:1324\n479#1:1339\n496#1:1352,6\n496#1:1367,6\n499#1:1386,6\n499#1:1401,6\n502#1:1420,6\n502#1:1435,6\n502#1:1444\n499#1:1454\n513#1:1470,6\n513#1:1485,6\n514#1:1502,6\n514#1:1517,6\n514#1:1526\n513#1:1543\n496#1:1547\n528#1:1566,6\n528#1:1581,6\n528#1:1594\n545#1:1607,6\n545#1:1622,6\n548#1:1640,6\n548#1:1655,6\n548#1:1664\n545#1:1669\n567#1:1687,6\n567#1:1702,6\n567#1:1712\n579#1:1724,6\n579#1:1739,6\n579#1:1748\n90#1:1794,6\n90#1:1809,6\n91#1:1827,6\n91#1:1842,6\n95#1:1859,6\n95#1:1874,6\n95#1:1883\n91#1:1888\n90#1:1965\n241#1:1978,6\n241#1:1993,6\n241#1:2003\n253#1:2017,6\n253#1:2032,6\n254#1:2049,6\n254#1:2064,6\n254#1:2073\n253#1:2090\n235#1:2106,6\n235#1:2121,6\n235#1:2130\n295#1:2143,6\n295#1:2158,6\n296#1:2176,6\n296#1:2191,6\n299#1:2210,6\n299#1:2225,6\n299#1:2234\n296#1:2238\n312#1:2259,6\n312#1:2274,6\n312#1:2283\n295#1:2287\n336#1:717,9\n336#1:732\n336#1:735,2\n355#1:752,9\n355#1:767\n369#1:789,9\n369#1:804\n369#1:807,2\n382#1:834,9\n382#1:849\n382#1:851,2\n355#1:855,2\n391#1:875,9\n391#1:890\n391#1:905,2\n414#1:926,9\n414#1:941\n415#1:958,9\n415#1:973\n415#1:975,2\n424#1:997,9\n424#1:1012\n424#1:1019,2\n414#1:1023,2\n437#1:1044,9\n437#1:1059\n444#1:1078,9\n444#1:1093\n447#1:1112,9\n447#1:1127,3\n444#1:1132,2\n437#1:1136,2\n459#1:1157,9\n459#1:1172\n466#1:1194,9\n466#1:1209\n468#1:1227,9\n468#1:1242,3\n466#1:1247,2\n459#1:1252,2\n479#1:1273,9\n479#1:1288\n480#1:1306,9\n480#1:1321,3\n479#1:1337,2\n496#1:1358,9\n496#1:1373\n499#1:1392,9\n499#1:1407\n502#1:1426,9\n502#1:1441,3\n499#1:1452,2\n513#1:1476,9\n513#1:1491\n514#1:1508,9\n514#1:1523,3\n513#1:1541,2\n496#1:1545,2\n528#1:1572,9\n528#1:1587\n528#1:1592,2\n545#1:1613,9\n545#1:1628\n548#1:1646,9\n548#1:1661,3\n545#1:1667,2\n567#1:1693,9\n567#1:1708\n567#1:1710,2\n579#1:1730,9\n579#1:1745,3\n90#1:1800,9\n90#1:1815\n91#1:1833,9\n91#1:1848\n95#1:1865,9\n95#1:1880,3\n91#1:1886,2\n90#1:1963,2\n241#1:1984,9\n241#1:1999\n241#1:2001,2\n253#1:2023,9\n253#1:2038\n254#1:2055,9\n254#1:2070,3\n253#1:2088,2\n235#1:2112,9\n235#1:2127,3\n295#1:2149,9\n295#1:2164\n296#1:2182,9\n296#1:2197\n299#1:2216,9\n299#1:2231,3\n296#1:2236,2\n312#1:2265,9\n312#1:2280,3\n295#1:2285,2\n369#1:772\n369#1:773,10\n369#1:810\n382#1:817\n382#1:818,10\n382#1:854\n391#1:860\n391#1:861,8\n391#1:908\n414#1:910\n414#1:911,9\n414#1:1026\n444#1:1061\n444#1:1062,10\n444#1:1135\n466#1:1178\n466#1:1179,9\n466#1:1250\n480#1:1289\n480#1:1290,10\n480#1:1325\n499#1:1375\n499#1:1376,10\n499#1:1455\n513#1:1459\n513#1:1460,10\n513#1:1544\n545#1:1597\n545#1:1598,9\n545#1:1670\n91#1:1817\n91#1:1818,9\n91#1:1889\n241#1:1967\n241#1:1968,10\n241#1:2004\n253#1:2006\n253#1:2007,10\n253#1:2091\n235#1:2095\n235#1:2096,10\n235#1:2131\n296#1:2165\n296#1:2166,10\n296#1:2239\n312#1:2248\n312#1:2249,10\n312#1:2284\n370#1:805,2\n464#1:1174,2\n464#1:1251\n485#1:1327,2\n485#1:1336\n531#1:1589\n531#1:1591\n465#1:1176\n486#1:1329\n508#1:1456\n109#1:1885\n113#1:1890\n567#1:1678\n567#1:1679,8\n567#1:1713\n579#1:1715\n579#1:1716,8\n579#1:1749\n163#1:1752\n163#1:1753,5\n72#1:1758\n73#1:1759\n74#1:1760\n75#1:1761\n77#1:1762\n77#1:1763,2\n78#1:1765\n78#1:1766,2\n79#1:1768\n79#1:1769,2\n80#1:1771\n80#1:1772,2\n81#1:1774\n81#1:1775,2\n82#1:1777\n82#1:1778,2\n83#1:1780\n83#1:1781,2\n*E\n"
)
public final class DesktopListenTogetherUiKt {
   @FunctionKeyMeta(key = -928697759, startOffset = 3218, endOffset = 9658)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopListenTogetherDialog(boolean autoplayEnabled, @NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-928697759);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopListenTogetherDialog)N(autoplayEnabled,onDismiss)71@3346L16,72@3414L16,73@3487L16,74@3563L16,75@3596L24,76@3637L31,77@3689L61,78@3773L30,79@3827L35,80@3882L48,81@3947L34,82@4004L42,84@4075L88,84@4052L111,88@4227L5429,88@4169L5487:DesktopListenTogetherUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(autoplayEnabled) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-928697759, $dirty, -1, "com.music.bitchord.desktop.DesktopListenTogetherDialog (DesktopListenTogetherUi.kt:70)");
         }

         State state$delegate = SnapshotStateKt.collectAsState(DesktopListenTogether.INSTANCE.getState(), null, $composer, 0, 1);
         State activity$delegate = SnapshotStateKt.collectAsState(DesktopListenTogether.INSTANCE.getActivity(), null, $composer, 0, 1);
         final State server$delegate = SnapshotStateKt.collectAsState(DesktopListenTogether.INSTANCE.getCustomServerUrl(), null, $composer, 0, 1);
         State serverStatus$delegate = SnapshotStateKt.collectAsState(DesktopListenTogether.INSTANCE.getServerStatus(), null, $composer, 0, 1);
         Composer nickname$delegate = $composer;
         boolean maxMembers$delegate = false;
         int $i$f$rememberCoroutineScope = 0;
         ComposerKt.sourceInformationMarkerStart(nickname$delegate, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
         Composer composer$iv = nickname$delegate;
         ComposerKt.sourceInformationMarkerStart(nickname$delegate, 683736516, "CC(remember):Effects.kt#9igjgp");
         Composer busy$delegate = nickname$delegate;
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv$iv = busy$delegate.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         Object var10000;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-EffectsKt$rememberCoroutineScope$2$iv */ = 0;
            int var21/* $VF was: $i$a$-rememberCoroutineScope-EffectsKt$rememberCoroutineScope$1 */ = 0;
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer$iv);
            busy$delegate.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CoroutineScope var22 = (CoroutineScope)var10000;
         ComposerKt.sourceInformationMarkerEnd(nickname$delegate);
         CoroutineScope var23 = var22;
         ComposerKt.sourceInformationMarkerEnd(nickname$delegate);
         CoroutineScope scope = var23;
         ComposerKt.sourceInformationMarkerStart($composer, 874664608, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var29 = $composer;
         boolean invalid$iv = false;
         int $i$f$cachex = 0;
         Object it$iv = var29.rememberedValue();
         invalid$iv$iv = (boolean)0;
         if (it$iv == Composer.Companion.getEmpty()) {
            $i$f$cache = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            var29.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var27 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState code$delegate = var27;
         ComposerKt.sourceInformationMarkerStart($composer, 874666302, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var33 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         invalid$iv$iv = (boolean)var33.rememberedValue();
         $i$f$cache = 0;
         if (invalid$iv$iv == Composer.Companion.getEmpty()) {
            it$iv$iv = 0;
            it$iv$iv = SnapshotStateKt.mutableStateOf$default(DesktopListenTogether.INSTANCE.nickname(), null, 2, null);
            var33.updateRememberedValue(it$iv$iv);
            var10000 = it$iv$iv;
         } else {
            var10000 = invalid$iv$iv;
         }

         MutableState var30 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState nickname$delegatex = var30;
         ComposerKt.sourceInformationMarkerStart($composer, 874668959, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         composer$iv = $composer;
         it$iv = false;
         invalid$iv$iv = (boolean)0;
         $i$f$cache = (int)composer$iv.rememberedValue();
         it$iv$iv = 0;
         if ($i$f$cache == Composer.Companion.getEmpty()) {
            var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(5, null, 2, null);
            composer$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = $i$f$cache;
         }

         MutableState var34 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState maxMembers$delegatex = var34;
         ComposerKt.sourceInformationMarkerStart($composer, 874670692, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         $i$f$cache = 0;
         it$iv$iv = it$iv.rememberedValue();
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var78/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$serverDraft$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(DesktopListenTogetherDialog$lambda$2(server$delegate), null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv$iv;
         }

         MutableState var39 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState serverDraft$delegate = var39;
         ComposerKt.sourceInformationMarkerStart($composer, 874672465, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var51 = $composer;
         boolean invalid$ivxxx = false;
         it$iv$iv = 0;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = (int)var51.rememberedValue();
         int var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ == Composer.Companion.getEmpty()) {
            int var85/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$preview$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var51.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */;
         }

         MutableState var45 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState preview$delegate = var45;
         ComposerKt.sourceInformationMarkerStart($composer, 874674531, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var60 = $composer;
         it$iv$iv = false;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var60.rememberedValue();
         int var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var90/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$busy$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var60.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var52 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState busy$delegatex = var52;
         ComposerKt.sourceInformationMarkerStart($composer, 874676363, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         it$iv$iv = $composer;
         boolean invalid$ivxxxx = false;
         var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)it$iv$iv.rememberedValue();
         int var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var94/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$localError$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            it$iv$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var61 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState localError$delegate = var61;
         String var104 = DesktopListenTogetherDialog$lambda$2(server$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 874678681, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         it$iv$iv = $composer;
         invalid$ivxxxx = $composer.changed(server$delegate);
         var79/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)it$iv$iv.rememberedValue();
         int var93/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object var106;
         if (!invalid$ivxxxx && var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
            var106 = var87/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         } else {
            String var25 = var104;
            int var96/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$1 */ = 0;
            var106 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (Intrinsics.areEqual(
                                 DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$14(serverDraft$delegate),
                                 DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$2(server$delegate)
                              )
                              || StringsKt.isBlank(DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$14(serverDraft$delegate))) {
                              DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$15(
                                 serverDraft$delegate, DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$2(server$delegate)
                              );
                           }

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
               }
            );
            var104 = var25;
            Object value$iv = var106;
            it$iv$iv.updateRememberedValue(value$iv);
            var106 = (Function2)value$iv;
         }

         Function2 var62 = var106;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var104, var62, $composer, 0);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            920,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(1074979746, true, DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26, $composer, 54),
            $composer,
            24624 | 14 & $dirty >> 3,
            12
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var105 = $composer.endRestartGroup();
      if (var105 != null) {
         var105.updateScope(DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$27);
      }
   }

   @FunctionKeyMeta(key = -618972200, startOffset = 9680, endOffset = 15683)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PartyLanding(
      boolean signedIn,
      boolean hasServer,
      boolean enabled,
      String avatarUrl,
      String nickname,
      Function1<? super String, Unit> onNicknameChange,
      int maxMembers,
      Function1<? super Integer, Unit> onMaxMembersChange,
      String code,
      Function1<? super String, Unit> onCodeChange,
      String server,
      DesktopListenTogether.ServerStatus serverStatus,
      Function1<? super String, Unit> onServerChange,
      Function0<Unit> onSaveServer,
      Function0<Unit> onRefreshServer,
      boolean busy,
      String error,
      Function0<Unit> onCreate,
      Function0<Unit> onPreview,
      Composer $composer,
      int $changed,
      int $changed1
   ) {
      $composer = $composer.startRestartGroup(-618972200);
      ComposerKt.sourceInformation(
         $composer,
         "C(PartyLanding)N(signedIn,hasServer,enabled,avatarUrl,nickname,onNicknameChange,maxMembers,onMaxMembersChange,code,onCodeChange,server,serverStatus,onServerChange,onSaveServer,onRefreshServer,busy,error,onCreate,onPreview)232@10409L5272,228@10242L5439:DesktopListenTogetherUi.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(signedIn) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(hasServer) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(enabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(avatarUrl) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(nickname) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onNicknameChange) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(maxMembers) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onMaxMembersChange) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(code) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onCodeChange) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(server) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(serverStatus) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onServerChange) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onSaveServer) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onRefreshServer) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(busy) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changed(error) ? 1048576 : 524288;
      }

      if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onCreate) ? 8388608 : 4194304;
      }

      if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onPreview) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 38347923) != 38347922, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-618972200, $dirty, $dirty1, "com.music.bitchord.desktop.PartyLanding (DesktopListenTogetherUi.kt:227)");
         }

         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Object var10001 = null;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         PaddingValues var10002 = PaddingKt.PaddingValues_0680j_4/* $VF was: PaddingValues-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         boolean var10003 = false;
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Vertical var10004 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -2126768752, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var46 = $composer;
         boolean invalid$iv = ($dirty & 7168) == 2048
            | ($dirty & 57344) == 16384
            | ($dirty & 458752) == 131072
            | ($dirty & 896) == 256
            | ($dirty & 3670016) == 1048576
            | ($dirty & 29360128) == 8388608
            | ($dirty1 & 458752) == 131072
            | ($dirty1 & 29360128) == 8388608
            | ($dirty & 234881024) == 67108864
            | ($dirty & 1879048192) == 536870912
            | ($dirty1 & 234881024) == 67108864
            | ($dirty & 14) == 4
            | ($dirty & 112) == 32
            | ($dirty1 & 3670016) == 1048576
            | ($dirty1 & 14) == 4
            | ($dirty1 & 896) == 256
            | ($dirty1 & 112) == 32
            | ($dirty1 & 57344) == 16384
            | ($dirty1 & 7168) == 2048;
         int $i$f$cache = 0;
         Object it$iv = var46.rememberedValue();
         int var29/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var40 = null;
            boolean var39 = false;
            Object var38 = null;
            Object var37 = null;
            Vertical var36 = var10004;
            boolean var35 = false;
            PaddingValues var34 = var10002;
            Object var33 = null;
            Modifier var32 = var10000;
            int var30/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyLanding$1 */ = 0;
            Function1 var41 = DesktopListenTogetherUiKt::PartyLanding$lambda$0$0;
            var10000 = var32;
            var10001 = var33;
            var10002 = var34;
            var10003 = var35;
            var10004 = var36;
            var10005 = var37;
            var10006 = var38;
            var10007 = var39;
            var10008 = var40;
            Object value$iv = var41;
            var46.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var44 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            (LazyListState)var10001,
            var10002,
            var10003,
            var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var44,
            $composer,
            24966,
            490
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var47 = $composer.endRestartGroup();
      if (var47 != null) {
         var47.updateScope(DesktopListenTogetherUiKt::PartyLanding$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1404797357, startOffset = 15705, endOffset = 16197)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void PartyChoiceCard(
      String title, String subtitle, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int var6
   ) {
      $composer = $composer.startRestartGroup(-1404797357);
      ComposerKt.sourceInformation($composer, "C(PartyChoiceCard)N(title,subtitle,modifier,content)335@15828L367:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(content) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1404797357, $dirty, -1, "com.music.bitchord.desktop.PartyChoiceCard (DesktopListenTogetherUi.kt:334)");
         }

         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var10000 = DesktopSurfacesKt.desktopCardInset(
            modifier,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var40 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         ColumnScope $this$PartyChoiceCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$PartyChoiceCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -1673104045,
            "C336@15948L10,336@15914L86,337@16009L29,338@16110L10,338@16047L85,339@16141L30,340@16180L9:DesktopListenTogetherUi.kt#crriy5"
         );
         TextStyle $this$dp$ivx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         FontWeight $i$f$getDpx = FontWeight.Companion.getBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            0L,
            null,
            0L,
            null,
            $i$f$getDpx,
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
            $this$dp$ivx,
            $composerx,
            1572864 | 14 & $dirty,
            0,
            131006
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 4;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle,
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
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium(),
            $composerx,
            384 | 14 & $dirty >> 3,
            0,
            131066
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 20;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         content.invoke($composerx, 14 & $dirty >> 9);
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
         var49.updateScope(DesktopListenTogetherUiKt::PartyChoiceCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 47488138, startOffset = 16219, endOffset = 17991)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void JoinConfirmation(
      PartyPreview preview,
      String nickname,
      Function1<? super String, Unit> onNicknameChange,
      boolean busy,
      String error,
      Function0<Unit> onBack,
      Function0<Unit> onJoin,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(47488138);
      ComposerKt.sourceInformation(
         $composer,
         "C(JoinConfirmation)N(preview,nickname,onNicknameChange,busy,error,onBack,onJoin)355@16485L17,354@16425L1564:DesktopListenTogetherUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(preview) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(nickname) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onNicknameChange) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(busy) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(error) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onJoin) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(47488138, $dirty, -1, "com.music.bitchord.desktop.JoinConfirmation (DesktopListenTogetherUi.kt:353)");
         }

         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 36;
         $i$f$getDp = 0;
         Modifier var10 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Horizontal var79 = Alignment.Companion.getCenterHorizontally();
         HorizontalOrVertical var81 = Arrangement.INSTANCE.getCenter();
         Modifier modifier$iv = var10;
         Vertical verticalArrangement$iv = var81;
         Horizontal horizontalAlignment$iv = var79;
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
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
         ColumnScope $this$JoinConfirmation_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$JoinConfirmation$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -125201843,
            "C359@16649L86,360@16744L30,363@16928L10,361@16783L222,366@17014L106,367@17129L30,368@17168L165,371@17342L30,372@17381L224,380@17706L30,381@17745L238:DesktopListenTogetherUi.kt#crriy5"
         );
         ImageVector modifier$ivx = BitChordIcons.INSTANCE.getUsers();
         long var42 = DesktopAccentKt.getDesktopAccent();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 54;
         int $i$f$getDpx = 0;
         Modifier $composer$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$ivx, null, $composer$ivxx, var42, $composerx, 432, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         String var83 = StringsKt.isBlank(preview.getHostName()) ? "Join this party?" : "Join " + preview.getHostName() + "’s party?";
         TextStyle var98 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getHeadlineSmall();
         FontWeight verticalAlignment$iv = FontWeight.Companion.getBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var83, null, 0L, null, 0L, null, verticalAlignment$iv, null, 0L, null, null, 0L, 0, false, 0, 0, null, var98, $composerx, 1572864, 0, 131006
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            preview.getMemberCount() + " of " + preview.getMaxMembers() + " people · " + preview.getCode(),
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
            null,
            $composerx,
            384,
            0,
            262138
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 20;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         $i$f$getDpxx = -10;
         int $i$f$getDpxxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var101 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         Composer var95 = $composerx;
         $this$dp$ivx = 48;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var95, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxx = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var101, verticalAlignment$ivx, var95, 14 & $this$dp$ivx >> 3 | 112 & $this$dp$ivx >> 3);
         Modifier modifier$iv$ivx = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var95;
         int $changed$iv$ivx = 112 & $this$dp$ivx << 3;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var66/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $this$dp$ivx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$JoinConfirmation_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var70/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$JoinConfirmation$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1383563566, "C:DesktopListenTogetherUi.kt#crriy5");
         $composerxx.startReplaceGroup(-1756483491);
         ComposerKt.sourceInformation($composerxx, "*369@17276L45");
         Iterable $this$forEach$iv = CollectionsKt.take(preview.getMembers(), 5);
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            PartyPreviewMember it = (PartyPreviewMember)element$iv;
            int var76/* $VF was: $i$a$-forEach-DesktopListenTogetherUiKt$JoinConfirmation$1$1$1 */ = 0;
            PartyAvatar(it.getAvatarUrl(), 50, it.getDisplayName(), $composerxx, 48, 0);
         }

         $composerxx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var95);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 24;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
         );
         var10000 = Modifier.Companion;
         $i$f$getDpxx = 360;
         int $i$f$getDpxxxx = 0;
         Modifier var87 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         OutlinedTextFieldKt.OutlinedTextField(
            nickname,
            onNicknameChange,
            var87,
            false,
            false,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1981880550$desktopApp/* $VF was: getLambda$-1981880550$desktopApp */(),
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            null,
            null,
            true,
            0,
            0,
            null,
            null,
            null,
            $composerx,
            1573248 | 14 & $dirty >> 3 | 112 & $dirty >> 3,
            12582912,
            0,
            8257464
         );
         if (error == null) {
            $composerx.startReplaceGroup(-124276619);
            $composerx.endReplaceGroup();
            Object var143 = null;
         } else {
            $composerx.startReplaceGroup(-124276618);
            ComposerKt.sourceInformation($composerx, "*379@17627L30,379@17659L36");
            String it = error;
            int var111/* $VF was: $i$a$-let-DesktopListenTogetherUiKt$JoinConfirmation$1$2 */ = 0;
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxx = 10;
            $this$dp$ivx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)),
               $composerx,
               6
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it,
               null,
               DesktopAppKt.getDesktopDestructive(),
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
               384,
               0,
               262138
            );
            $composerx.endReplaceGroup();
         }

         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxx = 20;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)), $composerx, 6
         );
         $i$f$getDpxx = 10;
         int $i$f$getDpxxxxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var107 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         Composer var97 = $composerx;
         $this$dp$ivx = 48;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var97, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxxx = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivxx = Alignment.Companion.getTop();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(var107, verticalAlignment$ivxx, var97, 14 & $this$dp$ivx >> 3 | 112 & $this$dp$ivx >> 3);
         modifier$iv$ivx = modifier$ivxxx;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = var97;
         $changed$iv$ivx = 112 & $this$dp$ivx << 3;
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
         var63/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var66/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedxx = 6 | 112 & $this$dp$ivx >> 6;
         $composerxx = $composer$ivxxx;
         $this$JoinConfirmation_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         var70/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$JoinConfirmation$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1236985653, "C382@17816L62,383@17891L82:DesktopListenTogetherUi.kt#crriy5");
         ButtonKt.TextButton(
            onBack,
            null,
            !busy,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$260580056$desktopApp(),
            $composerxx,
            805306368 | 14 & $dirty >> 15,
            506
         );
         boolean var10002 = !preview.isFull();
         Modifier var10004 = Modifier.Companion;
         int $this$dp$ivxxxxxx = 190;
         $i$f$forEach = 0;
         PrimaryButton(
            "Join party",
            busy,
            var10002,
            onJoin,
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10004, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx)),
            $composerxx,
            24582 | 112 & $dirty >> 6 | 7168 & $dirty >> 9,
            0
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var97);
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

      ScopeUpdateScope var146 = $composer.endRestartGroup();
      if (var146 != null) {
         var146.updateScope(DesktopListenTogetherUiKt::JoinConfirmation$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1421980556, startOffset = 18013, endOffset = 19107)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PartyRoom(
      DesktopListenTogether.State state, List<PartyActivity> activity, boolean busy, Function0<Unit> onLeave, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-1421980556);
      ComposerKt.sourceInformation($composer, "C(PartyRoom)N(state,activity,busy,onLeave)390@18184L17,390@18136L969:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(activity) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(busy) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onLeave) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1421980556, $dirty, -1, "com.music.bitchord.desktop.PartyRoom (DesktopListenTogetherUi.kt:389)");
         }

         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 24;
         $i$f$getDp = 0;
         Modifier var55 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $i$f$getDp = 18;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var58 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var58, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         RowScope $this$PartyRoom_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyRoom$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 2103678149, "C391@18387L129,391@18285L231,396@18626L473,396@18525L574:DesktopListenTogetherUi.kt#crriy5"
         );
         var10000 = SizeKt.fillMaxHeight$default(
            RowScope.weight$default($this$PartyRoom_u24lambda_u240, Modifier.Companion, 1.15F, false, 2, null), 0.0F, 1, null
         );
         Object var85 = null;
         Object var10002 = null;
         boolean var10003 = false;
         int $this$dp$ivx = 16;
         int $i$f$getDpxx = 0;
         Vertical var10004 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 760599825, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var63 = $composerx;
         boolean invalid$iv = $composer.changedInstance(state);
         int $i$f$cache = 0;
         Object it$iv = var63.rememberedValue();
         int var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var41 = null;
            boolean var42 = false;
            Object var43 = null;
            Object var44 = null;
            Vertical var45 = var10004;
            boolean var46 = false;
            Object var47 = null;
            Object var48 = null;
            Modifier var49 = var10000;
            int var50/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyRoom$1$1 */ = 0;
            Function1 var51 = DesktopListenTogetherUiKt::PartyRoom$lambda$0$0$0;
            var10000 = var49;
            var85 = var48;
            var10002 = var47;
            var10003 = var46;
            var10004 = var45;
            var10005 = var44;
            var10006 = var43;
            var10007 = var42;
            var10008 = var41;
            Object value$iv = var51;
            var63.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var60 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         LazyDslKt.LazyColumn(
            var10000,
            (LazyListState)var85,
            (PaddingValues)var10002,
            var10003,
            var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var60,
            $composerx,
            24576,
            494
         );
         var10000 = SizeKt.fillMaxHeight$default(
            RowScope.weight$default($this$PartyRoom_u24lambda_u240, Modifier.Companion, 0.85F, false, 2, null), 0.0F, 1, null
         );
         var85 = null;
         var10002 = null;
         var10003 = false;
         $this$dp$ivx = 16;
         $i$f$getDpxx = 0;
         var10004 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 760607817, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var65 = $composerx;
         invalid$iv = $composer.changedInstance(state) | $composer.changedInstance(activity) | ($dirty & 896) == 256 | ($dirty & 7168) == 2048;
         $i$f$cache = 0;
         it$iv = var65.rememberedValue();
         var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var70 = null;
            boolean var71 = false;
            Object var72 = null;
            Object var73 = null;
            Vertical var74 = var10004;
            boolean var75 = false;
            Object var76 = null;
            Object var77 = null;
            Modifier var78 = var10000;
            int var79/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyRoom$1$2 */ = 0;
            Function1 var80 = DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0;
            var10000 = var78;
            var85 = var77;
            var10002 = var76;
            var10003 = var75;
            var10004 = var74;
            var10005 = var73;
            var10006 = var72;
            var10007 = var71;
            var10008 = var70;
            Object value$iv = var80;
            var65.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var62 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         LazyDslKt.LazyColumn(
            var10000,
            (LazyListState)var85,
            (PaddingValues)var10002,
            var10003,
            var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var62,
            $composerx,
            24576,
            494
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
         var84.updateScope(DesktopListenTogetherUiKt::PartyRoom$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -723003190, startOffset = 19129, endOffset = 20339)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void RoomHero(DesktopListenTogether.State state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-723003190);
      ComposerKt.sourceInformation($composer, "C(RoomHero)N(state)413@19255L1082:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-723003190, $dirty, -1, "com.music.bitchord.desktop.RoomHero (DesktopListenTogetherUi.kt:411)");
         }

         DesktopListenTogether var10000 = DesktopListenTogether.INSTANCE;
         String var10001 = state.getCode();
         if (var10001 == null) {
            var10001 = "";
         }

         String invite = var10000.inviteUrl(var10001);
         Modifier var106 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var107 = DesktopSurfacesKt.desktopCardInset(
            var106,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var71 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var107, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         RowScope $this$RoomHero_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$RoomHero$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1885365573, "C414@19401L534,421@19944L21,422@19974L29,423@20012L319:DesktopListenTogetherUi.kt#crriy5"
         );
         Modifier modifier$iv = RowScope.weight$default($this$RoomHero_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         int var56/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$RoomHero_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var60/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$RoomHero$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx,
            1150476017,
            "C415@19510L10,415@19443L89,416@19545L96,417@19659L21,417@19730L10,417@19654L97,418@19764L29,419@19904L10,419@19806L119:DesktopListenTogetherUi.kt#crriy5"
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "PARTY CODE",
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
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall(),
            $composerxx,
            390,
            0,
            131066
         );
         String var108 = state.getCode();
         if (var108 == null) {
            var108 = "";
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var108,
            null,
            0L,
            null,
            TextUnitKt.getSp(30),
            null,
            FontWeight.Companion.getBold(),
            null,
            TextUnitKt.getSp(6),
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
            102260736,
            0,
            261806
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            connectionLine(state, $composerxx, 14 & $dirty),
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
            384,
            0,
            131066
         );
         Modifier var109 = Modifier.Companion;
         int $this$dp$ivx = 6;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var109, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Scan from a phone or copy the invite link",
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
            390,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         DesktopQrCodeKt.DesktopQrCode_rAjV9yQ/* $VF was: DesktopQrCode-rAjV9yQ */(invite, 0.0F, $composerx, 0, 2);
         Modifier var110 = Modifier.Companion;
         int $this$dp$ivxx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var110, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         $composer$ivxx = $composerx;
         $changed$ivxx = 384;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         modifier$iv = Modifier.Companion;
         verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         modifier$iv$ivx = modifier$iv;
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
         var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var56/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         $this$RoomHero_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         var60/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$RoomHero$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -935476194, "C424@20106L37,424@20085L236:DesktopListenTogetherUi.kt#crriy5");
         ComposerKt.sourceInformationMarkerStart($composerxx, 524013150, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var104 = $composerxx;
         boolean invalid$iv = $composerxx.changed(invite);
         int $i$f$cache = 0;
         Object it$iv = var104.rememberedValue();
         int var65/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var111;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var111 = it$iv;
         } else {
            int var66/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$RoomHero$1$2$1 */ = 0;
            Object value$iv = DesktopListenTogetherUiKt::RoomHero$lambda$0$1$0$0;
            var104.updateRememberedValue(value$iv);
            var111 = value$iv;
         }

         Function0 var68 = (Function0)var111;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ButtonKt.TextButton(
            var68,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$1313437948$desktopApp(),
            $composerxx,
            805306368,
            510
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

      ScopeUpdateScope var112 = $composer.endRestartGroup();
      if (var112 != null) {
         var112.updateScope(DesktopListenTogetherUiKt::RoomHero$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1944070467, startOffset = 20361, endOffset = 21673)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void NowPlayingCard(DesktopListenTogether.State state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1944070467);
      ComposerKt.sourceInformation($composer, "C(NowPlayingCard)N(state)436@20459L1212:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1944070467, $dirty, -1, "com.music.bitchord.desktop.NowPlayingCard (DesktopListenTogetherUi.kt:434)");
         }

         PartyTrack track = state.getPlayback().getTrack();
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var97 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var97;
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
         ColumnScope $this$NowPlayingCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$NowPlayingCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1507780181, "C437@20628L10,437@20560L90,438@20659L30:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "NOW PLAYING",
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
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall(),
            $composerx,
            390,
            0,
            131066
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         if (track == null) {
            $composerx.startReplaceGroup(-1507651160);
            ComposerKt.sourceInformation($composerx, "440@20731L53");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               "Nothing playing yet",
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
               null,
               $composerx,
               390,
               0,
               262138
            );
            PartyMember var114 = state.getYou();
            if (var114 != null ? var114.isHost() : false) {
               $composerx.startReplaceGroup(-1711198463);
               ComposerKt.sourceInformation($composerx, "441@20929L10,441@20828L122");
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  "Play a song and it will appear for everyone.",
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
                  MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall(),
                  $composerx,
                  390,
                  0,
                  131066
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-1507427557);
               $composerx.endReplaceGroup();
            }

            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1507390016);
            ComposerKt.sourceInformation($composerx, "443@20980L675");
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 384;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$iv = Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
            int var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var56/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            RowScope $this$NowPlayingCard_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            int var60/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$NowPlayingCard$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 109483893, "C444@21050L97,445@21164L29,446@21210L431:DesktopListenTogetherUi.kt#crriy5");
            String var115 = track.getThumbnailUrl();
            Modifier var10001 = Modifier.Companion;
            int $this$dp$ivxx = 62;
            int $i$f$getDpxx = 0;
            var10001 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            $this$dp$ivxx = 8;
            $i$f$getDpxx = 0;
            DesktopArtworkKt.DesktopArtwork(
               var115,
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
            var10000 = Modifier.Companion;
            $this$dp$ivxx = 14;
            $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
            );
            Modifier var104 = RowScope.weight$default($this$NowPlayingCard_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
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
            Modifier modifier$iv$ivxx = var104;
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
            int var81/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
            int var84/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxxx;
            ColumnScope $this$NowPlayingCard_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var88/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$NowPlayingCard$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 2078564559, "C447@21260L99,448@21380L92:DesktopListenTogetherUi.kt#crriy5");
            String var89 = track.getTitle();
            FontWeight var90 = FontWeight.Companion.getSemiBold();
            int it = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var89, null, 0L, null, 0L, null, var90, null, 0L, null, null, 0L, it, false, 1, 0, null, null, $composerxxx, 1572864, 24960, 241598
            );
            var89 = track.getArtist();
            long var92 = DesktopAppKt.getDesktopSecondary();
            int var94/* $VF was: $i$a$-let-DesktopListenTogetherUiKt$NowPlayingCard$1$1$1$1 */ = TextOverflow.Companion
               .getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var89,
               null,
               var92,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var94/* $VF was: $i$a$-let-DesktopListenTogetherUiKt$NowPlayingCard$1$1$1$1 */,
               false,
               1,
               0,
               null,
               null,
               $composerxxx,
               384,
               24960,
               241658
            );
            var89 = state.getPlayback().getStartedByName();
            if (var89 == null) {
               $composerxxx.startReplaceGroup(2078817300);
               $composerxxx.endReplaceGroup();
               Object var117 = null;
            } else {
               $composerxxx.startReplaceGroup(2078817301);
               ComposerKt.sourceInformation($composerxxx, "*449@21600L10,449@21529L92");
               String itx = var89;
               var94/* $VF was: $i$a$-let-DesktopListenTogetherUiKt$NowPlayingCard$1$1$1$1 */ = 0;
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  "Started by " + itx,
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
                  MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall(),
                  $composerxxx,
                  384,
                  0,
                  131066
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

      ScopeUpdateScope var118 = $composer.endRestartGroup();
      if (var118 != null) {
         var118.updateScope(DesktopListenTogetherUiKt::NowPlayingCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 276650362, startOffset = 21695, endOffset = 22838)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void QueueCard(DesktopListenTogether.State state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(276650362);
      ComposerKt.sourceInformation($composer, "C(QueueCard)N(state)458@21751L1085:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(276650362, $dirty, -1, "com.music.bitchord.desktop.QueueCard (DesktopListenTogetherUi.kt:457)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var107 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var107;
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
         ColumnScope $this$QueueCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$QueueCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2116829503, "C459@21916L10,459@21852L86,460@21947L29:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "UP NEXT",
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
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall(),
            $composerx,
            390,
            0,
            131066
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         List upcoming = CollectionsKt.take(CollectionsKt.drop(state.getQueue().getItems(), RangesKt.coerceAtLeast(state.getQueue().getIndex() + 1, 0)), 5);
         if (upcoming.isEmpty()) {
            $composerx.startReplaceGroup(763006347);
            ComposerKt.sourceInformation($composerx, "462@22105L59");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               "The shared queue is empty",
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
               null,
               $composerx,
               390,
               0,
               262138
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-2116550318);
            $composerx.endReplaceGroup();
         }

         $composerx.startReplaceGroup(763009400);
         ComposerKt.sourceInformation($composerx, "*465@22333L487");
         Iterable $this$forEachIndexed$iv = upcoming;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var38 = index$iv++;
            if (var38 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            PartyTrack track = (PartyTrack)item$iv;
            int index = var38;
            int var41/* $VF was: $i$a$-forEachIndexed-DesktopListenTogetherUiKt$QueueCard$1$1 */ = 0;
            boolean var127;
            if (index > 0) {
               $composerx.startReplaceGroup(-1678735518);
               ComposerKt.sourceInformation($composerx, "464@22269L7");
               CompositionLocal horizontalArrangement$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
               Composer verticalAlignment$iv = $composerx;
               int $changed$ivxx = 6;
               int $i$f$getCurrent = 0;
               ComposerKt.sourceInformationMarkerStart(verticalAlignment$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
               Object $i$f$Row = verticalAlignment$iv.consume(horizontalArrangement$iv);
               ComposerKt.sourceInformationMarkerEnd(verticalAlignment$iv);
               boolean modifier$iv = !(Boolean)$i$f$Row;
               $composerx.endReplaceGroup();
               var127 = modifier$iv;
            } else {
               $composerx.startReplaceGroup(-501192269);
               $composerx.endReplaceGroup();
               var127 = false;
            }

            if (var127) {
               $composerx.startReplaceGroup(-1678734420);
               ComposerKt.sourceInformation($composerx, "464@22278L42");
               DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
                  null, 0.0F, DesktopSurfacesKt.getDesktopCardEdge(), $composerx, 384, 3
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-501119104);
               $composerx.endReplaceGroup();
            }

            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxx = 9;
            int $i$f$getDpxx = 0;
            Modifier var119 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 1, null
            );
            androidx.compose.ui.Alignment.Vertical var114 = Alignment.Companion.getCenterVertically();
            Composer var115 = $composerx;
            int $changed$ivxx = 390;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var115, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, var114, var115, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            Modifier modifier$iv$ivx = var119;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var115;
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
            int var62/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var65/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxx;
            RowScope $this$QueueCard_u24lambda_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var69/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$QueueCard$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -365002628, "C466@22453L80,467@22550L256:DesktopListenTogetherUi.kt#crriy5");
            String modifier$iv = String.valueOf(index + 1);
            long var71 = DesktopAppKt.getDesktopSecondary();
            var10000 = Modifier.Companion;
            int $this$dp$ivxxx = 28;
            int $i$f$getDpxxx = 0;
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               modifier$iv,
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
               var71,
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
               432,
               0,
               262136
            );
            Modifier var120 = RowScope.weight$default($this$QueueCard_u24lambda_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
            Composer $composer$ivxxx = $composerxx;
            $this$dp$ivxxx = 0;
            $i$f$getDpxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
            Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxxx, 14 & $this$dp$ivxxx >> 3 | 112 & $this$dp$ivxxx >> 3
            );
            Modifier modifier$iv$ivxx = var120;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = $composer$ivxxx;
            int $changed$iv$ivxx = 112 & $this$dp$ivxxx << 3;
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
            int var92/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int var95/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $this$dp$ivxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            ColumnScope $this$QueueCard_u24lambda_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var99/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$QueueCard$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -101983925, "C468@22600L65,469@22753L10,469@22686L102:DesktopListenTogetherUi.kt#crriy5");
            String var100 = track.getTitle();
            int var101 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var100, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, var101, false, 1, 0, null, null, $composerxxx, 0, 24960, 241662
            );
            var100 = track.getArtist();
            long var102 = DesktopAppKt.getDesktopSecondary();
            TextStyle var104 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var100, null, var102, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, var104, $composerxxx, 384, 24576, 114682
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var115);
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

      ScopeUpdateScope var130 = $composer.endRestartGroup();
      if (var130 != null) {
         var130.updateScope(DesktopListenTogetherUiKt::QueueCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1799012098, startOffset = 22860, endOffset = 23757)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MembersCard(DesktopListenTogether.State state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1799012098);
      ComposerKt.sourceInformation($composer, "C(MembersCard)N(state)478@22918L837:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1799012098, $dirty, -1, "com.music.bitchord.desktop.MembersCard (DesktopListenTogetherUi.kt:477)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var66 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var66;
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
         ColumnScope $this$MembersCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$MembersCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1573503921, "C479@23019L329,483@23357L29:DesktopListenTogetherUi.kt#crriy5");
         androidx.compose.ui.Alignment.Vertical index$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, index$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier index = modifier$iv;
         MeasurePolicy var40 = measurePolicy$ivx;
         Composer $this$cache$iv = $composer$ivxx;
         int invalid$iv = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$cache$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($this$cache$iv, 0));
         CompositionLocalMap localMap$iv$ivx = $this$cache$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($this$cache$iv, index);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $this$cache$iv;
         int $changed$iv$iv$ivx = 6 | 896 & invalid$iv << 6;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var40, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var55/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$MembersCard_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var59/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$MembersCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 1291776138, "C480@23151L10,480@23085L120,481@23316L10,481@23218L120:DesktopListenTogetherUi.kt#crriy5"
         );
         long var60 = DesktopAppKt.getDesktopSecondary();
         TextStyle var62 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall();
         Modifier var63 = RowScope.weight$default($this$MembersCard_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "LISTENING", var63, var60, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var62, $composerxx, 390, 0, 131064
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            state.getMembers().size() + "/" + state.getMaxMembers(),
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
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall(),
            $composerxx,
            384,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($this$cache$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         $composerx.startReplaceGroup(-919061044);
         ComposerKt.sourceInformation($composerx, "*486@23664L75,486@23561L178");
         Iterable $this$forEachIndexed$iv = state.getMembers();
         int $i$f$forEachIndexed = 0;
         int index$ivx = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            $i$f$Row = index$ivx++;
            if ($i$f$Row < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            PartyMember var77 = (PartyMember)item$iv;
            int indexx = $i$f$Row;
            int var79/* $VF was: $i$a$-forEachIndexed-DesktopListenTogetherUiKt$MembersCard$1$2 */ = 0;
            boolean var101;
            if (indexx > 0) {
               $composerx.startReplaceGroup(201859711);
               ComposerKt.sourceInformation($composerx, "485@23497L7");
               CompositionLocal var80 = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
               Composer var82 = $composerx;
               $i$f$Layoutx = 6;
               compositeKeyHash$iv$ivx = 0;
               ComposerKt.sourceInformationMarkerStart(var82, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
               localMap$iv$ivx = var82.consume(var80);
               ComposerKt.sourceInformationMarkerEnd(var82);
               boolean var90 = !(Boolean)localMap$iv$ivx;
               $composerx.endReplaceGroup();
               var101 = var90;
            } else {
               $composerx.startReplaceGroup(1962684982);
               $composerx.endReplaceGroup();
               var101 = false;
            }

            if (var101) {
               $composerx.startReplaceGroup(201860809);
               ComposerKt.sourceInformation($composerx, "485@23506L42");
               DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
                  null, 0.0F, DesktopSurfacesKt.getDesktopCardEdge(), $composerx, 384, 3
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(1962758147);
               $composerx.endReplaceGroup();
            }

            PartyMember var102 = var77;
            String var10001 = var77.getMemberId();
            PartyMember var10002 = state.getYou();
            boolean var104 = Intrinsics.areEqual(var10001, var10002 != null ? var10002.getMemberId() : null);
            var10002 = state.getYou();
            boolean var106 = (var10002 != null ? var10002.isHost() : false) && !var77.isHost();
            ComposerKt.sourceInformationMarkerStart($composerx, 201865898, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            $this$cache$iv = $composerx;
            boolean invalid$ivx = $composerx.changedInstance(var77);
            $i$f$Layoutx = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10003;
            if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               boolean var92 = var106;
               boolean var93 = var104;
               PartyMember var94 = var77;
               $i$f$ReusableComposeNodex = 0;
               Function0 var96 = DesktopListenTogetherUiKt::MembersCard$lambda$0$1$0$0;
               var102 = var94;
               var104 = var93;
               var106 = var92;
               Object value$iv = var96;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var91 = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            MemberRow(var102, var104, var106, var91, $composerx, 0);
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

      ScopeUpdateScope var103 = $composer.endRestartGroup();
      if (var103 != null) {
         var103.updateScope(DesktopListenTogetherUiKt::MembersCard$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1351652461, startOffset = 23779, endOffset = 25535)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void HostControls(DesktopListenTogether.State state, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1351652461);
      ComposerKt.sourceInformation($composer, "C(HostControls)N(state)495@23838L1695:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(state) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1351652461, $dirty, -1, "com.music.bitchord.desktop.HostControls (DesktopListenTogetherUi.kt:494)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var95 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var95;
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
         ColumnScope $this$HostControls_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$HostControls$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 815287570, "C496@24009L10,496@23939L92,497@24040L30,498@24079L585,507@24701L7,512@24892L635:DesktopListenTogetherUi.kt#crriy5"
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "HOST CONTROLS",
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
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall(),
            $composerx,
            390,
            0,
            131066
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var55/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$HostControls_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var59/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$HostControls$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 671966797, "C499@24145L118,500@24276L29,501@24318L233,505@24612L41,505@24564L90:DesktopListenTogetherUi.kt#crriy5"
         );
         ImageVector var203 = state.getHostOnlyControl() ? BitChordIcons.INSTANCE.getLock() : BitChordIcons.INSTANCE.getLockOpen();
         Modifier var10002 = Modifier.Companion;
         int $this$dp$ivxx = 20;
         int $i$f$getDpxx = 0;
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(
            var203,
            null,
            SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
            0L,
            $composerxx,
            432,
            8
         );
         var10000 = Modifier.Companion;
         $this$dp$ivxx = 10;
         $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
         );
         Modifier var138 = RowScope.weight$default($this$HostControls_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer it$iv = $composerxx;
         int $changed$ivxxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            it$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, it$iv, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier value$iv = var138;
         Object value$ivx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = it$iv;
         int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, value$iv);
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
         int var80/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, (MeasurePolicy)value$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
         int var83/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$HostControls_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var87/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$HostControls$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -805609965, "C502@24364L35,503@24516L10,503@24416L121:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Only I can control playback", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 6, 0, 262142
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Guests can still pause on their own device.",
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
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall(),
            $composerxxx,
            390,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(it$iv);
         boolean var205 = state.getHostOnlyControl();
         DesktopListenTogether var139 = DesktopListenTogether.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1961353474, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var163 = $composerxx;
         boolean invalid$iv = $composerxx.changedInstance(var139);
         $changed$ivxxxx = 0;
         $i$f$Columnx = (int)var163.rememberedValue();
         int var167/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10001;
         if (!invalid$iv && $i$f$Columnx != Composer.Companion.getEmpty()) {
            var10001 = $i$f$Columnx;
         } else {
            boolean var88 = var205;
            int var171/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$HostControls$1$1$2 */ = 0;
            KFunction var89 = new Function1<Boolean, Unit>(var139) {
               public final void invoke(boolean p0) {
                  ((DesktopListenTogether)this.receiver).setHostOnlyControl(p0);
               }
            };
            var205 = var88;
            value$ivx = var89;
            var163.updateRememberedValue(value$ivx);
            var10001 = value$ivx;
         }

         KFunction var146 = (KFunction)var10001;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         SwitchKt.Switch(var205, (Function1<? super Boolean, Unit>)var146, null, null, false, null, null, $composerxx, 0, 124);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         CompositionLocal var99 = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer var103 = $composerx;
         int $changed$ivxxxxxx = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(var103, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var111 = var103.consume(var99);
         ComposerKt.sourceInformationMarkerEnd(var103);
         if ((Boolean)var111) {
            $composerx.startReplaceGroup(816004847);
            ComposerKt.sourceInformation($composerx, "508@24724L30");
            var10000 = Modifier.Companion;
            $this$dp$ivx = 20;
            $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(816079340);
            ComposerKt.sourceInformation($composerx, "510@24784L89");
            long var90 = DesktopSurfacesKt.getDesktopCardEdge();
            var10000 = Modifier.Companion;
            int $this$dp$ivxxx = 10;
            int $i$f$getDpxxx = 0;
            DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
               PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
                  var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 1, null
               ),
               0.0F,
               var90,
               $composerx,
               390,
               2
            );
            $composerx.endReplaceGroup();
         }

         verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         $composer$ivxx = $composerx;
         int $changed$ivxxxxxxx = 384;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivx, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxxxxxxx >> 3 | 112 & $changed$ivxxxxxxx >> 3
         );
         modifier$iv$ivx = modifier$ivx;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & $changed$ivxxxxxxx << 3;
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
         var52/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var55/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxxxxxxx >> 6;
         $composerxx = $composer$ivxxx;
         $this$HostControls_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         var59/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$HostControls$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -1866276078, "C513@24958L209,517@25242L61,517@25180L123,518@25316L91,519@25456L61,519@25420L97:DesktopListenTogetherUi.kt#crriy5"
         );
         Modifier var140 = RowScope.weight$default($this$HostControls_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var147 = $composerxx;
         int $changed$ivxxxxxxxx = 0;
         $changed$ivxxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var147, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         horizontalAlignment$ivx = Alignment.Companion.getStart();
         measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivx, var147, 14 & $changed$ivxxxxxxxx >> 3 | 112 & $changed$ivxxxxxxxx >> 3
         );
         value$iv = var140;
         value$ivx = measurePolicy$ivxx;
         $composer$iv$ivxx = var147;
         $changed$iv$ivxx = 112 & $changed$ivxxxxxxxx << 3;
         $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, value$iv);
         factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivxx = $composer$iv$ivxx;
         $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
         $i$f$ReusableComposeNodexx = 0;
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

         $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
         var80/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, (MeasurePolicy)value$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         $composer$ivxxxx = $composer$iv$iv$ivxx;
         var83/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxxx = 6 | 112 & $changed$ivxxxxxxxx >> 6;
         $composerxxx = $composer$ivxxxx;
         $this$HostControls_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         var87/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$HostControls$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -177181598, "C514@25004L18,515@25132L10,515@25039L114:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Party size", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 6, 0, 262142
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Never removes people already inside.",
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
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall(),
            $composerxxx,
            390,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var147);
         String var208 = "−";
         boolean var212 = state.getMaxMembers() > Math.max(2, state.getMembers().size());
         ComposerKt.sourceInformationMarkerStart($composerxx, -891477857, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var160 = $composerxx;
         boolean invalid$ivx = $composer.changedInstance(state);
         $i$f$getDpxx = 0;
         Object it$ivx = var160.rememberedValue();
         $changed$ivxxxx = 0;
         Object var215;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var215 = it$ivx;
         } else {
            boolean var196 = var212;
            String var198 = "−";
            int var169/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$HostControls$1$2$2 */ = 0;
            Function0 var92 = DesktopListenTogetherUiKt::HostControls$lambda$0$1$1$0;
            var208 = var198;
            var212 = var196;
            Object value$ivxx = var92;
            var160.updateRememberedValue(value$ivxx);
            var215 = value$ivxx;
         }

         Function0 var141 = (Function0)var215;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Stepper(var208, var212, var141, $composerxx, 6);
         String var209 = String.valueOf(state.getMaxMembers());
         Modifier var213 = Modifier.Companion;
         $this$dp$ivxx = 30;
         $i$f$Columnx = 0;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var209,
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var213, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */()),
            0L,
            0,
            false,
            0,
            0,
            null,
            null,
            $composerxx,
            48,
            0,
            261116
         );
         String var210 = "+";
         var212 = state.getMaxMembers() < 10;
         ComposerKt.sourceInformationMarkerStart($composerxx, -891471009, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var162 = $composerxx;
         boolean invalid$ivxx = $composer.changedInstance(state);
         $i$f$getDpxx = 0;
         it$ivx = var162.rememberedValue();
         $changed$ivxxxx = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var215 = it$ivx;
         } else {
            boolean var197 = var212;
            String var199 = "+";
            int var170/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$HostControls$1$2$3 */ = 0;
            Function0 var200 = DesktopListenTogetherUiKt::HostControls$lambda$0$1$2$0;
            var210 = var199;
            var212 = var197;
            Object value$ivxx = var200;
            var162.updateRememberedValue(value$ivxx);
            var215 = value$ivxx;
         }

         Function0 var143 = (Function0)var215;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Stepper(var210, var212, var143, $composerxx, 6);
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

      ScopeUpdateScope var211 = $composer.endRestartGroup();
      if (var211 != null) {
         var211.updateScope(DesktopListenTogetherUiKt::HostControls$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1127246775, startOffset = 25557, endOffset = 26315)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ActivityCard(List<PartyActivity> entries, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1127246775);
      ComposerKt.sourceInformation($composer, "C(ActivityCard)N(entries)526@25622L59,527@25686L627:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(entries) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1127246775, $dirty, -1, "com.music.bitchord.desktop.ActivityCard (DesktopListenTogetherUi.kt:525)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 952394322, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer verticalArrangement$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = verticalArrangement$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var11/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$ActivityCard$clock$1 */ = 0;
            Object value$iv = new SimpleDateFormat("HH:mm", Locale.getDefault());
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         SimpleDateFormat modifier$iv = (SimpleDateFormat)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SimpleDateFormat clock = modifier$iv;
         Modifier var65 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var65 = DesktopSurfacesKt.desktopCardInset(
            var65,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         Modifier var51 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var65, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Composer var56 = $composer;
         it$iv = 0;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var56, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var56, 14 & it$iv >> 3 | 112 & it$iv >> 3
         );
         Modifier modifier$iv$iv = var51;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var56;
         int $changed$iv$iv = 112 & it$iv << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$ActivityCard_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$ActivityCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -734608018, "C528@25852L10,528@25787L87,529@25883L29:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "ACTIVITY",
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
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall(),
            $composerx,
            390,
            0,
            131066
         );
         var65 = Modifier.Companion;
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var65, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         $composerx.startReplaceGroup(2054517599);
         ComposerKt.sourceInformation($composerx, "*533@26120L10,531@25968L329");
         Iterable $this$forEach$iv = CollectionsKt.take(entries, 8);
         $i$f$getDpxx = 0;

         for (Object element$iv : $this$forEach$iv) {
            PartyActivity entry = (PartyActivity)element$iv;
            int var38/* $VF was: $i$a$-forEach-DesktopListenTogetherUiKt$ActivityCard$1$1 */ = 0;
            String var68 = clock.format(new Date(entry.getAtMs()));
            String var10001 = entry.getBy();
            CharSequence var39 = entry.getDetail();
            CharSequence var10002;
            if (StringsKt.isBlank(var39)) {
               String var40 = var10001;
               String var41 = var68;
               int var42/* $VF was: $i$a$-ifBlank-DesktopListenTogetherUiKt$ActivityCard$1$1$1 */ = 0;
               String var43 = entry.getAction();
               var68 = var41;
               var10001 = var40;
               var10002 = var43;
            } else {
               var10002 = var39;
            }

            String var44 = var68 + "  " + var10001 + ": " + var10002;
            TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
            int var64 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            var65 = Modifier.Companion;
            int $this$dp$ivxxx = 3;
            int $i$f$getDpxxx = 0;
            Modifier var47 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var65, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 1, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var44, var47, 0L, null, 0L, null, null, null, 0L, null, null, 0L, var64, false, 1, 0, null, var63, $composerx, 48, 24960, 110588
            );
         }

         $composerx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var56);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var70 = $composer.endRestartGroup();
      if (var70 != null) {
         var70.updateScope(DesktopListenTogetherUiKt::ActivityCard$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -846917076, startOffset = 26337, endOffset = 27265)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MemberRow(PartyMember member, boolean isYou, boolean canKick, Function0<Unit> onKick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-846917076);
      ComposerKt.sourceInformation($composer, "C(MemberRow)N(member,isYou,canKick,onKick)544@26432L831:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(member) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isYou) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(canKick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onKick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-846917076, $dirty, -1, "com.music.bitchord.desktop.MemberRow (DesktopListenTogetherUi.kt:543)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 9;
         int $i$f$getDp = 0;
         Modifier var67 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var67;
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
         RowScope $this$MemberRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$MemberRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1022509174, "C545@26544L53,546@26606L29,547@26644L410:DesktopListenTogetherUi.kt#crriy5");
         PartyAvatar(member.getAvatarUrl(), 34, member.getDisplayName(), $composerx, 48, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var69 = RowScope.weight$default($this$MemberRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier modifier$iv$ivx = var69;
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
         ColumnScope $this$MemberRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$MemberRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1674186793, "C548@26686L124,552@27009L10,549@26823L221:DesktopListenTogetherUi.kt#crriy5");
         CharSequence var63 = member.getDisplayName();
         CharSequence var75;
         if (StringsKt.isBlank(var63)) {
            int var64/* $VF was: $i$a$-ifBlank-DesktopListenTogetherUiKt$MemberRow$1$1$1 */ = 0;
            var75 = "Someone";
         } else {
            var75 = var63;
         }

         String var65 = var75 + (isYou ? " · You" : "");
         int var73 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var65, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, var73, false, 1, 0, null, null, $composerxx, 0, 24960, 241662
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            member.isHost() ? "Host" : (!member.getConnected() ? "Away" : "Connected"),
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
            384,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (canKick) {
            $composerx.startReplaceGroup(-32967675);
            ComposerKt.sourceInformation($composerx, "555@27076L181");
            Modifier var10001 = Modifier.Companion;
            $this$dp$ivx = 30;
            $i$f$getDpx = 0;
            IconButtonKt.IconButton(
               onKick,
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               false,
               null,
               null,
               null,
               ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1851365495$desktopApp/* $VF was: getLambda$-1851365495$desktopApp */(),
               $composerx,
               1572912 | 14 & $dirty >> 9,
               60
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1021823982);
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

      ScopeUpdateScope var76 = $composer.endRestartGroup();
      if (var76 != null) {
         var76.updateScope(DesktopListenTogetherUiKt::MemberRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -727753040, startOffset = 27287, endOffset = 27920)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PartyAvatar(String url, int size, String fallback, Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(-727753040);
      ComposerKt.sourceInformation($composer, "C(PartyAvatar)N(url,size,fallback):DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(url) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(size) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(fallback) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 4) != 0) {
            fallback = "";
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-727753040, $dirty, -1, "com.music.bitchord.desktop.PartyAvatar (DesktopListenTogetherUi.kt:562)");
         }

         if (url != null) {
            $composer.startReplaceGroup(504184726);
            ComposerKt.sourceInformation($composer, "564@27384L76");
            Modifier var10001 = Modifier.Companion;
            int $this$dp$iv = size;
            int $i$f$getDp = 0;
            DesktopArtworkKt.DesktopArtwork(
               url,
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               null,
               null,
               size * 3,
               $composer,
               14 & $dirty,
               12
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(504292916);
            ComposerKt.sourceInformation($composer, "566@27482L430");
            Modifier var10000 = Modifier.Companion;
            int $this$dp$iv = size;
            int $i$f$getDp = 0;
            var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               DesktopSurfacesKt.getDesktopCardInsetFill(),
               null,
               2,
               null
            );
            double $this$dp$ivx = 0.5;
            int $i$f$getDpx = 0;
            Modifier var44 = BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
               var10000,
               Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx),
               DesktopSurfacesKt.getDesktopCardEdge(),
               RoundedCornerShapeKt.getCircleShape()
            );
            Alignment var46 = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            byte $changed$iv = 48;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var46, propagateMinConstraints$iv);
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
            int var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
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
            int var30/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$iv >> 6;
            Composer $composerx = $composer$ivx;
            BoxScope $this$PartyAvatar_u24lambda_u240 = BoxScopeInstance.INSTANCE;
            int var34/* $VF was: $i$a$-Box-DesktopListenTogetherUiKt$PartyAvatar$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, -2024161257, "C:DesktopListenTogetherUi.kt#crriy5");
            if (!StringsKt.isBlank(fallback)) {
               $composerx.startReplaceGroup(488894522);
               ComposerKt.sourceInformation($composerx, "570@27719L64");
               String var49 = StringsKt.take(fallback, 1).toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var49, "toUpperCase(...)");
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var49,
                  null,
                  0L,
                  null,
                  0L,
                  null,
                  FontWeight.Companion.getBold(),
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
                  1572864,
                  0,
                  262078
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-2024056509);
               ComposerKt.sourceInformation($composerx, "571@27801L101");
               ImageVector var35 = BitChordIcons.INSTANCE.getPerson();
               long var36 = DesktopAppKt.getDesktopSecondary();
               var10000 = Modifier.Companion;
               float $this$dp$ivxx = size * 0.55F;
               int $i$f$getDpxx = 0;
               Modifier var40 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var35, null, var40, var36, $composerx, 3120, 0);
               $composerx.endReplaceGroup();
            }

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

      ScopeUpdateScope var51 = $composer.endRestartGroup();
      if (var51 != null) {
         var51.updateScope(DesktopListenTogetherUiKt::PartyAvatar$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1212010396, startOffset = 27942, endOffset = 28272)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void Stepper(String label, boolean enabled, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1212010396);
      ComposerKt.sourceInformation($composer, "C(Stepper)N(label,enabled,onClick)578@28014L256:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(enabled) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1212010396, $dirty, -1, "com.music.bitchord.desktop.Stepper (DesktopListenTogetherUi.kt:577)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         Modifier var35 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               DesktopSurfacesKt.getDesktopCardInsetFill(),
               null,
               2,
               null
            ),
            enabled,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         Alignment var36 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var36, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var35;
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
         BoxScope $this$Stepper_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-DesktopListenTogetherUiKt$Stepper$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 194662986, "C581@28201L67:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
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
            $composerx,
            14 & $dirty,
            0,
            262138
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

      ScopeUpdateScope var37 = $composer.endRestartGroup();
      if (var37 != null) {
         var37.updateScope(DesktopListenTogetherUiKt::Stepper$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 700419434, startOffset = 28294, endOffset = 28897)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PrimaryButton(
      String label, boolean busy, boolean enabled, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int var7
   ) {
      $composer = $composer.startRestartGroup(700419434);
      ComposerKt.sourceInformation(
         $composer, "C(PrimaryButton)N(label,busy,enabled,onClick,modifier)596@28599L72,598@28722L173,592@28456L439:DesktopListenTogetherUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(busy) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(enabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 16) != 0) {
            modifier = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(700419434, $dirty, -1, "com.music.bitchord.desktop.PrimaryButton (DesktopListenTogetherUi.kt:591)");
         }

         boolean var9 = enabled && !busy;
         RoundedCornerShape var10 = RoundedCornerShapeKt.RoundedCornerShape(50);
         ButtonColors var11 = ButtonDefaults.INSTANCE
            .buttonColors_ro_MJ88/* $VF was: buttonColors-ro_MJ88 */(
               DesktopAccentKt.getDesktopAccent(),
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               0L,
               0L,
               $composer,
               48 | ButtonDefaults.$stable << 12,
               12
            );
         int $this$dp$iv = 46;
         int $i$f$getDp = 0;
         Modifier var12 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         ButtonKt.Button(
            onClick,
            var12,
            var9,
            var10,
            var11,
            null,
            null,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(-715742886, true, DesktopListenTogetherUiKt::PrimaryButton$lambda$0, $composer, 54),
            $composer,
            805306368 | 14 & $dirty >> 9,
            480
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopListenTogetherUiKt::PrimaryButton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 900667405, startOffset = 28919, endOffset = 29230)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void Notice(String text, boolean destructive, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(900667405);
      ComposerKt.sourceInformation($composer, "C(Notice)N(text,destructive)609@29097L10,606@28972L256:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(destructive) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(900667405, $dirty, -1, "com.music.bitchord.desktop.Notice (DesktopListenTogetherUi.kt:605)");
         }

         long var5 = destructive ? DesktopAppKt.getDesktopDestructive() : DesktopAppKt.getDesktopSecondary();
         TextStyle var7 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Modifier var8 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            text, var8, var5, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var7, $composer, 14 & $dirty, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var15 = $composer.endRestartGroup();
      if (var15 != null) {
         var15.updateScope(DesktopListenTogetherUiKt::Notice$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -2048851398, startOffset = 29252, endOffset = 29582)
   @Composable
   private static final String connectionLine(DesktopListenTogether.State state, Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, -2048851398, "C(connectionLine)N(state):DesktopListenTogetherUi.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2048851398, $changed, -1, "com.music.bitchord.desktop.connectionLine (DesktopListenTogetherUi.kt:615)");
      }

      String var3 = state.getConnection() == DesktopListenTogether.Connection.CONNECTING
         ? "Reconnecting…"
         : (
            state.getConnection() == DesktopListenTogether.Connection.OFFLINE
               ? "Offline"
               : (!state.getClockSynced() ? "Syncing clocks…" : "In sync · " + state.getRoundTripMs() + " ms")
         );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   private static final String serverStatusLine(DesktopListenTogether.ServerStatus status) {
      return status.getHealth() == DesktopListenTogether.Health.CHECKING
         ? "Checking the party server…"
         : (
            status.getHealth() == DesktopListenTogether.Health.OFFLINE
               ? "Party server is offline"
               : (
                  status.isFallback()
                     ? "Custom server is offline · built-in server online · " + status.getLatencyMs() + " ms"
                     : "Party server online · " + status.getLatencyMs() + " ms"
               )
         );
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$1$0(CoroutineScope $scope, final MutableState $busy$delegate) {
      DesktopListenTogetherDialog$lambda$21($busy$delegate, true);
      BuildersKt.launch$default($scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DesktopListenTogether var10000 = DesktopListenTogether.INSTANCE;
                  Continuation var10001 = this;
                  this.label = 1;
                  if (var10000.leaveParty(var10001) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$21($busy$delegate, false);
            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$2$0(MutableState $nickname$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopListenTogetherDialog$lambda$9($nickname$delegate, StringsKt.take(it, 80));
      DesktopListenTogether.INSTANCE.setNickname(DesktopListenTogetherDialog$lambda$8($nickname$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$3$0(MutableState $preview$delegate, MutableState $localError$delegate) {
      DesktopListenTogetherDialog$lambda$18($preview$delegate, null);
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$4$0(
      CoroutineScope $scope,
      final MutableState $busy$delegate,
      final MutableState $localError$delegate,
      final MutableState $preview$delegate,
      final MutableState $nickname$delegate
   ) {
      DesktopListenTogetherDialog$lambda$21($busy$delegate, true);
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      BuildersKt.launch$default($scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = DesktopListenTogether.INSTANCE;
                  PartyPreview var10001 = DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$17($preview$delegate);
                  Intrinsics.checkNotNull(var10001);
                  String var10 = var10001.getCode();
                  String var10002 = DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$8($nickname$delegate);
                  Continuation var10003 = this;
                  this.label = 1;
                  var10000 = (DesktopListenTogether)var10000.joinParty_0E7RQCE/* $VF was: joinParty-0E7RQCE */(var10, var10002, var10003);
                  if (var10000 == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DesktopListenTogether)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var2 = var10000;
            MutableState var3 = $localError$delegate;
            Throwable var9 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2);
            if (var9 != null) {
               Throwable var4 = var9;
               Throwable it = var4;
               int var6/* $VF was: $i$a$-onFailure-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$5$1$1$1 */ = 0;
               DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$24(var3, it.getMessage());
            }

            DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$21($busy$delegate, false);
            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$5$0(MutableState $nickname$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopListenTogetherDialog$lambda$9($nickname$delegate, StringsKt.take(it, 80));
      DesktopListenTogether.INSTANCE.setNickname(DesktopListenTogetherDialog$lambda$8($nickname$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$6$0(MutableState $maxMembers$delegate, int it) {
      DesktopListenTogetherDialog$lambda$12($maxMembers$delegate, RangesKt.coerceIn(it, 2, 10));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$7$0(MutableState $code$delegate, MutableState $localError$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      MutableState var10000 = $code$delegate;
      String var10001 = JamInvite.INSTANCE.parse(it);
      if (var10001 == null) {
         String $this$filter$iv = it;
         MutableState var13 = $code$delegate;
         int $i$f$filter = 0;
         CharSequence $this$filterTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new StringBuilder();
         int $i$f$filterTo = 0;
         int index$iv$iv = 0;

         for (int var9 = $this$filterTo$iv$iv.length(); index$iv$iv < var9; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            char p0 = element$iv$iv;
            int var12/* $VF was: $i$a$-filter-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$8$1$1 */ = 0;
            if (Character.isLetterOrDigit(p0)) {
               destination$iv$iv.append(element$iv$iv);
            }
         }

         var10001 = ((StringBuilder)destination$iv$iv).toString();
         var10000 = var13;
         var10001 = var10001.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
         var10001 = StringsKt.take(var10001, 6);
      }

      DesktopListenTogetherDialog$lambda$6(var10000, var10001);
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$8$0(MutableState $serverDraft$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopListenTogetherDialog$lambda$15($serverDraft$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$9$0(MutableState $localError$delegate, MutableState $serverDraft$delegate) {
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      Object var2 = DesktopListenTogether.INSTANCE
         .normalizeServerUrl_IoAF18A/* $VF was: normalizeServerUrl-IoAF18A */(DesktopListenTogetherDialog$lambda$14($serverDraft$delegate));
      if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var2)) {
         String normalized = (String)var2;
         int var4/* $VF was: $i$a$-onSuccess-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$10$1$1 */ = 0;
         Object var5 = DesktopListenTogether.INSTANCE.setCustomServerUrl_IoAF18A/* $VF was: setCustomServerUrl-IoAF18A */(normalized);
         if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var5)) {
            Unit it = (Unit)var5;
            int var7/* $VF was: $i$a$-onSuccess-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$10$1$1$1 */ = 0;
            DesktopListenTogetherDialog$lambda$15($serverDraft$delegate, normalized);
         }

         var5 = var5;
         Throwable var10000 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var5);
         if (var10000 != null) {
            Throwable var14 = var10000;
            Throwable it = var14;
            int var8/* $VF was: $i$a$-onFailure-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$10$1$1$2 */ = 0;
            DesktopListenTogetherDialog$lambda$24($localError$delegate, it.getMessage());
         }
      }

      var2 = var2;
      Throwable var16 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2);
      if (var16 != null) {
         Throwable var10 = var16;
         Throwable it = var10;
         int var13/* $VF was: $i$a$-onFailure-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$10$1$2 */ = 0;
         DesktopListenTogetherDialog$lambda$24($localError$delegate, it.getMessage());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$11$0(
      CoroutineScope $scope,
      final MutableState $busy$delegate,
      final MutableState $localError$delegate,
      final boolean $autoplayEnabled,
      final MutableState $nickname$delegate,
      final MutableState $maxMembers$delegate
   ) {
      DesktopListenTogetherDialog$lambda$21($busy$delegate, true);
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      BuildersKt.launch$default($scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = DesktopListenTogether.INSTANCE;
                  String var10001 = DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$8($nickname$delegate);
                  int var10002 = DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$11($maxMembers$delegate);
                  boolean var10003 = $autoplayEnabled;
                  Continuation var10004 = this;
                  this.label = 1;
                  var10000 = (DesktopListenTogether)var10000.createParty_BWLJW6A/* $VF was: createParty-BWLJW6A */(var10001, var10002, var10003, var10004);
                  if (var10000 == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DesktopListenTogether)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var2 = var10000;
            MutableState var3 = $localError$delegate;
            Throwable var9 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2);
            if (var9 != null) {
               Throwable var4 = var9;
               Throwable it = var4;
               int var6/* $VF was: $i$a$-onFailure-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$12$1$1$1 */ = 0;
               DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$24(var3, it.getMessage());
            }

            DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$21($busy$delegate, false);
            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>((boolean)$completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$26$0$12$0(
      CoroutineScope $scope,
      final MutableState $busy$delegate,
      final MutableState $localError$delegate,
      final MutableState $code$delegate,
      final MutableState $preview$delegate
   ) {
      DesktopListenTogetherDialog$lambda$21($busy$delegate, true);
      DesktopListenTogetherDialog$lambda$24($localError$delegate, null);
      BuildersKt.launch$default($scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = DesktopListenTogether.INSTANCE;
                  String var10001 = DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$5($code$delegate);
                  Continuation var10002 = this;
                  this.label = 1;
                  var10000 = (DesktopListenTogether)var10000.previewParty_gIAlu_s/* $VF was: previewParty-gIAlu-s */(var10001, var10002);
                  if (var10000 == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DesktopListenTogether)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var2 = var10000;
            MutableState var3 = $preview$delegate;
            if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var2)) {
               PartyPreview it = (PartyPreview)var2;
               int var5/* $VF was: $i$a$-onSuccess-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$13$1$1$1 */ = 0;
               DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$18(var3, it);
            }

            var2 = var2;
            var3 = $localError$delegate;
            Throwable var13 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2);
            if (var13 != null) {
               Throwable var10 = var13;
               Throwable it = var10;
               int var6/* $VF was: $i$a$-onFailure-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$13$1$1$2 */ = 0;
               DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$24(var3, it.getMessage());
            }

            DesktopListenTogetherUiKt.DesktopListenTogetherDialog$lambda$21($busy$delegate, false);
            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return Unit.INSTANCE;
   }

   private static final DesktopListenTogether.State DesktopListenTogetherDialog$lambda$0(State<DesktopListenTogether.State> $state$delegate) {
      State $this$getValue$iv = $state$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopListenTogether.State)$this$getValue$iv.getValue();
   }

   private static final List<PartyActivity> DesktopListenTogetherDialog$lambda$1(State<? extends List<PartyActivity>> $activity$delegate) {
      State $this$getValue$iv = $activity$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<PartyActivity>)$this$getValue$iv.getValue();
   }

   private static final String DesktopListenTogetherDialog$lambda$2(State<String> $server$delegate) {
      State $this$getValue$iv = $server$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final DesktopListenTogether.ServerStatus DesktopListenTogetherDialog$lambda$3(
      State<DesktopListenTogether.ServerStatus> $serverStatus$delegate
   ) {
      State $this$getValue$iv = $serverStatus$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopListenTogether.ServerStatus)$this$getValue$iv.getValue();
   }

   private static final String DesktopListenTogetherDialog$lambda$5(MutableState<String> $code$delegate) {
      State $this$getValue$iv = $code$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$6(MutableState<String> $code$delegate, String var1) {
      MutableState $this$setValue$iv = $code$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopListenTogetherDialog$lambda$8(MutableState<String> $nickname$delegate) {
      State $this$getValue$iv = $nickname$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$9(MutableState<String> $nickname$delegate, String var1) {
      MutableState $this$setValue$iv = $nickname$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final int DesktopListenTogetherDialog$lambda$11(MutableState<Integer> $maxMembers$delegate) {
      State $this$getValue$iv = $maxMembers$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$12(MutableState<Integer> $maxMembers$delegate, int var1) {
      MutableState $this$setValue$iv = $maxMembers$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopListenTogetherDialog$lambda$14(MutableState<String> $serverDraft$delegate) {
      State $this$getValue$iv = $serverDraft$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$15(MutableState<String> $serverDraft$delegate, String var1) {
      MutableState $this$setValue$iv = $serverDraft$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final PartyPreview DesktopListenTogetherDialog$lambda$17(MutableState<PartyPreview> $preview$delegate) {
      State $this$getValue$iv = $preview$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (PartyPreview)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$18(MutableState<PartyPreview> $preview$delegate, PartyPreview var1) {
      MutableState $this$setValue$iv = $preview$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopListenTogetherDialog$lambda$20(MutableState<Boolean> $busy$delegate) {
      State $this$getValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$21(MutableState<Boolean> $busy$delegate, boolean var1) {
      MutableState $this$setValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopListenTogetherDialog$lambda$23(MutableState<String> $localError$delegate) {
      State $this$getValue$iv = $localError$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenTogetherDialog$lambda$24(MutableState<String> $localError$delegate, String var1) {
      MutableState $this$setValue$iv = $localError$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 1074979746, startOffset = 4227, endOffset = 9656)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopListenTogetherDialog$lambda$26(
      CoroutineScope $scope,
      boolean $autoplayEnabled,
      Function0 $onDismiss,
      State $state$delegate,
      State $activity$delegate,
      MutableState $busy$delegate,
      MutableState $preview$delegate,
      MutableState $nickname$delegate,
      MutableState $localError$delegate,
      MutableState $maxMembers$delegate,
      MutableState $code$delegate,
      MutableState $serverDraft$delegate,
      State $serverStatus$delegate,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C89@4244L65,89@4237L5413:DesktopListenTogetherUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1074979746, $dirty, -1, "com.music.bitchord.desktop.DesktopListenTogetherDialog.<anonymous> (DesktopListenTogetherUi.kt:89)"
            );
         }

         int $this$dp$iv = 760;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 560;
         $i$f$getDp = 0;
         Modifier var124 = DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
            $this$DesktopDialogPanel, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), true, $composer, 3504 | 14 & $dirty, 0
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
         Modifier modifier$iv$iv = var124;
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
         int var37/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var40/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopListenTogetherDialog_u24lambda_u2426_u240 = ColumnScopeInstance.INSTANCE;
         int var44/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1231426248, "C91@4386L17,91@4411L17,90@4325L1136,112@5503L7:DesktopListenTogetherUi.kt#crriy5");
         Modifier this_$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivx = 28;
         int $i$f$getDpx = 0;
         float $this$cache$iv = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), $composerx, 6
         );
         $i$f$getDpx = 18;
         int $i$f$getDpxx = 0;
         float var143 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx), $composerx, 6
         );
         $i$f$getDpxx = 22;
         int $i$f$getDpxxx = 0;
         float var159 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $i$f$getDpxxx = 16;
         int $i$f$getDpxxxx = 0;
         float var189 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxx);
         this_$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(this_$iv, $this$cache$iv, var159, var143, var189);
         androidx.compose.ui.Alignment.Vertical var144 = Alignment.Companion.getCenterVertically();
         Composer var160 = $composerx;
         short var190 = 384;
         $i$f$getDpxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var160, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var144, var160, 14 & var190 >> 3 | 112 & var190 >> 3);
         Modifier value$iv = this_$iv;
         Object value$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var160;
         int $changed$iv$ivx = 112 & var190 << 3;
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
         int var65/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)value$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var68/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & var190 >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$DesktopListenTogetherDialog_u24lambda_u2426_u240_u240 = RowScopeInstance.INSTANCE;
         int var72/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 977731500, "C94@4556L646,108@5328L7:DesktopListenTogetherUi.kt#crriy5");
         Modifier this_$ivx = RowScope.weight$default($this$DesktopListenTogetherDialog_u24lambda_u2426_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $i$f$getCurrent = $composerxx;
         int $changed$ivxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$getCurrent, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $i$f$getCurrent, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier modifier$iv$ivx = this_$ivx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $i$f$getCurrent;
         int $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
         int var93/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivxx;
         int var96/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
         Composer $composerxxx = $composer$ivxxx;
         ColumnScope $this$DesktopListenTogetherDialog_u24lambda_u2426_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var100/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 362585743, "C97@4736L10,95@4606L231,104@5140L10,100@4858L326:DesktopListenTogetherUi.kt#crriy5");
         String var101 = DesktopStrings.INSTANCE.get("listen_together", "Listen together");
         TextStyle var102 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getHeadlineSmall();
         FontWeight var103 = FontWeight.Companion.getBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var101, null, 0L, null, 0L, null, var103, null, 0L, null, null, 0L, 0, false, 0, 0, null, var102, $composerxxx, 1572864, 0, 131006
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopListenTogetherDialog$lambda$0($state$delegate).getInParty()
               ? "Everyone hears the same song at the same moment"
               : "Start a room or join friends with a six-character code",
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
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodyMedium(),
            $composerxxx,
            384,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($i$f$getCurrent);
         CompositionLocal var244 = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer var247 = $composerxx;
         int $changed$ivxxxxx = 6;
         int $i$f$getCurrentx = 0;
         ComposerKt.sourceInformationMarkerStart(var247, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var246 = var247.consume(var244);
         ComposerKt.sourceInformationMarkerEnd(var247);
         if (!(Boolean)var246) {
            $composerxx.startReplaceGroup(978482040);
            ComposerKt.sourceInformation($composerxx, "109@5359L70");
            IconButtonKt.IconButton(
               $onDismiss,
               null,
               false,
               null,
               null,
               null,
               ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1931867083$desktopApp/* $VF was: getLambda$-1931867083$desktopApp */(),
               $composerxx,
               1572864,
               62
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(978587750);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var160);
         CompositionLocal var128 = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer var175 = $composerx;
         $this$dp$ivx = 6;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(var175, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object it$iv = var175.consume(var128);
         ComposerKt.sourceInformationMarkerEnd(var175);
         if (!(Boolean)it$iv) {
            $composerx.startReplaceGroup(-237338526);
            ComposerKt.sourceInformation($composerx, "112@5512L42");
            DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(null, 0.0F, DesktopSurfacesKt.getDesktopCardEdge(), $composerx, 384, 3);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1232480650);
            $composerx.endReplaceGroup();
         }

         if (DesktopListenTogetherDialog$lambda$0($state$delegate).getInParty()) {
            $composerx.startReplaceGroup(-237335099);
            ComposerKt.sourceInformation($composerx, "119@5758L228,115@5608L397");
            DesktopListenTogether.State var354 = DesktopListenTogetherDialog$lambda$0($state$delegate);
            List var357 = DesktopListenTogetherDialog$lambda$1($activity$delegate);
            boolean var360 = DesktopListenTogetherDialog$lambda$20($busy$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237330468, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var187 = $composerx;
            boolean invalid$iv = $composerx.changedInstance($scope);
            $i$f$getDpx = 0;
            it$iv = var187.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var362;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var362 = it$iv;
            } else {
               boolean var259 = var360;
               List var270 = var357;
               DesktopListenTogether.State var281 = var354;
               $i$f$getDpxxxx = 0;
               Function0 var291 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$1$0;
               var354 = var281;
               var357 = var270;
               var360 = var259;
               Object value$ivxx = var291;
               var187.updateRememberedValue(value$ivxx);
               var362 = value$ivxx;
            }

            Function0 var142 = (Function0)var362;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            PartyRoom(var354, var357, var360, var142, $composerx, 0);
            $composerx.endReplaceGroup();
         } else if (DesktopListenTogetherDialog$lambda$17($preview$delegate) != null) {
            $composerx.startReplaceGroup(-237320793);
            ComposerKt.sourceInformation($composerx, "130@6180L138,136@6437L37,137@6505L364,127@6041L847");
            PartyPreview var353 = DesktopListenTogetherDialog$lambda$17($preview$delegate);
            Intrinsics.checkNotNull(var353);
            String var356 = DesktopListenTogetherDialog$lambda$8($nickname$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237317054, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var184 = $composerx;
            boolean invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var184.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var358;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var267 = var356;
               PartyPreview var278 = var353;
               $i$f$getDpxxxx = 0;
               Function1 var256 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$2$0;
               var353 = var278;
               var356 = var267;
               Object value$ivxx = var256;
               var184.updateRememberedValue(value$ivxx);
               var358 = (Function1)value$ivxx;
            } else {
               var358 = (Function1)it$iv;
            }

            Function1 var138 = var358;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var358 = var138;
            boolean var361 = DesktopListenTogetherDialog$lambda$20($busy$delegate);
            String var139 = DesktopListenTogetherDialog$lambda$23($localError$delegate);
            String var363 = var139;
            if (var139 == null) {
               var363 = DesktopListenTogetherDialog$lambda$0($state$delegate).getError();
            }

            ComposerKt.sourceInformationMarkerStart($composerx, -237308931, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var185 = $composerx;
            invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var185.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var365;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var299 = var363;
               boolean var289 = var361;
               Function1 var257 = var138;
               String var268 = var356;
               PartyPreview var279 = var353;
               $i$f$getDpxxxx = 0;
               Function0 var308 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$3$0;
               var353 = var279;
               var356 = var268;
               var358 = var257;
               var361 = var289;
               var363 = var299;
               Object value$ivxx = var308;
               var185.updateRememberedValue(value$ivxx);
               var365 = (Function0)value$ivxx;
            } else {
               var365 = (Function0)it$iv;
            }

            Function0 var140 = var365;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var365 = var140;
            ComposerKt.sourceInformationMarkerStart($composerx, -237306428, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var186 = $composerx;
            invalid$iv = $composerx.changedInstance($scope);
            $i$f$getDpx = 0;
            it$iv = var186.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var367;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var367 = it$iv;
            } else {
               Function0 var309 = var140;
               String var300 = var363;
               boolean var290 = var361;
               Function1 var258 = var358;
               String var269 = var356;
               PartyPreview var280 = var353;
               $i$f$getDpxxxx = 0;
               Function0 var316 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$4$0;
               var353 = var280;
               var356 = var269;
               var358 = var258;
               var361 = var290;
               var363 = var300;
               var365 = var309;
               Object value$ivxx = var316;
               var186.updateRememberedValue(value$ivxx);
               var367 = value$ivxx;
            }

            Function0 var141 = (Function0)var367;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            JoinConfirmation(var353, var356, var358, var361, var363, var365, var141, $composerx, 196992);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-237291023);
            ComposerKt.sourceInformation(
               $composerx, "153@7303L138,158@7529L35,160@7634L232,167@7996L20,168@8053L531,178@8624L42,181@8787L379,190@9200L407,147@6913L2713"
            );
            boolean var10000 = DesktopListenTogether.INSTANCE.canJoin();
            boolean var355 = DesktopListenTogether.INSTANCE.getHasServer();
            boolean var10002 = DesktopListenTogether.INSTANCE.canJoin() && DesktopListenTogether.INSTANCE.getHasServer();
            String var10003 = DesktopListenTogether.INSTANCE.myAvatarUrl();
            String var10004 = DesktopListenTogetherDialog$lambda$8($nickname$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237281118, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var176 = $composerx;
            boolean invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var176.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10005;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var108 = var10004;
               String var107 = var10003;
               boolean var104 = var10002;
               boolean var105 = var355;
               boolean var106 = var10000;
               $i$f$getDpxxxx = 0;
               Function1 var109 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$5$0;
               var10000 = var106;
               var355 = var105;
               var10002 = var104;
               var10003 = var107;
               var10004 = var108;
               Object value$ivxx = var109;
               var176.updateRememberedValue(value$ivxx);
               var10005 = (Function1)value$ivxx;
            } else {
               var10005 = (Function1)it$iv;
            }

            Function1 var129 = var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10005 = var129;
            int var10006 = DesktopListenTogetherDialog$lambda$11($maxMembers$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237273989, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var177 = $composerx;
            invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var177.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10007;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var110 = var10006;
               Function1 var301 = var129;
               String var292 = var10004;
               String var282 = var10003;
               boolean var249 = var10002;
               boolean var260 = var355;
               boolean var271 = var10000;
               $i$f$getDpxxxx = 0;
               Function1 var111 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$6$0;
               var10000 = var271;
               var355 = var260;
               var10002 = var249;
               var10003 = var282;
               var10004 = var292;
               var10005 = var301;
               var10006 = var110;
               Object value$ivxx = var111;
               var177.updateRememberedValue(value$ivxx);
               var10007 = (Function1)value$ivxx;
            } else {
               var10007 = (Function1)it$iv;
            }

            Function1 var130 = var10007;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10007 = var130;
            String var10008 = DesktopListenTogetherDialog$lambda$5($code$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237270432, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var178 = $composerx;
            invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var178.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10009;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var112 = var10008;
               Function1 var317 = var130;
               int var310 = var10006;
               Function1 var302 = var10005;
               String var293 = var10004;
               String var283 = var10003;
               boolean var250 = var10002;
               boolean var261 = var355;
               boolean var272 = var10000;
               $i$f$getDpxxxx = 0;
               Function1 var113 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$7$0;
               var10000 = var272;
               var355 = var261;
               var10002 = var250;
               var10003 = var283;
               var10004 = var293;
               var10005 = var302;
               var10006 = var310;
               var10007 = var317;
               var10008 = var112;
               Object value$ivxx = var113;
               var178.updateRememberedValue(value$ivxx);
               var10009 = (Function1)value$ivxx;
            } else {
               var10009 = (Function1)it$iv;
            }

            Function1 var131 = var10009;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10009 = var131;
            String var10010 = DesktopListenTogetherDialog$lambda$14($serverDraft$delegate);
            DesktopListenTogether.ServerStatus var10011 = DesktopListenTogetherDialog$lambda$3($serverStatus$delegate);
            ComposerKt.sourceInformationMarkerStart($composerx, -237259060, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var179 = $composerx;
            invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var179.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10012;
            if (it$iv == Composer.Companion.getEmpty()) {
               DesktopListenTogether.ServerStatus var114 = var10011;
               String var115 = var10010;
               Function1 var328 = var131;
               String var323 = var10008;
               Function1 var318 = var10007;
               int var311 = var10006;
               Function1 var303 = var10005;
               String var294 = var10004;
               String var284 = var10003;
               boolean var251 = var10002;
               boolean var262 = var355;
               boolean var273 = var10000;
               $i$f$getDpxxxx = 0;
               Function1 var116 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$8$0;
               var10000 = var273;
               var355 = var262;
               var10002 = var251;
               var10003 = var284;
               var10004 = var294;
               var10005 = var303;
               var10006 = var311;
               var10007 = var318;
               var10008 = var323;
               var10009 = var328;
               var10010 = var115;
               var10011 = var114;
               Object value$ivxx = var116;
               var179.updateRememberedValue(value$ivxx);
               var10012 = (Function1)value$ivxx;
            } else {
               var10012 = (Function1)it$iv;
            }

            Function1 var132 = var10012;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10012 = var132;
            ComposerKt.sourceInformationMarkerStart($composerx, -237256725, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var180 = $composerx;
            invalid$iv = false;
            $i$f$getDpx = 0;
            it$iv = var180.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10013;
            if (it$iv == Composer.Companion.getEmpty()) {
               Function1 var341 = var132;
               DesktopListenTogether.ServerStatus var333 = var10011;
               String var337 = var10010;
               Function1 var329 = var10009;
               String var324 = var10008;
               Function1 var319 = var10007;
               int var312 = var10006;
               Function1 var304 = var10005;
               String var295 = var10004;
               String var285 = var10003;
               boolean var252 = var10002;
               boolean var263 = var355;
               boolean var274 = var10000;
               $i$f$getDpxxxx = 0;
               Function0 var117 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$9$0;
               var10000 = var274;
               var355 = var263;
               var10002 = var252;
               var10003 = var285;
               var10004 = var295;
               var10005 = var304;
               var10006 = var312;
               var10007 = var319;
               var10008 = var324;
               var10009 = var329;
               var10010 = var337;
               var10011 = var333;
               var10012 = var341;
               Object value$ivxx = var117;
               var180.updateRememberedValue(value$ivxx);
               var10013 = (Function0)value$ivxx;
            } else {
               var10013 = (Function0)it$iv;
            }

            Function0 var133 = var10013;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10013 = var133;
            DesktopListenTogether var134 = DesktopListenTogether.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composerx, -237238942, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var151 = $composerx;
            boolean invalid$ivx = $composerx.changedInstance(var134);
            int $i$f$cache = 0;
            $i$f$getDpxxx = (int)var151.rememberedValue();
            $i$f$getDpxxxx = 0;
            Object var10014;
            if (!invalid$ivx && $i$f$getDpxxx != Composer.Companion.getEmpty()) {
               var10014 = $i$f$getDpxxx;
            } else {
               Function0 var345 = var133;
               Function1 var342 = var10012;
               DesktopListenTogether.ServerStatus var334 = var10011;
               String var338 = var10010;
               Function1 var330 = var10009;
               String var325 = var10008;
               Function1 var320 = var10007;
               int var313 = var10006;
               Function1 var305 = var10005;
               String var296 = var10004;
               String var286 = var10003;
               boolean var253 = var10002;
               boolean var264 = var355;
               boolean var275 = var10000;
               int var236/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$DesktopListenTogetherDialog$2$1$11 */ = 0;
               KFunction var118 = new Function0<Unit>(var134) {
                  public final void invoke() {
                     ((DesktopListenTogether)this.receiver).refreshServerHealth();
                  }
               };
               var10000 = var275;
               var355 = var264;
               var10002 = var253;
               var10003 = var286;
               var10004 = var296;
               var10005 = var305;
               var10006 = var313;
               var10007 = var320;
               var10008 = var325;
               var10009 = var330;
               var10010 = var338;
               var10011 = var334;
               var10012 = var342;
               var10013 = var345;
               value$ivx = var118;
               var151.updateRememberedValue(value$ivx);
               var10014 = value$ivx;
            }

            KFunction var181 = (KFunction)var10014;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Function0 var372 = (Function0)var181;
            boolean var10015 = DesktopListenTogetherDialog$lambda$20($busy$delegate);
            String var135 = DesktopListenTogetherDialog$lambda$23($localError$delegate);
            String var10016 = var135;
            if (var135 == null) {
               var10016 = DesktopListenTogetherDialog$lambda$0($state$delegate).getError();
            }

            ComposerKt.sourceInformationMarkerStart($composerx, -237233389, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var182 = $composerx;
            invalid$iv = $composerx.changedInstance($scope) | $composerx.changed($autoplayEnabled);
            invalid$ivx = (boolean)0;
            $i$f$cache = (int)var182.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10017;
            if (!invalid$iv && $i$f$cache != Composer.Companion.getEmpty()) {
               var10017 = $i$f$cache;
            } else {
               String var119 = var10016;
               boolean var120 = var10015;
               Function0 var348 = var372;
               Function0 var346 = var10013;
               Function1 var343 = var10012;
               DesktopListenTogether.ServerStatus var335 = var10011;
               String var339 = var10010;
               Function1 var331 = var10009;
               String var326 = var10008;
               Function1 var321 = var10007;
               int var314 = var10006;
               Function1 var306 = var10005;
               String var297 = var10004;
               String var287 = var10003;
               boolean var254 = var10002;
               boolean var265 = var355;
               boolean var276 = var10000;
               $i$f$getDpxxxx = 0;
               Function0 var121 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$11$0;
               var10000 = var276;
               var355 = var265;
               var10002 = var254;
               var10003 = var287;
               var10004 = var297;
               var10005 = var306;
               var10006 = var314;
               var10007 = var321;
               var10008 = var326;
               var10009 = var331;
               var10010 = var339;
               var10011 = var335;
               var10012 = var343;
               var10013 = var346;
               var372 = var348;
               var10015 = var120;
               var10016 = var119;
               Object value$ivxx = var121;
               var182.updateRememberedValue(value$ivxx);
               var10017 = (Function0)value$ivxx;
            }

            Function0 var136 = var10017;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10017 = var136;
            ComposerKt.sourceInformationMarkerStart($composerx, -237220145, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
            Composer var183 = $composerx;
            invalid$iv = $composerx.changedInstance($scope);
            invalid$ivx = (boolean)0;
            $i$f$cache = (int)var183.rememberedValue();
            $i$f$getDpxxx = 0;
            Object var10018;
            if (!invalid$iv && $i$f$cache != Composer.Companion.getEmpty()) {
               var10018 = $i$f$cache;
            } else {
               Function0 var352 = var136;
               String var350 = var10016;
               boolean var351 = var10015;
               Function0 var349 = var372;
               Function0 var347 = var10013;
               Function1 var344 = var10012;
               DesktopListenTogether.ServerStatus var336 = var10011;
               String var340 = var10010;
               Function1 var332 = var10009;
               String var327 = var10008;
               Function1 var322 = var10007;
               int var315 = var10006;
               Function1 var307 = var10005;
               String var298 = var10004;
               String var288 = var10003;
               boolean var255 = var10002;
               boolean var266 = var355;
               boolean var277 = var10000;
               $i$f$getDpxxxx = 0;
               Function0 var122 = DesktopListenTogetherUiKt::DesktopListenTogetherDialog$lambda$26$0$12$0;
               var10000 = var277;
               var355 = var266;
               var10002 = var255;
               var10003 = var288;
               var10004 = var298;
               var10005 = var307;
               var10006 = var315;
               var10007 = var322;
               var10008 = var327;
               var10009 = var332;
               var10010 = var340;
               var10011 = var336;
               var10012 = var344;
               var10013 = var347;
               var372 = var349;
               var10015 = var351;
               var10016 = var350;
               var10017 = var352;
               Object value$ivxx = var122;
               var183.updateRememberedValue(value$ivxx);
               var10018 = value$ivxx;
            }

            Function0 var137 = (Function0)var10018;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            PartyLanding(
               var10000,
               var355,
               var10002,
               var10003,
               var10004,
               var10005,
               var10006,
               var10007,
               var10008,
               var10009,
               var10010,
               var10011,
               var10012,
               var10013,
               var372,
               var10015,
               var10016,
               var10017,
               var137,
               $composerx,
               818085888,
               3456
            );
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

      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenTogetherDialog$lambda$27(
      boolean $autoplayEnabled, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DesktopListenTogetherDialog($autoplayEnabled, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PartyLanding$lambda$0$0$0$0$0$1$1$0(Function1 $onMaxMembersChange, int $maxMembers) {
      $onMaxMembersChange.invoke($maxMembers - 1);
      return Unit.INSTANCE;
   }

   private static final Unit PartyLanding$lambda$0$0$0$0$0$1$2$0(Function1 $onMaxMembersChange, int $maxMembers) {
      $onMaxMembersChange.invoke($maxMembers + 1);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -348737770, startOffset = 10729, endOffset = 12155)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$0$0$0(
      boolean $busy,
      boolean $enabled,
      Function0 $onCreate,
      String $avatarUrl,
      String $nickname,
      Function1 $onNicknameChange,
      int $maxMembers,
      Function1 $onMaxMembersChange,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C240@10751L522,251@11294L30,252@11345L667,261@12033L30,262@12084L53:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -348737770,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:240)"
            );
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
         RowScope $this$PartyLanding_u24lambda_u240_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -444900317, "C241@10829L26,242@10880L29,243@10934L317:DesktopListenTogetherUi.kt#crriy5");
         PartyAvatar($avatarUrl, 44, null, $composerx, 48, 4);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         Modifier var101 = RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         OutlinedTextFieldKt.OutlinedTextField(
            $nickname,
            $onNicknameChange,
            var101,
            false,
            false,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1630560492$desktopApp/* $VF was: getLambda$-1630560492$desktopApp */(),
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            null,
            null,
            true,
            0,
            0,
            null,
            null,
            null,
            $composerx,
            1572864,
            12582912,
            0,
            8257464
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 16;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composer, 6
         );
         verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         $composer$iv = $composer;
         $changed$iv = 384;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         modifier$iv = Modifier.Companion;
         horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         modifier$iv$iv = modifier$iv;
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
         var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$ivx;
         $this$PartyLanding_u24lambda_u240_u240_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         var37/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1777292571, "C253@11423L252,257@11740L38,257@11700L78,258@11803L83,259@11952L38,259@11911L79:DesktopListenTogetherUi.kt#crriy5"
         );
         Modifier var102 = RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var106 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var106, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var106, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier value$iv = var102;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var106;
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
         int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$PartyLanding_u24lambda_u240_u240_u240_u240_u240_u241_u240 = ColumnScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1$1$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -8774636, "C254@11481L50,255@11628L10,255@11560L89:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Party size",
            null,
            0L,
            null,
            0L,
            null,
            FontWeight.Companion.getMedium(),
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
            1572870,
            0,
            262078
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "2–10 people",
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
            390,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var106);
         String var126 = "−";
         boolean var10001 = $enabled && $maxMembers > 2;
         ComposerKt.sourceInformationMarkerStart($composerx, 1858456951, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var113 = $composerx;
         boolean invalid$iv = $composerx.changed($onMaxMembersChange) | $composerx.changed($maxMembers);
         $i$f$getDp = 0;
         $changed$ivxx = (int)var113.rememberedValue();
         $i$f$Column = 0;
         Object var10002;
         if (!invalid$iv && $changed$ivxx != Composer.Companion.getEmpty()) {
            var10002 = $changed$ivxx;
         } else {
            boolean var66 = var10001;
            String var67 = "−";
            int var118/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1$1$2$2 */ = 0;
            Function0 var68 = DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$0$0$0$1$1$0;
            var126 = var67;
            var10001 = var66;
            Object value$ivx = var68;
            var113.updateRememberedValue(value$ivx);
            var10002 = value$ivx;
         }

         Function0 var103 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Stepper(var126, var10001, var103, $composerx, 6);
         String var127 = String.valueOf($maxMembers);
         Modifier var130 = Modifier.Companion;
         $this$dp$iv = 34;
         int $i$f$getDpxx = 0;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var127,
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var130, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */()),
            0L,
            0,
            false,
            0,
            0,
            null,
            null,
            $composerx,
            48,
            0,
            261116
         );
         String var128 = "+";
         var10001 = $enabled && $maxMembers < 10;
         ComposerKt.sourceInformationMarkerStart($composerx, 1858463735, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var115 = $composerx;
         boolean invalid$ivx = $composerx.changed($onMaxMembersChange) | $composerx.changed($maxMembers);
         $i$f$getDp = 0;
         $changed$ivxx = (int)var115.rememberedValue();
         $i$f$Column = 0;
         if (!invalid$ivx && $changed$ivxx != Composer.Companion.getEmpty()) {
            var10002 = $changed$ivxx;
         } else {
            boolean var122 = var10001;
            String var123 = "+";
            int var119/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1$1$2$3 */ = 0;
            Function0 var124 = DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$0$0$0$1$2$0;
            var128 = var123;
            var10001 = var122;
            Object value$ivx = var124;
            var115.updateRememberedValue(value$ivx);
            var10002 = value$ivx;
         }

         Function0 var105 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Stepper(var128, var10001, var105, $composerx, 6);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 16;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composer, 6
         );
         PrimaryButton("Start party", $busy, $enabled, $onCreate, null, $composer, 6, 16);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -169150913, startOffset = 12401, endOffset = 13227)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$0$0$1(
      String $code, Function1 $onCodeChange, boolean $busy, boolean $enabled, Function0 $onPreview, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C276@12741L10,270@12423L452,279@12896L30,280@12947L262:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -169150913,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:270)"
            );
         }

         TextStyle $this$dp$iv = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(),
            0L,
            0L,
            null,
            null,
            null,
            null,
            null,
            TextUnitKt.getSp(5),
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
            16777087,
            null
         );
         Modifier $i$f$getDp = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         OutlinedTextFieldKt.OutlinedTextField(
            $code,
            $onCodeChange,
            $i$f$getDp,
            false,
            false,
            $this$dp$iv,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$1376813785$desktopApp(),
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1355056456$desktopApp/* $VF was: getLambda$-1355056456$desktopApp */(),
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            null,
            null,
            true,
            0,
            0,
            null,
            null,
            null,
            $composer,
            14156160,
            12582912,
            0,
            8257304
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composer, 6
         );
         PrimaryButton("Look up party", $busy, $enabled && $code.length() == 6, $onPreview, null, $composer, 6, 16);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1324154109, startOffset = 13643, endOffset = 13663)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$1$0(String $it, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C292@13645L16:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1324154109,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:292)"
            );
         }

         Notice($it, true, $composer, 48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PartyLanding$lambda$0$0$2$0$1$0() {
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1017355563, startOffset = 15575, endOffset = 15633)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$2$0$2$0(String $server, RowScope $this$Button, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
      ComposerKt.sourceInformation($composer, "C326@15577L54:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1017355563,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:326)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            StringsKt.isBlank($server) ? "Use built-in" : "Save",
            null,
            0L,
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
            $composer,
            0,
            0,
            262142
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1675988509, startOffset = 10424, endOffset = 13251)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$0(
      boolean $busy,
      boolean $enabled,
      Function0 $onCreate,
      String $avatarUrl,
      String $nickname,
      Function1 $onNicknameChange,
      int $maxMembers,
      Function1 $onMaxMembersChange,
      String $code,
      Function1 $onCodeChange,
      Function0 $onPreview,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C234@10438L2803:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1675988509, $changed, -1, "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:234)"
            );
         }

         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var42 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var42, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$PartyLanding_u24lambda_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyLanding$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -12784118, "C239@10729L1426,235@10513L1642,269@12401L826,265@12173L1054:DesktopListenTogetherUi.kt#crriy5"
         );
         PartyChoiceCard(
            "Start a party",
            "Choose how friends see you and how many can join.",
            RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            ComposableLambdaKt.rememberComposableLambda(-348737770, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$0$0$0, $composerx, 54),
            $composerx,
            3126,
            0
         );
         PartyChoiceCard(
            "Join a party",
            "Enter the code first. You’ll see who is inside before joining.",
            RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            ComposableLambdaKt.rememberComposableLambda(-169150913, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$0$0$1, $composerx, 54),
            $composerx,
            3126,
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1036254900, startOffset = 13679, endOffset = 15675)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyLanding$lambda$0$0$2(
      String $server,
      Function1 $onServerChange,
      DesktopListenTogether.ServerStatus $serverStatus,
      Function0 $onRefreshServer,
      Function0 $onSaveServer,
      LazyItemScope $this$item,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C294@13693L1972:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1036254900, $changed, -1, "com.music.bitchord.desktop.PartyLanding.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:294)"
            );
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var98 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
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
         Modifier modifier$iv$iv = var98;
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
         ColumnScope $this$PartyLanding_u24lambda_u240_u240_u242_u240 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$PartyLanding$1$1$4$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -176706907, "C295@13787L540,303@14344L30,307@14530L2,304@14391L219,310@14627L30,311@14674L977:DesktopListenTogetherUi.kt#crriy5"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$PartyLanding_u24lambda_u240_u240_u242_u240_u240 = RowScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyLanding$1$1$4$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -913794031, "C296@13861L91,297@13973L29,298@14023L286:DesktopListenTogetherUi.kt#crriy5");
         ImageVector modifier$ivx = BitChordIcons.INSTANCE.getCogIcon();
         long var65 = DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         Modifier $composer$ivxxxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$ivx, null, $composer$ivxxxx, var65, $composerxx, 3504, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerxx, 6
         );
         Modifier var142 = RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u242_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var149 = $composerxx;
         $this$dp$ivx = 0;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var149, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var149, 14 & $this$dp$ivx >> 3 | 112 & $this$dp$ivx >> 3
         );
         Modifier modifier$iv$ivxx = var142;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var149;
         int $changed$iv$ivxx = 112 & $this$dp$ivx << 3;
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
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var89/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $this$dp$ivx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         ColumnScope $this$PartyLanding_u24lambda_u240_u240_u242_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var93/* $VF was: $i$a$-Column-DesktopListenTogetherUiKt$PartyLanding$1$1$4$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1724384971, "C299@14077L52,300@14266L10,300@14154L133:DesktopListenTogetherUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Party server",
            null,
            0L,
            null,
            0L,
            null,
            FontWeight.Companion.getMedium(),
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
            1572870,
            0,
            262078
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "Leave blank to use the server included with this build.",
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
            MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall(),
            $composerxxx,
            390,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var149);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 12;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         String var155 = $server;
         Function1 var10001 = $onServerChange;
         ComposerKt.sourceInformationMarkerStart($composerx, 964153016, "CC(remember):DesktopListenTogetherUi.kt#9igjgp");
         Composer var114 = $composerx;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         $changed$ivxx = (int)var114.rememberedValue();
         $i$f$Row = 0;
         Object var10002;
         if ($changed$ivxx == Composer.Companion.getEmpty()) {
            Function1 var94 = $onServerChange;
            String var95 = $server;
            int var117/* $VF was: $i$a$-cache-DesktopListenTogetherUiKt$PartyLanding$1$1$4$1$2 */ = 0;
            Function0 var96 = DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$2$0$1$0;
            var155 = var95;
            var10001 = var94;
            Object value$iv = var96;
            var114.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = $changed$ivxx;
         }

         Function0 var110 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopSearchField(var155, var10001, var110, null, null, null, "Custom server address", $composerx, 1573248, 56);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 10;
         int $i$f$getDpxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
         );
         verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         $composer$ivxx = $composerx;
         $changed$ivxx = 384;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         modifier$iv = Modifier.Companion;
         horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         modifier$iv$ivx = modifier$iv;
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
         var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var59/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         $this$PartyLanding_u24lambda_u240_u240_u242_u240_u240 = RowScopeInstance.INSTANCE;
         var63/* $VF was: $i$a$-Row-DesktopListenTogetherUiKt$PartyLanding$1$1$4$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -241968269, "C319@15201L10,312@14748L552,322@15321L54,325@15500L51,326@15575L58,323@15396L237:DesktopListenTogetherUi.kt#crriy5"
         );
         String var143 = serverStatusLine($serverStatus);

         var65 = switch ($serverStatus.getHealth()) {
            case ONLINE -> DesktopAppKt.getDesktopSecondary();
            case CHECKING -> DesktopAppKt.getDesktopSecondary();
            case OFFLINE -> DesktopAppKt.getDesktopDestructive();
            default -> throw new NoWhenBranchMatchedException();
         };
         TextStyle var146 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         Modifier var148 = RowScope.weight$default($this$PartyLanding_u24lambda_u240_u240_u242_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var143, var148, var65, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var146, $composerxx, 0, 0, 131064
         );
         ButtonKt.TextButton(
            $onRefreshServer,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1275878082$desktopApp/* $VF was: getLambda$-1275878082$desktopApp */(),
            $composerxx,
            805306368,
            510
         );
         ButtonKt.Button(
            $onSaveServer,
            null,
            false,
            null,
            ButtonDefaults.INSTANCE
               .buttonColors_ro_MJ88/* $VF was: buttonColors-ro_MJ88 */(
                  DesktopSurfacesKt.getDesktopCardInsetFill(), 0L, 0L, 0L, $composerxx, 6 | ButtonDefaults.$stable << 12, 14
               ),
            null,
            null,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(1017355563, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$2$0$2$0, $composerxx, 54),
            $composerxx,
            805306368,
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
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PartyLanding$lambda$0$0(
      boolean $signedIn,
      boolean $hasServer,
      String $error,
      boolean $busy,
      boolean $enabled,
      Function0 $onCreate,
      String $avatarUrl,
      String $nickname,
      Function1 $onNicknameChange,
      int $maxMembers,
      Function1 $onMaxMembersChange,
      String $code,
      Function1 $onCodeChange,
      Function0 $onPreview,
      String $server,
      Function1 $onServerChange,
      DesktopListenTogether.ServerStatus $serverStatus,
      Function0 $onRefreshServer,
      Function0 $onSaveServer,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1675988509, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$0),
         3,
         null
      );
      if (!$signedIn) {
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$1275645096$desktopApp(), 3, null
         );
      }

      if ($signedIn && !$hasServer) {
         LazyListScope.item$default(
            $this$LazyColumn, null, null, ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$805224145$desktopApp(), 3, null
         );
      }

      if ($error != null) {
         String var20 = $error;
         String p0 = var20;
         int var22/* $VF was: $i$a$-takeIf-DesktopListenTogetherUiKt$PartyLanding$1$1$2 */ = 0;
         String var10000 = !StringsKt.isBlank(p0) ? var20 : null;
         if (var10000 != null) {
            p0 = var10000;
            var22/* $VF was: $i$a$-takeIf-DesktopListenTogetherUiKt$PartyLanding$1$1$2 */ = 0;
            LazyListScope.item$default(
               $this$LazyColumn,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-1324154109, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$1$0),
               3,
               null
            );
         }
      }

      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1036254900, true, DesktopListenTogetherUiKt::PartyLanding$lambda$0$0$2),
         3,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit PartyLanding$lambda$1(
      boolean $signedIn,
      boolean $hasServer,
      boolean $enabled,
      String $avatarUrl,
      String $nickname,
      Function1 $onNicknameChange,
      int $maxMembers,
      Function1 $onMaxMembersChange,
      String $code,
      Function1 $onCodeChange,
      String $server,
      DesktopListenTogether.ServerStatus $serverStatus,
      Function1 $onServerChange,
      Function0 $onSaveServer,
      Function0 $onRefreshServer,
      boolean $busy,
      String $error,
      Function0 $onCreate,
      Function0 $onPreview,
      int $$changed,
      int $$changed1,
      Composer $composer,
      int $force
   ) {
      PartyLanding(
         $signedIn,
         $hasServer,
         $enabled,
         $avatarUrl,
         $nickname,
         $onNicknameChange,
         $maxMembers,
         $onMaxMembersChange,
         $code,
         $onCodeChange,
         $server,
         $serverStatus,
         $onServerChange,
         $onSaveServer,
         $onRefreshServer,
         $busy,
         $error,
         $onCreate,
         $onPreview,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit PartyChoiceCard$lambda$1(
      String $title, String $subtitle, Modifier $modifier, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PartyChoiceCard($title, $subtitle, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit JoinConfirmation$lambda$1(
      PartyPreview $preview,
      String $nickname,
      Function1 $onNicknameChange,
      boolean $busy,
      String $error,
      Function0 $onBack,
      Function0 $onJoin,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      JoinConfirmation(
         $preview, $nickname, $onNicknameChange, $busy, $error, $onBack, $onJoin, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1100752667, startOffset = 18406, endOffset = 18425)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$0$0$0(DesktopListenTogether.State $state, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C392@18408L15:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1100752667,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:392)"
            );
         }

         RoomHero($state, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1162839556, startOffset = 18443, endOffset = 18468)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$0$0$1(DesktopListenTogether.State $state, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C393@18445L21:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1162839556,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:393)"
            );
         }

         NowPlayingCard($state, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1013076765, startOffset = 18486, endOffset = 18506)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$0$0$2(DesktopListenTogether.State $state, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C394@18488L16:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1013076765,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:394)"
            );
         }

         QueueCard($state, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PartyRoom$lambda$0$0$0(DesktopListenTogether.State $state, LazyListScope $this$LazyColumn) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(1100752667, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$0$0$0),
         3,
         null
      );
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(1162839556, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$0$0$1),
         3,
         null
      );
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1013076765, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$0$0$2),
         3,
         null
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1274331492, startOffset = 18847, endOffset = 18867)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$1$0$3$0(String $it, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C400@18849L16:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1274331492,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:400)"
            );
         }

         Notice($it, true, $composer, 48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 941623364, startOffset = 18645, endOffset = 18667)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$1$0$0(DesktopListenTogether.State $state, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C397@18647L18:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               941623364, $changed, -1, "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:397)"
            );
         }

         MembersCard($state, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 762214217, startOffset = 18716, endOffset = 18739)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$1$0$1(DesktopListenTogether.State $state, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C398@18718L19:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               762214217, $changed, -1, "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:398)"
            );
         }

         HostControls($state, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -135916878, startOffset = 18784, endOffset = 18810)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$1$0$2(List $activity, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C399@18786L22:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -135916878,
               $changed,
               -1,
               "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:399)"
            );
         }

         ActivityCard($activity, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 477581549, startOffset = 18887, endOffset = 19089)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PartyRoom$lambda$0$1$0$4(boolean $busy, Function0 $onLeave, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C402@18905L170:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               477581549, $changed, -1, "com.music.bitchord.desktop.PartyRoom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopListenTogetherUi.kt:402)"
            );
         }

         boolean var5 = !$busy;
         ButtonKt.TextButton(
            $onLeave,
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            var5,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopListenTogetherUiKt.INSTANCE.getLambda$_1075743152$desktopApp/* $VF was: getLambda$-1075743152$desktopApp */(),
            $composer,
            805306416,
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

   private static final Unit PartyRoom$lambda$0$1$0(
      DesktopListenTogether.State $state, List $activity, boolean $busy, Function0 $onLeave, LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(941623364, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0$0),
         3,
         null
      );
      PartyMember var10000 = $state.getYou();
      if (var10000 != null ? var10000.isHost() : false) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(762214217, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0$1),
            3,
            null
         );
      }

      if (!$activity.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-135916878, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0$2),
            3,
            null
         );
      }

      String var7 = $state.getError();
      if (var7 != null) {
         String it = var7;
         int var6/* $VF was: $i$a$-let-DesktopListenTogetherUiKt$PartyRoom$1$2$1$4 */ = 0;
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(1274331492, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0$3$0),
            3,
            null
         );
      }

      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(477581549, true, DesktopListenTogetherUiKt::PartyRoom$lambda$0$1$0$4),
         3,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit PartyRoom$lambda$1(
      DesktopListenTogether.State $state, List $activity, boolean $busy, Function0 $onLeave, int $$changed, Composer $composer, int $force
   ) {
      PartyRoom($state, $activity, $busy, $onLeave, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit RoomHero$lambda$0$1$0$0(String $invite) {
      DesktopExternalLinks.INSTANCE.copy_IoAF18A/* $VF was: copy-IoAF18A */($invite);
      return Unit.INSTANCE;
   }

   private static final Unit RoomHero$lambda$1(DesktopListenTogether.State $state, int $$changed, Composer $composer, int $force) {
      RoomHero($state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit NowPlayingCard$lambda$1(DesktopListenTogether.State $state, int $$changed, Composer $composer, int $force) {
      NowPlayingCard($state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit QueueCard$lambda$1(DesktopListenTogether.State $state, int $$changed, Composer $composer, int $force) {
      QueueCard($state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit MembersCard$lambda$0$1$0$0(PartyMember $member) {
      DesktopListenTogether.INSTANCE.kick($member.getMemberId());
      return Unit.INSTANCE;
   }

   private static final Unit MembersCard$lambda$1(DesktopListenTogether.State $state, int $$changed, Composer $composer, int $force) {
      MembersCard($state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit HostControls$lambda$0$1$1$0(DesktopListenTogether.State $state) {
      DesktopListenTogether.INSTANCE.setMaxMembers($state.getMaxMembers() - 1);
      return Unit.INSTANCE;
   }

   private static final Unit HostControls$lambda$0$1$2$0(DesktopListenTogether.State $state) {
      DesktopListenTogether.INSTANCE.setMaxMembers($state.getMaxMembers() + 1);
      return Unit.INSTANCE;
   }

   private static final Unit HostControls$lambda$1(DesktopListenTogether.State $state, int $$changed, Composer $composer, int $force) {
      HostControls($state, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ActivityCard$lambda$2(List $entries, int $$changed, Composer $composer, int $force) {
      ActivityCard($entries, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit MemberRow$lambda$1(
      PartyMember $member, boolean $isYou, boolean $canKick, Function0 $onKick, int $$changed, Composer $composer, int $force
   ) {
      MemberRow($member, $isYou, $canKick, $onKick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PartyAvatar$lambda$1(String $url, int $size, String $fallback, int $$changed, int $$default, Composer $composer, int $force) {
      PartyAvatar($url, $size, $fallback, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit Stepper$lambda$1(String $label, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      Stepper($label, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -715742886, startOffset = 28722, endOffset = 28895)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PrimaryButton$lambda$0(boolean $busy, String $label, RowScope $this$Button, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
      ComposerKt.sourceInformation($composer, "C:DesktopListenTogetherUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-715742886, $changed, -1, "com.music.bitchord.desktop.PrimaryButton.<anonymous> (DesktopListenTogetherUi.kt:599)");
         }

         if ($busy) {
            $composer.startReplaceGroup(1816330384);
            ComposerKt.sourceInformation($composer, "599@28742L88");
            Modifier var10000 = Modifier.Companion;
            int $this$dp$iv = 18;
            int $i$f$getDp = 0;
            Modifier var5 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            $i$f$getDp = 2;
            int $i$f$getDpx = 0;
            float var9 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
            long var11 = Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */();
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               var5, var11, var9, 0L, 0, 0.0F, $composer, 438, 56
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-634142137);
            ComposerKt.sourceInformation($composer, "600@28844L45");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $label,
               null,
               0L,
               null,
               0L,
               null,
               FontWeight.Companion.getSemiBold(),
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
               $composer,
               1572864,
               0,
               262078
            );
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

   private static final Unit PrimaryButton$lambda$1(
      String $label, boolean $busy, boolean $enabled, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PrimaryButton($label, $busy, $enabled, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit Notice$lambda$0(String $text, boolean $destructive, int $$changed, Composer $composer, int $force) {
      Notice($text, $destructive, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
