package com.music.bitchord.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.data.model.Song;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a1\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010",
   d2 = {
         "thumbnailBorder",
         "Landroidx/compose/ui/Modifier;",
         "shape",
         "Landroidx/compose/ui/graphics/Shape;",
         "thumbnailPlaceholder",
         "ExplicitSongTitle",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "style",
         "Landroidx/compose/ui/text/TextStyle;",
         "color",
         "Landroidx/compose/ui/graphics/Color;",
         "modifier",
         "ExplicitSongTitle-cf5BqRc",
         "(Lcom/music/bitchord/data/model/Song;Landroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nSongText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongText.kt\ncom/music/bitchord/ui/components/SongTextKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,76:1\n122#2:77\n122#2:110\n122#2:111\n122#2:112\n99#3:78\n96#3,9:79\n106#3:116\n81#4,6:88\n88#4,6:103\n96#4:115\n391#5,9:94\n400#5:109\n401#5,2:113\n*S KotlinDebug\n*F\n+ 1 SongText.kt\ncom/music/bitchord/ui/components/SongTextKt\n*L\n31#1:77\n61#1:110\n62#1:111\n64#1:112\n54#1:78\n54#1:79,9\n54#1:116\n54#1:88,6\n54#1:103,6\n54#1:115\n54#1:94,9\n54#1:109\n54#1:113,2\n*E\n"
)
public final class SongTextKt {
   @NotNull
   public static final Modifier thumbnailBorder(@NotNull Modifier $this$thumbnailBorder, @NotNull Shape shape) {
      Intrinsics.checkNotNullParameter($this$thumbnailBorder, "<this>");
      Intrinsics.checkNotNullParameter(shape, "shape");
      int $this$dp$iv = 1;
      int $i$f$getDp = 0;
      return BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
         $this$thumbnailBorder,
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv),
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         shape
      );
   }

   @NotNull
   public static final Modifier thumbnailPlaceholder(@NotNull Modifier $this$thumbnailPlaceholder, @NotNull Shape shape) {
      Intrinsics.checkNotNullParameter($this$thumbnailPlaceholder, "<this>");
      Intrinsics.checkNotNullParameter(shape, "shape");
      return BackgroundKt.background_bw27NRU/* $VF was: background-bw27NRU */(
         $this$thumbnailPlaceholder,
         Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
         ),
         shape
      );
   }

   @FunctionKeyMeta(key = -118149455, startOffset = 1865, endOffset = 2708)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ExplicitSongTitle_cf5BqRc/* $VF was: ExplicitSongTitle-cf5BqRc */(
      @NotNull Song song, @NotNull TextStyle style, long color, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var7
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(style, "style");
      $composer = $composer.startRestartGroup(-118149455);
      ComposerKt.sourceInformation($composer, "C(ExplicitSongTitle)N(song,style,color:c#ui.graphics.Color,modifier)53@1987L719:SongText.kt#3tkdi1");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(style) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(color) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var7 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-118149455, $dirty, -1, "com.music.bitchord.ui.components.ExplicitSongTitle (SongText.kt:52)");
         }

         Modifier modifier$iv = modifier;
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384 | 14 & $dirty >> 9;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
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
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$ExplicitSongTitle_cf5BqRc_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-SongTextKt$ExplicitSongTitle$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 851777312, "C65@2484L216:SongText.kt#3tkdi1");
         if (Intrinsics.areEqual(song.isExplicit(), true)) {
            $composerx.startReplaceGroup(851798205);
            ComposerKt.sourceInformation($composerx, "57@2185L10,55@2113L311,63@2437L28");
            TextStyle $this$dp$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall();
            Modifier var10000 = Modifier.Companion;
            int $this$dp$ivx = 1;
            int $i$f$getDp = 0;
            float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            long var10002 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.72F, 0.0F, 0.0F, 0.0F, 14, null);
            $this$dp$ivx = 2;
            $i$f$getDp = 0;
            var10000 = BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
               var10000,
               var10001,
               var10002,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            );
            $this$dp$ivx = 3;
            $i$f$getDp = 0;
            Modifier $i$f$getDpx = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               "E", $i$f$getDpx, color, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, $this$dp$iv, $composerx, 6 | 896 & $dirty, 0, 65528
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 6;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(852159541);
            $composerx.endReplaceGroup();
         }

         String var43 = song.getTitle();
         int var50 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var46 = RowScope.weight$default($this$ExplicitSongTitle_cf5BqRc_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var43,
            var46,
            color,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var50,
            false,
            1,
            0,
            null,
            style,
            $composerx,
            896 & $dirty,
            3120 | 3670016 & $dirty << 15,
            55288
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

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(SongTextKt::ExplicitSongTitle_cf5BqRc$lambda$1);
      }
   }

   private static final Unit ExplicitSongTitle_cf5BqRc$lambda$1(
      Song $song, TextStyle $style, long $color, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      ExplicitSongTitle_cf5BqRc/* $VF was: ExplicitSongTitle-cf5BqRc */(
         $song, $style, $color, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }
}
