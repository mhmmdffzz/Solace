package com.music.bitchord.desktop;

import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u001aA\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0010\u001a5\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0018\u001a(\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00072\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u001cH\u0003¢\u0006\u0002\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010!\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010%¨\u0006&²\u0006\n\u0010\u0015\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020$X\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002",
   d2 = {
         "DesktopAudioPipelineDialog",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "format",
         "Lcom/music/bitchord/desktop/DesktopStreamFormat;",
         "sourceName",
         "",
         "pipeline",
         "Lcom/music/bitchord/desktop/DesktopAudioPipeline;",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/desktop/DesktopStreamFormat;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopAudioPipeline;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "OutputChooser",
         "(Landroidx/compose/runtime/Composer;I)V",
         "TrackHeader",
         "(Lcom/music/bitchord/data/model/Song;Landroidx/compose/runtime/Composer;I)V",
         "AboutTrackStage",
         "ChoiceRow",
         "name",
         "detail",
         "selected",
         "",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PipelineStage",
         "title",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "PipelineRow",
         "label",
         "value",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "channelLabel",
         "channels",
         "",
         "(Ljava/lang/Integer;)Ljava/lang/String;",
         "desktopApp",
         "changes",
         "bio"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAudioPipelineUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAudioPipelineUi.kt\ncom/music/bitchord/desktop/DesktopAudioPipelineUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,310:1\n1128#2,6:311\n1128#2,6:384\n1128#2,6:391\n1128#2,6:444\n1128#2,6:450\n87#3:317\n83#3,10:318\n87#3:352\n84#3,9:353\n94#3:401\n94#3:405\n87#3:408\n85#3,8:409\n94#3:443\n87#3:489\n84#3,9:490\n94#3:524\n87#3:531\n83#3,10:532\n87#3:566\n84#3,9:567\n94#3:601\n94#3:605\n87#3:647\n85#3,8:648\n94#3:681\n81#4,6:328\n88#4,6:343\n81#4,6:362\n88#4,6:377\n96#4:400\n96#4:404\n81#4,6:417\n88#4,6:432\n96#4:442\n81#4,6:467\n88#4,6:482\n81#4,6:499\n88#4,6:514\n96#4:523\n96#4:529\n81#4,6:542\n88#4,6:557\n81#4,6:576\n88#4,6:591\n96#4:600\n96#4:604\n81#4,6:617\n88#4,6:632\n96#4:642\n81#4,6:656\n88#4,6:671\n96#4:680\n391#5,9:334\n400#5:349\n391#5,9:368\n400#5:383\n401#5,2:398\n401#5,2:402\n391#5,9:423\n400#5:438\n401#5,2:440\n391#5,9:473\n400#5:488\n391#5,9:505\n400#5,3:520\n401#5,2:527\n391#5,9:548\n400#5:563\n391#5,9:582\n400#5,3:597\n401#5,2:602\n391#5,9:623\n400#5:638\n401#5,2:640\n391#5,9:662\n400#5,3:677\n122#6:350\n122#6:351\n122#6:406\n122#6:407\n122#6:456\n122#6:525\n122#6:526\n122#6:564\n122#6:565\n122#6:606\n122#6:639\n122#6:644\n122#6:645\n122#6:646\n122#6:687\n2068#7:390\n2069#7:397\n1#8:439\n99#9:457\n96#9,9:458\n106#9:530\n99#9:607\n96#9,9:608\n106#9:643\n85#10:682\n85#10:683\n85#10:684\n117#10,2:685\n*S KotlinDebug\n*F\n+ 1 DesktopAudioPipelineUi.kt\ncom/music/bitchord/desktop/DesktopAudioPipelineUiKt\n*L\n146#1:311,6\n160#1:384,6\n167#1:391,6\n208#1:444,6\n209#1:450,6\n147#1:317\n147#1:318,10\n155#1:352\n155#1:353,9\n155#1:401\n147#1:405\n176#1:408\n176#1:409,8\n176#1:443\n228#1:489\n228#1:490,9\n228#1:524\n261#1:531\n261#1:532,10\n269#1:566\n269#1:567,9\n269#1:601\n261#1:605\n55#1:647\n55#1:648,8\n55#1:681\n147#1:328,6\n147#1:343,6\n155#1:362,6\n155#1:377,6\n155#1:400\n147#1:404\n176#1:417,6\n176#1:432,6\n176#1:442\n224#1:467,6\n224#1:482,6\n228#1:499,6\n228#1:514,6\n228#1:523\n224#1:529\n261#1:542,6\n261#1:557,6\n269#1:576,6\n269#1:591,6\n269#1:600\n261#1:604\n277#1:617,6\n277#1:632,6\n277#1:642\n55#1:656,6\n55#1:671,6\n55#1:680\n147#1:334,9\n147#1:349\n155#1:368,9\n155#1:383\n155#1:398,2\n147#1:402,2\n176#1:423,9\n176#1:438\n176#1:440,2\n224#1:473,9\n224#1:488\n228#1:505,9\n228#1:520,3\n224#1:527,2\n261#1:548,9\n261#1:563\n269#1:582,9\n269#1:597,3\n261#1:602,2\n277#1:623,9\n277#1:638\n277#1:640,2\n55#1:662,9\n55#1:677,3\n154#1:350\n155#1:351\n177#1:406\n178#1:407\n225#1:456\n247#1:525\n253#1:526\n268#1:564\n269#1:565\n278#1:606\n290#1:639\n60#1:644\n62#1:645\n63#1:646\n217#1:687\n162#1:390\n162#1:397\n224#1:457\n224#1:458,9\n224#1:530\n277#1:607\n277#1:608,9\n277#1:643\n144#1:682\n145#1:683\n208#1:684\n208#1:685,2\n*E\n"
)
public final class DesktopAudioPipelineUiKt {
   @FunctionKeyMeta(key = 1744011782, startOffset = 2089, endOffset = 6736)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAudioPipelineDialog(
      @Nullable Song song,
      @Nullable DesktopStreamFormat format,
      @Nullable String sourceName,
      @NotNull DesktopAudioPipeline pipeline,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(pipeline, "pipeline");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(1744011782);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAudioPipelineDialog)N(song,format,sourceName,pipeline,onDismiss)53@2326L4408,53@2268L4466:DesktopAudioPipelineUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(format) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(sourceName) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(pipeline) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1744011782, $dirty, -1, "com.music.bitchord.desktop.DesktopAudioPipelineDialog (DesktopAudioPipelineUi.kt:52)");
         }

         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            460,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(1632104997, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0, $composer, 54),
            $composer,
            24624 | 14 & $dirty >> 12,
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
         var10000.updateScope(DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1379279245, startOffset = 7014, endOffset = 8270)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void OutputChooser(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1379279245);
      ComposerKt.sourceInformation($composer, "C(OutputChooser)143@7085L16,144@7149L16,145@7184L53,146@7242L1026:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1379279245, $changed, -1, "com.music.bitchord.desktop.OutputChooser (DesktopAudioPipelineUi.kt:142)");
         }

         State selected$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getSelected(), null, $composer, 0, 1);
         State changes$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getChanges(), null, $composer, 0, 1);
         int modifier$iv = OutputChooser$lambda$1(changes$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1657545512, "CC(remember):DesktopAudioPipelineUi.kt#9igjgp");
         Composer horizontalAlignment$iv = $composer;
         boolean invalid$iv = $composer.changed(modifier$iv);
         int $i$f$cache = 0;
         Object it$iv = horizontalAlignment$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var12/* $VF was: $i$a$-cache-DesktopAudioPipelineUiKt$OutputChooser$devices$1 */ = 0;
            Object value$iv = DesktopAudioDevices.INSTANCE.available();
            horizontalAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         List verticalArrangement$iv = (List)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List devices = verticalArrangement$iv;
         Composer var89 = $composer;
         byte var90 = 0;
         it$iv = 0;
         ComposerKt.sourceInformationMarkerStart(
            var89, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var89, 14 & var90 >> 3 | 112 & var90 >> 3
         );
         Modifier var94 = modifier$ivx;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var89;
         int $changed$iv$iv = 112 & var90 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var94);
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
         int $changedx = 6 | 112 & var90 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$OutputChooser_u24lambda_u243 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$OutputChooser$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1406580911, "C150@7409L10,147@7259L229,153@7497L29,154@7535L727:DesktopAudioPipelineUi.kt#crriy5");
         String var112 = DesktopStrings.INSTANCE.get("audio_output", "Audio output").toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var112, "toUpperCase(...)");
         String modifier$ivxx = var112;
         long var34 = DesktopAppKt.getDesktopSecondary();
         TextStyle $composer$ivx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
         FontWeight $changed$ivx = FontWeight.Companion.getSemiBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            modifier$ivxx,
            null,
            var34,
            null,
            0L,
            null,
            $changed$ivx,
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
            $composer$ivx,
            $composerx,
            1573248,
            0,
            131002
         );
         Modifier var113 = Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var113, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         Modifier var114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivx = 10;
         $i$f$getDp = 0;
         Modifier var115 = DesktopSurfacesKt.desktopCardInset(
            var114,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            )
         );
         int $this$dp$ivxx = 4;
         $i$f$getDp = 0;
         Modifier var98 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var115, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 1, null
         );
         Composer var99 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var99, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivxx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivxx, var99, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$iv = var98;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var99;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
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
         int var55/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$OutputChooser_u24lambda_u243_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$OutputChooser$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1144886890, "C159@7863L66,155@7650L294:DesktopAudioPipelineUi.kt#crriy5");
         var112 = DesktopStrings.INSTANCE.get("d_system_default", "System default");
         String var10001 = null;
         boolean var10002 = Intrinsics.areEqual(OutputChooser$lambda$0(selected$delegate), "");
         ComposerKt.sourceInformationMarkerStart($composerxx, 2115148097, "CC(remember):DesktopAudioPipelineUi.kt#9igjgp");
         Composer $i$f$forEach = $composerxx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = $i$f$forEach.rememberedValue();
         int var67/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (it$ivx == Composer.Companion.getEmpty()) {
            boolean var68 = var10002;
            Object var69 = null;
            String var70 = var112;
            int var71/* $VF was: $i$a$-cache-DesktopAudioPipelineUiKt$OutputChooser$1$1$1 */ = 0;
            Function0 var72 = DesktopAudioPipelineUiKt::OutputChooser$lambda$3$0$0$0;
            var112 = var70;
            var10001 = (String)var69;
            var10002 = var68;
            Object value$iv = var72;
            $i$f$forEach.updateRememberedValue(value$iv);
            var10003 = value$iv;
         } else {
            var10003 = it$ivx;
         }

         Function0 $this$forEach$iv = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ChoiceRow(var112, var10001, var10002, $this$forEach$iv, $composerxx, 3120);
         $composerxx.startReplaceGroup(2115151582);
         ComposerKt.sourceInformation($composerxx, "*166@8178L41,162@8001L237");
         Iterable $this$forEach$ivx = devices;
         int $i$f$forEachx = 0;

         for (Object element$iv : $this$forEach$ivx) {
            it$ivx = (DesktopAudioDevice)element$iv;
            var67/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            var112 = ((DesktopAudioDevice)it$ivx).getName();
            var10001 = ((DesktopAudioDevice)it$ivx).getDescription();
            var10002 = Intrinsics.areEqual(OutputChooser$lambda$0(selected$delegate), ((DesktopAudioDevice)it$ivx).getId());
            ComposerKt.sourceInformationMarkerStart($composerxx, -294321865, "CC(remember):DesktopAudioPipelineUi.kt#9igjgp");
            Composer var110 = $composerxx;
            boolean invalid$ivxx = $composerxx.changed(it$ivx);
            int $i$f$cachexx = 0;
            Object it$ivxx = var110.rememberedValue();
            int var77/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
               var10003 = it$ivxx;
            } else {
               boolean var78 = var10002;
               String var79 = var10001;
               String var80 = var112;
               int var81/* $VF was: $i$a$-cache-DesktopAudioPipelineUiKt$OutputChooser$1$1$2$1 */ = 0;
               Function0 var82 = DesktopAudioPipelineUiKt::OutputChooser$lambda$3$0$1$0$0;
               var112 = var80;
               var10001 = var79;
               var10002 = var78;
               Object value$iv = var82;
               var110.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var84 = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ChoiceRow(var112, var10001, var10002, var84, $composerxx, 0);
         }

         $composerxx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var99);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var89);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var118 = $composer.endRestartGroup();
      if (var118 != null) {
         var118.updateScope(DesktopAudioPipelineUiKt::OutputChooser$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -957950884, startOffset = 8292, endOffset = 9255)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TrackHeader(Song song, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-957950884);
      ComposerKt.sourceInformation($composer, "C(TrackHeader)N(song)175@8326L927:DesktopAudioPipelineUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-957950884, $dirty, -1, "com.music.bitchord.desktop.TrackHeader (DesktopAudioPipelineUi.kt:174)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         var10000 = DesktopSurfacesKt.desktopCardInset(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var46 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $i$f$getDp = 3;
         int $i$f$getDpx = 0;
         Vertical var50 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var50, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var46;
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
         ColumnScope $this$TrackHeader_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$TrackHeader$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -22634267, "C182@8628L10,179@8531L247,194@9144L10,188@8888L359:DesktopAudioPipelineUi.kt#crriy5");
         String var32 = song.getTitle();
         long var33 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextStyle p0 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         FontWeight p0x = FontWeight.Companion.getSemiBold();
         int var37/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$TrackHeader$1$2 */ = TextOverflow.Companion
            .getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var32,
            null,
            var33,
            null,
            0L,
            null,
            p0x,
            null,
            0L,
            null,
            null,
            0L,
            var37/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$TrackHeader$1$2 */,
            false,
            2,
            0,
            null,
            p0,
            $composerx,
            1573248,
            24960,
            110522
         );
         String[] var38 = new String[2];
         String var39 = song.getArtist();
         String var54 = var39;
         byte var40 = 0;
         String[] var41 = var38;
         int var57/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$TrackHeader$1$1 */ = 0;
         boolean var42 = !StringsKt.isBlank(var54);
         var41[var40] = var42 ? var39 : null;
         String[] var65 = var38;
         byte var67 = 1;
         String var10002 = song.getAlbumName();
         if (var10002 != null) {
            String var55 = var10002;
            String var58 = var55;
            var40 = 1;
            var41 = var38;
            var37/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$TrackHeader$1$2 */ = 0;
            var42 = !StringsKt.isBlank(var58);
            var65 = var41;
            var67 = var40;
            var10002 = var42 ? var55 : null;
         } else {
            var10002 = null;
         }

         var65[var67] = var10002;
         var32 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var38), " · ", null, null, 0, null, null, 62, null);
         var33 = DesktopAppKt.getDesktopSecondary();
         p0 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         int var59 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var32, null, var33, null, 0L, null, null, null, 0L, null, null, 0L, var59, false, 2, 0, null, p0, $composerx, 384, 24960, 110586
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

      ScopeUpdateScope var66 = $composer.endRestartGroup();
      if (var66 != null) {
         var66.updateScope(DesktopAudioPipelineUiKt::TrackHeader$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1212636284, startOffset = 9481, endOffset = 10045)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AboutTrackStage(final Song song, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1212636284);
      ComposerKt.sourceInformation(
         $composer, "C(AboutTrackStage)N(song)207@9530L56,208@9631L54,208@9591L94,211@9812L231,211@9746L297:DesktopAudioPipelineUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1212636284, $dirty, -1, "com.music.bitchord.desktop.AboutTrackStage (DesktopAudioPipelineUi.kt:206)");
         }

         String text = song.getVideoId();
         ComposerKt.sourceInformationMarkerStart($composer, -1407330084, "CC(remember):DesktopAudioPipelineUi.kt#9igjgp");
         Composer invalid$iv = $composer;
         boolean invalid$ivx = $composer.changed(text);
         int $i$f$cache = 0;
         Object it$iv = invalid$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var12/* $VF was: $i$a$-cache-DesktopAudioPipelineUiKt$AboutTrackStage$bio$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            invalid$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState bio$delegate = $this$cache$iv;
         String var28 = song.getTitle();
         String var10001 = song.getArtist();
         ComposerKt.sourceInformationMarkerStart($composer, -1407326854, "CC(remember):DesktopAudioPipelineUi.kt#9igjgp");
         Composer var19 = $composer;
         boolean invalid$ivxx = $composer.changed(bio$delegate) | $composer.changedInstance(song);
         invalid$ivx = (boolean)0;
         $i$f$cache = (int)var19.rememberedValue();
         it$iv = 0;
         Object var10002;
         if (!invalid$ivxx && $i$f$cache != Composer.Companion.getEmpty()) {
            var10002 = $i$f$cache;
         } else {
            String var14 = var10001;
            String var13 = var28;
            var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Function2 var15 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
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
                        var2 = bio$delegate;
                        DesktopGenius var4 = DesktopGenius.INSTANCE;
                        String var10001x = song.getTitle();
                        String var10002x = song.getArtist();
                        Continuation var10003 = this;
                        this.L$0 = var2;
                        this.label = 1;
                        var10000x = var4.about(var10001x, var10002x, var10003);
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

                  DesktopAudioPipelineUiKt.AboutTrackStage$lambda$2(var2, (String)var10000x);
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
            var28 = var13;
            var10001 = var14;
            Object value$iv = var15;
            var19.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var17 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var28, var10001, var17, $composer, 0);
         text = AboutTrackStage$lambda$1(bio$delegate);
         CharSequence var20 = text;
         if (var20 == null || StringsKt.isBlank(var20)) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var29 = $composer.endRestartGroup();
            if (var29 != null) {
               var29.updateScope(DesktopAudioPipelineUiKt::AboutTrackStage$lambda$4);
            }

            return;
         }

         PipelineStage(
            DesktopStrings.INSTANCE.get("d_about_track", "About this song"),
            ComposableLambdaKt.rememberComposableLambda(-344936140, true, DesktopAudioPipelineUiKt::AboutTrackStage$lambda$5, $composer, 54),
            $composer,
            48
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var30 = $composer.endRestartGroup();
      if (var30 != null) {
         var30.updateScope(DesktopAudioPipelineUiKt::AboutTrackStage$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -459558440, startOffset = 10067, endOffset = 11286)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ChoiceRow(String name, String detail, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-459558440);
      ComposerKt.sourceInformation($composer, "C(ChoiceRow)N(name,detail,selected,onClick)224@10195L38,223@10158L1126:DesktopAudioPipelineUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(name) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(detail) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(selected) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-459558440, $dirty, -1, "com.music.bitchord.desktop.ChoiceRow (DesktopAudioPipelineUi.kt:222)");
         }

         Modifier var10000 = DesktopSurfacesKt.desktopRowClickable(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, onClick, $composer, 6 | 896 & $dirty >> 3, 1
         );
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var75 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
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
         Modifier modifier$iv$iv = var75;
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
         RowScope $this$ChoiceRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopAudioPipelineUiKt$ChoiceRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -244840079, "C227@10352L642,246@11003L29:DesktopAudioPipelineUi.kt#crriy5");
         Modifier $this$dp$ivx = RowScope.weight$default($this$ChoiceRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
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
         Modifier modifier$iv$ivx = $this$dp$ivx;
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
         ColumnScope $this$ChoiceRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$ChoiceRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 829486007, "C231@10497L10,228@10394L266:DesktopAudioPipelineUi.kt#crriy5");
         long var63 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextStyle var65 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         FontWeight var66 = FontWeight.Companion.getMedium();
         int var67 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            name,
            null,
            var63,
            null,
            0L,
            null,
            var66,
            null,
            0L,
            null,
            null,
            0L,
            var67,
            false,
            1,
            0,
            null,
            var65,
            $composerxx,
            1573248 | 14 & $dirty,
            24960,
            110522
         );
         String var68 = detail;
         if (var68 != null && !StringsKt.isBlank(var68)) {
            $composerxx.startReplaceGroup(829798858);
            ComposerKt.sourceInformation($composerxx, "240@10842L10,237@10720L250");
            var68 = detail;
            long var69 = DesktopAppKt.getDesktopSecondary();
            TextStyle var85 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getLabelSmall();
            var67 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var68,
               null,
               var69,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var67,
               false,
               1,
               0,
               null,
               var85,
               $composerxx,
               384 | 14 & $dirty >> 3,
               24960,
               110586
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(830052996);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         if (selected) {
            $composerx.startReplaceGroup(-244151353);
            ComposerKt.sourceInformation($composerx, "248@11069L199");
            ImageVector var79 = BitChordIcons.INSTANCE.getCheck();
            String var83 = DesktopStrings.INSTANCE.get("selected", "Selected");
            long var71 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            $i$f$Column = 16;
            int $i$f$getDpxx = 0;
            Modifier var80 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$Column));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var79, var83, var80, var71, $composerx, 384, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-243950194);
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

      ScopeUpdateScope var90 = $composer.endRestartGroup();
      if (var90 != null) {
         var90.updateScope(DesktopAudioPipelineUiKt::ChoiceRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -67003963, startOffset = 11308, endOffset = 11739)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void PipelineStage(String title, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-67003963);
      ComposerKt.sourceInformation($composer, "C(PipelineStage)N(title,content)260@11380L357:DesktopAudioPipelineUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(content) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-67003963, $dirty, -1, "com.music.bitchord.desktop.PipelineStage (DesktopAudioPipelineUi.kt:259)");
         }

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
         ColumnScope $this$PipelineStage_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$PipelineStage$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -744453478, "C264@11506L10,261@11397L188,267@11594L29,268@11632L99:DesktopAudioPipelineUi.kt#crriy5"
         );
         String var10000 = title.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         String modifier$ivx = var10000;
         long var34 = DesktopAppKt.getDesktopSecondary();
         TextStyle $composer$ivxx = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium();
         FontWeight $changed$ivxx = FontWeight.Companion.getSemiBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            modifier$ivx,
            null,
            var34,
            null,
            0L,
            null,
            $changed$ivxx,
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
            $composer$ivxx,
            $composerx,
            1573248,
            0,
            131002
         );
         Modifier var73 = Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var73, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         Modifier var74 = Modifier.Companion;
         int $this$dp$ivx = 10;
         $i$f$getDp = 0;
         Modifier var75 = DesktopSurfacesKt.desktopCardInset(
            var74,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            )
         );
         int $this$dp$ivxx = 4;
         $i$f$getDp = 0;
         Modifier var67 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var75, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 1, null
         );
         Composer var68 = $composerx;
         int $changed$ivxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var68, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var68, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier modifier$iv$ivx = var67;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var68;
         int $changed$iv$ivx = 112 & $changed$ivxxx << 3;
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
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$PipelineStage_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$PipelineStage$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 421329545, "C268@11720L9:DesktopAudioPipelineUi.kt#crriy5");
         content.invoke($composerxx, 14 & $dirty >> 3);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var68);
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
         var76.updateScope(DesktopAudioPipelineUiKt::PipelineStage$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1905454081, startOffset = 11862, endOffset = 12816)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PipelineRow(String label, String value, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1905454081);
      ComposerKt.sourceInformation($composer, "C(PipelineRow)N(label,value)276@11953L861:DesktopAudioPipelineUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(value) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1905454081, $dirty, -1, "com.music.bitchord.desktop.PipelineRow (DesktopAudioPipelineUi.kt:274)");
         }

         CharSequence modifier$iv = value;
         if (modifier$iv == null || StringsKt.isBlank(modifier$iv)) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var55 = $composer.endRestartGroup();
            if (var55 != null) {
               var55.updateScope(DesktopAudioPipelineUiKt::PipelineRow$lambda$0);
            }

            return;
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         int $this$dp$ivx = 6;
         $i$f$getDp = 0;
         Modifier var48 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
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
         RowScope $this$PipelineRow_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopAudioPipelineUiKt$PipelineRow$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1640117955, "C284@12288L10,281@12191L246,289@12446L29,293@12576L10,290@12484L324:DesktopAudioPipelineUi.kt#crriy5"
         );
         long var33 = DesktopAppKt.getDesktopSecondary();
         TextStyle var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         int var36 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var37 = RowScope.weight$default($this$PipelineRow_u24lambda_u241, Modifier.Companion, 0.9F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, var37, var33, null, 0L, null, null, null, 0L, null, null, 0L, var36, false, 1, 0, null, var35, $composerx, 384 | 14 & $dirty, 24960, 110584
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 12;
         int $i$f$getDpx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         String var53 = value;
         long var40 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextStyle var51 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         FontWeight var52 = FontWeight.Companion.getMedium();
         int var42 = TextAlign.Companion.getEnd_e0LSkKk/* $VF was: getEnd-e0LSkKk */();
         int var43 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var44 = RowScope.weight$default($this$PipelineRow_u24lambda_u241, Modifier.Companion, 1.1F, false, 2, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var53,
            var44,
            var40,
            null,
            0L,
            null,
            var52,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var42),
            0L,
            var43,
            false,
            2,
            0,
            null,
            var51,
            $composerx,
            1573248 | 14 & $dirty >> 3,
            24960,
            109496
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

      ScopeUpdateScope var56 = $composer.endRestartGroup();
      if (var56 != null) {
         var56.updateScope(DesktopAudioPipelineUiKt::PipelineRow$lambda$2);
      }
   }

   private static final String channelLabel(Integer channels) {
      Integer var1 = channels;
      String var10000;
      if (var1 == null) {
         var10000 = null;
      } else {
         byte var2 = 1;
         if (var1 == var2) {
            var10000 = DesktopStrings.INSTANCE.get("mono", "Mono");
         } else {
            var2 = 2;
            var10000 = var1 == var2 ? DesktopStrings.INSTANCE.get("stereo", "Stereo") : channels + " ch";
         }
      }

      return var10000;
   }

   @FunctionKeyMeta(key = -863907777, startOffset = 3348, endOffset = 4060)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0$0$0(DesktopStreamFormat $source, String $sourceName, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C75@3366L76,76@3459L92,77@3568L177,81@3762L99,82@3878L92,83@3987L59:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -863907777,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous>.<anonymous>.<anonymous> (DesktopAudioPipelineUi.kt:75)"
            );
         }

         String var15;
         String var10000;
         label50: {
            PipelineRow(DesktopStrings.INSTANCE.get("pipeline_format", "Format"), $source != null ? $source.getCodecLabel$desktopApp() : null, $composer, 0);
            var10000 = DesktopStrings.INSTANCE.get("pipeline_bitrate", "Bitrate");
            if ($source != null) {
               Integer var10001 = $source.getKbps();
               if (var10001 != null) {
                  int it = var10001.intValue();
                  String var6 = var10000;
                  int var5/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$1$1 */ = 0;
                  var15 = it + " kbps";
                  var10000 = var6;
                  break label50;
               }
            }

            var15 = null;
         }

         label45: {
            PipelineRow(var10000, var15, $composer, 0);
            var10000 = DesktopStrings.INSTANCE.get("pipeline_sample_rate", "Sample rate");
            if ($source != null) {
               Integer var16 = $source.getSampleRateHz();
               if (var16 != null) {
                  int var7 = var16.intValue();
                  String var11 = var10000;
                  int var9/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$1$2 */ = 0;
                  var15 = var7 / 1000.0 + " kHz";
                  var10000 = var11;
                  break label45;
               }
            }

            var15 = null;
         }

         label40: {
            PipelineRow(var10000, var15, $composer, 0);
            var10000 = DesktopStrings.INSTANCE.get("pipeline_bit_depth", "Bit depth");
            if ($source != null) {
               Integer var18 = $source.getBitDepth();
               if (var18 != null) {
                  int var8 = var18.intValue();
                  String var12 = var10000;
                  int var10/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$1$3 */ = 0;
                  var15 = var8 + "-bit";
                  var10000 = var12;
                  break label40;
               }
            }

            var15 = null;
         }

         PipelineRow(var10000, var15, $composer, 0);
         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_channels", "Channels"), channelLabel($source != null ? $source.getChannels() : null), $composer, 0);
         PipelineRow(DesktopStrings.INSTANCE.get("source", "Source"), $sourceName, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1357200680, startOffset = 4134, endOffset = 4568)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0$0$1(DesktopAudioPipeline $pipeline, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C86@4152L86,87@4255L182,91@4454L100:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1357200680,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous>.<anonymous>.<anonymous> (DesktopAudioPipelineUi.kt:86)"
            );
         }

         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_decoder_name", "Decoder"), $pipeline.getDecoderLabel(), $composer, 0);
         String var10000 = DesktopStrings.INSTANCE.get("pipeline_io_rate", "Decoded rate");
         Integer var10001 = $pipeline.getDecodedSampleRateHz();
         String var6;
         if (var10001 != null) {
            int it = var10001.intValue();
            String var5 = var10000;
            int var4/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$2$1 */ = 0;
            var6 = it / 1000.0 + " kHz";
            var10000 = var5;
         } else {
            var6 = null;
         }

         PipelineRow(var10000, var6, $composer, 0);
         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_channels", "Channels"), channelLabel($pipeline.getDecodedChannels()), $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 307828679, startOffset = 4646, endOffset = 5090)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0$0$2(DesktopAudioPipeline $pipeline, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C94@4664L412:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               307828679,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous>.<anonymous>.<anonymous> (DesktopAudioPipelineUi.kt:94)"
            );
         }

         String var10000 = DesktopStrings.INSTANCE.get("pipeline_resampler", "Resampler");
         String var4;
         if ($pipeline.getResampling()) {
            Integer var10001 = $pipeline.getDecodedSampleRateHz();
            Double var3 = var10001 != null ? var10001.intValue() / 1000.0 : null;
            Integer var10002 = $pipeline.getOutputSampleRateHz();
            var4 = var3 + " kHz → " + (var10002 != null ? var10002.intValue() / 1000.0 : null) + " kHz";
         } else {
            var4 = DesktopStrings.INSTANCE.get("d_bit_perfect", "Bit-perfect · no conversion");
         }

         PipelineRow(var10000, var4, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -741543322, startOffset = 5156, endOffset = 5616)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0$0$3(DesktopAudioPipeline $pipeline, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C104@5174L205,108@5396L206:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -741543322,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous>.<anonymous>.<anonymous> (DesktopAudioPipelineUi.kt:104)"
            );
         }

         PipelineRow(
            DesktopStrings.INSTANCE.get("equalizer", "Equalizer"),
            $pipeline.getEqualizerEnabled() ? DesktopStrings.INSTANCE.get("on", "On") : DesktopStrings.INSTANCE.get("off", "Off"),
            $composer,
            0
         );
         PipelineRow(
            DesktopStrings.INSTANCE.get("skip_silence", "Skip silence"),
            $pipeline.getSkipSilence() ? DesktopStrings.INSTANCE.get("on", "On") : DesktopStrings.INSTANCE.get("off", "Off"),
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

   @FunctionKeyMeta(key = -1790915323, startOffset = 5695, endOffset = 6718)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0$0$4(DesktopAudioPipeline $pipeline, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C114@5713L79,115@5809L82,116@5908L279,122@6204L184,126@6405L99,127@6521L183:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1790915323,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous>.<anonymous>.<anonymous> (DesktopAudioPipelineUi.kt:114)"
            );
         }

         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_output_api", "Output API"), "javax.sound", $composer, 48);
         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_device_name", "Device"), $pipeline.getDeviceName(), $composer, 0);
         String var10000 = DesktopStrings.INSTANCE.get("pipeline_pcm_format", "PCM format");
         Integer var10001 = $pipeline.getOutputBytesPerSample();
         String var20;
         if (var10001 != null) {
            int it = var10001.intValue();
            String var6 = var10000;
            int var5/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$5$1 */ = 0;
            var20 = Intrinsics.areEqual($pipeline.getOutputIsFloat(), true) ? "32-bit float" : it * 8 + "-bit";
            var10000 = var6;
         } else {
            var20 = null;
         }

         PipelineRow(var10000, var20, $composer, 0);
         var10000 = DesktopStrings.INSTANCE.get("pipeline_sample_rate", "Sample rate");
         var10001 = $pipeline.getOutputSampleRateHz();
         String var22;
         if (var10001 != null) {
            int var8 = var10001.intValue();
            String var14 = var10000;
            int var11/* $VF was: $i$a$-let-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$5$2 */ = 0;
            var22 = var8 / 1000.0 + " kHz";
            var10000 = var14;
         } else {
            var22 = null;
         }

         PipelineRow(var10000, var22, $composer, 0);
         PipelineRow(DesktopStrings.INSTANCE.get("pipeline_channels", "Channels"), channelLabel($pipeline.getOutputChannels()), $composer, 0);
         var10000 = DesktopStrings.INSTANCE.get("pipeline_buffers", "Buffer");
         Integer var3 = $pipeline.getBufferBytes();
         int var9 = var3.intValue();
         String var15 = var10000;
         int var12/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$5$3 */ = 0;
         boolean var7 = var9 > 0;
         var10000 = var15;
         var10001 = var7 ? var3 : null;
         String var24;
         if ((var7 ? var3 : null) != null) {
            var9 = var10001.intValue();
            var15 = var15;
            var12/* $VF was: $i$a$-takeIf-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1$5$3 */ = 0;
            var24 = var9 / 1024 + " KB";
            var10000 = var15;
         } else {
            var24 = null;
         }

         PipelineRow(var10000, var24, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1632104997, startOffset = 2326, endOffset = 6734)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAudioPipelineDialog$lambda$0(
      Song $song,
      DesktopAudioPipeline $pipeline,
      DesktopStreamFormat $format,
      String $sourceName,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C60@2646L21,54@2336L4392:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1632104997, $changed, -1, "com.music.bitchord.desktop.DesktopAudioPipelineDialog.<anonymous> (DesktopAudioPipelineUi.kt:54)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 620;
         int $i$f$getDp = 0;
         var10000 = ScrollKt.verticalScroll$default(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
            ),
            ScrollKt.rememberScrollState(0, $composer, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var39 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $i$f$getDp = 18;
         int $i$f$getDpx = 0;
         Vertical var42 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var42, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         ColumnScope $this$DesktopAudioPipelineDialog_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-DesktopAudioPipelineUiKt$DesktopAudioPipelineDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -589758533,
            "C66@2909L10,64@2789L202,71@3104L15,74@3348L712,74@3289L771,85@4134L434,85@4073L495,93@4646L444,93@4581L509,103@5156L460,103@5103L513,113@5695L1023,113@5629L1089:DesktopAudioPipelineUi.kt#crriy5"
         );
         String source = DesktopStrings.INSTANCE.get("d_track_information", "Track information");
         TextStyle var36 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         FontWeight var37 = FontWeight.Companion.getBold();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            source, null, 0L, null, 0L, null, var37, null, 0L, null, null, 0L, 0, false, 0, 0, null, var36, $composerx, 1572864, 0, 131006
         );
         if ($song != null) {
            $composerx.startReplaceGroup(950810400);
            ComposerKt.sourceInformation($composerx, "69@3022L17");
            TrackHeader($song, $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-589632333);
            $composerx.endReplaceGroup();
         }

         if ($song != null) {
            $composerx.startReplaceGroup(950811940);
            ComposerKt.sourceInformation($composerx, "70@3070L21");
            AboutTrackStage($song, $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-589580749);
            $composerx.endReplaceGroup();
         }

         OutputChooser($composerx, 0);
         DesktopStreamFormat var46 = $pipeline.getSourceFormat();
         if (var46 == null) {
            var46 = $format;
         }

         DesktopStreamFormat sourcex = var46;
         PipelineStage(
            DesktopStrings.INSTANCE.get("pipeline_source", "Source"),
            ComposableLambdaKt.rememberComposableLambda(-863907777, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0$0$0, $composerx, 54),
            $composerx,
            48
         );
         PipelineStage(
            DesktopStrings.INSTANCE.get("pipeline_decoder", "Decoder"),
            ComposableLambdaKt.rememberComposableLambda(1357200680, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0$0$1, $composerx, 54),
            $composerx,
            48
         );
         PipelineStage(
            DesktopStrings.INSTANCE.get("pipeline_resampler", "Resampler"),
            ComposableLambdaKt.rememberComposableLambda(307828679, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0$0$2, $composerx, 54),
            $composerx,
            48
         );
         PipelineStage(
            DesktopStrings.INSTANCE.get("pipeline_dsp", "DSP"),
            ComposableLambdaKt.rememberComposableLambda(-741543322, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0$0$3, $composerx, 54),
            $composerx,
            48
         );
         PipelineStage(
            DesktopStrings.INSTANCE.get("pipeline_output_device", "Output"),
            ComposableLambdaKt.rememberComposableLambda(-1790915323, true, DesktopAudioPipelineUiKt::DesktopAudioPipelineDialog$lambda$0$0$4, $composerx, 54),
            $composerx,
            48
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

   private static final Unit DesktopAudioPipelineDialog$lambda$1(
      Song $song,
      DesktopStreamFormat $format,
      String $sourceName,
      DesktopAudioPipeline $pipeline,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAudioPipelineDialog($song, $format, $sourceName, $pipeline, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit OutputChooser$lambda$3$0$0$0() {
      DesktopAudioDevices.INSTANCE.select("");
      return Unit.INSTANCE;
   }

   private static final Unit OutputChooser$lambda$3$0$1$0$0(DesktopAudioDevice $device) {
      DesktopAudioDevices.INSTANCE.select($device.getId());
      return Unit.INSTANCE;
   }

   private static final String OutputChooser$lambda$0(State<String> $selected$delegate) {
      State $this$getValue$iv = $selected$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final int OutputChooser$lambda$1(State<Integer> $changes$delegate) {
      State $this$getValue$iv = $changes$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final Unit OutputChooser$lambda$4(int $$changed, Composer $composer, int $force) {
      OutputChooser($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit TrackHeader$lambda$1(Song $song, int $$changed, Composer $composer, int $force) {
      TrackHeader($song, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final String AboutTrackStage$lambda$1(MutableState<String> $bio$delegate) {
      State $this$getValue$iv = $bio$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AboutTrackStage$lambda$2(MutableState<String> $bio$delegate, String var1) {
      MutableState $this$setValue$iv = $bio$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit AboutTrackStage$lambda$4(Song $song, int $$changed, Composer $composer, int $force) {
      AboutTrackStage($song, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -344936140, startOffset = 9812, endOffset = 10043)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit AboutTrackStage$lambda$5(String $text, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C215@9913L10,212@9822L215:DesktopAudioPipelineUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-344936140, $changed, -1, "com.music.bitchord.desktop.AboutTrackStage.<anonymous> (DesktopAudioPipelineUi.kt:212)");
         }

         String var3 = $text;
         long var4 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextStyle var6 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var7 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var3, var7, var4, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var6, $composer, 432, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit AboutTrackStage$lambda$6(Song $song, int $$changed, Composer $composer, int $force) {
      AboutTrackStage($song, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ChoiceRow$lambda$1(
      String $name, String $detail, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      ChoiceRow($name, $detail, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PipelineStage$lambda$1(String $title, Function2 $content, int $$changed, Composer $composer, int $force) {
      PipelineStage($title, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PipelineRow$lambda$0(String $label, String $value, int $$changed, Composer $composer, int $force) {
      PipelineRow($label, $value, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PipelineRow$lambda$2(String $label, String $value, int $$changed, Composer $composer, int $force) {
      PipelineRow($label, $value, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
