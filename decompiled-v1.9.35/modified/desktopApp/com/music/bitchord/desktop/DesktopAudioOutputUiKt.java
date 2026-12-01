package com.music.bitchord.desktop;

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
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.BluetoothKt;
import androidx.compose.material.icons.rounded.PhoneIphoneKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material.icons.rounded.UsbKt;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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
   d1 = "\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a3\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\f\u001a\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002",
   d2 = {
         "DesktopAudioOutputDialog",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "OutputRow",
         "name",
         "",
         "description",
         "chosen",
         "",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "outputGlyph",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "desktopApp",
         "selected",
         "changes",
         ""
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAudioOutputUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAudioOutputUi.kt\ncom/music/bitchord/desktop/DesktopAudioOutputUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1128#2,6:133\n1128#2,6:252\n1128#2,6:259\n122#3:139\n122#3:140\n122#3:173\n122#3:174\n122#3:211\n122#3:212\n122#3:219\n122#3:251\n99#4:141\n96#4,9:142\n106#4:216\n81#5,6:151\n88#5,6:166\n81#5,6:185\n88#5,6:200\n96#5:209\n96#5:215\n81#5,6:229\n88#5,6:244\n96#5:268\n391#6,9:157\n400#6:172\n391#6,9:191\n400#6,3:206\n401#6,2:213\n391#6,9:235\n400#6:250\n401#6,2:266\n87#7:175\n84#7,9:176\n94#7:210\n87#7:220\n85#7,8:221\n94#7:269\n85#8:217\n85#8:218\n2068#9:258\n2069#9:265\n*S KotlinDebug\n*F\n+ 1 DesktopAudioOutputUi.kt\ncom/music/bitchord/desktop/DesktopAudioOutputUiKt\n*L\n48#1:133,6\n66#1:252,6\n71#1:259,6\n85#1:139\n87#1:140\n94#1:173\n96#1:174\n110#1:211\n111#1:212\n50#1:219\n61#1:251\n82#1:141\n82#1:142,9\n82#1:216\n82#1:151,6\n82#1:166,6\n97#1:185,6\n97#1:200,6\n97#1:209\n82#1:215\n50#1:229,6\n50#1:244,6\n50#1:268\n82#1:157,9\n82#1:172\n97#1:191,9\n97#1:206,3\n82#1:213,2\n50#1:235,9\n50#1:250\n50#1:266,2\n97#1:175\n97#1:176,9\n97#1:210\n50#1:220\n50#1:221,8\n50#1:269\n46#1:217\n47#1:218\n70#1:258\n70#1:265\n*E\n"
)
public final class DesktopAudioOutputUiKt {
   @FunctionKeyMeta(key = 92075471, startOffset = 1901, endOffset = 3447)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAudioOutputDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(92075471);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAudioOutputDialog)N(onDismiss)45@2004L16,46@2068L16,47@2103L53,48@2219L1226,48@2161L1284:DesktopAudioOutputUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(92075471, $dirty, -1, "com.music.bitchord.desktop.DesktopAudioOutputDialog (DesktopAudioOutputUi.kt:44)");
         }

         State selected$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getSelected(), null, $composer, 0, 1);
         State changes$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getChanges(), null, $composer, 0, 1);
         int var7 = DesktopAudioOutputDialog$lambda$1(changes$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -1709779068, "CC(remember):DesktopAudioOutputUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(var7);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var14/* $VF was: $i$a$-cache-DesktopAudioOutputUiKt$DesktopAudioOutputDialog$devices$1 */ = 0;
            Object value$iv = DesktopAudioDevices.INSTANCE.available();
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         List var8 = (List)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List devices = var8;
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            440,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(-947422000, true, DesktopAudioOutputUiKt::DesktopAudioOutputDialog$lambda$3, $composer, 54),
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

      ScopeUpdateScope var17 = $composer.endRestartGroup();
      if (var17 != null) {
         var17.updateScope(DesktopAudioOutputUiKt::DesktopAudioOutputDialog$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 1319640057, startOffset = 3469, endOffset = 4711)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void OutputRow(String name, String description, boolean chosen, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1319640057);
      ComposerKt.sourceInformation($composer, "C(OutputRow)N(name,description,chosen,onClick)85@3670L38,86@3743L17,81@3562L1147:DesktopAudioOutputUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(name) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(description) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(chosen) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1319640057, $dirty, -1, "com.music.bitchord.desktop.OutputRow (DesktopAudioOutputUi.kt:80)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopRowClickable(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            false,
            onClick,
            $composer,
            896 & $dirty >> 3,
            1
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var73 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var73;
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
         RowScope $this$OutputRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopAudioOutputUiKt$OutputRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 330293116, "C89@3853L193,95@4055L29,96@4093L439:DesktopAudioOutputUi.kt#crriy5");
         ImageVector $this$dp$ivx = outputGlyph(name, description);
         long var36 = chosen ? DesktopAppleArtistUiKt.getDesktopAppleText() : DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 18;
         int $i$f$getDpx = 0;
         Modifier $composer$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, null, $composer$ivxx, var36, $composerx, 432, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 12;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         Modifier var78 = RowScope.weight$default($this$OutputRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var86 = $composerx;
         $this$dp$ivxx = 0;
         $i$f$getDpx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var86, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var86, 14 & $this$dp$ivxx >> 3 | 112 & $this$dp$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var78;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var86;
         int $changed$iv$ivx = 112 & $this$dp$ivxx << 3;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var60/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $this$dp$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$OutputRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Column-DesktopAudioOutputUiKt$OutputRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -437313567, "C97@4135L58:DesktopAudioOutputUi.kt#crriy5");
         int var65 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            name, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, var65, false, 1, 0, null, null, $composerxx, 14 & $dirty, 24960, 241662
         );
         if (!StringsKt.isBlank(description)) {
            $composerxx.startReplaceGroup(-437199643);
            ComposerKt.sourceInformation($composerxx, "102@4381L10,99@4254L254");
            long var66 = DesktopAppKt.getDesktopSecondary();
            TextStyle var68 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            int var69 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               description,
               null,
               var66,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var69,
               false,
               1,
               0,
               null,
               var68,
               $composerxx,
               384 | 14 & $dirty >> 3,
               24960,
               110586
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-436941661);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var86);
         if (chosen) {
            $composerx.startReplaceGroup(330965815);
            ComposerKt.sourceInformation($composerx, "109@4567L29,110@4609L84");
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxx = 10;
            $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
            );
            $this$dp$ivx = BitChordIcons.INSTANCE.getCheck();
            var36 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var10000 = Modifier.Companion;
            $this$dp$ivxx = 18;
            $i$f$getDpx = 0;
            $composer$ivxx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, null, $composer$ivxx, var36, $composerx, 3504, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(331109965);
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

      ScopeUpdateScope var95 = $composer.endRestartGroup();
      if (var95 != null) {
         var95.updateScope(DesktopAudioOutputUiKt::OutputRow$lambda$1);
      }
   }

   private static final ImageVector outputGlyph(String name, String description) {
      String var3 = name + " " + description;
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var4 = var3.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var4, "toLowerCase(...)");
      String text = var4;
      return StringsKt.contains$default(text, "headphone", false, 2, null)
            || StringsKt.contains$default(text, "headset", false, 2, null)
            || StringsKt.contains$default(text, "airpods", false, 2, null)
         ? BitChordIcons.INSTANCE.getHeadphones()
         : (
            StringsKt.contains$default(text, "bluetooth", false, 2, null) || StringsKt.contains$default(text, "wireless", false, 2, null)
               ? BluetoothKt.getBluetooth(Rounded.INSTANCE)
               : (
                  StringsKt.contains$default(text, "hdmi", false, 2, null)
                        || StringsKt.contains$default(text, "display", false, 2, null)
                        || StringsKt.contains$default(text, " tv", false, 2, null)
                        || StringsKt.contains$default(text, "television", false, 2, null)
                     ? TvKt.getTv(Rounded.INSTANCE)
                     : (
                        !StringsKt.contains$default(text, "usb", false, 2, null) && !StringsKt.contains$default(text, "dac", false, 2, null)
                           ? (
                              !StringsKt.contains$default(text, "iphone", false, 2, null)
                                    && !StringsKt.contains$default(text, "phone", false, 2, null)
                                    && !StringsKt.contains$default(text, "mobile", false, 2, null)
                                 ? BitChordIcons.INSTANCE.getSpeaker()
                                 : PhoneIphoneKt.getPhoneIphone(Rounded.INSTANCE)
                           )
                           : UsbKt.getUsb(Rounded.INSTANCE)
                     )
               )
         );
   }

   private static final Unit DesktopAudioOutputDialog$lambda$3$0$0$0(Function0 $onDismiss) {
      DesktopAudioDevices.INSTANCE.select("");
      $onDismiss.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAudioOutputDialog$lambda$3$0$1$0$0(DesktopAudioDevice $device, Function0 $onDismiss) {
      DesktopAudioDevices.INSTANCE.select($device.getId());
      $onDismiss.invoke();
      return Unit.INSTANCE;
   }

   private static final String DesktopAudioOutputDialog$lambda$0(State<String> $selected$delegate) {
      State $this$getValue$iv = $selected$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final int DesktopAudioOutputDialog$lambda$1(State<Integer> $changes$delegate) {
      State $this$getValue$iv = $changes$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   @FunctionKeyMeta(key = -947422000, startOffset = 2219, endOffset = 3445)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioOutputDialog$lambda$3(
      Function0 $onDismiss, List $devices, State $selected$delegate, ColumnScope $this$DesktopDialogPanel, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C49@2266L17,49@2229L1210:DesktopAudioOutputUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-947422000, $changed, -1, "com.music.bitchord.desktop.DesktopAudioOutputDialog.<anonymous> (DesktopAudioOutputUi.kt:49)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var57 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $i$f$getDp = 4;
         int $i$f$getDpx = 0;
         androidx.compose.foundation.layout.Arrangement.Vertical var60 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var60, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var57;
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
         ColumnScope $this$DesktopAudioOutputDialog_u24lambda_u243_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-DesktopAudioOutputUiKt$DesktopAudioOutputDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1608857288, "C52@2476L10,50@2368L190,58@2752L10,55@2571L216,60@2800L30,65@3052L122,61@2843L331:DesktopAudioOutputUi.kt#crriy5"
         );
         String $this$forEach$iv = DesktopStrings.INSTANCE.get("audio_output", "Audio output");
         TextStyle $i$f$forEach = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         FontWeight invalid$iv = FontWeight.Companion.getBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$forEach$iv,
            null,
            0L,
            null,
            0L,
            null,
            invalid$iv,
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
            $i$f$forEach,
            $composerx,
            1572864,
            0,
            131006
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopStrings.INSTANCE.get("d_audio_output_subtitle", "Changes take effect immediately."),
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
            384,
            0,
            131066
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerx, 6
         );
         String var76 = DesktopStrings.INSTANCE.get("d_system_default", "System default");
         String var78 = "";
         boolean var10002 = Intrinsics.areEqual(DesktopAudioOutputDialog$lambda$0($selected$delegate), "");
         ComposerKt.sourceInformationMarkerStart($composerx, 1333595648, "CC(remember):DesktopAudioOutputUi.kt#9igjgp");
         Composer var66 = $composerx;
         boolean invalid$ivx = $composerx.changed($onDismiss);
         int $i$f$cache = 0;
         Object it$iv = var66.rememberedValue();
         int var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var40 = var10002;
            String var41 = "";
            String var42 = var76;
            int var43/* $VF was: $i$a$-cache-DesktopAudioOutputUiKt$DesktopAudioOutputDialog$1$1$1 */ = 0;
            Function0 var44 = DesktopAudioOutputUiKt::DesktopAudioOutputDialog$lambda$3$0$0$0;
            var76 = var42;
            var78 = var41;
            var10002 = var40;
            Object value$iv = var44;
            var66.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function0 var63 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         OutputRow(var76, var78, var10002, var63, $composerx, 48);
         $composerx.startReplaceGroup(1333600336);
         ComposerKt.sourceInformation($composerx, "*70@3306L109,70@3231L184");
         Iterable $this$forEach$ivx = $devices;
         int $i$f$forEachx = 0;

         for (Object element$iv : $this$forEach$ivx) {
            it$iv = (DesktopAudioDevice)element$iv;
            var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            String var77 = ((DesktopAudioDevice)it$iv).getName();
            String var79 = ((DesktopAudioDevice)it$iv).getDescription();
            var10002 = Intrinsics.areEqual(DesktopAudioOutputDialog$lambda$0($selected$delegate), ((DesktopAudioDevice)it$iv).getId());
            ComposerKt.sourceInformationMarkerStart($composerx, -1283220958, "CC(remember):DesktopAudioOutputUi.kt#9igjgp");
            Composer var73 = $composerx;
            boolean invalid$ivxx = $composerx.changed(it$iv) | $composerx.changed($onDismiss);
            int $i$f$cachex = 0;
            Object it$ivx = var73.rememberedValue();
            int var48/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
               var10003 = it$ivx;
            } else {
               boolean var49 = var10002;
               String var50 = var79;
               String var51 = var77;
               int var52/* $VF was: $i$a$-cache-DesktopAudioOutputUiKt$DesktopAudioOutputDialog$1$1$2$1 */ = 0;
               Function0 var53 = DesktopAudioOutputUiKt::DesktopAudioOutputDialog$lambda$3$0$1$0$0;
               var77 = var51;
               var79 = var50;
               var10002 = var49;
               Object value$iv = var53;
               var73.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var55 = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            OutputRow(var77, var79, var10002, var55, $composerx, 0);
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

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAudioOutputDialog$lambda$4(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopAudioOutputDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit OutputRow$lambda$1(
      String $name, String $description, boolean $chosen, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      OutputRow($name, $description, $chosen, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
