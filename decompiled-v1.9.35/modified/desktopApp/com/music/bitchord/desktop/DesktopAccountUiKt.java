package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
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
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.ContentPasteKt;
import androidx.compose.material.icons.rounded.ManageAccountsKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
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
   d1 = "\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u008f\u0001\u0010\u0007\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0017\u001aA\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\"\u001au\u0010#\u001a\u00020\u00012\b\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010*\u001a\u0004\u0018\u00010\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010+¨\u0006,²\u0006\n\u0010\u001b\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0012\u0010-\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0003X\u008a\u008e\u0002",
   d2 = {
         "DesktopAccountButton",
         "",
         "avatar",
         "",
         "onClick",
         "Lkotlin/Function0;",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAccountSelector",
         "accounts",
         "",
         "Lcom/music/bitchord/desktop/DesktopGoogleAccount;",
         "activeAccountId",
         "activeProfileId",
         "busy",
         "",
         "onSelect",
         "Lkotlin/Function2;",
         "Lcom/music/bitchord/desktop/DesktopYouTubeProfile;",
         "onAddAccount",
         "onRemoveAccount",
         "Lkotlin/Function1;",
         "onOpenSettings",
         "onDismiss",
         "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopProfileRow",
         "profile",
         "selected",
         "managing",
         "onRemove",
         "(Lcom/music/bitchord/desktop/DesktopYouTubeProfile;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopSelectorAction",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "label",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopSignInDialog",
         "interactiveBrowser",
         "Lcom/music/bitchord/desktop/DesktopBrowserSignIn$Browser;",
         "onBrowserSignIn",
         "onImport",
         "Lcom/music/bitchord/desktop/DesktopBrowserCookies$Profile;",
         "onPaste",
         "error",
         "(Lcom/music/bitchord/desktop/DesktopBrowserSignIn$Browser;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "profiles",
         "pasting",
         "pasted"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAccountUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAccountUi.kt\ncom/music/bitchord/desktop/DesktopAccountUiKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,468:1\n122#2:469\n122#2:501\n122#2:502\n122#2:503\n122#2:504\n122#2:536\n122#2:589\n122#2:590\n122#2:591\n122#2:624\n122#2:657\n122#2:662\n122#2:677\n122#2:678\n122#2:711\n122#2:712\n122#2:713\n122#2:751\n122#2:756\n122#2:757\n122#2:790\n122#2:791\n122#2:857\n122#2:858\n122#2:859\n122#2:892\n122#2:893\n122#2:894\n122#2:895\n122#2:896\n122#2:897\n122#2:898\n122#2:899\n122#2:906\n122#2:954\n122#2:987\n122#2:988\n122#2:993\n122#2:1008\n122#2:1032\n122#2:1039\n122#2:1108\n122#2:1113\n122#2:1120\n122#2:1153\n122#2:1158\n122#2:1165\n122#2:1198\n122#2:1199\n70#3:470\n68#3,8:471\n70#3:505\n68#3,8:506\n77#3:540\n77#3:544\n70#3:551\n67#3,9:552\n77#3:676\n70#3:820\n68#3,8:821\n77#3:1007\n81#4,6:479\n88#4,6:494\n81#4,6:514\n88#4,6:529\n96#4:539\n96#4:543\n81#4,6:561\n88#4,6:576\n81#4,6:602\n88#4,6:617\n81#4,6:635\n88#4,6:650\n96#4:660\n96#4:671\n96#4:675\n81#4,6:689\n88#4,6:704\n81#4,6:724\n88#4,6:739\n96#4:749\n96#4:754\n81#4,6:768\n88#4,6:783\n96#4:794\n81#4,6:829\n88#4,6:844\n81#4,6:870\n88#4,6:885\n81#4,6:916\n88#4,6:931\n96#4:952\n81#4,6:965\n88#4,6:980\n96#4:991\n96#4:1002\n96#4:1006\n81#4,6:1050\n88#4,6:1065\n81#4,6:1082\n88#4,6:1097\n96#4:1106\n96#4:1111\n81#4,6:1131\n88#4,6:1146\n96#4:1156\n81#4,6:1176\n88#4,6:1191\n96#4:1202\n391#5,9:485\n400#5:500\n391#5,9:520\n400#5:535\n401#5,2:537\n401#5,2:541\n391#5,9:567\n400#5:582\n391#5,9:608\n400#5:623\n391#5,9:641\n400#5:656\n401#5,2:658\n401#5,2:669\n401#5,2:673\n391#5,9:695\n400#5:710\n391#5,9:730\n400#5:745\n401#5,2:747\n401#5,2:752\n391#5,9:774\n400#5:789\n401#5,2:792\n391#5,9:835\n400#5:850\n391#5,9:876\n400#5:891\n391#5,9:922\n400#5:937\n401#5,2:950\n391#5,9:971\n400#5:986\n401#5,2:989\n401#5,2:1000\n401#5,2:1004\n391#5,9:1056\n400#5:1071\n391#5,9:1088\n400#5,3:1103\n401#5,2:1109\n391#5,9:1137\n400#5:1152\n401#5,2:1154\n391#5,9:1182\n400#5:1197\n401#5,2:1200\n1128#6,6:545\n1128#6,6:583\n1128#6,6:663\n1128#6,6:796\n1128#6,6:802\n1128#6,6:808\n1128#6,6:814\n1128#6,6:851\n1128#6,6:900\n1128#6,6:938\n1128#6,6:944\n1128#6,6:994\n1128#6,6:1009\n1128#6,6:1015\n1128#6,6:1021\n1128#6,6:1033\n1128#6,6:1114\n1128#6,6:1159\n87#7:592\n84#7,9:593\n94#7:672\n87#7:714\n84#7,9:715\n94#7:750\n87#7:860\n84#7,9:861\n94#7:1003\n87#7:1072\n84#7,9:1073\n94#7:1107\n99#8:625\n96#8,9:626\n106#8:661\n99#8:679\n96#8,9:680\n106#8:755\n99#8:758\n96#8,9:759\n106#8:795\n99#8:907\n97#8,8:908\n106#8:953\n99#8:955\n96#8,9:956\n106#8:992\n99#8:1040\n96#8,9:1041\n106#8:1112\n99#8:1121\n96#8,9:1122\n106#8:1157\n99#8:1166\n96#8,9:1167\n106#8:1203\n1#9:746\n2068#10,2:1027\n85#11:1029\n117#11,2:1030\n85#11:1204\n117#11,2:1205\n85#11:1207\n117#11,2:1208\n85#11:1210\n117#11,2:1211\n*S KotlinDebug\n*F\n+ 1 DesktopAccountUi.kt\ncom/music/bitchord/desktop/DesktopAccountUiKt\n*L\n63#1:469\n70#1:501\n72#1:502\n79#1:503\n82#1:504\n89#1:536\n125#1:589\n129#1:590\n130#1:591\n138#1:624\n148#1:657\n150#1:662\n212#1:677\n214#1:678\n220#1:711\n229#1:712\n232#1:713\n245#1:751\n259#1:756\n261#1:757\n264#1:790\n265#1:791\n303#1:857\n306#1:858\n310#1:859\n317#1:892\n335#1:893\n342#1:894\n351#1:895\n360#1:896\n362#1:897\n363#1:898\n365#1:899\n368#1:906\n381#1:954\n384#1:987\n385#1:988\n388#1:993\n171#1:1008\n395#1:1032\n397#1:1039\n413#1:1108\n433#1:1113\n435#1:1120\n440#1:1153\n448#1:1158\n450#1:1165\n457#1:1198\n459#1:1199\n62#1:470\n62#1:471,8\n77#1:505\n77#1:506,8\n77#1:540\n62#1:544\n113#1:551\n113#1:552,9\n113#1:676\n292#1:820\n292#1:821,8\n292#1:1007\n62#1:479,6\n62#1:494,6\n77#1:514,6\n77#1:529,6\n77#1:539\n62#1:543\n113#1:561,6\n113#1:576,6\n126#1:602,6\n126#1:617,6\n137#1:635,6\n137#1:650,6\n137#1:660\n126#1:671\n113#1:675\n209#1:689,6\n209#1:704,6\n233#1:724,6\n233#1:739,6\n233#1:749\n209#1:754\n256#1:768,6\n256#1:783,6\n256#1:794\n292#1:829,6\n292#1:844,6\n304#1:870,6\n304#1:885,6\n367#1:916,6\n367#1:931,6\n367#1:952\n380#1:965,6\n380#1:980,6\n380#1:991\n304#1:1002\n292#1:1006\n392#1:1050,6\n392#1:1065,6\n400#1:1082,6\n400#1:1097,6\n400#1:1106\n392#1:1111\n430#1:1131,6\n430#1:1146,6\n430#1:1156\n445#1:1176,6\n445#1:1191,6\n445#1:1202\n62#1:485,9\n62#1:500\n77#1:520,9\n77#1:535\n77#1:537,2\n62#1:541,2\n113#1:567,9\n113#1:582\n126#1:608,9\n126#1:623\n137#1:641,9\n137#1:656\n137#1:658,2\n126#1:669,2\n113#1:673,2\n209#1:695,9\n209#1:710\n233#1:730,9\n233#1:745\n233#1:747,2\n209#1:752,2\n256#1:774,9\n256#1:789\n256#1:792,2\n292#1:835,9\n292#1:850\n304#1:876,9\n304#1:891\n367#1:922,9\n367#1:937\n367#1:950,2\n380#1:971,9\n380#1:986\n380#1:989,2\n304#1:1000,2\n292#1:1004,2\n392#1:1056,9\n392#1:1071\n400#1:1088,9\n400#1:1103,3\n392#1:1109,2\n430#1:1137,9\n430#1:1152\n430#1:1154,2\n445#1:1182,9\n445#1:1197\n445#1:1200,2\n112#1:545,6\n120#1:583,6\n150#1:663,6\n281#1:796,6\n282#1:802,6\n283#1:808,6\n284#1:814,6\n298#1:851,6\n355#1:900,6\n371#1:938,6\n373#1:944,6\n388#1:994,6\n181#1:1009,6\n182#1:1015,6\n189#1:1021,6\n396#1:1033,6\n434#1:1114,6\n449#1:1159,6\n126#1:592\n126#1:593,9\n126#1:672\n233#1:714\n233#1:715,9\n233#1:750\n304#1:860\n304#1:861,9\n304#1:1003\n400#1:1072\n400#1:1073,9\n400#1:1107\n137#1:625\n137#1:626,9\n137#1:661\n209#1:679\n209#1:680,9\n209#1:755\n256#1:758\n256#1:759,9\n256#1:795\n367#1:907\n367#1:908,8\n367#1:953\n380#1:955\n380#1:956,9\n380#1:992\n392#1:1040\n392#1:1041,9\n392#1:1112\n430#1:1121\n430#1:1122,9\n430#1:1157\n445#1:1166\n445#1:1167,9\n445#1:1203\n165#1:1027,2\n112#1:1029\n112#1:1030,2\n281#1:1204\n281#1:1205,2\n282#1:1207\n282#1:1208,2\n283#1:1210\n283#1:1211,2\n*E\n"
)
public final class DesktopAccountUiKt {
   @FunctionKeyMeta(key = -1827649402, startOffset = 2524, endOffset = 3720)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAccountButton(@Nullable String avatar, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1827649402);
      ComposerKt.sourceInformation($composer, "C(DesktopAccountButton)N(avatar,onClick)61@2604L1114:DesktopAccountUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(avatar) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1827649402, $dirty, -1, "com.music.bitchord.desktop.DesktopAccountButton (DesktopAccountUi.kt:60)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         Modifier var69 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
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
         Alignment var70 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var70, propagateMinConstraints$iv);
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
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopAccountButton_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Box-DesktopAccountUiKt$DesktopAccountButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 531099230, "C:DesktopAccountUi.kt#crriy5");
         if (avatar != null) {
            $composerx.startReplaceGroup(531099384);
            ComposerKt.sourceInformation($composerx, "66@2781L306");
            Modifier var10001 = Modifier.Companion;
            int $this$dp$ivx = 26;
            int $i$f$getDpx = 0;
            var10001 = ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               RoundedCornerShapeKt.getCircleShape()
            );
            $this$dp$ivx = 1;
            $i$f$getDpx = 0;
            DesktopArtworkKt.DesktopArtwork(
               avatar,
               BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
                  var10001,
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               ContentScale.Companion.getCrop(),
               null,
               96,
               $composerx,
               24960 | 14 & $dirty,
               8
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(531441345);
            ComposerKt.sourceInformation($composerx, "76@3117L585");
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 26;
            int $i$f$getDpx = 0;
            var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.14F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            $this$dp$ivx = 1;
            $i$f$getDpx = 0;
            Modifier var74 = BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
               var10000,
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               RoundedCornerShapeKt.getCircleShape()
            );
            Alignment var78 = Alignment.Companion.getCenter();
            Composer $composer$ivxx = $composerx;
            byte $changed$ivxx = 48;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var78, propagateMinConstraints$ivx);
            Modifier modifier$iv$ivx = var74;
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
            int var56/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            BoxScope $this$DesktopAccountButton_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
            int var60/* $VF was: $i$a$-Box-DesktopAccountUiKt$DesktopAccountButton$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -649301633, "C84@3450L238:DesktopAccountUi.kt#crriy5");
            ImageVector var61 = BitChordIcons.INSTANCE.getPerson();
            String var62 = DesktopStrings.INSTANCE.get("accounts", "Accounts");
            long var63 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 16;
            int $i$f$getDpxx = 0;
            Modifier var67 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var61, var62, var67, var63, $composerxx, 3456, 0);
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

      ScopeUpdateScope var82 = $composer.endRestartGroup();
      if (var82 != null) {
         var82.updateScope(DesktopAccountUiKt::DesktopAccountButton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 818503415, startOffset = 3869, endOffset = 8365)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAccountSelector(
      @NotNull List<DesktopGoogleAccount> accounts,
      @Nullable String activeAccountId,
      @Nullable String activeProfileId,
      boolean busy,
      @NotNull Function2<? super DesktopGoogleAccount, ? super DesktopYouTubeProfile, Unit> onSelect,
      @NotNull Function0<Unit> onAddAccount,
      @NotNull Function1<? super DesktopGoogleAccount, Unit> onRemoveAccount,
      @NotNull Function0<Unit> onOpenSettings,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(accounts, "accounts");
      Intrinsics.checkNotNullParameter(onSelect, "onSelect");
      Intrinsics.checkNotNullParameter(onAddAccount, "onAddAccount");
      Intrinsics.checkNotNullParameter(onRemoveAccount, "onRemoveAccount");
      Intrinsics.checkNotNullParameter(onOpenSettings, "onOpenSettings");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(818503415);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAccountSelector)N(accounts,activeAccountId,activeProfileId,busy,onSelect,onAddAccount,onRemoveAccount,onOpenSettings,onDismiss)111@4253L34,112@4292L4071:DesktopAccountUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(accounts) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(activeAccountId) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(activeProfileId) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(busy) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onSelect) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onAddAccount) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onRemoveAccount) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenSettings) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(818503415, $dirty, -1, "com.music.bitchord.desktop.DesktopAccountSelector (DesktopAccountUi.kt:110)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 602778969, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopAccountSelector$managing$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState modifier$iv = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState managing$delegate = modifier$iv;
         Modifier var119 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Composer var122 = $composer;
         it$iv = 6;
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var122, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
         Modifier modifier$iv$iv = var119;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var122;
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopAccountSelector_u24lambda_u243 = BoxScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Box-DesktopAccountUiKt$DesktopAccountSelector$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -518886618, "C119@4594L39,114@4409L334,134@5192L22,125@4798L3559:DesktopAccountUi.kt#crriy5");
         Modifier var166 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -986567592, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer modifier$ivx = $composerx;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivx = modifier$ivx.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var173;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var46 = var166;
            int var47/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopAccountSelector$1$1 */ = 0;
            var173 = InteractionSourceKt.MutableInteractionSource();
            var166 = var46;
            Object value$iv = var173;
            modifier$ivx.updateRememberedValue(value$iv);
            var173 = (MutableInteractionSource)value$iv;
         } else {
            var173 = (MutableInteractionSource)it$ivx;
         }

         MutableInteractionSource shape = var173;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(var166, shape, null, false, null, null, onDismiss, 28, null),
            $composerx,
            0
         );
         int $this$dp$iv = 20;
         invalid$ivx = (boolean)0;
         RoundedCornerShape shapex = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         var166 = $this$DesktopAccountSelector_u24lambda_u243.align(Modifier.Companion, Alignment.Companion.getTopEnd());
         int $this$dp$ivx = 64;
         invalid$ivx = (boolean)0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         int $this$dp$ivxx = 24;
         invalid$ivx = (boolean)0;
         var166 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var166, 0.0F, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 9, null
         );
         int $this$dp$ivxxx = 380;
         invalid$ivx = (boolean)0;
         Modifier var131 = DesktopAppKt.desktopBarGlass(
            ClipKt.clip(
               SizeKt.fillMaxWidth$default(
                  SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
                     var166, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 1, null
                  ),
                  0.0F,
                  1,
                  null
               ),
               shapex
            ),
            shapex,
            $composerx,
            0
         );
         it$ivx = $composerx;
         byte var139 = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, (Composer)it$ivx, 14 & var139 >> 3 | 112 & var139 >> 3
         );
         Modifier modifier$iv$ivx = var131;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = (Composer)it$ivx;
         int $changed$iv$ivx = 112 & var139 << 3;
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
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var66/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & var139 >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopAccountSelector_u24lambda_u243_u241 = ColumnScopeInstance.INSTANCE;
         int var70/* $VF was: $i$a$-Column-DesktopAccountUiKt$DesktopAccountSelector$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 666646309, "C136@5240L634,149@5931L2416,149@5887L2460:DesktopAccountUi.kt#crriy5");
         Modifier $this$dp$ivxxxx = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxx = 20;
         int $i$f$getDp = 0;
         float $this$cache$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx);
         $i$f$getDp = 20;
         int $i$f$getDpx = 0;
         float var146 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 18;
         int $i$f$getDpxx = 0;
         float var150 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 8;
         int $i$f$getDpxxx = 0;
         float var157 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $this$dp$ivxxxx = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */($this$dp$ivxxxx, $this$cache$iv, var150, var146, var157);
         androidx.compose.ui.Alignment.Vertical var147 = Alignment.Companion.getCenterVertically();
         Composer var151 = $composerxx;
         Object it$ivxx = 384;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var151, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var147, var151, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
         Modifier value$iv = $this$dp$ivxxxx;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var151;
         int $changed$iv$ivxx = 112 & it$ivxx << 3;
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
         int var91/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivxx;
         int var94/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxxx = $composer$ivxx;
         RowScope $this$DesktopAccountSelector_u24lambda_u243_u241_u240 = RowScopeInstance.INSTANCE;
         int var98/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopAccountSelector$1$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 221966574, "C142@5572L10,140@5446L262,146@5725L27:DesktopAccountUi.kt#crriy5");
         String var99 = accounts.isEmpty() ? "Accounts" : "Switch account";
         TextStyle var100 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var101 = FontWeight.Companion.getSemiBold();
         long var102 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var99, null, var102, null, 0L, null, var101, null, 0L, null, null, 0L, 0, false, 0, 0, null, var100, $composerxxx, 1573248, 0, 131002
         );
         SpacerKt.Spacer(
            RowScope.weight$default($this$DesktopAccountSelector_u24lambda_u243_u241_u240, Modifier.Companion, 1.0F, false, 2, null), $composerxxx, 0
         );
         if (busy) {
            $composerxxx.startReplaceGroup(222286586);
            ComposerKt.sourceInformation($composerxxx, "147@5779L81");
            long var104 = DesktopAccentKt.getDesktopAccent();
            var166 = Modifier.Companion;
            int $this$dp$ivxxxxxx = 16;
            int $i$f$getDpxxxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var166, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx)),
               var104,
               0.0F,
               0L,
               0,
               0.0F,
               $composerxxx,
               6,
               60
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(222364427);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var151);
         var166 = Modifier.Companion;
         int $this$dp$ivxxxxxx = 460;
         int $i$f$getDpxxxx = 0;
         var166 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var166, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), 1, null
         );
         Object var174 = null;
         Object var175 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1641041845, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var155 = $composerxx;
         boolean invalid$ivxx = $composer.changedInstance(accounts)
            | ($dirty & 112) == 32
            | ($dirty & 896) == 256
            | ($dirty & 57344) == 16384
            | ($dirty & 234881024) == 67108864
            | ($dirty & 3670016) == 1048576
            | ($dirty & 458752) == 131072
            | ($dirty & 29360128) == 8388608;
         $i$f$getDp = 0;
         it$ivxx = var155.rememberedValue();
         $i$f$getDpxx = 0;
         Object var10009;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10009 = it$ivxx;
         } else {
            Object var108 = null;
            boolean var109 = false;
            Object var110 = null;
            Object var111 = null;
            Object var112 = null;
            boolean var113 = false;
            Object var114 = null;
            Object var115 = null;
            Modifier var116 = var166;
            $i$f$getDpxxx = 0;
            Function1 var117 = DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0;
            var166 = var116;
            var174 = var115;
            var175 = var114;
            var10003 = var113;
            var10004 = var112;
            var10005 = var111;
            var10006 = var110;
            var10007 = var109;
            var10008 = var108;
            Object value$ivx = var117;
            var155.updateRememberedValue(value$ivx);
            var10009 = value$ivx;
         }

         Function1 var145 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         LazyDslKt.LazyColumn(
            var166,
            (LazyListState)var174,
            (PaddingValues)var175,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var145,
            $composerxx,
            6,
            510
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var122);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var172 = $composer.endRestartGroup();
      if (var172 != null) {
         var172.updateScope(DesktopAccountUiKt::DesktopAccountSelector$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -902690287, startOffset = 8387, endOffset = 10106)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopProfileRow(
      DesktopYouTubeProfile profile, boolean selected, boolean managing, Function0<Unit> onClick, Function0<Unit> onRemove, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-902690287);
      ComposerKt.sourceInformation($composer, "C(DesktopProfileRow)N(profile,selected,managing,onClick,onRemove)208@8551L1553:DesktopAccountUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(profile) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(selected) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(managing) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRemove) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-902690287, $dirty, -1, "com.music.bitchord.desktop.DesktopProfileRow (DesktopAccountUi.kt:207)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 56;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
            ),
            false,
            null,
            null,
            null,
            managing ? onRemove : onClick,
            15,
            null
         );
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var80 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var80;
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
         int var31/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DesktopProfileRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopProfileRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1265138391, "C231@9290L29,232@9328L457:DesktopAccountUi.kt#crriy5");
         if (profile.getAvatar() != null) {
            $composerx.startReplaceGroup(-1265142980);
            ComposerKt.sourceInformation($composerx, "217@8879L193");
            String var100 = profile.getAvatar();
            Modifier var106 = Modifier.Companion;
            int $this$dp$ivx = 38;
            int $i$f$getDpx = 0;
            DesktopArtworkKt.DesktopArtwork(
               var100,
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var106, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               ContentScale.Companion.getCrop(),
               null,
               128,
               $composerx,
               24960,
               8
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1264909364);
            ComposerKt.sourceInformation($composerx, "224@9102L169");
            ImageVector var84 = BitChordIcons.INSTANCE.getPerson();
            long var38 = DesktopAppKt.getDesktopSecondary();
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 38;
            int $i$f$getDpx = 0;
            Modifier $composer$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var84, null, $composer$ivxx, var38, $composerx, 3504, 0);
            $composerx.endReplaceGroup();
         }

         var10000 = Modifier.Companion;
         int $this$dp$ivx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var86 = RowScope.weight$default($this$DesktopProfileRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var95 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var95, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var95, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var86;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var95;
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
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$DesktopProfileRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Column-DesktopAccountUiKt$DesktopProfileRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -140442761, "C233@9370L87,236@9618L10,234@9470L305:DesktopAccountUi.kt#crriy5");
         String var66 = profile.getName();
         long var67 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var69 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var66, null, var67, null, 0L, null, null, null, 0L, null, null, 0L, var69, false, 1, 0, null, null, $composerxx, 384, 24960, 241658
         );
         CharSequence var70 = profile.getHandle();
         CharSequence var103;
         if (StringsKt.isBlank(var70)) {
            int var71/* $VF was: $i$a$-ifBlank-DesktopAccountUiKt$DesktopProfileRow$1$1$1 */ = 0;
            var103 = profile.isBrandAccount() ? "Brand account" : "Personal";
         } else {
            var103 = var70;
         }

         var66 = (String)var103;
         TextStyle var98 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long var72 = DesktopAppKt.getDesktopSecondary();
         int var74 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var66, null, var72, null, 0L, null, null, null, 0L, null, null, 0L, var74, false, 1, 0, null, var98, $composerxx, 384, 24960, 110586
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var95);
         if (managing) {
            $composerx.startReplaceGroup(2037429539);
            ComposerKt.sourceInformation($composerx, "243@9920L10,243@9825L118");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               DesktopStrings.INSTANCE.get("sign_out", "Sign out"),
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
               MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium(),
               $composerx,
               384,
               0,
               131066
            );
            $composerx.endReplaceGroup();
         } else if (selected) {
            $composerx.startReplaceGroup(-1264051811);
            ComposerKt.sourceInformation($composerx, "244@9968L120");
            ImageVector var87 = BitChordIcons.INSTANCE.getCheck();
            String var90 = DesktopStrings.INSTANCE.get("selected", "Selected");
            long var75 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            $i$f$Column = 20;
            int $i$f$getDpxx = 0;
            Modifier var92 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var87, var90, var92, var75, $composerx, 384, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1263926571);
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

      ScopeUpdateScope var105 = $composer.endRestartGroup();
      if (var105 != null) {
         var105.updateScope(DesktopAccountUiKt::DesktopProfileRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1310254774, startOffset = 10128, endOffset = 10683)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopSelectorAction(ImageVector icon, String label, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1310254774);
      ComposerKt.sourceInformation($composer, "C(DesktopSelectorAction)N(icon,label,onClick)255@10266L415:DesktopAccountUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1310254774, $dirty, -1, "com.music.bitchord.desktop.DesktopSelectorAction (DesktopAccountUi.kt:254)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var43 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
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
         RowScope $this$DesktopSelectorAction_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSelectorAction$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1678891091, "C263@10507L89,264@10605L29,265@10643L32:DesktopAccountUi.kt#crriy5");
         long var34 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         Modifier var38 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var38, var34, $composerx, 3504 | 14 & $dirty, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 16;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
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
            $composerx,
            384 | 14 & $dirty >> 3,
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

      ScopeUpdateScope var49 = $composer.endRestartGroup();
      if (var49 != null) {
         var49.updateScope(DesktopAccountUiKt::DesktopSelectorAction$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 277798095, startOffset = 10784, endOffset = 20475)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopSignInDialog(
      @Nullable DesktopBrowserSignIn.Browser interactiveBrowser,
      @NotNull Function1<? super DesktopBrowserSignIn.Browser, Unit> onBrowserSignIn,
      @NotNull Function1<? super DesktopBrowserCookies.Profile, Unit> onImport,
      @NotNull Function1<? super String, Unit> onPaste,
      @Nullable String busy,
      @Nullable String error,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(onBrowserSignIn, "onBrowserSignIn");
      Intrinsics.checkNotNullParameter(onImport, "onImport");
      Intrinsics.checkNotNullParameter(onPaste, "onPaste");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(277798095);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopSignInDialog)N(interactiveBrowser,onBrowserSignIn,onImport,onPaste,busy,error,onDismiss)280@11101L71,281@11192L34,282@11245L31,283@11302L233,283@11281L254,291@11541L8932:DesktopAccountUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(interactiveBrowser) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBrowserSignIn) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onImport) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onPaste) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(busy) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(error) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(277798095, $dirty, -1, "com.music.bitchord.desktop.DesktopSignInDialog (DesktopAccountUi.kt:279)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 676007158, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer pasted$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = pasted$delegate.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$profiles$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            pasted$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState pasting$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState profiles$delegate = pasting$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 676010033, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var132 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var132.rememberedValue();
         int var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$pasting$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var132.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var130 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         pasting$delegate = var130;
         ComposerKt.sourceInformationMarkerStart($composer, 676011726, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var137 = $composer;
         it$iv = false;
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var137.rememberedValue();
         int var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$pasted$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            var137.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var133 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState pasted$delegatex = var133;
         Function0 var300 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 676013752, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var138 = $composer;
         it$iv = false;
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var138.rememberedValue();
         var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10001;
         if (var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            Unit var125 = var300;
            int var158/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$1 */ = 0;
            Function2 var126 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  Object L$0;
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     MutableState var2;
                     Object var10000x;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var2 = profiles$delegate;
                           CoroutineContext var4 = Dispatchers.getIO();
                           Function2 var10001x = (Function2)(
                              new Function2<CoroutineScope, Continuation<? super List<? extends DesktopBrowserCookies.Profile>>, Object>(null) {
                                 int label;

                                 @Override
                                 public final Object invokeSuspend(Object $result) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure($result);
                                          Iterable $this$filterNot$iv = DesktopBrowserCookies.INSTANCE.profiles();
                                          int $i$f$filterNot = 0;
                                          Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
                                          var destination$iv$iv = new ArrayList();
                                          int $i$f$filterNotTo = 0;

                                          for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                                             DesktopBrowserCookies.Profile it = (DesktopBrowserCookies.Profile)element$iv$iv;
                                             int var10/* $VF was: $i$a$-filterNot-DesktopAccountUiKt$DesktopSignInDialog$1$1$1$1 */ = 0;
                                             if (!DesktopPlatform.INSTANCE.isWindows() || it.getFamily() != DesktopBrowserCookies.Family.CHROMIUM) {
                                                destination$iv$iv.add(element$iv$iv);
                                             }
                                          }

                                          return (List)destination$iv$iv;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }

                                 @Override
                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return new <anonymous constructor>($completion);
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super List<DesktopBrowserCookies.Profile>> p2) {
                                    return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                 }
                              }
                           );
                           Continuation var10002 = this;
                           this.L$0 = var2;
                           this.label = 1;
                           var10000x = BuildersKt.withContext(var4, var10001x, var10002);
                           if (var10000x == var3) {
                              return var3;
                           }
                           break;
                        case 1:
                           var2 = (MutableState)this.L$0;
                           ResultKt.throwOnFailure($result);
                           var10000x = $result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     DesktopAccountUiKt.DesktopSignInDialog$lambda$2(var2, (List<DesktopBrowserCookies.Profile>)var10000x);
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
            var300 = var125;
            Object value$iv = var126;
            var138.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         Function2 var134 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var300, var134, $composer, 6);
         Modifier var135 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Alignment var139 = Alignment.Companion.getCenter();
         Composer var147 = $composer;
         var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 54;
         var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var147, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         it$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var139, (boolean)it$iv);
         Modifier var160 = var135;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var147;
         int $changed$iv$iv = 112 & var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var160);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopSignInDialog_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Box-DesktopAccountUiKt$DesktopSignInDialog$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1888801639, "C297@11801L39,292@11616L334,308@12151L22,303@12005L8462:DesktopAccountUi.kt#crriy5");
         var300 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -1047452464, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer modifier$iv = $composerx;
         boolean invalid$ivxx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivx = modifier$iv.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var46 = var300;
            int var47/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$1 */ = 0;
            MutableInteractionSource var321 = InteractionSourceKt.MutableInteractionSource();
            var300 = var46;
            Object value$iv = var321;
            modifier$iv.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = it$ivx;
         }

         MutableInteractionSource shape = (MutableInteractionSource)var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(var300, shape, null, false, null, null, onDismiss, 28, null),
            $composerx,
            0
         );
         int $this$dp$iv = 20;
         invalid$ivxx = (boolean)0;
         RoundedCornerShape shapex = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         var300 = Modifier.Companion;
         int $this$dp$ivx = 520;
         invalid$ivxx = (boolean)0;
         var300 = DesktopAppKt.desktopBarGlass(
            ClipKt.clip(
               SizeKt.fillMaxWidth$default(
                  SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
                     var300, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
                  ),
                  0.0F,
                  1,
                  null
               ),
               shapex
            ),
            shapex,
            $composerx,
            0
         );
         int $this$dp$ivxx = 8;
         invalid$ivxx = (boolean)0;
         Modifier var164 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var300, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 7, null
         );
         it$ivx = $composerx;
         byte var171 = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, (Composer)it$ivx, 14 & var171 >> 3 | 112 & var171 >> 3
         );
         Modifier modifier$iv$iv = var164;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = (Composer)it$ivx;
         int $changed$iv$ivx = 112 & var171 << 3;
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
         int var63/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var66/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & var171 >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopSignInDialog_u24lambda_u2410_u241 = ColumnScopeInstance.INSTANCE;
         int var70/* $VF was: $i$a$-Column-DesktopAccountUiKt$DesktopSignInDialog$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1619344438, "C313@12368L10,311@12239L339,332@13372L10,318@12591L959:DesktopAccountUi.kt#crriy5");
         String $this$dp$ivxxx = DesktopStrings.INSTANCE.get("sign_in_youtube_music", "Sign in to YouTube Music");
         TextStyle $this$cache$iv = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         FontWeight invalid$ivxxx = FontWeight.Companion.getSemiBold();
         long var74 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Companion var76 = Modifier.Companion;
         int $this$dp$ivxxxx = 22;
         int $i$f$getDp = 0;
         float value$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx);
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var207 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 20;
         int $i$f$getDpxx = 0;
         float var216 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Modifier var82 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var76, value$iv, var216, var207, 0.0F, 8, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivxxx,
            var82,
            var74,
            null,
            0L,
            null,
            invalid$ivxxx,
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
            $this$cache$iv,
            $composerxx,
            1573248,
            0,
            131000
         );
         $this$dp$ivxxx = interactiveBrowser != null
            ? DesktopStrings.INSTANCE
               .get(
                  "d_choose_the_browser_sign_in_button_below",
                  "Choose "
                     + interactiveBrowser.getLabel()
                     + " below, then finish signing in inside the separate browser window and close it to return to BitChord."
               )
            : DesktopStrings.INSTANCE
               .get(
                  "d_google_signs_in_inside_a_browser",
                  "Google signs in inside a browser and hands back a session. Pick a browser here that is already signed in and BitChord will use its session."
               );
         $this$cache$iv = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long var83 = DesktopAppKt.getDesktopSecondary();
         var82 = Modifier.Companion;
         int $this$dp$ivxxxxx = 22;
         $this$dp$ivxxxx = 0;
         float var199 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx);
         $this$dp$ivxxxx = 22;
         $i$f$getDp = 0;
         value$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx);
         $i$f$getDp = 6;
         $i$f$getDpx = 0;
         float var210 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 10;
         $i$f$getDpxx = 0;
         float var219 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Modifier it$ivxx = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var82, var199, var210, value$iv, var219);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivxxx, it$ivxx, var83, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$cache$iv, $composerxx, 384, 0, 131064
         );
         if (error == null) {
            $composerxx.startReplaceGroup(1620418772);
            $composerxx.endReplaceGroup();
            var300 = null;
         } else {
            $composerxx.startReplaceGroup(1620418773);
            ComposerKt.sourceInformation($composerxx, "*339@13664L10,337@13592L246");
            String it = error;
            int var194/* $VF was: $i$a$-let-DesktopAccountUiKt$DesktopSignInDialog$2$2$1 */ = 0;
            TextStyle $i$f$cachexx = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            long var87 = DesktopAccentKt.getDesktopAccent();
            var300 = Modifier.Companion;
            int $this$dp$ivxxxxxx = 22;
            int $i$f$getDpxxx = 0;
            var300 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var300, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), 0.0F, 2, null
            );
            int $this$dp$ivxxxxxxx = 8;
            int $i$f$getDpxxxx = 0;
            Modifier var211 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var300, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx), 7, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it, var211, var87, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$cachexx, $composerxx, 48, 0, 131064
            );
            $composerxx.endReplaceGroup();
         }

         if (DesktopSignInDialog$lambda$4(pasting$delegate)) {
            $composerxx.startReplaceGroup(1620793408);
            ComposerKt.sourceInformation($composerxx, "348@14114L10,346@13921L359,356@14508L10,354@14397L15,352@14301L748,366@15070L650");
            $this$dp$ivxxx = DesktopStrings.INSTANCE.get("d_paste_the_cookie_header_for_music_youtube_com", "Paste the Cookie header for music.youtube.com.");
            $this$cache$iv = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            var83 = DesktopAppKt.getDesktopSecondary();
            var300 = Modifier.Companion;
            int $this$dp$ivxxxxxx = 22;
            int $i$f$getDpxxx = 0;
            it$ivxx = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var300, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), 0.0F, 2, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$dp$ivxxx,
               it$ivxx,
               var83,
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
               $this$cache$iv,
               $composerxx,
               432,
               0,
               131064
            );
            $this$dp$ivxxx = DesktopSignInDialog$lambda$7(pasted$delegatex);
            $this$cache$iv = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall(),
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               0L,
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
               16777214,
               null
            );
            SolidColor var197 = new SolidColor(DesktopAccentKt.getDesktopAccent(), null);
            var300 = Modifier.Companion;
            int $this$dp$ivxxxxxxx = 22;
            int $i$f$getDpxxxx = 0;
            float var324 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx);
            int $this$dp$ivxxxxxxxx = 10;
            int $i$f$getDpxxxxx = 0;
            var300 = SizeKt.fillMaxWidth$default(
               PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var300, var324, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)),
               0.0F,
               1,
               null
            );
            int $this$dp$ivxxxxxxxxx = 84;
            int $i$f$getDpxxxxxx = 0;
            var324 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxx);
            int $this$dp$ivxxxxxxxxxx = 160;
            int $i$f$getDpxxxxxxx = 0;
            var300 = SizeKt.heightIn_VpY3zN4/* $VF was: heightIn-VpY3zN4 */(
               var300, var324, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxx)
            );
            int $this$dp$ivxxxxxxxxxxx = 10;
            int $i$f$getDpxxxxxxxx = 0;
            var300 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var300,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxx)
                  )
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            int $this$dp$ivxxxxxxxxxxxx = 12;
            int $i$f$getDpxxxxxxxxx = 0;
            Modifier var267 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(
               var300, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxxx)
            );
            String var317 = $this$dp$ivxxx;
            ComposerKt.sourceInformationMarkerStart($composerxx, -224796894, "CC(remember):DesktopAccountUi.kt#9igjgp");
            Composer var251 = $composerxx;
            boolean invalid$ivxxxx = false;
            int $i$f$cachexx = 0;
            Object it$ivxxx = var251.rememberedValue();
            $i$f$getDp = 0;
            Object var327;
            if (it$ivxxx == Composer.Companion.getEmpty()) {
               String var269 = $this$dp$ivxxx;
               $i$f$getDpx = 0;
               var327 = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$1$0;
               var317 = var269;
               Object value$ivx = var327;
               var251.updateRememberedValue(value$ivx);
               var327 = (Function1)value$ivx;
            } else {
               var327 = (Function1)it$ivxxx;
            }

            Function1 var263 = var327;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            BasicTextFieldKt.BasicTextField(
               var317, var263, var267, false, false, $this$cache$iv, null, null, false, 0, 0, null, null, null, var197, null, $composerxx, 100663344, 0, 48856
            );
            var300 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxxxxxxxxxxxxx = 16;
            int $i$f$getDpxxxxxxxxxx = 0;
            Modifier var183 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var300, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxxxxxxx), 0.0F, 2, null
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal var193 = Arrangement.INSTANCE.getEnd();
            Composer var268 = $composerxx;
            byte var264 = 54;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var268, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(var193, verticalAlignment$iv, var268, 14 & var264 >> 3 | 112 & var264 >> 3);
            Modifier var230 = var183;
            it$ivxxx = measurePolicy$ivxx;
            Composer var222 = var268;
            $i$f$getDpx = 112 & var264 << 3;
            $i$f$getDpxx = 0;
            ComposerKt.sourceInformationMarkerStart(var222, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var222, 0));
            CompositionLocalMap localMap$iv$ivxx = var222.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var222, var230);
            Function0 var273 = ComposeUiNode.Companion.getConstructor();
            Composer var274 = var222;
            int var275 = 6 | 896 & $i$f$getDpx << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var274, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var274.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var274.startReusableNode();
            if (var274.getInserting()) {
               var274.createNode(var273);
            } else {
               var274.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var274);
            int var278/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, (MeasurePolicy)it$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var279 = 14 & var275 >> 6;
            Composer $composer$ivxx = var274;
            int var281/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var282 = 6 | 112 & var264 >> 6;
            Composer var283 = $composer$ivxx;
            RowScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u242 = RowScopeInstance.INSTANCE;
            int var285/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSignInDialog$2$2$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var283, -2016606126, "C370@15286L19,370@15265L108,372@15448L26,371@15398L300:DesktopAccountUi.kt#crriy5");
            ComposerKt.sourceInformationMarkerStart(var283, -480693549, "CC(remember):DesktopAccountUi.kt#9igjgp");
            Composer $this$cache$ivx = var283;
            boolean invalid$ivxxxxx = false;
            int $i$f$cachexxx = 0;
            Object it$ivxxxx = $this$cache$ivx.rememberedValue();
            int var292/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (it$ivxxxx == Composer.Companion.getEmpty()) {
               int var294/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$3$1 */ = 0;
               Object value$ivx = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$2$0$0;
               $this$cache$ivx.updateRememberedValue(value$ivx);
               var300 = (Function0)value$ivx;
            } else {
               var300 = (Function0)it$ivxxxx;
            }

            Function0 var113 = var300;
            ComposerKt.sourceInformationMarkerEnd(var283);
            ButtonKt.TextButton(
               var113,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopAccountUiKt.INSTANCE.getLambda$703721859$desktopApp(),
               var283,
               805306374,
               510
            );
            ComposerKt.sourceInformationMarkerStart(var283, -480688358, "CC(remember):DesktopAccountUi.kt#9igjgp");
            $this$cache$ivx = var283;
            invalid$ivxxxxx = ($dirty & 7168) == 2048;
            $i$f$cachexxx = 0;
            it$ivxxxx = $this$cache$ivx.rememberedValue();
            var292/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (!invalid$ivxxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
               var300 = (Function0)it$ivxxxx;
            } else {
               int var295/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$3$2 */ = 0;
               Object value$ivx = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$2$1$0;
               $this$cache$ivx.updateRememberedValue(value$ivx);
               var300 = (Function0)value$ivx;
            }

            var113 = var300;
            ComposerKt.sourceInformationMarkerEnd(var283);
            ButtonKt.TextButton(
               var113,
               null,
               !StringsKt.isBlank(DesktopSignInDialog$lambda$7(pasted$delegatex)) && busy == null,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopAccountUiKt.INSTANCE.getLambda$_895971796$desktopApp/* $VF was: getLambda$-895971796$desktopApp */(),
               var283,
               805306368,
               506
            );
            ComposerKt.sourceInformationMarkerEnd(var283);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            var274.endNode();
            ComposerKt.sourceInformationMarkerEnd(var274);
            ComposerKt.sourceInformationMarkerEnd(var222);
            ComposerKt.sourceInformationMarkerEnd(var268);
            $composerxx.endReplaceGroup();
         } else if (DesktopSignInDialog$lambda$1(profiles$delegate) == null) {
            $composerxx.startReplaceGroup(-224752373);
            ComposerKt.sourceInformation($composerxx, "379@15775L440");
            Modifier var309 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxxxxxx = 22;
            int $i$f$getDpxxx = 0;
            Modifier var179 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(
               var309, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx)
            );
            androidx.compose.ui.Alignment.Vertical var196 = Alignment.Companion.getCenterVertically();
            Composer var266 = $composerxx;
            short var255 = 390;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var266, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var196, var266, 14 & var255 >> 3 | 112 & var255 >> 3);
            Modifier var228 = var179;
            MeasurePolicy var212 = measurePolicy$ivxx;
            Composer var220 = var266;
            $i$f$getDpx = 112 & var255 << 3;
            $i$f$getDpxx = 0;
            ComposerKt.sourceInformationMarkerStart(var220, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var220, 0));
            CompositionLocalMap localMap$iv$ivxx = var220.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var220, var228);
            Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxx = var220;
            int $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDpx << 6;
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
            int var98/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var212, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int $changed$ivxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxx = $composer$iv$iv$ivxx;
            int var101/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxxx = 6 | 112 & var255 >> 6;
            Composer $composerxxx = $composer$ivxx;
            RowScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u243 = RowScopeInstance.INSTANCE;
            int var105/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSignInDialog$2$2$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 703487987, "C383@15948L81,384@16050L29,385@16100L97:DesktopAccountUi.kt#crriy5");
            long var114 = DesktopAccentKt.getDesktopAccent();
            Modifier var310 = Modifier.Companion;
            int $this$dp$ivxxxxxxx = 16;
            int $i$f$getDpxxxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var310, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)),
               var114,
               0.0F,
               0L,
               0,
               0.0F,
               $composerxxx,
               6,
               60
            );
            Modifier var311 = Modifier.Companion;
            int $this$dp$ivxxxxxxxx = 12;
            int $i$f$getDpxxxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var311, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)),
               $composerxxx,
               6
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               DesktopStrings.INSTANCE.get("d_looking_for_browsers", "Looking for browsers…"),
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
               $composerxxx,
               384,
               0,
               262138
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var220);
            ComposerKt.sourceInformationMarkerEnd(var266);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-224733730);
            ComposerKt.sourceInformation($composerxx, "387@16284L4159,387@16240L4203");
            Modifier var307 = Modifier.Companion;
            int $this$dp$ivxxxxxx = 320;
            int $i$f$getDpxxx = 0;
            Modifier var308 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var307, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), 1, null
            );
            var10001 = null;
            Object var10002 = null;
            boolean var10003 = false;
            Object var10004 = null;
            Object var10005 = null;
            Object var10006 = null;
            boolean var10007 = false;
            Object var10008 = null;
            ComposerKt.sourceInformationMarkerStart($composerxx, -224732366, "CC(remember):DesktopAccountUi.kt#9igjgp");
            Composer var187 = $composerxx;
            boolean invalid$ivxxxx = $composer.changedInstance(interactiveBrowser) | ($dirty & 57344) == 16384 | ($dirty & 112) == 32 | ($dirty & 896) == 256;
            int $i$f$cachexx = 0;
            Object it$ivxxx = var187.rememberedValue();
            int var242/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            Object var10009;
            if (!invalid$ivxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var10009 = it$ivxxx;
            } else {
               Object var116 = null;
               boolean var117 = false;
               Object var118 = null;
               Object var119 = null;
               Object var120 = null;
               boolean var121 = false;
               Object var122 = null;
               Object var123 = null;
               Modifier var89 = var308;
               int var202/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$5 */ = 0;
               Function1 var124 = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0;
               var308 = var89;
               var10001 = var123;
               var10002 = var122;
               var10003 = var121;
               var10004 = var120;
               var10005 = var119;
               var10006 = var118;
               var10007 = var117;
               var10008 = var116;
               Object value$ivx = var124;
               var187.updateRememberedValue(value$ivx);
               var10009 = value$ivx;
            }

            Function1 var177 = (Function1)var10009;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            LazyDslKt.LazyColumn(
               var308,
               (LazyListState)var10001,
               (PaddingValues)var10002,
               var10003,
               (Vertical)var10004,
               (Horizontal)var10005,
               (FlingBehavior)var10006,
               var10007,
               (OverscrollEffect)var10008,
               var177,
               $composerxx,
               6,
               510
            );
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var147);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var128 = $composer.endRestartGroup();
      if (var128 != null) {
         var128.updateScope(DesktopAccountUiKt::DesktopSignInDialog$lambda$11);
      }
   }

   private static final Unit DesktopAccountButton$lambda$1(String $avatar, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      DesktopAccountButton($avatar, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$0$2$0$0(
      Function2 $onSelect, DesktopGoogleAccount $account, DesktopYouTubeProfile $profile, Function0 $onDismiss
   ) {
      $onSelect.invoke($account, $profile);
      $onDismiss.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$0$2$1$0(Function1 $onRemoveAccount, DesktopGoogleAccount $account) {
      $onRemoveAccount.invoke($account);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -829376111, startOffset = 6721, endOffset = 7131)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$0$0(
      DesktopGoogleAccount $account, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C168@6893L10,166@6747L362:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -829376111,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAccountSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:166)"
            );
         }

         CharSequence var5 = $account.getEmail();
         CharSequence var25;
         if (StringsKt.isBlank(var5)) {
            int var6/* $VF was: $i$a$-ifBlank-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$1$1$1 */ = 0;
            CharSequence var7 = $account.getName();
            if (StringsKt.isBlank(var7)) {
               int var8/* $VF was: $i$a$-ifBlank-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$1$1$1$1 */ = 0;
               var25 = "Account";
            } else {
               var25 = var7;
            }

            var25 = (String)var25;
         } else {
            var25 = var5;
         }

         String var4 = (String)var25;
         TextStyle var16 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
         long var17 = DesktopAppKt.getDesktopSecondary();
         Companion var9 = Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 20;
         int $i$f$getDpx = 0;
         float var19 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 12;
         int $i$f$getDpxx = 0;
         float var21 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var23 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         Modifier var18 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var9, var10, var21, var19, var23);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var4, var18, var17, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var16, $composer, 384, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object DesktopAccountSelector$lambda$3$1$1$0$0$1(DesktopGoogleAccount $account, int it) {
      return "p-" + $account.getAccountId() + "-" + it;
   }

   @FunctionKeyMeta(key = 1129991194, startOffset = 7221, endOffset = 7781)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$0$2(
      DesktopGoogleAccount $account,
      String $activeAccountId,
      String $activeProfileId,
      Function2 $onSelect,
      Function0 $onDismiss,
      Function1 $onRemoveAccount,
      MutableState $managing$delegate,
      LazyItemScope $this$items,
      int index,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(index)180@7620L43,181@7704L28,175@7318L441:DesktopAccountUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(index) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1129991194,
               $dirty,
               -1,
               "com.music.bitchord.desktop.DesktopAccountSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:174)"
            );
         }

         DesktopYouTubeProfile profile = $account.getProfiles().get(index);
         DesktopYouTubeProfile var10000 = profile;
         boolean var10001 = Intrinsics.areEqual($account.getAccountId(), $activeAccountId) && Intrinsics.areEqual(profile.getProfileId(), $activeProfileId);
         boolean var10002 = DesktopAccountSelector$lambda$1($managing$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -705175643, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onSelect) | $composer.changedInstance($account) | $composer.changed(profile) | $composer.changed($onDismiss);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = (Function0)it$iv;
         } else {
            boolean var23 = var10002;
            boolean var22 = var10001;
            DesktopYouTubeProfile var21 = profile;
            int var19/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$1$3$1 */ = 0;
            Function0 var24 = DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$0$2$0$0;
            var10000 = var21;
            var10001 = var22;
            var10002 = var23;
            Object value$iv = var24;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10003 = (Function0)value$iv;
         }

         Function0 var13 = var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10003 = var13;
         ComposerKt.sourceInformationMarkerStart($composer, -705172970, "CC(remember):DesktopAccountUi.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onRemoveAccount) | $composer.changedInstance($account);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Function0 var37 = var13;
            boolean var36 = var10002;
            boolean var35 = var10001;
            DesktopYouTubeProfile var34 = var10000;
            int var32/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$1$3$2 */ = 0;
            Function0 var25 = DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$0$2$1$0;
            var10000 = var34;
            var10001 = var35;
            var10002 = var36;
            var10003 = var37;
            Object value$iv = var25;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         var13 = (Function0)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopProfileRow(var10000, var10001, var10002, var10003, var13, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$2$0$0(MutableState $managing$delegate) {
      DesktopAccountSelector$lambda$2($managing$delegate, !DesktopAccountSelector$lambda$1($managing$delegate));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1496320070, startOffset = 7821, endOffset = 7895)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$1(Function0 $onAddAccount, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C185@7823L70:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1496320070,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAccountSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:185)"
            );
         }

         DesktopSelectorAction(BitChordIcons.INSTANCE.getPlus(), "Add account", $onAddAccount, $composer, 48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -73655116, startOffset = 7966, endOffset = 8161)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$2(
      MutableState $managing$delegate, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C188@8063L76,188@7992L147:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -73655116,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAccountSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:188)"
            );
         }

         ImageVector var10000 = ManageAccountsKt.getManageAccounts(Rounded.INSTANCE);
         String var10001 = "Manage accounts";
         ComposerKt.sourceInformationMarkerStart($composer, -2063086560, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var13 = "Manage accounts";
            ImageVector var12 = var10000;
            int var10/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$3$1 */ = 0;
            Function0 var14 = DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$2$0$0;
            var10000 = var12;
            var10001 = var13;
            Object value$iv = var14;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$iv;
         }

         Function0 var4 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopSelectorAction(var10000, var10001, var4, $composer, 432);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 485092335, startOffset = 8201, endOffset = 8277)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAccountSelector$lambda$3$1$1$0$3(Function0 $onOpenSettings, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C193@8203L72:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               485092335,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAccountSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:193)"
            );
         }

         DesktopSelectorAction(BitChordIcons.INSTANCE.getCogIcon(), "Settings", $onOpenSettings, $composer, 48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAccountSelector$lambda$3$1$1$0(
      List $accounts,
      String $activeAccountId,
      String $activeProfileId,
      Function2 $onSelect,
      Function0 $onDismiss,
      Function1 $onRemoveAccount,
      MutableState $managing$delegate,
      Function0 $onAddAccount,
      Function0 $onOpenSettings,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if ($accounts.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableSingletons$DesktopAccountUiKt.INSTANCE.getLambda$_640571829$desktopApp/* $VF was: getLambda$-640571829$desktopApp */(),
            3,
            null
         );
      }

      Iterable $this$forEach$iv = $accounts;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         DesktopGoogleAccount account = (DesktopGoogleAccount)element$iv;
         int var15/* $VF was: $i$a$-forEach-DesktopAccountUiKt$DesktopAccountSelector$1$2$2$1$1 */ = 0;
         LazyListScope.item$default(
            $this$LazyColumn,
            "header-" + account.getAccountId(),
            null,
            ComposableLambdaKt.composableLambdaInstance(-829376111, true, DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$0$0),
            2,
            null
         );
         LazyListScope.items$default(
            $this$LazyColumn,
            account.getProfiles().size(),
            DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$0$1,
            null,
            ComposableLambdaKt.composableLambdaInstance(1129991194, true, DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$0$2),
            4,
            null
         );
      }

      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(1496320070, true, DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$1),
         3,
         null
      );
      if (!$accounts.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-73655116, true, DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$2),
            3,
            null
         );
      }

      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(485092335, true, DesktopAccountUiKt::DesktopAccountSelector$lambda$3$1$1$0$3),
         3,
         null
      );
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableSingletons$DesktopAccountUiKt.INSTANCE.getLambda$_1386769394$desktopApp/* $VF was: getLambda$-1386769394$desktopApp */(),
         3,
         null
      );
      return Unit.INSTANCE;
   }

   private static final boolean DesktopAccountSelector$lambda$1(MutableState<Boolean> $managing$delegate) {
      State $this$getValue$iv = $managing$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAccountSelector$lambda$2(MutableState<Boolean> $managing$delegate, boolean var1) {
      MutableState $this$setValue$iv = $managing$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopAccountSelector$lambda$4(
      List $accounts,
      String $activeAccountId,
      String $activeProfileId,
      boolean $busy,
      Function2 $onSelect,
      Function0 $onAddAccount,
      Function1 $onRemoveAccount,
      Function0 $onOpenSettings,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAccountSelector(
         $accounts,
         $activeAccountId,
         $activeProfileId,
         $busy,
         $onSelect,
         $onAddAccount,
         $onRemoveAccount,
         $onOpenSettings,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopProfileRow$lambda$1(
      DesktopYouTubeProfile $profile,
      boolean $selected,
      boolean $managing,
      Function0 $onClick,
      Function0 $onRemove,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopProfileRow($profile, $selected, $managing, $onClick, $onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSelectorAction$lambda$1(ImageVector $icon, String $label, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      DesktopSelectorAction($icon, $label, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$1$0(MutableState $pasted$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopSignInDialog$lambda$8($pasted$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$2$0$0(MutableState $pasting$delegate) {
      DesktopSignInDialog$lambda$5($pasting$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$2$1$0(Function1 $onPaste, MutableState $pasted$delegate) {
      $onPaste.invoke(StringsKt.trim(DesktopSignInDialog$lambda$7($pasted$delegate)).toString());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$0$0$0$0(Function1 $onBrowserSignIn, DesktopBrowserSignIn.Browser $browser) {
      $onBrowserSignIn.invoke($browser);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -478252925, startOffset = 16452, endOffset = 17940)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$0$0(
      String $busy, Function1 $onBrowserSignIn, DesktopBrowserSignIn.Browser $browser, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C395@16710L28,391@16482L1432:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -478252925,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopSignInDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:391)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 62;
         int $i$f$getDp = 0;
         var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         boolean var10001 = $busy == null;
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -39551969, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var78 = $composer;
         boolean invalid$iv = $composer.changed($onBrowserSignIn) | $composer.changedInstance($browser);
         int $i$f$cache = 0;
         Object it$iv = var78.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var72 = null;
            Object var71 = null;
            Object var70 = null;
            boolean var69 = var10001;
            Modifier var68 = var10000;
            int var12/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$1$1$1 */ = 0;
            Function0 var73 = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$0$0$0$0;
            var10000 = var68;
            var10001 = var69;
            var10002 = var70;
            var10003 = var71;
            var10004 = var72;
            Object value$iv = var73;
            var78.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var74 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var74, 14, null
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         float var93 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var77 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var93, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.ui.Alignment.Vertical var82 = Alignment.Companion.getCenterVertically();
         Composer var83 = $composer;
         it$iv = 384;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var83, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var82, var83, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var87 = var77;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var83;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var87);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var29/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u240_u240_u241 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$1$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2049443602, "C399@16966L705:DesktopAccountUi.kt#crriy5");
         Modifier modifier$iv = RowScope.weight$default(
            $this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u240_u240_u241, Modifier.Companion, 1.0F, false, 2, null
         );
         Composer $this$dp$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$dp$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $this$dp$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $this$dp$ivx;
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
         int var54/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var57/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u240_u240_u241_u240 = ColumnScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Column-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$1$1$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -469207299, "C400@17032L40,407@17512L10,401@17109L528:DesktopAccountUi.kt#crriy5");
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $browser.getLabel(),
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
            $composerxx,
            384,
            0,
            262138
         );
         String var62 = Intrinsics.areEqual($busy, $browser.getLabel())
            ? "Finish signing in, then close Chrome"
            : "Opens normal Chrome; close it when signed in";
         TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long var64 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var62, null, var64, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($this$dp$ivx);
         if (Intrinsics.areEqual($busy, $browser.getLabel())) {
            $composerx.startReplaceGroup(-2048672974);
            ComposerKt.sourceInformation($composerx, "412@17769L81");
            long var66 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 14;
            $changed$ivx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
               var66,
               0.0F,
               0L,
               0,
               0.0F,
               $composerx,
               6,
               60
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-2048561405);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var83);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$2$0$0(Function1 $onImport, DesktopBrowserCookies.Profile $profile) {
      $onImport.invoke($profile);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$3$0$0(MutableState $pasting$delegate) {
      DesktopSignInDialog$lambda$5($pasting$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Object DesktopSignInDialog$lambda$10$1$4$0$1(List $found, int it) {
      return ((DesktopBrowserCookies.Profile)$found.get(it)).getDatabase().toString();
   }

   @FunctionKeyMeta(key = -1496732419, startOffset = 18637, endOffset = 19472)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$2(
      List $found, String $busy, Function1 $onImport, LazyItemScope $this$items, int index, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(index)433@18935L21,429@18723L727:DesktopAccountUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(index) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1496732419,
               $dirty,
               -1,
               "com.music.bitchord.desktop.DesktopSignInDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:428)"
            );
         }

         DesktopBrowserCookies.Profile profile = (DesktopBrowserCookies.Profile)$found.get(index);
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         boolean var10001 = $busy == null;
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 454199058, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var53 = $composer;
         boolean invalid$iv = $composer.changed($onImport) | $composer.changedInstance(profile);
         int $i$f$cache = 0;
         Object it$iv = var53.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var48 = null;
            Object var47 = null;
            Object var46 = null;
            boolean var45 = var10001;
            Modifier var44 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$3$1 */ = 0;
            Function0 var49 = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$2$0$0;
            var10000 = var44;
            var10001 = var45;
            var10002 = var46;
            var10003 = var47;
            var10004 = var48;
            Object value$iv = var49;
            var53.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var50 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var50, 14, null
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var52 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         androidx.compose.ui.Alignment.Vertical var56 = Alignment.Companion.getCenterVertically();
         Composer var57 = $composer;
         it$iv = 384;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var57, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var56, var57, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var61 = var52;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var57;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var61);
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
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u242_u241 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$3$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 299447705, "C437@19151L72:DesktopAccountUi.kt#crriy5");
         String var37 = profile.getLabel();
         long var38 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var37,
            RowScope.weight$default($this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u242_u241, Modifier.Companion, 1.0F, false, 2, null),
            var38,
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
            262136
         );
         if (Intrinsics.areEqual($busy, profile.getLabel())) {
            $composerx.startReplaceGroup(299602456);
            ComposerKt.sourceInformation($composerx, "439@19313L81");
            long var40 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 14;
            int $i$f$getDpx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               var40,
               0.0F,
               0L,
               0,
               0.0F,
               $composerx,
               6,
               60
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(299710057);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var57);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 73913062, startOffset = 19498, endOffset = 20425)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSignInDialog$lambda$10$1$4$0$3(MutableState $pasting$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C448@19712L18,444@19524L879:DesktopAccountUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               73913062,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopSignInDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAccountUi.kt:444)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         boolean var10001 = false;
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -1983984584, "CC(remember):DesktopAccountUi.kt#9igjgp");
         Composer var48 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var48.rememberedValue();
         int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (it$iv == Composer.Companion.getEmpty()) {
            Object var43 = null;
            Object var42 = null;
            Object var41 = null;
            boolean var40 = false;
            Modifier var39 = var10000;
            int var10/* $VF was: $i$a$-cache-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$4$1 */ = 0;
            Function0 var44 = DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$3$0$0;
            var10000 = var39;
            var10001 = var40;
            var10002 = var41;
            var10003 = var42;
            var10004 = var43;
            Object value$iv = var44;
            var48.updateRememberedValue(value$iv);
            var10005 = value$iv;
         } else {
            var10005 = it$iv;
         }

         Function0 var45 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var45, 15, null
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var47 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         androidx.compose.ui.Alignment.Vertical var51 = Alignment.Companion.getCenterVertically();
         Composer var52 = $composer;
         it$iv = 384;
         var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var52, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var51, var52, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var56 = var47;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var52;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var56);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopSignInDialog_u24lambda_u2410_u241_u244_u240_u243_u241 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$4$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -94125379, "C452@19925L270,458@20224L29,459@20282L95:DesktopAccountUi.kt#crriy5");
         ImageVector $this$dp$ivx = ContentPasteKt.getContentPaste(Rounded.INSTANCE);
         long var33 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 18;
         int $i$f$getDpx = 0;
         Modifier var37 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, null, var37, var33, $composerx, 3504, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 14;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopStrings.INSTANCE.get("d_paste_a_cookie_instead", "Paste a cookie instead"),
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
            $composerx,
            384,
            0,
            262138
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var52);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSignInDialog$lambda$10$1$4$0(
      DesktopBrowserSignIn.Browser $interactiveBrowser,
      MutableState $profiles$delegate,
      String $busy,
      Function1 $onBrowserSignIn,
      Function1 $onImport,
      MutableState $pasting$delegate,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      List var10000 = DesktopSignInDialog$lambda$1($profiles$delegate);
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      List found = var10000;
      if ($interactiveBrowser != null) {
         DesktopBrowserSignIn.Browser browser = $interactiveBrowser;
         int var9/* $VF was: $i$a$-let-DesktopAccountUiKt$DesktopSignInDialog$2$2$5$1$1 */ = 0;
         LazyListScope.item$default(
            $this$LazyColumn,
            "interactive-browser",
            null,
            ComposableLambdaKt.composableLambdaInstance(-478252925, true, DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$0$0),
            2,
            null
         );
      }

      if (found.isEmpty() && $interactiveBrowser == null) {
         LazyListScope.item$default($this$LazyColumn, null, null, ComposableSingletons$DesktopAccountUiKt.INSTANCE.getLambda$235247787$desktopApp(), 3, null);
      }

      LazyListScope.items$default(
         $this$LazyColumn,
         found.size(),
         DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$1,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1496732419, true, DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$2),
         4,
         null
      );
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(73913062, true, DesktopAccountUiKt::DesktopSignInDialog$lambda$10$1$4$0$3),
         3,
         null
      );
      return Unit.INSTANCE;
   }

   private static final List<DesktopBrowserCookies.Profile> DesktopSignInDialog$lambda$1(MutableState<List<DesktopBrowserCookies.Profile>> $profiles$delegate) {
      State $this$getValue$iv = $profiles$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<DesktopBrowserCookies.Profile>)$this$getValue$iv.getValue();
   }

   private static final void DesktopSignInDialog$lambda$2(
      MutableState<List<DesktopBrowserCookies.Profile>> $profiles$delegate, List<DesktopBrowserCookies.Profile> var1
   ) {
      MutableState $this$setValue$iv = $profiles$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopSignInDialog$lambda$4(MutableState<Boolean> $pasting$delegate) {
      State $this$getValue$iv = $pasting$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopSignInDialog$lambda$5(MutableState<Boolean> $pasting$delegate, boolean var1) {
      MutableState $this$setValue$iv = $pasting$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopSignInDialog$lambda$7(MutableState<String> $pasted$delegate) {
      State $this$getValue$iv = $pasted$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopSignInDialog$lambda$8(MutableState<String> $pasted$delegate, String var1) {
      MutableState $this$setValue$iv = $pasted$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopSignInDialog$lambda$11(
      DesktopBrowserSignIn.Browser $interactiveBrowser,
      Function1 $onBrowserSignIn,
      Function1 $onImport,
      Function1 $onPaste,
      String $busy,
      String $error,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopSignInDialog(
         $interactiveBrowser,
         $onBrowserSignIn,
         $onImport,
         $onPaste,
         $busy,
         $error,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }
}
