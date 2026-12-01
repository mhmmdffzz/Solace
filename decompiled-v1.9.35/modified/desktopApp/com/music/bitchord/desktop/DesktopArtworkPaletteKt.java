package com.music.bitchord.desktop;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0016\u0010\b\u001a\u00020\u0001*\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002\u001a\u0013\u0010\f\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0006X\u008a\u0084\u0002",
   d2 = {
         "rememberDesktopArtworkPalette",
         "Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
         "url",
         "",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/desktop/DesktopArtworkPalette;",
         "rememberDesktopArtworkTint",
         "Landroidx/compose/ui/graphics/Color;",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)J",
         "from",
         "Lcom/music/bitchord/desktop/DesktopArtworkPalette$Companion;",
         "bitmap",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "legible",
         "legible-8_81llA",
         "(J)J",
         "desktopApp",
         "palette",
         "tint"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopArtworkPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopArtworkPalette.kt\ncom/music/bitchord/desktop/DesktopArtworkPaletteKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,115:1\n1128#2,6:116\n15196#3,2:122\n15198#3:131\n460#4,7:124\n2198#5,14:132\n85#6:146\n85#6:147\n*S KotlinDebug\n*F\n+ 1 DesktopArtworkPalette.kt\ncom/music/bitchord/desktop/DesktopArtworkPaletteKt\n*L\n26#1:116,6\n56#1:122,2\n56#1:131\n66#1:124,7\n80#1:132,14\n26#1:146\n40#1:147\n*E\n"
)
public final class DesktopArtworkPaletteKt {
   @FunctionKeyMeta(key = 1002542286, startOffset = 842, endOffset = 1170)
   @Composable
   @NotNull
   public static final DesktopArtworkPalette rememberDesktopArtworkPalette(@Nullable final String url, @Nullable Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart(
         $composer, 1002542286, "C(rememberDesktopArtworkPalette)N(url)25@990L159,25@934L215:DesktopArtworkPalette.kt#crriy5"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1002542286, $changed, -1, "com.music.bitchord.desktop.rememberDesktopArtworkPalette (DesktopArtworkPalette.kt:24)");
      }

      DesktopArtworkPalette var10000 = DesktopArtworkPalette.Companion.getDefault();
      String var10001 = url;
      ComposerKt.sourceInformationMarkerStart($composer, 1370467437, "CC(remember):DesktopArtworkPalette.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = ($changed & 14 ^ 6) > 4 && $composer.changed(url) || ($changed & 6) == 4;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10002;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10002 = it$iv;
      } else {
         String var13 = url;
         DesktopArtworkPalette var12 = var10000;
         int var10/* $VF was: $i$a$-cache-DesktopArtworkPaletteKt$rememberDesktopArtworkPalette$palette$2 */ = 0;
         Function2 var14 = (Function2)(new Function2<ProduceStateScope<DesktopArtworkPalette>, Continuation<? super Unit>, Object>(null) {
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
                     $this$produceState.setValue(DesktopArtworkPalette.Companion.getDefault());
                     var3x = $this$produceState;
                     var10000x = Dispatchers.getIO();
                     Function2 var10001x = (Function2)(new Function2<CoroutineScope, Continuation<? super DesktopArtworkPalette>, Object>(null) {
                        Object L$0;
                        int label;

                        @Override
                        public final Object invokeSuspend(Object $result) {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           DesktopArtworkPalette.Companion var2;
                           Object var10000;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 var2 = DesktopArtworkPalette.Companion;
                                 DesktopArtworkCache var4 = DesktopArtworkCache.INSTANCE;
                                 String var10001 = url;
                                 Continuation var10002 = this;
                                 this.L$0 = var2;
                                 this.label = 1;
                                 var10000 = var4.load(var10001, var10002);
                                 if (var10000 == var3) {
                                    return var3;
                                 }
                                 break;
                              case 1:
                                 var2 = (DesktopArtworkPalette.Companion)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $result;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           return DesktopArtworkPaletteKt.from(var2, (ImageBitmap)var10000);
                        }

                        @Override
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                           return new <anonymous constructor>($completion);
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super DesktopArtworkPalette> p2) {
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

            public final Object invoke(ProduceStateScope<DesktopArtworkPalette> p1, Continuation<? super Unit> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         });
         var10000 = var12;
         var10001 = var13;
         Object value$iv = var14;
         $this$cache$iv.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      Function2 var4 = (Function2)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      State palette$delegate = SnapshotStateKt.produceState(var10000, var10001, var4, $composer, 6 | 112 & $changed << 3);
      DesktopArtworkPalette var15 = rememberDesktopArtworkPalette$lambda$1(palette$delegate);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var15;
   }

   @FunctionKeyMeta(key = 946213908, startOffset = 1329, endOffset = 1543)
   @Composable
   public static final long rememberDesktopArtworkTint(@Nullable String url, @Nullable Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, 946213908, "C(rememberDesktopArtworkTint)N(url)38@1401L34,39@1452L73:DesktopArtworkPalette.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(946213908, $changed, -1, "com.music.bitchord.desktop.rememberDesktopArtworkTint (DesktopArtworkPalette.kt:37)");
      }

      DesktopArtworkPalette palette = rememberDesktopArtworkPalette(url, $composer, 14 & $changed);
      State tint$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
         palette.getSecondary_0d7_KjU/* $VF was: getSecondary-0d7_KjU */(),
         AnimationSpecKt.tween$default(260, 0, null, 6, null),
         "artworkTint",
         null,
         $composer,
         432,
         8
      );
      long var5 = rememberDesktopArtworkTint$lambda$0(tint$delegate);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var5;
   }

   private static final DesktopArtworkPalette from(DesktopArtworkPalette.Companion $this$from, ImageBitmap bitmap) {
      if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
         int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
         ImageBitmap.readPixels$default(bitmap, pixels, 0, 0, 0, 0, 0, 0, 126, null);
         HashMap cells = new HashMap();
         long red = 0L;
         long green = 0L;
         long blue = 0L;
         long count = 0L;
         int[] $this$forEachIndexed$iv = pixels;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;
         int size = 0;

         for (int colour = $this$forEachIndexed$iv.length; size < colour; size++) {
            int item$iv = $this$forEachIndexed$iv[size];
            int[] var10000 = (int[])(index$iv++);
            int iterator$iv = item$iv;
            int index = (int)var10000;
            int var12/* $VF was: $i$a$-forEachIndexed-DesktopArtworkPaletteKt$from$1 */ = 0;
            if (index % 16 == 0) {
               int r = iterator$iv >> 16 & 0xFF;
               int g = iterator$iv >> 8 & 0xFF;
               int b = iterator$iv & 0xFF;
               red += r;
               green += g;
               blue += b;
               count++;
               int key = r >> 4 << 8 | g >> 4 << 4 | b >> 4;
               Map bx = cells;
               Object key$iv = key;
               int $i$f$getOrPut = 0;
               Object value$iv = bx.get(key$iv);
               if (value$iv == null) {
                  int var23/* $VF was: $i$a$-getOrPut-DesktopArtworkPaletteKt$from$1$cell$1 */ = 0;
                  Object answer$iv = new int[4];
                  bx.put(key$iv, answer$iv);
                  var10000 = (int[])answer$iv;
               } else {
                  var10000 = (int[])value$iv;
               }

               int[] cell = var10000;
               int var53 = cell[0]++;
               cell[1] += r;
               cell[2] += g;
               cell[3] += b;
            }
         }

         if (count == 0L) {
            return DesktopArtworkPalette.Companion.getDefault();
         }

         long average = ColorKt.Color$default(
            (float)(red / count) / 255.0F, (float)(green / count) / 255.0F, (float)(blue / count) / 255.0F, 0.0F, null, 24, null
         );
         Collection var57 = cells.values();
         Intrinsics.checkNotNullExpressionValue(var57, "<get-values>(...)");
         Iterable $this$maxByOrNull$iv = var57;
         int $i$f$maxByOrNull = 0;
         Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
         Object var58;
         if (!iterator$iv.hasNext()) {
            var58 = null;
         } else {
            Object maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
               var58 = (int[])maxElem$iv;
            } else {
               int[] cell = (int[])maxElem$iv;
               int var43/* $VF was: $i$a$-maxByOrNull-DesktopArtworkPaletteKt$from$dominant$1 */ = 0;
               float sizex = cell[0];
               float r = cell[1] / sizex / 255.0F;
               float g = cell[2] / sizex / 255.0F;
               float b = cell[3] / sizex / 255.0F;
               float maxValue$iv = sizex * (1.0F + 3.0F * RangesKt.coerceAtLeast(Math.max(r, Math.max(g, b)) - Math.min(r, Math.min(g, b)), 0.0F));

               do {
                  var43/* $VF was: $i$a$-maxByOrNull-DesktopArtworkPaletteKt$from$dominant$1 */ = (int)iterator$iv.next();
                  int[] cellx = (int[])var43/* $VF was: $i$a$-maxByOrNull-DesktopArtworkPaletteKt$from$dominant$1 */;
                  int var49/* $VF was: $i$a$-maxByOrNull-DesktopArtworkPaletteKt$from$dominant$1x */ = 0;
                  g = cellx[0];
                  b = cellx[1] / g / 255.0F;
                  float gx = cellx[2] / g / 255.0F;
                  float bx = cellx[3] / g / 255.0F;
                  sizex = g * (1.0F + 3.0F * RangesKt.coerceAtLeast(Math.max(b, Math.max(gx, bx)) - Math.min(b, Math.min(gx, bx)), 0.0F));
                  if (Float.compare(maxValue$iv, sizex) < 0) {
                     maxElem$iv = var43/* $VF was: $i$a$-maxByOrNull-DesktopArtworkPaletteKt$from$dominant$1 */;
                     maxValue$iv = sizex;
                  }
               } while (iterator$iv.hasNext());

               var58 = (int[])maxElem$iv;
            }
         }

         var58 = var58;
         if (var58 == null) {
            return DesktopArtworkPalette.Companion.getDefault();
         }

         int[] dominant = var58;
         float sizex = dominant[0];
         long colour = ColorKt.Color$default(dominant[1] / sizex / 255.0F, dominant[2] / sizex / 255.0F, dominant[3] / sizex / 255.0F, 0.0F, null, 24, null);
         return new DesktopArtworkPalette(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(average, 1.0F, 0.0F, 0.0F, 0.0F, 14, null),
            legible_8_81llA/* $VF was: legible-8_81llA */(colour),
            null
         );
      } else {
         return DesktopArtworkPalette.Companion.getDefault();
      }
   }

   private static final long legible_8_81llA/* $VF was: legible-8_81llA */(long $this$legible_u2d8_81llA) {
      float high = Math.max(
         Color.getRed_impl/* $VF was: getRed-impl */($this$legible_u2d8_81llA),
         Math.max(
            Color.getGreen_impl/* $VF was: getGreen-impl */($this$legible_u2d8_81llA), Color.getBlue_impl/* $VF was: getBlue-impl */($this$legible_u2d8_81llA)
         )
      );
      float low = Math.min(
         Color.getRed_impl/* $VF was: getRed-impl */($this$legible_u2d8_81llA),
         Math.min(
            Color.getGreen_impl/* $VF was: getGreen-impl */($this$legible_u2d8_81llA), Color.getBlue_impl/* $VF was: getBlue-impl */($this$legible_u2d8_81llA)
         )
      );
      if (high <= 0.0F) {
         return ColorKt.Color$default(0.62F, 0.62F, 0.65F, 0.0F, null, 24, null);
      }

      float saturation = (high - low) / high;
      if (saturation < 0.06F) {
         return ColorKt.Color$default(0.6F + high * 0.18F, 0.6F + high * 0.18F, 0.63F + high * 0.18F, 0.0F, null, 24, null);
      }

      float scale = RangesKt.coerceAtLeast(0.78F / high, 1.0F);
      return ColorKt.Color$default(
         RangesKt.coerceAtMost(Color.getRed_impl/* $VF was: getRed-impl */($this$legible_u2d8_81llA) * scale, 1.0F),
         RangesKt.coerceAtMost(Color.getGreen_impl/* $VF was: getGreen-impl */($this$legible_u2d8_81llA) * scale, 1.0F),
         RangesKt.coerceAtMost(Color.getBlue_impl/* $VF was: getBlue-impl */($this$legible_u2d8_81llA) * scale, 1.0F),
         1.0F,
         null,
         16,
         null
      );
   }

   private static final DesktopArtworkPalette rememberDesktopArtworkPalette$lambda$1(State<DesktopArtworkPalette> $palette$delegate) {
      State $this$getValue$iv = $palette$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DesktopArtworkPalette)$this$getValue$iv.getValue();
   }

   private static final long rememberDesktopArtworkTint$lambda$0(State<Color> $tint$delegate) {
      State $this$getValue$iv = $tint$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }
}
