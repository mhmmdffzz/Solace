package com.music.bitchord.desktop;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Color.Companion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0017\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\nX\u008a\u0084\u0002",
   d2 = {
         "DesktopAccentDefault",
         "Landroidx/compose/ui/graphics/Color;",
         "getDesktopAccentDefault",
         "()J",
         "J",
         "DesktopAccent",
         "getDesktopAccent",
         "DesktopAccentSource",
         "",
         "artworkUrl",
         "",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "asSongAccent",
         "asSongAccent-8_81llA",
         "(J)J",
         "desktopApp",
         "choice"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAccent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAccent.kt\ncom/music/bitchord/desktop/DesktopAccentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,127:1\n1#2:128\n1128#3,6:129\n85#4:135\n*S KotlinDebug\n*F\n+ 1 DesktopAccent.kt\ncom/music/bitchord/desktop/DesktopAccentKt\n*L\n88#1:129,6\n86#1:135\n*E\n"
)
public final class DesktopAccentKt {
   private static final long DesktopAccentDefault = ColorKt.Color(4294596714L);

   public static final long getDesktopAccentDefault() {
      return DesktopAccentDefault;
   }

   public static final long getDesktopAccent() {
      return DesktopAccentSettings.INSTANCE.getCurrent_0d7_KjU/* $VF was: getCurrent-0d7_KjU */();
   }

   @FunctionKeyMeta(key = 459439727, startOffset = 3499, endOffset = 4188)
   @Composable
   public static final void DesktopAccentSource(@Nullable String artworkUrl, @Nullable Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(459439727);
      ComposerKt.sourceInformation($composer, "C(DesktopAccentSource)N(artworkUrl)85@3593L16,86@3628L89,87@3754L432,87@3722L464:DesktopAccent.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(artworkUrl) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(459439727, $dirty, -1, "com.music.bitchord.desktop.DesktopAccentSource (DesktopAccent.kt:84)");
         }

         final State choice$delegate = SnapshotStateKt.collectAsState(DesktopAccentSettings.INSTANCE.getChoice(), null, $composer, 0, 1);
         String it = artworkUrl;
         int var8/* $VF was: $i$a$-takeIf-DesktopAccentKt$DesktopAccentSource$palette$1 */ = 0;
         final DesktopArtworkPalette palette = DesktopArtworkPaletteKt.rememberDesktopArtworkPalette(
            Intrinsics.areEqual(DesktopAccentSource$lambda$0(choice$delegate), "song") ? it : null, $composer, 0
         );
         String var10000 = DesktopAccentSource$lambda$0(choice$delegate);
         DesktopArtworkPalette var10001 = palette;
         ComposerKt.sourceInformationMarkerStart($composer, -860045249, "CC(remember):DesktopAccent.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(choice$delegate) | $composer.changed(palette);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            DesktopArtworkPalette var15 = palette;
            String var14 = var10000;
            int var12/* $VF was: $i$a$-cache-DesktopAccentKt$DesktopAccentSource$1 */ = 0;
            Function2 var16 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (Intrinsics.areEqual(DesktopAccentKt.DesktopAccentSource$lambda$0(choice$delegate), "song")
                              && !Intrinsics.areEqual(palette, DesktopArtworkPalette.Companion.getDefault())) {
                              DesktopAccentSettings.INSTANCE
                                 .showSongColour_8_81llA$desktopApp/* $VF was: showSongColour-8_81llA$desktopApp */(
                                    DesktopAccentKt.asSongAccent_8_81llA/* $VF was: asSongAccent-8_81llA */(
                                       palette.getSecondary_0d7_KjU/* $VF was: getSecondary-0d7_KjU */()
                                    )
                                 );
                           }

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
               }
            );
            var10000 = var14;
            var10001 = var15;
            Object value$iv = var16;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var18 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var10000, var10001, var18, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var20 = $composer.endRestartGroup();
      if (var20 != null) {
         var20.updateScope(DesktopAccentKt::DesktopAccentSource$lambda$3);
      }
   }

   private static final long asSongAccent_8_81llA/* $VF was: asSongAccent-8_81llA */(long $this$asSongAccent_u2d8_81llA) {
      float high = Math.max(
         Color.getRed_impl/* $VF was: getRed-impl */($this$asSongAccent_u2d8_81llA),
         Math.max(
            Color.getGreen_impl/* $VF was: getGreen-impl */($this$asSongAccent_u2d8_81llA),
            Color.getBlue_impl/* $VF was: getBlue-impl */($this$asSongAccent_u2d8_81llA)
         )
      );
      float low = Math.min(
         Color.getRed_impl/* $VF was: getRed-impl */($this$asSongAccent_u2d8_81llA),
         Math.min(
            Color.getGreen_impl/* $VF was: getGreen-impl */($this$asSongAccent_u2d8_81llA),
            Color.getBlue_impl/* $VF was: getBlue-impl */($this$asSongAccent_u2d8_81llA)
         )
      );
      float delta = high - low;
      if (!(high <= 0.0F) && !(delta / high < 0.12F)) {
         float hue = high == Color.getRed_impl/* $VF was: getRed-impl */($this$asSongAccent_u2d8_81llA)
            ? 60.0F
               * (
                  (
                        Color.getGreen_impl/* $VF was: getGreen-impl */($this$asSongAccent_u2d8_81llA)
                           - Color.getBlue_impl/* $VF was: getBlue-impl */($this$asSongAccent_u2d8_81llA)
                     )
                     / delta
                     % 6.0F
               )
            : (
               high == Color.getGreen_impl/* $VF was: getGreen-impl */($this$asSongAccent_u2d8_81llA)
                  ? 60.0F
                     * (
                        (
                                 Color.getBlue_impl/* $VF was: getBlue-impl */($this$asSongAccent_u2d8_81llA)
                                    - Color.getRed_impl/* $VF was: getRed-impl */($this$asSongAccent_u2d8_81llA)
                              )
                              / delta
                           + 2.0F
                     )
                  : 60.0F
                     * (
                        (
                                 Color.getRed_impl/* $VF was: getRed-impl */($this$asSongAccent_u2d8_81llA)
                                    - Color.getGreen_impl/* $VF was: getGreen-impl */($this$asSongAccent_u2d8_81llA)
                              )
                              / delta
                           + 4.0F
                     )
            );
         long accent = Companion.hsv_JlNiLsg$default/* $VF was: hsv-JlNiLsg$default */(
            Color.Companion,
            hue < 0.0F ? hue + 360.0F : hue,
            RangesKt.coerceAtLeast(delta / high, 0.45F),
            RangesKt.coerceIn(high, 0.62F, 0.86F),
            0.0F,
            null,
            24,
            null
         );
         long fitted = accent;
         int guard = 0;

         while (ColorKt.luminance_8_81llA/* $VF was: luminance-8_81llA */(fitted) > 0.34F && guard++ < 10) {
            fitted = ColorKt.Color$default(
               Color.getRed_impl/* $VF was: getRed-impl */(fitted) * 0.88F,
               Color.getGreen_impl/* $VF was: getGreen-impl */(fitted) * 0.88F,
               Color.getBlue_impl/* $VF was: getBlue-impl */(fitted) * 0.88F,
               0.0F,
               null,
               24,
               null
            );
         }

         return fitted;
      } else {
         return DesktopAccentDefault;
      }
   }

   private static final String DesktopAccentSource$lambda$0(State<String> $choice$delegate) {
      State $this$getValue$iv = $choice$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopAccentSource$lambda$3(String $artworkUrl, int $$changed, Composer $composer, int $force) {
      DesktopAccentSource($artworkUrl, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
