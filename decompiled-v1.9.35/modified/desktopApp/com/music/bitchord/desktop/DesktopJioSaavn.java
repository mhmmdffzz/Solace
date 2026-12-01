package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.SearchResult.Track;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.cio.CIO;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.api.ClientPluginInstance;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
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
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\r2\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\f\u0010\u001f\u001a\u00020\u001b*\u00020 H\u0002J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u000eH\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J&\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00120&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopJioSaavn;",
         "",
         "<init>",
         "()V",
         "BASE_URL",
         "",
         "USER_AGENT",
         "TRACK_PREFIX",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "client",
         "Lio/ktor/client/HttpClient;",
         "search",
         "Lkotlin/Result;",
         "",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "query",
         "limit",
         "",
         "search-0E7RQCE",
         "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "stream",
         "Lcom/music/bitchord/desktop/DesktopStream;",
         "trackKey",
         "stream-gIAlu-s",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "match",
         "Lcom/music/bitchord/data/model/Song;",
         "song",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "matches",
         "toSong",
         "Lcom/music/bitchord/desktop/DesktopSaavnSong;",
         "prioritizeExplicit",
         "songs",
         "decryptUrl",
         "encrypted",
         "bestUrl",
         "Lkotlin/Pair;",
         "url",
         "supports320",
         "",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopJioSaavn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopJioSaavn.kt\ncom/music/bitchord/desktop/DesktopJioSaavn\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n599#2:231\n381#2:232\n600#2,3:233\n205#2,2:236\n43#2:238\n599#2:248\n381#2:249\n600#2,3:250\n205#2,2:253\n43#2:255\n222#3:239\n1739#4:240\n1814#4,3:241\n1739#4:244\n1814#4,3:245\n296#4,2:256\n1795#4,10:259\n2068#4:269\n2069#4:271\n1805#4:272\n1233#4:273\n1#5:258\n1#5:270\n*S KotlinDebug\n*F\n+ 1 DesktopJioSaavn.kt\ncom/music/bitchord/desktop/DesktopJioSaavn\n*L\n78#1:231\n78#1:232\n78#1:233,3\n78#1:236,2\n78#1:238\n103#1:248\n103#1:249\n103#1:250,3\n103#1:253,2\n103#1:255\n95#1:239\n96#1:240\n96#1:241,3\n97#1:244\n97#1:245,3\n119#1:256,2\n143#1:259,10\n143#1:269\n143#1:271\n143#1:272\n166#1:273\n143#1:270\n*E\n"
)
public final class DesktopJioSaavn {
   @NotNull
   public static final DesktopJioSaavn INSTANCE = new DesktopJioSaavn();
   @NotNull
   private static final String BASE_URL = "https://www.jiosaavn.com/api.php";
   @NotNull
   private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36";
   @NotNull
   private static final String TRACK_PREFIX = "jiosaavn:";
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopJioSaavn::json$lambda$0, 1, null);
   @NotNull
   private static final HttpClient client = HttpClientKt.HttpClient(CIO.INSTANCE, DesktopJioSaavn::client$lambda$0);
   public static final int $stable = 8;

   private DesktopJioSaavn() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object search_0E7RQCE/* $VF was: search-0E7RQCE */(
      @NotNull String query, int limit, @NotNull Continuation<? super Result<? extends List<? extends SearchResult>>> $completion
   ) {
      Continuation $continuation;
      label83: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label83;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            int I$4;
            int I$5;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopJioSaavn.this.search_0E7RQCE/* $VF was: search-0E7RQCE */(null, 0, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      DesktopJioSaavn $this$search_0E7RQCE_u24lambda_u240;
      Json $this$map$iv;
      Object var10000;
      label86: {
         Object $result = $continuation.result;
         Object var27 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DesktopJioSaavn var4 = this;

               try {
                  $this$search_0E7RQCE_u24lambda_u240 = var4;
                  var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */ = 0;
                  HttpClient var36 = client;
                  String var39 = "https://www.jiosaavn.com/api.php";
                  Continuation $completion$iv = $continuation;
                  int $i$f$get = 0;
                  HttpClient $this$get$iv$iv = var36;
                  int $i$f$getx = 0;
                  HttpClient var58 = $this$get$iv$iv;
                  HttpRequestBuilder var61 = new HttpRequestBuilder();
                  HttpRequestBuilder $this$get_u24lambda_u240$iv = var61;
                  int var16/* $VF was: $i$a$-get-BuildersKt$get$5$iv */ = 0;
                  HttpRequestKt.url($this$get_u24lambda_u240$iv, var39);
                  HttpRequestBuilder $this$search_0E7RQCE_u24lambda_u240_u240 = $this$get_u24lambda_u240$iv;
                  int var18/* $VF was: $i$a$-get-DesktopJioSaavn$search$2$response$1 */ = 0;
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "__call", "search.getResults");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "_format", "json");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "_marker", "0");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "api_version", "4");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "ctx", "android");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "q", StringsKt.trim(query).toString());
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "p", "1");
                  UtilsKt.parameter($this$search_0E7RQCE_u24lambda_u240_u240, "n", Boxing.boxInt(limit));
                  UtilsKt.header($this$search_0E7RQCE_u24lambda_u240_u240, "Accept", "application/json");
                  UtilsKt.header($this$search_0E7RQCE_u24lambda_u240_u240, "Accept-Language", "en-IN,en;q=0.9");
                  UtilsKt.header(
                     $this$search_0E7RQCE_u24lambda_u240_u240,
                     "User-Agent",
                     "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36"
                  );
                  UtilsKt.header($this$search_0E7RQCE_u24lambda_u240_u240, "Cookie", "explicit_content=1");
                  var61 = var61;
                  int $i$f$getxx = 0;
                  var61.setMethod(HttpMethod.Get);
                  HttpClient var70 = var58;
                  HttpRequestBuilder builder$iv$iv$iv$iv = var61;
                  int $i$f$request = 0;
                  HttpStatement var76 = new HttpStatement(builder$iv$iv$iv$iv, var70);
                  $continuation.L$0 = SpillingKt.nullOutSpilledVariable(query);
                  $continuation.L$1 = $this$search_0E7RQCE_u24lambda_u240;
                  $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var36);
                  $continuation.L$3 = SpillingKt.nullOutSpilledVariable(var39);
                  $continuation.L$4 = SpillingKt.nullOutSpilledVariable($completion$iv);
                  $continuation.L$5 = SpillingKt.nullOutSpilledVariable($this$get$iv$iv);
                  $continuation.L$6 = SpillingKt.nullOutSpilledVariable(var58);
                  $continuation.L$7 = SpillingKt.nullOutSpilledVariable(var61);
                  $continuation.L$8 = SpillingKt.nullOutSpilledVariable(var70);
                  $continuation.L$9 = SpillingKt.nullOutSpilledVariable(builder$iv$iv$iv$iv);
                  $continuation.I$0 = limit;
                  $continuation.I$1 = var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */;
                  $continuation.I$2 = $i$f$get;
                  $continuation.I$3 = $i$f$getx;
                  $continuation.I$4 = $i$f$getxx;
                  $continuation.I$5 = $i$f$request;
                  $continuation.label = 1;
                  var10000 = var76.execute($completion$iv);
               } catch (Throwable var29) {
                  return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var29));
               }

               if (var10000 == var27) {
                  return var27;
               }
               break;
            case 1:
               int $i$f$request = $continuation.I$5;
               int $i$f$get = $continuation.I$4;
               int $i$f$getx = $continuation.I$3;
               int $i$f$getxx = $continuation.I$2;
               var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */ = $continuation.I$1;
               limit = $continuation.I$0;
               HttpRequestBuilder builder$iv$iv$iv$iv = (HttpRequestBuilder)$continuation.L$9;
               HttpClient $this$request$iv$iv$iv$iv = (HttpClient)$continuation.L$8;
               HttpRequestBuilder builder$iv$iv$iv = (HttpRequestBuilder)$continuation.L$7;
               HttpClient $this$get$iv$iv$iv = (HttpClient)$continuation.L$6;
               HttpClient $this$get$iv$iv = (HttpClient)$continuation.L$5;
               Continuation $completion$iv = (<unrepresentable>)$continuation.L$4;
               String urlString$iv = (String)$continuation.L$3;
               HttpClient $this$get$iv = (HttpClient)$continuation.L$2;
               $this$search_0E7RQCE_u24lambda_u240 = (DesktopJioSaavn)$continuation.L$1;
               query = (String)$continuation.L$0;

               try {
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               } catch (Throwable var30) {
                  return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var30));
               }
            case 2:
               var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */ = $continuation.I$1;
               limit = $continuation.I$0;
               HttpResponse response = (HttpResponse)$continuation.L$3;
               $this$map$iv = (Json)$continuation.L$2;
               $this$search_0E7RQCE_u24lambda_u240 = (DesktopJioSaavn)$continuation.L$1;
               query = (String)$continuation.L$0;

               try {
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label86;
               } catch (Throwable var31) {
                  return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var31));
               }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            HttpResponse response = (HttpResponse)var10000;
            if (!Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
               int var42/* $VF was: $i$a$-check-DesktopJioSaavn$search$2$1 */ = 0;
               String var43 = "JioSaavn returned HTTP " + response.getStatus().getValue();
               throw new IllegalStateException(var43.toString());
            }

            $this$map$iv = json;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(query);
            $continuation.L$1 = $this$search_0E7RQCE_u24lambda_u240;
            $continuation.L$2 = $this$map$iv;
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable(response);
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.L$7 = null;
            $continuation.L$8 = null;
            $continuation.L$9 = null;
            $continuation.I$0 = limit;
            $continuation.I$1 = var35/* $VF was: $i$a$-runCatching-DesktopJioSaavn$search$2 */;
            $continuation.label = 2;
            var10000 = HttpResponseKt.bodyAsText$default(response, null, $continuation, 1, null);
         } catch (Throwable var32) {
            return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var32));
         }

         if (var10000 == var27) {
            return var27;
         }
      }

      try {
         String string$iv = (String)var10000;
         int $i$f$decodeFromString = 0;
         $this$map$iv.getSerializersModule();
         DesktopSaavnSearchResponse payload = $this$map$iv.decodeFromString(DesktopSaavnSearchResponse.Companion.serializer(), string$iv);
         Iterable $this$map$ivx = CollectionsKt.take($this$search_0E7RQCE_u24lambda_u240.prioritizeExplicit(payload.getResults()), limit);
         int $i$f$map = 0;
         Iterable var50 = $this$map$ivx;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : var50) {
            DesktopSaavnSong var65 = (DesktopSaavnSong)item$iv$iv;
            Collection var24 = destination$iv$iv;
            int var67/* $VF was: $i$a$-map-DesktopJioSaavn$search$2$2 */ = 0;
            var24.add($this$search_0E7RQCE_u24lambda_u240.toSong(var65));
         }

         var var41 = (Iterable & List)destination$iv$iv;
         int $i$f$mapx = 0;
         Iterable var51 = var41;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var41, 10));
         $i$f$mapTo = 0;

         for (Object item$iv$iv : var51) {
            Song var66 = (Song)item$iv$iv;
            Collection var74 = destination$iv$iv;
            int var68/* $VF was: $i$a$-map-DesktopJioSaavn$search$2$3 */ = 0;
            var74.add(new Track(var66));
         }

         var34 = Result.constructor_impl/* $VF was: constructor-impl */((List)destination$iv$iv);
      } catch (Throwable var28) {
         var34 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var28));
      }

      return var34;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object stream_gIAlu_s/* $VF was: stream-gIAlu-s */(@NotNull String trackKey, @NotNull Continuation<? super Result<DesktopStream>> $completion) {
      Continuation $continuation;
      label131: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label131;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            Object L$10;
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            int I$4;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopJioSaavn.this.stream_gIAlu_s/* $VF was: stream-gIAlu-s */(null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      List var76;
      label149: {
         DesktopJioSaavn $this$stream_gIAlu_s_u24lambda_u240;
         Json var24;
         label135: {
            Object $result = $continuation.result;
            Object var27 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */;
            String trackId;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DesktopJioSaavn var3 = this;

                  try {
                     $this$stream_gIAlu_s_u24lambda_u240 = var3;
                     var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */ = 0;
                     trackId = StringsKt.removePrefix(trackKey, "jiosaavn:");
                     if (StringsKt.isBlank(trackId)) {
                        var76 = null;
                        break label149;
                     }

                     HttpClient var38 = client;
                     String var40 = "https://www.jiosaavn.com/api.php";
                     Continuation $completion$iv = $continuation;
                     int $i$f$get = 0;
                     HttpClient $this$get$iv$iv = var38;
                     int $i$f$getx = 0;
                     HttpClient var55 = $this$get$iv$iv;
                     HttpRequestBuilder var58 = new HttpRequestBuilder();
                     HttpRequestBuilder $this$get_u24lambda_u240$iv = var58;
                     int var16/* $VF was: $i$a$-get-BuildersKt$get$5$iv */ = 0;
                     HttpRequestKt.url($this$get_u24lambda_u240$iv, var40);
                     HttpRequestBuilder $this$stream_gIAlu_s_u24lambda_u240_u240 = $this$get_u24lambda_u240$iv;
                     int var18/* $VF was: $i$a$-get-DesktopJioSaavn$stream$2$response$1 */ = 0;
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "__call", "song.getDetails");
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "_format", "json");
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "_marker", "0");
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "api_version", "4");
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "ctx", "android");
                     UtilsKt.parameter($this$stream_gIAlu_s_u24lambda_u240_u240, "pids", trackId);
                     UtilsKt.header($this$stream_gIAlu_s_u24lambda_u240_u240, "Accept", "application/json");
                     UtilsKt.header(
                        $this$stream_gIAlu_s_u24lambda_u240_u240,
                        "User-Agent",
                        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36"
                     );
                     UtilsKt.header($this$stream_gIAlu_s_u24lambda_u240_u240, "Cookie", "explicit_content=1");
                     var58 = var58;
                     int $i$f$getxx = 0;
                     var58.setMethod(HttpMethod.Get);
                     HttpClient var66 = var55;
                     HttpRequestBuilder builder$iv$iv$iv$iv = var58;
                     int $i$f$request = 0;
                     HttpStatement var71 = new HttpStatement(builder$iv$iv$iv$iv, var66);
                     $continuation.L$0 = SpillingKt.nullOutSpilledVariable(trackKey);
                     $continuation.L$1 = $this$stream_gIAlu_s_u24lambda_u240;
                     $continuation.L$2 = SpillingKt.nullOutSpilledVariable(trackId);
                     $continuation.L$3 = SpillingKt.nullOutSpilledVariable(var38);
                     $continuation.L$4 = SpillingKt.nullOutSpilledVariable(var40);
                     $continuation.L$5 = SpillingKt.nullOutSpilledVariable($completion$iv);
                     $continuation.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv$iv);
                     $continuation.L$7 = SpillingKt.nullOutSpilledVariable(var55);
                     $continuation.L$8 = SpillingKt.nullOutSpilledVariable(var58);
                     $continuation.L$9 = SpillingKt.nullOutSpilledVariable(var66);
                     $continuation.L$10 = SpillingKt.nullOutSpilledVariable(builder$iv$iv$iv$iv);
                     $continuation.I$0 = var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */;
                     $continuation.I$1 = $i$f$get;
                     $continuation.I$2 = $i$f$getx;
                     $continuation.I$3 = $i$f$getxx;
                     $continuation.I$4 = $i$f$request;
                     $continuation.label = 1;
                     var76 = (HttpResponse)var71.execute($completion$iv);
                  } catch (Throwable var33) {
                     return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var33));
                  }

                  if (var76 == var27) {
                     return var27;
                  }
                  break;
               case 1:
                  int $i$f$request = $continuation.I$4;
                  int $i$f$get = $continuation.I$3;
                  int $i$f$getx = $continuation.I$2;
                  int $i$f$getxx = $continuation.I$1;
                  var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */ = $continuation.I$0;
                  HttpRequestBuilder builder$iv$iv$iv$iv = (HttpRequestBuilder)$continuation.L$10;
                  HttpClient $this$request$iv$iv$iv$iv = (HttpClient)$continuation.L$9;
                  HttpRequestBuilder builder$iv$iv$iv = (HttpRequestBuilder)$continuation.L$8;
                  HttpClient $this$get$iv$iv$iv = (HttpClient)$continuation.L$7;
                  HttpClient $this$get$iv$iv = (HttpClient)$continuation.L$6;
                  Continuation $completion$iv = (<unrepresentable>)$continuation.L$5;
                  String urlString$iv = (String)$continuation.L$4;
                  HttpClient $this$get$iv = (HttpClient)$continuation.L$3;
                  trackId = (String)$continuation.L$2;
                  $this$stream_gIAlu_s_u24lambda_u240 = (DesktopJioSaavn)$continuation.L$1;
                  trackKey = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                     var76 = (HttpResponse)$result;
                     break;
                  } catch (Throwable var29) {
                     return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var29));
                  }
               case 2:
                  var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */ = $continuation.I$0;
                  var24 = (Json)$continuation.L$4;
                  HttpResponse response = (HttpResponse)$continuation.L$3;
                  trackId = (String)$continuation.L$2;
                  $this$stream_gIAlu_s_u24lambda_u240 = (DesktopJioSaavn)$continuation.L$1;
                  trackKey = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                     var76 = (String)$result;
                     break label135;
                  } catch (Throwable var30) {
                     return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var30));
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               HttpResponse response = var76;
               if (!Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                  int var42/* $VF was: $i$a$-check-DesktopJioSaavn$stream$2$1 */ = 0;
                  String var43 = "JioSaavn returned HTTP " + response.getStatus().getValue();
                  throw new IllegalStateException(var43.toString());
               }

               var24 = json;
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(trackKey);
               $continuation.L$1 = $this$stream_gIAlu_s_u24lambda_u240;
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(trackId);
               $continuation.L$3 = SpillingKt.nullOutSpilledVariable(response);
               $continuation.L$4 = var24;
               $continuation.L$5 = null;
               $continuation.L$6 = null;
               $continuation.L$7 = null;
               $continuation.L$8 = null;
               $continuation.L$9 = null;
               $continuation.L$10 = null;
               $continuation.I$0 = var36/* $VF was: $i$a$-runCatching-DesktopJioSaavn$stream$2 */;
               $continuation.label = 2;
               var76 = (String)HttpResponseKt.bodyAsText$default(response, null, $continuation, 1, null);
            } catch (Throwable var32) {
               return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var32));
            }

            if (var76 == var27) {
               return var27;
            }
         }

         try {
            JsonElement var45 = var24.parseToJsonElement(var76);
            var76 = var45 instanceof JsonObject ? (JsonObject)var45 : null;
            if ((var45 instanceof JsonObject ? (JsonObject)var45 : null) == null) {
               var76 = null;
            } else {
               label139: {
                  label138: {
                     JsonObject root = var76;
                     Object var48 = root.get((Object)"songs");
                     var76 = var48 instanceof JsonArray ? (JsonArray)var48 : null;
                     if ((var48 instanceof JsonArray ? (JsonArray)var48 : null) != null) {
                        var76 = CollectionsKt.firstOrNull(var76);
                        if (var76 != null) {
                           break label138;
                        }
                     }

                     Iterable $this$firstOrNull$iv = root.values();
                     int $i$f$firstOrNull = 0;
                     Iterator var60 = $this$firstOrNull$iv.iterator();

                     while (true) {
                        if (!var60.hasNext()) {
                           var76 = null;
                           break;
                        }

                        Object element$iv = var60.next();
                        JsonElement it = (JsonElement)element$iv;
                        int var64/* $VF was: $i$a$-firstOrNull-DesktopJioSaavn$stream$2$song$1 */ = 0;
                        if (it instanceof JsonObject) {
                           var76 = (JsonElement)element$iv;
                           break;
                        }
                     }

                     var76 = var76;
                     if (var76 == null) {
                        var76 = null;
                        break label139;
                     }
                  }

                  JsonElement song = var76;
                  DesktopSaavnSong raw = json.decodeFromJsonElement(DesktopSaavnSong.Companion.serializer(), song);
                  String var54 = $this$stream_gIAlu_s_u24lambda_u240.decryptUrl(raw.getMoreInfo().getEncryptedMediaUrl());
                  String p0 = var54;
                  int var61/* $VF was: $i$a$-takeIf-DesktopJioSaavn$stream$2$url$1 */ = 0;
                  String var77 = !StringsKt.isBlank(p0) ? var54 : null;
                  if (var77 == null) {
                     var76 = null;
                  } else {
                     String url = var77;
                     Pair rewritten = $this$stream_gIAlu_s_u24lambda_u240.bestUrl(url, raw.getMoreInfo().getSupports320());
                     var76 = new DesktopStream(
                        (String)rewritten.getFirst(),
                        new DesktopStreamFormat("mp4", (Integer)rewritten.getSecond(), null, null, null, 28, null),
                        null,
                        "jiosaavn",
                        false,
                        null,
                        null,
                        false,
                        244,
                        null
                     );
                  }
               }
            }
         } catch (Throwable var31) {
            return Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var31));
         }
      }

      Object var35;
      try {
         var35 = Result.constructor_impl/* $VF was: constructor-impl */(var76);
      } catch (Throwable var28) {
         var35 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var28));
      }

      return var35;
   }

   @Nullable
   public final Object match(@NotNull Song song, @NotNull Continuation<? super Song> $completion) {
      Continuation $continuation;
      label20: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopJioSaavn.this.match(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(song);
            $continuation.label = 1;
            var10000 = this.matches(song, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            song = (Song)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return CollectionsKt.firstOrNull((List)var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object matches(@NotNull Song song, @NotNull Continuation<? super List<Song>> $completion) {
      Continuation $continuation;
      label100: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label100;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopJioSaavn.this.matches(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var23 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator var3;
      Collection destination$iv$iv;
      Iterator var13;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            if (StringsKt.isBlank(song.getTitle()) || song.isVideo()) {
               return CollectionsKt.emptyList();
            }

            var3 = DesktopTrackMatcher.INSTANCE.queries(song).iterator();
            if (!var3.hasNext()) {
               return CollectionsKt.emptyList();
            }

            String query = (String)var3.next();
            $continuation.L$0 = song;
            $continuation.L$1 = var3;
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(query);
            $continuation.label = 1;
            Object var10000 = this.search_0E7RQCE/* $VF was: search-0E7RQCE */(query, 25, $continuation);
            if (var10000 == var23) {
               return var23;
            }

            Iterable var27 = (Iterable)var10000;
            List var32 = CollectionsKt.emptyList();
            var27 = Result.isFailure_impl/* $VF was: isFailure-impl */(var27) ? var32 : var27;
            int $i$f$mapNotNull = 0;
            Iterable var37 = var27;
            destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = var37;
            int $i$f$forEach = 0;
            var13 = $this$forEach$iv$iv$iv.iterator();
            break;
         }
         case 1: {
            String query = (String)$continuation.L$2;
            var3 = (Iterator)$continuation.L$1;
            song = (Song)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            Iterable $this$mapNotNull$iv = (Iterable)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            List $i$f$mapNotNull = CollectionsKt.emptyList();
            $this$mapNotNull$iv = Result.isFailure_impl/* $VF was: isFailure-impl */($this$mapNotNull$iv) ? $i$f$mapNotNull : $this$mapNotNull$iv;
            boolean var31 = false;
            Iterable it = $this$mapNotNull$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            Iterable $this$forEach$iv$iv$iv = it;
            boolean $i$f$forEach = false;
            var13 = $this$forEach$iv$iv$iv.iterator();
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (true) {
         while (!var13.hasNext()) {
            List candidates = (List)destination$iv$iv;
            Collection var34 = DesktopTrackMatcher.INSTANCE.ranked(candidates, song);
            Collection var48;
            if (var34.isEmpty()) {
               int var38/* $VF was: $i$a$-ifEmpty-DesktopJioSaavn$matches$2 */ = 0;
               var48 = null;
            } else {
               var48 = var34;
            }

            var48 = var48;
            if (var48 != null) {
               List it = var48;
               int var41/* $VF was: $i$a$-let-DesktopJioSaavn$matches$3 */ = 0;
               return it;
            }

            if (!var3.hasNext()) {
               return CollectionsKt.emptyList();
            }

            String var25 = (String)var3.next();
            $continuation.L$0 = song;
            $continuation.L$1 = var3;
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var25);
            $continuation.label = 1;
            Object var50 = this.search_0E7RQCE/* $VF was: search-0E7RQCE */(var25, 25, $continuation);
            if (var50 == var23) {
               return var23;
            }

            Iterable var29 = (Iterable)var50;
            List var35 = CollectionsKt.emptyList();
            var29 = Result.isFailure_impl/* $VF was: isFailure-impl */(var29) ? var35 : var29;
            boolean var36 = false;
            Iterable var39 = var29;
            destination$iv$iv = new ArrayList();
            boolean var43 = false;
            Iterable var45 = var39;
            boolean var47 = false;
            var13 = var45.iterator();
         }

         Object element$iv$iv$iv = var13.next();
         Object element$iv$iv = element$iv$iv$iv;
         int var16/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         SearchResult it = (SearchResult)element$iv$iv;
         int var18/* $VF was: $i$a$-mapNotNull-DesktopJioSaavn$matches$candidates$1 */ = 0;
         Song var51 = (it instanceof Track ? (Track)it : null) != null ? (it instanceof Track ? (Track)it : null).getSong() : null;
         if (var51 != null) {
            Object it$iv$iv = var51;
            int var20/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }
   }

   private final Song toSong(DesktopSaavnSong $this$toSong) {
      String var2 = "jiosaavn:" + $this$toSong.getId();
      String var3 = $this$toSong.getTitle();
      String var5 = CollectionsKt.joinToString$default(
         $this$toSong.getMoreInfo().getArtistMap().getPrimaryArtists(), ", ", null, null, 0, null, DesktopJioSaavn::toSong$lambda$0, 30, null
      );
      CharSequence var10000;
      if (StringsKt.isBlank(var5)) {
         int var6/* $VF was: $i$a$-ifBlank-DesktopJioSaavn$toSong$2 */ = 0;
         var10000 = "Unknown Artist";
      } else {
         var10000 = var5;
      }

      String var4 = var10000;
      String var13 = $this$toSong.getMoreInfo().getAlbum();
      if (StringsKt.isBlank(var13)) {
         int var7/* $VF was: $i$a$-ifBlank-DesktopJioSaavn$toSong$3 */ = 0;
         var10000 = null;
      } else {
         var10000 = var13;
      }

      var5 = (String)var10000;
      String var15 = $this$toSong.getImage();
      Regex var8 = new Regex("150x150|50x50");
      String var9 = "500x500";
      var15 = var8.replace(var15, var9);
      var8 = new Regex("^http://");
      var9 = "https://";
      var13 = var8.replace(var15, var9);
      Integer var22 = StringsKt.toIntOrNull($this$toSong.getMoreInfo().getDuration());
      if (var22 != null) {
         int seconds = var22.intValue();
         int var11/* $VF was: $i$a$-let-DesktopJioSaavn$toSong$4 */ = 0;
         var10000 = seconds / 60 + ":" + StringsKt.padStart(String.valueOf(seconds % 60), 2, '0');
      } else {
         var10000 = null;
      }

      var15 = var10000;
      boolean var19 = $this$toSong.isExplicit();
      return new Song(
         var2,
         var3,
         var4,
         var13,
         var15,
         null,
         null,
         null,
         var5,
         false,
         false,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         "HIGH",
         var19,
         null,
         null,
         null,
         30408416,
         null
      );
   }

   private final List<DesktopSaavnSong> prioritizeExplicit(List<DesktopSaavnSong> songs) {
      Iterable $this$sortedByDescending$iv = songs;
      int $i$f$sortedByDescending = 0;
      return CollectionsKt.sortedWith($this$sortedByDescending$iv, new DesktopJioSaavn$prioritizeExplicit$$inlined$sortedByDescending$1<>());
   }

   private final String decryptUrl(String encrypted) {
      DesktopJioSaavn var2 = this;

      DesktopJioSaavn $this$decryptUrl_u24lambda_u240;
      try {
         $this$decryptUrl_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopJioSaavn$decryptUrl$1 */ = 0;
         if (StringsKt.isBlank(encrypted)) {
            return "";
         }

         Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
         byte[] var10004 = "38346591".getBytes(Charsets.UTF_8);
         Intrinsics.checkNotNullExpressionValue(var10004, "getBytes(...)");
         cipher.init(2, new SecretKeySpec(var10004, "DES"));
         byte[] var10000 = cipher.doFinal(Base64.getDecoder().decode(encrypted));
         Intrinsics.checkNotNullExpressionValue(var10000, "doFinal(...)");
         byte[] var6 = var10000;
         Charset var7 = Charsets.UTF_8;
         $this$decryptUrl_u24lambda_u240 = (DesktopJioSaavn)Result.constructor_impl/* $VF was: constructor-impl */(
            StringsKt.trim(new String(var6, var7)).toString()
         );
      } catch (Throwable var8) {
         $this$decryptUrl_u24lambda_u240 = (DesktopJioSaavn)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
      }

      Object var9 = $this$decryptUrl_u24lambda_u240;
      $this$decryptUrl_u24lambda_u240 = "";
      return (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var9) ? $this$decryptUrl_u24lambda_u240 : var9);
   }

   private final Pair<String, Integer> bestUrl(String url, boolean supports320) {
      MatchResult var10000 = Regex.find$default(new Regex("_(48|96|160|320)\\.(mp4|aac|mp3)$"), url, 0, 2, null);
      if (var10000 == null) {
         return TuplesKt.to(url, supports320 ? 320 : null);
      }

      MatchResult suffix = var10000;
      Integer offered = StringsKt.toIntOrNull(suffix.getGroupValues().get(1));
      Pair var8;
      if (supports320) {
         String var5 = url;
         IntRange var6 = suffix.getRange();
         CharSequence var7 = "_320." + suffix.getGroupValues().get(2);
         var8 = TuplesKt.to(StringsKt.replaceRange(var5, var6, var7).toString(), 320);
      } else {
         var8 = TuplesKt.to(url, offered);
      }

      return var8;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      $this$Json.setExplicitNulls(false);
      return Unit.INSTANCE;
   }

   private static final Unit client$lambda$0$0(ContentNegotiationConfig $this$install) {
      Intrinsics.checkNotNullParameter($this$install, "$this$install");
      JsonSupportKt.json$default($this$install, json, null, 2, null);
      return Unit.INSTANCE;
   }

   private static final Unit client$lambda$0(HttpClientConfig $this$HttpClient) {
      Intrinsics.checkNotNullParameter($this$HttpClient, "$this$HttpClient");
      $this$HttpClient.install(
         (HttpClientPlugin<? extends ContentNegotiationConfig, ClientPluginInstance<ContentNegotiationConfig>>)ContentNegotiationKt.getContentNegotiation(),
         DesktopJioSaavn::client$lambda$0$0
      );
      return Unit.INSTANCE;
   }

   private static final CharSequence toSong$lambda$0(DesktopSaavnArtist it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getName();
   }
}
