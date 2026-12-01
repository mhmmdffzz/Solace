package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017H\u0002J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\"J0\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 \u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006-",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSpotifyToken;",
         "",
         "<init>",
         "()V",
         "TOKEN_URL",
         "",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "_state",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/music/bitchord/desktop/DesktopCanvasTokenState;",
         "state",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getState",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "cachedAccessToken",
         "accessTokenExpiresAtMs",
         "",
         "cachedClientId",
         "cachedClientToken",
         "clientTokenExpiresAtMs",
         "retryAfterMs",
         "session",
         "Lkotlin/Pair;",
         "cookie",
         "setCookie",
         "",
         "value",
         "accessToken",
         "clientToken",
         "totp",
         "secret",
         "",
         "epochSeconds",
         "totp$desktopApp",
         "mint",
         "entry",
         "",
         "TOTP_SECRETS",
         "",
         "getTOTP_SECRETS$desktopApp",
         "()Ljava/util/Map;",
         "RETRY_MS",
         "MAX_LOGGED_BODY",
         "KEY_SPDC",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSpotifyCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyToken\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,599:1\n1#2:600\n29#3,3:601\n12866#4:604\n12991#4,4:605\n*S KotlinDebug\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyToken\n*L\n425#1:601,3\n485#1:604\n485#1:605,4\n*E\n"
)
public final class DesktopSpotifyToken {
   @NotNull
   public static final DesktopSpotifyToken INSTANCE = new DesktopSpotifyToken();
   @NotNull
   private static final String TOKEN_URL = "https://open.spotify.com/api/token";
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopSpotifyToken::json$lambda$0, 1, null);
   @NotNull
   private static final MutableStateFlow<DesktopCanvasTokenState> _state = StateFlowKt.MutableStateFlow(DesktopCanvasTokenState.UNTESTED);
   @NotNull
   private static final StateFlow<DesktopCanvasTokenState> state = _state;
   @Nullable
   private static volatile String cachedAccessToken;
   private static volatile long accessTokenExpiresAtMs;
   @Nullable
   private static volatile String cachedClientId;
   @Nullable
   private static volatile String cachedClientToken;
   private static volatile long clientTokenExpiresAtMs;
   private static volatile long retryAfterMs;
   @Nullable
   private static volatile Pair<String, String> session;
   @NotNull
   private static final Map<Integer, int[]> TOTP_SECRETS;
   private static final long RETRY_MS = 1800000L;
   private static final int MAX_LOGGED_BODY = 220;
   @NotNull
   public static final String KEY_SPDC = "spotify_spdc_token";
   public static final int $stable = 8;

   private DesktopSpotifyToken() {
   }

   @NotNull
   public final StateFlow<DesktopCanvasTokenState> getState() {
      return state;
   }

   @NotNull
   public final String cookie() {
      return StringsKt.trim(DesktopPersistence.string$default(new DesktopPersistence(), "spotify_spdc_token", null, 2, null)).toString();
   }

   public final void setCookie(@NotNull String value) {
      Intrinsics.checkNotNullParameter(value, "value");
      new DesktopPersistence().saveString("spotify_spdc_token", StringsKt.trim(value).toString());
      cachedAccessToken = null;
      accessTokenExpiresAtMs = 0L;
      retryAfterMs = 0L;
      _state.setValue(DesktopCanvasTokenState.UNTESTED);
   }

   @Nullable
   public final synchronized String accessToken() {
      var now = this.cookie();
      if (StringsKt.isBlank(now)) {
         int var3/* $VF was: $i$a$-ifBlank-DesktopSpotifyToken$accessToken$cookie$1 */ = 0;
         return null;
      }

      String cookie = now;
      long nowx = System.currentTimeMillis();
      if (cachedAccessToken != null) {
         String it = cachedAccessToken;
         int var7/* $VF was: $i$a$-let-DesktopSpotifyToken$accessToken$1 */ = 0;
         if (nowx < accessTokenExpiresAtMs - 30000) {
            return it;
         }
      }

      if (nowx < retryAfterMs) {
         return null;
      }

      Iterable var18 = TOTP_SECRETS.entrySet();
      Iterator var8 = var18.iterator();
      Object var10000;
      if (!var8.hasNext()) {
         var10000 = null;
      } else {
         Object it = var8.next();
         if (!var8.hasNext()) {
            var10000 = (Entry)it;
         } else {
            Entry itx = (Entry)it;
            int var11/* $VF was: $i$a$-maxByOrNull-DesktopSpotifyToken$accessToken$entry$1 */ = 0;
            int var26 = ((Number)itx.getKey()).intValue();

            do {
               Object var29 = var8.next();
               Entry itxx = (Entry)var29;
               int var13/* $VF was: $i$a$-maxByOrNull-DesktopSpotifyToken$accessToken$entry$1x */ = 0;
               int var33 = ((Number)itxx.getKey()).intValue();
               if (var26 < var33) {
                  it = var29;
                  var26 = var33;
               }
            } while (var8.hasNext());

            var10000 = (Entry)it;
         }
      }

      var10000 = var10000;
      Pair var37;
      if (var10000 != null) {
         Entry it = var10000;
         int var21/* $VF was: $i$a$-let-DesktopSpotifyToken$accessToken$entry$2 */ = 0;
         var37 = TuplesKt.to(it.getKey(), it.getValue());
      } else {
         var37 = null;
      }

      Pair entry = var37;
      String body = this.mint(cookie, entry, nowx / 1000);
      if (body != null ? StringsKt.contains$default(body, "totpVerExpired", false, 2, null) : false) {
         DesktopTrackLog.INSTANCE.log("canvas: Spotify has retired this build's TOTP version; reading the web player's own");
         Pair var38 = DesktopSpotifyTotp.INSTANCE.entry();
         if (var38 == null) {
            var38 = entry;
         }

         entry = var38;
         body = this.mint(cookie, entry, System.currentTimeMillis() / 1000);
      }

      JsonObject var39;
      if (body != null) {
         String it = body;
         int var27/* $VF was: $i$a$-let-DesktopSpotifyToken$accessToken$root$1 */ = 0;
         DesktopSpotifyToken $this$accessToken_u24lambda_u244_u240 = INSTANCE;

         Object var34;
         try {
            int var35/* $VF was: $i$a$-runCatching-DesktopSpotifyToken$accessToken$root$1$1 */ = 0;
            var34 = Result.constructor_impl/* $VF was: constructor-impl */(JsonElementKt.getJsonObject(json.parseToJsonElement(it)));
         } catch (Throwable var14) {
            var34 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var14));
         }

         Object var31 = var34;
         var39 = (JsonObject)(Result.isFailure_impl/* $VF was: isFailure-impl */(var31) ? null : var31);
      } else {
         var39 = null;
      }

      JsonObject root;
      label113: {
         root = var39;
         if (root != null) {
            JsonElement var40 = (JsonElement)root.get((Object)"accessToken");
            if (var40 != null) {
               JsonPrimitive var41 = JsonElementKt.getJsonPrimitive(var40);
               if (var41 != null) {
                  var42 = JsonElementKt.getContentOrNull(var41);
                  break label113;
               }
            }
         }

         var42 = null;
      }

      String token = var42;
      CharSequence var22 = token;
      if (var22 == null || StringsKt.isBlank(var22)) {
         retryAfterMs = nowx + 1800000L;
         _state.setValue(DesktopCanvasTokenState.REFUSED);
         DesktopTrackLog.INSTANCE
            .log(
               body == null ? "canvas: Spotify would not answer the token request" : "canvas: Spotify refused the token request: " + StringsKt.take(body, 220)
            );
         return null;
      }

      label101: {
         _state.setValue(DesktopCanvasTokenState.WORKING);
         cachedAccessToken = token;
         JsonElement var23 = (JsonElement)root.get((Object)"accessTokenExpirationTimestampMs");
         if (var23 != null) {
            JsonPrimitive var25 = JsonElementKt.getJsonPrimitive(var23);
            if (var25 != null) {
               String var28 = JsonElementKt.getContentOrNull(var25);
               if (var28 != null) {
                  Long var32 = StringsKt.toLongOrNull(var28);
                  if (var32 != null) {
                     var43 = var32;
                     break label101;
                  }
               }
            }
         }

         var43 = nowx + 3600000;
      }

      label94: {
         accessTokenExpiresAtMs = var43;
         JsonElement var44 = (JsonElement)root.get((Object)"clientId");
         if (var44 != null) {
            JsonPrimitive var45 = JsonElementKt.getJsonPrimitive(var44);
            if (var45 != null) {
               var46 = JsonElementKt.getContentOrNull(var45);
               break label94;
            }
         }

         var46 = null;
      }

      cachedClientId = var46;
      return token;
   }

   @Nullable
   public final synchronized String clientToken() {
      long now = System.currentTimeMillis();
      if (cachedClientToken != null) {
         String it = cachedClientToken;
         int var6/* $VF was: $i$a$-let-DesktopSpotifyToken$clientToken$1 */ = 0;
         if (now < clientTokenExpiresAtMs - 30000) {
            return it;
         }
      }

      if (cachedClientId == null) {
         return null;
      }

      String clientId = cachedClientId;
      Pair var10000 = this.session();
      if (var10000 == null) {
         return null;
      }

      Pair var4 = var10000;
      String clientVersion = (String)var4.component1();
      String deviceId = (String)var4.component2();
      int $i$f$buildJsonObject = 0;
      JsonObjectBuilder builder$iv = new JsonObjectBuilder();
      JsonObjectBuilder $this$clientToken_u24lambda_u241 = builder$iv;
      int var11/* $VF was: $i$a$-buildJsonObject-DesktopSpotifyToken$clientToken$payload$1 */ = 0;
      JsonElementBuildersKt.putJsonObject($this$clientToken_u24lambda_u241, "client_data", DesktopSpotifyToken::clientToken$lambda$1$0);
      JsonObject payload = builder$iv.build();
      DesktopSpotifyToken var22 = this;

      try {
         DesktopSpotifyToken $this$clientToken_u24lambda_u242 = var22;
         int var12/* $VF was: $i$a$-runCatching-DesktopSpotifyToken$clientToken$body$1 */ = 0;
         HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
         HttpResponse response = client.send(
            HttpRequest.newBuilder(URI.create("https://clienttoken.spotify.com/v1/clienttoken"))
               .timeout(Duration.ofSeconds(15L))
               .header("Accept", "application/json")
               .header("Content-Type", "application/json")
               .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36")
               .POST(BodyPublishers.ofString(payload.toString()))
               .build(),
            BodyHandlers.ofString()
         );
         int var15 = response.statusCode();
         var11/* $VF was: $i$a$-buildJsonObject-DesktopSpotifyToken$clientToken$payload$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
            (200 <= var15 ? var15 < 300 : false) ? (String)response.body() : null
         );
      } catch (Throwable var17) {
         var11/* $VF was: $i$a$-buildJsonObject-DesktopSpotifyToken$clientToken$payload$1 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
            ResultKt.createFailure(var17)
         );
      }

      Object var23 = var11/* $VF was: $i$a$-buildJsonObject-DesktopSpotifyToken$clientToken$payload$1 */;
      String var34 = (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var23) ? null : var23);
      if (var34 == null) {
         return null;
      }

      String body = var34;
      DesktopSpotifyToken var27 = this;

      DesktopSpotifyToken $this$clientToken_u24lambda_u243;
      try {
         $this$clientToken_u24lambda_u243 = var27;
         int var33/* $VF was: $i$a$-runCatching-DesktopSpotifyToken$clientToken$root$1 */ = 0;
         $this$clientToken_u24lambda_u243 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(
            JsonElementKt.getJsonObject(json.parseToJsonElement(body))
         );
      } catch (Throwable var16) {
         $this$clientToken_u24lambda_u243 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var16));
      }

      Object var28 = $this$clientToken_u24lambda_u243;
      JsonObject var35 = (JsonObject)(Result.isFailure_impl/* $VF was: isFailure-impl */(var28) ? null : var28);
      if (var35 == null) {
         return null;
      }

      label100: {
         root = var35;
         JsonElement var36 = (JsonElement)root.get((Object)"response_type");
         if (var36 != null) {
            JsonPrimitive var37 = JsonElementKt.getJsonPrimitive(var36);
            if (var37 != null) {
               var38 = JsonElementKt.getContentOrNull(var37);
               break label100;
            }
         }

         var38 = null;
      }

      if (!Intrinsics.areEqual(var38, "RESPONSE_GRANTED_TOKEN_RESPONSE")) {
         return null;
      }

      JsonElement var39 = (JsonElement)root.get((Object)"granted_token");
      if (var39 != null) {
         JsonObject var40 = JsonElementKt.getJsonObject(var39);
         if (var40 != null) {
            JsonObject granted = var40;
            JsonElement var41 = (JsonElement)granted.get((Object)"token");
            if (var41 != null) {
               JsonPrimitive var42 = JsonElementKt.getJsonPrimitive(var41);
               if (var42 != null) {
                  String var43 = JsonElementKt.getContentOrNull(var42);
                  if (var43 != null) {
                     label87: {
                        token = var43;
                        JsonElement var44 = (JsonElement)granted.get((Object)"expires_after_seconds");
                        if (var44 != null) {
                           JsonPrimitive var45 = JsonElementKt.getJsonPrimitive(var44);
                           if (var45 != null) {
                              String var46 = JsonElementKt.getContentOrNull(var45);
                              if (var46 != null) {
                                 Long var47 = StringsKt.toLongOrNull(var46);
                                 if (var47 != null) {
                                    var48 = var47;
                                    break label87;
                                 }
                              }
                           }
                        }

                        var48 = 3600L;
                     }

                     $this$clientToken_u24lambda_u243 = var48;
                     cachedClientToken = token;
                     clientTokenExpiresAtMs = now + $this$clientToken_u24lambda_u243 * 1000;
                     return token;
                  }
               }
            }

            return null;
         }
      }

      return null;
   }

   private final Pair<String, String> session() {
      Pair html = session;
      if (html != null) {
         Pair it = html;
         int var16/* $VF was: $i$a$-let-DesktopSpotifyToken$session$1 */ = 0;
         return it;
      }

      String var10000 = DesktopCanvasSourcesKt.canvasGet$default("https://open.spotify.com", null, 2, null);
      if (var10000 == null) {
         return null;
      }

      String htmlx = var10000;
      MatchResult clientVersion = Regex.find$default(new Regex("<script id=\"appServerConfig\" type=\"text/plain\">([^<]+)</script>"), htmlx, 0, 2, null);
      if (clientVersion != null) {
         List var4 = clientVersion.getGroupValues();
         if (var4 != null) {
            String it = (String)var4.get(1);
            if (it != null) {
               String configB64 = it;
               DesktopSpotifyToken var17 = this;

               DesktopSpotifyToken $this$session_u24lambda_u241;
               try {
                  label37: {
                     $this$session_u24lambda_u241 = var17;
                     int var7/* $VF was: $i$a$-runCatching-DesktopSpotifyToken$session$clientVersion$1 */ = 0;
                     byte[] var22 = Base64.getDecoder().decode(configB64);
                     Intrinsics.checkNotNullExpressionValue(var22, "decode(...)");
                     byte[] var8 = var22;
                     Charset var23 = StandardCharsets.UTF_8;
                     Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
                     Charset var9 = var23;
                     String decoded = new String(var8, var9);
                     JsonElement var24 = (JsonElement)JsonElementKt.getJsonObject(json.parseToJsonElement(decoded)).get((Object)"clientVersion");
                     if (var24 != null) {
                        JsonPrimitive var25 = JsonElementKt.getJsonPrimitive(var24);
                        if (var25 != null) {
                           var10000 = JsonElementKt.getContentOrNull(var25);
                           break label37;
                        }
                     }

                     var10000 = null;
                  }

                  $this$session_u24lambda_u241 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(var10000);
               } catch (Throwable var11) {
                  $this$session_u24lambda_u241 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var11));
               }

               it = $this$session_u24lambda_u241;
               var10000 = Result.isFailure_impl/* $VF was: isFailure-impl */(it) ? null : it;
               if (var10000 == null) {
                  return null;
               }

               String clientVersionx = var10000;
               Pair var15 = TuplesKt.to(clientVersionx, UUID.randomUUID().toString());
               Pair itx = var15;
               $this$session_u24lambda_u241 = 0;
               session = itx;
               return var15;
            }
         }
      }

      return null;
   }

   @Nullable
   public final String totp$desktopApp(@NotNull int[] secret, long epochSeconds) {
      Intrinsics.checkNotNullParameter(secret, "secret");
      DesktopSpotifyToken var4 = this;

      DesktopSpotifyToken $this$totp_u24lambda_u240;
      try {
         $this$totp_u24lambda_u240 = var4;
         int var6/* $VF was: $i$a$-runCatching-DesktopSpotifyToken$totp$1 */ = 0;
         int[] $this$mapIndexed$iv = secret;
         int $i$f$mapIndexed = 0;
         int[] message = $this$mapIndexed$iv;
         var destination$iv$iv = new ArrayList($this$mapIndexed$iv.length);
         int $i$f$mapIndexedTo = 0;
         int index$iv$iv = 0;
         int var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */ = 0;

         for (int var14 = message.length;
            var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */ < var14;
            var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */++
         ) {
            int item$iv$iv = message[var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */];
            int var10001 = index$iv$iv++;
            int value = item$iv$iv;
            int index = var10001;
            Collection var18 = destination$iv$iv;
            int var19/* $VF was: $i$a$-mapIndexed-DesktopSpotifyToken$totp$1$cleaned$1 */ = 0;
            var18.add(value ^ index % 33 + 9);
         }

         String var26 = CollectionsKt.joinToString$default((Iterable & List)destination$iv$iv, "", null, null, 0, null, null, 62, null);
         Charset var10000 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         byte[] var41 = var26.getBytes(var10000);
         Intrinsics.checkNotNullExpressionValue(var41, "getBytes(...)");
         byte[] cleaned = var41;
         long counter = epochSeconds / 30;
         int var28 = 0;
         byte[] var30 = new byte[8];

         while (var28 < 8) {
            index$iv$iv = var28;
            var30[index$iv$iv] = (byte)(counter >>> 56 - index$iv$iv * 8);
            var28++;
         }

         byte[] messagex = var30;
         Mac var31 = Mac.getInstance("HmacSHA1");
         Mac $this$totp_u24lambda_u240_u241 = var31;
         var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */ = 0;
         $this$totp_u24lambda_u240_u241.init(new SecretKeySpec(cleaned, "HmacSHA1"));
         Mac mac = var31;
         byte[] hash = mac.doFinal(messagex);
         index$iv$iv = hash[hash.length - 1] & 15;
         var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */ = (hash[index$iv$iv] & 127) << 24
            | (hash[index$iv$iv + 1] & 255) << 16
            | (hash[index$iv$iv + 2] & 255) << 8
            | hash[index$iv$iv + 3] & 255;
         String var38 = "%06d";
         Object[] var39 = new Object[]{var13/* $VF was: $i$a$-apply-DesktopSpotifyToken$totp$1$mac$1 */ % 1000000};
         var39 = var39;
         String var42 = String.format(var38, Arrays.copyOf(var39, var39.length));
         Intrinsics.checkNotNullExpressionValue(var42, "format(...)");
         $this$totp_u24lambda_u240 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(var42);
      } catch (Throwable var23) {
         $this$totp_u24lambda_u240 = (DesktopSpotifyToken)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var23));
      }

      Object var24 = $this$totp_u24lambda_u240;
      return (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var24) ? null : var24);
   }

   private final String mint(String cookie, Pair<Integer, int[]> entry, long epochSeconds) {
      String var10000;
      if (entry != null) {
         Pair it = entry;
         int var8/* $VF was: $i$a$-let-DesktopSpotifyToken$mint$code$1 */ = 0;
         var10000 = INSTANCE.totp$desktopApp((int[])it.getSecond(), epochSeconds);
      } else {
         var10000 = null;
      }

      String code = var10000;
      List var10 = CollectionsKt.createListBuilder();
      List $this$mint_u24lambda_u241 = var10;
      int var9/* $VF was: $i$a$-buildList-DesktopSpotifyToken$mint$query$1 */ = 0;
      $this$mint_u24lambda_u241.add(TuplesKt.to("reason", "init"));
      $this$mint_u24lambda_u241.add(TuplesKt.to("productType", "web-player"));
      if (code != null) {
         $this$mint_u24lambda_u241.add(TuplesKt.to("totp", code));
         $this$mint_u24lambda_u241.add(TuplesKt.to("totpServer", code));
         $this$mint_u24lambda_u241.add(TuplesKt.to("totpVer", String.valueOf(((Number)entry.getFirst()).intValue())));
      }

      String query = CollectionsKt.joinToString$default(CollectionsKt.build(var10), "&", null, null, 0, null, DesktopSpotifyToken::mint$lambda$2, 30, null);
      var10000 = "https://open.spotify.com/api/token?" + query;
      Pair[] var13 = new Pair[]{
         TuplesKt.to("Cookie", "sp_dc=" + cookie), TuplesKt.to("Referer", "https://open.spotify.com/"), TuplesKt.to("App-Platform", "WebPlayer")
      };
      Pair var11 = DesktopCanvasSourcesKt.canvasFetch(var10000, MapsKt.mapOf(var13));
      return var11 != null ? (String)var11.getSecond() : null;
   }

   @NotNull
   public final Map<Integer, int[]> getTOTP_SECRETS$desktopApp() {
      return TOTP_SECRETS;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      return Unit.INSTANCE;
   }

   private static final Unit clientToken$lambda$1$0$0(String $deviceId, JsonObjectBuilder $this$putJsonObject) {
      Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
      JsonElementBuildersKt.put($this$putJsonObject, "device_brand", "unknown");
      JsonElementBuildersKt.put($this$putJsonObject, "device_model", "unknown");
      JsonElementBuildersKt.put($this$putJsonObject, "os", "linux");
      String var10002 = System.getProperty("os.version");
      if (var10002 == null) {
         var10002 = "";
      }

      JsonElementBuildersKt.put($this$putJsonObject, "os_version", var10002);
      JsonElementBuildersKt.put($this$putJsonObject, "device_id", $deviceId);
      JsonElementBuildersKt.put($this$putJsonObject, "device_type", "computer");
      return Unit.INSTANCE;
   }

   private static final Unit clientToken$lambda$1$0(String $clientVersion, String $clientId, String $deviceId, JsonObjectBuilder $this$putJsonObject) {
      Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
      JsonElementBuildersKt.put($this$putJsonObject, "client_version", $clientVersion);
      JsonElementBuildersKt.put($this$putJsonObject, "client_id", $clientId);
      JsonElementBuildersKt.putJsonObject($this$putJsonObject, "js_sdk_data", DesktopSpotifyToken::clientToken$lambda$1$0$0);
      return Unit.INSTANCE;
   }

   private static final CharSequence mint$lambda$2(Pair var0) {
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      String name = (String)var0.component1();
      String value = (String)var0.component2();
      return name + "=" + URLEncoder.encode(value, StandardCharsets.UTF_8);
   }

   static {
      Pair[] var0 = new Pair[3];
      Integer var10002 = 59;
      int[] var1 = new int[]{
         114, 99, 68, 74, 99, 53, 59, 109, 45, 35, 67, 82, 76, 93, 71, 78, 38, 47, 96, 57, 104, 47, 43, 125, 108, 28, 12, 114, 21, 78, 99, 96
      };
      var0[0] = TuplesKt.to(var10002, var1);
      var10002 = 60;
      var1 = new int[]{70, 103, 78, 119, 87, 79, 33, 90, 79, 48, 41, 36, 83, 81, 75, 77, 99, 37, 64, 92, 74, 73};
      var0[1] = TuplesKt.to(var10002, var1);
      var10002 = 61;
      var1 = new int[]{37, 61, 36, 38, 75, 38, 45, 98, 93, 88, 33, 123, 109, 119, 92, 84, 71, 124, 48, 89, 44, 102, 105, 112, 97, 108};
      var0[2] = TuplesKt.to(var10002, var1);
      TOTP_SECRETS = MapsKt.mapOf(var0);
   }
}
