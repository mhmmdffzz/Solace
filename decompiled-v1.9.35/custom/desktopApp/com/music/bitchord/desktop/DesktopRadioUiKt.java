package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
   d1 = "\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u000bX\u008a\u008e\u0002",
   d2 = {
         "DesktopRadioShelf",
         "",
         "title",
         "",
         "tiles",
         "",
         "Lcom/music/bitchord/desktop/DesktopRadioTile;",
         "onOpen",
         "Lkotlin/Function1;",
         "onHide",
         "showHeading",
         "",
         "topPadding",
         "Landroidx/compose/ui/unit/Dp;",
         "onOpenHeading",
         "Lkotlin/Function0;",
         "DesktopRadioShelf-PfoAEA0",
         "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "DesktopRadioTileView",
         "tile",
         "width",
         "DesktopRadioTileView-uFdPcIQ",
         "(Lcom/music/bitchord/desktop/DesktopRadioTile;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "hovered",
         "menu"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopRadioUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRadioUi.kt\ncom/music/bitchord/desktop/DesktopRadioUiKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n122#2:161\n122#2:275\n122#2:345\n122#2:386\n87#3:162\n84#3,9:163\n94#3:197\n87#3:243\n84#3,9:244\n87#3:354\n84#3,9:355\n94#3:391\n94#3:395\n81#4,6:172\n88#4,6:187\n96#4:196\n81#4,6:221\n88#4,6:236\n81#4,6:253\n88#4,6:268\n81#4,6:292\n88#4,6:307\n81#4,6:323\n88#4,6:338\n96#4:348\n96#4:352\n81#4,6:364\n88#4,6:379\n96#4:390\n96#4:394\n96#4:404\n391#5,9:178\n400#5,3:193\n391#5,9:227\n400#5:242\n391#5,9:259\n400#5:274\n391#5,9:298\n400#5:313\n391#5,9:329\n400#5:344\n401#5,2:346\n401#5,2:350\n391#5,9:370\n400#5:385\n401#5,2:388\n401#5,2:392\n401#5,2:402\n1128#6,6:198\n1128#6,6:204\n1128#6,6:276\n1128#6,6:396\n1128#6,6:419\n1128#6,6:425\n70#7:210\n66#7,10:211\n70#7:282\n67#7,9:283\n70#7:314\n68#7,8:315\n77#7:349\n77#7:353\n77#7:405\n1#8:387\n168#9,13:406\n85#10:431\n85#10:432\n117#10,2:433\n*S KotlinDebug\n*F\n+ 1 DesktopRadioUi.kt\ncom/music/bitchord/desktop/DesktopRadioUiKt\n*L\n64#1:161\n105#1:275\n121#1:345\n135#1:386\n69#1:162\n69#1:163,9\n69#1:197\n103#1:243\n103#1:244,9\n126#1:354\n126#1:355,9\n126#1:391\n103#1:395\n69#1:172,6\n69#1:187,6\n69#1:196\n102#1:221,6\n102#1:236,6\n103#1:253,6\n103#1:268,6\n104#1:292,6\n104#1:307,6\n113#1:323,6\n113#1:338,6\n113#1:348\n104#1:352\n126#1:364,6\n126#1:379,6\n126#1:390\n103#1:394\n102#1:404\n69#1:178,9\n69#1:193,3\n102#1:227,9\n102#1:242\n103#1:259,9\n103#1:274\n104#1:298,9\n104#1:313\n113#1:329,9\n113#1:344\n113#1:346,2\n104#1:350,2\n126#1:370,9\n126#1:385\n126#1:388,2\n103#1:392,2\n102#1:402,2\n96#1:198,6\n101#1:204,6\n107#1:276,6\n149#1:396,6\n80#1:419,6\n152#1:425,6\n102#1:210\n102#1:211,10\n104#1:282\n104#1:283,9\n113#1:314\n113#1:315,8\n113#1:349\n104#1:353\n102#1:405\n81#1:406,13\n97#1:431\n101#1:432\n101#1:433,2\n*E\n"
)
public final class DesktopRadioUiKt {
   @FunctionKeyMeta(key = 1175866444, startOffset = 2470, endOffset = 3633)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopRadioShelf_PfoAEA0/* $VF was: DesktopRadioShelf-PfoAEA0 */(
      @NotNull String title,
      @NotNull List<DesktopRadioTile> tiles,
      @NotNull Function1<? super DesktopRadioTile, Unit> onOpen,
      @NotNull Function1<? super DesktopRadioTile, Unit> onHide,
      boolean showHeading,
      float topPadding,
      @Nullable Function0<Unit> onOpenHeading,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(tiles, "tiles");
      Intrinsics.checkNotNullParameter(onOpen, "onOpen");
      Intrinsics.checkNotNullParameter(onHide, "onHide");
      $composer = $composer.startRestartGroup(1175866444);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopRadioShelf)N(title,tiles,onOpen,onHide,showHeading,topPadding:c#ui.unit.Dp,onOpenHeading)68@2866L765:DesktopRadioUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(tiles) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpen) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onHide) ? 2048 : 1024;
      }

      if ((var9 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(showHeading) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(topPadding) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onOpenHeading) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 16) != 0) {
            showHeading = true;
         }

         if ((var9 & 32) != 0) {
            int $this$dp$iv = 36;
            int $i$f$getDp = 0;
            topPadding = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var9 & 64) != 0) {
            onOpenHeading = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1175866444, $dirty, -1, "com.music.bitchord.desktop.DesktopRadioShelf (DesktopRadioUi.kt:66)");
         }

         if (tiles.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopRadioUiKt::DesktopRadioShelf_PfoAEA0$lambda$0);
            }

            return;
         }

         Modifier var40 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 0.0F, topPadding, 0.0F, 0.0F, 13, null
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopRadioShelf_PfoAEA0_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Column-DesktopRadioUiKt$DesktopRadioShelf$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 106114670, "C76@3184L441,76@3140L485:DesktopRadioUi.kt#crriy5");
         if (showHeading) {
            $composerx.startReplaceGroup(106115692);
            ComposerKt.sourceInformation($composerx, "70@2965L156");
            DesktopAppleBrowsePagesKt.AppleFeedShelfHeading(
               title,
               PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(Modifier.Companion, DesktopAppKt.getDesktopPageGutter(), 0.0F, 2, null),
               onOpenHeading,
               $composerx,
               48 | 14 & $dirty | 896 & $dirty >> 12,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(106288672);
            $composerx.endReplaceGroup();
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(832947224, true, DesktopRadioUiKt::DesktopRadioShelf_PfoAEA0$lambda$1$0, $composerx, 54),
            $composerx,
            3078,
            6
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

      ScopeUpdateScope var42 = $composer.endRestartGroup();
      if (var42 != null) {
         var42.updateScope(DesktopRadioUiKt::DesktopRadioShelf_PfoAEA0$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -2079066575, startOffset = 3655, endOffset = 6631)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopRadioTileView_uFdPcIQ/* $VF was: DesktopRadioTileView-uFdPcIQ */(
      DesktopRadioTile tile, float width, Function0<Unit> onOpen, Function0<Unit> onHide, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-2079066575);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopRadioTileView)N(tile,width:c#ui.unit.Dp,onOpen,onHide)95@3798L39,96@3869L25,100@4144L44,101@4193L2436:DesktopRadioUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(tile) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(width) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpen) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onHide) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2079066575, $dirty, -1, "com.music.bitchord.desktop.DesktopRadioTileView (DesktopRadioUi.kt:94)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -823181320, "CC(remember):DesktopRadioUi.kt#9igjgp");
         Composer menu$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = menu$delegate.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioTileView$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            menu$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         String var144 = tile.getKey();
         ComposerKt.sourceInformationMarkerStart($composer, -823170243, "CC(remember):DesktopRadioUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivx = $composer.changed(var144);
         int $i$f$cachex = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10000 = it$ivx;
         } else {
            int var17/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioTileView$menu$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState var146 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState menu$delegatex = var146;
         Composer var151 = $composer;
         byte var154 = 0;
         it$ivx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var151, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var158 = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var151;
         int $changed$iv$iv = 112 & var154 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var158);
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
         int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var154 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopRadioTileView_uFdPcIQ_u24lambda_u245 = BoxScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Box-DesktopRadioUiKt$DesktopRadioTileView$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1648154052, "C102@4207L2083,148@6355L16,148@6373L250,148@6299L324:DesktopRadioUi.kt#crriy5");
         Modifier modifier$ivx = HoverableKt.hoverable$default(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width), interaction, false, 2, null
         );
         Composer $i$f$cachexx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$cachexx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $i$f$cachexx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier value$iv = modifier$ivx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $i$f$cachexx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var61/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopRadioTileView_uFdPcIQ_u24lambda_u245_u240 = ColumnScopeInstance.INSTANCE;
         int var65/* $VF was: $i$a$-Column-DesktopRadioUiKt$DesktopRadioTileView$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -823370016, "C106@4481L15,103@4274L1017,125@5304L976:DesktopRadioUi.kt#crriy5");
         Modifier var220 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null);
         int $this$dp$iv = 7;
         int $i$f$getDp = 0;
         var220 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            ClipKt.clip(
               var220,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            interaction,
            null,
            false,
            null,
            null,
            onOpen,
            28,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerxx, -1966218340, "CC(remember):DesktopRadioUi.kt#9igjgp");
         Composer var170 = $composerxx;
         boolean invalid$ivxx = $composerxx.changed(menu$delegatex);
         int $i$f$cachexxx = 0;
         Object it$ivxx = var170.rememberedValue();
         int var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var229;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var229 = (Function0)it$ivxx;
         } else {
            Modifier var72 = var220;
            int var73/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioTileView$1$1$1 */ = 0;
            var229 = DesktopRadioUiKt::DesktopRadioTileView_uFdPcIQ$lambda$5$0$0$0;
            var220 = var72;
            Object value$ivx = var229;
            var170.updateRememberedValue(value$ivx);
            var229 = (Function0)value$ivx;
         }

         Function0 var167 = var229;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier var168 = ContextClick_jvmKt.contextClick(var220, var167);
         Composer var175 = $composerxx;
         it$ivxx = 0;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var175, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$ivxx = false;
         MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$ivxx);
         Modifier var183 = var168;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var175;
         int $changed$iv$ivxx = 112 & it$ivxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, var183);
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
         int var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivxx;
         int var90/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxxx = $composer$ivxx;
         BoxScope $this$DesktopRadioTileView_uFdPcIQ_u24lambda_u245_u240_u241 = BoxScopeInstance.INSTANCE;
         int var94/* $VF was: $i$a$-Box-DesktopRadioUiKt$DesktopRadioTileView$1$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 591406629, "C108@4530L65:DesktopRadioUi.kt#crriy5");
         DesktopArtworkKt.DesktopArtwork(
            tile.getArtworkUrl(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, 400, $composerxxx, 24624, 12
         );
         if (DesktopRadioTileView_uFdPcIQ$lambda$1(hovered$delegatex)) {
            $composerxxx.startReplaceGroup(591644956);
            ComposerKt.sourceInformation($composerxxx, "112@4800L459");
            Modifier modifier$ivxx = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getCenter();
            Composer $composer$ivxxx = $composerxxx;
            byte $changed$ivxxxx = 54;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$ivx);
            Modifier modifier$iv$iv = modifier$ivxx;
            MeasurePolicy measurePolicy$iv$ivxxx = measurePolicy$ivxxx;
            Composer $this$dp$ivx = $composer$ivxxx;
            int $i$f$getDpx = 112 & $changed$ivxxxx << 3;
            int $i$f$Layoutxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $this$dp$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($this$dp$ivx, 0));
            CompositionLocalMap localMap$iv$ivxxx = $this$dp$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($this$dp$ivx, modifier$iv$iv);
            Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxxx = $this$dp$ivx;
            int $changed$iv$iv$ivxxx = 6 | 896 & $i$f$getDpx << 6;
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
            int var115/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$iv$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivxxx;
            int var118/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxxx = 6 | 112 & $changed$ivxxxx >> 6;
            Composer $composerxxxx = $composer$ivxxxx;
            BoxScope $this$DesktopRadioTileView_uFdPcIQ_u24lambda_u245_u240_u241_u240 = BoxScopeInstance.INSTANCE;
            int var122/* $VF was: $i$a$-Box-DesktopRadioUiKt$DesktopRadioTileView$1$1$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxxx, 782302440, "C116@5006L231:DesktopRadioUi.kt#crriy5");
            ImageVector var123 = BitChordIcons.INSTANCE.getTransportPlay();
            long var124 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var220 = Modifier.Companion;
            int $this$dp$ivxx = 22;
            int $i$f$getDpxx = 0;
            Modifier var128 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var220, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var123, null, var128, var124, $composerxxxx, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd($this$dp$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(592124495);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var175);
         Modifier var169 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), interaction, null, false, null, null, onOpen, 28, null
         );
         Composer var176 = $composerxx;
         it$ivxx = 0;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var176, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(verticalArrangement$ivx, horizontalAlignment$ivx, var176, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
         var183 = var169;
         measurePolicy$iv$ivxx = measurePolicy$ivxx;
         $composer$iv$ivxx = var176;
         $changed$iv$ivxx = 112 & it$ivxx << 3;
         $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, var183);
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
         var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
         $composer$ivxx = $composer$iv$iv$ivxx;
         var90/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxxx = 6 | 112 & it$ivxx >> 6;
         $composerxxx = $composer$ivxx;
         ColumnScope $this$DesktopRadioTileView_uFdPcIQ_u24lambda_u245_u240_u242 = ColumnScopeInstance.INSTANCE;
         var94/* $VF was: $i$a$-Box-DesktopRadioUiKt$DesktopRadioTileView$1$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 361121900, "C126@5414L456:DesktopRadioUi.kt#crriy5");
         String var205 = tile.getTitle();
         long var129 = TextUnitKt.getSp(12);
         long var131 = TextUnitKt.getSp(15);
         FontWeight var207 = tile.getPlaying() ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
         long var133 = tile.getPlaying() ? DesktopAccentKt.getDesktopAccent() : DesktopAppleArtistUiKt.getDesktopAppleText();
         int var208 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var220 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDpx = 0;
         Modifier var212 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var220, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var205,
            var212,
            var133,
            null,
            var129,
            null,
            var207,
            null,
            0L,
            null,
            null,
            var131,
            var208,
            false,
            1,
            0,
            null,
            null,
            $composerxxx,
            24624,
            25008,
            239528
         );
         String var224 = tile.getSubtitle();
         String var225;
         if (var224 != null) {
            String var213 = var224;
            String it = var213;
            int var217/* $VF was: $i$a$-takeIf-DesktopRadioUiKt$DesktopRadioTileView$1$1$3$1 */ = 0;
            var225 = !StringsKt.isBlank(it) ? var213 : null;
         } else {
            var225 = null;
         }

         var205 = var225;
         if (var205 == null) {
            $composerxxx.startReplaceGroup(361617774);
            $composerxxx.endReplaceGroup();
            Object var226 = null;
         } else {
            $composerxxx.startReplaceGroup(361617775);
            ComposerKt.sourceInformation($composerxxx, "*137@5956L292");
            String it = var205;
            int var216/* $VF was: $i$a$-let-DesktopRadioUiKt$DesktopRadioTileView$1$1$3$2 */ = 0;
            long var135 = TextUnitKt.getSp(12);
            var133 = TextUnitKt.getSp(15);
            long var137 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            $this$dp$ivx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it,
               null,
               var137,
               null,
               var135,
               null,
               null,
               null,
               0L,
               null,
               null,
               var133,
               $this$dp$ivx,
               false,
               1,
               0,
               null,
               null,
               $composerxxx,
               24960,
               25008,
               239594
            );
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var176);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($i$f$cachexx);
         boolean var227 = DesktopRadioTileView_uFdPcIQ$lambda$3(menu$delegatex);
         ComposerKt.sourceInformationMarkerStart($composerx, -1300025913, "CC(remember):DesktopRadioUi.kt#9igjgp");
         Composer var163 = $composerx;
         boolean invalid$ivxxx = $composerx.changed(menu$delegatex);
         int $i$f$cachexxxx = 0;
         $changed$ivx = (int)var163.rememberedValue();
         $i$f$Column = 0;
         if (!invalid$ivxxx && $changed$ivx != Composer.Companion.getEmpty()) {
            var229 = $changed$ivx;
         } else {
            boolean var139 = var227;
            int var165/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioTileView$1$2 */ = 0;
            Function0 var140 = DesktopRadioUiKt::DesktopRadioTileView_uFdPcIQ$lambda$5$1$0;
            var227 = var139;
            Object value$ivx = var140;
            var163.updateRememberedValue(value$ivx);
            var229 = (Function0)value$ivx;
         }

         Function0 var159 = var229;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopSurfacesKt.DesktopDropdownMenu(
            var227,
            var159,
            null,
            ComposableLambdaKt.rememberComposableLambda(587653669, true, DesktopRadioUiKt::DesktopRadioTileView_uFdPcIQ$lambda$5$2, $composerx, 54),
            $composerx,
            3072,
            4
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var151);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var228 = $composer.endRestartGroup();
      if (var228 != null) {
         var228.updateScope(DesktopRadioUiKt::DesktopRadioTileView_uFdPcIQ$lambda$6);
      }
   }

   private static final Object DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$0(DesktopRadioTile it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getKey();
   }

   private static final Unit DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0(
      List $tiles, float $width, Function1 $onOpen, Function1 $onHide, LazyListScope $this$DesktopScrollableRow
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = $tiles;
      Function1 key$iv = DesktopRadioUiKt::DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$0;
      Function1 contentType$iv = DesktopRadioUiKt$DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopRadioUiKt$DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$$inlined$items$default$2(key$iv, items$iv) : null,
         new DesktopRadioUiKt$DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018, true, new DesktopRadioUiKt$DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0$$inlined$items$default$4(items$iv, $width, $onOpen, $onHide)
         )
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 832947224, startOffset = 3184, endOffset = 3625)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopRadioShelf_PfoAEA0$lambda$1$0(
      List $tiles, Function1 $onOpen, Function1 $onHide, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C79@3435L180,79@3361L254:DesktopRadioUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(832947224, $dirty, -1, "com.music.bitchord.desktop.DesktopRadioShelf.<anonymous>.<anonymous> (DesktopRadioUi.kt:77)");
         }

         int columns = DesktopAppleBrowsePagesKt.appleFeedColumns_3ABfNKs/* $VF was: appleFeedColumns-3ABfNKs */(
            AppleFeedLayout.Square, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()
         );
         float width = DesktopAppleBrowsePagesKt.appleFeedTileWidth_lG28NQ4/* $VF was: appleFeedTileWidth-lG28NQ4 */(
            AppleFeedLayout.Square, $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(), columns
         );
         float var10000 = DesktopAppKt.getDesktopPageGutter();
         float var10001 = DesktopAppleBrowsePagesKt.getAppleShelfGap();
         ComposerKt.sourceInformationMarkerStart($composer, 1598373420, "CC(remember):DesktopRadioUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changedInstance($tiles) | $composer.changed(width) | $composer.changed($onOpen) | $composer.changed($onHide);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            float var18 = var10001;
            float var17 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioShelf$2$1$1 */ = 0;
            Function1 var19 = DesktopRadioUiKt::DesktopRadioShelf_PfoAEA0$lambda$1$0$0$0;
            var10000 = var17;
            var10001 = var18;
            Object value$iv = var19;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var9 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var10000, var10001, var9, $composer, 54, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopRadioShelf_PfoAEA0$lambda$0(
      String $title,
      List $tiles,
      Function1 $onOpen,
      Function1 $onHide,
      boolean $showHeading,
      float $topPadding,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopRadioShelf_PfoAEA0/* $VF was: DesktopRadioShelf-PfoAEA0 */(
         $title,
         $tiles,
         $onOpen,
         $onHide,
         $showHeading,
         $topPadding,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRadioShelf_PfoAEA0$lambda$2(
      String $title,
      List $tiles,
      Function1 $onOpen,
      Function1 $onHide,
      boolean $showHeading,
      float $topPadding,
      Function0 $onOpenHeading,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopRadioShelf_PfoAEA0/* $VF was: DesktopRadioShelf-PfoAEA0 */(
         $title,
         $tiles,
         $onOpen,
         $onHide,
         $showHeading,
         $topPadding,
         $onOpenHeading,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRadioTileView_uFdPcIQ$lambda$5$0$0$0(MutableState $menu$delegate) {
      DesktopRadioTileView_uFdPcIQ$lambda$4($menu$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRadioTileView_uFdPcIQ$lambda$5$1$0(MutableState $menu$delegate) {
      DesktopRadioTileView_uFdPcIQ$lambda$4($menu$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRadioTileView_uFdPcIQ$lambda$5$2$0$0(Function0 $onHide, MutableState $menu$delegate) {
      DesktopRadioTileView_uFdPcIQ$lambda$4($menu$delegate, false);
      $onHide.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 587653669, startOffset = 6373, endOffset = 6623)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopRadioTileView_uFdPcIQ$lambda$5$2(
      MutableState $menu$delegate, Function0 $onHide, ColumnScope $this$DesktopDropdownMenu, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDropdownMenu, "$this$DesktopDropdownMenu");
      ComposerKt.sourceInformation($composer, "C151@6517L81,149@6387L226:DesktopRadioUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               587653669, $changed, -1, "com.music.bitchord.desktop.DesktopRadioTileView.<anonymous>.<anonymous> (DesktopRadioUi.kt:149)"
            );
         }

         Function2 var10000 = ComposableSingletons$DesktopRadioUiKt.INSTANCE.getLambda$686308437$desktopApp();
         ComposerKt.sourceInformationMarkerStart($composer, 2094464822, "CC(remember):DesktopRadioUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($menu$delegate) | $composer.changed($onHide);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var14;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var14 = (Function0)it$iv;
         } else {
            Function2 var13 = var10000;
            int var11/* $VF was: $i$a$-cache-DesktopRadioUiKt$DesktopRadioTileView$1$3$1 */ = 0;
            var14 = DesktopRadioUiKt::DesktopRadioTileView_uFdPcIQ$lambda$5$2$0$0;
            var10000 = var13;
            Object value$iv = var14;
            $this$cache$iv.updateRememberedValue(value$iv);
            var14 = (Function0)value$iv;
         }

         Function0 var5 = var14;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SkikoMenu_skikoKt.DropdownMenuItem(var10000, var5, null, null, null, false, null, null, null, $composer, 6, 508);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final boolean DesktopRadioTileView_uFdPcIQ$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopRadioTileView_uFdPcIQ$lambda$3(MutableState<Boolean> $menu$delegate) {
      State $this$getValue$iv = $menu$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopRadioTileView_uFdPcIQ$lambda$4(MutableState<Boolean> $menu$delegate, boolean var1) {
      MutableState $this$setValue$iv = $menu$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopRadioTileView_uFdPcIQ$lambda$6(
      DesktopRadioTile $tile, float $width, Function0 $onOpen, Function0 $onHide, int $$changed, Composer $composer, int $force
   ) {
      DesktopRadioTileView_uFdPcIQ/* $VF was: DesktopRadioTileView-uFdPcIQ */(
         $tile, $width, $onOpen, $onHide, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }
}
