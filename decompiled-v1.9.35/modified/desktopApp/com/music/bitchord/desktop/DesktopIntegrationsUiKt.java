package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.music.bitchord.ui.icons.BitChordIcons;
import com.my.kizzy.rpc.UserInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a'\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\f\u001ak\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aA\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010 \u001a\u001b\u0010!\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001aO\u0010\"\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010%¨\u0006&²\u0006\n\u0010'\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\bX\u008a\u008e\u0002",
   d2 = {
         "DesktopLastfmLoginDialog",
         "",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopListenBrainzTokenDialog",
         "DialogHeading",
         "title",
         "",
         "message",
         "isError",
         "",
         "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V",
         "DialogField",
         "value",
         "onValueChange",
         "Lkotlin/Function1;",
         "placeholder",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "enabled",
         "isPassword",
         "imeAction",
         "Landroidx/compose/ui/text/input/ImeAction;",
         "onSubmit",
         "DialogField-vdpxvcM",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "DialogActions",
         "confirm",
         "confirmEnabled",
         "busy",
         "onConfirm",
         "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopDiscordTokenDialog",
         "DesktopTextValueDialog",
         "initial",
         "onSave",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "showAppKey",
         "apiKey",
         "apiSecret",
         "username",
         "password",
         "error",
         "token"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopIntegrationsUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopIntegrationsUi.kt\ncom/music/bitchord/desktop/DesktopIntegrationsUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,424:1\n1128#2,6:425\n1128#2,6:431\n1128#2,6:437\n1128#2,6:443\n1128#2,6:449\n1128#2,6:455\n1128#2,6:461\n1128#2,3:474\n1131#2,3:478\n1128#2,6:481\n1128#2,6:487\n1128#2,6:493\n1128#2,6:499\n1128#2,6:505\n1128#2,6:551\n1128#2,6:624\n1128#2,6:635\n1128#2,6:717\n1128#2,6:723\n1128#2,6:729\n1128#2,3:742\n1131#2,3:746\n1128#2,6:749\n1128#2,6:755\n1128#2,6:761\n1128#2,6:767\n1128#2,6:773\n1128#2,6:800\n1128#2,6:807\n1128#2,6:813\n1128#2,6:849\n1128#2,6:855\n1128#2,6:865\n1128#2,6:872\n1128#2,6:878\n1128#2,6:884\n1128#2,6:893\n1128#2,6:899\n1128#2,6:937\n1128#2,6:947\n1128#2,6:962\n1128#2,6:968\n1128#2,6:974\n1128#2,6:983\n1128#2,6:989\n1128#2,6:995\n599#3:467\n596#3,6:468\n599#3:735\n596#3,6:736\n597#4:477\n597#4:745\n122#5:511\n122#5:545\n122#5:557\n122#5:558\n122#5:559\n122#5:634\n122#5:672\n122#5:681\n122#5:710\n122#5:711\n122#5:712\n122#5:806\n122#5:819\n122#5:820\n122#5:871\n122#5:905\n75#6:512\n75#6:546\n87#7:513\n84#7,9:514\n94#7:550\n81#8,6:523\n88#8,6:538\n96#8:549\n81#8,6:570\n88#8,6:585\n81#8,6:602\n88#8,6:617\n96#8:632\n81#8,6:650\n88#8,6:665\n96#8:675\n96#8:679\n81#8,6:688\n88#8,6:703\n96#8:715\n81#8,6:827\n88#8,6:842\n96#8:863\n81#8,6:915\n88#8,6:930\n96#8:945\n391#9,9:529\n400#9:544\n401#9,2:547\n391#9,9:576\n400#9:591\n391#9,9:608\n400#9:623\n401#9,2:630\n391#9,9:656\n400#9:671\n401#9,2:673\n401#9,2:677\n391#9,9:694\n400#9:709\n401#9,2:713\n391#9,9:833\n400#9:848\n401#9,2:861\n391#9,9:921\n400#9:936\n401#9,2:943\n99#10:560\n96#10,9:561\n106#10:680\n99#10,6:682\n106#10:716\n99#10,6:821\n106#10:864\n99#10:906\n97#10,8:907\n106#10:946\n70#11:592\n67#11,9:593\n77#11:633\n70#11:641\n68#11,8:642\n77#11:676\n85#12:779\n117#12,2:780\n85#12:782\n117#12,2:783\n85#12:785\n117#12,2:786\n85#12:788\n117#12,2:789\n85#12:791\n117#12,2:792\n85#12:794\n117#12,2:795\n85#12:797\n117#12,2:798\n85#12:890\n117#12,2:891\n85#12:953\n117#12,2:954\n85#12:956\n117#12,2:957\n85#12:959\n117#12,2:960\n85#12:980\n117#12,2:981\n*S KotlinDebug\n*F\n+ 1 DesktopIntegrationsUi.kt\ncom/music/bitchord/desktop/DesktopIntegrationsUiKt\n*L\n63#1:425,6\n64#1:431,6\n65#1:437,6\n66#1:443,6\n67#1:449,6\n68#1:455,6\n69#1:461,6\n70#1:474,3\n70#1:478,3\n71#1:481,6\n72#1:487,6\n188#1:493,6\n189#1:499,6\n190#1:505,6\n261#1:551,6\n285#1:624,6\n291#1:635,6\n340#1:717,6\n341#1:723,6\n342#1:729,6\n343#1:742,3\n343#1:746,3\n344#1:749,6\n345#1:755,6\n402#1:761,6\n403#1:767,6\n404#1:773,6\n107#1:800,6\n116#1:807,6\n121#1:813,6\n132#1:849,6\n143#1:855,6\n154#1:865,6\n162#1:872,6\n166#1:878,6\n174#1:884,6\n205#1:893,6\n208#1:899,6\n215#1:937,6\n223#1:947,6\n369#1:962,6\n373#1:968,6\n380#1:974,6\n410#1:983,6\n412#1:989,6\n419#1:995,6\n70#1:467\n70#1:468,6\n343#1:735\n343#1:736,6\n70#1:477\n343#1:745\n232#1:511\n243#1:545\n266#1:557\n267#1:558\n269#1:559\n291#1:634\n294#1:672\n309#1:681\n316#1:710\n317#1:711\n319#1:712\n113#1:806\n128#1:819\n129#1:820\n159#1:871\n212#1:905\n233#1:512\n246#1:546\n231#1:513\n231#1:514,9\n231#1:550\n231#1:523,6\n231#1:538,6\n231#1:549\n263#1:570,6\n263#1:585,6\n272#1:602,6\n272#1:617,6\n272#1:632\n290#1:650,6\n290#1:665,6\n290#1:675\n263#1:679\n308#1:688,6\n308#1:703,6\n308#1:715\n127#1:827,6\n127#1:842,6\n127#1:863\n211#1:915,6\n211#1:930,6\n211#1:945\n231#1:529,9\n231#1:544\n231#1:547,2\n263#1:576,9\n263#1:591\n272#1:608,9\n272#1:623\n272#1:630,2\n290#1:656,9\n290#1:671\n290#1:673,2\n263#1:677,2\n308#1:694,9\n308#1:709\n308#1:713,2\n127#1:833,9\n127#1:848\n127#1:861,2\n211#1:921,9\n211#1:936\n211#1:943,2\n263#1:560\n263#1:561,9\n263#1:680\n308#1:682,6\n308#1:716\n127#1:821,6\n127#1:864\n211#1:906\n211#1:907,8\n211#1:946\n272#1:592\n272#1:593,9\n272#1:633\n290#1:641\n290#1:642,8\n290#1:676\n63#1:779\n63#1:780,2\n64#1:782\n64#1:783,2\n65#1:785\n65#1:786,2\n66#1:788\n66#1:789,2\n67#1:791\n67#1:792,2\n68#1:794\n68#1:795,2\n69#1:797\n69#1:798,2\n188#1:890\n188#1:891,2\n340#1:953\n340#1:954,2\n341#1:956\n341#1:957,2\n342#1:959\n342#1:960,2\n402#1:980\n402#1:981,2\n*E\n"
)
public final class DesktopIntegrationsUiKt {
   @FunctionKeyMeta(key = -28502954, startOffset = 2839, endOffset = 7955)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopLastfmLoginDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-28502954);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopLastfmLoginDialog)N(onDismiss)62@2971L34,63@3024L71,64@3117L74,65@3212L73,66@3306L31,67@3355L42,68@3414L34,69@3465L24,70@3506L29,71@3561L40,71@3540L61,94@4491L3462,94@4433L3520:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-28502954, $dirty, -1, "com.music.bitchord.desktop.DesktopLastfmLoginDialog (DesktopIntegrationsUi.kt:60)");
         }

         boolean hasAppKey = DesktopScrobbling.INSTANCE.getCanSignInToLastFm();
         ComposerKt.sourceInformationMarkerStart($composer, -1621530760, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer apiSecret$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = apiSecret$delegate.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var12/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$showAppKey$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            apiSecret$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState apiKey$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState showAppKey$delegate = apiKey$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1621529027, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var32 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var32.rememberedValue();
         int var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$apiKey$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(DesktopScrobbleSettings.INSTANCE.getLastfmApiKey().getValue(), null, 2, null);
            var32.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var30 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         apiKey$delegate = var30;
         ComposerKt.sourceInformationMarkerStart($composer, -1621526048, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var36 = $composer;
         it$iv = false;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var36.rememberedValue();
         int var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var14/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$apiSecret$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(DesktopScrobbleSettings.INSTANCE.getLastfmApiSecret().getValue(), null, 2, null);
            var36.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var33 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState apiSecret$delegatex = var33;
         ComposerKt.sourceInformationMarkerStart($composer, -1621523009, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var66/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$username$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(DesktopScrobbleSettings.INSTANCE.getLastfmUsername().getValue(), null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var37 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState username$delegate = var37;
         ComposerKt.sourceInformationMarkerStart($composer, -1621520043, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var47 = $composer;
         boolean invalid$ivxxx = false;
         var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var66/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var47.rememberedValue();
         int var75/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (var66/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$password$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            var47.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var66/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         }

         MutableState var42 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState password$delegate = var42;
         ComposerKt.sourceInformationMarkerStart($composer, -1621518464, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var55 = $composer;
         boolean invalid$ivxxxx = false;
         var66/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         var75/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var55.rememberedValue();
         int var82/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (var75/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$error$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var55.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var75/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
         }

         MutableState var48 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState error$delegate = var48;
         ComposerKt.sourceInformationMarkerStart($composer, -1621516584, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var63 = $composer;
         boolean invalid$ivxxxxx = false;
         var75/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         var82/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)var63.rememberedValue();
         int var88/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (var82/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$busy$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var63.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var82/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         }

         MutableState var56 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState busy$delegate = var56;
         Composer var70 = $composer;
         boolean var78 = false;
         var82/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var70, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
         Composer composer$iv = var70;
         ComposerKt.sourceInformationMarkerStart(var70, 683736516, "CC(remember):Effects.kt#9igjgp");
         Composer var93 = var70;
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cachex = 0;
         Object it$iv$iv = var93.rememberedValue();
         int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var23/* $VF was: $i$a$-cache-EffectsKt$rememberCoroutineScope$2$iv */ = 0;
            int var24/* $VF was: $i$a$-rememberCoroutineScope-EffectsKt$rememberCoroutineScope$1 */ = 0;
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer$iv);
            var93.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CoroutineScope var25 = (CoroutineScope)var10000;
         ComposerKt.sourceInformationMarkerEnd(var70);
         CoroutineScope var26 = var25;
         ComposerKt.sourceInformationMarkerEnd(var70);
         CoroutineScope scope = var26;
         ComposerKt.sourceInformationMarkerStart($composer, -1621513645, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var79 = $composer;
         boolean invalid$ivxxxxxx = false;
         var88/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object it$ivx = var79.rememberedValue();
         invalid$iv$iv = (boolean)0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            $i$f$cachex = 0;
            Object value$iv = new FocusRequester();
            var79.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         FocusRequester var71 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focus = var71;
         Unit var111 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -1621511874, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var80 = $composer;
         invalid$ivxxxxxx = false;
         var88/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         it$ivx = var80.rememberedValue();
         invalid$iv$iv = (boolean)0;
         Object var113;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Unit var27 = var111;
            $i$f$cachex = 0;
            var113 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           FocusRequester var4 = focus;

                           try {
                              int var6/* $VF was: $i$a$-runCatching-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$1$1$1 */ = 0;
                              Object var8 = Result.constructor_impl/* $VF was: constructor-impl */(
                                 Boxing.boxBoolean(FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(var4, 0, 1, null))
                              );
                           } catch (Throwable var7) {
                              Object $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     Function2 var3 = new <anonymous constructor>($completion);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var111 = var27;
            it$iv$iv = var113;
            var80.updateRememberedValue(it$iv$iv);
            var113 = (Function2)it$iv$iv;
         } else {
            var113 = (Function2)it$ivx;
         }

         Function2 var72 = var113;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var111, var72, $composer, 6);
         invalid$ivxxxxx = !StringsKt.isBlank(DesktopLastfmLoginDialog$lambda$10(username$delegate))
            && !StringsKt.isBlank(DesktopLastfmLoginDialog$lambda$13(password$delegate))
            && (
               hasAppKey
                  || !StringsKt.isBlank(DesktopLastfmLoginDialog$lambda$4(apiKey$delegate))
                     && !StringsKt.isBlank(DesktopLastfmLoginDialog$lambda$7(apiSecret$delegatex))
            );
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            400,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(2106813813, true, DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23, $composer, 54),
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

      ScopeUpdateScope var112 = $composer.endRestartGroup();
      if (var112 != null) {
         var112.updateScope(DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$24);
      }
   }

   @FunctionKeyMeta(key = 2057876120, startOffset = 8168, endOffset = 9891)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopListenBrainzTokenDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(2057876120);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopListenBrainzTokenDialog)N(onDismiss)187@8245L76,188@8338L29,189@8393L40,189@8372L61,197@8683L1206,197@8625L1264:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2057876120, $dirty, -1, "com.music.bitchord.desktop.DesktopListenBrainzTokenDialog (DesktopIntegrationsUi.kt:186)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1933997700, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var11/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$token$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(DesktopScrobbleSettings.INSTANCE.getListenBrainzToken().getValue(), null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState focus = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState token$delegate = focus;
         ComposerKt.sourceInformationMarkerStart($composer, 1934000629, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var19 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var19.rememberedValue();
         int var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var12/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$focus$1 */ = 0;
            Object value$iv = new FocusRequester();
            var19.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         FocusRequester var17 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focusx = var17;
         Unit var33 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 1934002400, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var20 = $composer;
         invalid$ivx = false;
         it$iv = 0;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var20.rememberedValue();
         var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var35;
         if (var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            Unit var14 = var33;
            int var31/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$1 */ = 0;
            var35 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           FocusRequester var4 = focus;

                           try {
                              int var6/* $VF was: $i$a$-runCatching-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$1$1$1 */ = 0;
                              Object var8 = Result.constructor_impl/* $VF was: constructor-impl */(
                                 Boxing.boxBoolean(FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(var4, 0, 1, null))
                              );
                           } catch (Throwable var7) {
                              Object $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     Function2 var3 = new <anonymous constructor>($completion);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var33 = var14;
            Object value$iv = var35;
            var20.updateRememberedValue(value$iv);
            var35 = (Function2)value$iv;
         } else {
            var35 = var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         Function2 var18 = var35;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var33, var18, $composer, 6);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            380,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(1609136247, true, DesktopIntegrationsUiKt::DesktopListenBrainzTokenDialog$lambda$5, $composer, 54),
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

      ScopeUpdateScope var34 = $composer.endRestartGroup();
      if (var34 != null) {
         var34.updateScope(DesktopIntegrationsUiKt::DesktopListenBrainzTokenDialog$lambda$6);
      }
   }

   @FunctionKeyMeta(key = 229587532, startOffset = 9913, endOffset = 10736)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogHeading(String title, String message, boolean isError, Composer $composer, int $changed, int var5) {
      $composer = $composer.startRestartGroup(229587532);
      ComposerKt.sourceInformation($composer, "C(DialogHeading)N(title,message,isError)231@10056L17,232@10152L7,230@9995L739:DesktopIntegrationsUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(message) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(isError) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 4) != 0) {
            isError = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(229587532, $dirty, -1, "com.music.bitchord.desktop.DialogHeading (DesktopIntegrationsUi.kt:229)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 18;
         $i$f$getDp = 0;
         Modifier var48 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         CompositionLocal horizontalAlignment$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer $composer$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object measurePolicy$iv = $composer$iv.consume(horizontalAlignment$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         Horizontal var51 = (Boolean)measurePolicy$iv ? Alignment.Companion.getStart() : Alignment.Companion.getCenterHorizontally();
         $composer$iv = $composer;
         byte var53 = 0;
         $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, var51, $composer$iv, 14 & var53 >> 3 | 112 & var53 >> 3);
         Modifier modifier$iv$iv = var48;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & var53 << 3;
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
         int $changedx = 6 | 112 & var53 >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DialogHeading_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Column-DesktopIntegrationsUiKt$DialogHeading$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1253448781, "C236@10287L10,234@10228L171,243@10522L10,245@10671L7,240@10408L320:DesktopIntegrationsUi.kt#crriy5"
         );
         TextStyle var35 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         FontWeight $this$dp$ivx = FontWeight.Companion.getSemiBold();
         long var37 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            var37,
            null,
            0L,
            null,
            $this$dp$ivx,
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
            var35,
            $composerx,
            1573248 | 14 & $dirty,
            0,
            131002
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 5;
         int $i$f$getDpx = 0;
         Modifier var56 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
         );
         TextStyle var58 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         var37 = isError ? DesktopAppKt.getDesktopDestructive() : DesktopAppKt.getDesktopSecondary();
         CompositionLocal this_$iv = DesktopSurfacesKt.getLocalDesktopPanelIsPage();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 6;
         int $i$f$getCurrentx = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var44 = $composer$ivxx.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         int var45 = (Boolean)var44
            ? TextAlign.Companion.getStart_e0LSkKk/* $VF was: getStart-e0LSkKk */()
            : TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            message,
            var56,
            var37,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(var45),
            0L,
            0,
            false,
            0,
            0,
            null,
            var58,
            $composerx,
            48 | 14 & $dirty >> 3,
            0,
            130040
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

      ScopeUpdateScope var61 = $composer.endRestartGroup();
      if (var61 != null) {
         var61.updateScope(DesktopIntegrationsUiKt::DialogHeading$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -460167913, startOffset = 10813, endOffset = 12682)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
      String value,
      Function1<? super String, Unit> onValueChange,
      String placeholder,
      Modifier modifier,
      boolean enabled,
      boolean isPassword,
      int imeAction,
      Function0<Unit> onSubmit,
      Composer $composer,
      int $changed,
      int var10
   ) {
      $composer = $composer.startRestartGroup(-460167913);
      ComposerKt.sourceInformation(
         $composer,
         "C(DialogField)N(value,onValueChange,placeholder,modifier,enabled,isPassword,imeAction:c#ui.text.input.ImeAction,onSubmit)260@11078L2,265@11174L17,262@11090L1590:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(value) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(placeholder) ? 256 : 128;
      }

      if ((var10 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(enabled) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPassword) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(imeAction) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onSubmit) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var10 & 16) != 0) {
            enabled = true;
         }

         if ((var10 & 32) != 0) {
            isPassword = false;
         }

         if ((var10 & 64) != 0) {
            imeAction = ImeAction.Companion.getDone_eUduSuo/* $VF was: getDone-eUduSuo */();
         }

         if ((var10 & 128) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, 160275577, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
            Composer horizontalArrangement$iv = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = horizontalArrangement$iv.rememberedValue();
            int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var18/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DialogField$1 */ = 0;
               Object value$iv = DesktopIntegrationsUiKt::DialogField_vdpxvcM$lambda$0$0;
               horizontalArrangement$iv.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 modifier$iv = (Function0)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onSubmit = modifier$iv;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-460167913, $dirty, -1, "com.music.bitchord.desktop.DialogField (DesktopIntegrationsUi.kt:261)");
         }

         Modifier var161 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         var161 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var161,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         $this$dp$iv = 11;
         $i$f$getDp = 0;
         var161 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var161,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), enabled ? 0.08F : 0.04F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var105 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var161, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.ui.Alignment.Vertical var111 = Alignment.Companion.getCenterVertically();
         Composer var112 = $composer;
         short var113 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var112, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var111, var112, 14 & var113 >> 3 | 112 & var113 >> 3);
         Modifier modifier$iv$iv = var105;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var112;
         int $changed$iv$iv = 112 & var113 << 3;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var113 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DialogField_vdpxvcM_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Row-DesktopIntegrationsUiKt$DialogField$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 839357129, "C271@11451L846:DesktopIntegrationsUi.kt#crriy5");
         Modifier modifier$iv = RowScope.weight$default($this$DialogField_vdpxvcM_u24lambda_u241, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var63/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$DialogField_vdpxvcM_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
         int var67/* $VF was: $i$a$-Box-DesktopIntegrationsUiKt$DialogField$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1852251847, "C280@11849L10,284@12205L14,275@11643L644:DesktopIntegrationsUi.kt#crriy5");
         if (value.length() == 0) {
            $composerxx.startReplaceGroup(-1852235170);
            ComposerKt.sourceInformation($composerxx, "273@11569L10,273@11529L87");
            TextStyle var68 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge();
            long var69 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               placeholder,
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
               0,
               false,
               0,
               0,
               null,
               var68,
               $composerxx,
               384 | 14 & $dirty >> 6,
               0,
               131066
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1852137675);
            $composerxx.endReplaceGroup();
         }

         TextStyle var155 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge(),
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
            0L,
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
            16777214,
            null
         );
         SolidColor var71 = new SolidColor(DesktopAccentKt.getDesktopAccent(), null);
         VisualTransformation $this$dp$ivx = isPassword ? new PasswordVisualTransformation('\u0000', 1, null) : VisualTransformation.Companion.getNone();
         KeyboardOptions $i$f$getDpx = new KeyboardOptions(0, null, 0, imeAction, null, null, null, 119, null);
         ComposerKt.sourceInformationMarkerStart($composerxx, 1741387355, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer $this$cache$iv = $composerxx;
         boolean invalid$iv = ($dirty & 29360128) == 8388608;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var78/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var164;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var164 = it$iv;
         } else {
            int var79/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DialogField$2$1$1 */ = 0;
            Object value$iv = DesktopIntegrationsUiKt::DialogField_vdpxvcM$lambda$1$0$0$0;
            $this$cache$iv.updateRememberedValue(value$iv);
            var164 = value$iv;
         }

         Function1 var81 = (Function1)var164;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Object var92 = null;
         byte var93 = 62;
         Object var94 = null;
         Object var95 = null;
         Object var96 = null;
         Object var97 = null;
         Object var98 = null;
         Function1 var99 = var81;
         KeyboardActions var82 = new KeyboardActions(
            var99, (Function1)var98, (Function1)var97, (Function1)var96, (Function1)var95, (Function1)var94, var93, (DefaultConstructorMarker)var92
         );
         Modifier var160 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         BasicTextFieldKt.BasicTextField(
            value,
            onValueChange,
            var160,
            enabled,
            false,
            var155,
            $i$f$getDpx,
            var82,
            true,
            0,
            0,
            $this$dp$ivx,
            null,
            null,
            var71,
            null,
            $composerxx,
            100663296 | 14 & $dirty | 112 & $dirty | 7168 & $dirty >> 3,
            0,
            46608
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         if (value.length() > 0 && enabled) {
            $composerx.startReplaceGroup(840212418);
            ComposerKt.sourceInformation($composerx, "290@12425L21,289@12355L309");
            Modifier var165 = Modifier.Companion;
            int $this$dp$ivxx = 26;
            int $i$f$getDpxx = 0;
            var165 = ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var165, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
               RoundedCornerShapeKt.getCircleShape()
            );
            boolean var169 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 1828221320, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
            Composer var127 = $composerx;
            propagateMinConstraints$iv = ($dirty & 112) == 32;
            int $i$f$cachex = 0;
            $changed$ivx = (int)var127.rememberedValue();
            $i$f$Box = 0;
            Object var10005;
            if (!propagateMinConstraints$iv && $changed$ivx != Composer.Companion.getEmpty()) {
               var10005 = $changed$ivx;
            } else {
               Object var83 = null;
               Object var84 = null;
               Object var85 = null;
               boolean var86 = false;
               Modifier var87 = var165;
               int var131/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DialogField$2$2 */ = 0;
               Function0 var88 = DesktopIntegrationsUiKt::DialogField_vdpxvcM$lambda$1$1$0;
               var165 = var87;
               var169 = var86;
               var10002 = var85;
               var10003 = var84;
               var10004 = var83;
               Object value$iv = var88;
               var127.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var118 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            modifier$iv = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var165, var169, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var118, 15, null
            );
            contentAlignment$iv = Alignment.Companion.getCenter();
            $composer$ivx = $composerx;
            byte var123 = 48;
            $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            propagateMinConstraints$iv = false;
            measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            modifier$iv$ivx = modifier$iv;
            measurePolicy$iv$ivx = measurePolicy$ivx;
            $composer$iv$ivx = $composer$ivx;
            $changed$iv$ivx = 112 & var123 << 3;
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
            var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivxx = $composer$iv$iv$ivx;
            var63/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedxx = 6 | 112 & var123 >> 6;
            $composerxx = $composer$ivxx;
            $this$DialogField_vdpxvcM_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
            var67/* $VF was: $i$a$-Box-DesktopIntegrationsUiKt$DialogField$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1019393660, "C293@12533L117:DesktopIntegrationsUi.kt#crriy5");
            ImageVector var156 = BitChordIcons.INSTANCE.getClose();
            String var89 = DesktopStrings.INSTANCE.get("clear", "Clear");
            long var90 = DesktopAppKt.getDesktopSecondary();
            var165 = Modifier.Companion;
            int $this$dp$ivxxx = 16;
            int $i$f$getDpxxx = 0;
            Modifier var159 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var165, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var156, var89, var159, var90, $composerxx, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(840532431);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var112);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var168 = $composer.endRestartGroup();
      if (var168 != null) {
         var168.updateScope(DesktopIntegrationsUiKt::DialogField_vdpxvcM$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -1698762622, startOffset = 12704, endOffset = 13655)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogActions(
      String confirm, boolean confirmEnabled, boolean busy, Function0<Unit> onConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-1698762622);
      ComposerKt.sourceInformation(
         $composer, "C(DialogActions)N(confirm,confirmEnabled,busy,onConfirm,onDismiss)308@12912L17,307@12854L799:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(confirm) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(confirmEnabled) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(busy) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onConfirm) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1698762622, $dirty, -1, "com.music.bitchord.desktop.DialogActions (DesktopIntegrationsUi.kt:306)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var10001 = DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var46 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var48 = Arrangement.INSTANCE.getEnd();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var48, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DialogActions_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-DesktopIntegrationsUiKt$DialogActions$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 2132371749, "C320@13339L139,323@13545L102,323@13487L160:DesktopIntegrationsUi.kt#crriy5");
         if (busy) {
            $composerx.startReplaceGroup(2132371531);
            ComposerKt.sourceInformation($composerx, "313@13095L184,318@13292L28");
            long var36 = DesktopAccentKt.getDesktopAccent();
            int $this$dp$ivx = 2;
            int $i$f$getDpx = 0;
            float var40 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            var10000 = Modifier.Companion;
            $i$f$getDpx = 16;
            int $i$f$getDpxx = 0;
            var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx));
            $i$f$getDpx = 0;
            $i$f$getDpxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
                  var10000, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx), 0.0F, 11, null
               ),
               var36,
               var40,
               0L,
               0,
               0.0F,
               $composerx,
               390,
               56
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 12;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(2132610820);
            $composerx.endReplaceGroup();
         }

         ButtonKt.TextButton(
            onDismiss,
            null,
            !busy,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopIntegrationsUiKt.INSTANCE.getLambda$_252371775$desktopApp/* $VF was: getLambda$-252371775$desktopApp */(),
            $composerx,
            805306368 | 14 & $dirty >> 12,
            506
         );
         ButtonKt.TextButton(
            onConfirm,
            null,
            confirmEnabled,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(-1414920726, true, DesktopIntegrationsUiKt::DialogActions$lambda$0$0, $composerx, 54),
            $composerx,
            805306368 | 14 & $dirty >> 9 | 896 & $dirty << 3,
            506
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

      ScopeUpdateScope var55 = $composer.endRestartGroup();
      if (var55 != null) {
         var55.updateScope(DesktopIntegrationsUiKt::DialogActions$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1049576211, startOffset = 13891, endOffset = 15518)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopDiscordTokenDialog(@NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(1049576211);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopDiscordTokenDialog)N(onDismiss)339@13963L31,340@14012L42,341@14071L34,342@14122L24,343@14163L29,344@14218L40,344@14197L61,358@14660L856,358@14602L914:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1049576211, $dirty, -1, "com.music.bitchord.desktop.DesktopDiscordTokenDialog (DesktopIntegrationsUi.kt:338)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -674573454, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer busy$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = busy$delegate.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var11/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$token$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            busy$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState error$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState token$delegate = error$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -674571875, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var27 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var27.rememberedValue();
         int var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var12/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$error$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var27.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var25 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         error$delegate = var25;
         ComposerKt.sourceInformationMarkerStart($composer, -674569995, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var31 = $composer;
         it$iv = false;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var31.rememberedValue();
         int var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$busy$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var31.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var28 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState busy$delegatex = var28;
         it$iv = $composer;
         boolean var40 = false;
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart((Composer)it$iv, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
         Composer composer$iv = (Composer)it$iv;
         ComposerKt.sourceInformationMarkerStart((Composer)it$iv, 683736516, "CC(remember):Effects.kt#9igjgp");
         Composer var55 = (Composer)it$iv;
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cachex = 0;
         Object it$iv$iv = var55.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-EffectsKt$rememberCoroutineScope$2$iv */ = 0;
            int var19/* $VF was: $i$a$-rememberCoroutineScope-EffectsKt$rememberCoroutineScope$1 */ = 0;
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer$iv);
            var55.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CoroutineScope var20 = (CoroutineScope)var10000;
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         CoroutineScope var21 = var20;
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         CoroutineScope scope = var21;
         ComposerKt.sourceInformationMarkerStart($composer, -674567056, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var41 = $composer;
         boolean invalid$ivxx = false;
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object it$ivx = var41.rememberedValue();
         invalid$iv$iv = (boolean)0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            $i$f$cachex = 0;
            Object value$iv = new FocusRequester();
            var41.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         FocusRequester var36 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focus = var36;
         Unit var69 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -674565285, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var42 = $composer;
         invalid$ivxx = false;
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         it$ivx = var42.rememberedValue();
         invalid$iv$iv = (boolean)0;
         Object var71;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Unit var22 = var69;
            $i$f$cachex = 0;
            var71 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           FocusRequester var4 = focus;

                           try {
                              int var6/* $VF was: $i$a$-runCatching-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$1$1$1 */ = 0;
                              Object var8 = Result.constructor_impl/* $VF was: constructor-impl */(
                                 Boxing.boxBoolean(FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(var4, 0, 1, null))
                              );
                           } catch (Throwable var7) {
                              Object $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     Function2 var3 = new <anonymous constructor>($completion);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var69 = var22;
            it$iv$iv = var71;
            var42.updateRememberedValue(it$iv$iv);
            var71 = (Function2)it$iv$iv;
         } else {
            var71 = (Function2)it$ivx;
         }

         Function2 var37 = var71;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var69, var37, $composer, 6);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            400,
            false,
            false,
            ComposableLambdaKt.rememberComposableLambda(-1475080748, true, DesktopIntegrationsUiKt::DesktopDiscordTokenDialog$lambda$11, $composer, 54),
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

      ScopeUpdateScope var70 = $composer.endRestartGroup();
      if (var70 != null) {
         var70.updateScope(DesktopIntegrationsUiKt::DesktopDiscordTokenDialog$lambda$12);
      }
   }

   @FunctionKeyMeta(key = -1407219237, startOffset = 15766, endOffset = 16727)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopTextValueDialog(
      @NotNull String title,
      @NotNull String message,
      @NotNull String initial,
      @NotNull String placeholder,
      @NotNull Function1<? super String, Unit> onSave,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(initial, "initial");
      Intrinsics.checkNotNullParameter(placeholder, "placeholder");
      Intrinsics.checkNotNullParameter(onSave, "onSave");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-1407219237);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopTextValueDialog)N(title,message,initial,placeholder,onSave,onDismiss)401@15958L36,402@16011L29,403@16066L40,403@16045L61,405@16184L541,405@16112L613:DesktopIntegrationsUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(message) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(initial) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(placeholder) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onSave) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1407219237, $dirty, -1, "com.music.bitchord.desktop.DesktopTextValueDialog (DesktopIntegrationsUi.kt:400)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 577017663, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopTextValueDialog$value$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(initial, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState focus = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState value$delegate = focus;
         ComposerKt.sourceInformationMarkerStart($composer, 577019352, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var24 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var24.rememberedValue();
         int var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var34/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopTextValueDialog$focus$1 */ = 0;
            Object value$iv = new FocusRequester();
            var24.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         FocusRequester var22 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focusx = var22;
         Unit var38 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 577021123, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var25 = $composer;
         invalid$ivx = false;
         it$iv = 0;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var25.rememberedValue();
         var32/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var40;
         if (var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            Unit var19 = var38;
            int var36/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopTextValueDialog$1 */ = 0;
            var40 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           FocusRequester var4 = focus;

                           try {
                              int var6/* $VF was: $i$a$-runCatching-DesktopIntegrationsUiKt$DesktopTextValueDialog$1$1$1 */ = 0;
                              Object var8 = Result.constructor_impl/* $VF was: constructor-impl */(
                                 Boxing.boxBoolean(FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(var4, 0, 1, null))
                              );
                           } catch (Throwable var7) {
                              Object $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     Function2 var3 = new <anonymous constructor>($completion);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var38 = var19;
            Object value$iv = var40;
            var25.updateRememberedValue(value$iv);
            var40 = (Function2)value$iv;
         } else {
            var40 = var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         Function2 var23 = var40;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var38, var23, $composer, 6);
         DesktopSurfacesKt.DesktopDialogPanel(
            onDismiss,
            400,
            true,
            false,
            ComposableLambdaKt.rememberComposableLambda(977272698, true, DesktopIntegrationsUiKt::DesktopTextValueDialog$lambda$5, $composer, 54),
            $composer,
            25008 | 14 & $dirty >> 15,
            8
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var39 = $composer.endRestartGroup();
      if (var39 != null) {
         var39.updateScope(DesktopIntegrationsUiKt::DesktopTextValueDialog$lambda$6);
      }
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$0$0(MutableState $username$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLastfmLoginDialog$lambda$11($username$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$1$0(MutableState $password$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLastfmLoginDialog$lambda$14($password$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$3$0$0(MutableState $showAppKey$delegate) {
      DesktopLastfmLoginDialog$lambda$2($showAppKey$delegate, !DesktopLastfmLoginDialog$lambda$1($showAppKey$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$3$2$0() {
      DesktopExternalLinks.INSTANCE.open_IoAF18A/* $VF was: open-IoAF18A */("https://www.last.fm/api/account/create");
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -457472007, startOffset = 6090, endOffset = 6575)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLastfmLoginDialog$lambda$23$3$1(
      MutableState $showAppKey$delegate, RowScope $this$TextButton, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
      ComposerKt.sourceInformation($composer, "C139@6514L10,132@6112L445:DesktopIntegrationsUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -457472007,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopLastfmLoginDialog.<anonymous>.<anonymous>.<anonymous> (DesktopIntegrationsUi.kt:132)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopLastfmLoginDialog$lambda$1($showAppKey$delegate)
               ? DesktopStrings.INSTANCE.get("d_hide_app_credentials", "Hide app credentials")
               : DesktopStrings.INSTANCE.get("d_add_app_credentials", "This build has no app credentials"),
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
            MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(),
            $composer,
            384,
            0,
            131066
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$4$0(MutableState $apiKey$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLastfmLoginDialog$lambda$5($apiKey$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$23$5$0(MutableState $apiSecret$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLastfmLoginDialog$lambda$8($apiSecret$delegate, it);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopLastfmLoginDialog$lambda$1(MutableState<Boolean> $showAppKey$delegate) {
      State $this$getValue$iv = $showAppKey$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$2(MutableState<Boolean> $showAppKey$delegate, boolean var1) {
      MutableState $this$setValue$iv = $showAppKey$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLastfmLoginDialog$lambda$4(MutableState<String> $apiKey$delegate) {
      State $this$getValue$iv = $apiKey$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$5(MutableState<String> $apiKey$delegate, String var1) {
      MutableState $this$setValue$iv = $apiKey$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLastfmLoginDialog$lambda$7(MutableState<String> $apiSecret$delegate) {
      State $this$getValue$iv = $apiSecret$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$8(MutableState<String> $apiSecret$delegate, String var1) {
      MutableState $this$setValue$iv = $apiSecret$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLastfmLoginDialog$lambda$10(MutableState<String> $username$delegate) {
      State $this$getValue$iv = $username$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$11(MutableState<String> $username$delegate, String var1) {
      MutableState $this$setValue$iv = $username$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLastfmLoginDialog$lambda$13(MutableState<String> $password$delegate) {
      State $this$getValue$iv = $password$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$14(MutableState<String> $password$delegate, String var1) {
      MutableState $this$setValue$iv = $password$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLastfmLoginDialog$lambda$16(MutableState<String> $error$delegate) {
      State $this$getValue$iv = $error$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$17(MutableState<String> $error$delegate, String var1) {
      MutableState $this$setValue$iv = $error$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopLastfmLoginDialog$lambda$19(MutableState<Boolean> $busy$delegate) {
      State $this$getValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopLastfmLoginDialog$lambda$20(MutableState<Boolean> $busy$delegate, boolean var1) {
      MutableState $this$setValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final void DesktopLastfmLoginDialog$submit(
      boolean ready,
      boolean hasAppKey,
      CoroutineScope scope,
      final MutableState<Boolean> busy$delegate,
      final MutableState<String> error$delegate,
      MutableState<String> apiKey$delegate,
      MutableState<String> apiSecret$delegate,
      final MutableState<String> username$delegate,
      final MutableState<String> password$delegate,
      final Function0<Unit> $onDismiss
   ) {
      if (!DesktopLastfmLoginDialog$lambda$19(busy$delegate) && ready) {
         DesktopLastfmLoginDialog$lambda$20(busy$delegate, true);
         DesktopLastfmLoginDialog$lambda$17(error$delegate, null);
         if (!hasAppKey) {
            DesktopScrobbleSettings.INSTANCE.setLastfmApiKey(StringsKt.trim(DesktopLastfmLoginDialog$lambda$4(apiKey$delegate)).toString());
            DesktopScrobbleSettings.INSTANCE.setLastfmApiSecret(StringsKt.trim(DesktopLastfmLoginDialog$lambda$7(apiSecret$delegate)).toString());
         }

         BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     var10000 = DesktopScrobbling.INSTANCE;
                     String var10001 = StringsKt.trim(DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$lambda$10(username$delegate)).toString();
                     String var10002 = DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$lambda$13(password$delegate);
                     Continuation var10003 = this;
                     this.label = 1;
                     var10000 = (DesktopScrobbling)var10000.signInToLastFm_0E7RQCE/* $VF was: signInToLastFm-0E7RQCE */(var10001, var10002, var10003);
                     if (var10000 == var7) {
                        return var7;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = (DesktopScrobbling)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Object var2 = var10000;
               Function0 var3 = $onDismiss;
               if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var2)) {
                  String it = (String)var2;
                  int var5/* $VF was: $i$a$-onSuccess-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$submit$1$1 */ = 0;
                  var3.invoke();
               }

               var2 = var2;
               MutableState var9 = error$delegate;
               Throwable var13 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2);
               if (var13 != null) {
                  Throwable var10 = var13;
                  Throwable it = var10;
                  int var6/* $VF was: $i$a$-onFailure-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$submit$1$2 */ = 0;
                  String var14 = it.getMessage();
                  if (var14 == null) {
                     var14 = "Last.fm would not sign you in";
                  }

                  DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$lambda$17(var9, var14);
               }

               DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$lambda$20(busy$delegate, false);
               return Unit.INSTANCE;
            }

            @Override
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return new <anonymous constructor>($completion);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }), 3, null);
      }
   }

   @FunctionKeyMeta(key = 2106813813, startOffset = 4491, endOffset = 7953)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopLastfmLoginDialog$lambda$23(
      FocusRequester $focus,
      boolean $hasAppKey,
      boolean $ready,
      CoroutineScope $scope,
      Function0 $onDismiss,
      MutableState $error$delegate,
      MutableState $username$delegate,
      MutableState $busy$delegate,
      MutableState $password$delegate,
      MutableState $apiKey$delegate,
      MutableState $apiSecret$delegate,
      MutableState $showAppKey$delegate,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer,
         "C95@4501L350,106@4931L17,104@4860L289,112@5158L29,115@5267L17,120@5510L8,113@5196L333,173@7893L8,169@7722L225:DesktopIntegrationsUi.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               2106813813, $changed, -1, "com.music.bitchord.desktop.DesktopLastfmLoginDialog.<anonymous> (DesktopIntegrationsUi.kt:95)"
            );
         }

         String var10000 = DesktopStrings.INSTANCE.get("d_sign_in_to_last_fm", "Sign in to Last.fm");
         String var10001 = DesktopLastfmLoginDialog$lambda$16($error$delegate);
         if (var10001 == null) {
            var10001 = DesktopStrings.INSTANCE.get("d_lastfm_password_once", "Your password is sent to Last.fm once and never stored.");
         }

         DialogHeading(var10000, var10001, DesktopLastfmLoginDialog$lambda$16($error$delegate) != null, $composer, 0, 0);
         String $this$dp$iv = DesktopLastfmLoginDialog$lambda$10($username$delegate);
         String $this$cache$iv = DesktopStrings.INSTANCE.get("username", "Username");
         boolean invalid$iv = !DesktopLastfmLoginDialog$lambda$19($busy$delegate);
         int $i$f$cache = ImeAction.Companion.getNext_eUduSuo/* $VF was: getNext-eUduSuo */();
         Modifier it$iv = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $focus);
         var10000 = $this$dp$iv;
         ComposerKt.sourceInformationMarkerStart($composer, 1718491974, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var21 = $composer;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = var21.rememberedValue();
         int var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var163;
         if (it$ivx == Composer.Companion.getEmpty()) {
            String var51 = $this$dp$iv;
            int var26/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$1 */ = 0;
            var163 = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$0$0;
            var10000 = var51;
            Object value$iv = var163;
            var21.updateRememberedValue(value$iv);
            var163 = (Function1)value$iv;
         } else {
            var163 = (Function1)it$ivx;
         }

         Function1 var20 = var163;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
            var10000, var20, $this$cache$iv, it$iv, invalid$iv, false, $i$f$cache, null, $composer, 1572912, 160
         );
         Modifier var153 = Modifier.Companion;
         int $this$dp$ivx = 8;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var153, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composer, 6
         );
         var10000 = DesktopLastfmLoginDialog$lambda$13($password$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1718502726, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var70 = $composer;
         invalid$iv = (boolean)0;
         $i$f$cache = 0;
         Object it$ivxx = var70.rememberedValue();
         int var102/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            String var136 = var10000;
            int var109/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$2 */ = 0;
            var163 = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$1$0;
            var10000 = var136;
            Object value$iv = var163;
            var70.updateRememberedValue(value$iv);
            var163 = (Function1)value$iv;
         } else {
            var163 = (Function1)it$ivxx;
         }

         Function1 var60 = var163;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var163 = var60;
         String var10002 = DesktopStrings.INSTANCE.get("password", "Password");
         Object var10003 = null;
         boolean var10004 = !DesktopLastfmLoginDialog$lambda$19($busy$delegate);
         boolean var10005 = true;
         int var10006 = $hasAppKey
            ? ImeAction.Companion.getDone_eUduSuo/* $VF was: getDone-eUduSuo */()
            : ImeAction.Companion.getNext_eUduSuo/* $VF was: getNext-eUduSuo */();
         ComposerKt.sourceInformationMarkerStart($composer, 1718510493, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var71 = $composer;
         invalid$iv = $composer.changed($ready) | $composer.changed($hasAppKey) | $composer.changedInstance($scope) | $composer.changed($onDismiss);
         $i$f$cache = 0;
         it$ivxx = var71.rememberedValue();
         int var103/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10007;
         if (!invalid$iv && it$ivxx != Composer.Companion.getEmpty()) {
            var10007 = it$ivxx;
         } else {
            int var57 = var10006;
            boolean var56 = true;
            boolean var55 = var10004;
            Object var54 = null;
            String var53 = var10002;
            Function1 var52 = var60;
            String var137 = var10000;
            int var110/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$3 */ = 0;
            KFunction var58 = new Function0<Unit>(
               $ready,
               $hasAppKey,
               $scope,
               $busy$delegate,
               $error$delegate,
               $apiKey$delegate,
               $apiSecret$delegate,
               $username$delegate,
               $password$delegate,
               $onDismiss
            ) {
               {
                  this.$ready = $ready;
                  this.$hasAppKey = $hasAppKeyx;
                  this.$scope = $scopex;
                  this.$busy$delegate = $busy$delegatex;
                  this.$error$delegate = $error$delegatex;
                  this.$apiKey$delegate = $apiKey$delegatex;
                  this.$apiSecret$delegate = $apiSecret$delegatex;
                  this.$username$delegate = $username$delegatex;
                  this.$password$delegate = $password$delegatex;
                  this.$onDismiss = $onDismissx;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$submit(
                     this.$ready,
                     this.$hasAppKey,
                     this.$scope,
                     this.$busy$delegate,
                     this.$error$delegate,
                     this.$apiKey$delegate,
                     this.$apiSecret$delegate,
                     this.$username$delegate,
                     this.$password$delegate,
                     this.$onDismiss
                  );
               }
            };
            var10000 = var137;
            var163 = var52;
            var10002 = var53;
            var10003 = var54;
            var10004 = var55;
            var10005 = var56;
            var10006 = var57;
            Object value$iv = var58;
            var71.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         KFunction var61 = (KFunction)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
            var10000, var163, var10002, (Modifier)var10003, var10004, var10005, var10006, (Function0<Unit>)var61, $composer, 196656, 8
         );
         if ($hasAppKey) {
            $composer.startReplaceGroup(1736402861);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1734328062);
            ComposerKt.sourceInformation($composer, "127@5855L17,126@5789L1174");
            Modifier var155 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxx = 22;
            int $i$f$getDpx = 0;
            Modifier var63 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var155,
               DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), $composer, 6
               ),
               0.0F,
               2,
               null
            );
            int $this$dp$ivxxx = 4;
            invalid$iv = (boolean)0;
            androidx.compose.foundation.layout.Arrangement.Horizontal var74 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            androidx.compose.ui.Alignment.Vertical var83 = Alignment.Companion.getCenterVertically();
            Composer var90 = $composer;
            it$ivxx = 432;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var90, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var74, var83, var90, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
            Modifier var118 = var63;
            MeasurePolicy var123 = measurePolicy$iv;
            it$ivx = var90;
            var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 112 & it$ivxx << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(
               (Composer)it$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)it$ivx, 0));
            CompositionLocalMap localMap$iv$iv = it$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)it$ivx, var118);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = (Composer)it$ivx;
            int $changed$iv$iv$iv = 6 | 896 & var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 6;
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
            int var35/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var123, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$iv = $composer$iv$iv$iv;
            int var38/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedx = 6 | 112 & it$ivxx >> 6;
            Composer $composerx = $composer$iv;
            RowScope $this$DesktopLastfmLoginDialog_u24lambda_u2423_u243 = RowScopeInstance.INSTANCE;
            int var42/* $VF was: $i$a$-Row-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerx, 1773956831, "C131@6060L28,131@6090L485,131@6039L536,142@6613L71,142@6592L357:DesktopIntegrationsUi.kt#crriy5"
            );
            ComposerKt.sourceInformationMarkerStart($composerx, -1882438446, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
            Composer $this$cache$ivx = $composerx;
            boolean invalid$ivxx = false;
            int $i$f$cachexx = 0;
            Object it$ivxxx = $this$cache$ivx.rememberedValue();
            int var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            Object var156;
            if (it$ivxxx == Composer.Companion.getEmpty()) {
               int var48/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$4$1 */ = 0;
               Object value$iv = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$3$0$0;
               $this$cache$ivx.updateRememberedValue(value$iv);
               var156 = value$iv;
            } else {
               var156 = it$ivxxx;
            }

            Function0 var50 = (Function0)var156;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ButtonKt.TextButton(
               var50,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableLambdaKt.rememberComposableLambda(-457472007, true, DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$3$1, $composerx, 54),
               $composerx,
               805306374,
               510
            );
            ComposerKt.sourceInformationMarkerStart($composerx, -1882420707, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
            $this$cache$ivx = $composerx;
            invalid$ivxx = false;
            $i$f$cachexx = 0;
            it$ivxxx = $this$cache$ivx.rememberedValue();
            var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            if (it$ivxxx == Composer.Companion.getEmpty()) {
               int var133/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$4$3 */ = 0;
               Object value$iv = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$3$2$0;
               $this$cache$ivx.updateRememberedValue(value$iv);
               var156 = value$iv;
            } else {
               var156 = it$ivxxx;
            }

            var50 = (Function0)var156;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ButtonKt.TextButton(
               var50,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopIntegrationsUiKt.INSTANCE.getLambda$2003066530$desktopApp(),
               $composerx,
               805306374,
               510
            );
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
            ComposerKt.sourceInformationMarkerEnd(var90);
            if (DesktopLastfmLoginDialog$lambda$1($showAppKey$delegate)) {
               $composer.startReplaceGroup(1735709670);
               ComposerKt.sourceInformation($composer, "153@7095L15,151@7010L283,158@7310L29,161@7444L18,165@7662L8,159@7356L333");
               String var158 = DesktopLastfmLoginDialog$lambda$4($apiKey$delegate);
               ComposerKt.sourceInformationMarkerStart($composer, 1718561220, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
               Composer var75 = $composer;
               boolean invalid$ivxxx = false;
               $i$f$cache = 0;
               it$ivxx = var75.rememberedValue();
               int var105/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
               if (it$ivxx == Composer.Companion.getEmpty()) {
                  String var138 = var158;
                  int var112/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$5 */ = 0;
                  var163 = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$4$0;
                  var158 = var138;
                  Object value$iv = var163;
                  var75.updateRememberedValue(value$iv);
                  var163 = (Function1)value$iv;
               } else {
                  var163 = (Function1)it$ivxx;
               }

               Function1 var64 = var163;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
                  var158,
                  var64,
                  DesktopStrings.INSTANCE.get("lastfm_api_key", "API key"),
                  null,
                  !DesktopLastfmLoginDialog$lambda$19($busy$delegate),
                  false,
                  ImeAction.Companion.getNext_eUduSuo/* $VF was: getNext-eUduSuo */(),
                  null,
                  $composer,
                  1572912,
                  168
               );
               Modifier var159 = Modifier.Companion;
               int $this$dp$ivxxxx = 8;
               int $i$f$getDpxx = 0;
               SpacerKt.Spacer(
                  SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var159, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composer, 6
               );
               var158 = DesktopLastfmLoginDialog$lambda$7($apiSecret$delegate);
               ComposerKt.sourceInformationMarkerStart($composer, 1718572391, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
               Composer var77 = $composer;
               invalid$ivxxx = false;
               $i$f$cache = 0;
               it$ivxx = var77.rememberedValue();
               int var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
               if (it$ivxx == Composer.Companion.getEmpty()) {
                  String var139 = var158;
                  int var113/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$6 */ = 0;
                  var163 = DesktopIntegrationsUiKt::DesktopLastfmLoginDialog$lambda$23$5$0;
                  var158 = var139;
                  Object value$iv = var163;
                  var77.updateRememberedValue(value$iv);
                  var163 = (Function1)value$iv;
               } else {
                  var163 = (Function1)it$ivxx;
               }

               Function1 var66 = var163;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var163 = var66;
               var10002 = DesktopStrings.INSTANCE.get("lastfm_shared_secret", "Shared secret");
               var10003 = null;
               var10004 = !DesktopLastfmLoginDialog$lambda$19($busy$delegate);
               var10005 = true;
               byte var179 = 0;
               ComposerKt.sourceInformationMarkerStart($composer, 1718579357, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
               Composer var78 = $composer;
               invalid$ivxxx = $composer.changed($ready) | $composer.changed($hasAppKey) | $composer.changedInstance($scope) | $composer.changed($onDismiss);
               $i$f$cache = 0;
               it$ivxx = var78.rememberedValue();
               int var107/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
               if (!invalid$ivxxx && it$ivxx != Composer.Companion.getEmpty()) {
                  var10007 = it$ivxx;
               } else {
                  byte var150 = 0;
                  boolean var149 = true;
                  boolean var148 = var10004;
                  Object var146 = null;
                  String var144 = var10002;
                  Function1 var142 = var66;
                  String var140 = var158;
                  int var114/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$7 */ = 0;
                  KFunction var151 = new Function0<Unit>(
                     $ready,
                     $hasAppKey,
                     $scope,
                     $busy$delegate,
                     $error$delegate,
                     $apiKey$delegate,
                     $apiSecret$delegate,
                     $username$delegate,
                     $password$delegate,
                     $onDismiss
                  ) {
                     {
                        this.$ready = $ready;
                        this.$hasAppKey = $hasAppKey;
                        this.$scope = $scope;
                        this.$busy$delegate = $busy$delegate;
                        this.$error$delegate = $error$delegate;
                        this.$apiKey$delegate = $apiKey$delegate;
                        this.$apiSecret$delegate = $apiSecret$delegate;
                        this.$username$delegate = $username$delegate;
                        this.$password$delegate = $password$delegate;
                        this.$onDismiss = $onDismiss;
                     }

                     public final void invoke() {
                        DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$submit(
                           this.$ready,
                           this.$hasAppKey,
                           this.$scope,
                           this.$busy$delegate,
                           this.$error$delegate,
                           this.$apiKey$delegate,
                           this.$apiSecret$delegate,
                           this.$username$delegate,
                           this.$password$delegate,
                           this.$onDismiss
                        );
                     }
                  };
                  var158 = var140;
                  var163 = var142;
                  var10002 = var144;
                  var10003 = var146;
                  var10004 = var148;
                  var10005 = var149;
                  var179 = var150;
                  Object value$iv = var151;
                  var78.updateRememberedValue(value$iv);
                  var10007 = value$iv;
               }

               KFunction var67 = (KFunction)var10007;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
                  var158, var163, var10002, (Modifier)var10003, var10004, var10005, var179, (Function0<Unit>)var67, $composer, 196656, 72
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(1736392941);
               $composer.endReplaceGroup();
            }

            $composer.endReplaceGroup();
         }

         var10000 = DesktopLastfmLoginDialog$lambda$19($busy$delegate) ? "Signing in…" : "Sign in";
         boolean var172 = !DesktopLastfmLoginDialog$lambda$19($busy$delegate) && $ready;
         boolean var174 = DesktopLastfmLoginDialog$lambda$19($busy$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 1718586749, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var79 = $composer;
         boolean invalid$ivxx = $composer.changed($ready) | $composer.changed($hasAppKey) | $composer.changedInstance($scope) | $composer.changed($onDismiss);
         $i$f$cache = 0;
         it$ivxx = var79.rememberedValue();
         int var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10003 = it$ivxx;
         } else {
            boolean var145 = var174;
            boolean var143 = var172;
            String var141 = var10000;
            int var115/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopLastfmLoginDialog$2$8 */ = 0;
            KFunction var147 = new Function0<Unit>(
               $ready,
               $hasAppKey,
               $scope,
               $busy$delegate,
               $error$delegate,
               $apiKey$delegate,
               $apiSecret$delegate,
               $username$delegate,
               $password$delegate,
               $onDismiss
            ) {
               {
                  this.$ready = $ready;
                  this.$hasAppKey = $hasAppKey;
                  this.$scope = $scope;
                  this.$busy$delegate = $busy$delegate;
                  this.$error$delegate = $error$delegate;
                  this.$apiKey$delegate = $apiKey$delegate;
                  this.$apiSecret$delegate = $apiSecret$delegate;
                  this.$username$delegate = $username$delegate;
                  this.$password$delegate = $password$delegate;
                  this.$onDismiss = $onDismiss;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopLastfmLoginDialog$submit(
                     this.$ready,
                     this.$hasAppKey,
                     this.$scope,
                     this.$busy$delegate,
                     this.$error$delegate,
                     this.$apiKey$delegate,
                     this.$apiSecret$delegate,
                     this.$username$delegate,
                     this.$password$delegate,
                     this.$onDismiss
                  );
               }
            };
            var10000 = var141;
            var172 = var143;
            var174 = var145;
            Object value$iv = var147;
            var79.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         KFunction var68 = (KFunction)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogActions(var10000, var172, var174, (Function0<Unit>)var68, $onDismiss, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopLastfmLoginDialog$lambda$24(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopLastfmLoginDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenBrainzTokenDialog$lambda$5$0$0(MutableState $token$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopListenBrainzTokenDialog$lambda$2($token$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenBrainzTokenDialog$lambda$5$2$0$0() {
      DesktopExternalLinks.INSTANCE.open_IoAF18A/* $VF was: open-IoAF18A */("https://listenbrainz.org/settings/");
      return Unit.INSTANCE;
   }

   private static final String DesktopListenBrainzTokenDialog$lambda$1(MutableState<String> $token$delegate) {
      State $this$getValue$iv = $token$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopListenBrainzTokenDialog$lambda$2(MutableState<String> $token$delegate, String var1) {
      MutableState $this$setValue$iv = $token$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final void DesktopListenBrainzTokenDialog$save(Function0<Unit> $onDismiss, MutableState<String> token$delegate) {
      DesktopScrobbleSettings.INSTANCE.setListenBrainzToken(StringsKt.trim(DesktopListenBrainzTokenDialog$lambda$1(token$delegate)).toString());
      DesktopScrobbleSettings.INSTANCE.setListenBrainzEnabled(!StringsKt.isBlank(DesktopListenBrainzTokenDialog$lambda$1(token$delegate)));
      $onDismiss.invoke();
   }

   @FunctionKeyMeta(key = 1609136247, startOffset = 8683, endOffset = 9889)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopListenBrainzTokenDialog$lambda$5(
      FocusRequester $focus, Function0 $onDismiss, MutableState $token$delegate, ColumnScope $this$DesktopDialogPanel, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer, "C198@8693L252,204@9022L14,207@9160L6,202@8954L278,211@9303L17,210@9241L427,222@9831L6,218@9677L206:DesktopIntegrationsUi.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1609136247, $changed, -1, "com.music.bitchord.desktop.DesktopListenBrainzTokenDialog.<anonymous> (DesktopIntegrationsUi.kt:198)"
            );
         }

         DialogHeading(
            DesktopStrings.INSTANCE.get("listenbrainz_token", "ListenBrainz token"),
            DesktopStrings.INSTANCE.get("d_found_on_your_listenbrainz_profile_under_settings", "Found on your ListenBrainz profile, under Settings."),
            false,
            $composer,
            0,
            4
         );
         String modifier$iv = DesktopListenBrainzTokenDialog$lambda$1($token$delegate);
         String $this$cache$iv = DesktopStrings.INSTANCE.get("api_token", "API token");
         Modifier invalid$iv = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $focus);
         String var10000 = modifier$iv;
         ComposerKt.sourceInformationMarkerStart($composer, 191717669, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer it$iv = $composer;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cache = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var87;
         if (it$ivx == Composer.Companion.getEmpty()) {
            String var41 = modifier$iv;
            int var15/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$2$1 */ = 0;
            var87 = DesktopIntegrationsUiKt::DesktopListenBrainzTokenDialog$lambda$5$0$0;
            var10000 = var41;
            Object value$iv = var87;
            it$iv.updateRememberedValue(value$iv);
            var87 = (Function1)value$iv;
         } else {
            var87 = (Function1)it$ivx;
         }

         Function1 $i$f$cachex = var87;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var87 = $i$f$cachex;
         String var10002 = $this$cache$iv;
         Modifier var10003 = invalid$iv;
         boolean var10004 = false;
         boolean var10005 = true;
         byte var10006 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 191722077, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = $composer.changed($onDismiss);
         $i$f$cache = 0;
         it$ivx = it$iv.rememberedValue();
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10007;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10007 = it$ivx;
         } else {
            byte var47 = 0;
            boolean var46 = true;
            boolean var45 = false;
            Modifier var44 = invalid$iv;
            String var43 = $this$cache$iv;
            Function1 var42 = $i$f$cachex;
            String var79 = var10000;
            int var74/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$2$2 */ = 0;
            KFunction var48 = new Function0<Unit>($onDismiss, $token$delegate) {
               {
                  this.$onDismiss = $onDismiss;
                  this.$token$delegate = $token$delegatex;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopListenBrainzTokenDialog$save(this.$onDismiss, this.$token$delegate);
               }
            };
            var10000 = var79;
            var87 = var42;
            var10002 = var43;
            var10003 = var44;
            var10004 = var45;
            var10005 = var46;
            var10006 = var47;
            Object value$iv = var48;
            it$iv.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         KFunction var57 = (KFunction)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
            var10000, var87, var10002, var10003, var10004, var10005, var10006, (Function0<Unit>)var57, $composer, 196656, 80
         );
         Modifier var84 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         Modifier var50 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var84,
            DesktopSurfacesKt.panelInset_8Feqmps/* $VF was: panelInset-8Feqmps */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), $composer, 6),
            0.0F,
            2,
            null
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var53 = Arrangement.INSTANCE.getStart();
         Composer var58 = $composer;
         byte var61 = 48;
         invalid$ivx = (boolean)0;
         ComposerKt.sourceInformationMarkerStart(
            var58, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var53, verticalAlignment$iv, var58, 14 & var61 >> 3 | 112 & var61 >> 3);
         it$ivx = var50;
         MeasurePolicy var73 = measurePolicy$iv;
         Composer var75 = var58;
         int var77 = 112 & var61 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var75, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var75, 0));
         CompositionLocalMap localMap$iv$iv = var75.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var75, (Modifier)it$ivx);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var75;
         int $changed$iv$iv$iv = 6 | 896 & var77 << 6;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var73, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var29/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var61 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopListenBrainzTokenDialog_u24lambda_u245_u242 = RowScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Row-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$2$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1757737424, "C214@9423L67,214@9402L256:DesktopIntegrationsUi.kt#crriy5");
         ComposerKt.sourceInformationMarkerStart($composerx, -81845642, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer $this$cache$ivx = $composerx;
         boolean invalid$ivxx = false;
         int $i$f$cachexx = 0;
         Object it$ivxx = $this$cache$ivx.rememberedValue();
         int var38/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var85;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            int var39/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopListenBrainzTokenDialog$2$3$1 */ = 0;
            Object value$iv = DesktopIntegrationsUiKt::DesktopListenBrainzTokenDialog$lambda$5$2$0$0;
            $this$cache$ivx.updateRememberedValue(value$iv);
            var85 = value$iv;
         } else {
            var85 = it$ivxx;
         }

         Function0 var40 = (Function0)var85;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ButtonKt.TextButton(
            var40,
            null,
            false,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopIntegrationsUiKt.INSTANCE.getLambda$_1149990218$desktopApp/* $VF was: getLambda$-1149990218$desktopApp */(),
            $composerx,
            805306374,
            510
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var75);
         ComposerKt.sourceInformationMarkerEnd(var58);
         String var86 = DesktopStrings.INSTANCE.get("save", "Save");
         boolean var89 = true;
         boolean var90 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 191743549, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var54 = $composer;
         boolean invalid$ivxxx = $composer.changed($onDismiss);
         int $i$f$cachexxx = 0;
         Object it$ivxxx = var54.rememberedValue();
         invalid$ivx = (boolean)0;
         Object var91;
         if (!invalid$ivxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var91 = it$ivxxx;
         } else {
            boolean var82 = false;
            boolean var81 = true;
            String var80 = var86;
            $i$f$cache = 0;
            KFunction var83 = new Function0<Unit>($onDismiss, $token$delegate) {
               {
                  this.$onDismiss = $onDismiss;
                  this.$token$delegate = $token$delegate;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopListenBrainzTokenDialog$save(this.$onDismiss, this.$token$delegate);
               }
            };
            var86 = var80;
            var89 = var81;
            var90 = var82;
            Object value$iv = var83;
            var54.updateRememberedValue(value$iv);
            var91 = value$iv;
         }

         KFunction var51 = (KFunction)var91;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogActions(var86, var89, var90, (Function0<Unit>)var51, $onDismiss, $composer, 432);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopListenBrainzTokenDialog$lambda$6(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopListenBrainzTokenDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DialogHeading$lambda$1(
      String $title, String $message, boolean $isError, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DialogHeading($title, $message, $isError, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DialogField_vdpxvcM$lambda$0$0() {
      return Unit.INSTANCE;
   }

   private static final Unit DialogField_vdpxvcM$lambda$1$0$0$0(Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
      Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
      $onSubmit.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DialogField_vdpxvcM$lambda$1$1$0(Function1 $onValueChange) {
      $onValueChange.invoke("");
      return Unit.INSTANCE;
   }

   private static final Unit DialogField_vdpxvcM$lambda$2(
      String $value,
      Function1 $onValueChange,
      String $placeholder,
      Modifier $modifier,
      boolean $enabled,
      boolean $isPassword,
      int $imeAction,
      Function0 $onSubmit,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
         $value,
         $onValueChange,
         $placeholder,
         $modifier,
         $enabled,
         $isPassword,
         $imeAction,
         $onSubmit,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1414920726, startOffset = 13545, endOffset = 13647)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DialogActions$lambda$0$0(String $confirm, boolean $confirmEnabled, RowScope $this$TextButton, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
      ComposerKt.sourceInformation($composer, "C324@13559L78:DesktopIntegrationsUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1414920726, $changed, -1, "com.music.bitchord.desktop.DialogActions.<anonymous>.<anonymous> (DesktopIntegrationsUi.kt:324)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $confirm,
            null,
            $confirmEnabled ? DesktopAccentKt.getDesktopAccent() : DesktopAppKt.getDesktopSecondary(),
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
            $composer,
            0,
            0,
            262138
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DialogActions$lambda$1(
      String $confirm, boolean $confirmEnabled, boolean $busy, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DialogActions($confirm, $confirmEnabled, $busy, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDiscordTokenDialog$lambda$11$0$0(MutableState $token$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopDiscordTokenDialog$lambda$2($token$delegate, it);
      return Unit.INSTANCE;
   }

   private static final String DesktopDiscordTokenDialog$lambda$1(MutableState<String> $token$delegate) {
      State $this$getValue$iv = $token$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopDiscordTokenDialog$lambda$2(MutableState<String> $token$delegate, String var1) {
      MutableState $this$setValue$iv = $token$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopDiscordTokenDialog$lambda$4(MutableState<String> $error$delegate) {
      State $this$getValue$iv = $error$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopDiscordTokenDialog$lambda$5(MutableState<String> $error$delegate, String var1) {
      MutableState $this$setValue$iv = $error$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopDiscordTokenDialog$lambda$7(MutableState<Boolean> $busy$delegate) {
      State $this$getValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopDiscordTokenDialog$lambda$8(MutableState<Boolean> $busy$delegate, boolean var1) {
      MutableState $this$setValue$iv = $busy$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final void DesktopDiscordTokenDialog$save(
      CoroutineScope scope,
      final MutableState<Boolean> busy$delegate,
      final MutableState<String> token$delegate,
      final MutableState<String> error$delegate,
      final Function0<Unit> $onDismiss
   ) {
      if (!DesktopDiscordTokenDialog$lambda$7(busy$delegate) && !StringsKt.isBlank(DesktopDiscordTokenDialog$lambda$1(token$delegate))) {
         DesktopDiscordTokenDialog$lambda$8(busy$delegate, true);
         DesktopDiscordTokenDialog$lambda$5(error$delegate, null);
         BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     var10000 = DesktopDiscordRpc.INSTANCE;
                     String var10001 = StringsKt.trim(DesktopIntegrationsUiKt.DesktopDiscordTokenDialog$lambda$1(token$delegate)).toString();
                     Continuation var10002 = this;
                     this.label = 1;
                     var10000 = (DesktopDiscordRpc)var10000.signIn_gIAlu_s/* $VF was: signIn-gIAlu-s */(var10001, var10002);
                     if (var10000 == var7) {
                        return var7;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = (DesktopDiscordRpc)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Object var2 = var10000;
               Function0 var3 = $onDismiss;
               if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var2)) {
                  UserInfo it = (UserInfo)var2;
                  int var5/* $VF was: $i$a$-onSuccess-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$save$1$1 */ = 0;
                  var3.invoke();
               }

               var2 = var2;
               MutableState var9 = error$delegate;
               if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var2) != null) {
                  int var6/* $VF was: $i$a$-onFailure-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$save$1$2 */ = 0;
                  DesktopIntegrationsUiKt.DesktopDiscordTokenDialog$lambda$5(var9, "Discord would not accept that token");
               }

               DesktopIntegrationsUiKt.DesktopDiscordTokenDialog$lambda$8(busy$delegate, false);
               return Unit.INSTANCE;
            }

            @Override
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return new <anonymous constructor>($completion);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }), 3, null);
      }
   }

   @FunctionKeyMeta(key = -1475080748, startOffset = 14660, endOffset = 15516)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopDiscordTokenDialog$lambda$11(
      FocusRequester $focus,
      CoroutineScope $scope,
      Function0 $onDismiss,
      MutableState $error$delegate,
      MutableState $token$delegate,
      MutableState $busy$delegate,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation($composer, "C359@14670L292,368@15039L14,372@15198L6,366@14971L299,379@15458L6,375@15279L231:DesktopIntegrationsUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1475080748, $changed, -1, "com.music.bitchord.desktop.DesktopDiscordTokenDialog.<anonymous> (DesktopIntegrationsUi.kt:359)"
            );
         }

         String var10000 = DesktopStrings.INSTANCE.get("discord_token", "Discord token");
         String var10001 = DesktopDiscordTokenDialog$lambda$4($error$delegate);
         if (var10001 == null) {
            var10001 = "Your account's own token, since Discord has no other way to let an app set your presence.";
         }

         DialogHeading(var10000, var10001, DesktopDiscordTokenDialog$lambda$4($error$delegate) != null, $composer, 0, 0);
         String var9 = DesktopDiscordTokenDialog$lambda$1($token$delegate);
         String $this$cache$iv = DesktopStrings.INSTANCE.get("token", "Token");
         boolean invalid$iv = !DesktopDiscordTokenDialog$lambda$7($busy$delegate);
         Modifier $i$f$cache = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $focus);
         var10000 = var9;
         ComposerKt.sourceInformationMarkerStart($composer, -213379006, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var14 = $composer;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$iv = var14.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var53;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var21 = var9;
            int var19/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$2$1 */ = 0;
            var53 = DesktopIntegrationsUiKt::DesktopDiscordTokenDialog$lambda$11$0$0;
            var10000 = var21;
            Object value$iv = var53;
            var14.updateRememberedValue(value$iv);
            var53 = (Function1)value$iv;
         } else {
            var53 = (Function1)it$iv;
         }

         Object it$ivx = var53;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var53 = (Function1)it$ivx;
         String var10002 = $this$cache$iv;
         Modifier var10003 = $i$f$cache;
         boolean var10004 = invalid$iv;
         boolean var10005 = true;
         byte var10006 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -213373926, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         var14 = $composer;
         invalid$ivx = $composer.changedInstance($scope) | $composer.changed($onDismiss);
         $i$f$cachex = 0;
         it$iv = var14.rememberedValue();
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10007;
         if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            byte var27 = 0;
            boolean var26 = true;
            boolean var25 = invalid$iv;
            Modifier var24 = $i$f$cache;
            String var23 = $this$cache$iv;
            Function1 var22 = (Function1)it$ivx;
            String var45 = var10000;
            int var43/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopDiscordTokenDialog$2$2 */ = 0;
            KFunction var28 = new Function0<Unit>($scope, $busy$delegate, $token$delegate, $error$delegate, $onDismiss) {
               {
                  this.$scope = $scope;
                  this.$busy$delegate = $busy$delegatex;
                  this.$token$delegate = $token$delegatex;
                  this.$error$delegate = $error$delegatex;
                  this.$onDismiss = $onDismissx;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopDiscordTokenDialog$save(
                     this.$scope, this.$busy$delegate, this.$token$delegate, this.$error$delegate, this.$onDismiss
                  );
               }
            };
            var10000 = var45;
            var53 = var22;
            var10002 = var23;
            var10003 = var24;
            var10004 = var25;
            var10005 = var26;
            var10006 = var27;
            Object value$iv = var28;
            var14.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         KFunction var33 = (KFunction)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(
            var10000, var53, var10002, var10003, var10004, var10005, var10006, (Function0<Unit>)var33, $composer, 196656, 64
         );
         var10000 = DesktopDiscordTokenDialog$lambda$7($busy$delegate) ? "Checking…" : "Save";
         boolean var55 = !DesktopDiscordTokenDialog$lambda$7($busy$delegate) && !StringsKt.isBlank(DesktopDiscordTokenDialog$lambda$1($token$delegate));
         boolean var56 = DesktopDiscordTokenDialog$lambda$7($busy$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -213365606, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var30 = $composer;
         invalid$iv = $composer.changedInstance($scope) | $composer.changed($onDismiss);
         int $i$f$cachexx = 0;
         it$ivx = var30.rememberedValue();
         int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var57;
         if (!invalid$iv && it$ivx != Composer.Companion.getEmpty()) {
            var57 = it$ivx;
         } else {
            boolean var48 = var56;
            boolean var47 = var55;
            String var46 = var10000;
            invalid$ivx = (boolean)0;
            KFunction var49 = new Function0<Unit>($scope, $busy$delegate, $token$delegate, $error$delegate, $onDismiss) {
               {
                  this.$scope = $scope;
                  this.$busy$delegate = $busy$delegate;
                  this.$token$delegate = $token$delegate;
                  this.$error$delegate = $error$delegate;
                  this.$onDismiss = $onDismiss;
               }

               public final void invoke() {
                  DesktopIntegrationsUiKt.DesktopDiscordTokenDialog$save(
                     this.$scope, this.$busy$delegate, this.$token$delegate, this.$error$delegate, this.$onDismiss
                  );
               }
            };
            var10000 = var46;
            var55 = var47;
            var56 = var48;
            Object value$iv = var49;
            var30.updateRememberedValue(value$iv);
            var57 = value$iv;
         }

         KFunction var29 = (KFunction)var57;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogActions(var10000, var55, var56, (Function0<Unit>)var29, $onDismiss, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopDiscordTokenDialog$lambda$12(Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
      DesktopDiscordTokenDialog($onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTextValueDialog$lambda$5$0$0(MutableState $value$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopTextValueDialog$lambda$2($value$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTextValueDialog$lambda$5$1$0(Function1 $onSave, MutableState $value$delegate) {
      $onSave.invoke(StringsKt.trim(DesktopTextValueDialog$lambda$1($value$delegate)).toString());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopTextValueDialog$lambda$5$2$0(Function1 $onSave, MutableState $value$delegate) {
      $onSave.invoke(StringsKt.trim(DesktopTextValueDialog$lambda$1($value$delegate)).toString());
      return Unit.INSTANCE;
   }

   private static final String DesktopTextValueDialog$lambda$1(MutableState<String> $value$delegate) {
      State $this$getValue$iv = $value$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopTextValueDialog$lambda$2(MutableState<String> $value$delegate, String var1) {
      MutableState $this$setValue$iv = $value$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 977272698, startOffset = 16184, endOffset = 16725)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopTextValueDialog$lambda$5(
      String $title,
      String $message,
      FocusRequester $focus,
      String $placeholder,
      Function1 $onSave,
      Function0 $onDismiss,
      MutableState $value$delegate,
      ColumnScope $this$DesktopDialogPanel,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDialogPanel, "$this$DesktopDialogPanel");
      ComposerKt.sourceInformation(
         $composer, "C406@16194L47,409@16318L14,411@16396L24,407@16250L236,418@16649L24,414@16495L224:DesktopIntegrationsUi.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(977272698, $changed, -1, "com.music.bitchord.desktop.DesktopTextValueDialog.<anonymous> (DesktopIntegrationsUi.kt:406)");
         }

         DialogHeading($title, $message, false, $composer, 0, 4);
         String var10 = DesktopTextValueDialog$lambda$1($value$delegate);
         Modifier $this$cache$iv = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $focus);
         String var10000 = var10;
         ComposerKt.sourceInformationMarkerStart($composer, -1438770744, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer $i$f$cache = $composer;
         boolean invalid$iv = false;
         int $i$f$cachex = 0;
         Object it$iv = $i$f$cache.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var50;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var20 = var10;
            int var18/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopTextValueDialog$2$1 */ = 0;
            var50 = DesktopIntegrationsUiKt::DesktopTextValueDialog$lambda$5$0$0;
            var10000 = var20;
            Object value$iv = var50;
            $i$f$cache.updateRememberedValue(value$iv);
            var50 = (Function1)value$iv;
         } else {
            var50 = (Function1)it$iv;
         }

         Function1 invalid$ivx = var50;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var50 = invalid$ivx;
         String var10002 = $placeholder;
         Modifier var10003 = $this$cache$iv;
         boolean var10004 = false;
         boolean var10005 = false;
         byte var10006 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1438768238, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         $i$f$cache = $composer;
         invalid$iv = $composer.changed($onSave);
         $i$f$cachex = 0;
         it$iv = $i$f$cache.rememberedValue();
         var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10007;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            byte var26 = 0;
            boolean var25 = false;
            boolean var24 = false;
            Modifier var23 = $this$cache$iv;
            String var22 = $placeholder;
            Function1 var21 = invalid$ivx;
            String var44 = var10000;
            int var42/* $VF was: $i$a$-cache-DesktopIntegrationsUiKt$DesktopTextValueDialog$2$2 */ = 0;
            Function0 var27 = DesktopIntegrationsUiKt::DesktopTextValueDialog$lambda$5$1$0;
            var10000 = var44;
            var50 = var21;
            var10002 = var22;
            var10003 = var23;
            var10004 = var24;
            var10005 = var25;
            var10006 = var26;
            Object value$iv = var27;
            $i$f$cache.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         Function0 var30 = (Function0)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogField_vdpxvcM/* $VF was: DialogField-vdpxvcM */(var10000, var50, var10002, var10003, var10004, var10005, var10006, var30, $composer, 48, 112);
         var10000 = DesktopStrings.INSTANCE.get("save", "Save");
         boolean var52 = true;
         boolean var53 = false;
         ComposerKt.sourceInformationMarkerStart($composer, -1438760142, "CC(remember):DesktopIntegrationsUi.kt#9igjgp");
         Composer var29 = $composer;
         boolean invalid$ivxx = $composer.changed($onSave);
         int $i$f$cachexx = 0;
         invalid$iv = (boolean)var29.rememberedValue();
         $i$f$cachex = 0;
         Object var54;
         if (!invalid$ivxx && invalid$iv != Composer.Companion.getEmpty()) {
            var54 = invalid$iv;
         } else {
            boolean var47 = false;
            boolean var46 = true;
            String var45 = var10000;
            it$iv = 0;
            Function0 var48 = DesktopIntegrationsUiKt::DesktopTextValueDialog$lambda$5$2$0;
            var10000 = var45;
            var52 = var46;
            var53 = var47;
            Object value$iv = var48;
            var29.updateRememberedValue(value$iv);
            var54 = value$iv;
         }

         Function0 var28 = (Function0)var54;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogActions(var10000, var52, var53, var28, $onDismiss, $composer, 432);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopTextValueDialog$lambda$6(
      String $title,
      String $message,
      String $initial,
      String $placeholder,
      Function1 $onSave,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopTextValueDialog($title, $message, $initial, $placeholder, $onSave, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
