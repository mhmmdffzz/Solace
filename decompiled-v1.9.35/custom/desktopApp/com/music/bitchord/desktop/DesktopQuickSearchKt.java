package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.data.model.BrowseItem;
import com.music.bitchord.data.model.SearchHistoryEntity;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.SearchResult.Browse;
import com.music.bitchord.data.model.SearchResult.TopTrack;
import com.music.bitchord.data.model.SearchResult.Track;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ak\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\f2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001e0\u001dH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0017\"\u000e\u0010\"\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000¨\u0006(²\u0006\n\u0010)\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u0010\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001dX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020%X\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u001dX\u008a\u0084\u0002",
   d2 = {
         "DesktopQuickSearchOverlay",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "onPlaySong",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/data/model/Song;",
         "onOpenBrowse",
         "Lcom/music/bitchord/data/model/BrowseItem;",
         "onOpenRecent",
         "Lcom/music/bitchord/data/model/SearchHistoryEntity;",
         "onSearchAll",
         "",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "QuickSearchRowView",
         "row",
         "Lcom/music/bitchord/desktop/QuickSearchRow;",
         "selected",
         "",
         "onClick",
         "(Lcom/music/bitchord/desktop/QuickSearchRow;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "SectionCaption",
         "text",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "DesktopShortcutsDialog",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "ShortcutGroup",
         "title",
         "rows",
         "",
         "Lkotlin/Pair;",
         "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V",
         "KeyCap",
         "label",
         "TYPEAHEAD_DEBOUNCE_MS",
         "",
         "TYPEAHEAD_LIMIT",
         "",
         "RECENT_LIMIT",
         "ROW_ART_PX",
         "desktopApp",
         "query",
         "results",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "loading",
         "recent"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopQuickSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopQuickSearch.kt\ncom/music/bitchord/desktop/DesktopQuickSearchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,450:1\n1128#2,6:451\n1128#2,6:457\n1128#2,6:463\n1128#2,6:469\n1128#2,6:475\n1128#2,6:481\n1128#2,6:487\n1128#2,6:493\n1128#2,6:499\n1128#2,6:521\n1128#2,6:561\n1128#2,6:567\n1128#2,6:638\n1128#2,6:644\n1128#2,6:654\n1739#3:505\n1814#3,3:506\n1739#3:509\n1814#3,3:510\n1849#3,8:513\n2068#3:788\n2069#3:827\n70#4:527\n68#4,8:528\n70#4:573\n67#4,9:574\n77#4:704\n77#4:708\n81#5,6:536\n88#5,6:551\n81#5,6:583\n88#5,6:598\n81#5,6:616\n88#5,6:631\n81#5,6:671\n88#5,6:686\n96#5:695\n96#5:699\n96#5:703\n96#5:707\n81#5,6:721\n88#5,6:736\n81#5,6:755\n88#5,6:770\n96#5:780\n96#5:785\n81#5,6:800\n88#5,6:815\n96#5:825\n81#5,6:867\n88#5,6:882\n96#5:892\n81#5,6:906\n88#5,6:921\n96#5:931\n81#5,6:944\n88#5,6:959\n96#5:968\n391#6,9:542\n400#6:557\n391#6,9:589\n400#6:604\n391#6,9:622\n400#6:637\n391#6,9:677\n400#6,3:692\n401#6,2:697\n401#6,2:701\n401#6,2:705\n391#6,9:727\n400#6:742\n391#6,9:761\n400#6:776\n401#6,2:778\n401#6,2:783\n391#6,9:806\n400#6:821\n401#6,2:823\n391#6,9:873\n400#6:888\n401#6,2:890\n391#6,9:912\n400#6:927\n401#6,2:929\n391#6,9:950\n400#6,3:965\n122#7:558\n122#7:559\n122#7:560\n122#7:605\n122#7:650\n122#7:651\n122#7:652\n122#7:653\n122#7:660\n122#7:709\n122#7:710\n122#7:743\n122#7:744\n122#7:782\n122#7:787\n122#7:789\n122#7:822\n122#7:828\n122#7:829\n122#7:856\n122#7:889\n122#7:894\n122#7:895\n122#7:928\n122#7:933\n87#8:606\n84#8,9:607\n94#8:700\n87#8:745\n84#8,9:746\n94#8:781\n87#8:857\n84#8,9:858\n94#8:893\n87#8:896\n84#8,9:897\n94#8:932\n99#9:661\n96#9,9:662\n106#9:696\n99#9:711\n96#9,9:712\n106#9:786\n99#9:790\n96#9,9:791\n106#9:826\n99#9:934\n96#9,9:935\n106#9:969\n1#10:777\n204#11,13:830\n85#12:843\n117#12,2:844\n85#12:846\n117#12,2:847\n85#12:849\n117#12,2:850\n85#12:852\n117#12,2:853\n85#12:855\n*S KotlinDebug\n*F\n+ 1 DesktopQuickSearch.kt\ncom/music/bitchord/desktop/DesktopQuickSearchKt\n*L\n71#1:451,6\n72#1:457,6\n73#1:463,6\n74#1:469,6\n76#1:475,6\n78#1:481,6\n79#1:487,6\n81#1:493,6\n83#1:499,6\n116#1:521,6\n147#1:561,6\n148#1:567,6\n170#1:638,6\n171#1:644,6\n210#1:654,6\n101#1:505\n101#1:506,3\n104#1:509\n104#1:510,3\n111#1:513,8\n416#1:788\n416#1:827\n134#1:527\n134#1:528,8\n141#1:573\n141#1:574,9\n141#1:704\n134#1:708\n134#1:536,6\n134#1:551,6\n141#1:583,6\n141#1:598,6\n167#1:616,6\n167#1:631,6\n216#1:671,6\n216#1:686,6\n216#1:695\n167#1:699\n141#1:703\n134#1:707\n281#1:721,6\n281#1:736,6\n306#1:755,6\n306#1:770,6\n306#1:780\n281#1:785\n417#1:800,6\n417#1:815,6\n417#1:825\n348#1:867,6\n348#1:882,6\n348#1:892\n361#1:906,6\n361#1:921,6\n361#1:931\n406#1:944,6\n406#1:959,6\n406#1:968\n134#1:542,9\n134#1:557\n141#1:589,9\n141#1:604\n167#1:622,9\n167#1:637\n216#1:677,9\n216#1:692,3\n167#1:697,2\n141#1:701,2\n134#1:705,2\n281#1:727,9\n281#1:742\n306#1:761,9\n306#1:776\n306#1:778,2\n281#1:783,2\n417#1:806,9\n417#1:821\n417#1:823,2\n348#1:873,9\n348#1:888\n348#1:890,2\n361#1:912,9\n361#1:927\n361#1:929,2\n406#1:950,9\n406#1:965,3\n143#1:558\n144#1:559\n146#1:560\n167#1:605\n185#1:650\n197#1:651\n206#1:652\n210#1:653\n217#1:660\n284#1:709\n287#1:710\n302#1:743\n305#1:744\n326#1:782\n339#1:787\n418#1:789\n427#1:822\n440#1:828\n442#1:829\n348#1:856\n358#1:889\n363#1:894\n364#1:895\n404#1:928\n406#1:933\n167#1:606\n167#1:607,9\n167#1:700\n306#1:745\n306#1:746,9\n306#1:781\n348#1:857\n348#1:858,9\n348#1:893\n361#1:896\n361#1:897,9\n361#1:932\n216#1:661\n216#1:662,9\n216#1:696\n281#1:711\n281#1:712,9\n281#1:786\n417#1:790\n417#1:791,9\n417#1:826\n406#1:934\n406#1:935,9\n406#1:969\n211#1:830,13\n71#1:843\n71#1:844,2\n72#1:846\n72#1:847,2\n73#1:849\n73#1:850,2\n74#1:852\n74#1:853,2\n75#1:855\n*E\n"
)
public final class DesktopQuickSearchKt {
   private static final long TYPEAHEAD_DEBOUNCE_MS = 180L;
   private static final int TYPEAHEAD_LIMIT = 8;
   private static final int RECENT_LIMIT = 8;
   private static final int ROW_ART_PX = 80;

   @FunctionKeyMeta(key = 1023711289, startOffset = 2927, endOffset = 9992)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopQuickSearchOverlay(
      @NotNull final Function0<Unit> onDismiss,
      @NotNull final Function1<? super Song, Unit> onPlaySong,
      @NotNull final Function1<? super BrowseItem, Unit> onOpenBrowse,
      @NotNull final Function1<? super SearchHistoryEntity, Unit> onOpenRecent,
      @NotNull final Function1<? super String, Unit> onSearchAll,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      Intrinsics.checkNotNullParameter(onPlaySong, "onPlaySong");
      Intrinsics.checkNotNullParameter(onOpenBrowse, "onOpenBrowse");
      Intrinsics.checkNotNullParameter(onOpenRecent, "onOpenRecent");
      Intrinsics.checkNotNullParameter(onSearchAll, "onSearchAll");
      $composer = $composer.startRestartGroup(1023711289);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopQuickSearchOverlay)N(onDismiss,onPlaySong,onOpenBrowse,onOpenRecent,onSearchAll)70@3162L31,71@3213L60,72@3293L34,73@3348L30,74@3425L16,75@3463L29,76@3513L23,77@3564L39,78@3630L39,80@3696L29,80@3675L50,82@3753L539,82@3731L561,115@5079L76,115@5045L110,136@5644L21,133@5582L4408:DesktopQuickSearch.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onPlaySong) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenBrowse) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenRecent) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onSearchAll) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1023711289, $dirty, -1, "com.music.bitchord.desktop.DesktopQuickSearchOverlay (DesktopQuickSearch.kt:69)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 239045496, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer loading$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = loading$delegate.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$query$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            loading$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState results$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState query$delegate = results$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 239047157, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var162 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var162.rememberedValue();
         int var179/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$results$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
            var162.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var160 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         results$delegate = var160;
         ComposerKt.sourceInformationMarkerStart($composer, 239049691, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var166 = $composer;
         it$iv = false;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var179/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var166.rememberedValue();
         int var185/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var179/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$loading$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var166.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var179/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var163 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState loading$delegatex = var163;
         ComposerKt.sourceInformationMarkerStart($composer, 239051447, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         var179/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var185/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var191/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var185/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$selected$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var185/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var167 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState selected$delegate = var167;
         State recent$delegate = SnapshotStateKt.collectAsState(DesktopSearchHistory.INSTANCE.getRecent(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, 239055126, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var182 = $composer;
         boolean invalid$ivxxx = false;
         var191/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object it$ivx = var182.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$fieldFocus$1 */ = 0;
            Object value$iv = new FocusRequester();
            var182.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         FocusRequester var176 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester fieldFocus = var176;
         final LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
         ComposerKt.sourceInformationMarkerStart($composer, 239058368, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var193 = $composer;
         it$ivx = false;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object it$ivxx = var193.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            int var22/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$scrimInteraction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var193.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivxx;
         }

         MutableInteractionSource var188 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource scrimInteraction = var188;
         ComposerKt.sourceInformationMarkerStart($composer, 239060480, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         it$ivx = $composer;
         boolean invalid$ivxxxx = (boolean)0;
         it$ivxx = 0;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)it$ivx.rememberedValue();
         int var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ == Composer.Companion.getEmpty()) {
            int var23/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$cardInteraction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            it$ivx.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         }

         MutableInteractionSource var194 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource cardInteraction = var194;
         Unit var380 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 239062582, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         it$ivx = $composer;
         invalid$ivxxxx = (boolean)0;
         it$ivxx = 0;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)it$ivx.rememberedValue();
         var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object var10001;
         if (var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ == Composer.Companion.getEmpty()) {
            Unit var154 = var380;
            int var245/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$1 */ = 0;
            Function2 var155 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(fieldFocus, 0, 1, null);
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
            var380 = var154;
            Object value$iv = var155;
            it$ivx.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         }

         Function2 var195 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var380, var195, $composer, 6);
         String var381 = DesktopQuickSearchOverlay$lambda$1(query$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 239064916, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         it$ivx = $composer;
         invalid$ivxxxx = (boolean)0;
         it$ivxx = 0;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)it$ivx.rememberedValue();
         var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ == Composer.Companion.getEmpty()) {
            String var366 = var381;
            int var246/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$2 */ = 0;
            Function2 var370 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               Object L$0;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  DesktopSearchClient var10000;
                  label37: {
                     Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     String term;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$11(selected$delegate, 0);
                           term = StringsKt.trim(DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$1(query$delegate)).toString();
                           if (term.length() == 0) {
                              DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$5(results$delegate, CollectionsKt.emptyList());
                              DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$8(loading$delegate, false);
                              return Unit.INSTANCE;
                           }

                           DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$8(loading$delegate, true);
                           Continuation var10001 = this;
                           this.L$0 = term;
                           this.label = 1;
                           if (DelayKt.delay(180L, var10001) == var8) {
                              return var8;
                           }
                           break;
                        case 1:
                           term = (String)this.L$0;
                           ResultKt.throwOnFailure($result);
                           break;
                        case 2:
                           term = (String)this.L$0;
                           ResultKt.throwOnFailure($result);
                           var10000 = (DesktopSearchClient)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                           break label37;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var10000 = DesktopSearchClient.INSTANCE;
                     Continuation var10002 = this;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(term);
                     this.label = 2;
                     var10000 = (DesktopSearchClient)var10000.searchTypeahead_gIAlu_s/* $VF was: searchTypeahead-gIAlu-s */(term, var10002);
                     if (var10000 == var8) {
                        return var8;
                     }
                  }

                  Object var3 = var10000;
                  MutableState var4 = results$delegate;
                  if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var3)) {
                     List it = (List)var3;
                     int var6/* $VF was: $i$a$-onSuccess-DesktopQuickSearchKt$DesktopQuickSearchOverlay$2$1$1 */ = 0;
                     DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$5(var4, CollectionsKt.take(it, 8));
                  }

                  var3 = var3;
                  var4 = results$delegate;
                  if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3) != null) {
                     int var7/* $VF was: $i$a$-onFailure-DesktopQuickSearchKt$DesktopQuickSearchOverlay$2$1$2 */ = 0;
                     DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$5(var4, CollectionsKt.emptyList());
                  }

                  DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$8(loading$delegate, false);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var381 = var366;
            Object value$iv = var370;
            it$ivx.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         }

         Function2 var196 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var381, var196, $composer, 0);
         List var383;
         if (StringsKt.isBlank(DesktopQuickSearchOverlay$lambda$1(query$delegate))) {
            Iterable $this$map$iv = CollectionsKt.take(DesktopQuickSearchOverlay$lambda$12(recent$delegate), 8);
            invalid$ivxxxx = (boolean)0;
            it$ivxx = $this$map$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;

            for (Object item$iv$iv : it$ivxx) {
               SearchHistoryEntity var260 = (SearchHistoryEntity)item$iv$iv;
               Collection var368 = destination$iv$iv;
               int var263/* $VF was: $i$a$-map-DesktopQuickSearchKt$DesktopQuickSearchOverlay$rows$1 */ = 0;
               QuickSearchRow.Recent var372 = new QuickSearchRow.Recent(var260);
               var368.add(var372);
            }

            var383 = (List)destination$iv$iv;
         } else {
            Iterable var204 = DesktopQuickSearchOverlay$lambda$4(results$delegate);
            invalid$ivxxxx = (boolean)0;
            it$ivxx = var204;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var204, 10));
            var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;

            for (Object item$iv$iv : it$ivxx) {
               SearchResult measurePolicy$iv = (SearchResult)item$iv$iv;
               Collection var367 = destination$iv$iv;
               int var26/* $VF was: $i$a$-map-DesktopQuickSearchKt$DesktopQuickSearchOverlay$rows$2 */ = 0;
               SearchResult measurePolicy$iv$iv = measurePolicy$iv;
               QuickSearchRow var382;
               if (measurePolicy$iv$iv instanceof TopTrack) {
                  var382 = new QuickSearchRow.Track(((TopTrack)measurePolicy$iv).getSong());
               } else if (measurePolicy$iv$iv instanceof Track) {
                  var382 = new QuickSearchRow.Track(((Track)measurePolicy$iv).getSong());
               } else {
                  if (!(measurePolicy$iv$iv instanceof Browse)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var382 = new QuickSearchRow.Browse(((Browse)measurePolicy$iv).getItem());
               }

               QuickSearchRow var371 = var382;
               var367.add(var371);
            }

            var var205 = (Iterable & List)destination$iv$iv;
            invalid$ivxxxx = (boolean)0;
            it$ivxx = new HashSet();
            ArrayList list$iv = new ArrayList();

            for (Object e$iv : var205) {
               QuickSearchRow p0 = (QuickSearchRow)e$iv;
               int var259/* $VF was: $i$a$-distinctBy-DesktopQuickSearchKt$DesktopQuickSearchOverlay$rows$3 */ = 0;
               Object key$iv = p0.getKey();
               if (it$ivxx.add(key$iv)) {
                  list$iv.add(e$iv);
               }
            }

            var383 = CollectionsKt.plus(list$iv, new QuickSearchRow.SearchAll(StringsKt.trim(DesktopQuickSearchOverlay$lambda$1(query$delegate)).toString()));
         }

         final List rows = var383;
         final int active = RangesKt.coerceIn(
            DesktopQuickSearchOverlay$lambda$10(selected$delegate), 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(rows), 0)
         );
         Integer var384 = active;
         Function1 var397 = rows.size();
         ComposerKt.sourceInformationMarkerStart($composer, 239106885, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var225 = $composer;
         boolean invalid$ivxxxxx = $composer.changedInstance(rows) | $composer.changed(listState) | $composer.changed(active);
         var236/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object it$ivxxx = var225.rememberedValue();
         int var257/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
         Object var10002;
         if (!invalid$ivxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxxx;
         } else {
            Integer var373 = var397;
            Integer var369 = var384;
            int var261/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$3 */ = 0;
            Function2 var156 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!rows.isEmpty()) {
                           LazyListState var10000 = listState;
                           int var10001 = active;
                           Continuation var10003 = this;
                           this.label = 1;
                           if (LazyListState.animateScrollToItem$default(var10000, var10001, 0, var10003, 2, null) == var2) {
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
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var384 = var369;
            var397 = var373;
            Object value$iv = var156;
            var225.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var215 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var384, var397, var215, $composer, 0);
         Modifier var216 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            DesktopAppKt.desktopFrostedScrim(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), $composer, 6),
            scrimInteraction,
            null,
            false,
            null,
            null,
            onDismiss,
            28,
            null
         );
         Alignment var226 = Alignment.Companion.getTopCenter();
         Composer var243 = $composer;
         it$ivxxx = 48;
         var257/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var243, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivxxxxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var226, invalid$ivxxxxx);
         Modifier var265 = var216;
         MeasurePolicy var266 = measurePolicy$iv;
         Composer $composer$iv$iv = var243;
         int $changed$iv$iv = 112 & it$ivxxx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var265);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var266, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var42/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivxxx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopQuickSearchOverlay_u24lambda_u2422 = BoxScopeInstance.INSTANCE;
         int var46/* $VF was: $i$a$-Box-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 65806776, "C145@6012L43,146@6149L2,147@6188L802,140@5832L4152:DesktopQuickSearch.kt#crriy5");
         Modifier modifier$iv = Modifier.Companion;
         int $this$dp$iv = 92;
         int $i$f$getDp = 0;
         float contentAlignment$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 24;
         int $i$f$getDpx = 0;
         float var272 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 24;
         int $i$f$getDpxx = 0;
         float var277 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Modifier var385 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            modifier$iv, var272, contentAlignment$iv, var277, 0.0F, 8, null
         );
         int $this$dp$ivx = 620;
         int $i$f$getDpxxx = 0;
         Modifier var386 = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
               var385, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
            ),
            0.0F,
            1,
            null
         );
         int $this$dp$ivxx = 18;
         int $i$f$getDpxxxx = 0;
         Modifier var387 = DesktopAppKt.desktopGlassCard(
            var386,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
            ),
            $composerx,
            0
         );
         MutableInteractionSource var398 = cardInteraction;
         var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, -136418539, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var283 = $composerx;
         boolean invalid$ivxxxxxx = false;
         $i$f$getDp = 0;
         $i$f$getDpx = (int)var283.rememberedValue();
         $i$f$getDpxx = 0;
         Object var10006;
         if ($i$f$getDpx == Composer.Companion.getEmpty()) {
            Object var53 = null;
            Object var54 = null;
            boolean var55 = false;
            Object var56 = null;
            MutableInteractionSource var57 = cardInteraction;
            Modifier var58 = var387;
            int var59/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$1 */ = 0;
            Function0 var60 = DesktopQuickSearchKt::DesktopQuickSearchOverlay$lambda$22$0$0;
            var387 = var58;
            var398 = var57;
            var10002 = var56;
            var10003 = var55;
            var10004 = var54;
            var10005 = var53;
            Object value$iv = var60;
            var283.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = $i$f$getDpx;
         }

         Function0 var269 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var388 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var387, var398, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var269, 28, null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -136416491, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer var284 = $composerx;
         invalid$ivxxxxxx = $composerx.changedInstance(rows) | $composerx.changed(active);
         $i$f$getDp = 0;
         $i$f$getDpx = (int)var284.rememberedValue();
         $i$f$getDpxx = 0;
         if (!invalid$ivxxxxxx && $i$f$getDpx != Composer.Companion.getEmpty()) {
            var397 = $i$f$getDpx;
         } else {
            Modifier var293 = var388;
            int var295/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$2 */ = 0;
            var397 = new Function1<KeyEvent, Boolean>() {
               public final Boolean invoke_ZmokQxo/* $VF was: invoke-ZmokQxo */(Object event) {
                  Intrinsics.checkNotNullParameter(event, "event");
                  if (!KeyEventType.equals_impl0/* $VF was: equals-impl0 */(
                     KeyEvent_desktopKt.getType_ZmokQxo/* $VF was: getType-ZmokQxo */(event),
                     KeyEventType.Companion.getKeyDown_CS__XNY/* $VF was: getKeyDown-CS__XNY */()
                  )) {
                     return false;
                  }

                  long var2 = KeyEvent_desktopKt.getKey_ZmokQxo/* $VF was: getKey-ZmokQxo */(event);
                  boolean var10000x;
                  if (Key.equals_impl0/* $VF was: equals-impl0 */(var2, Key.Companion.getDirectionDown_EK5gGoQ/* $VF was: getDirectionDown-EK5gGoQ */())) {
                     if (!rows.isEmpty()) {
                        DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$11(
                           selected$delegate, RangesKt.coerceAtMost(active + 1, CollectionsKt.getLastIndex(rows))
                        );
                     }

                     var10000x = !rows.isEmpty();
                  } else if (Key.equals_impl0/* $VF was: equals-impl0 */(var2, Key.Companion.getDirectionUp_EK5gGoQ/* $VF was: getDirectionUp-EK5gGoQ */())) {
                     if (!rows.isEmpty()) {
                        DesktopQuickSearchKt.DesktopQuickSearchOverlay$lambda$11(selected$delegate, RangesKt.coerceAtLeast(active - 1, 0));
                     }

                     var10000x = !rows.isEmpty();
                  } else if (!Key.equals_impl0/* $VF was: equals-impl0 */(var2, Key.Companion.getEnter_EK5gGoQ/* $VF was: getEnter-EK5gGoQ */())
                     && !Key.equals_impl0/* $VF was: equals-impl0 */(var2, Key.Companion.getNumPadEnter_EK5gGoQ/* $VF was: getNumPadEnter-EK5gGoQ */())) {
                     var10000x = false;
                  } else {
                     DesktopQuickSearchKt.DesktopQuickSearchOverlay$submit(rows, active, onPlaySong, onOpenBrowse, onOpenRecent, onSearchAll, onDismiss);
                     var10000x = true;
                  }

                  return var10000x;
               }
            };
            var388 = var293;
            Object value$iv = var397;
            var284.updateRememberedValue(value$iv);
            var397 = (Function1)value$iv;
         }

         Function1 var270 = var397;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         modifier$iv = KeyInputModifierKt.onPreviewKeyEvent(var388, var270);
         Composer var280 = $composerx;
         byte var289 = 0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var280, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$ivxxxxxx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$ivxxxxxx);
         Modifier var297 = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
         Composer $composer$iv$ivx = var280;
         int $changed$iv$ivx = 112 & var289 << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var297);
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
         int var74/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var77/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & var289 >> 6;
         Composer $composerxx = $composer$ivx;
         BoxScope $this$DesktopQuickSearchOverlay_u24lambda_u2422_u242 = BoxScopeInstance.INSTANCE;
         int var81/* $VF was: $i$a$-Box-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -930940632, "C166@7016L2958:DesktopQuickSearch.kt#crriy5");
         Modifier var389 = Modifier.Companion;
         int $this$dp$ivxxx = 10;
         int $i$f$getDpxxxxx = 0;
         Modifier var298 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var389, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         Composer $composer$ivxx = $composerxx;
         int $changed$ivxx = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$iv = var298;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxx;
         int $changed$iv$ivxx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$iv);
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
         int var102/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivxx;
         int var105/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxxx = $composer$ivxxx;
         ColumnScope $this$DesktopQuickSearchOverlay_u24lambda_u2422_u242_u240 = ColumnScopeInstance.INSTANCE;
         int var109/* $VF was: $i$a$-Column-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxx, 1169544030, "C169@7157L14,170@7204L8,167@7066L325,209@9122L217,209@9044L295,215@9357L603:DesktopQuickSearch.kt#crriy5"
         );
         String var390 = DesktopQuickSearchOverlay$lambda$1(query$delegate);
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1763388059, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         Composer horizontalArrangement$iv = $composerxxx;
         boolean invalid$ivxxxxxxx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivxxxx = horizontalArrangement$iv.rememberedValue();
         int var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         if (it$ivxxxx == Composer.Companion.getEmpty()) {
            String var115 = var390;
            int var116/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3$1$1 */ = 0;
            var397 = DesktopQuickSearchKt::DesktopQuickSearchOverlay$lambda$22$2$0$0$0;
            var390 = var115;
            Object value$iv = var397;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var397 = (Function1)value$iv;
         } else {
            var397 = (Function1)it$ivxxxx;
         }

         Function1 modifier$ivx = var397;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         var397 = modifier$ivx;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1763386561, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         horizontalArrangement$iv = $composerxxx;
         invalid$ivxxxxxxx = $composerxxx.changedInstance(rows) | $composerxxx.changed(active);
         $i$f$cachex = 0;
         it$ivxxxx = horizontalArrangement$iv.rememberedValue();
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxxxx;
         } else {
            Function1 var119 = modifier$ivx;
            String var339 = var390;
            int var341/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3$1$2 */ = 0;
            KFunction var120 = new Function0<Unit>(rows, active, onPlaySong, onOpenBrowse, onOpenRecent, onSearchAll, onDismiss) {
               {
                  this.$rows = $rows;
                  this.$active = $active;
                  this.$onPlaySong = $onPlaySong;
                  this.$onOpenBrowse = $onOpenBrowse;
                  this.$onOpenRecent = $onOpenRecent;
                  this.$onSearchAll = $onSearchAll;
                  this.$onDismiss = $onDismiss;
               }

               public final void invoke() {
                  DesktopQuickSearchKt.DesktopQuickSearchOverlay$submit(
                     this.$rows, this.$active, this.$onPlaySong, this.$onOpenBrowse, this.$onOpenRecent, this.$onSearchAll, this.$onDismiss
                  );
               }
            };
            var390 = var339;
            var397 = var119;
            Object value$iv = var120;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         KFunction var354 = (KFunction)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         DesktopAppKt.DesktopSearchField(
            var390,
            var397,
            (Function0<Unit>)var354,
            null,
            fieldFocus,
            null,
            DesktopStrings.INSTANCE.get("quick_search_placeholder", "Search songs, artists, albums"),
            $composerxxx,
            24624,
            40
         );
         if (StringsKt.isBlank(DesktopQuickSearchOverlay$lambda$1(query$delegate))) {
            $composerxxx.startReplaceGroup(1169837134);
            ComposerKt.sourceInformation($composerxxx, "");
            if (DesktopQuickSearchOverlay$lambda$12(recent$delegate).isEmpty()) {
               $composerxxx.startReplaceGroup(1169899382);
               ComposerKt.sourceInformation($composerxxx, "182@7773L10,177@7500L469");
               String var355 = DesktopStrings.INSTANCE.get("quick_search_hint", "Type to search across your library and the catalogue.");
               TextStyle var301 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
               long var121 = DesktopAppKt.getDesktopSecondary();
               Modifier var391 = Modifier.Companion;
               var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 10;
               int $i$f$getDpxxxxxx = 0;
               float var404 = Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */);
               var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 14;
               $i$f$getDpxxxxxx = 0;
               it$ivxxxx = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
                  var391, var404, Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */)
               );
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var355,
                  (Modifier)it$ivxxxx,
                  var121,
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
                  var301,
                  $composerxxx,
                  432,
                  0,
                  131064
               );
               $composerxxx.endReplaceGroup();
            } else {
               $composerxxx.startReplaceGroup(1170381463);
               ComposerKt.sourceInformation($composerxxx, "187@8023L68");
               SectionCaption(DesktopStrings.INSTANCE.get("recent_searches", "Recent searches"), $composerxxx, 0);
               $composerxxx.endReplaceGroup();
            }

            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(1170510795);
            $composerxxx.endReplaceGroup();
         }

         if (!StringsKt.isBlank(DesktopQuickSearchOverlay$lambda$1(query$delegate))
            && DesktopQuickSearchOverlay$lambda$7(loading$delegatex)
            && DesktopQuickSearchOverlay$lambda$4(results$delegate).isEmpty()) {
            $composerxxx.startReplaceGroup(1170615823);
            ComposerKt.sourceInformation($composerxxx, "194@8359L10,192@8227L316");
            String var356 = DesktopStrings.INSTANCE.get("quick_search_searching", "Searching…");
            TextStyle var302 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            long var364 = DesktopAppKt.getDesktopSecondary();
            Modifier var392 = Modifier.Companion;
            var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 10;
            int $i$f$getDpxxxxxx = 0;
            float var405 = Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */);
            var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 12;
            $i$f$getDpxxxxxx = 0;
            it$ivxxxx = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var392, var405, Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */)
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var356, (Modifier)it$ivxxxx, var364, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var302, $composerxxx, 432, 0, 131064
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(1170937355);
            $composerxxx.endReplaceGroup();
         }

         if (!StringsKt.isBlank(DesktopQuickSearchOverlay$lambda$1(query$delegate))
            && !DesktopQuickSearchOverlay$lambda$7(loading$delegatex)
            && DesktopQuickSearchOverlay$lambda$4(results$delegate).isEmpty()) {
            $composerxxx.startReplaceGroup(1171044429);
            ComposerKt.sourceInformation($composerxxx, "203@8824L10,201@8658L350");
            String var357 = DesktopStrings.INSTANCE.get("quick_search_none", "No matches — press Enter to search the catalogue.");
            TextStyle var303 = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            long var365 = DesktopAppKt.getDesktopSecondary();
            Modifier var393 = Modifier.Companion;
            var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 10;
            int $i$f$getDpxxxxxx = 0;
            float var406 = Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */);
            var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 10;
            $i$f$getDpxxxxxx = 0;
            it$ivxxxx = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var393, var406, Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */)
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var357, (Modifier)it$ivxxxx, var365, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var303, $composerxxx, 432, 0, 131064
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(1171398635);
            $composerxxx.endReplaceGroup();
         }

         Modifier var394 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxx = 360;
         int $i$f$getDpxxxxxx = 0;
         Modifier var395 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var394, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx), 1, null
         );
         LazyListState var407 = listState;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1763324976, "CC(remember):DesktopQuickSearch.kt#9igjgp");
         horizontalArrangement$iv = $composerxxx;
         invalid$ivxxxxxxx = $composer.changedInstance(rows)
            | $composer.changed(active)
            | ($dirty & 112) == 32
            | ($dirty & 896) == 256
            | ($dirty & 7168) == 2048
            | ($dirty & 57344) == 16384
            | ($dirty & 14) == 4;
         $i$f$cachex = 0;
         it$ivxxxx = horizontalArrangement$iv.rememberedValue();
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         Object var10009;
         if (!invalid$ivxxxxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
            var10009 = it$ivxxxx;
         } else {
            Object var123 = null;
            boolean var124 = false;
            Object var125 = null;
            Object var126 = null;
            Object var127 = null;
            boolean var128 = false;
            Object var363 = null;
            LazyListState var362 = listState;
            Modifier var340 = var395;
            int var348/* $VF was: $i$a$-cache-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3$1$3 */ = 0;
            Function1 var129 = DesktopQuickSearchKt::DesktopQuickSearchOverlay$lambda$22$2$0$2$0;
            var395 = var340;
            var407 = var362;
            var10002 = var363;
            var10003 = var128;
            var10004 = var127;
            var10005 = var126;
            var10006 = var125;
            var10007 = var124;
            var10008 = var123;
            Object value$iv = var129;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         modifier$ivx = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         LazyDslKt.LazyColumn(
            var395,
            var407,
            (PaddingValues)var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            modifier$ivx,
            $composerxxx,
            6,
            508
         );
         Modifier var360 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         invalid$ivxxxxxxx = (boolean)10;
         $i$f$cachex = 0;
         float var306 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxxxxxxx);
         $i$f$cachex = 8;
         int $i$f$getDpxxxxxxx = 0;
         float var311 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cachex);
         int $this$dp$ivxxxxx = 8;
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         float var317 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx);
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 2;
         int $i$f$getDpxxxxxxxx = 0;
         float var326 = Dp.constructor_impl/* $VF was: constructor-impl */(var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */);
         Modifier var361 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var360, var306, var317, var311, var326);
         androidx.compose.ui.Alignment.Vertical var312 = Alignment.Companion.getCenterVertically();
         Composer var318 = $composerxxx;
         short var327 = 384;
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var318, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var312, var318, 14 & var327 >> 3 | 112 & var327 >> 3);
         Modifier var353 = var361;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxxx;
         Composer $composer$iv$ivxxx = var318;
         int $changed$iv$ivxxx = 112 & var327 << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxxx, 0));
         CompositionLocalMap localMap$iv$ivxxx = $composer$iv$ivxxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxxx, var353);
         Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxxx = $composer$iv$ivxxx;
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
         int var142/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
         Composer $composer$ivxxxx = $composer$iv$iv$ivxxx;
         int var145/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxxx = 6 | 112 & var327 >> 6;
         Composer $composerxxxx = $composer$ivxxxx;
         RowScope $this$DesktopQuickSearchOverlay_u24lambda_u2422_u242_u240_u243 = RowScopeInstance.INSTANCE;
         int var149/* $VF was: $i$a$-Row-DesktopQuickSearchKt$DesktopQuickSearchOverlay$4$3$1$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxxx, 1229108483, "C221@9726L10,219@9577L243,224@9841L27,225@9889L53:DesktopQuickSearch.kt#crriy5");
         String var150 = DesktopStrings.INSTANCE.get("quick_search_keys", "↑↓ move · Enter open · Esc close");
         TextStyle var151 = MaterialTheme.INSTANCE.getTypography($composerxxxx, MaterialTheme.$stable).getLabelSmall();
         long var152 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var150, null, var152, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var151, $composerxxxx, 384, 0, 131066
         );
         SpacerKt.Spacer(
            RowScope.weight$default($this$DesktopQuickSearchOverlay_u24lambda_u2422_u242_u240_u243, Modifier.Companion, 1.0F, false, 2, null), $composerxxxx, 0
         );
         KeyCap(DesktopPlatform.INSTANCE.isMac() ? "⌘K" : "Ctrl K", $composerxxxx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd(var318);
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var280);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var243);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var158 = $composer.endRestartGroup();
      if (var158 != null) {
         var158.updateScope(DesktopQuickSearchKt::DesktopQuickSearchOverlay$lambda$23);
      }
   }

   @FunctionKeyMeta(key = 755322153, startOffset = 11733, endOffset = 13752)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void QuickSearchRowView(QuickSearchRow row, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(755322153);
      ComposerKt.sourceInformation($composer, "C(QuickSearchRowView)N(row,selected,onClick)280@11823L1927:DesktopQuickSearch.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= (($changed & 8) == 0 ? $composer.changed(row) : $composer.changedInstance(row)) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(selected) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(755322153, $dirty, -1, "com.music.bitchord.desktop.QuickSearchRowView (DesktopQuickSearch.kt:279)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 10;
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
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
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
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 7;
         $i$f$getDp = 0;
         Modifier var81 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var81;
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
         RowScope $this$QuickSearchRowView_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopQuickSearchKt$QuickSearchRowView$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1720806873, "C:DesktopQuickSearch.kt#crriy5");
         if (row instanceof QuickSearchRow.SearchAll) {
            $composerx.startReplaceGroup(-1720794319);
            ComposerKt.sourceInformation($composerx, "292@12365L10,290@12236L332");
            String var34 = DesktopStrings.INSTANCE.get("quick_search_all", "Search for") + " “" + ((QuickSearchRow.SearchAll)row).getTerm() + "”";
            TextStyle modifier$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
            long var36 = DesktopAccentKt.getDesktopAccent();
            int var38 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            Modifier $this$dp$ivx = RowScope.weight$default($this$QuickSearchRowView_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var34, $this$dp$ivx, var36, null, 0L, null, null, null, 0L, null, null, 0L, var38, false, 1, 0, null, modifier$iv, $composerx, 0, 24960, 110584
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1720423435);
            ComposerKt.sourceInformation($composerx, "299@12598L163,304@12774L29,305@12816L734");
            String var106 = row.getArtworkUrl();
            Modifier var114 = Modifier.Companion;
            int $this$dp$ivx = 36;
            int $i$f$getDpx = 0;
            Modifier var115 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var114, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            $this$dp$ivx = 6;
            $i$f$getDpx = 0;
            DesktopArtworkKt.DesktopArtwork(
               var106,
               ClipKt.clip(
                  var115,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               null,
               null,
               80,
               $composerx,
               24576,
               12
            );
            var10000 = Modifier.Companion;
            $this$dp$ivx = 10;
            $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
            );
            Modifier var88 = RowScope.weight$default($this$QuickSearchRowView_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
            Composer var90 = $composerx;
            int $changed$ivxx = 0;
            int $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               var90, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$iv, horizontalAlignment$iv, var90, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            Modifier modifier$iv$ivx = var88;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var90;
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
            int var60/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxx;
            ColumnScope $this$QuickSearchRowView_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var64/* $VF was: $i$a$-Column-DesktopQuickSearchKt$QuickSearchRowView$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1294927510, "C308@12941L10,306@12862L302:DesktopQuickSearch.kt#crriy5");
            String var65 = row.getTitle();
            TextStyle var66 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
            FontWeight it = FontWeight.Companion.getSemiBold();
            long var68 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            int var70 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var65, null, var68, null, 0L, null, it, null, 0L, null, null, 0L, var70, false, 1, 0, null, var66, $composerxx, 1573248, 24960, 110522
            );
            String var108 = row.getSubtitle();
            String var109;
            if (var108 != null) {
               String var101 = var108;
               String p0 = var101;
               int var72/* $VF was: $i$a$-takeIf-DesktopQuickSearchKt$QuickSearchRowView$1$1$1 */ = 0;
               var109 = !StringsKt.isBlank(p0) ? var101 : null;
            } else {
               var109 = null;
            }

            var65 = var109;
            if (var65 == null) {
               $composerxx.startReplaceGroup(1295274429);
               $composerxx.endReplaceGroup();
               Object var110 = null;
            } else {
               $composerxx.startReplaceGroup(1295274430);
               ComposerKt.sourceInformation($composerxx, "*317@13329L10,315@13249L269");
               String itx = var65;
               int var103/* $VF was: $i$a$-let-DesktopQuickSearchKt$QuickSearchRowView$1$1$2 */ = 0;
               TextStyle var104 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
               long var73 = DesktopAppKt.getDesktopSecondary();
               int var75 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  itx, null, var73, null, 0L, null, null, null, 0L, null, null, 0L, var75, false, 1, 0, null, var104, $composerxx, 384, 24960, 110586
               );
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var90);
            String var89 = row.getKind();
            if (var89 == null) {
               $composerx.startReplaceGroup(-1719473317);
               $composerx.endReplaceGroup();
               Object var111 = null;
            } else {
               $composerx.startReplaceGroup(-1719473316);
               ComposerKt.sourceInformation($composerx, "*325@13595L29,326@13672L10,326@13641L79");
               String itx = var89;
               int var91/* $VF was: $i$a$-let-DesktopQuickSearchKt$QuickSearchRowView$1$2 */ = 0;
               var10000 = Modifier.Companion;
               $changed$ivxx = 10;
               $i$f$Column = 0;
               SpacerKt.Spacer(
                  SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivxx)), $composerx, 6
               );
               TextStyle var94 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall();
               long var76 = DesktopAppKt.getDesktopSecondary();
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  itx, null, var76, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var94, $composerx, 384, 0, 131066
               );
               $composerx.endReplaceGroup();
            }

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

      ScopeUpdateScope var113 = $composer.endRestartGroup();
      if (var113 != null) {
         var113.updateScope(DesktopQuickSearchKt::QuickSearchRowView$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -609030660, startOffset = 13774, endOffset = 14032)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SectionCaption(String text, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-609030660);
      ComposerKt.sourceInformation($composer, "C(SectionCaption)N(text)336@13875L10,334@13813L217:DesktopQuickSearch.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-609030660, $dirty, -1, "com.music.bitchord.desktop.SectionCaption (DesktopQuickSearch.kt:333)");
         }

         String var10000 = text.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         String var4 = var10000;
         TextStyle var5 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         long var6 = DesktopAppKt.getDesktopSecondary();
         Companion var9 = Modifier.Companion;
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         float var10 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 10;
         int $i$f$getDpx = 0;
         float var17 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 14;
         int $i$f$getDpxx = 0;
         float var19 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var21 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         Modifier var8 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var9, var10, var19, var17, var21);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var4, var8, var6, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 384, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(DesktopQuickSearchKt::SectionCaption$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 812294671, startOffset = 14142, endOffset = 17488)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopShortcutsDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(812294671);
      ComposerKt.sourceInformation($composer, "C(DesktopShortcutsDialog)N(onDismiss)346@14322L3164,346@14234L3252:DesktopQuickSearch.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(812294671, $dirty, -1, "com.music.bitchord.desktop.DesktopShortcutsDialog (DesktopQuickSearch.kt:344)");
         }

         boolean mac = DesktopPlatform.INSTANCE.isMac();
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            480,
            true,
            true,
            ComposableLambdaKt.rememberComposableLambda(-1526017648, true, DesktopQuickSearchKt::DesktopShortcutsDialog$lambda$0, $composer, 54),
            $composer,
            28080 | 14 & $dirty,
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
         var10000.updateScope(DesktopQuickSearchKt::DesktopShortcutsDialog$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1863811114, startOffset = 17510, endOffset = 18095)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ShortcutGroup(String title, List<Pair<String, String>> rows, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1863811114);
      ComposerKt.sourceInformation($composer, "C(ShortcutGroup)N(title,rows)414@17583L21,*416@17650L437:DesktopQuickSearch.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(rows) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1863811114, $dirty, -1, "com.music.bitchord.desktop.ShortcutGroup (DesktopQuickSearch.kt:413)");
         }

         SectionCaption(title, $composer, 14 & $dirty);
         Iterable $this$forEach$iv = rows;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            Pair var9 = (Pair)element$iv;
            int var10/* $VF was: $i$a$-forEach-DesktopQuickSearchKt$ShortcutGroup$1 */ = 0;
            String keys = (String)var9.component1();
            String action = (String)var9.component2();
            Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 10;
            int $i$f$getDp = 0;
            float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            $this$dp$iv = 5;
            $i$f$getDp = 0;
            Modifier var48 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
            Modifier modifier$iv$iv = var48;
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
            int var36/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$iv >> 6;
            Composer $composerx = $composer$ivx;
            RowScope $this$ShortcutGroup_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            int var40/* $VF was: $i$a$-Row-DesktopQuickSearchKt$ShortcutGroup$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerx, -721312562, "C422@17889L10,420@17821L189,426@18023L29,427@18065L12:DesktopQuickSearch.kt#crriy5"
            );
            TextStyle $this$dp$ivx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
            long var42 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            Modifier var44 = RowScope.weight$default($this$ShortcutGroup_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               action, var44, var42, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$dp$ivx, $composerx, 384, 0, 131064
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 12;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            KeyCap(keys, $composerx, 0);
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(DesktopQuickSearchKt::ShortcutGroup$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -299360210, startOffset = 18117, endOffset = 18507)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void KeyCap(String label, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-299360210);
      ComposerKt.sourceInformation($composer, "C(KeyCap)N(label)436@18200L10,434@18149L356:DesktopQuickSearch.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-299360210, $dirty, -1, "com.music.bitchord.desktop.KeyCap (DesktopQuickSearch.kt:433)");
         }

         TextStyle var4 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(),
            0L,
            0L,
            null,
            null,
            null,
            FontFamily.Companion.getMonospace(),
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
            16777183,
            null
         );
         long var5 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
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
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         Modifier var7 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, var7, var5, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var4, $composer, 384 | 14 & $dirty, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var16 = $composer.endRestartGroup();
      if (var16 != null) {
         var16.updateScope(DesktopQuickSearchKt::KeyCap$lambda$0);
      }
   }

   private static final Unit DesktopQuickSearchOverlay$lambda$22$0$0() {
      return Unit.INSTANCE;
   }

   private static final Unit DesktopQuickSearchOverlay$lambda$22$2$0$0$0(MutableState $query$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopQuickSearchOverlay$lambda$2($query$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Object DesktopQuickSearchOverlay$lambda$22$2$0$2$0$0(int var0, QuickSearchRow row) {
      Intrinsics.checkNotNullParameter(row, "row");
      return row.getKey();
   }

   private static final Unit DesktopQuickSearchOverlay$lambda$22$2$0$2$0(
      List $rows,
      int $active,
      Function1 $onPlaySong,
      Function1 $onOpenBrowse,
      Function1 $onOpenRecent,
      Function1 $onSearchAll,
      Function0 $onDismiss,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope $this$itemsIndexed_u24default$iv = $this$LazyColumn;
      List items$iv = $rows;
      Function2 key$iv = DesktopQuickSearchKt::DesktopQuickSearchOverlay$lambda$22$2$0$2$0$0;
      int $i$f$itemsIndexed = 0;
      $this$itemsIndexed_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopQuickSearchKt$DesktopQuickSearchOverlay$lambda$22$2$0$2$0$$inlined$itemsIndexed$default$1(key$iv, items$iv) : null,
         new DesktopQuickSearchKt$DesktopQuickSearchOverlay$lambda$22$2$0$2$0$$inlined$itemsIndexed$default$2(items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996,
            true,
            new DesktopQuickSearchKt$DesktopQuickSearchOverlay$lambda$22$2$0$2$0$$inlined$itemsIndexed$default$3(
               items$iv, $active, $onPlaySong, $onOpenBrowse, $onOpenRecent, $onSearchAll, $onDismiss
            )
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DesktopQuickSearchOverlay$lambda$1(MutableState<String> $query$delegate) {
      State $this$getValue$iv = $query$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopQuickSearchOverlay$lambda$2(MutableState<String> $query$delegate, String var1) {
      MutableState $this$setValue$iv = $query$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final List<SearchResult> DesktopQuickSearchOverlay$lambda$4(MutableState<List<SearchResult>> $results$delegate) {
      State $this$getValue$iv = $results$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<SearchResult>)$this$getValue$iv.getValue();
   }

   private static final void DesktopQuickSearchOverlay$lambda$5(MutableState<List<SearchResult>> $results$delegate, List<? extends SearchResult> var1) {
      MutableState $this$setValue$iv = $results$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopQuickSearchOverlay$lambda$7(MutableState<Boolean> $loading$delegate) {
      State $this$getValue$iv = $loading$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopQuickSearchOverlay$lambda$8(MutableState<Boolean> $loading$delegate, boolean var1) {
      MutableState $this$setValue$iv = $loading$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final int DesktopQuickSearchOverlay$lambda$10(MutableState<Integer> $selected$delegate) {
      State $this$getValue$iv = $selected$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final void DesktopQuickSearchOverlay$lambda$11(MutableState<Integer> $selected$delegate, int var1) {
      MutableState $this$setValue$iv = $selected$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final List<SearchHistoryEntity> DesktopQuickSearchOverlay$lambda$12(State<? extends List<SearchHistoryEntity>> $recent$delegate) {
      State $this$getValue$iv = $recent$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<SearchHistoryEntity>)$this$getValue$iv.getValue();
   }

   private static final void DesktopQuickSearchOverlay$choose(
      Function1<? super Song, Unit> $onPlaySong,
      Function1<? super BrowseItem, Unit> $onOpenBrowse,
      Function1<? super SearchHistoryEntity, Unit> $onOpenRecent,
      Function1<? super String, Unit> $onSearchAll,
      Function0<Unit> $onDismiss,
      QuickSearchRow row
   ) {
      QuickSearchRow var6 = row;
      if (var6 instanceof QuickSearchRow.Track) {
         $onPlaySong.invoke(((QuickSearchRow.Track)row).getSong());
      } else if (var6 instanceof QuickSearchRow.Browse) {
         $onOpenBrowse.invoke(((QuickSearchRow.Browse)row).getItem());
      } else if (var6 instanceof QuickSearchRow.Recent) {
         $onOpenRecent.invoke(((QuickSearchRow.Recent)row).getEntity());
      } else {
         if (!(var6 instanceof QuickSearchRow.SearchAll)) {
            throw new NoWhenBranchMatchedException();
         }

         $onSearchAll.invoke(((QuickSearchRow.SearchAll)row).getTerm());
      }

      $onDismiss.invoke();
   }

   private static final void DesktopQuickSearchOverlay$submit(
      List<? extends QuickSearchRow> rows,
      int active,
      Function1<? super Song, Unit> $onPlaySong,
      Function1<? super BrowseItem, Unit> $onOpenBrowse,
      Function1<? super SearchHistoryEntity, Unit> $onOpenRecent,
      Function1<? super String, Unit> $onSearchAll,
      Function0<Unit> $onDismiss
   ) {
      QuickSearchRow var10000 = CollectionsKt.getOrNull(rows, active);
      if (var10000 != null) {
         QuickSearchRow p0 = var10000;
         int var8/* $VF was: $i$a$-let-DesktopQuickSearchKt$DesktopQuickSearchOverlay$submit$1 */ = 0;
         DesktopQuickSearchOverlay$choose($onPlaySong, $onOpenBrowse, $onOpenRecent, $onSearchAll, $onDismiss, p0);
      }
   }

   private static final Unit DesktopQuickSearchOverlay$lambda$23(
      Function0 $onDismiss,
      Function1 $onPlaySong,
      Function1 $onOpenBrowse,
      Function1 $onOpenRecent,
      Function1 $onSearchAll,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopQuickSearchOverlay(
         $onDismiss, $onPlaySong, $onOpenBrowse, $onOpenRecent, $onSearchAll, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit QuickSearchRowView$lambda$1(
      QuickSearchRow $row, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      QuickSearchRowView($row, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit SectionCaption$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
      SectionCaption($text, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1526017648, startOffset = 14322, endOffset = 17486)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopShortcutsDialog$lambda$0(
      boolean $mac, Function0 $onDismiss, ColumnScope $this$DesktopDialogPanel, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer,
         "C347@14364L17,347@14389L17,347@14332L635,362@15027L34,363@15101L17,364@15152L21,360@14976L2249,405@17283L17,405@17234L246:DesktopQuickSearch.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1526017648, $dirty, -1, "com.music.bitchord.desktop.DesktopShortcutsDialog.<anonymous> (DesktopQuickSearch.kt:347)");
         }

         Modifier modifier$iv = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float horizontalArrangement$iv = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var55 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp), $composer, 6
         );
         $i$f$getDpx = 20;
         int $i$f$getDpxx = 0;
         float var60 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var65 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         modifier$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, horizontalArrangement$iv, var60, var55, var65);
         Composer var61 = $composer;
         $i$f$getDpx = 0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var61, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var61, 14 & $i$f$getDpx >> 3 | 112 & $i$f$getDpx >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var61;
         int $changed$iv$iv = 112 & $i$f$getDpx << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var29/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $i$f$getDpx >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopShortcutsDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopQuickSearchKt$DesktopShortcutsDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1802907203, "C350@14571L10,348@14451L193,355@14823L10,353@14657L300:DesktopQuickSearch.kt#crriy5");
         String $this$dp$ivx = DesktopStrings.INSTANCE.get("keyboard_shortcuts", "Keyboard shortcuts");
         TextStyle $i$f$getDpxxxx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         long var36 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivx, null, var36, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$getDpxxxx, $composerx, 384, 0, 131066
         );
         $this$dp$ivx = DesktopStrings.INSTANCE.get("keyboard_shortcuts_footer", "They work anywhere in the window, including while typing.");
         $i$f$getDpxxxx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         var36 = DesktopAppKt.getDesktopSecondary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivxx = 2;
         int $i$f$getDpxxxxx = 0;
         Modifier var40 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivx, var40, var36, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$getDpxxxx, $composerx, 432, 0, 131064
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var61);
         int $this$dp$ivxxx = 460;
         int $i$f$getDpxxxxxx = 0;
         var10000 = Modifier.Companion
            .then(
               DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
                  $this$DesktopDialogPanel, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.0F, false, $composer, 48 | 14 & $dirty, 6
               )
            );
         int $this$dp$ivxxxx = 22;
         int $i$f$getDpxxxxxxx = 0;
         modifier$iv = ScrollKt.verticalScroll$default(
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000,
               DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx), $composer, 6
               ),
               0.0F,
               2,
               null
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         Composer var62 = $composer;
         int $changed$ivx = 0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var62, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var62, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$iv = measurePolicy$ivx;
         $composer$iv$iv = var62;
         $changed$iv$iv = 112 & $changed$ivx << 3;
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
         var26/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var29/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$ivx >> 6;
         $composerx = $composer$iv;
         $this$DesktopShortcutsDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         var33/* $VF was: $i$a$-Column-DesktopQuickSearchKt$DesktopShortcutsDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -109493465, "C366@15200L376,374@15589L544,383@16146L499,394@16658L514,403@17185L30:DesktopQuickSearch.kt#crriy5"
         );
         String var130 = DesktopStrings.INSTANCE.get("shortcuts_playback", "Playback");
         Pair[] var119 = new Pair[]{
            TuplesKt.to("⏯", DesktopStrings.INSTANCE.get("shortcut_play_pause", "Play or pause")),
            TuplesKt.to("⏭", DesktopStrings.INSTANCE.get("shortcut_next", "Next track")),
            TuplesKt.to("⏮", DesktopStrings.INSTANCE.get("shortcut_previous", "Previous track"))
         };
         ShortcutGroup(var130, CollectionsKt.listOf(var119), $composerx, 0);
         String var131 = DesktopStrings.INSTANCE.get("shortcuts_navigation", "Navigation");
         Pair[] var120 = new Pair[]{
            TuplesKt.to($mac ? "⌘K" : "Ctrl+K", DesktopStrings.INSTANCE.get("shortcut_quick_search", "Quick search")),
            TuplesKt.to($mac ? "⌘F" : "Ctrl+F", DesktopStrings.INSTANCE.get("shortcut_search_page", "Go to the search field")),
            TuplesKt.to("Alt+←", DesktopStrings.INSTANCE.get("shortcut_back", "Back")),
            TuplesKt.to($mac ? "⌘," : "Ctrl+,", DesktopStrings.INSTANCE.get("shortcut_settings", "Settings"))
         };
         ShortcutGroup(var131, CollectionsKt.listOf(var120), $composerx, 0);
         String var132 = DesktopStrings.INSTANCE.get("shortcuts_window", "Window");
         List var121 = CollectionsKt.createListBuilder();
         List var125 = var121;
         String var128 = var132;
         int var37/* $VF was: $i$a$-buildList-DesktopQuickSearchKt$DesktopShortcutsDialog$1$2$1 */ = 0;
         var125.add(TuplesKt.to("F11", DesktopStrings.INSTANCE.get("shortcut_fullscreen", "Fullscreen")));
         var125.add(TuplesKt.to($mac ? "⌘W" : "Alt+F4", DesktopStrings.INSTANCE.get("shortcut_close", "Close the window")));
         if ($mac) {
            var125.add(TuplesKt.to("⌘M", DesktopStrings.INSTANCE.get("shortcut_minimise", "Minimise")));
         }

         ShortcutGroup(var128, CollectionsKt.build(var121), $composerx, 0);
         String var133 = DesktopStrings.INSTANCE.get("shortcuts_layers", "Panels");
         Pair[] var122 = new Pair[]{
            TuplesKt.to("Ctrl+Q", DesktopStrings.INSTANCE.get("shortcut_queue", "Show or hide the queue")),
            TuplesKt.to("Ctrl+L", DesktopStrings.INSTANCE.get("shortcut_lyrics", "Show or hide the lyrics")),
            TuplesKt.to("Esc", DesktopStrings.INSTANCE.get("shortcut_escape", "Close the panel that is open")),
            TuplesKt.to($mac ? "⌘/" : "Ctrl+/", DesktopStrings.INSTANCE.get("shortcut_help", "This list"))
         };
         ShortcutGroup(var133, CollectionsKt.listOf(var122), $composerx, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxx = 14;
         int $i$f$getDpxxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)), $composerx, 6
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var62);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxxx = 20;
         int $i$f$getDpxxxxxxxxx = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), $composer, 6
         );
         int $this$dp$ivxxxxxxx = 14;
         int $i$f$getDpxxxxxxxxxx = 0;
         modifier$iv = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)
         );
         Composer var63 = $composer;
         $changed$ivx = 0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var63, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivx, verticalAlignment$iv, var63, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$iv = measurePolicy$ivxx;
         $composer$iv$iv = var63;
         $changed$iv$iv = 112 & $changed$ivx << 3;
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
         var26/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var29/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$ivx >> 6;
         $composerx = $composer$iv;
         RowScope $this$DesktopShortcutsDialog_u24lambda_u240_u242 = RowScopeInstance.INSTANCE;
         var33/* $VF was: $i$a$-Column-DesktopQuickSearchKt$DesktopShortcutsDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2014304984, "C406@17335L27,407@17375L95:DesktopQuickSearch.kt#crriy5");
         SpacerKt.Spacer(RowScope.weight$default($this$DesktopShortcutsDialog_u24lambda_u240_u242, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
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
            ComposableSingletons$DesktopQuickSearchKt.INSTANCE.getLambda$1054126257$desktopApp(),
            $composerx,
            805306368,
            510
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var63);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopShortcutsDialog$lambda$1(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopShortcutsDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ShortcutGroup$lambda$1(String $title, List $rows, int $$changed, Composer $composer, int $force) {
      ShortcutGroup($title, $rows, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit KeyCap$lambda$0(String $label, int $$changed, Composer $composer, int $force) {
      KeyCap($label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
