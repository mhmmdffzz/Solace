package com.music.bitchord.desktop;

import java.io.ByteArrayInputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000H\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0001H\u0000\u001a(\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0013H\u0000\u001a6\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0013H\u0000\u001a\f\u0010\u0016\u001a\u00020\u0017*\u00020\u0017H\u0002\u001a*\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00012\u0018\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00150\u0003H\u0002\u001a\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0016\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u001e2\u0006\u0010!\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\"",
   d2 = {
         "normalizeForCanvasMatch",
         "",
         "splitCanvasArtists",
         "",
         "raw",
         "ARTIST_SEPARATORS",
         "Lkotlin/text/Regex;",
         "canvasMatches",
         "",
         "gotName",
         "gotArtists",
         "wantName",
         "wantArtist",
         "CANVAS_UA",
         "canvasClient",
         "Ljava/net/http/HttpClient;",
         "canvasGet",
         "url",
         "headers",
         "",
         "canvasFetch",
         "Lkotlin/Pair;",
         "fromGzip",
         "",
         "query",
         "base",
         "params",
         "canvasJson",
         "Lkotlinx/serialization/json/Json;",
         "parse",
         "Lkotlinx/serialization/json/JsonObject;",
         "body",
         "text",
         "key",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopCanvasSourcesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,720:1\n1739#2:721\n1814#2,3:722\n777#2:725\n873#2,2:726\n1739#2:728\n1814#2,3:729\n777#2:732\n873#2,2:733\n1939#2,2:735\n1960#2,3:737\n1941#2:740\n1960#2,3:744\n1#3:741\n221#4,2:742\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopCanvasSourcesKt\n*L\n46#1:721\n46#1:722,3\n47#1:725\n47#1:726,2\n63#1:728\n63#1:729,3\n63#1:732\n63#1:733,2\n65#1:735,2\n65#1:737,3\n65#1:740\n101#1:744,3\n98#1:742,2\n*E\n"
)
public final class DesktopCanvasSourcesKt {
   @NotNull
   private static final Regex ARTIST_SEPARATORS = new Regex(
      "(?:\\s*,\\s*|\\s*&\\s*|\\s+×\\s+|\\s+x\\s+|\\bfeat\\.?\\b|\\bft\\.?\\b|\\bfeaturing\\b|\\bwith\\b)", RegexOption.IGNORE_CASE
   );
   @NotNull
   public static final String CANVAS_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36";
   @NotNull
   private static final HttpClient canvasClient;
   @NotNull
   private static final Json canvasJson = JsonKt.Json$default(null, DesktopCanvasSourcesKt::canvasJson$lambda$0, 1, null);

   @NotNull
   public static final String normalizeForCanvasMatch(@NotNull String $this$normalizeForCanvasMatch) {
      Intrinsics.checkNotNullParameter($this$normalizeForCanvasMatch, "<this>");
      String var10000 = Normalizer.normalize($this$normalizeForCanvasMatch, Form.NFD);
      Intrinsics.checkNotNullExpressionValue(var10000, "normalize(...)");
      CharSequence var1 = var10000;
      Regex var2 = new Regex("\\p{M}+");
      String var3 = "";
      var1 = var2.replace(var1, var3);
      Locale var11 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      var10000 = var1.toLowerCase(var11);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      var1 = var10000;
      var2 = new Regex("[^a-z0-9 ]");
      var3 = " ";
      var1 = var2.replace(var1, var3);
      var2 = new Regex("\\s+");
      var3 = " ";
      return StringsKt.trim(var2.replace(var1, var3)).toString();
   }

   @NotNull
   public static final List<String> splitCanvasArtists(@NotNull String raw) {
      Intrinsics.checkNotNullParameter(raw, "raw");
      CharSequence $this$filter$iv = raw;
      Regex $i$f$filter = ARTIST_SEPARATORS;
      byte $this$filterTo$iv$iv = 0;
      Iterable var11 = $i$f$filter.split($this$filter$iv, $this$filterTo$iv$iv);
      int $i$f$map = 0;
      Iterable var15 = var11;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var15) {
         String it = (String)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int var9/* $VF was: $i$a$-map-DesktopCanvasSourcesKt$splitCanvasArtists$1 */ = 0;
         var10.add(normalizeForCanvasMatch(it));
      }

      var var12 = (Iterable & List)destination$iv$iv;
      int $i$f$filterx = 0;
      Iterable var16 = var12;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : var16) {
         String it = (String)element$iv$iv;
         int var22/* $VF was: $i$a$-filter-DesktopCanvasSourcesKt$splitCanvasArtists$2 */ = 0;
         if (!StringsKt.isBlank(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   public static final boolean canvasMatches(@NotNull String gotName, @NotNull List<String> gotArtists, @NotNull String wantName, @NotNull String wantArtist) {
      Intrinsics.checkNotNullParameter(gotName, "gotName");
      Intrinsics.checkNotNullParameter(gotArtists, "gotArtists");
      Intrinsics.checkNotNullParameter(wantName, "wantName");
      Intrinsics.checkNotNullParameter(wantArtist, "wantArtist");
      if (!Intrinsics.areEqual(normalizeForCanvasMatch(gotName), normalizeForCanvasMatch(wantName))) {
         return false;
      }

      List wanted = splitCanvasArtists(wantArtist);
      Iterable $this$map$iv = gotArtists;
      int $i$f$map = 0;
      Iterable $this$filterTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         String $i$f$any = (String)item$iv$iv;
         Collection var18 = destination$iv$iv;
         int var14/* $VF was: $i$a$-map-DesktopCanvasSourcesKt$canvasMatches$credited$1 */ = 0;
         var18.add(normalizeForCanvasMatch($i$f$any));
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$map = 0;
      $this$filterTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String it = (String)element$iv$iv;
         int var35/* $VF was: $i$a$-filter-DesktopCanvasSourcesKt$canvasMatches$credited$2 */ = 0;
         if (!StringsKt.isBlank(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List credited = (List)destination$iv$iv;
      if (!wanted.isEmpty() && !credited.isEmpty()) {
         $this$map$iv = wanted;
         $i$f$map = 0;
         boolean var37;
         if ($this$map$iv instanceof Collection && ((Collection)$this$map$iv).isEmpty()) {
            var37 = true;
         } else {
            Iterator var24 = $this$map$iv.iterator();

            while (true) {
               if (!var24.hasNext()) {
                  var37 = true;
                  break;
               }

               Object element$iv = var24.next();
               String want = (String)element$iv;
               int var30/* $VF was: $i$a$-all-DesktopCanvasSourcesKt$canvasMatches$1 */ = 0;
               var $this$any$iv = credited;
               int $i$f$any = 0;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var37 = false;
               } else {
                  Iterator var36 = $this$any$iv.iterator();

                  while (true) {
                     if (!var36.hasNext()) {
                        var37 = false;
                        break;
                     }

                     Object element$ivx = var36.next();
                     String it = (String)element$ivx;
                     int var17/* $VF was: $i$a$-any-DesktopCanvasSourcesKt$canvasMatches$1$1 */ = 0;
                     if (Intrinsics.areEqual(it, want)) {
                        var37 = true;
                        break;
                     }
                  }
               }

               if (!var37) {
                  var37 = false;
                  break;
               }
            }
         }

         return var37;
      } else {
         return false;
      }
   }

   @Nullable
   public static final String canvasGet(@NotNull String url, @NotNull Map<String, String> headers) {
      Intrinsics.checkNotNullParameter(url, "url");
      Intrinsics.checkNotNullParameter(headers, "headers");
      Pair var10000 = canvasFetch(url, headers);
      if (var10000 != null) {
         Pair var2 = var10000;
         Pair it = var2;
         int var4/* $VF was: $i$a$-takeIf-DesktopCanvasSourcesKt$canvasGet$1 */ = 0;
         var10000 = it.getFirst() ? var2 : null;
         if (var10000 != null) {
            return (String)var10000.getSecond();
         }
      }

      return null;
   }

   @Nullable
   public static final Pair<Boolean, String> canvasFetch(@NotNull String url, @NotNull Map<String, String> headers) {
      Intrinsics.checkNotNullParameter(url, "url");
      Intrinsics.checkNotNullParameter(headers, "headers");

      int var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */;
      try {
         var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */ = 0;
         Builder builder = HttpRequest.newBuilder(URI.create(url))
            .timeout(Duration.ofSeconds(15L))
            .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36")
            .header("Accept-Encoding", "gzip");
         Map $this$forEach$iv = headers;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry $i$f$any = element$iv;
            int var9/* $VF was: $i$a$-forEach-DesktopCanvasSourcesKt$canvasFetch$1$1 */ = 0;
            String name = (String)$i$f$any.getKey();
            String value = (String)$i$f$any.getValue();
            builder.header(name, value);
         }

         HttpResponse response = canvasClient.send(builder.GET().build(), BodyHandlers.ofByteArray());
         byte[] body = (byte[])response.body();
         List var10000 = response.headers().allValues("content-encoding");
         Intrinsics.checkNotNullExpressionValue(var10000, "allValues(...)");
         var $this$any$iv = var10000;
         int $i$f$any = 0;
         boolean var28;
         if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            var28 = false;
         } else {
            Iterator var25 = $this$any$iv.iterator();

            while (true) {
               if (!var25.hasNext()) {
                  var28 = false;
                  break;
               }

               Object element$iv = var25.next();
               String value = (String)element$iv;
               int var12/* $VF was: $i$a$-any-DesktopCanvasSourcesKt$canvasFetch$1$encoded$1 */ = 0;
               Intrinsics.checkNotNull(value);
               if (StringsKt.contains(value, "gzip", true)) {
                  var28 = true;
                  break;
               }
            }
         }

         boolean encoded = var28;
         int var20 = response.statusCode();
         Boolean var29 = 200 <= var20 ? var20 < 300 : false;
         Intrinsics.checkNotNull(body);
         String var10001;
         if (body.length == 0) {
            var10001 = null;
         } else {
            byte[] var21 = encoded ? fromGzip(body) : body;
            Intrinsics.checkNotNull(var21);
            byte[] var22 = var21;
            Charset var30 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            Charset var24 = var30;
            var10001 = new String(var22, var24);
         }

         var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
            TuplesKt.to(var29, var10001)
         );
      } catch (Throwable var13) {
         var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
            ResultKt.createFailure(var13)
         );
      }

      var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */ = var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */;
      return (Pair<Boolean, String>)(
         Result.isFailure_impl/* $VF was: isFailure-impl */(var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */)
            ? null
            : var2/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$canvasFetch$1 */
      );
   }

   private static final byte[] fromGzip(byte[] $this$fromGzip) {
      var var1 = new GZIPInputStream(new ByteArrayInputStream($this$fromGzip));
      Throwable var2 = null;

      try {
         GZIPInputStream it = var1;
         int var4/* $VF was: $i$a$-use-DesktopCanvasSourcesKt$fromGzip$1 */ = 0;
         return ByteStreamsKt.readBytes(it);
      } catch (Throwable var7) {
         var2 = var7;
         throw var7;
      } finally {
         CloseableKt.closeFinally(var1, var2);
      }
   }

   private static final String query(String base, List<Pair<String, String>> params) {
      return CollectionsKt.joinToString$default(params, "&", base + "?", null, 0, null, DesktopCanvasSourcesKt::query$lambda$0, 28, null);
   }

   private static final JsonObject parse(String body) {
      JsonObject var10000;
      if (body != null) {
         String it = body;
         int var2/* $VF was: $i$a$-let-DesktopCanvasSourcesKt$parse$1 */ = 0;

         int var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */;
         try {
            var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */ = 0;
            var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
               JsonElementKt.getJsonObject(canvasJson.parseToJsonElement(it))
            );
         } catch (Throwable var5) {
            var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
               ResultKt.createFailure(var5)
            );
         }

         var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */ = var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */;
         var10000 = (JsonObject)(
            Result.isFailure_impl/* $VF was: isFailure-impl */(var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */)
               ? null
               : var3/* $VF was: $i$a$-runCatching-DesktopCanvasSourcesKt$parse$1$1 */
         );
      } else {
         var10000 = null;
      }

      return var10000;
   }

   private static final String text(JsonObject $this$text, String key) {
      Object var2 = $this$text.get((Object)key);
      JsonPrimitive var10000 = var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null;
      if ((var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null) != null) {
         JsonPrimitive var3 = var10000;
         JsonPrimitive it = var3;
         int var5/* $VF was: $i$a$-takeUnless-DesktopCanvasSourcesKt$text$1 */ = 0;
         var10000 = !(it instanceof JsonNull) ? var3 : null;
         if ((!(it instanceof JsonNull) ? var3 : null) != null) {
            return JsonElementKt.getContentOrNull(var10000);
         }
      }

      return null;
   }

   private static final CharSequence query$lambda$0(Pair var0) {
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      String name = (String)var0.component1();
      String value = (String)var0.component2();
      return name + "=" + URLEncoder.encode(value, StandardCharsets.UTF_8);
   }

   private static final Unit canvasJson$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      return Unit.INSTANCE;
   }

   static {
      HttpClient var10000 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NORMAL).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      canvasClient = var10000;
   }
}
