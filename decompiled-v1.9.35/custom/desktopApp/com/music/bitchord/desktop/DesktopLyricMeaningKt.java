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
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002",
   d2 = {
         "DesktopLyricMeaningDialog",
         "",
         "request",
         "Lcom/music/bitchord/desktop/DesktopLyricMeaningRequest;",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lcom/music/bitchord/desktop/DesktopLyricMeaningRequest;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "meaning",
         "Lcom/music/bitchord/desktop/DesktopGenius$LineMeaning;",
         "answered",
         ""
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopLyricMeaning.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLyricMeaning.kt\ncom/music/bitchord/desktop/DesktopLyricMeaningKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,132:1\n1128#2,6:133\n1128#2,6:139\n1128#2,6:145\n1128#2,6:310\n85#3:151\n117#3,2:152\n85#3:154\n117#3,2:155\n122#4:157\n122#4:158\n122#4:159\n122#4:160\n122#4:193\n122#4:198\n122#4:199\n122#4:232\n122#4:266\n122#4:267\n122#4:268\n122#4:277\n87#5:161\n84#5,9:162\n94#5:197\n87#5:200\n84#5,9:201\n94#5:276\n81#6,6:171\n88#6,6:186\n96#6:196\n81#6,6:210\n88#6,6:225\n81#6,6:244\n88#6,6:259\n96#6:271\n96#6:275\n81#6,6:288\n88#6,6:303\n96#6:318\n391#7,9:177\n400#7:192\n401#7,2:194\n391#7,9:216\n400#7:231\n391#7,9:250\n400#7:265\n401#7,2:269\n401#7,2:273\n391#7,9:294\n400#7:309\n401#7,2:316\n99#8:233\n95#8,10:234\n106#8:272\n99#8:278\n96#8,9:279\n106#8:319\n*S KotlinDebug\n*F\n+ 1 DesktopLyricMeaning.kt\ncom/music/bitchord/desktop/DesktopLyricMeaningKt\n*L\n41#1:133,6\n42#1:139,6\n43#1:145,6\n118#1:310,6\n41#1:151\n41#1:152,2\n42#1:154\n42#1:155,2\n53#1:157\n54#1:158\n55#1:159\n56#1:160\n68#1:193\n73#1:198\n75#1:199\n83#1:232\n88#1:266\n89#1:267\n91#1:268\n114#1:277\n51#1:161\n51#1:162,9\n51#1:197\n71#1:200\n71#1:201,9\n71#1:276\n51#1:171,6\n51#1:186,6\n51#1:196\n71#1:210,6\n71#1:225,6\n85#1:244,6\n85#1:259,6\n85#1:271\n71#1:275\n113#1:288,6\n113#1:303,6\n113#1:318\n51#1:177,9\n51#1:192\n51#1:194,2\n71#1:216,9\n71#1:231\n85#1:250,9\n85#1:265\n85#1:269,2\n71#1:273,2\n113#1:294,9\n113#1:309\n113#1:316,2\n85#1:233\n85#1:234,10\n85#1:272\n113#1:278\n113#1:279,9\n113#1:319\n*E\n"
)
public final class DesktopLyricMeaningKt {
   @FunctionKeyMeta(key = -1245137014, startOffset = 1759, endOffset = 5425)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopLyricMeaningDialog(
      @NotNull final DesktopLyricMeaningRequest request, @NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(request, "request");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-1245137014);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopLyricMeaningDialog)N(request,onDismiss)40@1870L70,41@1961L43,42@2033L155,42@2009L179,49@2307L3116,49@2219L3204:DesktopLyricMeaning.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(request) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1245137014, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricMeaningDialog (DesktopLyricMeaning.kt:39)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1719208752, "CC(remember):DesktopLyricMeaning.kt#9igjgp");
         Composer result = $composer;
         boolean invalid$iv = $composer.changed(request);
         int $i$f$cache = 0;
         Object it$iv = result.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var12/* $VF was: $i$a$-cache-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$meaning$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            result.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         final MutableState answered$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState meaning$delegate = answered$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 1719211637, "CC(remember):DesktopLyricMeaning.kt#9igjgp");
         Composer var21 = $composer;
         boolean invalid$ivx = $composer.changed(request);
         it$iv = 0;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var21.rememberedValue();
         int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10000 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var13/* $VF was: $i$a$-cache-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$answered$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var21.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState var18 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         answered$delegate = var18;
         DesktopLyricMeaningRequest var35 = request;
         ComposerKt.sourceInformationMarkerStart($composer, 1719214053, "CC(remember):DesktopLyricMeaning.kt#9igjgp");
         Composer var22 = $composer;
         invalid$ivx = $composer.changed(answered$delegate) | $composer.changed(meaning$delegate) | $composer.changedInstance(request);
         it$iv = 0;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var22.rememberedValue();
         var30/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var37;
         if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var37 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            DesktopLyricMeaningRequest var15 = request;
            int var33/* $VF was: $i$a$-cache-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$1 */ = 0;
            var37 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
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
                        DesktopLyricMeaningKt.DesktopLyricMeaningDialog$lambda$5(answered$delegate, false);
                        var2 = meaning$delegate;
                        DesktopGenius var4 = DesktopGenius.INSTANCE;
                        String var10001 = request.getSong().getTitle();
                        String var10002 = request.getSong().getArtist();
                        String var10003 = request.getLine();
                        Continuation var10004 = this;
                        this.L$0 = var2;
                        this.label = 1;
                        var10000x = var4.lineMeaning(var10001, var10002, var10003, var10004);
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

                  DesktopLyricMeaningKt.DesktopLyricMeaningDialog$lambda$2(var2, (DesktopGenius.LineMeaning)var10000x);
                  DesktopLyricMeaningKt.DesktopLyricMeaningDialog$lambda$5(answered$delegate, true);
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
            var35 = var15;
            Object value$iv = var37;
            var22.updateRememberedValue(value$iv);
            var37 = (Function2)value$iv;
         }

         Function2 var19 = var37;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var35, var19, $composer, 14 & $dirty);
         DesktopGenius.LineMeaning resultx = DesktopLyricMeaningDialog$lambda$1(meaning$delegate);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            460,
            true,
            true,
            ComposableLambdaKt.rememberComposableLambda(691197929, true, DesktopLyricMeaningKt::DesktopLyricMeaningDialog$lambda$7, $composer, 54),
            $composer,
            28080 | 14 & $dirty >> 3,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var36 = $composer.endRestartGroup();
      if (var36 != null) {
         var36.updateScope(DesktopLyricMeaningKt::DesktopLyricMeaningDialog$lambda$8);
      }
   }

   private static final Unit DesktopLyricMeaningDialog$lambda$7$2$0$0(DesktopGenius.LineMeaning $result) {
      DesktopExternalLinks.INSTANCE.open_IoAF18A/* $VF was: open-IoAF18A */($result.getUrl());
      return Unit.INSTANCE;
   }

   private static final DesktopGenius.LineMeaning DesktopLyricMeaningDialog$lambda$1(MutableState<DesktopGenius.LineMeaning> $meaning$delegate) {
      State $this$getValue$iv = $meaning$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopGenius.LineMeaning)$this$getValue$iv.getValue();
   }

   private static final void DesktopLyricMeaningDialog$lambda$2(MutableState<DesktopGenius.LineMeaning> $meaning$delegate, DesktopGenius.LineMeaning var1) {
      MutableState $this$setValue$iv = $meaning$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopLyricMeaningDialog$lambda$4(MutableState<Boolean> $answered$delegate) {
      State $this$getValue$iv = $answered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopLyricMeaningDialog$lambda$5(MutableState<Boolean> $answered$delegate, boolean var1) {
      MutableState $this$setValue$iv = $answered$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 691197929, startOffset = 2307, endOffset = 5423)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLyricMeaningDialog$lambda$7(
      DesktopLyricMeaningRequest $request,
      DesktopGenius.LineMeaning $result,
      MutableState $answered$delegate,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer, "C52@2379L17,53@2420L17,50@2317L685,72@3062L34,73@3130L21,74@3191L17,70@3011L1719,113@4801L17,112@4739L678:DesktopLyricMeaning.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(691197929, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricMeaningDialog.<anonymous> (DesktopLyricMeaning.kt:50)");
         }

         Modifier modifier$iv = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float horizontalArrangement$iv = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var94 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp), $composer, 6
         );
         $i$f$getDpx = 20;
         int $i$f$getDpxx = 0;
         float var99 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var104 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         modifier$iv = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(modifier$iv, horizontalArrangement$iv, var99, var94, var104);
         Composer var100 = $composer;
         short var105 = 0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var100, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var100, 14 & var105 >> 3 | 112 & var105 >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var100;
         int $changed$iv$iv = 112 & var105 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var105 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopLyricMeaningDialog_u24lambda_u247_u240 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 169025834, "C60@2648L10,58@2538L183,65@2858L10,63@2734L258:DesktopLyricMeaning.kt#crriy5");
         String $this$cache$iv = DesktopStrings.INSTANCE.get("d_line_meaning", "Line meaning");
         TextStyle invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         long $i$f$cache = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$cache$iv, null, $i$f$cache, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 384, 0, 131066
         );
         $this$cache$iv = DesktopStrings.INSTANCE.get("d_line_meaning_source", "Annotated by Genius");
         invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         $i$f$cache = DesktopAppKt.getDesktopSecondary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 2;
         int $i$f$getDpxxxx = 0;
         Modifier value$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$cache$iv, value$iv, $i$f$cache, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 432, 0, 131064
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var100);
         int $this$dp$ivxx = 400;
         int $i$f$getDpxxxxx = 0;
         var10000 = ScrollKt.verticalScroll$default(
            Modifier.Companion
               .then(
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
         int $this$dp$ivxxx = 22;
         int $i$f$getDpxxxxxx = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), $composer, 6
         );
         int $this$dp$ivxxxx = 12;
         int $i$f$getDpxxxxxxx = 0;
         modifier$iv = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)
         );
         Composer var101 = $composer;
         var105 = (byte)0;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var101, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var101, 14 & var105 >> 3 | 112 & var105 >> 3
         );
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$iv = measurePolicy$ivx;
         $composer$iv$iv = var101;
         $changed$iv$iv = 112 & var105 << 3;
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
         var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedx = 6 | 112 & var105 >> 6;
         $composerx = $composer$iv;
         $this$DesktopLyricMeaningDialog_u24lambda_u247_u240 = ColumnScopeInstance.INSTANCE;
         var35/* $VF was: $i$a$-Column-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1023428468, "C78@3344L10,76@3253L213,82@3479L30:DesktopLyricMeaning.kt#crriy5");
         $this$cache$iv = "“" + $request.getLine() + "”";
         invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var172 = FontWeight.Companion.getMedium();
         long it$iv = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$cache$iv, null, it$iv, null, 0L, null, var172, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 1573248, 0, 131002
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxx = 12;
         int $i$f$getDpxxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)), $composerx, 6
         );
         if (!DesktopLyricMeaningDialog$lambda$4($answered$delegate)) {
            $composerx.startReplaceGroup(659731728);
            ComposerKt.sourceInformation($composerx, "84@3558L596");
            androidx.compose.ui.Alignment.Vertical var173 = Alignment.Companion.getCenterVertically();
            Composer var177 = $composerx;
            int $changed$ivx = 384;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var177, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
               horizontalArrangement$ivx, var173, var177, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
            );
            Modifier modifier$iv$ivx = modifier$ivx;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
            Composer $composer$iv$ivx = var177;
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
            int var58/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            Composer $composer$ivx = $composer$iv$iv$ivx;
            int var61/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivx >> 6;
            Composer $composerxx = $composer$ivx;
            RowScope $this$DesktopLyricMeaningDialog_u24lambda_u247_u241_u240 = RowScopeInstance.INSTANCE;
            int var65/* $VF was: $i$a$-Row-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$2$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -1049665077, "C85@3632L196,90@3849L29,93@4042L10,91@3899L237:DesktopLyricMeaning.kt#crriy5");
            long var66 = DesktopAccentKt.getDesktopAccent();
            int $this$dp$ivxxxxxx = 2;
            int $i$f$getDpxxxxxxxxx = 0;
            float var70 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx);
            var10000 = Modifier.Companion;
            $i$f$getDpxxxxxxxxx = 16;
            int $i$f$getDpxxxxxxxxxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxxxxxxxx)),
               var66,
               var70,
               0L,
               0,
               0.0F,
               $composerxx,
               390,
               56
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxxxx = 10;
            int $i$f$getDpxxxxxxxxxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)),
               $composerxx,
               6
            );
            String var183 = DesktopStrings.INSTANCE.get("d_line_meaning_looking", "Looking this line up…");
            TextStyle var184 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
            long var74 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var183, null, var74, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var184, $composerxx, 384, 0, 131066
            );
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var177);
            $composerx.endReplaceGroup();
         } else if ($result == null) {
            $composerx.startReplaceGroup(-1022535824);
            ComposerKt.sourceInformation($composerx, "102@4413L10,97@4189L310");
            $this$cache$iv = DesktopStrings.INSTANCE.get("d_line_meaning_missing", "Genius has no annotation for this line.");
            invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
            long var76 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$cache$iv, null, var76, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 384, 0, 131066
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1022207472);
            ComposerKt.sourceInformation($composerx, "107@4605L10,105@4524L182");
            $this$cache$iv = $result.getText();
            invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
            long var185 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               $this$cache$iv, null, var185, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 384, 0, 131066
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var101);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivxxxxxx = 20;
         int $i$f$getDpxxxxxxxxx = 0;
         var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx), $composer, 6
         );
         int $this$dp$ivxxxxxxx = 14;
         int $i$f$getDpxxxxxxxxxx = 0;
         modifier$iv = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)
         );
         androidx.compose.ui.Alignment.Vertical var97 = Alignment.Companion.getCenterVertically();
         Composer var102 = $composer;
         var105 = 384;
         $i$f$getDpxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var102, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var97, var102, 14 & var105 >> 3 | 112 & var105 >> 3);
         modifier$iv$iv = modifier$iv;
         measurePolicy$iv$iv = measurePolicy$ivxx;
         $composer$iv$iv = var102;
         $changed$iv$iv = 112 & var105 << 3;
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
         var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & var105 >> 6;
         $composerx = $composer$iv;
         RowScope $this$DesktopLyricMeaningDialog_u24lambda_u247_u242 = RowScopeInstance.INSTANCE;
         var35/* $VF was: $i$a$-Column-DesktopLyricMeaningKt$DesktopLyricMeaningDialog$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 782829242, "C124@5244L27,125@5284L123:DesktopLyricMeaning.kt#crriy5");
         if ($result == null) {
            $composerx.startReplaceGroup(783119773);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(782843005);
            ComposerKt.sourceInformation($composerx, "117@4982L41,117@4961L256");
            ComposerKt.sourceInformationMarkerStart($composerx, 995085326, "CC(remember):DesktopLyricMeaning.kt#9igjgp");
            Composer var163 = $composerx;
            boolean invalid$ivx = $composerx.changed($result);
            int $i$f$cachex = 0;
            Object it$ivx = var163.rememberedValue();
            $this$dp$ivx = 0;
            Object var191;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var191 = it$ivx;
            } else {
               $i$f$getDpxxxx = 0;
               Object value$ivx = DesktopLyricMeaningKt::DesktopLyricMeaningDialog$lambda$7$2$0$0;
               var163.updateRememberedValue(value$ivx);
               var191 = value$ivx;
            }

            Function0 var181 = (Function0)var191;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ButtonKt.TextButton(
               var181,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopLyricMeaningKt.INSTANCE.getLambda$_1861867603$desktopApp/* $VF was: getLambda$-1861867603$desktopApp */(),
               $composerx,
               805306368,
               510
            );
            $composerx.endReplaceGroup();
         }

         SpacerKt.Spacer(RowScope.weight$default($this$DesktopLyricMeaningDialog_u24lambda_u247_u242, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0);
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
            ComposableSingletons$DesktopLyricMeaningKt.INSTANCE.getLambda$740644008$desktopApp(),
            $composerx,
            805306368,
            510
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var102);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricMeaningDialog$lambda$8(
      DesktopLyricMeaningRequest $request, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DesktopLyricMeaningDialog($request, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
