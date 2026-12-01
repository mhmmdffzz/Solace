package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0000*\u0001\u0018\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001cJ\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\"J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010%\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019RN\u0010\u001a\u001aB\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u001c0\u001c\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\b0\b \u0014* \u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u001c0\u001c\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\b0\b\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000¨\u0006+",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSponsorBlock;",
         "",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "_enabled",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "enabled",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getEnabled",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "setEnabled",
         "",
         "value",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "httpClient",
         "Ljava/net/http/HttpClient;",
         "kotlin.jvm.PlatformType",
         "CACHE_ENTRIES",
         "",
         "cache",
         "com/music/bitchord/desktop/DesktopSponsorBlock$cache$1",
         "Lcom/music/bitchord/desktop/DesktopSponsorBlock$cache$1;",
         "inFlight",
         "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;",
         "",
         "segmentsFor",
         "",
         "Lcom/music/bitchord/desktop/SponsorSegment;",
         "videoId",
         "load",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "fetch",
         "parse",
         "body",
         "API",
         "CATEGORIES",
         "KEY_ENABLED",
         "MIN_SEGMENT_MS",
         "",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSponsorBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSponsorBlock.kt\ncom/music/bitchord/desktop/DesktopSponsorBlock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1#2:109\n1#2:121\n1795#3,10:110\n2068#3:120\n2069#3:122\n1805#3:123\n1221#3:124\n*S KotlinDebug\n*F\n+ 1 DesktopSponsorBlock.kt\ncom/music/bitchord/desktop/DesktopSponsorBlock\n*L\n89#1:121\n89#1:110,10\n89#1:120\n89#1:122\n89#1:123\n100#1:124\n*E\n"
)
public final class DesktopSponsorBlock {
   @NotNull
   public static final DesktopSponsorBlock INSTANCE = new DesktopSponsorBlock();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final MutableStateFlow<Boolean> _enabled = StateFlowKt.MutableStateFlow(persistence.boolean("sponsorblock_enabled", true));
   @NotNull
   private static final StateFlow<Boolean> enabled = _enabled;
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopSponsorBlock::json$lambda$0, 1, null);
   private static final HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).build();
   private static final int CACHE_ENTRIES = 2048;
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, List<? extends SponsorSegment>>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, List<SponsorSegment>> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 2048;
      }
   };
   private static final KeySetView<String, Boolean> inFlight = ConcurrentHashMap.newKeySet();
   @NotNull
   private static final String API = "https://api.sponsor.ajay.app/api/skipSegments";
   @NotNull
   private static final String CATEGORIES = "[\"music_offtopic\"]";
   @NotNull
   private static final String KEY_ENABLED = "sponsorblock_enabled";
   private static final long MIN_SEGMENT_MS = 1000L;
   public static final int $stable = 8;

   private DesktopSponsorBlock() {
   }

   @NotNull
   public final StateFlow<Boolean> getEnabled() {
      return enabled;
   }

   public final void setEnabled(boolean value) {
      _enabled.setValue(value);
      persistence.saveBoolean("sponsorblock_enabled", value);
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final List<SponsorSegment> segmentsFor(@NotNull String videoId) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      List var10000;
      synchronized (cache) {
         int var3/* $VF was: $i$a$-synchronized-DesktopSponsorBlock$segmentsFor$1 */ = 0;
         List var6 = (List)cache.get((Object)videoId);
         var10000 = var6;
      }

      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   @Nullable
   public final Object load(@NotNull String param1, @NotNull Continuation<? super Unit> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/music/bitchord/desktop/DesktopSponsorBlock$load$1
      // 004: ifeq 027
      // 007: aload 2
      // 008: checkcast com/music/bitchord/desktop/DesktopSponsorBlock$load$1
      // 00b: astore 9
      // 00d: aload 9
      // 00f: getfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 9
      // 01a: dup
      // 01b: getfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.label I
      // 024: goto 032
      // 027: new com/music/bitchord/desktop/DesktopSponsorBlock$load$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 2
      // 02d: invokespecial com/music/bitchord/desktop/DesktopSponsorBlock$load$1.<init> (Lcom/music/bitchord/desktop/DesktopSponsorBlock;Lkotlin/coroutines/Continuation;)V
      // 030: astore 9
      // 032: aload 9
      // 034: getfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.result Ljava/lang/Object;
      // 037: astore 8
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 10
      // 03e: aload 9
      // 040: getfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.label I
      // 043: tableswitch 228 0 1 21 123
      // 058: aload 8
      // 05a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 05d: aload 1
      // 05e: checkcast java/lang/CharSequence
      // 061: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 064: ifne 08f
      // 067: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.cache Lcom/music/bitchord/desktop/DesktopSponsorBlock$cache$1;
      // 06a: astore 4
      // 06c: aload 4
      // 06e: monitorenter
      // 06f: nop
      // 070: bipush 0
      // 071: istore 5
      // 073: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.cache Lcom/music/bitchord/desktop/DesktopSponsorBlock$cache$1;
      // 076: aload 1
      // 077: invokevirtual com/music/bitchord/desktop/DesktopSponsorBlock$cache$1.containsKey (Ljava/lang/Object;)Z
      // 07a: istore 5
      // 07c: aload 4
      // 07e: monitorexit
      // 07f: iload 5
      // 081: goto 08c
      // 084: astore 6
      // 086: aload 4
      // 088: monitorexit
      // 089: aload 6
      // 08b: athrow
      // 08c: ifeq 093
      // 08f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 092: areturn
      // 093: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.inFlight Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // 096: aload 1
      // 097: invokevirtual java/util/concurrent/ConcurrentHashMap$KeySetView.add (Ljava/lang/Object;)Z
      // 09a: ifne 0a1
      // 09d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 0a0: areturn
      // 0a1: nop
      // 0a2: aload 0
      // 0a3: aload 1
      // 0a4: aload 9
      // 0a6: aload 9
      // 0a8: aload 1
      // 0a9: putfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.L$0 Ljava/lang/Object;
      // 0ac: aload 9
      // 0ae: bipush 1
      // 0af: putfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.label I
      // 0b2: invokespecial com/music/bitchord/desktop/DesktopSponsorBlock.fetch (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0b5: dup
      // 0b6: aload 10
      // 0b8: if_acmpne 0cf
      // 0bb: aload 10
      // 0bd: areturn
      // 0be: aload 9
      // 0c0: getfield com/music/bitchord/desktop/DesktopSponsorBlock$load$1.L$0 Ljava/lang/Object;
      // 0c3: checkcast java/lang/String
      // 0c6: astore 1
      // 0c7: nop
      // 0c8: aload 8
      // 0ca: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0cd: aload 8
      // 0cf: checkcast java/util/List
      // 0d2: astore 3
      // 0d3: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.cache Lcom/music/bitchord/desktop/DesktopSponsorBlock$cache$1;
      // 0d6: astore 5
      // 0d8: aload 5
      // 0da: monitorenter
      // 0db: nop
      // 0dc: bipush 0
      // 0dd: istore 6
      // 0df: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.cache Lcom/music/bitchord/desktop/DesktopSponsorBlock$cache$1;
      // 0e2: checkcast java/util/Map
      // 0e5: aload 1
      // 0e6: aload 3
      // 0e7: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0ec: pop
      // 0ed: nop
      // 0ee: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 0f1: astore 6
      // 0f3: aload 5
      // 0f5: monitorexit
      // 0f6: goto 101
      // 0f9: astore 7
      // 0fb: aload 5
      // 0fd: monitorexit
      // 0fe: aload 7
      // 100: athrow
      // 101: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.inFlight Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // 104: aload 1
      // 105: invokevirtual java/util/concurrent/ConcurrentHashMap$KeySetView.remove (Ljava/lang/Object;)Z
      // 108: pop
      // 109: goto 123
      // 10c: astore 3
      // 10d: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.inFlight Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // 110: aload 1
      // 111: invokevirtual java/util/concurrent/ConcurrentHashMap$KeySetView.remove (Ljava/lang/Object;)Z
      // 114: pop
      // 115: goto 123
      // 118: astore 3
      // 119: getstatic com/music/bitchord/desktop/DesktopSponsorBlock.inFlight Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // 11c: aload 1
      // 11d: invokevirtual java/util/concurrent/ConcurrentHashMap$KeySetView.remove (Ljava/lang/Object;)Z
      // 120: pop
      // 121: aload 3
      // 122: athrow
      // 123: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 126: areturn
      // 127: new java/lang/IllegalStateException
      // 12a: dup
      // 12b: ldc "call to 'resume' before 'invoke' with coroutine"
      // 12d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 130: athrow
      // try (42 -> 49): 53 null
      // try (53 -> 54): 53 null
      // try (97 -> 109): 112 null
      // try (112 -> 113): 112 null
      // try (67 -> 78): 122 java/lang/Exception
      // try (87 -> 117): 122 java/lang/Exception
      // try (67 -> 78): 128 null
      // try (87 -> 117): 128 null
      // try (122 -> 123): 128 null
      // try (128 -> 129): 128 null
   }

   private final Object fetch(final String videoId, Continuation<? super List<SponsorSegment>> $completion) {
      return BuildersKt.withContext(
         Dispatchers.getIO(),
         (Function2)(
            new Function2<CoroutineScope, Continuation<? super List<? extends SponsorSegment>>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        String url = "https://api.sponsor.ajay.app/api/skipSegments?videoID="
                           + URLEncoder.encode(videoId, "UTF-8")
                           + "&categories="
                           + URLEncoder.encode("[\"music_offtopic\"]", "UTF-8");
                        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                           .timeout(Duration.ofSeconds(15L))
                           .header("Accept", "application/json")
                           .GET()
                           .build();
                        HttpResponse response = DesktopSponsorBlock.httpClient.send(request, BodyHandlers.ofString());
                        int var5 = response.statusCode();
                        List var10000;
                        if (200 <= var5 ? var5 >= 300 : true) {
                           var10000 = CollectionsKt.emptyList();
                        } else {
                           DesktopSponsorBlock var6 = DesktopSponsorBlock.INSTANCE;
                           Object var10001 = response.body();
                           Intrinsics.checkNotNullExpressionValue(var10001, "body(...)");
                           var10000 = var6.parse((String)var10001);
                        }

                        return var10000;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return new <anonymous constructor>($completionx);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super List<SponsorSegment>> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   private final List<SponsorSegment> parse(String body) {
      DesktopSponsorBlock var2 = this;

      DesktopSponsorBlock $this$parse_u24lambda_u240;
      try {
         $this$parse_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopSponsorBlock$parse$1 */ = 0;
         JsonElement $i$f$sortedBy = json.parseToJsonElement(body);
         JsonArray var10000 = $i$f$sortedBy instanceof JsonArray ? (JsonArray)$i$f$sortedBy : null;
         List var47;
         if (($i$f$sortedBy instanceof JsonArray ? (JsonArray)$i$f$sortedBy : null) == null) {
            var47 = CollectionsKt.emptyList();
         } else {
            JsonArray array = var10000;
            Iterable $this$mapNotNull$iv = array;
            int $i$f$mapNotNull = 0;
            Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            int $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               JsonObject obj;
               label67: {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var16/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  JsonElement entry = (JsonElement)element$iv$iv;
                  int var18/* $VF was: $i$a$-mapNotNull-DesktopSponsorBlock$parse$1$1 */ = 0;
                  obj = JsonElementKt.getJsonObject(entry);
                  JsonElement var39 = (JsonElement)obj.get((Object)"actionType");
                  if (var39 != null) {
                     JsonPrimitive var40 = JsonElementKt.getJsonPrimitive(var39);
                     if (var40 != null) {
                        var47 = var40.getContent();
                        if (var47 != null) {
                           break label67;
                        }
                     }
                  }

                  var47 = "skip";
               }

               String action = var47;
               SponsorSegment var42;
               if (!Intrinsics.areEqual(action, "skip")) {
                  var42 = null;
               } else {
                  label59: {
                     JsonElement var43 = (JsonElement)obj.get((Object)"segment");
                     if (var43 != null) {
                        JsonArray var44 = JsonElementKt.getJsonArray(var43);
                        if (var44 != null) {
                           JsonArray span = var44;
                           if (span.size() < 2) {
                              var42 = null;
                           } else {
                              Double var45 = StringsKt.toDoubleOrNull(JsonElementKt.getJsonPrimitive(span.get(0)).getContent());
                              if (var45 != null) {
                                 double start = var45;
                                 Double var46 = StringsKt.toDoubleOrNull(JsonElementKt.getJsonPrimitive(span.get(1)).getContent());
                                 if (var46 != null) {
                                    double end = var46;
                                    long startMs = (long)(start * 1000);
                                    long endMs = (long)(end * 1000);
                                    var42 = endMs - startMs < 1000L ? null : new SponsorSegment(startMs, endMs);
                                 } else {
                                    var42 = null;
                                 }
                              } else {
                                 var42 = null;
                              }
                           }
                           break label59;
                        }
                     }

                     var42 = null;
                  }
               }

               if (var42 != null) {
                  Object it$iv$iv = var42;
                  int var31/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            $this$mapNotNull$iv = (Iterable & List)destination$iv$iv;
            int $i$f$sortedByx = 0;
            var47 = CollectionsKt.sortedWith($this$mapNotNull$iv, new DesktopSponsorBlock$parse$lambda$0$$inlined$sortedBy$1());
         }

         $this$parse_u24lambda_u240 = (DesktopSponsorBlock)Result.constructor_impl/* $VF was: constructor-impl */(var47);
      } catch (Throwable var32) {
         $this$parse_u24lambda_u240 = (DesktopSponsorBlock)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var32));
      }

      Object var33 = $this$parse_u24lambda_u240;
      $this$parse_u24lambda_u240 = CollectionsKt.emptyList();
      return (List<SponsorSegment>)(Result.isFailure_impl/* $VF was: isFailure-impl */(var33) ? $this$parse_u24lambda_u240 : var33);
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }
}
