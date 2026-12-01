package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.unit.IntSize;
import com.music.bitchord.data.model.ModelsKt;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001aC\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u0084\u0002",
   d2 = {
         "APPLE_ARTWORK_SIZE",
         "Lkotlin/text/Regex;",
         "desktopArtworkAt",
         "",
         "px",
         "",
         "DesktopArtwork",
         "",
         "url",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "contentScale",
         "Landroidx/compose/ui/layout/ContentScale;",
         "contentDescription",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/ContentScale;Ljava/lang/String;Ljava/lang/Integer;Landroidx/compose/runtime/Composer;II)V",
         "MAX_ARTWORK_PX",
         "desktopApp",
         "drawnPx",
         "bitmap",
         "Landroidx/compose/ui/graphics/ImageBitmap;"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopArtwork.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopArtwork.kt\ncom/music/bitchord/desktop/DesktopArtworkKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,230:1\n1#2:231\n1128#3,6:232\n1128#3,6:238\n1128#3,6:244\n54#4:250\n59#4:252\n85#5:251\n90#5:253\n78#6:254\n111#6,2:255\n85#7:257\n*S KotlinDebug\n*F\n+ 1 DesktopArtwork.kt\ncom/music/bitchord/desktop/DesktopArtworkKt\n*L\n200#1:232,6\n203#1:238,6\n208#1:244,6\n209#1:250\n209#1:252\n209#1:251\n209#1:253\n200#1:254\n200#1:255,2\n203#1:257\n*E\n"
)
public final class DesktopArtworkKt {
   @NotNull
   private static final Regex APPLE_ARTWORK_SIZE = new Regex("/\\d+x\\d+([a-z]{2})\\.(jpg|jpeg|png|webp)$");
   private static final int MAX_ARTWORK_PX = 1600;

   @Nullable
   public static final String desktopArtworkAt(@Nullable String $this$desktopArtworkAt, int px) {
      if ($this$desktopArtworkAt == null) {
         return null;
      }

      String var2 = $this$desktopArtworkAt;

      String $this$desktopArtworkAt_u24lambda_u240;
      try {
         $this$desktopArtworkAt_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopArtworkKt$desktopArtworkAt$1 */ = 0;
         String var10000 = new URI($this$desktopArtworkAt_u24lambda_u240).getHost();
         if (var10000 == null) {
            var10000 = "";
         }

         $this$desktopArtworkAt_u24lambda_u240 = (String)Result.constructor_impl/* $VF was: constructor-impl */(
            StringsKt.endsWith$default(var10000, ".mzstatic.com", false, 2, null)
         );
      } catch (Throwable var5) {
         $this$desktopArtworkAt_u24lambda_u240 = (String)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var5));
      }

      Object var6 = $this$desktopArtworkAt_u24lambda_u240;
      Boolean var8 = false;
      return Result.isFailure_impl/* $VF was: isFailure-impl */(var6) ? var8 : var6
         ? APPLE_ARTWORK_SIZE.replace($this$desktopArtworkAt, DesktopArtworkKt::desktopArtworkAt$lambda$1)
         : ModelsKt.artworkAt($this$desktopArtworkAt, px);
   }

   @FunctionKeyMeta(key = -1350622348, startOffset = 8512, endOffset = 9882)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopArtwork(
      @Nullable String url,
      @Nullable Modifier modifier,
      @Nullable ContentScale contentScale,
      @Nullable String contentDescription,
      @Nullable Integer px,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      $composer = $composer.startRestartGroup(-1350622348);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopArtwork)N(url,modifier,contentScale,contentDescription,px)199@8721L33,202@8967L107,202@8905L169,207@9117L273:DesktopArtwork.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(url) ? 4 : 2;
      }

      if ((var7 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(contentScale) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(px) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var7 & 4) != 0) {
            contentScale = ContentScale.Companion.getCrop();
         }

         if ((var7 & 8) != 0) {
            contentDescription = null;
         }

         if ((var7 & 16) != 0) {
            px = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1350622348, $dirty, -1, "com.music.bitchord.desktop.DesktopArtwork (DesktopArtwork.kt:198)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -867946315, "CC(remember):DesktopArtwork.kt#9igjgp");
         Composer sized = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = sized.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopArtworkKt$DesktopArtwork$drawnPx$2 */ = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            sized.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableIntState wanted = (MutableIntState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableIntState drawnPx$delegate = wanted;
         Integer var45;
         if (px != null) {
            $i$f$cache = px.intValue();
            it$iv = 0;
            var45 = Math.max($i$f$cache, DesktopArtwork$lambda$1(drawnPx$delegate));
         } else {
            var45 = null;
         }

         Integer wantedx = var45;
         final String sizedx = wantedx != null ? desktopArtworkAt(url, wantedx) : url;
         Modifier var46 = null;
         Function1 var10001 = sizedx;
         ComposerKt.sourceInformationMarkerStart($composer, -867938369, "CC(remember):DesktopArtwork.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivx = $composer.changed(sizedx);
         int $i$f$cachex = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10002;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            String var23 = sizedx;
            Object var22 = null;
            int var19/* $VF was: $i$a$-cache-DesktopArtworkKt$DesktopArtwork$bitmap$2 */ = 0;
            Function2 var24 = (Function2)(new Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  ProduceStateScope var3x;
                  Object var10000x;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var3x = $this$produceState;
                        var10000x = Dispatchers.getIO();
                        Function2 var10001x = (Function2)(new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(null) {
                           int label;

                           @Override
                           public final Object invokeSuspend(Object $result) {
                              Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              Object var10000;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    var10000 = DesktopArtworkCache.INSTANCE;
                                    String var10001 = sized;
                                    Continuation var10002 = this;
                                    this.label = 1;
                                    var10000 = (DesktopArtworkCache)var10000.load(var10001, var10002);
                                    if (var10000 == var2) {
                                       return var2;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    var10000 = (DesktopArtworkCache)$result;
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              return var10000;
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              return new <anonymous constructor>($completion);
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        });
                        Continuation var10002x = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                        this.L$1 = var3x;
                        this.label = 1;
                        var10000x = (CoroutineContext)BuildersKt.withContext(var10000x, var10001x, var10002x);
                        if (var10000x == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        var3x = (ProduceStateScope)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var10000x = (CoroutineContext)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3x.setValue(var10000x);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<ImageBitmap> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var46 = (Modifier)var22;
            var10001 = var23;
            Object value$iv = var24;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var30 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State bitmap$delegate = SnapshotStateKt.produceState(var46, var10001, var30, $composer, 6);
         var46 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, -867933403, "CC(remember):DesktopArtwork.kt#9igjgp");
         Composer var36 = $composer;
         boolean invalid$ivxx = false;
         it$ivx = 0;
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var36.rememberedValue();
         int var42/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var18/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            Modifier var44 = modifier;
            int var43/* $VF was: $i$a$-cache-DesktopArtworkKt$DesktopArtwork$measured$1 */ = 0;
            var10001 = DesktopArtworkKt::DesktopArtwork$lambda$6$0;
            var46 = var44;
            Object value$iv = var10001;
            var36.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         } else {
            var10001 = var18/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         Function1 var34 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier measured = OnRemeasuredModifierKt.onSizeChanged(var46, var34);
         if (DesktopArtwork$lambda$5(bitmap$delegate) == null) {
            $composer.startReplaceGroup(-1135836719);
            ComposerKt.sourceInformation($composer, "216@9605L57");
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  measured,
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  null,
                  2,
                  null
               ),
               $composer,
               0
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1135571824);
            ComposerKt.sourceInformation($composer, "218@9684L190");
            ImageBitmap var51 = DesktopArtwork$lambda$5(bitmap$delegate);
            Intrinsics.checkNotNull(var51);
            ImageKt.Image(
               new BitmapPainter(var51, 0L, 0L, 6, null),
               contentDescription,
               measured,
               null,
               contentScale,
               0.0F,
               null,
               $composer,
               112 & $dirty >> 6 | 57344 & $dirty << 6,
               104
            );
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var48 = $composer.endRestartGroup();
      if (var48 != null) {
         var48.updateScope(DesktopArtworkKt::DesktopArtwork$lambda$7);
      }
   }

   private static final CharSequence desktopArtworkAt$lambda$1(int $px, MatchResult it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return "/" + $px + "x" + $px + it.getGroupValues().get(1) + "." + it.getGroupValues().get(2);
   }

   private static final Unit DesktopArtwork$lambda$6$0(MutableIntState $drawnPx$delegate, IntSize size) {
      long var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = size.unbox_impl/* $VF was: unbox-impl */();
      int var5/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt1 = 0;
      int var10 = (int)(value$iv$iv >> 32);
      long var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */ = size.unbox_impl/* $VF was: unbox-impl */();
      int var13/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */;
      int $i$f$unpackInt2 = 0;
      int var12 = (int)(value$iv$ivx & 4294967295L);
      int edge = Math.max(var10, var12);
      int next = RangesKt.coerceIn((edge + 99) / 100 * 100, 100, 1600);
      if (next > DesktopArtwork$lambda$1($drawnPx$delegate)) {
         DesktopArtwork$lambda$2($drawnPx$delegate, next);
      }

      return Unit.INSTANCE;
   }

   private static final int DesktopArtwork$lambda$1(MutableIntState $drawnPx$delegate) {
      IntState $this$getValue$iv = $drawnPx$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void DesktopArtwork$lambda$2(MutableIntState $drawnPx$delegate, int var1) {
      MutableIntState $this$setValue$iv = $drawnPx$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      int value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setIntValue(value$iv);
   }

   private static final ImageBitmap DesktopArtwork$lambda$5(State<? extends ImageBitmap> $bitmap$delegate) {
      State $this$getValue$iv = $bitmap$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopArtwork$lambda$7(
      String $url,
      Modifier $modifier,
      ContentScale $contentScale,
      String $contentDescription,
      Integer $px,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopArtwork($url, $modifier, $contentScale, $contentDescription, $px, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}
