package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0002J\u0016\u0010&\u001a\u0004\u0018\u00010#*\u00020#2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0016\u0010'\u001a\u0004\u0018\u00010#*\u00020#2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0016\u0010(\u001a\u0004\u0018\u00010\u0016*\u00020#2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u001b\u0010)\u001a\u0004\u0018\u00010\u0005*\u00020#2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010*J/\u0010+\u001a\u0004\u0018\u00010\u0016*\u00020#2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00162\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0004\u0018\u00010\u0005*\u00020\u0016H\u0002¢\u0006\u0002\u00102J\f\u0010\u001e\u001a\u00020\u0016*\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArtRepository;",
         "",
         "<init>",
         "()V",
         "CACHE_SIZE",
         "",
         "HERO_WIDTH",
         "LOGO_WIDTH",
         "cache",
         "com/music/bitchord/desktop/DesktopAppleArtistArtRepository$cache$1",
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArtRepository$cache$1;",
         "_updates",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "updates",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getUpdates",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "cached",
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
         "artistName",
         "",
         "isSettled",
         "",
         "artFor",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "lookup",
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArtRepository$Entry;",
         "name",
         "key",
         "parse",
         "html",
         "pageUrl",
         "findHeader",
         "Lkotlinx/serialization/json/JsonObject;",
         "node",
         "Lkotlinx/serialization/json/JsonElement;",
         "obj",
         "dict",
         "text",
         "int",
         "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;",
         "image",
         "width",
         "format",
         "aspect",
         "",
         "(Lkotlinx/serialization/json/JsonObject;ILjava/lang/String;Ljava/lang/Float;)Ljava/lang/String;",
         "toArgb",
         "(Ljava/lang/String;)Ljava/lang/Integer;",
         "Entry",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopAppleArtistArt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleArtistArt.kt\ncom/music/bitchord/desktop/DesktopAppleArtistArtRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,202:1\n1#2:203\n184#3,2:204\n*S KotlinDebug\n*F\n+ 1 DesktopAppleArtistArt.kt\ncom/music/bitchord/desktop/DesktopAppleArtistArtRepository\n*L\n94#1:204,2\n*E\n"
)
public final class DesktopAppleArtistArtRepository {
   @NotNull
   public static final DesktopAppleArtistArtRepository INSTANCE = new DesktopAppleArtistArtRepository();
   private static final int CACHE_SIZE = 96;
   private static final int HERO_WIDTH = 1600;
   private static final int LOGO_WIDTH = 1000;
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, DesktopAppleArtistArtRepository.Entry>() {
      @Override
      protected boolean removeEldestEntry(java.util.Map.Entry<String, DesktopAppleArtistArtRepository.Entry> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 96;
      }
   };
   @NotNull
   private static final MutableStateFlow<Integer> _updates = StateFlowKt.MutableStateFlow(0);
   @NotNull
   private static final StateFlow<Integer> updates = _updates;
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopAppleArtistArtRepository::json$lambda$0, 1, null);
   public static final int $stable = 8;

   private DesktopAppleArtistArtRepository() {
   }

   @NotNull
   public final StateFlow<Integer> getUpdates() {
      return updates;
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final DesktopAppleArtistArt cached(@NotNull String artistName) {
      Intrinsics.checkNotNullParameter(artistName, "artistName");
      DesktopAppleArtistArtRepository.Entry var10000;
      synchronized (cache) {
         int var3/* $VF was: $i$a$-synchronized-DesktopAppleArtistArtRepository$cached$1 */ = 0;
         DesktopAppleArtistArtRepository.Entry var6 = (DesktopAppleArtistArtRepository.Entry)cache.get((Object)INSTANCE.key(artistName));
         var10000 = var6;
      }

      return var10000 != null ? var10000.getArt() : null;
   }

   // $VF: Extended synchronized range to monitorexit
   public final boolean isSettled(@NotNull String artistName) {
      Intrinsics.checkNotNullParameter(artistName, "artistName");
      synchronized (cache) {
         int var3/* $VF was: $i$a$-synchronized-DesktopAppleArtistArtRepository$isSettled$1 */ = 0;
         DesktopAppleArtistArtRepository.Entry var10000 = (DesktopAppleArtistArtRepository.Entry)cache.get((Object)INSTANCE.key(artistName));
         return var10000 != null ? var10000.reusable() : false;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final Object artFor(@NotNull final String artistName, @NotNull Continuation<? super DesktopAppleArtistArt> $completion) {
      Continuation $continuation;
      label60: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label60;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopAppleArtistArtRepository.this.artFor(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      final String key;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            key = this.key(artistName);
            if (key.length() == 0) {
               return null;
            }

            synchronized (cache) {
               int var7/* $VF was: $i$a$-synchronized-DesktopAppleArtistArtRepository$artFor$2 */ = 0;
               DesktopAppleArtistArtRepository.Entry var18 = (DesktopAppleArtistArtRepository.Entry)cache.get((Object)key);
               var10000 = var18;
            }

            if (var10000 != null) {
               DesktopAppleArtistArtRepository.Entry it = var10000;
               int var19/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$artFor$3 */ = 0;
               if (it.reusable()) {
                  return it.getArt();
               }
            }

            CoroutineContext var23 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super DesktopAppleArtistArtRepository.Entry>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           String var4 = artistName;
                           String var5 = key;

                           Throwable it;
                           try {
                              int var7/* $VF was: $i$a$-runCatching-DesktopAppleArtistArtRepository$artFor$entry$1$1 */ = 0;
                              it = (Throwable)Result.constructor_impl/* $VF was: constructor-impl */(
                                 DesktopAppleArtistArtRepository.INSTANCE.lookup(DesktopAppleArtistArtKt.canonicalAppleArtistName(var4), var5)
                              );
                           } catch (Throwable var8) {
                              it = (Throwable)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
                           }

                           Object var3x = it;
                           var4 = artistName;
                           Throwable var10000 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3x);
                           if (var10000 != null) {
                              Throwable var11 = var10000;
                              it = var11;
                              int var13/* $VF was: $i$a$-onFailure-DesktopAppleArtistArtRepository$artFor$entry$1$2 */ = 0;
                              DesktopTrackLog.INSTANCE.log("Apple artist: lookup failed for " + var4 + " (" + it.getClass().getSimpleName() + ")");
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

                  public final Object invoke(CoroutineScope p1, Continuation<? super DesktopAppleArtistArtRepository.Entry> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(artistName);
            $continuation.L$1 = key;
            $continuation.label = 1;
            var10000 = (DesktopAppleArtistArtRepository.Entry)BuildersKt.withContext(var23, var10001, $continuation);
            if (var10000 == var11) {
               return var11;
            }
            break;
         case 1:
            key = (String)$continuation.L$1;
            artistName = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopAppleArtistArtRepository.Entry)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var10000 = var10000;
      if (var10000 == null) {
         return null;
      }

      DesktopAppleArtistArtRepository.Entry entry = var10000;
      synchronized (cache) {
         int var20/* $VF was: $i$a$-synchronized-DesktopAppleArtistArtRepository$artFor$4 */ = 0;
         cache.put(key, entry);
         Unit var21 = Unit.INSTANCE;
      }

      MutableStateFlow var5 = _updates;
      int var17 = ((Number)var5.getValue()).intValue();
      var5.setValue(Boxing.boxInt(var17 + 1));
      return entry.getArt();
   }

   private final DesktopAppleArtistArtRepository.Entry lookup(String name, String key) {
      String var10000 = DesktopCanvasSourcesKt.canvasGet$default(
         "https://itunes.apple.com/search?term=" + URLEncoder.encode(name, StandardCharsets.UTF_8) + "&entity=musicArtist&limit=8&country=gb", null, 2, null
      );
      if (var10000 == null) {
         return null;
      }

      String search = var10000;
      JsonElement $i$f$firstOrNull = json.parseToJsonElement(search);
      JsonElement html = ($i$f$firstOrNull instanceof JsonObject ? (JsonObject)$i$f$firstOrNull : null) != null
         ? (JsonElement)($i$f$firstOrNull instanceof JsonObject ? (JsonObject)$i$f$firstOrNull : null).get((Object)"results")
         : null;
      JsonArray var26 = html instanceof JsonArray ? (JsonArray)html : null;
      if ((html instanceof JsonArray ? (JsonArray)html : null) == null) {
         return null;
      }

      JsonArray results = var26;
      Sequence $this$firstOrNull$iv = SequencesKt.mapNotNull(CollectionsKt.asSequence(results), DesktopAppleArtistArtRepository::lookup$lambda$0);
      int $i$f$firstOrNullx = 0;
      Iterator p0 = $this$firstOrNull$iv.iterator();

      while (true) {
         if (p0.hasNext()) {
            Object element$iv = p0.next();
            JsonObject it = (JsonObject)element$iv;
            int var12/* $VF was: $i$a$-firstOrNull-DesktopAppleArtistArtRepository$lookup$page$2 */ = 0;
            var10000 = INSTANCE.text(it, "artistName");
            if (!Intrinsics.areEqual(var10000 != null ? INSTANCE.key(var10000) : null, key)) {
               continue;
            }

            var27 = element$iv;
            break;
         }

         var27 = null;
         break;
      }

      JsonObject var15 = (JsonObject)var27;
      if (var15 != null) {
         label72: {
            JsonObject hit = var15;
            int var21/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$lookup$page$3 */ = 0;
            var10000 = INSTANCE.text(hit, "artistLinkUrl");
            if (var10000 != null) {
               var10000 = StringsKt.substringBefore$default(var10000, '?', null, 2, null);
               if (var10000 != null) {
                  String var23 = var10000;
                  String it = var23;
                  int var13/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$lookup$page$3$1 */ = 0;
                  var10000 = !StringsKt.isBlank(it) ? var23 : null;
                  if (var10000 != null) {
                     break label72;
                  }
               }
            }

            var10000 = INSTANCE.text(hit, "artistId");
            if (var10000 != null) {
               String it = var10000;
               int var14/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$lookup$page$3$2 */ = 0;
               var10000 = "https://music.apple.com/gb/artist/" + it;
            } else {
               var10000 = null;
            }
         }

         String var17 = var10000;
         if (var17 != null) {
            String page = var17;
            var10000 = DesktopCanvasSourcesKt.canvasGet$default(page, null, 2, null);
            if (var10000 == null) {
               return null;
            }

            String htmlx = var10000;
            DesktopAppleArtistArt var34 = this.parse(htmlx, page);
            DesktopAppleArtistArtRepository.Entry var35;
            if (var34 != null) {
               DesktopAppleArtistArt p0x = var34;
               int var22/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$lookup$2 */ = 0;
               var35 = new DesktopAppleArtistArtRepository.Entry(p0x, 0L, 2, null);
            } else {
               var35 = null;
            }

            return var35;
         }
      }

      return new DesktopAppleArtistArtRepository.Entry(null, 0L, 2, null);
   }

   private final DesktopAppleArtistArt parse(String html, String pageUrl) {
      int marker = StringsKt.indexOf$default(html, "id=\"serialized-server-data\"", 0, false, 6, null);
      if (marker < 0) {
         return null;
      }

      int start = StringsKt.indexOf$default(html, '>', marker, false, 4, null) + 1;
      int end = StringsKt.indexOf$default(html, "</script>", start, false, 4, null);
      if (start > 0 && end >= 0) {
         Json var10001 = json;
         String var10002 = html.substring(start, end);
         Intrinsics.checkNotNullExpressionValue(var10002, "substring(...)");
         JsonObject var10000 = this.findHeader(var10001.parseToJsonElement(var10002));
         if (var10000 == null) {
            return null;
         }

         JsonObject header;
         String expectedId;
         label214: {
            header = var10000;
            expectedId = StringsKt.substringAfterLast$default(StringsKt.substringBefore$default(pageUrl, '?', null, 2, null), '/', null, 2, null);
            var10000 = this.obj(header, "contentDescriptor");
            if (var10000 != null) {
               var10000 = this.obj(var10000, "identifiers");
               if (var10000 != null) {
                  var64 = this.text(var10000, "storeAdamID");
                  break label214;
               }
            }

            var64 = null;
         }

         String headerId = var64;
         if (headerId != null && !Intrinsics.areEqual(headerId, expectedId)) {
            return null;
         }

         JsonObject logo = this.dict(header, "artistLogo");
         JsonObject wideStill = this.dict(header, "wideArtwork");
         var10000 = this.dict(header, "circleArtwork");
         if (var10000 == null) {
            var10000 = this.dict(header, "artwork");
         }

         JsonObject portrait = var10000;
         var10000 = wideStill;
         if (wideStill == null) {
            var10000 = portrait;
            if (portrait == null) {
               var10000 = this.dict(header, "colorBackdropArtwork");
            }
         }

         JsonObject still = var10000;
         var10000 = this.dict(header, "wideVideoArtwork");
         if (var10000 != null) {
            JsonObject it = var10000;
            int var17/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$parse$wideClip$1 */ = 0;
            var10000 = INSTANCE.obj(it, "motionArtistFullscreen16x9");
            if (var10000 == null) {
               var10000 = INSTANCE.obj(it, "motionArtistWide16x9");
            }
         } else {
            var10000 = null;
         }

         JsonObject wideClip;
         JsonObject squareClip;
         label203: {
            wideClip = var10000;
            var10000 = this.dict(header, "videoArtwork");
            squareClip = var10000 != null ? this.obj(var10000, "motionArtistSquare1x1") : null;
            if (wideClip != null) {
               String var70 = this.text(wideClip, "video");
               if (var70 != null) {
                  String var51 = var70;
                  String it = var51;
                  int var19/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$parse$wideVideo$1 */ = 0;
                  var71 = StringsKt.startsWith$default(it, "http", false, 2, null) ? var51 : null;
                  break label203;
               }
            }

            var71 = null;
         }

         String wideVideo;
         label198: {
            wideVideo = var71;
            if (squareClip != null) {
               String var72 = this.text(squareClip, "video");
               if (var72 != null) {
                  String var53 = var72;
                  String it = var53;
                  int var20/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$parse$squareVideo$1 */ = 0;
                  var73 = StringsKt.startsWith$default(it, "http", false, 2, null) ? var53 : null;
                  break label198;
               }
            }

            var73 = null;
         }

         String squareVideo;
         label193: {
            squareVideo = var73;
            if (wideClip != null) {
               var10000 = this.obj(wideClip, "previewFrame");
               if (var10000 != null) {
                  JsonObject it = var10000;
                  int var22/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$parse$heroSource$1 */ = 0;
                  var10000 = wideVideo != null ? it : null;
                  if ((wideVideo != null ? it : null) != null) {
                     break label193;
                  }
               }
            }

            var10000 = still;
            if (still == null) {
               var10000 = squareClip != null ? this.obj(squareClip, "previewFrame") : null;
               if (var10000 == null) {
                  return null;
               }
            }
         }

         JsonObject heroSource;
         label186: {
            heroSource = var10000;
            if (portrait != null) {
               JsonObject it = portrait;
               int var60/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$parse$portraitUrl$1 */ = 0;
               var10000 = wideVideo == null && squareVideo == null && wideStill == null ? it : null;
               if ((wideVideo == null && squareVideo == null && wideStill == null ? it : null) != null) {
                  var77 = image$default(this, var10000, 380, "jpg", null, 4, null);
                  break label186;
               }
            }

            var77 = null;
         }

         String portraitUrl = var77;
         String var78 = image$default(this, heroSource, portraitUrl != null ? 600 : 1600, "jpg", null, 4, null);
         if (var78 == null) {
            return null;
         }

         String heroUrl;
         label173: {
            heroUrl = var78;
            if (logo != null) {
               Integer var79 = this.int(logo, "width");
               if (var79 != null) {
                  var80 = var79;
                  break label173;
               }
            }

            var80 = 0;
         }

         int logoW;
         label168: {
            logoW = var80;
            if (logo != null) {
               Integer var81 = this.int(logo, "height");
               if (var81 != null) {
                  var82 = var81;
                  break label168;
               }
            }

            var82 = 0;
         }

         JsonObject colours;
         String logoUrl;
         label225: {
            int logoH = var82;
            logoUrl = logo != null && logoW > 0 && logoH > 0 ? this.image(logo, 1000, "png", 3.0F) : null;
            colours = heroSource;
            String var83 = this.text(colours, "bgColor");
            if (var83 != null) {
               Integer var84 = this.toArgb(var83);
               if (var84 != null) {
                  var87 = var84;
                  break label225;
               }
            }

            label152: {
               if (still != null) {
                  String var85 = this.text(still, "bgColor");
                  if (var85 != null) {
                     var86 = this.toArgb(var85);
                     break label152;
                  }
               }

               var86 = null;
            }

            var87 = var86 != null ? var86 : -14737633;
         }

         int background;
         label147: {
            background = var87;
            String var88 = this.text(colours, "textColor1");
            if (var88 != null) {
               Integer var89 = this.toArgb(var88);
               if (var89 != null) {
                  var90 = var89;
                  break label147;
               }
            }

            var90 = -1;
         }

         int accent = var90;
         String var91 = heroUrl;
         String var92 = portraitUrl;
         var10002 = wideVideo;
         String var10003 = squareVideo;
         String var10004 = logoUrl;
         float var10005 = 3.0F;
         int var10006 = background;
         int var10007 = accent;
         String var10008 = this.text(header, "keyColor");
         Integer var94 = var10008 != null ? this.toArgb(var10008) : null;
         String var10009 = this.text(header, "bio");
         if (var10009 != null) {
            String var26 = var10009;
            String it = var26;
            Integer var37 = var94;
            int var36 = accent;
            int var35 = background;
            float var34 = 3.0F;
            String var33 = logoUrl;
            String var32 = squareVideo;
            String var31 = wideVideo;
            String var30 = portraitUrl;
            String var29 = heroUrl;
            int var28/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$parse$1 */ = 0;
            boolean var38 = !StringsKt.isBlank(it);
            var91 = var29;
            var92 = var30;
            var10002 = var31;
            var10003 = var32;
            var10004 = var33;
            var10005 = var34;
            var10006 = var35;
            var10007 = var36;
            var94 = var37;
            var10009 = var38 ? var26 : null;
         } else {
            var10009 = null;
         }

         String var39 = pageUrl;
         String var40 = var10009;
         Integer var41 = var94;
         int var42 = var10007;
         int var43 = var10006;
         float var44 = var10005;
         String var45 = var10004;
         String var46 = var10003;
         String var47 = var10002;
         String var48 = var92;
         String var49 = var91;
         return new DesktopAppleArtistArt(var49, var48, var47, var46, var45, var44, var43, var42, var41, var40, var39);
      } else {
         return null;
      }
   }

   private final JsonObject findHeader(JsonElement node) {
      JsonElement var2 = node;
      if (var2 instanceof JsonObject) {
         if (((JsonObject)node).containsKey((Object)"artistLogo")
            && (
               this.dict((JsonObject)node, "artwork") != null
                  || this.dict((JsonObject)node, "wideArtwork") != null
                  || this.dict((JsonObject)node, "circleArtwork") != null
                  || this.dict((JsonObject)node, "wideVideoArtwork") != null
            )) {
            return (JsonObject)node;
         }

         for (JsonElement child : ((JsonObject)node).values()) {
            JsonObject var5 = this.findHeader(child);
            if (var5 != null) {
               JsonObject it = var5;
               int var7/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$findHeader$1 */ = 0;
               return it;
            }
         }
      } else if (var2 instanceof JsonArray) {
         for (JsonElement child : (JsonArray)node) {
            JsonObject var10 = this.findHeader(child);
            if (var10 != null) {
               JsonObject it = var10;
               int var12/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$findHeader$2 */ = 0;
               return it;
            }
         }
      }

      return null;
   }

   private final JsonObject obj(JsonObject $this$obj, String key) {
      Object var3 = $this$obj.get((Object)key);
      return var3 instanceof JsonObject ? (JsonObject)var3 : null;
   }

   private final JsonObject dict(JsonObject $this$dict, String key) {
      JsonObject var10000 = this.obj($this$dict, key);
      return var10000 != null ? this.obj(var10000, "dictionary") : null;
   }

   private final String text(JsonObject $this$text, String key) {
      Object var3 = $this$text.get((Object)key);
      JsonPrimitive var10000 = var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null;
      if ((var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null) {
         JsonPrimitive var4 = var10000;
         JsonPrimitive it = var4;
         int var6/* $VF was: $i$a$-takeUnless-DesktopAppleArtistArtRepository$text$1 */ = 0;
         var10000 = !(it instanceof JsonNull) ? var4 : null;
         if ((!(it instanceof JsonNull) ? var4 : null) != null) {
            return JsonElementKt.getContentOrNull(var10000);
         }
      }

      return null;
   }

   private final Integer int(JsonObject $this$int, String key) {
      Object var3 = $this$int.get((Object)key);
      return (var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null
         ? JsonElementKt.getIntOrNull(var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null)
         : null;
   }

   private final String image(JsonObject $this$image, int width, String format, Float aspect) {
      String var10000 = this.text($this$image, "url");
      if (var10000 != null) {
         String outW = var10000;
         String it = outW;
         int var10/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$template$1 */ = 0;
         var10000 = StringsKt.contains$default(it, "{w}", false, 2, null) ? outW : null;
         if (var10000 != null) {
            String template = var10000;
            Integer var20 = this.int($this$image, "width");
            if (var20 != null) {
               Integer var14 = var20;
               var10/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$template$1 */ = var14.intValue();
               int var11/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$w$1 */ = 0;
               Integer var21 = var10/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$template$1 */ > 0 ? var14 : null;
               if ((var10/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$template$1 */ > 0 ? var14 : null) != null) {
                  int w = var21;
                  Integer var22 = this.int($this$image, "height");
                  if (var22 != null) {
                     Integer var17 = var22;
                     var11/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$w$1 */ = var17.intValue();
                     int var12/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$h$1 */ = 0;
                     Integer var23 = var11/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$w$1 */ > 0 ? var17 : null;
                     if ((var11/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$image$w$1 */ > 0 ? var17 : null) != null) {
                        int h = var23;
                        int var13 = Math.min(width, w);
                        int outH = aspect != null ? (int)(var13 / aspect) : (int)((long)var13 * h / w);
                        return StringsKt.replace$default(
                           StringsKt.replace$default(
                              StringsKt.replace$default(
                                 StringsKt.replace$default(template, "{w}", String.valueOf(var13), false, 4, null), "{h}", String.valueOf(outH), false, 4, null
                              ),
                              "{c}",
                              "bb",
                              false,
                              4,
                              null
                           ),
                           "{f}",
                           format,
                           false,
                           4,
                           null
                        );
                     }
                  }

                  return null;
               }
            }

            return null;
         }
      }

      return null;
   }

   private final Integer toArgb(String $this$toArgb) {
      String var2 = $this$toArgb;
      String it = var2;
      int var4/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$toArgb$1 */ = 0;
      String var10000 = it.length() == 6 ? var2 : null;
      if (var10000 != null) {
         Integer var7 = StringsKt.toIntOrNull(var10000, 16);
         if (var7 != null) {
            var4/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$toArgb$1 */ = var7.intValue();
            int var5/* $VF was: $i$a$-let-DesktopAppleArtistArtRepository$toArgb$2 */ = 0;
            return 0xFF000000 | var4/* $VF was: $i$a$-takeIf-DesktopAppleArtistArtRepository$toArgb$1 */;
         }
      }

      return null;
   }

   private final String key(String $this$key) {
      String var10000 = Normalizer.normalize(DesktopAppleArtistArtKt.canonicalAppleArtistName($this$key), Form.NFD);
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

   private static final JsonObject lookup$lambda$0(JsonElement it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it instanceof JsonObject ? (JsonObject)it : null;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopAppleArtistArtRepository$Entry;",
            "",
            "art",
            "Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
            "time",
            "",
            "<init>",
            "(Lcom/music/bitchord/desktop/DesktopAppleArtistArt;J)V",
            "getArt",
            "()Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
            "getTime",
            "()J",
            "reusable",
            "",
            "desktopApp"
      }
   )
   private static final class Entry {
      @Nullable
      private final DesktopAppleArtistArt art;
      private final long time;

      public Entry(@Nullable DesktopAppleArtistArt art, long time) {
         this.art = art;
         this.time = time;
      }

      @Nullable
      public final DesktopAppleArtistArt getArt() {
         return this.art;
      }

      public final long getTime() {
         return this.time;
      }

      public final boolean reusable() {
         return this.art != null || System.currentTimeMillis() - this.time < 300000L;
      }
   }
}
