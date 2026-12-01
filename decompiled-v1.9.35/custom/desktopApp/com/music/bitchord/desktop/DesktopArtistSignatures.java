package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapKt;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005*\u0001\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\f\u0010\u001c\u001a\u00020\u0005*\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopArtistSignatures;",
         "",
         "<init>",
         "()V",
         "USER_AGENT",
         "",
         "CACHE_SIZE",
         "",
         "cache",
         "com/music/bitchord/desktop/DesktopArtistSignatures$cache$1",
         "Lcom/music/bitchord/desktop/DesktopArtistSignatures$cache$1;",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "client",
         "Ljava/net/http/HttpClient;",
         "clear",
         "",
         "signatureFor",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "artistName",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "lookup",
         "endpoint",
         "name",
         "get",
         "",
         "url",
         "stage",
         "key",
         "Entry",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopArtistSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopArtistSignatures.kt\ncom/music/bitchord/desktop/DesktopArtistSignatures\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"
)
public final class DesktopArtistSignatures {
   @NotNull
   public static final DesktopArtistSignatures INSTANCE = new DesktopArtistSignatures();
   @NotNull
   private static final String USER_AGENT = "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)";
   private static final int CACHE_SIZE = 64;
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, DesktopArtistSignatures.Entry>() {
      @Override
      protected boolean removeEldestEntry(java.util.Map.Entry<String, DesktopArtistSignatures.Entry> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopArtistSignatures::json$lambda$0, 1, null);
   @NotNull
   private static final HttpClient client;
   public static final int $stable = 8;

   private DesktopArtistSignatures() {
   }

   // $VF: Extended synchronized range to monitorexit
   public final void clear() {
      synchronized (cache) {
         int var2/* $VF was: $i$a$-synchronized-DesktopArtistSignatures$clear$1 */ = 0;
         cache.clear();
         Unit var5 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final Object signatureFor(@NotNull String artistName, @NotNull Continuation<? super ImageBitmap> $completion) {
      Continuation $continuation;
      label84: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label84;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopArtistSignatures.this.signatureFor(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var15 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      final String name;
      String key;
      Object var10000;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            final String endpoint = DesktopSignatureSettings.INSTANCE.getUrl().getValue();
            name = DesktopAppleArtistArtKt.canonicalAppleArtistName(artistName);
            key = this.key(name);
            if (StringsKt.isBlank(endpoint) || key.length() == 0) {
               DesktopTrackLog.INSTANCE
                  .log(
                     StringsKt.isBlank(endpoint)
                        ? "Artist signature: nothing asked — no link in Settings"
                        : "Artist signature: nothing asked — \"" + artistName + "\" leaves no name to ask with"
                  );
               return null;
            }

            DesktopArtistSignatures.Entry var30;
            synchronized (cache) {
               int var8/* $VF was: $i$a$-synchronized-DesktopArtistSignatures$signatureFor$2 */ = 0;
               DesktopArtistSignatures.Entry var22 = (DesktopArtistSignatures.Entry)cache.get((Object)key);
               var30 = var22;
            }

            if (var30 != null) {
               DesktopArtistSignatures.Entry var20 = var30;
               DesktopArtistSignatures.Entry it = var20;
               int var9/* $VF was: $i$a$-takeIf-DesktopArtistSignatures$signatureFor$3 */ = 0;
               var30 = it.reusable() ? var20 : null;
               if (var30 != null) {
                  it = var30;
                  var9/* $VF was: $i$a$-takeIf-DesktopArtistSignatures$signatureFor$3 */ = 0;
                  if (it.getImage() == null) {
                     DesktopTrackLog.INSTANCE.log("Artist signature: \"" + name + "\" is inside its minute of not asking again");
                  }

                  return it.getImage();
               }
            }

            CoroutineContext var32 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           String var4 = endpoint;
                           String it = name;

                           int var6/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$signatureFor$image$1$2 */;
                           try {
                              int var7/* $VF was: $i$a$-runCatching-DesktopArtistSignatures$signatureFor$image$1$1 */ = 0;
                              var6/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$signatureFor$image$1$2 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
                                 DesktopArtistSignatures.INSTANCE.lookup(var4, it)
                              );
                           } catch (Throwable var8) {
                              var6/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$signatureFor$image$1$2 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
                                 ResultKt.createFailure(var8)
                              );
                           }

                           Object var3x = var6/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$signatureFor$image$1$2 */;
                           Throwable var10000 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3x);
                           if (var10000 != null) {
                              Throwable var10 = var10000;
                              Throwable itx = var10;
                              var6/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$signatureFor$image$1$2 */ = 0;
                              DesktopTrackLog.INSTANCE
                                 .log("Artist signature: the lookup threw " + itx.getClass().getSimpleName() + " (" + itx.getMessage() + ")");
                           }

                           var3x = var3x;
                           return Result.isFailure_impl/* $VF was: isFailure-impl */(var3x) ? null : var3x;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                     Function2 var3 = new <anonymous constructor>($completionx);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(artistName);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(endpoint);
            $continuation.L$2 = name;
            $continuation.L$3 = key;
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var32, var10001, $continuation);
            if (var10000 == var15) {
               return var15;
            }
            break;
         }
         case 1: {
            key = (String)$continuation.L$3;
            name = (String)$continuation.L$2;
            String endpoint = (String)$continuation.L$1;
            artistName = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      ImageBitmap image;
      String var34;
      String var10002;
      label66: {
         image = (ImageBitmap)var10000;
         var33 = DesktopTrackLog.INSTANCE;
         var34 = name;
         if (image != null) {
            ImageBitmap var24 = image;
            String var11 = name;
            DesktopTrackLog var10 = DesktopTrackLog.INSTANCE;
            int var28/* $VF was: $i$a$-let-DesktopArtistSignatures$signatureFor$5 */ = 0;
            String var12 = var24.getWidth() + "x" + var24.getHeight();
            var33 = var10;
            var34 = var11;
            var10002 = var12;
            if (var12 != null) {
               break label66;
            }
         }

         var10002 = "nothing";
      }

      var33.log("Artist signature: \"" + var34 + "\" -> " + var10002);
      synchronized (cache) {
         int var25/* $VF was: $i$a$-synchronized-DesktopArtistSignatures$signatureFor$6 */ = 0;
         cache.put(key, new DesktopArtistSignatures.Entry(image, 0L, 2, null));
         Unit var26 = Unit.INSTANCE;
         return image;
      }
   }

   private final ImageBitmap lookup(String endpoint, String name) {
      String var10001 = URLEncoder.encode(name, StandardCharsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10001, "encode(...)");
      String requestUrl = DesktopArtistSignaturesKt.signatureRequestUrl(endpoint, var10001);
      byte[] var10000 = this.get(requestUrl, "service");
      if (var10000 != null) {
         byte[] encoded = var10000;
         Charset var25 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         Charset $this$lookup_u24lambda_u240 = var25;
         String body = new String(encoded, $this$lookup_u24lambda_u240);
         JsonElement var13 = json.parseToJsonElement(body);
         JsonObject var26 = var13 instanceof JsonObject ? (JsonObject)var13 : null;
         if ((var13 instanceof JsonObject ? (JsonObject)var13 : null) == null) {
            DesktopArtistSignatures $this$lookup_u24lambda_u240x = this;
            int var22/* $VF was: $i$a$-run-DesktopArtistSignatures$lookup$root$1 */ = 0;
            DesktopTrackLog.INSTANCE.log("Artist signature: the link answers with something that is not an object (" + StringsKt.take(body, 120) + ")");
            return null;
         }

         JsonObject root = var26;
         if (root.get((Object)"signatures") == null && root.get((Object)"matches") != null) {
            DesktopTrackLog.INSTANCE.log("Artist signature: the link does not know \"" + name + "\"");
            return null;
         }

         String var27 = DesktopArtistSignaturesKt.pickSignatureUrl(root);
         if (var27 == null) {
            DesktopArtistSignatures $this$lookup_u24lambda_u241 = this;
            int var24/* $VF was: $i$a$-run-DesktopArtistSignatures$lookup$asset$1 */ = 0;
            DesktopTrackLog.INSTANCE.log("Artist signature: nothing in the answer for \"" + name + "\" can be drawn");
            return null;
         }

         String asset = var27;
         var10000 = this.get(asset, "asset");
         if (var10000 == null) {
            return null;
         }

         encoded = var10000;
         DesktopArtistSignatures var15 = this;

         DesktopArtistSignatures $this$lookup_u24lambda_u242;
         try {
            $this$lookup_u24lambda_u242 = var15;
            int var10/* $VF was: $i$a$-runCatching-DesktopArtistSignatures$lookup$1 */ = 0;
            $this$lookup_u24lambda_u242 = (DesktopArtistSignatures)Result.constructor_impl/* $VF was: constructor-impl */(
               ImageBitmapKt.decodeToImageBitmap(encoded)
            );
         } catch (Throwable var12) {
            $this$lookup_u24lambda_u242 = (DesktopArtistSignatures)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var12));
         }

         Object var16 = $this$lookup_u24lambda_u242;
         Throwable var29 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var16);
         if (var29 != null) {
            $this$lookup_u24lambda_u242 = var29;
            Throwable it = $this$lookup_u24lambda_u242;
            int var11/* $VF was: $i$a$-onFailure-DesktopArtistSignatures$lookup$2 */ = 0;
            DesktopTrackLog.INSTANCE.log("Artist signature: the asset is not an image BitChord can decode (" + it.getClass().getSimpleName() + ")");
         }

         var16 = var16;
         return (ImageBitmap)(Result.isFailure_impl/* $VF was: isFailure-impl */(var16) ? null : var16);
      } else {
         return null;
      }
   }

   private final byte[] get(String url, String stage) {
      DesktopArtistSignatures var4 = this;

      DesktopArtistSignatures $this$get_u24lambda_u240;
      try {
         $this$get_u24lambda_u240 = var4;
         int var6/* $VF was: $i$a$-runCatching-DesktopArtistSignatures$get$response$1 */ = 0;
         $this$get_u24lambda_u240 = (DesktopArtistSignatures)Result.constructor_impl/* $VF was: constructor-impl */(
            client.send(
               HttpRequest.newBuilder(URI.create(url))
                  .timeout(Duration.ofSeconds(15L))
                  .header("User-Agent", "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)")
                  .GET()
                  .build(),
               BodyHandlers.ofByteArray()
            )
         );
      } catch (Throwable var7) {
         $this$get_u24lambda_u240 = (DesktopArtistSignatures)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      Object var8 = $this$get_u24lambda_u240;
      Throwable var10000 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var8);
      if (var10000 == null) {
         HttpResponse response = (HttpResponse)var8;
         int var9 = response.statusCode();
         if (200 <= var9 ? var9 >= 300 : true) {
            DesktopTrackLog var15 = DesktopTrackLog.INSTANCE;
            int var10002 = response.statusCode();
            Object var10004 = response.body();
            Intrinsics.checkNotNullExpressionValue(var10004, "body(...)");
            byte[] var10 = (byte[])var10004;
            Charset var16 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            $this$get_u24lambda_u240 = var16;
            var15.log(
               "Artist signature: the "
                  + stage
                  + " answered "
                  + var10002
                  + " for "
                  + url
                  + " ("
                  + StringsKt.replace$default(StringsKt.take(new String(var10, $this$get_u24lambda_u240), 120), '\n', ' ', false, 4, null)
                  + ")"
            );
            return null;
         } else {
            return (byte[])response.body();
         }
      } else {
         Throwable it = var10000;
         int var14/* $VF was: $i$a$-getOrElse-DesktopArtistSignatures$get$response$2 */ = 0;
         DesktopTrackLog.INSTANCE
            .log("Artist signature: the " + stage + " request did not complete (" + it.getClass().getSimpleName() + ": " + it.getMessage() + ")");
         return null;
      }
   }

   private final String key(String $this$key) {
      String var10000 = Normalizer.normalize($this$key, Form.NFD);
      Intrinsics.checkNotNullExpressionValue(var10000, "normalize(...)");
      CharSequence var2 = var10000;
      Regex var3 = new Regex("\\p{M}+");
      String var4 = "";
      var2 = var3.replace(var2, var4);
      Locale var9 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      var10000 = var2.toLowerCase(var9);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      var2 = var10000;
      var3 = new Regex("[^\\p{L}\\p{N}]");
      var4 = "";
      return var3.replace(var2, var4);
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      return Unit.INSTANCE;
   }

   static {
      HttpClient var10000 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NORMAL).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      client = var10000;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopArtistSignatures$Entry;",
            "",
            "image",
            "Landroidx/compose/ui/graphics/ImageBitmap;",
            "time",
            "",
            "<init>",
            "(Landroidx/compose/ui/graphics/ImageBitmap;J)V",
            "getImage",
            "()Landroidx/compose/ui/graphics/ImageBitmap;",
            "getTime",
            "()J",
            "reusable",
            "",
            "desktopApp"
      }
   )
   private static final class Entry {
      @Nullable
      private final ImageBitmap image;
      private final long time;

      public Entry(@Nullable ImageBitmap image, long time) {
         this.image = image;
         this.time = time;
      }

      @Nullable
      public final ImageBitmap getImage() {
         return this.image;
      }

      public final long getTime() {
         return this.time;
      }

      public final boolean reusable() {
         return this.image != null || System.currentTimeMillis() - this.time < 60000L;
      }
   }
}
