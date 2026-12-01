package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.cio.CIO;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.api.ClientPluginInstance;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopUpdateChecker;",
         "",
         "<init>",
         "()V",
         "LATEST_RELEASE_URL",
         "",
         "currentVersion",
         "getCurrentVersion",
         "()Ljava/lang/String;",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "http",
         "Lio/ktor/client/HttpClient;",
         "check",
         "Lcom/music/bitchord/desktop/DesktopUpdateChecker$UpdateInfo;",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "installerUrl",
         "release",
         "Lkotlinx/serialization/json/JsonObject;",
         "parse",
         "Lcom/music/bitchord/desktop/DesktopUpdateChecker$Parsed;",
         "raw",
         "isNewer",
         "",
         "latest",
         "current",
         "isNewer$desktopApp",
         "UpdateInfo",
         "Parsed",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopUpdateChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopUpdateChecker.kt\ncom/music/bitchord/desktop/DesktopUpdateChecker\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n599#2:111\n381#2:112\n600#2,3:113\n205#2,2:116\n43#2:118\n1795#3,10:119\n2068#3:129\n2069#3:131\n1805#3:132\n296#3,2:133\n1739#3:136\n1814#3,3:137\n1#4:130\n1#4:135\n*S KotlinDebug\n*F\n+ 1 DesktopUpdateChecker.kt\ncom/music/bitchord/desktop/DesktopUpdateChecker\n*L\n50#1:111\n50#1:112\n50#1:113,3\n50#1:116,2\n50#1:118\n79#1:119,10\n79#1:129\n79#1:131\n79#1:132\n81#1:133,2\n95#1:136\n95#1:137,3\n79#1:130\n*E\n"
)
public final class DesktopUpdateChecker {
   @NotNull
   public static final DesktopUpdateChecker INSTANCE = new DesktopUpdateChecker();
   @NotNull
   private static final String LATEST_RELEASE_URL = "https://api.github.com/repos/jackychan4891/BitChord-PC-Continued/releases/latest";
   @NotNull
   private static final String currentVersion;
   @NotNull
   private static final Json json;
   @NotNull
   private static final HttpClient http;
   public static final int $stable;

   private DesktopUpdateChecker() {
   }

   @NotNull
   public final String getCurrentVersion() {
      return currentVersion;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object check(@NotNull Continuation<? super DesktopUpdateChecker.UpdateInfo> $completion) {
      Continuation $continuation;
      label114: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label114;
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
               return DesktopUpdateChecker.this.check(this);
            }
         };
      }

      DesktopUpdateChecker $this$check_u24lambda_u240;
      label108: {
         DesktopUpdateChecker.UpdateInfo var60;
         label107: {
            Json var22;
            label118: {
               Object $result = $continuation.result;
               Object var25 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */;
               Object var54;
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DesktopUpdateChecker var2 = this;

                     try {
                        $this$check_u24lambda_u240 = var2;
                        var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */ = 0;
                        HttpClient var35 = http;
                        String var37 = "https://api.github.com/repos/jackychan4891/BitChord-PC-Continued/releases/latest";
                        Continuation $completion$iv = $continuation;
                        int $i$f$get = 0;
                        HttpClient $this$get$iv$iv = var35;
                        int $i$f$getx = 0;
                        HttpClient var46 = $this$get$iv$iv;
                        HttpRequestBuilder var47 = new HttpRequestBuilder();
                        HttpRequestBuilder $this$get_u24lambda_u240$iv = var47;
                        int var14/* $VF was: $i$a$-get-BuildersKt$get$5$iv */ = 0;
                        HttpRequestKt.url($this$get_u24lambda_u240$iv, var37);
                        HttpRequestBuilder $this$check_u24lambda_u240_u240 = $this$get_u24lambda_u240$iv;
                        int var16/* $VF was: $i$a$-get-DesktopUpdateChecker$check$2$response$1 */ = 0;
                        UtilsKt.header($this$check_u24lambda_u240_u240, "Accept", "application/vnd.github+json");
                        var47 = var47;
                        int $i$f$getxx = 0;
                        var47.setMethod(HttpMethod.Get);
                        HttpClient var50 = var46;
                        HttpRequestBuilder builder$iv$iv$iv$iv = var47;
                        int $i$f$request = 0;
                        HttpStatement var55 = new HttpStatement(builder$iv$iv$iv$iv, var50);
                        $continuation.L$0 = $this$check_u24lambda_u240;
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable(var35);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var37);
                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable($completion$iv);
                        $continuation.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv$iv);
                        $continuation.L$5 = SpillingKt.nullOutSpilledVariable(var46);
                        $continuation.L$6 = SpillingKt.nullOutSpilledVariable(var47);
                        $continuation.L$7 = SpillingKt.nullOutSpilledVariable(var50);
                        $continuation.L$8 = SpillingKt.nullOutSpilledVariable(builder$iv$iv$iv$iv);
                        $continuation.I$0 = var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */;
                        $continuation.I$1 = $i$f$get;
                        $continuation.I$2 = $i$f$getx;
                        $continuation.I$3 = $i$f$getxx;
                        $continuation.I$4 = $i$f$request;
                        $continuation.label = 1;
                        var54 = var55.execute($completion$iv);
                     } catch (Throwable var28) {
                        $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var28));
                        break label108;
                     }

                     if (var54 == var25) {
                        return var25;
                     }
                     break;
                  case 1:
                     int $i$f$request = $continuation.I$4;
                     int $i$f$get = $continuation.I$3;
                     int $i$f$getx = $continuation.I$2;
                     int $i$f$getxx = $continuation.I$1;
                     var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */ = $continuation.I$0;
                     HttpRequestBuilder builder$iv$iv$iv$iv = (HttpRequestBuilder)$continuation.L$8;
                     HttpClient $this$request$iv$iv$iv$iv = (HttpClient)$continuation.L$7;
                     HttpRequestBuilder builder$iv$iv$iv = (HttpRequestBuilder)$continuation.L$6;
                     HttpClient $this$get$iv$iv$iv = (HttpClient)$continuation.L$5;
                     HttpClient $this$get$iv$iv = (HttpClient)$continuation.L$4;
                     Continuation $completion$iv = (<unrepresentable>)$continuation.L$3;
                     String urlString$iv = (String)$continuation.L$2;
                     HttpClient $this$get$iv = (HttpClient)$continuation.L$1;
                     $this$check_u24lambda_u240 = (DesktopUpdateChecker)$continuation.L$0;

                     try {
                        ResultKt.throwOnFailure($result);
                        var54 = $result;
                        break;
                     } catch (Throwable var29) {
                        $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var29));
                        break label108;
                     }
                  case 2:
                     var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */ = $continuation.I$0;
                     var22 = (Json)$continuation.L$2;
                     HttpResponse response = (HttpResponse)$continuation.L$1;
                     $this$check_u24lambda_u240 = (DesktopUpdateChecker)$continuation.L$0;

                     try {
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break label118;
                     } catch (Throwable var27) {
                        $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var27));
                        break label108;
                     }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  HttpResponse response = (HttpResponse)var54;
                  if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                     var60 = null;
                     break label107;
                  }

                  var22 = json;
                  $continuation.L$0 = $this$check_u24lambda_u240;
                  $continuation.L$1 = SpillingKt.nullOutSpilledVariable(response);
                  $continuation.L$2 = var22;
                  $continuation.L$3 = null;
                  $continuation.L$4 = null;
                  $continuation.L$5 = null;
                  $continuation.L$6 = null;
                  $continuation.L$7 = null;
                  $continuation.L$8 = null;
                  $continuation.I$0 = var34/* $VF was: $i$a$-runCatching-DesktopUpdateChecker$check$2 */;
                  $continuation.label = 2;
                  var10000 = HttpResponseKt.bodyAsText$default(response, null, $continuation, 1, null);
               } catch (Throwable var31) {
                  $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var31));
                  break label108;
               }

               if (var10000 == var25) {
                  return var25;
               }
            }

            try {
               JsonElement var40 = var22.parseToJsonElement((String)var10000);
               JsonObject var56 = var40 instanceof JsonObject ? (JsonObject)var40 : null;
               if ((var40 instanceof JsonObject ? (JsonObject)var40 : null) == null) {
                  var60 = null;
               } else {
                  label122: {
                     JsonObject release = var56;
                     JsonElement var57 = (JsonElement)release.get((Object)"tag_name");
                     if (var57 != null) {
                        JsonPrimitive var58 = JsonElementKt.getJsonPrimitive(var57);
                        if (var58 != null) {
                           String var59 = JsonElementKt.getContentOrNull(var58);
                           if (var59 != null) {
                              String tag = var59;
                              JsonElement var61 = (JsonElement)release.get((Object)"html_url");
                              if (var61 != null) {
                                 JsonPrimitive var62 = JsonElementKt.getJsonPrimitive(var61);
                                 if (var62 != null) {
                                    String var63 = JsonElementKt.getContentOrNull(var62);
                                    if (var63 != null) {
                                       String url = var63;
                                       String latest = StringsKt.removePrefix(tag, "v");
                                       if (!$this$check_u24lambda_u240.isNewer$desktopApp(latest, currentVersion)) {
                                          var60 = null;
                                          break label122;
                                       }

                                       String var65;
                                       String var10004;
                                       label83: {
                                          var60 = new DesktopUpdateChecker.UpdateInfo;
                                          var10004 = $this$check_u24lambda_u240.installerUrl(release);
                                          JsonElement var10005 = (JsonElement)release.get((Object)"body");
                                          if (var10005 != null) {
                                             JsonPrimitive var64 = JsonElementKt.getJsonPrimitive(var10005);
                                             if (var64 != null) {
                                                var65 = JsonElementKt.getContentOrNull(var64);
                                                break label83;
                                             }
                                          }

                                          var65 = null;
                                       }

                                       var60./* $VF: Unable to resugar constructor */<init>(latest, url, var10004, var65);
                                       break label122;
                                    }
                                 }
                              }

                              var60 = null;
                              break label122;
                           }
                        }
                     }

                     var60 = null;
                  }
               }
            } catch (Throwable var30) {
               $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var30));
               break label108;
            }
         }

         try {
            $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(var60);
         } catch (Throwable var26) {
            $this$check_u24lambda_u240 = (DesktopUpdateChecker)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var26));
         }
      }

      Object var32 = $this$check_u24lambda_u240;
      return Result.isFailure_impl/* $VF was: isFailure-impl */(var32) ? null : var32;
   }

   private final String installerUrl(JsonObject release) {
      List var10000;
      if (DesktopPlatform.INSTANCE.isWindows()) {
         var10000 = CollectionsKt.listOf("-windows-x64-setup.exe");
      } else {
         if (!DesktopPlatform.INSTANCE.isLinux()) {
            return null;
         }

         String[] assets = new String[]{".AppImage", "-linux-amd64.deb"};
         var10000 = CollectionsKt.listOf(assets);
      }

      List suffixes;
      label103: {
         suffixes = var10000;
         JsonElement var34 = (JsonElement)release.get((Object)"assets");
         if (var34 != null) {
            JsonArray var35 = JsonElementKt.getJsonArray(var34);
            if (var35 != null) {
               Iterable $this$mapNotNull$iv = var35;
               int $i$f$mapNotNull = 0;
               Iterable $i$f$firstOrNull = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $i$f$firstOrNull;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var16/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  JsonElement it = (JsonElement)element$iv$iv;
                  int var18/* $VF was: $i$a$-mapNotNull-DesktopUpdateChecker$installerUrl$assets$1 */ = 0;
                  JsonObject var37 = it instanceof JsonObject ? (JsonObject)it : null;
                  if ((it instanceof JsonObject ? (JsonObject)it : null) != null) {
                     Object it$iv$iv = var37;
                     int var20/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               var10000 = (List)destination$iv$iv;
               break label103;
            }
         }

         var10000 = null;
      }

      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      List assets = var10000;

      for (String suffix : suffixes) {
         Iterable $this$firstOrNull$iv = assets;
         int $i$f$firstOrNull = 0;
         Iterator var27 = $this$firstOrNull$iv.iterator();

         while (true) {
            if (!var27.hasNext()) {
               var46 = null;
               break;
            }

            Object element$iv;
            JsonObject asset;
            label86: {
               element$iv = var27.next();
               asset = (JsonObject)element$iv;
               int var32/* $VF was: $i$a$-firstOrNull-DesktopUpdateChecker$installerUrl$hit$1 */ = 0;
               JsonElement var38 = (JsonElement)asset.get((Object)"name");
               if (var38 != null) {
                  JsonPrimitive var39 = JsonElementKt.getJsonPrimitive(var38);
                  if (var39 != null) {
                     String var40 = JsonElementKt.getContentOrNull(var39);
                     if (var40 != null) {
                        var41 = StringsKt.endsWith(var40, suffix, true);
                        break label86;
                     }
                  }
               }

               var41 = false;
            }

            label80: {
               if (var41) {
                  label77: {
                     JsonElement var42 = (JsonElement)asset.get((Object)"state");
                     if (var42 != null) {
                        JsonPrimitive var43 = JsonElementKt.getJsonPrimitive(var42);
                        if (var43 != null) {
                           var44 = JsonElementKt.getContentOrNull(var43);
                           break label77;
                        }
                     }

                     var44 = null;
                  }

                  if (Intrinsics.areEqual(var44, "uploaded")) {
                     var45 = true;
                     break label80;
                  }
               }

               var45 = false;
            }

            if (var45) {
               var46 = element$iv;
               break;
            }
         }

         JsonObject hit = (JsonObject)var46;
         if (hit != null) {
            JsonElement var24 = (JsonElement)hit.get((Object)"browser_download_url");
            if (var24 != null) {
               JsonPrimitive var26 = JsonElementKt.getJsonPrimitive(var24);
               if (var26 != null) {
                  String var28 = JsonElementKt.getContentOrNull(var26);
                  if (var28 != null) {
                     String it = var28;
                     int var33/* $VF was: $i$a$-let-DesktopUpdateChecker$installerUrl$1 */ = 0;
                     return it;
                  }
               }
            }
         }
      }

      return null;
   }

   private final DesktopUpdateChecker.Parsed parse(String raw) {
      int dash = StringsKt.indexOf$default(raw, '-', 0, false, 6, null);
      String var10000;
      if (dash >= 0) {
         var10000 = raw.substring(0, dash);
         Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
      } else {
         var10000 = raw;
      }

      String base = var10000;
      var10000 = base;
      char[] $this$map$iv = new char[]{'.'};
      Iterable $this$map$ivx = StringsKt.split$default(var10000, $this$map$iv, false, 0, 6, null);
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$ivx;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         String it = (String)item$iv$iv;
         Collection var13 = destination$iv$iv;
         int var12/* $VF was: $i$a$-map-DesktopUpdateChecker$parse$1 */ = 0;
         Integer var18 = StringsKt.toIntOrNull(it);
         var13.add(var18 != null ? var18 : 0);
      }

      List var19 = (List)destination$iv$iv;
      boolean var14 = dash >= 0;
      List var15 = var19;
      return new DesktopUpdateChecker.Parsed(var15, var14);
   }

   public final boolean isNewer$desktopApp(@NotNull String latest, @NotNull String current) {
      Intrinsics.checkNotNullParameter(latest, "latest");
      Intrinsics.checkNotNullParameter(current, "current");
      DesktopUpdateChecker.Parsed l = this.parse(latest);
      DesktopUpdateChecker.Parsed c = this.parse(current);
      int i = 0;
      int a = l.getParts().size();
      int b = c.getParts().size();

      for (int var6 = Math.max(a, b); i < var6; i++) {
         List var13 = l.getParts();
         Object var10000;
         if (0 <= i ? i < var13.size() : false) {
            var10000 = var13.get(i);
         } else {
            int var10/* $VF was: $i$a$-getOrElse-DesktopUpdateChecker$isNewer$a$1 */ = 0;
            var10000 = 0;
         }

         a = ((Number)var10000).intValue();
         List it = c.getParts();
         if (0 <= i ? i < it.size() : false) {
            var10000 = it.get(i);
         } else {
            int var11/* $VF was: $i$a$-getOrElse-DesktopUpdateChecker$isNewer$b$1 */ = 0;
            var10000 = 0;
         }

         b = ((Number)var10000).intValue();
         if (a != b) {
            return a > b;
         }
      }

      return c.getPreRelease() && !l.getPreRelease();
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0$0(HttpTimeoutConfig $this$install) {
      Intrinsics.checkNotNullParameter($this$install, "$this$install");
      $this$install.setRequestTimeoutMillis(15000L);
      $this$install.setConnectTimeoutMillis(10000L);
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0(HttpClientConfig $this$HttpClient) {
      Intrinsics.checkNotNullParameter($this$HttpClient, "$this$HttpClient");
      $this$HttpClient.install(
         (HttpClientPlugin<? extends HttpTimeoutConfig, ClientPluginInstance<HttpTimeoutConfig>>)HttpTimeoutKt.getHttpTimeout(),
         DesktopUpdateChecker::http$lambda$0$0
      );
      return Unit.INSTANCE;
   }

   static {
      String var10000 = System.getProperty("bitchord.version");
      if (var10000 == null) {
         var10000 = "1.8-beta1";
      }

      currentVersion = var10000;
      json = JsonKt.Json$default(null, DesktopUpdateChecker::json$lambda$0, 1, null);
      http = HttpClientKt.HttpClient(CIO.INSTANCE, DesktopUpdateChecker::http$lambda$0);
      $stable = 8;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopUpdateChecker$Parsed;",
            "",
            "parts",
            "",
            "",
            "preRelease",
            "",
            "<init>",
            "(Ljava/util/List;Z)V",
            "getParts",
            "()Ljava/util/List;",
            "getPreRelease",
            "()Z",
            "desktopApp"
      }
   )
   private static final class Parsed {
      @NotNull
      private final List<Integer> parts;
      private final boolean preRelease;

      public Parsed(@NotNull List<Integer> parts, boolean preRelease) {
         Intrinsics.checkNotNullParameter(parts, "parts");
         super();
         this.parts = parts;
         this.preRelease = preRelease;
      }

      @NotNull
      public final List<Integer> getParts() {
         return this.parts;
      }

      public final boolean getPreRelease() {
         return this.preRelease;
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopUpdateChecker$UpdateInfo;",
            "",
            "version",
            "",
            "releaseUrl",
            "downloadUrl",
            "notes",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
            "getVersion",
            "()Ljava/lang/String;",
            "getReleaseUrl",
            "getDownloadUrl",
            "getNotes",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 1)
   public static final class UpdateInfo {
      @NotNull
      private final String version;
      @NotNull
      private final String releaseUrl;
      @Nullable
      private final String downloadUrl;
      @Nullable
      private final String notes;
      public static final int $stable;

      public UpdateInfo(@NotNull String version, @NotNull String releaseUrl, @Nullable String downloadUrl, @Nullable String notes) {
         Intrinsics.checkNotNullParameter(version, "version");
         Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
         super();
         this.version = version;
         this.releaseUrl = releaseUrl;
         this.downloadUrl = downloadUrl;
         this.notes = notes;
      }

      @NotNull
      public final String getVersion() {
         return this.version;
      }

      @NotNull
      public final String getReleaseUrl() {
         return this.releaseUrl;
      }

      @Nullable
      public final String getDownloadUrl() {
         return this.downloadUrl;
      }

      @Nullable
      public final String getNotes() {
         return this.notes;
      }

      @NotNull
      public final String component1() {
         return this.version;
      }

      @NotNull
      public final String component2() {
         return this.releaseUrl;
      }

      @Nullable
      public final String component3() {
         return this.downloadUrl;
      }

      @Nullable
      public final String component4() {
         return this.notes;
      }

      @NotNull
      public final DesktopUpdateChecker.UpdateInfo copy(
         @NotNull String version, @NotNull String releaseUrl, @Nullable String downloadUrl, @Nullable String notes
      ) {
         Intrinsics.checkNotNullParameter(version, "version");
         Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
         return new DesktopUpdateChecker.UpdateInfo(version, releaseUrl, downloadUrl, notes);
      }

      @NotNull
      @Override
      public String toString() {
         return "UpdateInfo(version=" + this.version + ", releaseUrl=" + this.releaseUrl + ", downloadUrl=" + this.downloadUrl + ", notes=" + this.notes + ")";
      }

      @Override
      public int hashCode() {
         int result = this.version.hashCode();
         result = result * 31 + this.releaseUrl.hashCode();
         result = result * 31 + (this.downloadUrl == null ? 0 : this.downloadUrl.hashCode());
         return result * 31 + (this.notes == null ? 0 : this.notes.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopUpdateChecker.UpdateInfo var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, var2.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.releaseUrl, var2.releaseUrl)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.downloadUrl, var2.downloadUrl) ? false : Intrinsics.areEqual(this.notes, var2.notes);
         }
      }
   }
}
