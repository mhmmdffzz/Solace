package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0010\u001aW\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0012\u001a&\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0016H\u0000\u001aT\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\b2\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0002\b\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010 ¨\u0006!²\u0006\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\bX\u008a\u0084\u0002",
   d2 = {
         "DesktopLyricsSourcesDialog",
         "",
         "order",
         "",
         "",
         "enabled",
         "",
         "prioritizeSyllables",
         "",
         "onReorder",
         "Lkotlin/Function1;",
         "onToggle",
         "onPrioritizeSyllables",
         "onReset",
         "Lkotlin/Function0;",
         "onDismiss",
         "(Ljava/util/List;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "ReorderableSourceList",
         "(Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "reorderTargetSlot",
         "",
         "heights",
         "",
         "from",
         "dragPx",
         "CheckableRow",
         "title",
         "subtitle",
         "checked",
         "leading",
         "Landroidx/compose/runtime/Composable;",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "desktopApp",
         "liveOrder",
         "dragged",
         "totalDrag",
         "startIndex",
         "startOrder",
         "hovered"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopLyricsSourcesUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLyricsSourcesUi.kt\ncom/music/bitchord/desktop/DesktopLyricsSourcesUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,313:1\n1128#2,6:314\n1128#2,6:320\n1128#2,6:326\n1128#2,6:332\n1128#2,6:338\n1128#2,6:344\n1128#2,6:387\n1128#2,6:393\n1128#2,6:431\n1128#2,6:446\n1128#2,6:608\n1128#2,6:654\n87#3:350\n83#3,10:351\n87#3:399\n84#3,9:400\n94#3:440\n94#3:445\n87#3:488\n84#3,9:489\n94#3:523\n87#3:533\n84#3,9:534\n94#3:570\n87#3:572\n84#3,9:573\n94#3:607\n81#4,6:361\n88#4,6:376\n81#4,6:409\n88#4,6:424\n96#4:439\n96#4:444\n81#4,6:465\n88#4,6:480\n81#4,6:498\n88#4,6:513\n96#4:522\n96#4:529\n81#4,6:543\n88#4,6:558\n96#4:569\n81#4,6:582\n88#4,6:597\n96#4:606\n81#4,6:625\n88#4,6:640\n96#4:649\n391#5,9:367\n400#5:382\n391#5,9:415\n400#5:430\n401#5,2:437\n401#5,2:442\n391#5,9:471\n400#5:486\n391#5,9:504\n400#5,3:519\n401#5,2:527\n391#5,9:549\n400#5:564\n401#5,2:567\n391#5,9:588\n400#5,3:603\n391#5,9:631\n400#5,3:646\n2077#6,2:383\n296#6,2:385\n2079#6:441\n75#7:452\n75#7:532\n75#7:565\n122#8:453\n122#8:454\n122#8:487\n122#8:524\n122#8:525\n122#8:526\n122#8:531\n122#8:566\n122#8:571\n122#8:614\n122#8:653\n99#9:455\n96#9,9:456\n106#9:530\n99#9:615\n96#9,9:616\n106#9:650\n59#10:651\n90#11:652\n85#12:660\n117#12,2:661\n85#12:663\n117#12,2:664\n85#12:666\n117#12,2:667\n85#12:669\n117#12,2:670\n85#12:672\n117#12,2:673\n85#12:675\n*S KotlinDebug\n*F\n+ 1 DesktopLyricsSourcesUi.kt\ncom/music/bitchord/desktop/DesktopLyricsSourcesUiKt\n*L\n126#1:314,6\n127#1:320,6\n128#1:326,6\n129#1:332,6\n131#1:338,6\n133#1:344,6\n154#1:387,6\n156#1:393,6\n181#1:431,6\n270#1:446,6\n107#1:608,6\n189#1:654,6\n141#1:350\n141#1:351,10\n150#1:399\n150#1:400,9\n150#1:440\n141#1:445\n287#1:488\n287#1:489,9\n287#1:523\n66#1:533\n66#1:534,9\n66#1:570\n93#1:572\n93#1:573,9\n93#1:607\n141#1:361,6\n141#1:376,6\n150#1:409,6\n150#1:424,6\n150#1:439\n141#1:444\n273#1:465,6\n273#1:480,6\n287#1:498,6\n287#1:513,6\n287#1:522\n273#1:529\n66#1:543,6\n66#1:558,6\n66#1:569\n93#1:582,6\n93#1:597,6\n93#1:606\n110#1:625,6\n110#1:640,6\n110#1:649\n141#1:367,9\n141#1:382\n150#1:415,9\n150#1:430\n150#1:437,2\n141#1:442,2\n273#1:471,9\n273#1:486\n287#1:504,9\n287#1:519,3\n273#1:527,2\n66#1:549,9\n66#1:564\n66#1:567,2\n93#1:588,9\n93#1:603,3\n110#1:631,9\n110#1:646,3\n142#1:383,2\n146#1:385,2\n142#1:441\n272#1:452\n69#1:532\n85#1:565\n276#1:453\n280#1:454\n285#1:487\n303#1:524\n306#1:525\n308#1:526\n67#1:531\n86#1:566\n96#1:571\n110#1:614\n188#1:653\n273#1:455\n273#1:456,9\n273#1:530\n110#1:615\n110#1:616,9\n110#1:650\n154#1:651\n154#1:652\n126#1:660\n126#1:661,2\n127#1:663\n127#1:664,2\n128#1:666\n128#1:667,2\n129#1:669\n129#1:670,2\n133#1:672\n133#1:673,2\n271#1:675\n*E\n"
)
public final class DesktopLyricsSourcesUiKt {
   @FunctionKeyMeta(key = -1749955510, startOffset = 2449, endOffset = 5509)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopLyricsSourcesDialog(
      @NotNull List<String> order,
      @NotNull Set<String> enabled,
      boolean prioritizeSyllables,
      @NotNull Function1<? super List<String>, Unit> onReorder,
      @NotNull Function1<? super String, Unit> onToggle,
      @NotNull Function1<? super Boolean, Unit> onPrioritizeSyllables,
      @NotNull Function0<Unit> onReset,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(order, "order");
      Intrinsics.checkNotNullParameter(enabled, "enabled");
      Intrinsics.checkNotNullParameter(onReorder, "onReorder");
      Intrinsics.checkNotNullParameter(onToggle, "onToggle");
      Intrinsics.checkNotNullParameter(onPrioritizeSyllables, "onPrioritizeSyllables");
      Intrinsics.checkNotNullParameter(onReset, "onReset");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-1749955510);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopLyricsSourcesDialog)N(order,enabled,prioritizeSyllables,onReorder,onToggle,onPrioritizeSyllables,onReset,onDismiss)64@2801L2706,64@2743L2764:DesktopLyricsSourcesUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(order) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(enabled) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(prioritizeSyllables) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onReorder) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onToggle) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onPrioritizeSyllables) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onReset) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1749955510, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricsSourcesDialog (DesktopLyricsSourcesUi.kt:63)");
         }

         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            420,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(-217901847, true, DesktopLyricsSourcesUiKt::DesktopLyricsSourcesDialog$lambda$0, $composer, 54),
            $composer,
            24624 | 14 & $dirty >> 21,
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
         var10000.updateScope(DesktopLyricsSourcesUiKt::DesktopLyricsSourcesDialog$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1990322829, startOffset = 5576, endOffset = 11378)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ReorderableSourceList(
      List<String> order,
      Set<String> enabled,
      Function1<? super List<String>, Unit> onReorder,
      Function1<? super String, Unit> onToggle,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(1990322829);
      ComposerKt.sourceInformation(
         $composer,
         "C(ReorderableSourceList)N(order,enabled,onReorder,onToggle)125@5750L41,126@5811L42,127@5875L31,128@5929L30,130@6019L47,132@6138L54,140@6393L4983:DesktopLyricsSourcesUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(order) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(enabled) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onReorder) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onToggle) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1990322829, $dirty, -1, "com.music.bitchord.desktop.ReorderableSourceList (DesktopLyricsSourcesUi.kt:124)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1439797558, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer totalDrag$delegate = $composer;
         boolean invalid$iv = $composer.changed(order);
         int $i$f$cache = 0;
         Object it$iv = totalDrag$delegate.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var14/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$liveOrder$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(order, null, 2, null);
            totalDrag$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState dragged$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState liveOrder$delegate = dragged$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 1439799511, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var103 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var103.rememberedValue();
         int var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var127/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$dragged$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var103.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var101 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         dragged$delegate = var101;
         ComposerKt.sourceInformationMarkerStart($composer, 1439801548, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var107 = $composer;
         it$iv = false;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var107.rememberedValue();
         int var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$totalDrag$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(0.0F, null, 2, null);
            var107.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var104 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState totalDrag$delegatex = var104;
         ComposerKt.sourceInformationMarkerStart($composer, 1439803275, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var135/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$startIndex$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var108 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState startIndex$delegate = var108;
         ComposerKt.sourceInformationMarkerStart($composer, 1439806172, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var118 = $composer;
         boolean invalid$ivxxx = false;
         var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var135/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var118.rememberedValue();
         int var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (var135/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$heights$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateMapOf();
            var118.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var135/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         }

         SnapshotStateMap var113 = (SnapshotStateMap)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SnapshotStateMap heights = var113;
         ComposerKt.sourceInformationMarkerStart($composer, 1439809987, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var125 = $composer;
         boolean invalid$ivxxxx = false;
         var135/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var125.rememberedValue();
         int var144/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$startOrder$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
            var125.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
         }

         MutableState var119 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState startOrder$delegate = var119;
         Composer var138 = $composer;
         byte var142 = 0;
         var144/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var138, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var138, 14 & var142 >> 3 | 112 & var142 >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var138;
         int $changed$iv$iv = 112 & var142 << 3;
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
         int var36/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var142 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$ReorderableSourceList_u24lambda_u2416 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$ReorderableSourceList$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -123584384, "C:DesktopLyricsSourcesUi.kt#crriy5");
         $composerx.startReplaceGroup(134561049);
         ComposerKt.sourceInformation($composerx, "");
         Iterable $this$forEachIndexed$iv = ReorderableSourceList$lambda$1(liveOrder$delegate);
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var46 = index$iv++;
            if (var46 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            String name = (String)item$iv;
            int slot = var46;
            int var49/* $VF was: $i$a$-forEachIndexed-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1 */ = 0;
            $composerx.startMovableGroup(815289589, name);
            ComposerKt.sourceInformation($composerx, "");
            Iterable $this$firstOrNull$iv = DesktopLyricsClient.INSTANCE.getSources$desktopApp();
            int $i$f$firstOrNull = 0;
            Iterator modifier$ivx = $this$firstOrNull$iv.iterator();

            while (true) {
               if (!modifier$ivx.hasNext()) {
                  var10000 = null;
                  break;
               }

               Object element$iv = modifier$ivx.next();
               DesktopLyricsClient.Source it = (DesktopLyricsClient.Source)element$iv;
               int var55/* $VF was: $i$a$-firstOrNull-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$source$1 */ = 0;
               if (Intrinsics.areEqual(it.getName(), name)) {
                  var10000 = element$iv;
                  break;
               }
            }

            DesktopLyricsClient.Source source = (DesktopLyricsClient.Source)var10000;
            if (source != null) {
               $composerx.startReplaceGroup(-495695292);
               ComposerKt.sourceInformation($composerx, "153@7063L39,155@7208L613,149@6840L4488");
               boolean checked = enabled.contains(name);
               boolean dragging = Intrinsics.areEqual(name, ReorderableSourceList$lambda$4(dragged$delegate));
               Modifier var178 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               ComposerKt.sourceInformationMarkerStart($composerx, 815300304, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
               Composer var153 = $composerx;
               boolean invalid$ivxxxxx = $composerx.changed(name);
               int $i$f$cachex = 0;
               Object it$ivx = var153.rememberedValue();
               int var58/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
               Object var182;
               if (!invalid$ivxxxxx && it$ivx != Composer.Companion.getEmpty()) {
                  var182 = (Function1)it$ivx;
               } else {
                  Modifier var59 = var178;
                  int var60/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$1 */ = 0;
                  var182 = DesktopLyricsSourcesUiKt::ReorderableSourceList$lambda$16$0$1$0;
                  var178 = var59;
                  Object value$iv = var182;
                  var153.updateRememberedValue(value$iv);
                  var182 = (Function1)value$iv;
               }

               Function1 var150 = var182;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               var178 = ZIndexModifierKt.zIndex(OnRemeasuredModifierKt.onSizeChanged(var178, var150), dragging ? 1.0F : 0.0F);
               ComposerKt.sourceInformationMarkerStart($composerx, 815305518, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
               var153 = $composerx;
               invalid$ivxxxxx = $composerx.changed(dragging) | $composerx.changed(liveOrder$delegate) | $composerx.changed(name);
               $i$f$cachex = 0;
               it$ivx = var153.rememberedValue();
               var58/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
               if (!invalid$ivxxxxx && it$ivx != Composer.Companion.getEmpty()) {
                  var182 = (Function1)it$ivx;
               } else {
                  Modifier var166 = var178;
                  int var167/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$2 */ = 0;
                  var182 = DesktopLyricsSourcesUiKt::ReorderableSourceList$lambda$16$0$2$0;
                  var178 = var166;
                  Object value$iv = var182;
                  var153.updateRememberedValue(value$iv);
                  var182 = (Function1)value$iv;
               }

               Function1 var151 = var182;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               Modifier var152 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  GraphicsLayerModifierKt.graphicsLayer(var178, var151),
                  dragging
                     ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
                     )
                     : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
                  null,
                  2,
                  null
               );
               Composer var161 = $composerx;
               it$ivx = 0;
               var58/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var161, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
               );
               Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
               Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
               MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
                  verticalArrangement$ivx, horizontalAlignment$ivx, var161, 14 & it$ivx >> 3 | 112 & it$ivx >> 3
               );
               Modifier var170 = var152;
               MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
               Composer $composer$iv$ivx = var161;
               int $changed$iv$ivx = 112 & it$ivx << 3;
               int $i$f$Layoutx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
               CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
               Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var170);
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
               Composer $composer$ivx = $composer$iv$iv$ivx;
               int var77/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
               int $changedxx = 6 | 112 & it$ivx >> 6;
               ColumnScope $this$ReorderableSourceList_u24lambda_u2416_u240_u243 = ColumnScopeInstance.INSTANCE;
               int var81/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$3 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerx, -368309638, "C181@8663L2616,180@8605L18,172@8100L3206:DesktopLyricsSourcesUi.kt#crriy5");
               if (slot > 0) {
                  $composerx.startReplaceGroup(1235042236);
                  ComposerKt.sourceInformation($composerx, "171@8058L17");
                  DesktopSurfacesKt.DesktopCardRule(null, $composerx, 0, 1);
                  $composerx.endReplaceGroup();
               } else {
                  $composerx.startReplaceGroup(-368380009);
                  $composerx.endReplaceGroup();
               }

               String var82 = source.getName();
               String var83 = source.getDetail();
               boolean var84 = !checked || enabled.size() > 1;
               String var180 = var82;
               String var185 = var83;
               boolean var10002 = checked;
               boolean var10003 = var84;
               Function2 var10004 = ComposableLambdaKt.rememberComposableLambda(
                  -212283102, true, DesktopLyricsSourcesUiKt::ReorderableSourceList$lambda$16$0$3$0, $composerx, 54
               );
               ComposerKt.sourceInformationMarkerStart($composerx, 1235059741, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
               Composer $this$cache$iv = $composerx;
               boolean invalid$ivxxxxxx = ($dirty & 7168) == 2048 | $composer.changed(name);
               int $i$f$cachexx = 0;
               Object it$ivxx = $this$cache$iv.rememberedValue();
               int var89/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
               Object var10005;
               if (!invalid$ivxxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
                  var10005 = it$ivxx;
               } else {
                  Function2 var90 = var10004;
                  boolean var91 = var84;
                  boolean var92 = checked;
                  String var93 = var83;
                  String var94 = var82;
                  int var95/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$3$2 */ = 0;
                  Function0 var96 = DesktopLyricsSourcesUiKt::ReorderableSourceList$lambda$16$0$3$1$0;
                  var180 = var94;
                  var185 = var93;
                  var10002 = var92;
                  var10003 = var91;
                  var10004 = var90;
                  Object value$iv = var96;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10005 = value$iv;
               }

               Function0 var98 = (Function0)var10005;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               CheckableRow(var180, var185, var10002, var10003, var10004, var98, $composerx, 24576, 0);
               ComposerKt.sourceInformationMarkerEnd($composerx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivx);
               $composer$iv$iv$ivx.endNode();
               ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
               ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
               ComposerKt.sourceInformationMarkerEnd(var161);
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-491246823);
               $composerx.endReplaceGroup();
            }

            $composerx.endMovableGroup();
         }

         $composerx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var138);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var181 = $composer.endRestartGroup();
      if (var181 != null) {
         var181.updateScope(DesktopLyricsSourcesUiKt::ReorderableSourceList$lambda$17);
      }
   }

   public static final int reorderTargetSlot(@NotNull List<Float> heights, int from, float dragPx) {
      Intrinsics.checkNotNullParameter(heights, "heights");
      if (heights.isEmpty()) {
         return 0;
      }

      int start = RangesKt.coerceIn(from, 0, CollectionsKt.getLastIndex(heights));
      int target = start;
      float nearest = Math.abs(dragPx);
      float resting = 0.0F;
      int slot = start + 1;
      int distance = CollectionsKt.getLastIndex(heights);
      if (slot <= distance) {
         while (true) {
            resting += ((Number)heights.get(slot)).floatValue();
            float distancex = Math.abs(dragPx - resting);
            if (distancex <= nearest) {
               nearest = distancex;
               target = slot;
            }

            if (slot == distance) {
               break;
            }

            slot++;
         }
      }

      resting = 0.0F;

      for (int slotx = start - 1; -1 < slotx; slotx--) {
         resting -= ((Number)heights.get(slotx)).floatValue();
         float distancex = Math.abs(dragPx - resting);
         if (distancex < nearest) {
            nearest = distancex;
            target = slotx;
         }
      }

      return target;
   }

   @FunctionKeyMeta(key = 170660406, startOffset = 12293, endOffset = 14058)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void CheckableRow(
      String title,
      String subtitle,
      boolean checked,
      boolean enabled,
      Function2<? super Composer, ? super Integer, Unit> leading,
      Function0<Unit> onClick,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(170660406);
      ComposerKt.sourceInformation(
         $composer,
         "C(CheckableRow)N(title,subtitle,checked,enabled,leading,onClick)269@12501L39,270@12572L25,278@12903L57,279@12995L17,272@12674L1382:DesktopLyricsSourcesUi.kt#crriy5"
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

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(enabled) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(leading) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 8) != 0) {
            enabled = true;
         }

         if ((var8 & 16) != 0) {
            leading = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(170660406, $dirty, -1, "com.music.bitchord.desktop.CheckableRow (DesktopLyricsSourcesUi.kt:268)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 795899613, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer washed = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = washed.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$CheckableRow$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            washed.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         boolean var112;
         if (CheckableRow$lambda$1(hovered$delegatex) && enabled) {
            $composer.startReplaceGroup(795903958);
            ComposerKt.sourceInformation($composer, "271@12662L7");
            CompositionLocal var83 = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
            it$iv = $composer;
            var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 6;
            int $i$f$getCurrent = 0;
            ComposerKt.sourceInformationMarkerStart((Composer)it$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object $i$f$Row = it$iv.consume(var83);
            ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
            invalid$iv = !(Boolean)$i$f$Row;
            $composer.endReplaceGroup();
            var112 = invalid$iv;
         } else {
            $composer.startReplaceGroup(-1096779841);
            $composer.endReplaceGroup();
            var112 = false;
         }

         boolean washedx = var112;
         Modifier var113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         invalid$iv = (boolean)52;
         $i$f$cache = 0;
         Modifier var114 = DesktopSurfacesKt.desktopRowClickable(
            HoverableKt.hoverable(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
                     var113, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 0.0F, 2, null
                  ),
                  washedx ? DesktopSurfacesKt.getDesktopRowHover() : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
                  null,
                  2,
                  null
               ),
               interaction,
               enabled
            ),
            enabled,
            onClick,
            $composer,
            112 & $dirty >> 6 | 896 & $dirty >> 9,
            0
         );
         invalid$iv = (boolean)18;
         $i$f$cache = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), $composer, 6
         );
         invalid$iv = (boolean)9;
         $i$f$cache = 0;
         Modifier var82 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var114, var10001, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv)
         );
         androidx.compose.ui.Alignment.Vertical var89 = Alignment.Companion.getCenterVertically();
         Composer var91 = $composer;
         short var94 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var91, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var89, var91, 14 & var94 >> 3 | 112 & var94 >> 3);
         Modifier modifier$iv$iv = var82;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var91;
         int $changed$iv$iv = 112 & var94 << 3;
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
         int var36/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var94 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$CheckableRow_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Row-DesktopLyricsSourcesUiKt$CheckableRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1244146825, "C286@13196L547,302@13752L29:DesktopLyricsSourcesUi.kt#crriy5");
         if (leading == null) {
            $composerx.startReplaceGroup(-1244164931);
            $composerx.endReplaceGroup();
            var112 = null;
         } else {
            $composerx.startReplaceGroup(-1244164930);
            ComposerKt.sourceInformation($composerx, "*283@13131L4,284@13148L29");
            Function2 it = leading;
            int var42/* $VF was: $i$a$-let-DesktopLyricsSourcesUiKt$CheckableRow$1$1 */ = 0;
            it.invoke($composerx, 0);
            Modifier var116 = Modifier.Companion;
            int $this$dp$iv = 14;
            int $i$f$getDp = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var116, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         }

         Modifier $this$dp$iv = RowScope.weight$default($this$CheckableRow_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         Composer var101 = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var101, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var101, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$ivx = $this$dp$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var101;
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
         int var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var64/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$CheckableRow_u24lambda_u242_u241 = ColumnScopeInstance.INSTANCE;
         int var68/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$CheckableRow$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 195803684, "C289@13305L10,287@13238L255,296@13576L10,294@13506L227:DesktopLyricsSourcesUi.kt#crriy5"
         );
         TextStyle var69 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var70 = enabled ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary();
         int var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title, null, var70, null, 0L, null, null, null, 0L, null, null, 0L, var72, false, 1, 0, null, var69, $composerxx, 14 & $dirty, 24960, 110586
         );
         var69 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         var70 = DesktopAppKt.getDesktopSecondary();
         var72 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle,
            null,
            var70,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var72,
            false,
            2,
            0,
            null,
            var69,
            $composerxx,
            384 | 14 & $dirty >> 3,
            24960,
            110586
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var101);
         Modifier var117 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var117, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         if (checked) {
            $composerx.startReplaceGroup(-1243418574);
            ComposerKt.sourceInformation($composerx, "305@13864L118");
            ImageVector var105 = BitChordIcons.INSTANCE.getCheck();
            String var98 = DesktopStrings.INSTANCE.get("enabled", "Enabled");
            long var73 = DesktopAccentKt.getDesktopAccent();
            Modifier var118 = Modifier.Companion;
            $i$f$Column = 18;
            int $i$f$getDpx = 0;
            Modifier var103 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var118, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var105, var98, var103, var73, $composerx, 384, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1243287692);
            ComposerKt.sourceInformation($composerx, "307@14012L28");
            Modifier var119 = Modifier.Companion;
            int $this$dp$ivxx = 18;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var119, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var91);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var120 = $composer.endRestartGroup();
      if (var120 != null) {
         var120.updateScope(DesktopLyricsSourcesUiKt::CheckableRow$lambda$3);
      }
   }

   private static final Unit DesktopLyricsSourcesDialog$lambda$0$2$0(Function1 $onPrioritizeSyllables, boolean $prioritizeSyllables) {
      $onPrioritizeSyllables.invoke(!$prioritizeSyllables);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -217901847, startOffset = 2801, endOffset = 5507)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLyricsSourcesDialog$lambda$0(
      boolean $prioritizeSyllables,
      Function1 $onPrioritizeSyllables,
      List $order,
      Set $enabled,
      Function1 $onReorder,
      Function1 $onToggle,
      Function0 $onReset,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer,
         "C66@2876L17,68@3069L7,65@2811L1172,95@4405L34,96@4473L21,92@4322L267,100@4598L17,106@5030L47,102@4710L378,108@5097L17,109@5172L17,109@5123L378:DesktopLyricsSourcesUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -217901847, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricsSourcesDialog.<anonymous> (DesktopLyricsSourcesUi.kt:65)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var60 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         CompositionLocal verticalAlignment$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object measurePolicy$iv = $composer$iv.consume(verticalAlignment$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         Horizontal var75 = (Boolean)measurePolicy$iv ? Alignment.Companion.getStart() : Alignment.Companion.getCenterHorizontally();
         $composer$iv = $composer;
         Object it$iv = 0;
         $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, var75, $composer$iv, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier modifier$iv$iv = var60;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
         Composer $composer$iv$iv = $composer$iv;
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
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopLyricsSourcesDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$DesktopLyricsSourcesDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1512461052, "C72@3265L10,70@3153L236,82@3735L10,84@3855L7,76@3402L571:DesktopLyricsSourcesUi.kt#crriy5"
         );
         String var40 = DesktopStrings.INSTANCE.get("lyrics_sources", "Lyrics sources");
         TextStyle var41 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var42 = FontWeight.Companion.getSemiBold();
         long var43 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var40, null, var43, null, 0L, null, var42, null, 0L, null, null, 0L, 0, false, 0, 0, null, var41, $composerx, 1573248, 0, 131002
         );
         var40 = DesktopStrings.INSTANCE
            .get(
               "d_sources_are_tried_in_this_order",
               "Sources are tried in this order. Drag to reorder them. The first source with lyrics wins unless syllable lyrics are prioritized."
            );
         var41 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         long var45 = DesktopAppKt.getDesktopSecondary();
         CompositionLocal this_$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer $this$dp$ivx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$getCurrentx = 0;
         ComposerKt.sourceInformationMarkerStart($this$dp$ivx, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var51 = $this$dp$ivx.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($this$dp$ivx);
         int var52 = (Boolean)var51
            ? TextAlign.Companion.getStart_e0LSkKk/* $VF was: getStart-e0LSkKk */()
            : TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 5;
         $changed$ivxx = 0;
         Modifier var140 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var40,
            var140,
            var45,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var52),
            0L,
            0,
            false,
            0,
            0,
            null,
            var41,
            $composerx,
            432,
            0,
            130040
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 340;
         $i$f$getDp = 0;
         Modifier var62 = ScrollKt.verticalScroll$default(
            var10000.then(
               DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
                  $this$DesktopDialogPanel, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, false, $composer, 48 | 14 & $dirty, 6
               )
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         $composer$iv = $composer;
         it$iv = 0;
         $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$ivx, horizontalAlignment$iv, $composer$iv, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         modifier$iv$iv = var62;
         measurePolicy$iv$iv = measurePolicy$ivx;
         $composer$iv$iv = $composer$iv;
         $changed$iv$iv = 112 & it$iv << 3;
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
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedx = 6 | 112 & it$iv >> 6;
         $composerx = $composer$ivx;
         $this$DesktopLyricsSourcesDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         var39/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$DesktopLyricsSourcesDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 301737389, "C98@4521L58:DesktopLyricsSourcesUi.kt#crriy5");
         ReorderableSourceList($order, $enabled, $onReorder, $onToggle, $composerx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         String var145 = DesktopStrings.INSTANCE.get("prioritize_syllable_lyrics", "Prioritize syllable lyrics");
         String var147 = DesktopStrings.INSTANCE.get("prioritize_syllable_lyrics_subtitle", "Keep searching past a line-synced match for word-by-word lyrics");
         boolean var10002 = $prioritizeSyllables;
         boolean var10003 = false;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1049793912, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var71 = $composer;
         boolean invalid$iv = $composer.changed($onPrioritizeSyllables) | $composer.changed($prioritizeSyllables);
         int $i$f$cache = 0;
         it$iv = var71.rememberedValue();
         $i$f$getCurrent = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var57 = null;
            boolean var56 = false;
            boolean var55 = $prioritizeSyllables;
            String var54 = var147;
            String var53 = var145;
            int var93/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$DesktopLyricsSourcesDialog$1$3 */ = 0;
            Function0 var58 = DesktopLyricsSourcesUiKt::DesktopLyricsSourcesDialog$lambda$0$2$0;
            var145 = var53;
            var147 = var54;
            var10002 = var55;
            var10003 = var56;
            var10004 = var57;
            Object value$iv = var58;
            var71.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var63 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CheckableRow(var145, var147, var10002, var10003, (Function2<? super Composer, ? super Integer, Unit>)var10004, var63, $composer, 0, 24);
         DesktopSurfacesKt.DesktopCardRule(null, $composer, 0, 1);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var66 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $composer$iv = $composer;
         it$iv = 0;
         $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$ivx, $composer$iv, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         modifier$iv$iv = var66;
         measurePolicy$iv$iv = measurePolicy$ivx;
         $composer$iv$iv = $composer$iv;
         $changed$iv$iv = 112 & it$iv << 3;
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
         $changedx = 6 | 112 & it$iv >> 6;
         $composerx = $composer$ivx;
         RowScope $this$DesktopLyricsSourcesDialog_u24lambda_u240_u243 = RowScopeInstance.INSTANCE;
         var39/* $VF was: $i$a$-Column-DesktopLyricsSourcesUiKt$DesktopLyricsSourcesDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 931526290, "C110@5223L120,111@5356L27,112@5396L95:DesktopLyricsSourcesUi.kt#crriy5");
         ButtonKt.TextButton(
            $onReset,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopLyricsSourcesUiKt.INSTANCE.getLambda$1913496040$desktopApp(),
            $composerx,
            805306368,
            510
         );
         SpacerKt.Spacer(RowScope.weight$default($this$DesktopLyricsSourcesDialog_u24lambda_u240_u243, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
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
            ComposableSingletons$DesktopLyricsSourcesUiKt.INSTANCE.getLambda$_328491951$desktopApp/* $VF was: getLambda$-328491951$desktopApp */(),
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

   private static final Unit DesktopLyricsSourcesDialog$lambda$1(
      List $order,
      Set $enabled,
      boolean $prioritizeSyllables,
      Function1 $onReorder,
      Function1 $onToggle,
      Function1 $onPrioritizeSyllables,
      Function0 $onReset,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopLyricsSourcesDialog(
         $order,
         $enabled,
         $prioritizeSyllables,
         $onReorder,
         $onToggle,
         $onPrioritizeSyllables,
         $onReset,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSourceList$lambda$16$0$1$0(SnapshotStateMap $heights, String $name, IntSize it) {
      Map var3 = $heights;
      long var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = it.unbox_impl/* $VF was: unbox-impl */();
      int var6/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      Float var10 = (float)((int)(value$iv$iv & 4294967295L));
      var3.put($name, var10);
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSourceList$lambda$16$0$2$0(
      boolean $dragging,
      String $name,
      MutableState $totalDrag$delegate,
      MutableState $liveOrder$delegate,
      SnapshotStateMap $heights,
      MutableState $startOrder$delegate,
      MutableState $startIndex$delegate,
      GraphicsLayerScope $this$graphicsLayer
   ) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setTranslationY(
         $dragging
            ? ReorderableSourceList$lambda$7($totalDrag$delegate)
               - (
                  ReorderableSourceList$topOf(
                        $heights, ReorderableSourceList$lambda$1($liveOrder$delegate), ReorderableSourceList$lambda$1($liveOrder$delegate).indexOf($name)
                     )
                     - ReorderableSourceList$topOf(
                        $heights, ReorderableSourceList$lambda$14($startOrder$delegate), ReorderableSourceList$lambda$10($startIndex$delegate)
                     )
               )
            : 0.0F
      );
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSourceList$lambda$16$0$3$1$0(Function1 $onToggle, String $name) {
      $onToggle.invoke($name);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -212283102, startOffset = 8663, endOffset = 11279)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ReorderableSourceList$lambda$16$0$3$0(
      final String $name,
      final MutableState $liveOrder$delegate,
      final Function1 $onReorder,
      final List $order,
      final MutableState $dragged$delegate,
      final MutableState $totalDrag$delegate,
      final MutableState $startOrder$delegate,
      final MutableState $startIndex$delegate,
      final SnapshotStateMap $heights,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C188@9079L2135,182@8697L2552:DesktopLyricsSourcesUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -212283102,
               $changed,
               -1,
               "com.music.bitchord.desktop.ReorderableSourceList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopLyricsSourcesUi.kt:182)"
            );
         }

         ImageVector var11 = BitChordIcons.INSTANCE.getGrip();
         String var12 = DesktopStrings.INSTANCE.get("drag_to_reorder", "Drag to reorder");
         long var13 = DesktopAppKt.getDesktopSecondary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         String var10001 = $name;
         ComposerKt.sourceInformationMarkerStart($composer, -2140582663, "CC(remember):DesktopLyricsSourcesUi.kt#9igjgp");
         Composer var28 = $composer;
         boolean invalid$iv = $composer.changed($name)
            | $composer.changed($liveOrder$delegate)
            | $composer.changed($onReorder)
            | $composer.changedInstance($order);
         int $i$f$cache = 0;
         Object it$iv = var28.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var25 = $name;
            Modifier var24 = var10000;
            int var22/* $VF was: $i$a$-cache-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$3$1$1 */ = 0;
            PointerInputEventHandler var26 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = DragGestureDetectorKt.detectDragGestures(
                     $this$pointerInput,
                     <unrepresentable>::invoke$lambda$0,
                     <unrepresentable>::invoke$lambda$1,
                     <unrepresentable>::invoke$lambda$2,
                     <unrepresentable>::invoke$lambda$3,
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$0(
                  String $namex,
                  MutableState $dragged$delegatex,
                  MutableState $totalDrag$delegatex,
                  MutableState $liveOrder$delegatex,
                  MutableState $startOrder$delegatex,
                  MutableState $startIndex$delegatex,
                  Offset it
               ) {
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$5($dragged$delegate, $name);
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$8($totalDrag$delegate, 0.0F);
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$15(
                     $startOrder$delegate, DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$1($liveOrder$delegate)
                  );
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$11(
                     $startIndex$delegate, DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$1($liveOrder$delegate).indexOf($name)
                  );
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$1(Function1 $onReorderx, MutableState $dragged$delegatex, MutableState $liveOrder$delegatex) {
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$5($dragged$delegate, null);
                  $onReorder.invoke(DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$1($liveOrder$delegate));
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$2(List $orderx, MutableState $dragged$delegatex, MutableState $liveOrder$delegatex) {
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$5($dragged$delegate, null);
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$2($liveOrder$delegate, $order);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$3(
                  String $namex,
                  MutableState $totalDrag$delegatex,
                  MutableState $startOrder$delegatex,
                  SnapshotStateMap $heightsx,
                  MutableState $startIndex$delegatex,
                  MutableState $liveOrder$delegatex,
                  PointerInputChange change,
                  Offset amount
               ) {
                  Intrinsics.checkNotNullParameter(change, "change");
                  change.consume();
                  float var10001x = DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$7($totalDrag$delegate);
                  long var8/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = amount.unbox_impl/* $VF was: unbox-impl */();
                  int var10/* $VF was: $i$f$getY-impl */ = 0;
                  long value$iv$iv = var8/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                  int $i$f$unpackFloat2 = 0;
                  int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                  int $i$f$floatFromBits = 0;
                  DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$8($totalDrag$delegate, var10001x + Float.intBitsToFloat(bits$iv$iv$iv));
                  Iterable $this$map$iv = DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$14($startOrder$delegate);
                  var10/* $VF was: $i$f$getY-impl */ = 0;
                  Iterable var25x = $this$map$iv;
                  var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                  $i$f$unpackFloat2 = 0;

                  for (Object item$iv$iv : var25x) {
                     String it = (String)item$iv$iv;
                     Collection var18 = destination$iv$iv;
                     int var17/* $VF was: $i$a$-map-DesktopLyricsSourcesUiKt$ReorderableSourceList$1$1$3$1$1$1$4$layout$1 */ = 0;
                     Float var10000x = (Float)$heights.get(it);
                     var18.add(var10000x != null ? var10000x : 0.0F);
                  }

                  List layout = (List)destination$iv$iv;
                  $this$map$iv = layout;
                  var10/* $VF was: $i$f$getY-impl */ = 0;
                  boolean var37;
                  if ($this$map$iv instanceof Collection && ((Collection)$this$map$iv).isEmpty()) {
                     var37 = true;
                  } else {
                     label57: {
                        for (Object element$iv : $this$map$iv) {
                           float it = ((Number)element$iv).floatValue();
                           bits$iv$iv$iv = 0;
                           if (!(it > 0.0F)) {
                              var37 = false;
                              break label57;
                           }
                        }

                        var37 = true;
                     }
                  }

                  if (var37) {
                     int target = DesktopLyricsSourcesUiKt.reorderTargetSlot(
                        layout,
                        DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$10($startIndex$delegate),
                        DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$7($totalDrag$delegate)
                     );
                     var10/* $VF was: $i$f$getY-impl */ = DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$1($liveOrder$delegate).indexOf($name);
                     if (target != var10/* $VF was: $i$f$getY-impl */) {
                        List var27 = CollectionsKt.toMutableList(DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$1($liveOrder$delegate));
                        destination$iv$iv = var27;
                        MutableState var36 = $liveOrder$delegate;
                        $i$f$unpackFloat2 = 0;
                        destination$iv$iv.remove(var10/* $VF was: $i$f$getY-impl */);
                        destination$iv$iv.add(target, $name);
                        DesktopLyricsSourcesUiKt.ReorderableSourceList$lambda$2(var36, var27);
                     }
                  }

                  return Unit.INSTANCE;
               }
            };
            var10000 = var24;
            var10001 = var25;
            Object value$iv = var26;
            var28.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var27 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var15 = SuspendingPointerInputFilterKt.pointerInput(var10000, var10001, var27);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var11, var12, var15, var13, $composer, 3072, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final List<String> ReorderableSourceList$lambda$1(MutableState<List<String>> $liveOrder$delegate) {
      State $this$getValue$iv = $liveOrder$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<String>)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSourceList$lambda$2(MutableState<List<String>> $liveOrder$delegate, List<String> var1) {
      MutableState $this$setValue$iv = $liveOrder$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String ReorderableSourceList$lambda$4(MutableState<String> $dragged$delegate) {
      State $this$getValue$iv = $dragged$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSourceList$lambda$5(MutableState<String> $dragged$delegate, String var1) {
      MutableState $this$setValue$iv = $dragged$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float ReorderableSourceList$lambda$7(MutableState<Float> $totalDrag$delegate) {
      State $this$getValue$iv = $totalDrag$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final void ReorderableSourceList$lambda$8(MutableState<Float> $totalDrag$delegate, float var1) {
      MutableState $this$setValue$iv = $totalDrag$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final int ReorderableSourceList$lambda$10(MutableState<Integer> $startIndex$delegate) {
      State $this$getValue$iv = $startIndex$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final void ReorderableSourceList$lambda$11(MutableState<Integer> $startIndex$delegate, int var1) {
      MutableState $this$setValue$iv = $startIndex$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final List<String> ReorderableSourceList$lambda$14(MutableState<List<String>> $startOrder$delegate) {
      State $this$getValue$iv = $startOrder$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<String>)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSourceList$lambda$15(MutableState<List<String>> $startOrder$delegate, List<String> var1) {
      MutableState $this$setValue$iv = $startOrder$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float ReorderableSourceList$topOf(SnapshotStateMap<String, Float> heights, List<String> list, int index) {
      float top = 0.0F;
      int slot = 0;

      for (int var5 = RangesKt.coerceAtMost(index, list.size()); slot < var5; slot++) {
         Float var10001 = (Float)heights.get(list.get(slot));
         top += var10001 != null ? var10001 : 0.0F;
      }

      return top;
   }

   private static final Unit ReorderableSourceList$lambda$17(
      List $order, Set $enabled, Function1 $onReorder, Function1 $onToggle, int $$changed, Composer $composer, int $force
   ) {
      ReorderableSourceList($order, $enabled, $onReorder, $onToggle, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final boolean CheckableRow$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit CheckableRow$lambda$3(
      String $title,
      String $subtitle,
      boolean $checked,
      boolean $enabled,
      Function2 $leading,
      Function0 $onClick,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      CheckableRow($title, $subtitle, $checked, $enabled, $leading, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}
