package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.data.lyrics.TranslationLanguage;
import com.music.bitchord.data.lyrics.TranslationLanguagesKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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
   d1 = "\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a3\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0007X\u008a\u008e\u0002",
   d2 = {
         "DesktopTranslationLanguageDialog",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "LanguageRow",
         "name",
         "",
         "detail",
         "selected",
         "",
         "onClick",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "stored",
         "filter"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopTranslationLanguageUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopTranslationLanguageUi.kt\ncom/music/bitchord/desktop/DesktopTranslationLanguageUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,149:1\n1128#2,3:150\n1131#2,3:154\n1128#2,6:157\n1128#2,3:163\n1131#2,3:171\n1128#2,3:174\n1131#2,3:180\n1128#2,6:259\n1128#2,6:352\n1128#2,6:358\n1128#2,6:370\n1#3:153\n1739#4:166\n1814#4,3:167\n1221#4:170\n777#4:177\n873#4,2:178\n75#5:183\n122#6:184\n122#6:253\n122#6:254\n122#6:282\n122#6:319\n122#6:368\n122#6:369\n122#6:376\n99#7:185\n96#7,9:186\n106#7:258\n99#7:377\n96#7,9:378\n106#7:412\n81#8,6:195\n88#8,6:210\n81#8,6:227\n88#8,6:242\n96#8:251\n96#8:257\n81#8,6:293\n88#8,6:308\n96#8:317\n81#8,6:330\n88#8,6:345\n96#8:366\n81#8,6:387\n88#8,6:402\n96#8:411\n391#9,9:201\n400#9:216\n391#9,9:233\n400#9,3:248\n401#9,2:255\n391#9,9:299\n400#9,3:314\n391#9,9:336\n400#9:351\n401#9,2:364\n391#9,9:393\n400#9,3:408\n87#10:217\n84#10,9:218\n94#10:252\n87#10:283\n84#10,9:284\n94#10:318\n168#11,13:265\n85#12:278\n85#12:279\n117#12,2:280\n70#13:320\n67#13,9:321\n77#13:367\n*S KotlinDebug\n*F\n+ 1 DesktopTranslationLanguageUi.kt\ncom/music/bitchord/desktop/DesktopTranslationLanguageUiKt\n*L\n48#1:150,3\n48#1:154,3\n49#1:157,6\n53#1:163,3\n53#1:171,3\n58#1:174,3\n58#1:180,3\n95#1:259,6\n80#1:352,6\n81#1:358,6\n89#1:370,6\n55#1:166\n55#1:167,3\n56#1:170\n60#1:177\n60#1:178,2\n124#1:183\n126#1:184\n139#1:253\n144#1:254\n64#1:282\n77#1:319\n87#1:368\n88#1:369\n108#1:376\n117#1:185\n117#1:186,9\n117#1:258\n108#1:377\n108#1:378,9\n108#1:412\n117#1:195,6\n117#1:210,6\n129#1:227,6\n129#1:242,6\n129#1:251\n117#1:257\n64#1:293,6\n64#1:308,6\n64#1:317\n77#1:330,6\n77#1:345,6\n77#1:366\n108#1:387,6\n108#1:402,6\n108#1:411\n117#1:201,9\n117#1:216\n129#1:233,9\n129#1:248,3\n117#1:255,2\n64#1:299,9\n64#1:314,3\n77#1:336,9\n77#1:351\n77#1:364,2\n108#1:393,9\n108#1:408,3\n129#1:217\n129#1:218,9\n129#1:252\n64#1:283\n64#1:284,9\n64#1:318\n98#1:265,13\n47#1:278\n49#1:279\n49#1:280,2\n77#1:320\n77#1:321,9\n77#1:367\n*E\n"
)
public final class DesktopTranslationLanguageUiKt {
   @FunctionKeyMeta(key = -1780347157, startOffset = 1876, endOffset = 4917)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopTranslationLanguageDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-1780347157);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopTranslationLanguageDialog)N(onDismiss)46@1991L16,47@2025L81,48@2125L31,52@2347L181,57@2545L187,62@2796L2119,62@2738L2177:DesktopTranslationLanguageUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1780347157, $dirty, -1, "com.music.bitchord.desktop.DesktopTranslationLanguageDialog (DesktopTranslationLanguageUi.kt:45)"
            );
         }

         State stored$delegate = SnapshotStateKt.collectAsState(DesktopTranslationSetting.INSTANCE.getLanguage(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, -1516629220, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer named = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = named.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var67;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var12/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$locale$1 */ = 0;
            CharSequence $i$f$cachex = DesktopStrings.INSTANCE.resolvedTag();
            CharSequence var10000;
            if (StringsKt.isBlank($i$f$cachex)) {
               int var14/* $VF was: $i$a$-ifBlank-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$locale$1$1 */ = 0;
               var10000 = "en";
            } else {
               var10000 = $i$f$cachex;
            }

            Object value$iv = Locale.forLanguageTag((String)var10000);
            named.updateRememberedValue(value$iv);
            var67 = value$iv;
         } else {
            var67 = it$iv;
         }

         Locale filter$delegate = (Locale)var67;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Locale locale = filter$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1516626070, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var32 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var32.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var48/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$filter$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            var32.updateRememberedValue(value$iv);
            var67 = value$iv;
         } else {
            var67 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var30 = (MutableState)var67;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState filter$delegatex = var30;
         ComposerKt.sourceInformationMarkerStart($composer, -1516618816, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var36 = $composer;
         it$iv = false;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var36.rememberedValue();
         int var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
            var67 = var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         } else {
            int var52/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$named$1 */ = 0;
            Iterable var15 = TranslationLanguagesKt.getTRANSLATION_LANGUAGES();
            int $i$f$map = 0;
            Iterable needle = var15;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : needle) {
               TranslationLanguage $i$f$filterTo = (TranslationLanguage)item$iv$iv;
               Collection var23 = destination$iv$iv;
               int var24/* $VF was: $i$a$-map-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$named$1$1 */ = 0;
               String var69 = $i$f$filterTo.getCode();
               String var10001 = $i$f$filterTo.getCode();
               Intrinsics.checkNotNull(locale);
               var23.add(TuplesKt.to(var69, TranslationLanguagesKt.translationLanguageName(var10001, locale)));
            }

            var15 = (Iterable & List)destination$iv$iv;
            $i$f$map = 0;
            Object value$iv = CollectionsKt.sortedWith(
               var15, new DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$lambda$5$$inlined$sortedBy$1(locale)
            );
            var36.updateRememberedValue(value$iv);
            var67 = value$iv;
         }

         List var33 = (List)var67;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List namedx = var33;
         String var37 = DesktopTranslationLanguageDialog$lambda$3(filter$delegatex);
         ComposerKt.sourceInformationMarkerStart($composer, -1516612474, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var43 = $composer;
         boolean invalid$ivxx = $composer.changed(namedx) | $composer.changed(var37);
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object it$ivx = var43.rememberedValue();
         int var55/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var67 = it$ivx;
         } else {
            int var57/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$shown$1 */ = 0;
            String var71 = StringsKt.trim(DesktopTranslationLanguageDialog$lambda$3(filter$delegatex)).toString();
            Intrinsics.checkNotNull(locale);
            var71 = var71.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(var71, "toLowerCase(...)");
            String needle = var71;
            List var73;
            if (StringsKt.isBlank(needle)) {
               var73 = namedx;
            } else {
               Iterable $this$filter$iv = namedx;
               int $i$f$filter = 0;
               Iterable var61 = $this$filter$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$filterTo = 0;

               for (Object element$iv$iv : var61) {
                  Pair it = (Pair)element$iv$iv;
                  int var26/* $VF was: $i$a$-filter-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$shown$1$1 */ = 0;
                  var71 = ((String)it.getSecond()).toLowerCase(locale);
                  Intrinsics.checkNotNullExpressionValue(var71, "toLowerCase(...)");
                  if (StringsKt.contains$default(var71, needle, false, 2, null)) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               var73 = (List)destination$iv$iv;
            }

            Object value$iv = var73;
            var43.updateRememberedValue(value$iv);
            var67 = value$iv;
         }

         it$iv = (List)var67;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List shown = (List)it$iv;
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            420,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(
               -391613460, true, DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7, $composer, 54
            ),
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

      ScopeUpdateScope var76 = $composer.endRestartGroup();
      if (var76 != null) {
         var76.updateScope(DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$8);
      }
   }

   @FunctionKeyMeta(key = 756401630, startOffset = 4939, endOffset = 6239)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LanguageRow(String name, String detail, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(756401630);
      ComposerKt.sourceInformation(
         $composer, "C(LanguageRow)N(name,detail,selected,onClick)119@5094L38,125@5473L17,116@5031L1206:DesktopTranslationLanguageUi.kt#crriy5"
      );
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
            ComposerKt.traceEventStart(756401630, $dirty, -1, "com.music.bitchord.desktop.LanguageRow (DesktopTranslationLanguageUi.kt:115)");
         }

         Modifier var10000 = DesktopSurfacesKt.desktopRowClickable(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), false, onClick, $composer, 6 | 896 & $dirty >> 3, 1
         );
         boolean var10001;
         if (selected) {
            $composer.startReplaceGroup(1052506110);
            ComposerKt.sourceInformation($composer, "123@5360L7");
            CompositionLocal horizontalArrangement$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
            Composer verticalAlignment$iv = $composer;
            int $changed$iv = 6;
            int $i$f$getCurrent = 0;
            ComposerKt.sourceInformationMarkerStart(verticalAlignment$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object $i$f$Row = verticalAlignment$iv.consume(horizontalArrangement$iv);
            ComposerKt.sourceInformationMarkerEnd(verticalAlignment$iv);
            boolean modifier$iv = !(Boolean)$i$f$Row;
            $composer.endReplaceGroup();
            var10001 = modifier$iv;
         } else {
            $composer.startReplaceGroup(-1732047721);
            $composer.endReplaceGroup();
            var10001 = false;
         }

         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            var10000,
            var10001
               ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
               )
               : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
            null,
            2,
            null
         );
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var93 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var74 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var93, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Vertical var78 = Alignment.Companion.getCenterVertically();
         Composer var79 = $composer;
         short var80 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var79, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var78, var79, 14 & var80 >> 3 | 112 & var80 >> 3);
         Modifier modifier$iv$iv = var74;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var79;
         int $changed$iv$iv = 112 & var80 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var80 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$LanguageRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopTranslationLanguageUiKt$LanguageRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1270846975, "C128@5583L373:DesktopTranslationLanguageUi.kt#crriy5");
         Modifier $this$dp$ivx = RowScope.weight$default($this$LanguageRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$ivx = $this$dp$ivx;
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
         int var55/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$LanguageRow_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Column-DesktopTranslationLanguageUiKt$LanguageRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 2195294, "C131@5691L10,129@5625L226,135@5899L10,135@5864L82:DesktopTranslationLanguageUi.kt#crriy5"
         );
         TextStyle var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         FontWeight var64 = selected ? FontWeight.Companion.getSemiBold() : FontWeight.Companion.getNormal();
         long var65 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            name, null, var65, null, 0L, null, var64, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384 | 14 & $dirty, 0, 131002
         );
         var63 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long var67 = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            detail, null, var67, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var63, $composerxx, 384 | 14 & $dirty >> 3, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         if (selected) {
            $composerx.startReplaceGroup(-1270466420);
            ComposerKt.sourceInformation($composerx, "138@5993L29,139@6035L186");
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 10;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            ImageVector var83 = BitChordIcons.INSTANCE.getCheck();
            long var69 = DesktopAccentKt.getDesktopAccent();
            var10000 = Modifier.Companion;
            $changed$ivx = 18;
            $i$f$Column = 0;
            Modifier var84 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var83, null, var84, var69, $composerx, 432, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1270224248);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var79);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var92 = $composer.endRestartGroup();
      if (var92 != null) {
         var92.updateScope(DesktopTranslationLanguageUiKt::LanguageRow$lambda$1);
      }
   }

   private static final Unit DesktopTranslationLanguageDialog$lambda$7$1$0$0(MutableState $filter$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopTranslationLanguageDialog$lambda$4($filter$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTranslationLanguageDialog$lambda$7$1$1$0() {
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTranslationLanguageDialog$lambda$7$2$0$0$0$0() {
      DesktopTranslationSetting.INSTANCE.set("");
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1763444607, startOffset = 3938, endOffset = 4309)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopTranslationLanguageDialog$lambda$7$2$0$0(
      Locale $locale, State $stored$delegate, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C94@4239L37,90@3956L339:DesktopTranslationLanguageUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1763444607,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopTranslationLanguageDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopTranslationLanguageUi.kt:90)"
            );
         }

         String var10000 = DesktopStrings.INSTANCE.get("d_follow_the_app_language", "Follow the app language");
         String var10001 = DesktopStrings.INSTANCE.resolvedTag();
         Intrinsics.checkNotNull($locale);
         var10001 = TranslationLanguagesKt.translationLanguageName(var10001, $locale);
         boolean var10002 = StringsKt.isBlank(DesktopTranslationLanguageDialog$lambda$0($stored$delegate));
         ComposerKt.sourceInformationMarkerStart($composer, 1841824262, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var14 = var10002;
            String var13 = var10001;
            String var12 = var10000;
            int var11/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$3$1$1$1 */ = 0;
            Function0 var15 = DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$2$0$0$0$0;
            var10000 = var12;
            var10001 = var13;
            var10002 = var14;
            Object value$iv = var15;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         } else {
            var10003 = it$iv;
         }

         Function0 var5 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LanguageRow(var10000, var10001, var10002, var5, $composer, 3072);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object DesktopTranslationLanguageDialog$lambda$7$2$0$1(Pair it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getFirst();
   }

   private static final Unit DesktopTranslationLanguageDialog$lambda$7$2$0(List $shown, Locale $locale, State $stored$delegate, LazyListScope $this$LazyColumn) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1763444607, true, DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$2$0$0),
         3,
         null
      );
      LazyListScope $this$items_u24default$iv = $this$LazyColumn;
      List items$iv = $shown;
      Function1 key$iv = DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$2$0$1;
      Function1 contentType$iv = DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$lambda$7$2$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         key$iv != null ? new DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$lambda$7$2$0$$inlined$items$default$2(key$iv, items$iv) : null,
         new DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$lambda$7$2$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$lambda$7$2$0$$inlined$items$default$4(items$iv, $stored$delegate)
         )
      );
      return Unit.INSTANCE;
   }

   private static final String DesktopTranslationLanguageDialog$lambda$0(State<String> $stored$delegate) {
      State $this$getValue$iv = $stored$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final String DesktopTranslationLanguageDialog$lambda$3(MutableState<String> $filter$delegate) {
      State $this$getValue$iv = $filter$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopTranslationLanguageDialog$lambda$4(MutableState<String> $filter$delegate, String var1) {
      MutableState $this$setValue$iv = $filter$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -391613460, startOffset = 2796, endOffset = 4915)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopTranslationLanguageDialog$lambda$7(
      State $stored$delegate,
      List $shown,
      MutableState $filter$delegate,
      Locale $locale,
      Function0 $onDismiss,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer,
         "C63@2858L17,63@2806L584,76@3449L17,76@3400L326,86@3789L34,88@3919L734,85@3736L917,107@4712L17,107@4663L246:DesktopTranslationLanguageUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$DesktopDialogPanel) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -391613460, $dirty, -1, "com.music.bitchord.desktop.DesktopTranslationLanguageDialog.<anonymous> (DesktopTranslationLanguageUi.kt:63)"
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
         Modifier var59 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var59;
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
         int var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopTranslationLanguageDialog_u24lambda_u247_u240 = ColumnScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Column-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1119416053, "C66@3034L10,64@2910L197,71@3302L10,69@3120L260:DesktopTranslationLanguageUi.kt#crriy5"
         );
         String $this$cache$iv = DesktopStrings.INSTANCE.get("translation_language", "Translation language");
         TextStyle invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         long $i$f$cache = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$cache$iv, null, $i$f$cache, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 384, 0, 131066
         );
         $this$cache$iv = DesktopStrings.INSTANCE.get("d_what_the_translate_button_translates_into", "What the translate button on the lyrics translates into");
         invalid$iv = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         $i$f$cache = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$cache$iv, null, $i$f$cache, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, invalid$iv, $composerx, 384, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var61 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         $composer$iv = $composer;
         $changed$iv = 0;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         modifier$iv$iv = var61;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = $composer$iv;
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
         var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$ivx;
         BoxScope $this$DesktopTranslationLanguageDialog_u24lambda_u247_u241 = BoxScopeInstance.INSTANCE;
         var36/* $VF was: $i$a$-Column-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -810339640, "C79@3567L15,80@3611L2,77@3483L233:DesktopTranslationLanguageUi.kt#crriy5");
         String var154 = DesktopTranslationLanguageDialog$lambda$3($filter$delegate);
         ComposerKt.sourceInformationMarkerStart($composerx, -580326847, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var139 = $composerx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$iv = var139.rememberedValue();
         int var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var160;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var42 = var154;
            int var43/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$2$1 */ = 0;
            var160 = DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$1$0$0;
            var154 = var42;
            Object value$iv = var160;
            var139.updateRememberedValue(value$iv);
            var160 = (Function1)value$iv;
         } else {
            var160 = (Function1)it$iv;
         }

         Function1 var45 = var160;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var160 = var45;
         ComposerKt.sourceInformationMarkerStart($composerx, -580325452, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var140 = $composerx;
         boolean invalid$ivxx = false;
         int $i$f$cachexx = 0;
         it$iv = var140.rememberedValue();
         var41/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (it$iv == Composer.Companion.getEmpty()) {
            Function1 var46 = var45;
            String var149 = var154;
            int var150/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$2$2 */ = 0;
            Function0 var47 = DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$1$1$0;
            var154 = var149;
            var160 = var46;
            Object value$iv = var47;
            var140.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$iv;
         }

         Function0 var152 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopSearchField(
            var154, var160, var152, null, null, null, DesktopStrings.INSTANCE.get("d_filter_languages", "Filter languages"), $composerx, 432, 56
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
         var10000 = var10000.then(
            DesktopSurfacesKt.desktopPanelBody_djqs_MU/* $VF was: desktopPanelBody-djqs-MU */(
               $this$DesktopDialogPanel, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, false, $composer, 48 | 14 & $dirty, 6
            )
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         Object var162 = null;
         var10002 = null;
         boolean var10003 = false;
         $this$dp$iv = 2;
         $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Vertical var10004 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1616623658, "CC(remember):DesktopTranslationLanguageUi.kt#9igjgp");
         Composer var76 = $composer;
         boolean invalid$ivxxx = $composer.changed($stored$delegate) | $composer.changedInstance($shown);
         int $i$f$cachexxx = 0;
         $changed$iv = (int)var76.rememberedValue();
         $i$f$Column = 0;
         Object var10009;
         if (!invalid$ivxxx && $changed$iv != Composer.Companion.getEmpty()) {
            var10009 = $changed$iv;
         } else {
            Object var56 = null;
            boolean var55 = false;
            Object var54 = null;
            Object var53 = null;
            androidx.compose.foundation.layout.Arrangement.Vertical var52 = var10004;
            boolean var51 = false;
            Object var50 = null;
            Object var49 = null;
            Modifier var48 = var10000;
            int var93/* $VF was: $i$a$-cache-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$3 */ = 0;
            Function1 var57 = DesktopTranslationLanguageUiKt::DesktopTranslationLanguageDialog$lambda$7$2$0;
            var10000 = var48;
            var162 = var49;
            var10002 = var50;
            var10003 = var51;
            var10004 = var52;
            var10005 = var53;
            var10006 = var54;
            var10007 = var55;
            var10008 = var56;
            Object value$iv = var57;
            var76.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var65 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            (LazyListState)var162,
            (PaddingValues)var10002,
            var10003,
            var10004,
            (androidx.compose.ui.Alignment.Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var65,
            $composer,
            24576,
            494
         );
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         float var163 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Modifier var68 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var163, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $composer$iv = $composer;
         $changed$iv = 0;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         modifier$iv$iv = var68;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = $composer$iv;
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
         var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         $composer$ivx = $composer$iv$iv$iv;
         var32/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & $changed$iv >> 6;
         $composerx = $composer$ivx;
         RowScope $this$DesktopTranslationLanguageDialog_u24lambda_u247_u243 = RowScopeInstance.INSTANCE;
         var36/* $VF was: $i$a$-Column-DesktopTranslationLanguageUiKt$DesktopTranslationLanguageDialog$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 399175500, "C108@4764L27,109@4804L95:DesktopTranslationLanguageUi.kt#crriy5");
         SpacerKt.Spacer(
            RowScope.weight$default($this$DesktopTranslationLanguageDialog_u24lambda_u247_u243, Modifier.Companion, 1.0F, false, 2, null), $composerx, 0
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
            ComposableSingletons$DesktopTranslationLanguageUiKt.INSTANCE.getLambda$_1585153907$desktopApp/* $VF was: getLambda$-1585153907$desktopApp */(),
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

   private static final Unit DesktopTranslationLanguageDialog$lambda$8(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopTranslationLanguageDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit LanguageRow$lambda$1(
      String $name, String $detail, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      LanguageRow($name, $detail, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
