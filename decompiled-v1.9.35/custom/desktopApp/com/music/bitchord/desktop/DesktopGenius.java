package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0004\u000e\u0011\u0014\u0017\bÁ\u0002\u0018\u00002\u00020\u0001:\u000245B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010#\u001a\u00020\u0005H\u0002J \u0010'\u001a\u0004\u0018\u00010&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0012\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u0012\u0010-\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0016\u0010/\u001a\u0004\u0018\u00010\u0005*\u0002002\u0006\u00101\u001a\u00020\u0005H\u0002J\u0010\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u00066",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopGenius;",
         "",
         "<init>",
         "()V",
         "USER_AGENT",
         "",
         "CACHE_SIZE",
         "",
         "MAX_CHARS",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "client",
         "Ljava/net/http/HttpClient;",
         "cache",
         "com/music/bitchord/desktop/DesktopGenius$cache$1",
         "Lcom/music/bitchord/desktop/DesktopGenius$cache$1;",
         "referentCache",
         "com/music/bitchord/desktop/DesktopGenius$referentCache$1",
         "Lcom/music/bitchord/desktop/DesktopGenius$referentCache$1;",
         "annotationCache",
         "com/music/bitchord/desktop/DesktopGenius$annotationCache$1",
         "Lcom/music/bitchord/desktop/DesktopGenius$annotationCache$1;",
         "meaningCache",
         "com/music/bitchord/desktop/DesktopGenius$meaningCache$1",
         "Lcom/music/bitchord/desktop/DesktopGenius$meaningCache$1;",
         "about",
         "title",
         "artist",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "lineMeaning",
         "Lcom/music/bitchord/desktop/DesktopGenius$LineMeaning;",
         "line",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "search",
         "description",
         "page",
         "referents",
         "",
         "Lcom/music/bitchord/desktop/DesktopGenius$Referent;",
         "bestReferent",
         "annotation",
         "id",
         "domText",
         "dom",
         "Lkotlinx/serialization/json/JsonElement;",
         "get",
         "url",
         "text",
         "Lkotlinx/serialization/json/JsonObject;",
         "key",
         "canonical",
         "value",
         "LineMeaning",
         "Referent",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopGenius.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenius.kt\ncom/music/bitchord/desktop/DesktopGenius\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,260:1\n1#2:261\n1#2:284\n1#2:287\n1#2:314\n1795#3,10:262\n2068#3:272\n1795#3,10:273\n2068#3:283\n2069#3:285\n1805#3:286\n2069#3:288\n1805#3:289\n296#3,2:290\n296#3,2:292\n1739#3:294\n1814#3,3:295\n777#3:298\n873#3,2:299\n1795#3,10:301\n2068#3:311\n2069#3:315\n1805#3:316\n1849#3,8:317\n296#3,2:325\n777#3:327\n873#3,2:328\n2622#3,14:330\n777#3:344\n873#3,2:345\n2198#3,14:347\n2068#3,2:361\n1088#4,2:312\n*S KotlinDebug\n*F\n+ 1 DesktopGenius.kt\ncom/music/bitchord/desktop/DesktopGenius\n*L\n125#1:284\n122#1:287\n168#1:314\n122#1:262,10\n122#1:272\n125#1:273,10\n125#1:283\n125#1:285\n125#1:286\n122#1:288\n122#1:289\n126#1:290,2\n130#1:292,2\n141#1:294\n141#1:295,3\n141#1:298\n141#1:299,2\n168#1:301,10\n168#1:311\n168#1:315\n168#1:316\n174#1:317,8\n193#1:325,2\n194#1:327\n194#1:328,2\n195#1:330,14\n197#1:344\n197#1:345,2\n198#1:347,14\n233#1:361,2\n170#1:312,2\n*E\n"
)
public final class DesktopGenius {
   @NotNull
   public static final DesktopGenius INSTANCE = new DesktopGenius();
   @NotNull
   private static final String USER_AGENT = "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)";
   private static final int CACHE_SIZE = 64;
   private static final int MAX_CHARS = 900;
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopGenius::json$lambda$0, 1, null);
   @NotNull
   private static final HttpClient client;
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, String>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, String> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   @NotNull
   private static final <unrepresentable> referentCache = new LinkedHashMap<String, List<? extends DesktopGenius.Referent>>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, List<DesktopGenius.Referent>> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   @NotNull
   private static final <unrepresentable> annotationCache = new LinkedHashMap<String, String>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, String> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   @NotNull
   private static final <unrepresentable> meaningCache = new LinkedHashMap<String, DesktopGenius.LineMeaning>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, DesktopGenius.LineMeaning> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   public static final int $stable = 8;

   private DesktopGenius() {
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final Object about(@NotNull final String title, @NotNull final String artist, @NotNull Continuation<? super String> $completion) {
      Continuation $continuation;
      label99: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label99;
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
               return DesktopGenius.this.about(null, null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      String key;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (StringsKt.isBlank(title) || StringsKt.isBlank(artist)) {
               return null;
            }

            key = this.canonical(artist) + "|" + this.canonical(title);
            synchronized (cache) {
               int var7/* $VF was: $i$a$-synchronized-DesktopGenius$about$2 */ = 0;
               if (cache.containsKey((Object)key)) {
                  return cache.get((Object)key);
               }

               Unit var19 = Unit.INSTANCE;
            }

            CoroutineContext var22 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super String>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           String var4 = title;
                           String it = artist;

                           int var6/* $VF was: $i$a$-onFailure-DesktopGenius$about$found$1$2 */;
                           try {
                              int var7/* $VF was: $i$a$-runCatching-DesktopGenius$about$found$1$1 */ = 0;
                              String var10000 = DesktopGenius.INSTANCE.search(var4, it);
                              if (var10000 == null) {
                                 var10000 = null;
                              } else {
                                 String page = var10000;
                                 var10000 = DesktopGenius.INSTANCE.description(page);
                              }

                              var6/* $VF was: $i$a$-onFailure-DesktopGenius$about$found$1$2 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
                                 var10000
                              );
                           } catch (Throwable var9) {
                              var6/* $VF was: $i$a$-onFailure-DesktopGenius$about$found$1$2 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(
                                 ResultKt.createFailure(var9)
                              );
                           }

                           Object var3x = var6/* $VF was: $i$a$-onFailure-DesktopGenius$about$found$1$2 */;
                           Throwable var15 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3x);
                           if (var15 != null) {
                              Throwable var11 = var15;
                              Throwable itx = var11;
                              var6/* $VF was: $i$a$-onFailure-DesktopGenius$about$found$1$2 */ = 0;
                              DesktopTrackLog.INSTANCE.log("About track: Genius lookup failed (" + itx.getClass().getSimpleName() + ")");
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

                  public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(title);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(artist);
            $continuation.L$2 = key;
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var22, var10001, $continuation);
            if (var10000 == var12) {
               return var12;
            }
            break;
         case 1:
            key = (String)$continuation.L$2;
            artist = (String)$continuation.L$1;
            title = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      String found = (String)var10000;
      synchronized (cache) {
         int var8/* $VF was: $i$a$-synchronized-DesktopGenius$about$3 */ = 0;
         cache.put(key, found);
         Unit var21 = Unit.INSTANCE;
         return found;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final Object lineMeaning(
      @NotNull final String title,
      @NotNull final String artist,
      @NotNull final String line,
      @NotNull Continuation<? super DesktopGenius.LineMeaning> $completion
   ) {
      Continuation $continuation;
      label104: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label104;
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
               return DesktopGenius.this.lineMeaning(null, null, null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      String key;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (StringsKt.isBlank(title) || StringsKt.isBlank(artist) || StringsKt.isBlank(line)) {
               return null;
            }

            key = this.canonical(artist) + "|" + this.canonical(title) + "|" + this.canonical(line);
            synchronized (meaningCache) {
               int var8/* $VF was: $i$a$-synchronized-DesktopGenius$lineMeaning$2 */ = 0;
               if (meaningCache.containsKey((Object)key)) {
                  return meaningCache.get((Object)key);
               }

               Unit var21 = Unit.INSTANCE;
            }

            CoroutineContext var24 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(new Function2<CoroutineScope, Continuation<? super DesktopGenius.LineMeaning>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        String var4 = title;
                        String it = artist;
                        String var6 = line;

                        Object $this$invokeSuspend_u24lambda_u240x;
                        try {
                           int var8/* $VF was: $i$a$-runCatching-DesktopGenius$lineMeaning$found$1$1 */ = 0;
                           String var10000 = DesktopGenius.INSTANCE.search(var4, it);
                           DesktopGenius.LineMeaning var18;
                           if (var10000 == null) {
                              var18 = null;
                           } else {
                              String page = var10000;
                              List var19 = DesktopGenius.INSTANCE.referents(page);
                              if (var19 == null) {
                                 var18 = null;
                              } else {
                                 List referents = var19;
                                 DesktopGenius.Referent var20 = DesktopGenius.INSTANCE.bestReferent(referents, var6);
                                 if (var20 == null) {
                                    var18 = null;
                                 } else {
                                    DesktopGenius.Referent referent = var20;
                                    var10000 = DesktopGenius.INSTANCE.annotation(referent.getId());
                                    if (var10000 == null) {
                                       var18 = null;
                                    } else {
                                       String body = var10000;
                                       var18 = new DesktopGenius.LineMeaning(body, page);
                                    }
                                 }
                              }
                           }

                           $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(var18);
                        } catch (Throwable var13) {
                           $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
                        }

                        Object var3x = $this$invokeSuspend_u24lambda_u240x;
                        Throwable var22 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3x);
                        if (var22 != null) {
                           Throwable var15 = var22;
                           Throwable itx = var15;
                           int var17/* $VF was: $i$a$-onFailure-DesktopGenius$lineMeaning$found$1$2 */ = 0;
                           DesktopTrackLog.INSTANCE.log("Line meaning: Genius lookup failed (" + itx.getClass().getSimpleName() + ")");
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

               public final Object invoke(CoroutineScope p1, Continuation<? super DesktopGenius.LineMeaning> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(title);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(artist);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(line);
            $continuation.L$3 = key;
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var24, var10001, $continuation);
            if (var10000 == var13) {
               return var13;
            }
            break;
         case 1:
            key = (String)$continuation.L$3;
            line = (String)$continuation.L$2;
            artist = (String)$continuation.L$1;
            title = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      DesktopGenius.LineMeaning found = (DesktopGenius.LineMeaning)var10000;
      synchronized (meaningCache) {
         int var9/* $VF was: $i$a$-synchronized-DesktopGenius$lineMeaning$3 */ = 0;
         meaningCache.put(key, found);
         Unit var23 = Unit.INSTANCE;
         return found;
      }
   }

   private final String search(String title, String artist) {
      String query = URLEncoder.encode(artist + " " + title, StandardCharsets.UTF_8);
      String var10000 = this.get("https://genius.com/api/search/multi?q=" + query);
      if (var10000 == null) {
         return null;
      }

      String body = var10000;
      DesktopGenius want = this;

      DesktopGenius $this$search_u24lambda_u240;
      try {
         label154: {
            $this$search_u24lambda_u240 = want;
            int var9/* $VF was: $i$a$-runCatching-DesktopGenius$search$sections$1 */ = 0;
            JsonElement var62 = (JsonElement)JsonElementKt.getJsonObject(json.parseToJsonElement(body)).get((Object)"response");
            if (var62 != null) {
               JsonObject var63 = JsonElementKt.getJsonObject(var62);
               if (var63 != null) {
                  JsonElement var64 = (JsonElement)var63.get((Object)"sections");
                  if (var64 != null) {
                     var65 = JsonElementKt.getJsonArray(var64);
                     break label154;
                  }
               }
            }

            var65 = null;
         }

         $this$search_u24lambda_u240 = (DesktopGenius)Result.constructor_impl/* $VF was: constructor-impl */(var65);
      } catch (Throwable var40) {
         $this$search_u24lambda_u240 = (DesktopGenius)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var40));
      }

      Object var41 = $this$search_u24lambda_u240;
      JsonArray var66 = (JsonArray)(Result.isFailure_impl/* $VF was: isFailure-impl */(var41) ? null : var41);
      if (var66 == null) {
         return null;
      }

      JsonArray sections = var66;
      $this$search_u24lambda_u240 = sections;
      int $i$f$mapNotNull = 0;
      Iterable $this$firstOrNull$iv = $this$search_u24lambda_u240;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$firstOrNull$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var18/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         JsonElement section = (JsonElement)element$iv$iv;
         int var20/* $VF was: $i$a$-mapNotNull-DesktopGenius$search$candidates$1 */ = 0;
         JsonObject var67 = section instanceof JsonObject ? (JsonObject)section : null;
         List var68;
         if ((section instanceof JsonObject ? (JsonObject)section : null) == null) {
            var68 = null;
         } else {
            JsonObject record;
            label142: {
               record = var67;
               JsonElement var69 = (JsonElement)record.get((Object)"type");
               if (var69 != null) {
                  JsonPrimitive var70 = JsonElementKt.getJsonPrimitive(var69);
                  if (var70 != null) {
                     var10000 = JsonElementKt.getContentOrNull(var70);
                     break label142;
                  }
               }

               var10000 = null;
            }

            if (!Intrinsics.areEqual(var10000, "song")) {
               var68 = null;
            } else {
               label137: {
                  JsonElement var72 = (JsonElement)record.get((Object)"hits");
                  if (var72 != null) {
                     JsonArray var73 = JsonElementKt.getJsonArray(var72);
                     if (var73 != null) {
                        Iterable $this$mapNotNull$iv = var73;
                        int $i$f$mapNotNullx = 0;
                        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                        var destination$iv$ivx = new ArrayList();
                        int $i$f$mapNotNullTox = 0;
                        Iterable $this$forEach$iv$iv$ivx = $this$mapNotNullTo$iv$iv;
                        int $i$f$forEachx = 0;

                        for (Object element$iv$iv$ivx : $this$forEach$iv$iv$ivx) {
                           Object element$iv$ivx = element$iv$iv$ivx;
                           int var32/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$ivx */ = 0;
                           JsonElement it = (JsonElement)element$iv$ivx;
                           int var34/* $VF was: $i$a$-mapNotNull-DesktopGenius$search$candidates$1$1 */ = 0;
                           JsonElement var35 = (it instanceof JsonObject ? (JsonObject)it : null) != null
                              ? (JsonElement)(it instanceof JsonObject ? (JsonObject)it : null).get((Object)"result")
                              : null;
                           JsonObject var74 = var35 instanceof JsonObject ? (JsonObject)var35 : null;
                           if ((var35 instanceof JsonObject ? (JsonObject)var35 : null) != null) {
                              Object it$iv$iv = var74;
                              int var37/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                              destination$iv$ivx.add(it$iv$iv);
                           }
                        }

                        var68 = (List)destination$iv$ivx;
                        break label137;
                     }
                  }

                  var68 = null;
               }
            }
         }

         if (var68 != null) {
            Object it$iv$iv = var68;
            int var39/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      $this$search_u24lambda_u240 = (Iterable & List)destination$iv$iv;
      $i$f$mapNotNull = 0;
      Iterator var49 = $this$search_u24lambda_u240.iterator();

      while (true) {
         if (var49.hasNext()) {
            destination$iv$iv = (Collection)var49.next();
            List it = (List)destination$iv$iv;
            int var58/* $VF was: $i$a$-firstOrNull-DesktopGenius$search$candidates$2 */ = 0;
            if (it.isEmpty()) {
               continue;
            }

            var75 = destination$iv$iv;
            break;
         }

         var75 = null;
         break;
      }

      List var76 = (List)var75;
      if ((List)var75 == null) {
         return null;
      }

      List candidates = var76;
      String wantx = this.canonical(title);
      $this$firstOrNull$iv = candidates;
      int $i$f$firstOrNull = 0;
      Iterator var56 = $this$firstOrNull$iv.iterator();

      while (true) {
         if (var56.hasNext()) {
            Object element$iv = var56.next();
            JsonObject it = (JsonObject)element$iv;
            int var61/* $VF was: $i$a$-firstOrNull-DesktopGenius$search$best$1 */ = 0;
            DesktopGenius var78 = INSTANCE;
            String var10001 = INSTANCE.text(it, "title");
            if (var10001 == null) {
               var10001 = "";
            }

            if (!Intrinsics.areEqual(var78.canonical(var10001), wantx)) {
               continue;
            }

            var77 = element$iv;
            break;
         }

         var77 = null;
         break;
      }

      JsonObject var79 = (JsonObject)var77;
      if ((JsonObject)var77 == null) {
         var79 = CollectionsKt.first(candidates);
      }

      JsonObject best = var79;
      var10000 = this.text(best, "url");
      if (var10000 != null) {
         String var51 = var10000;
         String it = var51;
         $i$f$mapNotNullTo = 0;
         var10000 = StringsKt.startsWith$default(it, "https://", false, 2, null) ? var51 : null;
      } else {
         var10000 = null;
      }

      return var10000;
   }

   private final String description(String page) {
      String var10000 = this.get(page);
      if (var10000 == null) {
         return null;
      }

      String html = var10000;
      Document document = Jsoup.parse(html, page);
      int var7/* $VF was: $i$a$-let-DesktopGenius$description$block$1 */ = 0;
      Element var30 = document.selectFirst("div[data-testid=song-description]");
      if (var30 == null) {
         var30 = document.selectFirst("[class*=SongBioPreview-desktop__Container]");
      }

      if (var30 == null) {
         return null;
      }

      Element block = var30;
      Elements var31 = block.select("p");
      Intrinsics.checkNotNullExpressionValue(var31, "select(...)");
      Iterable $this$map$iv = var31;
      int $i$f$map = 0;
      Iterable var21 = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var21) {
         Element it = (Element)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int var13/* $VF was: $i$a$-map-DesktopGenius$description$paragraphs$1 */ = 0;
         var10000 = it.text();
         Intrinsics.checkNotNullExpressionValue(var10000, "text(...)");
         var14.add(StringsKt.trim(var10000).toString());
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      int $i$f$filter = 0;
      Iterable var22 = $this$map$iv;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : var22) {
         String it = (String)element$iv$iv;
         int var29/* $VF was: $i$a$-filter-DesktopGenius$description$paragraphs$2 */ = 0;
         if (!StringsKt.isBlank(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List paragraphs = (List)destination$iv$iv;
      Collection var19 = paragraphs;
      Collection var34;
      if (var19.isEmpty()) {
         var7/* $VF was: $i$a$-let-DesktopGenius$description$block$1 */ = 0;
         var10000 = block.text();
         Intrinsics.checkNotNullExpressionValue(var10000, "text(...)");
         var34 = CollectionsKt.listOf(StringsKt.trim(var10000).toString());
      } else {
         var34 = var19;
      }

      String text = StringsKt.trim(
            StringsKt.removeSuffix(StringsKt.removeSuffix(CollectionsKt.joinToString$default(var34, "\n\n", null, null, 0, null, null, 62, null), "…"), "...")
         )
         .toString();
      if (StringsKt.isBlank(text)) {
         return null;
      }

      if (text.length() <= 900) {
         return text;
      }

      String cut = StringsKt.take(text, 900);
      return StringsKt.trim(StringsKt.substringBeforeLast$default(cut, ' ', null, 2, null)).toString() + "…";
   }

   // $VF: Extended synchronized range to monitorexit
   private final List<DesktopGenius.Referent> referents(String page) {
      synchronized (referentCache) {
         int var4/* $VF was: $i$a$-synchronized-DesktopGenius$referents$1 */ = 0;
         if (referentCache.containsKey((Object)page)) {
            return (List<DesktopGenius.Referent>)referentCache.get((Object)page);
         }

         Unit var39 = Unit.INSTANCE;
      }

      String html = this.get(page);
      List var63;
      if (html != null) {
         String it = html;
         int var6/* $VF was: $i$a$-let-DesktopGenius$referents$found$1 */ = 0;
         DesktopGenius $this$referents_u24lambda_u241_u240 = INSTANCE;

         Object $this$referents_u24lambda_u241_u240x;
         try {
            int var9/* $VF was: $i$a$-runCatching-DesktopGenius$referents$found$1$1 */ = 0;
            Elements var10000 = Jsoup.parse(it, page).select("div[data-lyrics-container=true] a[href], div.lyrics a[href]");
            Intrinsics.checkNotNullExpressionValue(var10000, "select(...)");
            List $this$distinctBy$iv = var10000;
            int $i$f$mapNotNull = 0;
            HashSet set$iv = $this$distinctBy$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = set$iv;
            int $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               label156: {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var20/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  Element anchor = (Element)element$iv$iv;
                  int var22/* $VF was: $i$a$-mapNotNull-DesktopGenius$referents$found$1$1$1 */ = 0;
                  String var58 = anchor.attr("href");
                  Intrinsics.checkNotNullExpressionValue(var58, "attr(...)");
                  String var59 = StringsKt.trim(var58).toString();
                  char[] text = new char[]{'/'};
                  String id = StringsKt.substringBefore$default(StringsKt.trimStart(var59, text), '/', null, 2, null);
                  if (id.length() != 0) {
                     CharSequence $this$all$iv = id;
                     int $i$f$all = 0;
                     int var26 = 0;

                     while (true) {
                        if (var26 >= $this$all$iv.length()) {
                           var60 = true;
                           break;
                        }

                        char element$iv = $this$all$iv.charAt(var26);
                        char p0 = element$iv;
                        int var29/* $VF was: $i$a$-all-DesktopGenius$referents$found$1$1$1$1 */ = 0;
                        if (!Character.isDigit(p0)) {
                           var60 = false;
                           break;
                        }

                        var26++;
                     }

                     if (var60) {
                        String var62 = anchor.text();
                        Intrinsics.checkNotNullExpressionValue(var62, "text(...)");
                        String textx = StringsKt.trim(var62).toString();
                        var61 = StringsKt.isBlank(textx) ? null : new DesktopGenius.Referent(id, textx);
                        break label156;
                     }
                  }

                  var61 = null;
               }

               if (var61 != null) {
                  Object it$iv$iv = var61;
                  int var31/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            $this$distinctBy$iv = (Iterable & List)destination$iv$iv;
            $i$f$mapNotNull = 0;
            set$iv = new HashSet();
            destination$iv$iv = new ArrayList();

            for (Object e$iv : $this$distinctBy$iv) {
               DesktopGenius.Referent referent = (DesktopGenius.Referent)e$iv;
               int var55/* $VF was: $i$a$-distinctBy-DesktopGenius$referents$found$1$1$2 */ = 0;
               Object key$iv = TuplesKt.to(referent.getId(), referent.getText());
               if (set$iv.add(key$iv)) {
                  destination$iv$iv.add(e$iv);
               }
            }

            $this$distinctBy$iv = (List)destination$iv$iv;
            List referents = $this$distinctBy$iv;
            int var49/* $VF was: $i$a$-takeIf-DesktopGenius$referents$found$1$1$3 */ = 0;
            $this$referents_u24lambda_u241_u240x = Result.constructor_impl/* $VF was: constructor-impl */(!referents.isEmpty() ? $this$distinctBy$iv : null);
         } catch (Throwable var36) {
            $this$referents_u24lambda_u241_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var36));
         }

         Object var43 = $this$referents_u24lambda_u241_u240x;
         var63 = (List)(Result.isFailure_impl/* $VF was: isFailure-impl */(var43) ? null : var43);
      } else {
         var63 = null;
      }

      List found = var63;
      synchronized (referentCache) {
         int var41/* $VF was: $i$a$-synchronized-DesktopGenius$referents$2 */ = 0;
         referentCache.put(page, found);
         Unit var42 = Unit.INSTANCE;
         return found;
      }
   }

   private final DesktopGenius.Referent bestReferent(List<DesktopGenius.Referent> referents, String line) {
      String want = this.canonical(line);
      if (want.length() == 0) {
         return null;
      }

      Iterable $this$firstOrNull$iv = referents;
      int $i$f$firstOrNull = 0;
      Iterator iterator$iv = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (iterator$iv.hasNext()) {
            Object element$iv = iterator$iv.next();
            DesktopGenius.Referent it = (DesktopGenius.Referent)element$iv;
            int var10/* $VF was: $i$a$-firstOrNull-DesktopGenius$bestReferent$1 */ = 0;
            if (!Intrinsics.areEqual(INSTANCE.canonical(it.getText()), want)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      DesktopGenius.Referent $this$maxByOrNull$iv = (DesktopGenius.Referent)var10000;
      if ($this$maxByOrNull$iv != null) {
         DesktopGenius.Referent it = $this$maxByOrNull$iv;
         int var32/* $VF was: $i$a$-let-DesktopGenius$bestReferent$2 */ = 0;
         return it;
      }

      $this$firstOrNull$iv = referents;
      $i$f$firstOrNull = 0;
      Iterable var27 = $this$firstOrNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var27) {
         DesktopGenius.Referent it = (DesktopGenius.Referent)element$iv$iv;
         int var13/* $VF was: $i$a$-filter-DesktopGenius$bestReferent$3 */ = 0;
         if (StringsKt.contains$default(INSTANCE.canonical(it.getText()), want, false, 2, null)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$firstOrNull$iv = (Iterable & List)destination$iv$iv;
      $i$f$firstOrNull = 0;
      iterator$iv = $this$firstOrNull$iv.iterator();
      if (!iterator$iv.hasNext()) {
         var10000 = null;
      } else {
         Object minElem$iv = iterator$iv.next();
         if (!iterator$iv.hasNext()) {
            var10000 = minElem$iv;
         } else {
            DesktopGenius.Referent it = (DesktopGenius.Referent)minElem$iv;
            int var45/* $VF was: $i$a$-minByOrNull-DesktopGenius$bestReferent$4 */ = 0;
            $i$f$filterTo = INSTANCE.canonical(it.getText()).length();

            do {
               Object e$iv = iterator$iv.next();
               DesktopGenius.Referent itx = (DesktopGenius.Referent)e$iv;
               int var54/* $VF was: $i$a$-minByOrNull-DesktopGenius$bestReferent$4x */ = 0;
               int v$iv = INSTANCE.canonical(itx.getText()).length();
               if ($i$f$filterTo > v$iv) {
                  minElem$iv = e$iv;
                  $i$f$filterTo = v$iv;
               }
            } while (iterator$iv.hasNext());

            var10000 = minElem$iv;
         }
      }

      $this$maxByOrNull$iv = (DesktopGenius.Referent)var10000;
      if ($this$maxByOrNull$iv != null) {
         DesktopGenius.Referent it = $this$maxByOrNull$iv;
         int var31/* $VF was: $i$a$-let-DesktopGenius$bestReferent$5 */ = 0;
         return it;
      }

      Iterable $this$filter$iv = referents;
      int $i$f$filter = 0;
      Iterable var23 = $this$filter$iv;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterTox = 0;

      for (Object element$iv$iv : var23) {
         DesktopGenius.Referent it = (DesktopGenius.Referent)element$iv$iv;
         int var55/* $VF was: $i$a$-filter-DesktopGenius$bestReferent$6 */ = 0;
         if (StringsKt.contains$default(want, INSTANCE.canonical(it.getText()), false, 2, null)) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var var16 = (Iterable & List)destination$iv$ivx;
      int $i$f$maxByOrNull = 0;
      Iterator iterator$ivx = var16.iterator();
      if (!iterator$ivx.hasNext()) {
         var10000 = null;
      } else {
         Object maxElem$iv = iterator$ivx.next();
         if (!iterator$ivx.hasNext()) {
            var10000 = maxElem$iv;
         } else {
            DesktopGenius.Referent it = (DesktopGenius.Referent)maxElem$iv;
            $i$f$filterTo = 0;
            int maxValue$iv = INSTANCE.canonical(it.getText()).length();

            do {
               Object e$iv = iterator$ivx.next();
               DesktopGenius.Referent itx = (DesktopGenius.Referent)e$iv;
               int var53/* $VF was: $i$a$-maxByOrNull-DesktopGenius$bestReferent$7 */ = 0;
               int v$iv = INSTANCE.canonical(itx.getText()).length();
               if (maxValue$iv < v$iv) {
                  maxElem$iv = e$iv;
                  maxValue$iv = v$iv;
               }
            } while (iterator$ivx.hasNext());

            var10000 = maxElem$iv;
         }
      }

      return (DesktopGenius.Referent)var10000;
   }

   // $VF: Extended synchronized range to monitorexit
   private final String annotation(String id) {
      synchronized (annotationCache) {
         int var4/* $VF was: $i$a$-synchronized-DesktopGenius$annotation$1 */ = 0;
         if (annotationCache.containsKey((Object)id)) {
            return (String)annotationCache.get((Object)id);
         }

         Unit var22 = Unit.INSTANCE;
      }

      DesktopGenius var20 = this;

      DesktopGenius $this$annotation_u24lambda_u241;
      try {
         $this$annotation_u24lambda_u241 = var20;
         int var5/* $VF was: $i$a$-runCatching-DesktopGenius$annotation$text$1 */ = 0;
         String var10000 = $this$annotation_u24lambda_u241.get("https://genius.com/api/annotations/" + id);
         if (var10000 == null) {
            var10000 = null;
         } else {
            label154: {
               String body = var10000;
               JsonElement html = (JsonElement)JsonElementKt.getJsonObject(json.parseToJsonElement(body)).get((Object)"response");
               if (html != null) {
                  JsonObject raw = JsonElementKt.getJsonObject(html);
                  if (raw != null) {
                     JsonPrimitive var9 = (JsonElement)raw.get((Object)"annotation");
                     if (var9 != null) {
                        JsonObject var10 = JsonElementKt.getJsonObject(var9);
                        if (var10 != null) {
                           JsonElement it = (JsonElement)var10.get((Object)"body");
                           if (it != null) {
                              JsonObject var12 = JsonElementKt.getJsonObject(it);
                              if (var12 != null) {
                                 JsonObject annotation;
                                 label126: {
                                    annotation = var12;
                                    var9 = (JsonPrimitive)annotation.get((Object)"html");
                                    JsonPrimitive var47 = var9 instanceof JsonPrimitive ? var9 : null;
                                    if ((var9 instanceof JsonPrimitive ? var9 : null) != null) {
                                       var10000 = JsonElementKt.getContentOrNull(var47);
                                       if (var10000 != null) {
                                          String var36 = var10000;
                                          String itx = var36;
                                          int var45/* $VF was: $i$a$-takeIf-DesktopGenius$annotation$text$1$html$1 */ = 0;
                                          var10000 = !StringsKt.isBlank(itx) ? var36 : null;
                                          break label126;
                                       }
                                    }

                                    var10000 = null;
                                 }

                                 String htmlx = var10000;
                                 String var31 = htmlx != null
                                    ? Jsoup.parseBodyFragment(htmlx).text()
                                    : $this$annotation_u24lambda_u241.domText((JsonElement)annotation.get((Object)"dom"));
                                 Intrinsics.checkNotNull(var31);
                                 String rawx = var31;
                                 CharSequence var32 = StringsKt.replace$default(rawx, ' ', ' ', false, 4, null);
                                 Regex var37 = new Regex("[ \\t]+");
                                 String var42 = " ";
                                 CharSequence var33 = var37.replace(var32, var42);
                                 Regex var38 = new Regex(" *\\n *");
                                 String var43 = "\n";
                                 CharSequence var34 = var38.replace(var33, var43);
                                 Regex var39 = new Regex("\\n{3,}");
                                 String var44 = "\n\n";
                                 CharSequence var35 = StringsKt.trim(var39.replace(var34, var44)).toString();
                                 if (StringsKt.isBlank(var35)) {
                                    int var40/* $VF was: $i$a$-ifBlank-DesktopGenius$annotation$text$1$1 */ = 0;
                                    var10000 = null;
                                 } else {
                                    var10000 = var35;
                                 }

                                 var10000 = var10000;
                                 break label154;
                              }
                           }
                        }
                     }
                  }
               }

               var10000 = null;
            }
         }

         $this$annotation_u24lambda_u241 = (DesktopGenius)Result.constructor_impl/* $VF was: constructor-impl */(var10000);
      } catch (Throwable var18) {
         $this$annotation_u24lambda_u241 = (DesktopGenius)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var18));
      }

      Object var21 = $this$annotation_u24lambda_u241;
      String text = (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var21) ? null : var21);
      synchronized (annotationCache) {
         int var26/* $VF was: $i$a$-synchronized-DesktopGenius$annotation$2 */ = 0;
         annotationCache.put(id, text);
         Unit var27 = Unit.INSTANCE;
         return text;
      }
   }

   private final String domText(JsonElement dom) {
      if (dom == null) {
         return "";
      }

      StringBuilder out = new StringBuilder();
      domText$walk(out, dom);
      String var10000 = out.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
      return var10000;
   }

   private final String get(String url) {
      HttpRequest request = HttpRequest.newBuilder(URI.create(url))
         .timeout(Duration.ofSeconds(12L))
         .header("User-Agent", "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)")
         .header("Accept", "text/html,application/json;q=0.9")
         .GET()
         .build();
      HttpResponse response = client.send(request, BodyHandlers.ofString(StandardCharsets.UTF_8));
      int var4 = response.statusCode();
      return (200 <= var4 ? var4 < 300 : false) ? (String)response.body() : null;
   }

   private final String text(JsonObject $this$text, String key) {
      Object var3 = $this$text.get((Object)key);
      JsonPrimitive var10000 = var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null;
      if ((var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null) {
         String var7 = JsonElementKt.getContentOrNull(var10000);
         if (var7 != null) {
            String var4 = var7;
            String it = var4;
            int var6/* $VF was: $i$a$-takeIf-DesktopGenius$text$1 */ = 0;
            return !StringsKt.isBlank(it) ? var4 : null;
         }
      }

      return null;
   }

   private final String canonical(String value) {
      String var2 = value;
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var6 = var2.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var6, "toLowerCase(...)");
      CharSequence var5 = var6;
      Regex var3 = new Regex("[^\\p{L}\\p{N}]");
      String var4 = "";
      return var3.replace(var5, var4);
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      return Unit.INSTANCE;
   }

   private static final void domText$walk(StringBuilder out, JsonElement node) {
      JsonElement var2 = node;
      if (var2 instanceof JsonPrimitive) {
         if (((JsonPrimitive)node).isString()) {
            out.append(((JsonPrimitive)node).getContent());
         }
      } else if (var2 instanceof JsonObject) {
         String var11;
         label51: {
            JsonElement var10000 = (JsonElement)((JsonObject)node).get((Object)"tag");
            if (var10000 != null) {
               JsonPrimitive var10 = JsonElementKt.getJsonPrimitive(var10000);
               if (var10 != null) {
                  var11 = JsonElementKt.getContentOrNull(var10);
                  break label51;
               }
            }

            var11 = null;
         }

         if (var11 == null) {
            var11 = "";
         }

         String tag = var11;
         if (Intrinsics.areEqual(tag, "br")) {
            out.append('\n');
         }

         JsonElement var12 = (JsonElement)((JsonObject)node).get((Object)"children");
         if (var12 != null) {
            JsonArray var13 = JsonElementKt.getJsonArray(var12);
            if (var13 != null) {
               Iterable $this$forEach$iv = var13;
               int $i$f$forEach = 0;

               for (Object element$iv : $this$forEach$iv) {
                  JsonElement it = (JsonElement)element$iv;
                  int var9/* $VF was: $i$a$-forEach-DesktopGenius$domText$walk$1 */ = 0;
                  domText$walk(out, it);
               }
            }
         }

         if (Intrinsics.areEqual(tag, "p") || Intrinsics.areEqual(tag, "li")) {
            out.append("\n\n");
         }
      }
   }

   static {
      HttpClient var10000 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NORMAL).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      client = var10000;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopGenius$LineMeaning;",
            "",
            "text",
            "",
            "url",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            "getText",
            "()Ljava/lang/String;",
            "getUrl",
            "component1",
            "component2",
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
   public static final class LineMeaning {
      @NotNull
      private final String text;
      @NotNull
      private final String url;
      public static final int $stable;

      public LineMeaning(@NotNull String text, @NotNull String url) {
         Intrinsics.checkNotNullParameter(text, "text");
         Intrinsics.checkNotNullParameter(url, "url");
         super();
         this.text = text;
         this.url = url;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      @NotNull
      public final String component1() {
         return this.text;
      }

      @NotNull
      public final String component2() {
         return this.url;
      }

      @NotNull
      public final DesktopGenius.LineMeaning copy(@NotNull String text, @NotNull String url) {
         Intrinsics.checkNotNullParameter(text, "text");
         Intrinsics.checkNotNullParameter(url, "url");
         return new DesktopGenius.LineMeaning(text, url);
      }

      @NotNull
      @Override
      public String toString() {
         return "LineMeaning(text=" + this.text + ", url=" + this.url + ")";
      }

      @Override
      public int hashCode() {
         int result = this.text.hashCode();
         return result * 31 + this.url.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopGenius.LineMeaning var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.text, var2.text) ? false : Intrinsics.areEqual(this.url, var2.url);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopGenius$Referent;",
            "",
            "id",
            "",
            "text",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            "getId",
            "()Ljava/lang/String;",
            "getText",
            "desktopApp"
      }
   )
   private static final class Referent {
      @NotNull
      private final String id;
      @NotNull
      private final String text;

      public Referent(@NotNull String id, @NotNull String text) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(text, "text");
         super();
         this.id = id;
         this.text = text;
      }

      @NotNull
      public final String getId() {
         return this.id;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }
   }
}
