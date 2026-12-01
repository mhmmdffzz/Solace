package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.AnnotatedString.Builder;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.model.BrowseItem;
import com.music.bitchord.data.model.BrowseType;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.SearchResult.Browse;
import com.music.bitchord.data.model.SearchResult.TopTrack;
import com.music.bitchord.data.model.SearchResult.Track;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a_\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u000eH\u0001¢\u0006\u0002\u0010\u0017\u001a[\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0002\u0010\u001b\u001a\u008d\u0001\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010&\u001a3\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0003¢\u0006\u0002\u0010,\u001a+\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0003¢\u0006\u0002\u0010/\u001a\u0010\u00100\u001a\u0002012\u0006\u0010.\u001a\u00020!H\u0002\u001a\u0018\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u000205H\u0002\u001a\u0018\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u00069²\u0006\n\u0010\u0019\u001a\u00020\u0016X\u008a\u008e\u0002",
   d2 = {
         "SEARCH_FIELD_WIDTH",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "SEARCH_FIELD_HEIGHT",
         "SEARCH_FIELD_TOP",
         "SEARCH_DROPDOWN_TOP",
         "DesktopAppleSearchBarHeight",
         "getDesktopAppleSearchBarHeight",
         "()F",
         "DesktopAppleSearchBar",
         "",
         "query",
         "",
         "onQueryChange",
         "Lkotlin/Function1;",
         "onSubmit",
         "Lkotlin/Function0;",
         "focusRequester",
         "Landroidx/compose/ui/focus/FocusRequester;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "onFocusedChange",
         "",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V",
         "DesktopSearchPill",
         "focused",
         "onFocusChanged",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusRequester;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleSearchTypeahead",
         "terms",
         "",
         "recentTerms",
         "results",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "onTerm",
         "onClearTerms",
         "onPickEntity",
         "onDismiss",
         "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "SearchHintTextRow",
         "term",
         "glyph",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "SearchHintLockupRow",
         "result",
         "(Lcom/music/bitchord/data/model/SearchResult;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopSearchHintFields",
         "Lcom/music/bitchord/desktop/Quad;",
         "desktopSearchHintCaption",
         "credit",
         "type",
         "Lcom/music/bitchord/data/model/BrowseType;",
         "desktopHighlighted",
         "Landroidx/compose/ui/text/AnnotatedString;",
         "text",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAppleSearchUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleSearchUi.kt\ncom/music/bitchord/desktop/DesktopAppleSearchUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,450:1\n1128#2,6:451\n1128#2,6:457\n1128#2,6:527\n1128#2,6:547\n1128#2,6:588\n1128#2,6:594\n1128#2,6:601\n1128#2,6:609\n1128#2,6:656\n1128#2,6:697\n1128#2,6:708\n1128#2,6:755\n70#3:463\n67#3,9:464\n70#3:495\n67#3,9:496\n77#3:536\n77#3:540\n70#3:615\n68#3,8:616\n77#3:650\n70#3:841\n68#3,8:842\n77#3:875\n70#3:939\n66#3,10:940\n77#3:975\n81#4,6:473\n88#4,6:488\n81#4,6:505\n88#4,6:520\n96#4:535\n96#4:539\n81#4,6:564\n88#4,6:579\n81#4,6:624\n88#4,6:639\n96#4:649\n96#4:653\n81#4,6:674\n88#4,6:689\n81#4,6:727\n88#4,6:742\n96#4:752\n96#4:764\n81#4,6:778\n88#4,6:793\n96#4:804\n81#4,6:818\n88#4,6:833\n81#4,6:850\n88#4,6:865\n96#4:874\n81#4,6:887\n88#4,6:902\n96#4:911\n96#4:915\n81#4,6:950\n88#4,6:965\n96#4:974\n391#5,9:479\n400#5:494\n391#5,9:511\n400#5:526\n401#5,2:533\n401#5,2:537\n391#5,9:570\n400#5:585\n391#5,9:630\n400#5:645\n401#5,2:647\n401#5,2:651\n391#5,9:680\n400#5:695\n391#5,9:733\n400#5:748\n401#5,2:750\n401#5,2:762\n391#5,9:784\n400#5:799\n401#5,2:802\n391#5,9:824\n400#5:839\n391#5,9:856\n400#5,3:871\n391#5,9:893\n400#5,3:908\n401#5,2:913\n391#5,9:956\n400#5,3:971\n122#6,6:541\n122#6:553\n122#6:586\n122#6:587\n122#6:607\n122#6:608\n122#6:646\n122#6:655\n122#6:662\n122#6:663\n122#6:704\n127#6:705\n122#6:706\n122#6:715\n122#6:716\n122#6:749\n122#6:766\n122#6:767\n122#6:800\n122#6:801\n122#6:806\n122#6:807\n122#6:840\n122#6:876\n122#6:976\n122#6:977\n122#6:978\n122#6:979\n122#6:980\n99#7:554\n96#7,9:555\n106#7:654\n99#7:717\n96#7,9:718\n106#7:753\n99#7:768\n96#7,9:769\n106#7:805\n99#7:808\n96#7,9:809\n106#7:916\n75#8:600\n87#9:664\n84#9,9:665\n94#9:765\n87#9:877\n84#9,9:878\n94#9:912\n2068#10:696\n2069#10:703\n2068#10:707\n2069#10:714\n2068#10:754\n2069#10:761\n1580#11:917\n1398#11,6:918\n1398#11,6:924\n1398#11,6:930\n85#12:936\n117#12,2:937\n*S KotlinDebug\n*F\n+ 1 DesktopAppleSearchUi.kt\ncom/music/bitchord/desktop/DesktopAppleSearchUiKt\n*L\n128#1:451,6\n130#1:457,6\n139#1:527,6\n171#1:547,6\n188#1:588,6\n189#1:594,6\n203#1:601,6\n224#1:609,6\n269#1:656,6\n291#1:697,6\n299#1:708,6\n326#1:755,6\n131#1:463\n131#1:464,9\n132#1:495\n132#1:496,9\n132#1:536\n131#1:540\n221#1:615\n221#1:616,8\n221#1:650\n374#1:841\n374#1:842,8\n374#1:875\n205#1:939\n205#1:940,10\n205#1:975\n131#1:473,6\n131#1:488,6\n132#1:505,6\n132#1:520,6\n132#1:535\n131#1:539\n161#1:564,6\n161#1:579,6\n221#1:624,6\n221#1:639,6\n221#1:649\n161#1:653\n274#1:674,6\n274#1:689,6\n310#1:727,6\n310#1:742,6\n310#1:752\n274#1:764\n341#1:778,6\n341#1:793,6\n341#1:804\n369#1:818,6\n369#1:833,6\n374#1:850,6\n374#1:865,6\n374#1:874\n381#1:887,6\n381#1:902,6\n381#1:911\n369#1:915\n205#1:950,6\n205#1:965,6\n205#1:974\n131#1:479,9\n131#1:494\n132#1:511,9\n132#1:526\n132#1:533,2\n131#1:537,2\n161#1:570,9\n161#1:585\n221#1:630,9\n221#1:645\n221#1:647,2\n161#1:651,2\n274#1:680,9\n274#1:695\n310#1:733,9\n310#1:748\n310#1:750,2\n274#1:762,2\n341#1:784,9\n341#1:799\n341#1:802,2\n369#1:824,9\n369#1:839\n374#1:856,9\n374#1:871,3\n381#1:893,9\n381#1:908,3\n369#1:913,2\n205#1:956,9\n205#1:971,3\n165#1:541,6\n172#1:553\n179#1:586\n181#1:587\n220#1:607\n222#1:608\n231#1:646\n259#1:655\n279#1:662\n287#1:663\n294#1:704\n295#1:705\n296#1:706\n305#1:715\n310#1:716\n320#1:749\n342#1:766\n343#1:767\n346#1:800\n347#1:801\n370#1:806\n371#1:807\n375#1:840\n380#1:876\n64#1:976\n65#1:977\n68#1:978\n69#1:979\n75#1:980\n161#1:554\n161#1:555,9\n161#1:654\n310#1:717\n310#1:718,9\n310#1:753\n341#1:768\n341#1:769,9\n341#1:805\n369#1:808\n369#1:809,9\n369#1:916\n200#1:600\n274#1:664\n274#1:665,9\n274#1:765\n381#1:877\n381#1:878,9\n381#1:912\n290#1:696\n290#1:703\n298#1:707\n298#1:714\n325#1:754\n325#1:761\n443#1:917\n444#1:918,6\n445#1:924,6\n446#1:930,6\n130#1:936\n130#1:937,2\n*E\n"
)
public final class DesktopAppleSearchUiKt {
   private static final float SEARCH_FIELD_WIDTH;
   private static final float SEARCH_FIELD_HEIGHT;
   private static final float SEARCH_FIELD_TOP;
   private static final float SEARCH_DROPDOWN_TOP;
   private static final float DesktopAppleSearchBarHeight;

   public static final float getDesktopAppleSearchBarHeight() {
      return DesktopAppleSearchBarHeight;
   }

   @FunctionKeyMeta(key = 1447907282, startOffset = 4978, endOffset = 5852)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleSearchBar(
      @NotNull String query,
      @NotNull Function1<? super String, Unit> onQueryChange,
      @NotNull Function0<Unit> onSubmit,
      @NotNull FocusRequester focusRequester,
      @Nullable Modifier modifier,
      @Nullable Function1<? super Boolean, Unit> onFocusedChange,
      @Nullable Composer $composer,
      int $changed,
      int var8
   ) {
      Intrinsics.checkNotNullParameter(query, "query");
      Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
      Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
      Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
      $composer = $composer.startRestartGroup(1447907282);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleSearchBar)N(query,onQueryChange,onSubmit,focusRequester,modifier,onFocusedChange)127@5199L2,129@5226L34,130@5265L585:DesktopAppleSearchUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(query) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onSubmit) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(focusRequester) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onFocusedChange) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 32) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -130498828, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
            Composer modifier$iv = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = modifier$iv.rememberedValue();
            int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var16/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchBar$1 */ = 0;
               Object value$iv = DesktopAppleSearchUiKt::DesktopAppleSearchBar$lambda$0$0;
               modifier$iv.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function1 focused$delegate = (Function1)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onFocusedChange = focused$delegate;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1447907282, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleSearchBar (DesktopAppleSearchUi.kt:128)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -130497932, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer var85 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var85.rememberedValue();
         int var94/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var98;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchBar$focused$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var85.updateRememberedValue(value$iv);
            var98 = value$iv;
         } else {
            var98 = it$iv;
         }

         MutableState var83 = (MutableState)var98;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState focused$delegate = var83;
         Modifier var84 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), DesktopAppleSearchBarHeight);
         Composer var90 = $composer;
         it$iv = 0;
         var94/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var90, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$iv);
         Modifier modifier$iv$iv = var84;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var90;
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopAppleSearchBar_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$DesktopAppleSearchBar$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 718438003, "C131@5340L504:DesktopAppleSearchUi.kt#crriy5");
         Modifier modifier$iv = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
               PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  $this$DesktopAppleSearchBar_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopCenter()),
                  0.0F,
                  SEARCH_FIELD_TOP,
                  0.0F,
                  0.0F,
                  13,
                  null
               ),
               0.0F,
               SEARCH_FIELD_WIDTH,
               1,
               null
            ),
            0.0F,
            1,
            null
         );
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = modifier$iv;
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
         int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$DesktopAppleSearchBar_u24lambda_u244_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$DesktopAppleSearchBar$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1116775809, "C138@5727L92,132@5476L358:DesktopAppleSearchUi.kt#crriy5");
         String var99 = query;
         Function1 var10001 = onQueryChange;
         Function0 var10002 = onSubmit;
         FocusRequester var10003 = focusRequester;
         boolean var10004 = DesktopAppleSearchBar$lambda$2(focused$delegate);
         ComposerKt.sourceInformationMarkerStart($composerxx, -1975679910, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer $this$cache$iv = $composerxx;
         boolean invalid$ivx = ($dirty & 458752) == 131072;
         int $i$f$cachex = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10005;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10005 = it$ivx;
         } else {
            boolean var72 = var10004;
            FocusRequester var73 = focusRequester;
            Function0 var74 = onSubmit;
            Function1 var75 = onQueryChange;
            String var76 = query;
            int var77/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchBar$2$1$1 */ = 0;
            Function1 var78 = DesktopAppleSearchUiKt::DesktopAppleSearchBar$lambda$4$0$0$0;
            var99 = var76;
            var10001 = var75;
            var10002 = var74;
            var10003 = var73;
            var10004 = var72;
            Object value$iv = var78;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function1 var80 = (Function1)var10005;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSearchPill(var99, var10001, var10002, var10003, var10004, var80, $composerxx, 14 & $dirty | 112 & $dirty | 896 & $dirty | 7168 & $dirty);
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
         ComposerKt.sourceInformationMarkerEnd(var90);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var100 = $composer.endRestartGroup();
      if (var100 != null) {
         var100.updateScope(DesktopAppleSearchUiKt::DesktopAppleSearchBar$lambda$5);
      }
   }

   @FunctionKeyMeta(key = -588781457, startOffset = 5981, endOffset = 9641)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopSearchPill(
      String query,
      Function1<? super String, Unit> onQueryChange,
      final Function0<Unit> onSubmit,
      FocusRequester focusRequester,
      boolean focused,
      Function1<? super Boolean, Unit> onFocusChanged,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-588781457);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopSearchPill)N(query,onQueryChange,onSubmit,focusRequester,focused,onFocusChanged)170@6949L33,160@6437L3202:DesktopAppleSearchUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(query) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onSubmit) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(focusRequester) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(focused) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onFocusChanged) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-588781457, $dirty, -1, "com.music.bitchord.desktop.DesktopSearchPill (DesktopAppleSearchUi.kt:156)");
         }

         Modifier var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), SEARCH_FIELD_HEIGHT),
               RoundedCornerShapeKt.getCircleShape()
            ),
            ColorKt.Color(4280229663L),
            null,
            2,
            null
         );
         float var10001;
         if (focused) {
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            double $this$dp$iv = 0.5;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$iv);
         }

         var10000 = BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
            var10000,
            var10001,
            focused
               ? DesktopAccentKt.getDesktopAccent()
               : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
               ),
            RoundedCornerShapeKt.getCircleShape()
         );
         boolean var187 = false;
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1116733904, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer var105 = $composer;
         boolean invalid$iv = ($dirty & 7168) == 2048;
         int $i$f$cache = 0;
         Object it$iv = var105.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var89 = null;
            Object var88 = null;
            Object var87 = null;
            boolean var86 = false;
            Modifier var85 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopSearchPill$1 */ = 0;
            Function0 var90 = DesktopAppleSearchUiKt::DesktopSearchPill$lambda$0$0;
            var10000 = var85;
            var187 = var86;
            var10002 = var87;
            var10003 = var88;
            var10004 = var89;
            Object value$iv = var90;
            var105.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var101 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var10000, var187, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var101, 15, null
         );
         int $this$dp$iv = 11;
         int $i$f$getDp = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         int $this$dp$ivx = 11;
         int $i$f$getDpx = 0;
         Modifier var104 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, var10001, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 10, null
         );
         Vertical var110 = Alignment.Companion.getCenterVertically();
         Composer var111 = $composer;
         it$iv = 384;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var111, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var110, var111, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var115 = var104;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var111;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var115);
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
         RowScope $this$DesktopSearchPill_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-DesktopAppleSearchUiKt$DesktopSearchPill$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -21782408,
            "C174@7105L207,180@7321L28,187@7584L32,188@7652L261,199@8175L7,202@8420L14,203@8465L540,181@7358L1658:DesktopAppleSearchUi.kt#crriy5"
         );
         ImageVector modifier$iv = BitChordIcons.INSTANCE.getSearch();
         long var38 = focused ? DesktopAccentKt.getDesktopAccent() : DesktopAppleArtistUiKt.getDesktopAppleSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         Modifier $composer$ivx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$iv, null, $composer$ivx, var38, $composerx, 432, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 8;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         var10000 = FocusRequesterModifierKt.focusRequester(
            RowScope.weight$default($this$DesktopSearchPill_u24lambda_u241, Modifier.Companion, 1.0F, false, 2, null), focusRequester
         );
         ComposerKt.sourceInformationMarkerStart($composerx, 1523330827, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer propagateMinConstraints$iv = $composerx;
         boolean invalid$ivx = ($dirty & 458752) == 131072;
         $this$dp$ivxx = 0;
         $i$f$getDpxx = (int)propagateMinConstraints$iv.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var190;
         if (!invalid$ivx && $i$f$getDpxx != Composer.Companion.getEmpty()) {
            var190 = $i$f$getDpxx;
         } else {
            Modifier var46 = var10000;
            int var47/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopSearchPill$2$1 */ = 0;
            var190 = DesktopAppleSearchUiKt::DesktopSearchPill$lambda$1$0$0;
            var10000 = var46;
            Object value$iv = var190;
            propagateMinConstraints$iv.updateRememberedValue(value$iv);
            var190 = (Function1)value$iv;
         }

         Function1 var140 = var190;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var10000 = FocusChangedModifierKt.onFocusChanged(var10000, var140);
         ComposerKt.sourceInformationMarkerStart($composerx, 1523333232, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         propagateMinConstraints$iv = $composerx;
         boolean invalid$ivxx = ($dirty & 896) == 256;
         $this$dp$ivxx = 0;
         $i$f$getDpxx = (int)propagateMinConstraints$iv.rememberedValue();
         var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivxx && $i$f$getDpxx != Composer.Companion.getEmpty()) {
            var190 = $i$f$getDpxx;
         } else {
            Modifier var157 = var10000;
            int var159/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopSearchPill$2$2 */ = 0;
            var190 = new Function1<KeyEvent, Boolean>() {
               public final Boolean invoke_ZmokQxo/* $VF was: invoke-ZmokQxo */(Object event) {
                  Intrinsics.checkNotNullParameter(event, "event");
                  boolean var10000x;
                  if (KeyEventType.equals_impl0/* $VF was: equals-impl0 */(
                        KeyEvent_desktopKt.getType_ZmokQxo/* $VF was: getType-ZmokQxo */(event),
                        KeyEventType.Companion.getKeyDown_CS__XNY/* $VF was: getKeyDown-CS__XNY */()
                     )
                     && Key.equals_impl0/* $VF was: equals-impl0 */(
                        KeyEvent_desktopKt.getKey_ZmokQxo/* $VF was: getKey-ZmokQxo */(event), Key.Companion.getEnter_EK5gGoQ/* $VF was: getEnter-EK5gGoQ */()
                     )) {
                     onSubmit.invoke();
                     var10000x = true;
                  } else {
                     var10000x = false;
                  }

                  return var10000x;
               }
            };
            var10000 = var157;
            Object value$iv = var190;
            propagateMinConstraints$iv.updateRememberedValue(value$iv);
            var190 = (Function1)value$iv;
         }

         Function1 var141 = var190;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var117 = KeyInputModifierKt.onPreviewKeyEvent(var10000, var141);
         CompositionLocal var136 = TextKt.getLocalTextStyle();
         Composer var124 = $composerx;
         $i$f$getDpxx = 0;
         var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var124, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var160 = var124.consume(var136);
         ComposerKt.sourceInformationMarkerEnd(var124);
         TextStyle var148 = (TextStyle)var160;
         long var49 = TextUnitKt.getSp(13);
         long var51 = DesktopAppleArtistUiKt.getDesktopAppleText();
         TextStyle var142 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var148,
            var51,
            var49,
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
            16777212,
            null
         );
         SolidColor var149 = new SolidColor(DesktopAccentKt.getDesktopAccent(), null);
         KeyboardOptions var137 = new KeyboardOptions(
            0, null, 0, ImeAction.Companion.getSearch_eUduSuo/* $VF was: getSearch-eUduSuo */(), null, null, null, 119, null
         );
         Modifier var181 = null;
         boolean var193 = null;
         var10002 = null;
         var10003 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 1523357561, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer var154 = $composerx;
         boolean invalid$ivxxx = ($dirty & 896) == 256;
         int $i$f$cachex = 0;
         Object it$ivx = var154.rememberedValue();
         int var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxxx && it$ivx != Composer.Companion.getEmpty()) {
            var10004 = it$ivx;
         } else {
            Object var55 = null;
            Object var56 = null;
            Object var57 = null;
            Object var58 = null;
            int var60/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopSearchPill$2$3 */ = 0;
            Function1 var61 = DesktopAppleSearchUiKt::DesktopSearchPill$lambda$1$2$0;
            var181 = (Modifier)var58;
            var193 = (boolean)var57;
            var10002 = var56;
            var10003 = var55;
            Object value$iv = var61;
            var154.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function1 var131 = (Function1)var10004;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Object var91 = null;
         byte var92 = 47;
         Object var93 = null;
         Function1 var94 = var131;
         Object var95 = var10003;
         Object var96 = var10002;
         Object var97 = var193;
         Object var98 = var181;
         KeyboardActions var125 = new KeyboardActions(
            (Function1)var98, (Function1)var97, (Function1)var96, (Function1)var95, var94, (Function1)var93, var92, (DefaultConstructorMarker)var91
         );
         BasicTextFieldKt.BasicTextField(
            query,
            onQueryChange,
            var117,
            false,
            false,
            var142,
            var137,
            var125,
            true,
            0,
            0,
            null,
            null,
            null,
            var149,
            ComposableLambdaKt.rememberComposableLambda(39935086, true, DesktopAppleSearchUiKt::DesktopSearchPill$lambda$1$3, $composerx, 54),
            $composerx,
            102236160 | 14 & $dirty | 112 & $dirty,
            196608,
            15896
         );
         if (!StringsKt.isBlank(query)) {
            $composerx.startReplaceGroup(-19914225);
            ComposerKt.sourceInformation($composerx, "219@9063L28,223@9260L21,220@9104L519");
            var181 = Modifier.Companion;
            int $this$dp$ivxxxx = 8;
            $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var181, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
            );
            var181 = Modifier.Companion;
            int $this$dp$ivxxxxx = 16;
            $i$f$getDpxxx = 0;
            var181 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var181, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            var193 = false;
            var10002 = null;
            var10003 = null;
            var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 1523384448, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
            Composer var145 = $composerx;
            boolean invalid$ivxxxx = ($dirty & 112) == 32;
            int $i$f$cachexx = 0;
            Object it$ivxx = var145.rememberedValue();
            $i$f$getDpxx = 0;
            if (!invalid$ivxxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var10005 = it$ivxx;
            } else {
               Object var170 = null;
               Object var171 = null;
               Object var172 = null;
               boolean var59 = false;
               Modifier var158 = var181;
               var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Function0 var169 = DesktopAppleSearchUiKt::DesktopSearchPill$lambda$1$4$0;
               var181 = var158;
               var193 = var59;
               var10002 = var172;
               var10003 = var171;
               var10004 = var170;
               Object value$iv = var169;
               var145.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var120 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var121 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var181, var193, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var120, 15, null
            );
            Alignment var146 = Alignment.Companion.getCenter();
            Composer var139 = $composerx;
            it$ivxx = 48;
            $i$f$getDpxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var139, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var146, propagateMinConstraints$ivx);
            Modifier var163 = var121;
            MeasurePolicy var166 = measurePolicy$ivx;
            it$ivx = var139;
            var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 112 & it$ivxx << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               (Composer)it$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)it$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = it$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier((Composer)it$ivx, var163);
            Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivx = (Composer)it$ivx;
            int $changed$iv$iv$ivx = 6 | 896 & var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ << 6;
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
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var166, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var73/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$ivxx >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$DesktopSearchPill_u24lambda_u241_u245 = BoxScopeInstance.INSTANCE;
            int var77/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$DesktopSearchPill$2$6 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -816403032, "C226@9368L241:DesktopAppleSearchUi.kt#crriy5");
            ImageVector var78 = BitChordIcons.INSTANCE.getClose();
            String var79 = DesktopStrings.INSTANCE.get("clear", "Clear");
            long var80 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var181 = Modifier.Companion;
            int $this$dp$ivxxxxxx = 8;
            int $i$f$getDpxxxx = 0;
            Modifier var84 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var181, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var78, var79, var84, var80, $composerxx, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
            ComposerKt.sourceInformationMarkerEnd(var139);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-19353001);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var111);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var186 = $composer.endRestartGroup();
      if (var186 != null) {
         var186.updateScope(DesktopAppleSearchUiKt::DesktopSearchPill$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -574702920, startOffset = 10172, endOffset = 13801)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleSearchTypeahead(
      @NotNull String query,
      @NotNull List<String> terms,
      @NotNull List<String> recentTerms,
      @NotNull List<? extends SearchResult> results,
      @NotNull Function1<? super String, Unit> onTerm,
      @NotNull Function0<Unit> onClearTerms,
      @NotNull Function1<? super SearchResult, Unit> onPickEntity,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var11
   ) {
      Intrinsics.checkNotNullParameter(query, "query");
      Intrinsics.checkNotNullParameter(terms, "terms");
      Intrinsics.checkNotNullParameter(recentTerms, "recentTerms");
      Intrinsics.checkNotNullParameter(results, "results");
      Intrinsics.checkNotNullParameter(onTerm, "onTerm");
      Intrinsics.checkNotNullParameter(onClearTerms, "onClearTerms");
      Intrinsics.checkNotNullParameter(onPickEntity, "onPickEntity");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-574702920);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleSearchTypeahead)N(query,terms,recentTerms,results,onTerm,onClearTerms,onPickEntity,onDismiss,modifier)268@10985L39,261@10618L500,284@11621L23,285@11673L21,273@11123L2676:DesktopAppleSearchUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(query) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(terms) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(recentTerms) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(results) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onTerm) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClearTerms) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onPickEntity) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 8388608 : 4194304;
      }

      if ((var11 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(modifier) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if ((var11 & 256) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-574702920, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleSearchTypeahead (DesktopAppleSearchUi.kt:257)");
         }

         int $this$dp$iv = 9;
         int $i$f$getDp = 0;
         RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         boolean typing = !StringsKt.isBlank(query);
         List shownTerms = typing ? terms : recentTerms;
         Modifier var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), 0.0F, DesktopAppleSearchBarHeight, 0.0F, 0.0F, 13, null
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1761301119, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
         Composer verticalArrangement$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = verticalArrangement$iv.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var195;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var89 = var10000;
            int var22/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$1 */ = 0;
            var195 = InteractionSourceKt.MutableInteractionSource();
            var10000 = var89;
            Object value$iv = var195;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var195 = (MutableInteractionSource)value$iv;
         } else {
            var195 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource modifier$iv = var195;
         ComposerKt.sourceInformationMarkerEnd($composer);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(var10000, modifier$iv, null, false, null, null, onDismiss, 28, null),
            $composer,
            0
         );
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(
               SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(modifier, 0.0F, SEARCH_FIELD_WIDTH, 1, null), 0.0F, 1, null
            ),
            0.0F,
            SEARCH_DROPDOWN_TOP,
            0.0F,
            0.0F,
            13,
            null
         );
         int $this$dp$ivx = 576;
         int $i$f$getDpx = 0;
         var10000 = ScrollKt.verticalScroll$default(
            DesktopAppKt.desktopMenuGlass(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
                        var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
                     ),
                     shape
                  ),
                  DesktopSurfacesKt.getDesktopCardFill(),
                  null,
                  2,
                  null
               ),
               shape,
               $composer,
               0
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         int $this$dp$ivxx = 6;
         int $i$f$getDpxx = 0;
         Modifier var95 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 1, null
         );
         Composer var100 = $composer;
         it$iv = 0;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var100, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var100, 14 & it$iv >> 3 | 112 & it$iv >> 3
         );
         Modifier modifier$iv$iv = var95;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var100;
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
         int var36/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var39/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopAppleSearchTypeahead_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Column-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -425178725, "C:DesktopAppleSearchUi.kt#crriy5");
         if (typing) {
            $composerx.startReplaceGroup(-425210873);
            ComposerKt.sourceInformation($composerx, "*298@12335L24,298@12273L87");
            $composerx.startReplaceGroup(-1260642139);
            ComposerKt.sourceInformation($composerx, "*290@11908L16,290@11822L103");
            Iterable $this$forEach$iv = shownTerms;
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               String term = (String)element$iv;
               int var138/* $VF was: $i$a$-forEach-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$1 */ = 0;
               String var189 = term;
               String var200 = query;
               ImageVector var202 = BitChordIcons.INSTANCE.getSearch();
               ComposerKt.sourceInformationMarkerStart($composerx, -1682248215, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
               Composer var141 = $composerx;
               boolean invalid$ivx = ($dirty & 57344) == 16384 | $composer.changed(term);
               int $i$f$cachex = 0;
               Object it$ivx = var141.rememberedValue();
               int var153/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Object var205;
               if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                  var205 = it$ivx;
               } else {
                  ImageVector var156 = var202;
                  String var159 = query;
                  String var162 = term;
                  int var165/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$1$1 */ = 0;
                  Function0 var168 = DesktopAppleSearchUiKt::DesktopAppleSearchTypeahead$lambda$1$0$0$0;
                  var189 = var162;
                  var200 = var159;
                  var202 = var156;
                  Object value$iv = var168;
                  var141.updateRememberedValue(value$iv);
                  var205 = value$iv;
               }

               Function0 var174 = (Function0)var205;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               SearchHintTextRow(var189, var200, var202, var174, $composerx, 112 & $dirty << 3);
            }

            $composerx.endReplaceGroup();
            if (!shownTerms.isEmpty() && !results.isEmpty()) {
               $composerx.startReplaceGroup(-424983519);
               ComposerKt.sourceInformation($composerx, "293@12023L29,294@12069L87,295@12173L29");
               var10000 = Modifier.Companion;
               int $this$dp$ivxxx = 6;
               $i$f$forEach = 0;
               SpacerKt.Spacer(
                  SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
                  $composerx,
                  6
               );
               var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               double $this$dp$ivxxxx = 0.5;
               int $i$f$getDpxxx = 0;
               BoxKt.Box(
                  BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                     SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxxx)),
                     Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
                     ),
                     null,
                     2,
                     null
                  ),
                  $composerx,
                  6
               );
               var10000 = Modifier.Companion;
               int $this$dp$ivxxxxx = 6;
               $i$f$forEach = 0;
               SpacerKt.Spacer(
                  SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)),
                  $composerx,
                  6
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-424780748);
               $composerx.endReplaceGroup();
            }

            $this$forEach$iv = results;
            $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               SearchResult result = (SearchResult)element$iv;
               int var139/* $VF was: $i$a$-forEach-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$2 */ = 0;
               SearchResult var193 = result;
               String var201 = query;
               ComposerKt.sourceInformationMarkerStart($composerx, -4625860, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
               Composer var142 = $composerx;
               boolean invalid$ivx = ($dirty & 3670016) == 1048576 | $composer.changedInstance(result);
               int $i$f$cachex = 0;
               Object it$ivx = var142.rememberedValue();
               int var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Object var203;
               if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                  var203 = it$ivx;
               } else {
                  String var157 = query;
                  SearchResult var160 = result;
                  int var163/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$2$1 */ = 0;
                  Function0 var166 = DesktopAppleSearchUiKt::DesktopAppleSearchTypeahead$lambda$1$1$0$0;
                  var193 = var160;
                  var201 = var157;
                  Object value$iv = var166;
                  var142.updateRememberedValue(value$iv);
                  var203 = value$iv;
               }

               Function0 var172 = (Function0)var203;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               SearchHintLockupRow(var193, var201, var172, $composerx, 112 & $dirty << 3);
            }

            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-424564647);
            ComposerKt.sourceInformation($composerx, "");
            if (shownTerms.isEmpty()) {
               $composerx.startReplaceGroup(-424541800);
               ComposerKt.sourceInformation($composerx, "302@12448L284");
               String $this$forEach$iv = DesktopStrings.INSTANCE.get("d_no_recent_searches", "No recent searches");
               var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               int $this$dp$ivxxx = 12;
               int $i$f$getDpxxx = 0;
               float var196 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
               $this$dp$ivxxx = 8;
               $i$f$getDpxxx = 0;
               Modifier $i$f$forEach = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
                  var10000, var196, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
               );
               long var64 = TextUnitKt.getSp(13);
               long var66 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  $this$forEach$iv,
                  $i$f$forEach,
                  var66,
                  null,
                  var64,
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
                  25008,
                  0,
                  262120
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-424217075);
               ComposerKt.sourceInformation($composerx, "309@12770L816,*325@13734L16,325@13652L99");
               var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               int $this$dp$ivxxx = 12;
               int $i$f$getDpxxx = 0;
               float var197 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
               $this$dp$ivxxx = 8;
               $i$f$getDpxxx = 0;
               float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
               $this$dp$ivxxx = 2;
               $i$f$getDpxxx = 0;
               Modifier var108 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10000, var197, 0.0F, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 2, null
               );
               Vertical var124 = Alignment.Companion.getCenterVertically();
               Composer var130 = $composerx;
               int $changed$ivx = 390;
               int $i$f$Row = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var130, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
               );
               Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
               MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
                  horizontalArrangement$iv, var124, var130, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
               );
               Modifier invalid$ivx = var108;
               MeasurePolicy $i$f$cachex = measurePolicy$ivx;
               Composer it$ivx = var130;
               int var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 112 & $changed$ivx << 3;
               int $i$f$Layoutx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  it$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(it$ivx, 0));
               CompositionLocalMap localMap$iv$ivx = it$ivx.getCurrentCompositionLocalMap();
               Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(it$ivx, invalid$ivx);
               Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
               Composer value$iv = it$ivx;
               int $changed$iv$iv$ivx = 6 | 896 & var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 6;
               int $i$f$ReusableComposeNodex = 0;
               ComposerKt.sourceInformationMarkerStart(
                  value$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
               );
               if (!(value$iv.getApplier() instanceof Applier)) {
                  ComposablesKt.invalidApplier();
               }

               value$iv.startReusableNode();
               if (value$iv.getInserting()) {
                  value$iv.createNode(factory$iv$iv$ivx);
               } else {
                  value$iv.useNode();
               }

               Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(value$iv);
               int var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
               Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$cachex, ComposeUiNode.Companion.getSetMeasurePolicy());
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
               Composer $composer$ivx = value$iv;
               int var73/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
               int $changedxx = 6 | 112 & $changed$ivx >> 6;
               Composer $composerxx = $composer$ivx;
               RowScope $this$DesktopAppleSearchTypeahead_u24lambda_u241_u242 = RowScopeInstance.INSTANCE;
               int var77/* $VF was: $i$a$-Row-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$3 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerxx, 770554176, "C310@12919L311,317@13251L317:DesktopAppleSearchUi.kt#crriy5");
               String var78 = DesktopStrings.INSTANCE.get("d_recently_searched", "Recently searched");
               Modifier var79 = RowScope.weight$default($this$DesktopAppleSearchTypeahead_u24lambda_u241_u242, Modifier.Companion, 1.0F, false, 2, null);
               long var80 = TextUnitKt.getSp(11);
               FontWeight var82 = FontWeight.Companion.getSemiBold();
               long var83 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var78, var79, var83, null, var80, null, var82, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxx, 1597824, 0, 262056
               );
               var78 = DesktopStrings.INSTANCE.get("clear", "Clear");
               var10000 = Modifier.Companion;
               int $this$dp$ivxxxx = 6;
               int $i$f$getDpxxxx = 0;
               var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
                  ClipKt.clip(
                     var10000,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)
                     )
                  ),
                  false,
                  null,
                  null,
                  null,
                  onClearTerms,
                  15,
                  null
               );
               $this$dp$ivxxxx = 6;
               $i$f$getDpxxxx = 0;
               float var198 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx);
               $this$dp$ivxxxx = 2;
               $i$f$getDpxxxx = 0;
               var79 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
                  var10000, var198, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)
               );
               var80 = TextUnitKt.getSp(11);
               long var87 = DesktopAccentKt.getDesktopAccent();
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var78, var79, var87, null, var80, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxx, 24576, 0, 262120
               );
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivx);
               value$iv.endNode();
               ComposerKt.sourceInformationMarkerEnd(value$iv);
               ComposerKt.sourceInformationMarkerEnd(it$ivx);
               ComposerKt.sourceInformationMarkerEnd(var130);
               Iterable $this$forEach$iv = shownTerms;
               $i$f$getDpxxx = 0;

               for (Object element$iv : $this$forEach$iv) {
                  String term = (String)element$iv;
                  $i$f$Row = 0;
                  String var188 = term;
                  String var199 = "";
                  ImageVector var10002 = BitChordIcons.INSTANCE.getClock();
                  ComposerKt.sourceInformationMarkerStart($composerx, 538099158, "CC(remember):DesktopAppleSearchUi.kt#9igjgp");
                  Composer var140 = $composerx;
                  boolean invalid$ivxx = ($dirty & 57344) == 16384 | $composer.changed(term);
                  int $i$f$cachexx = 0;
                  Object it$ivxx = var140.rememberedValue();
                  var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
                  Object var204;
                  if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
                     var204 = it$ivxx;
                  } else {
                     ImageVector var155 = var10002;
                     String var158 = "";
                     String var161 = term;
                     int var164/* $VF was: $i$a$-cache-DesktopAppleSearchUiKt$DesktopAppleSearchTypeahead$2$4$1 */ = 0;
                     factory$iv$iv$ivx = DesktopAppleSearchUiKt::DesktopAppleSearchTypeahead$lambda$1$3$0$0;
                     var188 = var161;
                     var199 = var158;
                     var10002 = var155;
                     Object value$ivx = factory$iv$iv$ivx;
                     var140.updateRememberedValue(value$ivx);
                     var204 = value$ivx;
                  }

                  Function0 var173 = (Function0)var204;
                  ComposerKt.sourceInformationMarkerEnd($composerx);
                  SearchHintTextRow(var188, var199, var10002, var173, $composerx, 48);
               }

               $composerx.endReplaceGroup();
            }

            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var100);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var194 = $composer.endRestartGroup();
      if (var194 != null) {
         var194.updateScope(DesktopAppleSearchUiKt::DesktopAppleSearchTypeahead$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -860155085, startOffset = 13920, endOffset = 14633)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SearchHintTextRow(String term, String query, ImageVector glyph, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-860155085);
      ComposerKt.sourceInformation($composer, "C(SearchHintTextRow)N(term,query,glyph,onClick)341@14088L46,340@14037L594:DesktopAppleSearchUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(term) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(query) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(glyph) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-860155085, $dirty, -1, "com.music.bitchord.desktop.SearchHintTextRow (DesktopAppleSearchUi.kt:339)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.1F, $composer, 438, 0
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
         Modifier var50 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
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
         Modifier modifier$iv$iv = var50;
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
         RowScope $this$SearchHintTextRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopAppleSearchUiKt$SearchHintTextRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 77869849, "C345@14278L101,346@14388L28,347@14425L200:DesktopAppleSearchUi.kt#crriy5");
         long var35 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 14;
         int $i$f$getDpx = 0;
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(glyph, null, var39, var35, $composerx, 3504 | 14 & $dirty >> 6, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         AnnotatedString var54 = desktopHighlighted(term, query);
         long var42 = TextUnitKt.getSp(13);
         long var44 = DesktopAppleArtistUiKt.getDesktopAppleText();
         int var46 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Z58ophY/* $VF was: Text-Z58ophY */(
            var54, null, var44, null, var42, null, null, null, 0L, null, null, 0L, var46, false, 1, 0, null, null, null, $composerx, 24960, 24960, 503786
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
         var59.updateScope(DesktopAppleSearchUiKt::SearchHintTextRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1293840814, startOffset = 14855, endOffset = 16130)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SearchHintLockupRow(SearchResult result, String query, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1293840814);
      ComposerKt.sourceInformation($composer, "C(SearchHintLockupRow)N(result,query,onClick)369@15082L46,368@15031L1097:DesktopAppleSearchUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(result) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(query) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1293840814, $dirty, -1, "com.music.bitchord.desktop.SearchHintLockupRow (DesktopAppleSearchUi.kt:366)");
         }

         Quad var6 = desktopSearchHintFields(result);
         String title = var6.component1();
         String credit = var6.component2();
         String artwork = var6.component3();
         BrowseType type = var6.component4();
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 61;
         int $i$f$getDp = 0;
         var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 5;
         $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.1F, $composer, 438, 0
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var76 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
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
         RowScope $this$SearchHintLockupRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Row-DesktopAppleSearchUiKt$SearchHintLockupRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 330366626, "C373@15271L278,379@15558L29,380@15596L526:DesktopAppleSearchUi.kt#crriy5");
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 46;
         int $i$f$getDpx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         RoundedCornerShape var10001;
         if (type == BrowseType.ARTIST) {
            var10001 = RoundedCornerShapeKt.getCircleShape();
         } else {
            $this$dp$ivx = 2;
            $i$f$getDpx = 0;
            var10001 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         Modifier var81 = ClipKt.clip(var10000, var10001);
         Alignment var85 = Alignment.Companion.getCenter();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var85, propagateMinConstraints$iv);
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
         BoxScope $this$SearchHintLockupRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$SearchHintLockupRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1694647570, "C:DesktopAppleSearchUi.kt#crriy5");
         if (artwork != null) {
            $composerxx.startReplaceGroup(-331760064);
            ComposerKt.sourceInformation($composerxx, "377@15483L56");
            DesktopArtworkKt.DesktopArtwork(artwork, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, 92, $composerxx, 24624, 12);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1694573574);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$ivx = 10;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var83 = RowScope.weight$default($this$SearchHintLockupRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         $composer$ivxx = $composerx;
         $changed$ivxx = 0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         modifier$iv$ivx = var83;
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
         ColumnScope $this$SearchHintLockupRow_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
         var66/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$SearchHintLockupRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 2110452593, "C381@15638L225,388@15876L236:DesktopAppleSearchUi.kt#crriy5");
         AnnotatedString var67 = desktopHighlighted(title, query);
         long var68 = TextUnitKt.getSp(13);
         long var70 = DesktopAppleArtistUiKt.getDesktopAppleText();
         int var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Z58ophY/* $VF was: Text-Z58ophY */(
            var67, null, var70, null, var68, null, null, null, 0L, null, null, 0L, var72, false, 1, 0, null, null, null, $composerxx, 24960, 24960, 503786
         );
         String var114 = desktopSearchHintCaption(credit, type);
         var68 = TextUnitKt.getSp(12);
         var70 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
         var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var114, null, var70, null, var68, null, null, null, 0L, null, null, 0L, var72, false, 1, 0, null, null, $composerxx, 24960, 24960, 241642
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

      ScopeUpdateScope var123 = $composer.endRestartGroup();
      if (var123 != null) {
         var123.updateScope(DesktopAppleSearchUiKt::SearchHintLockupRow$lambda$1);
      }
   }

   private static final Quad desktopSearchHintFields(SearchResult result) {
      SearchResult var1 = result;
      Quad var10000;
      if (var1 instanceof TopTrack) {
         var10000 = new Quad(
            ((TopTrack)result).getSong().getTitle(), ((TopTrack)result).getSong().getArtist(), ((TopTrack)result).getSong().getThumbnailUrl(), BrowseType.OTHER
         );
      } else if (var1 instanceof Track) {
         var10000 = new Quad(
            ((Track)result).getSong().getTitle(), ((Track)result).getSong().getArtist(), ((Track)result).getSong().getThumbnailUrl(), BrowseType.OTHER
         );
      } else {
         if (!(var1 instanceof Browse)) {
            throw new NoWhenBranchMatchedException();
         }

         BrowseItem item = ((Browse)result).getItem();
         var10000 = new Quad(item.getTitle(), item.getType() == BrowseType.ARTIST ? "" : item.getSubtitle(), item.getThumbnailUrl(), item.getType());
      }

      return var10000;
   }

   private static final String desktopSearchHintCaption(String credit, BrowseType type) {
      String kind = switch (type) {
         case ARTIST -> DesktopStrings.INSTANCE.get("artist", "Artist");
         case ALBUM -> DesktopStrings.INSTANCE.get("d_album", "Album");
         case PLAYLIST -> DesktopStrings.INSTANCE.get("d_playlist", "Playlist");
         default -> DesktopStrings.INSTANCE.get("d_song", "Song");
      };
      return StringsKt.isBlank(credit) ? kind : kind + " · " + credit;
   }

   private static final AnnotatedString desktopHighlighted(String text, String term) {
      if (StringsKt.isBlank(term)) {
         return new AnnotatedString(text, null, 2, null);
      }

      int at = StringsKt.indexOf$default(text, term, 0, true, 2, null);
      if (at < 0) {
         return new AnnotatedString(text, null, 2, null);
      }

      int $i$f$buildAnnotatedString = 0;
      Builder var4 = new Builder(0, 1, null);
      Builder $this$desktopHighlighted_u24lambda_u240 = var4;
      int var6/* $VF was: $i$a$-buildAnnotatedString-DesktopAppleSearchUiKt$desktopHighlighted$1 */ = 0;
      Builder $this$withStyle$iv = $this$desktopHighlighted_u24lambda_u240;
      SpanStyle style$iv = new SpanStyle(
         0L, 0L, FontWeight.Companion.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null
      );
      int $i$f$withStyle = 0;
      int index$iv = $this$withStyle$iv.pushStyle(style$iv);

      try {
         Builder $this$desktopHighlighted_u24lambda_u240_u240 = $this$withStyle$iv;
         int var12/* $VF was: $i$a$-withStyle-DesktopAppleSearchUiKt$desktopHighlighted$1$1 */ = 0;
         String var10001 = text.substring(0, at);
         Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
         $this$desktopHighlighted_u24lambda_u240_u240.append(var10001);
         Unit var13 = Unit.INSTANCE;
      } finally {
         $this$withStyle$iv.pop(index$iv);
      }

      $this$withStyle$iv = $this$desktopHighlighted_u24lambda_u240;
      style$iv = new SpanStyle(0L, 0L, FontWeight.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null);
      boolean var31 = false;
      index$iv = $this$withStyle$iv.pushStyle(style$iv);

      try {
         Builder $this$desktopHighlighted_u24lambda_u240_u241 = $this$withStyle$iv;
         int var37/* $VF was: $i$a$-withStyle-DesktopAppleSearchUiKt$desktopHighlighted$1$2 */ = 0;
         String var41 = text.substring(at, at + term.length());
         Intrinsics.checkNotNullExpressionValue(var41, "substring(...)");
         $this$desktopHighlighted_u24lambda_u240_u241.append(var41);
         Unit var39 = Unit.INSTANCE;
      } finally {
         $this$withStyle$iv.pop(index$iv);
      }

      $this$withStyle$iv = $this$desktopHighlighted_u24lambda_u240;
      style$iv = new SpanStyle(0L, 0L, FontWeight.Companion.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null);
      var31 = false;
      index$iv = $this$withStyle$iv.pushStyle(style$iv);

      try {
         Builder $this$desktopHighlighted_u24lambda_u240_u242 = $this$withStyle$iv;
         int var38/* $VF was: $i$a$-withStyle-DesktopAppleSearchUiKt$desktopHighlighted$1$3 */ = 0;
         String var42 = text.substring(at + term.length());
         Intrinsics.checkNotNullExpressionValue(var42, "substring(...)");
         $this$desktopHighlighted_u24lambda_u240_u242.append(var42);
         Unit var40 = Unit.INSTANCE;
      } finally {
         $this$withStyle$iv.pop(index$iv);
      }

      return var4.toAnnotatedString();
   }

   private static final Unit DesktopAppleSearchBar$lambda$0$0(boolean it) {
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSearchBar$lambda$4$0$0$0(Function1 $onFocusedChange, MutableState $focused$delegate, boolean it) {
      DesktopAppleSearchBar$lambda$3($focused$delegate, it);
      $onFocusedChange.invoke(it);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopAppleSearchBar$lambda$2(MutableState<Boolean> $focused$delegate) {
      State $this$getValue$iv = $focused$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAppleSearchBar$lambda$3(MutableState<Boolean> $focused$delegate, boolean var1) {
      MutableState $this$setValue$iv = $focused$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopAppleSearchBar$lambda$5(
      String $query,
      Function1 $onQueryChange,
      Function0 $onSubmit,
      FocusRequester $focusRequester,
      Modifier $modifier,
      Function1 $onFocusedChange,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSearchBar(
         $query,
         $onQueryChange,
         $onSubmit,
         $focusRequester,
         $modifier,
         $onFocusedChange,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSearchPill$lambda$0$0(FocusRequester $focusRequester) {
      FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */($focusRequester, 0, 1, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSearchPill$lambda$1$0$0(Function1 $onFocusChanged, FocusState it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $onFocusChanged.invoke(it.isFocused());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSearchPill$lambda$1$2$0(Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
      Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
      $onSubmit.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSearchPill$lambda$1$4$0(Function1 $onQueryChange) {
      $onQueryChange.invoke("");
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 39935086, startOffset = 8465, endOffset = 9005)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final Unit DesktopSearchPill$lambda$1$3(String $query, Function2 innerTextField, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
      ComposerKt.sourceInformation($composer, "CN(innerTextField)204@8501L490:DesktopAppleSearchUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(innerTextField) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               39935086, $dirty, -1, "com.music.bitchord.desktop.DesktopSearchPill.<anonymous>.<anonymous> (DesktopAppleSearchUi.kt:204)"
            );
         }

         Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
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
         BoxScope $this$DesktopSearchPill_u24lambda_u241_u243_u240 = BoxScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Box-DesktopAppleSearchUiKt$DesktopSearchPill$2$4$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1295904135, "C214@8957L16:DesktopAppleSearchUi.kt#crriy5");
         if (StringsKt.isBlank($query)) {
            $composerx.startReplaceGroup(1295947472);
            ComposerKt.sourceInformation($composerx, "206@8616L298");
            String var33 = DesktopStrings.INSTANCE.get("search", "Search");
            long var34 = TextUnitKt.getSp(13);
            FontWeight var36 = FontWeight.Companion.getMedium();
            long var37 = ColorKt.Color(4294309367L);
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var33, null, var37, null, var34, null, var36, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, $composerx, 1597824, 24576, 245674
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1296255674);
            $composerx.endReplaceGroup();
         }

         innerTextField.invoke($composerx, 14 & $dirty);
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

   private static final Unit DesktopSearchPill$lambda$2(
      String $query,
      Function1 $onQueryChange,
      Function0 $onSubmit,
      FocusRequester $focusRequester,
      boolean $focused,
      Function1 $onFocusChanged,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopSearchPill(
         $query, $onQueryChange, $onSubmit, $focusRequester, $focused, $onFocusChanged, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSearchTypeahead$lambda$1$0$0$0(Function1 $onTerm, String $term) {
      $onTerm.invoke($term);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSearchTypeahead$lambda$1$1$0$0(Function1 $onPickEntity, SearchResult $result) {
      $onPickEntity.invoke($result);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSearchTypeahead$lambda$1$3$0$0(Function1 $onTerm, String $term) {
      $onTerm.invoke($term);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSearchTypeahead$lambda$2(
      String $query,
      List $terms,
      List $recentTerms,
      List $results,
      Function1 $onTerm,
      Function0 $onClearTerms,
      Function1 $onPickEntity,
      Function0 $onDismiss,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSearchTypeahead(
         $query,
         $terms,
         $recentTerms,
         $results,
         $onTerm,
         $onClearTerms,
         $onPickEntity,
         $onDismiss,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit SearchHintTextRow$lambda$1(
      String $term, String $query, ImageVector $glyph, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      SearchHintTextRow($term, $query, $glyph, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit SearchHintLockupRow$lambda$1(
      SearchResult $result, String $query, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      SearchHintLockupRow($result, $query, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 347;
      int $i$f$getDp = 0;
      SEARCH_FIELD_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 38;
      $i$f$getDp = 0;
      SEARCH_FIELD_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 12;
      $i$f$getDp = 0;
      SEARCH_FIELD_TOP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 53;
      $i$f$getDp = 0;
      SEARCH_DROPDOWN_TOP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 62;
      $i$f$getDp = 0;
      DesktopAppleSearchBarHeight = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
