package com.music.bitchord.desktop;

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
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\b\u001a \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¨\u0006\u0010²\u0006\u0016\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u0012X\u008a\u0084\u0002",
   d2 = {
         "DesktopDownloadManagerDialog",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DownloadRow",
         "item",
         "Lcom/music/bitchord/desktop/DesktopDownloadItem;",
         "(Lcom/music/bitchord/desktop/DesktopDownloadItem;Landroidx/compose/runtime/Composer;I)V",
         "summary",
         "",
         "total",
         "",
         "failed",
         "busy",
         "",
         "desktopApp",
         "active",
         ""
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopDownloadManagerUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadManagerUi.kt\ncom/music/bitchord/desktop/DesktopDownloadManagerUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,185:1\n1128#2,3:186\n1131#2,3:190\n1128#2,6:301\n1128#2,6:356\n1128#2,6:362\n1128#2,6:455\n1128#2,6:461\n1128#2,6:509\n1221#3:189\n1987#3,4:193\n1960#3,3:197\n122#4:200\n122#4:233\n122#4:234\n122#4:300\n122#4:307\n122#4:308\n122#4:346\n122#4:347\n122#4:386\n122#4:471\n122#4:507\n122#4:508\n122#4:515\n122#4:516\n99#5:201\n96#5,9:202\n99#5:313\n95#5,10:314\n106#5:351\n106#5:371\n99#5:387\n96#5,9:388\n106#5:470\n99#5:517\n96#5,9:518\n106#5:552\n81#6,6:211\n88#6,6:226\n81#6,6:245\n88#6,6:260\n81#6,6:278\n88#6,6:293\n96#6:311\n81#6,6:324\n88#6,6:339\n96#6:350\n96#6:354\n96#6:370\n81#6,6:397\n88#6,6:412\n81#6,6:429\n88#6,6:444\n96#6:453\n96#6:469\n81#6,6:481\n88#6,6:496\n96#6:505\n81#6,6:527\n88#6,6:542\n96#6:551\n391#7,9:217\n400#7:232\n391#7,9:251\n400#7:266\n391#7,9:284\n400#7:299\n401#7,2:309\n391#7,9:330\n400#7:345\n401#7,2:348\n401#7,2:352\n401#7,2:368\n391#7,9:403\n400#7:418\n391#7,9:435\n400#7,3:450\n401#7,2:467\n391#7,9:487\n400#7,3:502\n391#7,9:533\n400#7,3:548\n87#8:235\n84#8,9:236\n87#8:267\n83#8,10:268\n94#8:312\n94#8:355\n87#8:419\n84#8,9:420\n94#8:454\n168#9,13:372\n85#10:385\n70#11:472\n68#11,8:473\n77#11:506\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadManagerUi.kt\ncom/music/bitchord/desktop/DesktopDownloadManagerUiKt\n*L\n48#1:186,3\n48#1:190,3\n137#1:301,6\n169#1:356,6\n173#1:362,6\n66#1:455,6\n70#1:461,6\n84#1:509,6\n48#1:189\n49#1:193,4\n50#1:197,3\n99#1:200\n104#1:233\n107#1:234\n132#1:300\n138#1:307\n144#1:308\n155#1:346\n157#1:347\n54#1:386\n77#1:471\n82#1:507\n83#1:508\n88#1:515\n89#1:516\n98#1:201\n98#1:202,9\n150#1:313\n150#1:314,10\n150#1:351\n98#1:371\n53#1:387\n53#1:388,9\n53#1:470\n89#1:517\n89#1:518,9\n89#1:552\n98#1:211,6\n98#1:226,6\n108#1:245,6\n108#1:260,6\n122#1:278,6\n122#1:293,6\n122#1:311\n150#1:324,6\n150#1:339,6\n150#1:350\n108#1:354\n98#1:370\n53#1:397,6\n53#1:412,6\n57#1:429,6\n57#1:444,6\n57#1:453\n53#1:469\n77#1:481,6\n77#1:496,6\n77#1:505\n89#1:527,6\n89#1:542,6\n89#1:551\n98#1:217,9\n98#1:232\n108#1:251,9\n108#1:266\n122#1:284,9\n122#1:299\n122#1:309,2\n150#1:330,9\n150#1:345\n150#1:348,2\n108#1:352,2\n98#1:368,2\n53#1:403,9\n53#1:418\n57#1:435,9\n57#1:450,3\n53#1:467,2\n77#1:487,9\n77#1:502,3\n89#1:533,9\n89#1:548,3\n108#1:235\n108#1:236,9\n122#1:267\n122#1:268,10\n122#1:312\n108#1:355\n57#1:419\n57#1:420,9\n57#1:454\n85#1:372,13\n47#1:385\n77#1:472\n77#1:473,8\n77#1:506\n*E\n"
)
public final class DesktopDownloadManagerUiKt {
   @FunctionKeyMeta(key = 1660086195, startOffset = 1942, endOffset = 4279)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopDownloadManagerDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(1660086195);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopDownloadManagerDialog)N(onDismiss)46@2046L16,47@2079L74,51@2360L1917,51@2302L1975:DesktopDownloadManagerUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1660086195, $dirty, -1, "com.music.bitchord.desktop.DesktopDownloadManagerDialog (DesktopDownloadManagerUi.kt:45)");
         }

         State active$delegate = SnapshotStateKt.collectAsState(DesktopDownloadQueue.INSTANCE.getActive(), null, $composer, 0, 1);
         Map failed = DesktopDownloadManagerDialog$lambda$0(active$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1909971037, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
         Composer $this$any$iv = $composer;
         boolean invalid$iv = $composer.changed(failed);
         int $i$f$cache = 0;
         Object it$iv = $this$any$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var13/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$items$1 */ = 0;
            Iterable $this$sortedBy$iv = DesktopDownloadManagerDialog$lambda$0(active$delegate).values();
            int $i$f$sortedBy = 0;
            Object value$iv = CollectionsKt.sortedWith(
               $this$sortedBy$iv, new DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$lambda$1$$inlined$sortedBy$1()
            );
            $this$any$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         List busy = (List)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List items = busy;
         var $this$count$iv = items;
         int $i$f$count = 0;
         int var33;
         if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            var33 = 0;
         } else {
            invalid$iv = (boolean)0;

            for (Object element$iv : $this$count$iv) {
               DesktopDownloadItem it = (DesktopDownloadItem)element$iv;
               int var31/* $VF was: $i$a$-count-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$failed$1 */ = 0;
               if (it.getState() instanceof DesktopDownloadState.Failed) {
                  if (++invalid$iv < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            var33 = invalid$iv;
         }

         int failedx = var33;
         var $this$any$ivx = items;
         invalid$iv = (boolean)0;
         boolean var34;
         if ($this$any$ivx instanceof Collection && ((Collection)$this$any$ivx).isEmpty()) {
            var34 = false;
         } else {
            label100: {
               for (Object element$iv : $this$any$ivx) {
                  DesktopDownloadItem it = (DesktopDownloadItem)element$iv;
                  int var32/* $VF was: $i$a$-any-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$busy$1 */ = 0;
                  if (!(it.getState() instanceof DesktopDownloadState.Failed)) {
                     var34 = true;
                     break label100;
                  }
               }

               var34 = false;
            }
         }

         boolean busyx = var34;
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            520,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(634052020, true, DesktopDownloadManagerUiKt::DesktopDownloadManagerDialog$lambda$4, $composer, 54),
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

      ScopeUpdateScope var35 = $composer.endRestartGroup();
      if (var35 != null) {
         var35.updateScope(DesktopDownloadManagerUiKt::DesktopDownloadManagerDialog$lambda$5);
      }
   }

   @FunctionKeyMeta(key = 689406639, startOffset = 4301, endOffset = 7935)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DownloadRow(DesktopDownloadItem item, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(689406639);
      ComposerKt.sourceInformation($composer, "C(DownloadRow)N(item)97@4350L3583:DesktopDownloadManagerUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(689406639, $dirty, -1, "com.music.bitchord.desktop.DownloadRow (DesktopDownloadManagerUi.kt:96)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var110 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var110;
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
         RowScope $this$DownloadRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Row-DesktopDownloadManagerUiKt$DownloadRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1385642118, "C101@4505L148,106@4662L29,107@4700L2699,172@7732L50,172@7711L216:DesktopDownloadManagerUi.kt#crriy5"
         );
         String var184 = item.getSong().getThumbnailUrl();
         Modifier var195 = Modifier.Companion;
         int $this$dp$ivx = 40;
         int $i$f$getDpx = 0;
         Modifier var196 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var195, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 6;
         $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var184,
            ClipKt.clip(
               var196,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            ),
            null,
            null,
            120,
            $composerx,
            24576,
            12
         );
         var10000 = Modifier.Companion;
         $this$dp$ivx = 12;
         $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         Modifier var115 = RowScope.weight$default($this$DownloadRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $i$f$cache = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$cache, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $i$f$cache, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier value$iv = var115;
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
         int var52/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var55/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$DownloadRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var59/* $VF was: $i$a$-Column-DesktopDownloadManagerUiKt$DownloadRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1506759319, "C110@4819L10,108@4742L230:DesktopDownloadManagerUi.kt#crriy5");
         String state = item.getSong().getTitle();
         TextStyle modifier$iv = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         long var62 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int $composer$ivxxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            state,
            null,
            var62,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            $composer$ivxxx,
            false,
            1,
            0,
            null,
            modifier$iv,
            $composerxx,
            384,
            24960,
            110586
         );
         DesktopDownloadState statex = item.getState();
         if (statex instanceof DesktopDownloadState.Queued) {
            $composerxx.startReplaceGroup(1507005520);
            ComposerKt.sourceInformation($composerxx, "118@5171L10,116@5067L189");
            String var138 = DesktopStrings.INSTANCE.get("queued", "Queued");
            TextStyle var142 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            long var66 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var138, null, var66, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var142, $composerxx, 384, 0, 131066
            );
            $composerxx.endReplaceGroup();
         } else if (!(statex instanceof DesktopDownloadState.Running)) {
            if (!(statex instanceof DesktopDownloadState.Failed)) {
               $composerxx.startReplaceGroup(879896665);
               $composerxx.endReplaceGroup();
               throw new NoWhenBranchMatchedException();
            }

            $composerxx.startReplaceGroup(879949940);
            ComposerKt.sourceInformation($composerxx, "149@6704L671");
            Vertical var145 = Alignment.Companion.getCenterVertically();
            Composer var140 = $composerxx;
            int $changed$ivxxxx = 384;
            int $i$f$Rowx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var140, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
               horizontalArrangement$ivx, var145, var140, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
            );
            Modifier var147 = modifier$ivx;
            MeasurePolicy var148 = measurePolicy$ivxx;
            Composer var149 = var140;
            int var150 = 112 & $changed$ivxxxx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var149, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var149, 0));
            CompositionLocalMap localMap$iv$ivxx = var149.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var149, var147);
            Function0 var155 = ComposeUiNode.Companion.getConstructor();
            Composer var156 = var149;
            int var157 = 6 | 896 & var150 << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var156, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var156.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var156.startReusableNode();
            if (var156.getInserting()) {
               var156.createNode(var155);
            } else {
               var156.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var156);
            int var160/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var148, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var161 = 14 & var157 >> 6;
            Composer $composer$ivxxxx = var156;
            int var163/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var164 = 6 | 112 & $changed$ivxxxx >> 6;
            Composer var165 = $composer$ivxxxx;
            RowScope $this$DownloadRow_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
            int var167/* $VF was: $i$a$-Row-DesktopDownloadManagerUiKt$DownloadRow$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var165, -1384661937, "C150@6778L233,156@7032L28,159@7171L10,157@7081L276:DesktopDownloadManagerUi.kt#crriy5"
            );
            ImageVector var172 = ErrorOutlineKt.getErrorOutline(Rounded.INSTANCE);
            long var103 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 13;
            int $i$f$getDpxx = 0;
            Modifier var180 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var172, null, var180, var103, var165, 432, 0);
            var10000 = Modifier.Companion;
            int $this$dp$ivxxx = 4;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), var165, 6
            );
            String var174 = ((DesktopDownloadState.Failed)statex).getReason();
            TextStyle var182 = MaterialTheme.INSTANCE.getTypography(var165, MaterialTheme.$stable).getBodySmall();
            long var106 = DesktopAccentKt.getDesktopAccent();
            $this$dp$ivxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var174, null, var106, null, 0L, null, null, null, 0L, null, null, 0L, $this$dp$ivxx, false, 1, 0, null, var182, var165, 0, 24960, 110586
            );
            ComposerKt.sourceInformationMarkerEnd(var165);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            var156.endNode();
            ComposerKt.sourceInformationMarkerEnd(var156);
            ComposerKt.sourceInformationMarkerEnd(var149);
            ComposerKt.sourceInformationMarkerEnd(var140);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(879905942);
            ComposerKt.sourceInformation($composerxx, "121@5308L1345");
            Composer var139 = $composerxx;
            int $changed$ivxxxx = 0;
            int $i$f$Columnx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var139, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
            androidx.compose.ui.Alignment.Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx, horizontalAlignment$ivx, var139, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
            );
            Modifier modifier$iv$ivx = modifier$ivx;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = var139;
            int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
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
            int var85/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
            int var88/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            ColumnScope $this$DownloadRow_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var92/* $VF was: $i$a$-Column-DesktopDownloadManagerUiKt$DownloadRow$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -858125933, "C128@5621L10,122@5337L377,131@5735L29:DesktopDownloadManagerUi.kt#crriy5");
            String $this$dp$ivxx = ((DesktopDownloadState.Running)statex).getFraction() > 0.0F
               ? "Downloading · " + (int)(((DesktopDownloadState.Running)statex).getFraction() * 100) + "%"
               : "Downloading";
            TextStyle $i$f$getDpxx = MaterialTheme.INSTANCE.getTypography($composerxxx, MaterialTheme.$stable).getBodySmall();
            long var95 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$dp$ivxx, null, var95, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $i$f$getDpxx, $composerxxx, 384, 0, 131066
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxxx = 4;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
               $composerxxx,
               6
            );
            if (((DesktopDownloadState.Running)statex).getFraction() > 0.0F) {
               $composerxxx.startReplaceGroup(-857527107);
               ComposerKt.sourceInformation($composerxxx, "136@6060L18,135@5996L311");
               ComposerKt.sourceInformationMarkerStart($composerxxx, 1912003024, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
               Composer var176 = $composerxxx;
               boolean invalid$iv = $composerxxx.changedInstance(statex);
               int $i$f$cachex = 0;
               Object it$iv = var176.rememberedValue();
               int var100/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var187;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var187 = it$iv;
               } else {
                  int var101/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DownloadRow$1$1$1$1 */ = 0;
                  Object value$ivx = DesktopDownloadManagerUiKt::DownloadRow$lambda$0$0$0$0$0;
                  var176.updateRememberedValue(value$ivx);
                  var187 = value$ivx;
               }

               Function0 var169 = (Function0)var187;
               ComposerKt.sourceInformationMarkerEnd($composerxxx);
               Modifier var197 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               int $this$dp$ivxxxx = 3;
               int $i$f$getDpxxxx = 0;
               ProgressIndicatorKt.LinearProgressIndicator_GJbTh5U/* $VF was: LinearProgressIndicator-GJbTh5U */(
                  var169,
                  SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var197, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)),
                  DesktopAccentKt.getDesktopAccent(),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  0,
                  0.0F,
                  null,
                  $composerxxx,
                  3120,
                  112
               );
               $composerxxx.endReplaceGroup();
            } else {
               $composerxxx.startReplaceGroup(-857166856);
               ComposerKt.sourceInformation($composerxxx, "142@6361L252");
               var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
               int $this$dp$ivxxxx = 3;
               int $i$f$getDpxxxx = 0;
               ProgressIndicatorKt.LinearProgressIndicator_rIrjwxo/* $VF was: LinearProgressIndicator-rIrjwxo */(
                  SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)),
                  DesktopAccentKt.getDesktopAccent(),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  0,
                  0.0F,
                  $composerxxx,
                  390,
                  24
               );
               $composerxxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var139);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($i$f$cache);
         if (!(item.getState() instanceof DesktopDownloadState.Failed)) {
            $composerx.startReplaceGroup(-1382576777);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1382814144);
            ComposerKt.sourceInformation($composerx, "168@7490L49,168@7469L223");
            ComposerKt.sourceInformationMarkerStart($composerx, 2033603996, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
            Composer var121 = $composerx;
            boolean invalid$iv = $composer.changedInstance(item);
            int $i$f$cachex = 0;
            $changed$ivxx = (int)var121.rememberedValue();
            $i$f$Column = 0;
            Object var192;
            if (!invalid$iv && $changed$ivxx != Composer.Companion.getEmpty()) {
               var192 = $changed$ivxx;
            } else {
               int var131/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DownloadRow$1$2 */ = 0;
               Object value$ivx = DesktopDownloadManagerUiKt::DownloadRow$lambda$0$1$0;
               var121.updateRememberedValue(value$ivx);
               var192 = value$ivx;
            }

            Function0 var116 = (Function0)var192;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            IconButtonKt.IconButton(
               var116,
               null,
               false,
               null,
               null,
               null,
               ComposableSingletons$DesktopDownloadManagerUiKt.INSTANCE.getLambda$_1801208078$desktopApp/* $VF was: getLambda$-1801208078$desktopApp */(),
               $composerx,
               1572864,
               62
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerStart($composerx, 2033611741, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
         Composer var122 = $composerx;
         boolean invalid$iv = $composer.changedInstance(item);
         int $i$f$cachex = 0;
         $changed$ivxx = (int)var122.rememberedValue();
         $i$f$Column = 0;
         Object var193;
         if (!invalid$iv && $changed$ivxx != Composer.Companion.getEmpty()) {
            var193 = $changed$ivxx;
         } else {
            int var132/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DownloadRow$1$3 */ = 0;
            Object value$ivx = DesktopDownloadManagerUiKt::DownloadRow$lambda$0$2$0;
            var122.updateRememberedValue(value$ivx);
            var193 = value$ivx;
         }

         Function0 var117 = (Function0)var193;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         IconButtonKt.IconButton(
            var117,
            null,
            false,
            null,
            null,
            null,
            ComposableSingletons$DesktopDownloadManagerUiKt.INSTANCE.getLambda$_1506440595$desktopApp/* $VF was: getLambda$-1506440595$desktopApp */(),
            $composerx,
            1572864,
            62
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

      ScopeUpdateScope var194 = $composer.endRestartGroup();
      if (var194 != null) {
         var194.updateScope(DesktopDownloadManagerUiKt::DownloadRow$lambda$1);
      }
   }

   @NotNull
   public static final String summary(int total, int failed, boolean busy) {
      return total == 0
         ? "Nothing downloading"
         : (failed > 0 && !busy ? (failed == 1 ? "1 download failed" : failed + " downloads failed") : (total == 1 ? "1 track" : total + " tracks"));
   }

   private static final Object DesktopDownloadManagerDialog$lambda$4$2$0$0(DesktopDownloadItem it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getSong().getVideoId();
   }

   private static final Unit DesktopDownloadManagerDialog$lambda$4$2$0(List $items, LazyListScope $this$LazyColumn) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope $this$items_u24default$iv = $this$LazyColumn;
      List items$iv = $items;
      Function1 key$iv = DesktopDownloadManagerUiKt::DesktopDownloadManagerDialog$lambda$4$2$0$0;
      Function1 contentType$iv = DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$lambda$4$2$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$lambda$4$2$0$$inlined$items$default$2(key$iv, items$iv) : null,
         new DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$lambda$4$2$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$lambda$4$2$0$$inlined$items$default$4(items$iv)
         )
      );
      return Unit.INSTANCE;
   }

   private static final Map<String, DesktopDownloadItem> DesktopDownloadManagerDialog$lambda$0(
      State<? extends Map<String, DesktopDownloadItem>> $active$delegate
   ) {
      State $this$getValue$iv = $active$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Map<String, DesktopDownloadItem>)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = 634052020, startOffset = 2360, endOffset = 4277)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopDownloadManagerDialog$lambda$4(
      List $items, boolean $busy, int $failed, Function0 $onDismiss, ColumnScope $this$DesktopDialogPanel, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C52@2370L1073,87@3999L30,88@4038L233:DesktopDownloadManagerUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               634052020, $changed, -1, "com.music.bitchord.desktop.DesktopDownloadManagerDialog.<anonymous> (DesktopDownloadManagerUi.kt:52)"
            );
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float horizontalArrangement$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 8;
         int $i$f$getDpx = 0;
         float var97 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 16;
         int $i$f$getDpxx = 0;
         float var103 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 8;
         int $i$f$getDpxxx = 0;
         float var109 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         modifier$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, horizontalArrangement$iv, var103, var97, var109);
         Vertical var98 = Alignment.Companion.getCenterVertically();
         Composer var104 = $composer;
         int $changed$iv = 384;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var104, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var98, var104, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var104;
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
         Composer $composer$iv = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopDownloadManagerDialog_u24lambda_u244_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1114438143, "C56@2559L427:DesktopDownloadManagerUi.kt#crriy5");
         Modifier modifier$ivx = RowScope.weight$default($this$DesktopDownloadManagerDialog_u24lambda_u244_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer invalid$iv = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            invalid$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, invalid$iv, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier var42 = modifier$ivx;
         Object value$iv = measurePolicy$ivx;
         Composer $composer$iv$ivx = invalid$iv;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var42);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopDownloadManagerDialog_u24lambda_u244_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 70073830, "C57@2674L10,57@2605L112,60@2837L10,58@2734L238:DesktopDownloadManagerUi.kt#crriy5");
         String var63 = DesktopStrings.INSTANCE.get("downloads", "Downloads");
         TextStyle var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleLarge();
         long var65 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var63, null, var65, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var64, $composerxx, 384, 0, 131066
         );
         var63 = summary($items.size(), $failed, $busy);
         var64 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         var65 = $failed > 0 && !$busy ? DesktopAppKt.getDesktopDestructive() : DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var63, null, var65, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var64, $composerxx, 0, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(invalid$iv);
         if ($busy) {
            $composerx.startReplaceGroup(-1114012638);
            ComposerKt.sourceInformation($composerx, "65@3048L31,65@3027L168");
            DesktopDownloadQueue var167 = DesktopDownloadQueue.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composerx, -451576809, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
            Composer var177 = $composerx;
            boolean invalid$ivx = $composerx.changedInstance(var167);
            $changed$ivxx = 0;
            $i$f$Column = (int)var177.rememberedValue();
            int var179/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var187;
            if (!invalid$ivx && $i$f$Column != Composer.Companion.getEmpty()) {
               var187 = $i$f$Column;
            } else {
               int var181/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1$2 */ = 0;
               value$iv = new Function0<Unit>(var167) {
                  public final void invoke() {
                     ((DesktopDownloadQueue)this.receiver).cancelAll();
                  }
               };
               var177.updateRememberedValue(value$iv);
               var187 = value$iv;
            }

            KFunction var175 = (KFunction)var187;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ButtonKt.TextButton(
               (Function0<Unit>)var175,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopDownloadManagerUiKt.INSTANCE.getLambda$_1100465040$desktopApp/* $VF was: getLambda$-1100465040$desktopApp */(),
               $composerx,
               805306368,
               510
            );
            $composerx.endReplaceGroup();
         } else if ($items.isEmpty()) {
            $composerx.startReplaceGroup(-1113598230);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1113784664);
            ComposerKt.sourceInformation($composerx, "69@3278L35,69@3257L162");
            DesktopDownloadQueue var166 = DesktopDownloadQueue.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composerx, -451569445, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
            Composer var176 = $composerx;
            boolean invalid$ivx = $composerx.changedInstance(var166);
            $changed$ivxx = 0;
            $i$f$Column = (int)var176.rememberedValue();
            int var178/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (!invalid$ivx && $i$f$Column != Composer.Companion.getEmpty()) {
               var10000 = $i$f$Column;
            } else {
               int var180/* $VF was: $i$a$-cache-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1$3 */ = 0;
               value$iv = new Function0<Unit>(var166) {
                  public final void invoke() {
                     ((DesktopDownloadQueue)this.receiver).clearFinished();
                  }
               };
               var176.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            KFunction var174 = (KFunction)var10000;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ButtonKt.TextButton(
               (Function0<Unit>)var174,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopDownloadManagerUiKt.INSTANCE.getLambda$_2079742631$desktopApp/* $VF was: getLambda$-2079742631$desktopApp */(),
               $composerx,
               805306368,
               510
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var104);
         if ($items.isEmpty()) {
            $composer.startReplaceGroup(-221327799);
            ComposerKt.sourceInformation($composer, "76@3488L205");
            Modifier var190 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 96;
            int $i$f$getDpxxxx = 0;
            modifier$iv = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var190, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            Alignment var92 = Alignment.Companion.getCenter();
            Composer var106 = $composer;
            $changed$iv = 54;
            $i$f$getDpxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var106, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var92, propagateMinConstraints$iv);
            modifier$iv$iv = modifier$iv;
            measurePolicy$iv$iv = measurePolicy$ivxx;
            $composer$iv$iv = var106;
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
            var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
            $composer$iv = $composer$iv$iv$iv;
            var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedx = 6 | 112 & $changed$iv >> 6;
            $composerx = $composer$iv;
            BoxScope $this$DesktopDownloadManagerDialog_u24lambda_u244_u241 = BoxScopeInstance.INSTANCE;
            var34/* $VF was: $i$a$-Row-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, -816572015, "C77@3586L93:DesktopDownloadManagerUi.kt#crriy5");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               DesktopStrings.INSTANCE.get("nothing_downloading", "Nothing downloading."),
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
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(var106);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-221093067);
            ComposerKt.sourceInformation($composer, "83@3879L101,80@3723L257");
            Modifier var188 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 360;
            int $i$f$getDpxxxx = 0;
            var188 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var188, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
            );
            Object var10001 = null;
            Object var10002 = null;
            boolean var10003 = false;
            int $this$dp$ivxx = 2;
            int $i$f$getDpxxxxx = 0;
            androidx.compose.foundation.layout.Arrangement.Vertical var10004 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            Object var10005 = null;
            Object var10006 = null;
            boolean var10007 = false;
            Object var10008 = null;
            ComposerKt.sourceInformationMarkerStart($composer, -561316103, "CC(remember):DesktopDownloadManagerUi.kt#9igjgp");
            Composer var90 = $composer;
            boolean invalid$ivx = $composer.changedInstance($items);
            $i$f$getDp = 0;
            $changed$iv = (int)var90.rememberedValue();
            $i$f$getDpxx = 0;
            Object var10009;
            if (!invalid$ivx && $changed$iv != Composer.Companion.getEmpty()) {
               var10009 = $changed$iv;
            } else {
               Object var75 = null;
               boolean var74 = false;
               Object var73 = null;
               Object var72 = null;
               androidx.compose.foundation.layout.Arrangement.Vertical var71 = var10004;
               boolean var70 = false;
               Object var69 = null;
               Object var68 = null;
               Modifier var67 = var188;
               $i$f$getDpxxx = 0;
               Function1 var76 = DesktopDownloadManagerUiKt::DesktopDownloadManagerDialog$lambda$4$2$0;
               var188 = var67;
               var10001 = var68;
               var10002 = var69;
               var10003 = var70;
               var10004 = var71;
               var10005 = var72;
               var10006 = var73;
               var10007 = var74;
               var10008 = var75;
               Object value$ivx = var76;
               var90.updateRememberedValue(value$ivx);
               var10009 = value$ivx;
            }

            Function1 var80 = (Function1)var10009;
            ComposerKt.sourceInformationMarkerEnd($composer);
            LazyDslKt.LazyColumn(
               var188,
               (LazyListState)var10001,
               (PaddingValues)var10002,
               var10003,
               var10004,
               (androidx.compose.ui.Alignment.Horizontal)var10005,
               (FlingBehavior)var10006,
               var10007,
               (OverscrollEffect)var10008,
               var80,
               $composer,
               24582,
               494
            );
            $composer.endReplaceGroup();
         }

         Modifier var191 = Modifier.Companion;
         int $this$dp$ivx = 12;
         int $i$f$getDpxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var191, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composer, 6
         );
         var191 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxx = 20;
         int $i$f$getDpxxxxx = 0;
         float var193 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         int $this$dp$ivxxx = 8;
         int $i$f$getDpxxxxxx = 0;
         modifier$iv = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var191, var193, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
         );
         Composer var107 = $composer;
         $changed$iv = 6;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var107, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivxx = Arrangement.INSTANCE.getStart();
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
            horizontalArrangement$ivxx, verticalAlignment$iv, var107, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$iv = measurePolicy$ivxx;
         $composer$iv$iv = var107;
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
         var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$iv;
         $this$DesktopDownloadManagerDialog_u24lambda_u244_u240 = RowScopeInstance.INSTANCE;
         var34/* $VF was: $i$a$-Row-DesktopDownloadManagerUiKt$DesktopDownloadManagerDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1436100781, "C89@4126L27,90@4166L95:DesktopDownloadManagerUi.kt#crriy5");
         SpacerKt.Spacer(
            RowScope.weight$default($this$DesktopDownloadManagerDialog_u24lambda_u244_u240, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0
         );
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
            ComposableSingletons$DesktopDownloadManagerUiKt.INSTANCE.getLambda$233903244$desktopApp(),
            $composerx,
            805306368,
            510
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var107);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopDownloadManagerDialog$lambda$5(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopDownloadManagerDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final float DownloadRow$lambda$0$0$0$0$0(DesktopDownloadState $state) {
      return ((DesktopDownloadState.Running)$state).getFraction();
   }

   private static final Unit DownloadRow$lambda$0$1$0(DesktopDownloadItem $item) {
      DesktopDownloadQueue.INSTANCE.retry($item.getSong().getVideoId());
      return Unit.INSTANCE;
   }

   private static final Unit DownloadRow$lambda$0$2$0(DesktopDownloadItem $item) {
      DesktopDownloadQueue.INSTANCE.cancel($item.getSong().getVideoId());
      return Unit.INSTANCE;
   }

   private static final Unit DownloadRow$lambda$1(DesktopDownloadItem $item, int $$changed, Composer $composer, int $force) {
      DownloadRow($item, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
