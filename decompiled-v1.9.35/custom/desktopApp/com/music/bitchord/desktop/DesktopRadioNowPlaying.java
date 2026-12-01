package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.Closeable;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0017\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\tH\u0000¢\u0006\u0002\b$J%\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00182\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0007H\u0000¢\u0006\u0002\b)J\u0017\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\tH\u0000¢\u0006\u0002\b,J\u0017\u0010-\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b.J\u001a\u0010/\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'2\u0006\u00100\u001a\u00020\tH\u0002J\u001a\u00101\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'2\u0006\u00102\u001a\u00020\u0007H\u0002J\u0018\u00103\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u00102\u001a\u00020\u0007H\u0002J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\tH\u0002J \u00107\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020\u0007H\u0002J\u0012\u00106\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J.\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010\u001e\u001a\u00020\t2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010=\u001a\u00020\u0007H\u0002J\u0018\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioNowPlaying;",
         "",
         "<init>",
         "()V",
         "TTL_MILLIS",
         "",
         "ICY_BLOCKS",
         "",
         "USER_AGENT",
         "",
         "client",
         "Ljava/net/http/HttpClient;",
         "_lines",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "lines",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getLines",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "asked",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "refresh",
         "",
         "stations",
         "",
         "Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readLine",
         "station",
         "streamLine",
         "url",
         "hlsLine",
         "segmentLine",
         "icyTitleOf",
         "extInfTitle",
         "line",
         "extInfTitle$desktopApp",
         "icyTitles",
         "bytes",
         "",
         "metaint",
         "icyTitles$desktopApp",
         "streamTitle",
         "block",
         "streamTitle$desktopApp",
         "id3Line",
         "id3Line$desktopApp",
         "id3Text",
         "id",
         "frameText",
         "at",
         "frameSize",
         "readsAsTitle",
         "",
         "text",
         "indexOf",
         "pattern",
         "from",
         "read",
         "Lcom/music/bitchord/desktop/DesktopRadioNowPlaying$Read;",
         "headers",
         "cap",
         "absolute",
         "base",
         "ref",
         "Read",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopRadioNowPlaying.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRadioNowPlaying.kt\ncom/music/bitchord/desktop/DesktopRadioNowPlaying\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,280:1\n777#2:281\n873#2,2:282\n2068#2,2:284\n1739#2:296\n1814#2,3:297\n777#2:300\n873#2,2:301\n296#2,2:303\n296#2,2:305\n296#2,2:307\n296#2,2:309\n1358#2,2:329\n1435#2,4:331\n230#3,5:286\n184#4,2:291\n184#4,2:294\n835#4:311\n919#4,4:312\n1#5:293\n651#6,7:316\n1107#7,2:323\n1874#7,2:325\n221#8,2:327\n*S KotlinDebug\n*F\n+ 1 DesktopRadioNowPlaying.kt\ncom/music/bitchord/desktop/DesktopRadioNowPlaying\n*L\n65#1:281\n65#1:282,2\n67#1:284,2\n110#1:296\n110#1:297,3\n110#1:300\n110#1:301,2\n111#1:303,2\n114#1:305,2\n116#1:307,2\n132#1:309,2\n273#1:329,2\n273#1:331,4\n74#1:286,5\n81#1:291,2\n107#1:294,2\n149#1:311\n149#1:312,4\n150#1:316,7\n245#1:323,2\n245#1:325,2\n267#1:327,2\n*E\n"
)
public final class DesktopRadioNowPlaying {
   @NotNull
   public static final DesktopRadioNowPlaying INSTANCE = new DesktopRadioNowPlaying();
   private static final long TTL_MILLIS = 60000L;
   private static final int ICY_BLOCKS = 4;
   @NotNull
   private static final String USER_AGENT = "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)";
   @NotNull
   private static final HttpClient client;
   @NotNull
   private static final MutableStateFlow<Map<String, String>> _lines = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
   @NotNull
   private static final StateFlow<Map<String, String>> lines = FlowKt.asStateFlow(_lines);
   @NotNull
   private static final ConcurrentHashMap<String, Long> asked = new ConcurrentHashMap<>();
   public static final int $stable = 8;

   private DesktopRadioNowPlaying() {
   }

   @NotNull
   public final StateFlow<Map<String, String>> getLines() {
      return lines;
   }

   @Nullable
   public final Object refresh(@NotNull List<DesktopRadioStation> stations, @NotNull Continuation<? super Unit> $completion) {
      Continuation $continuation;
      label70: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label70;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            long J$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopRadioNowPlaying.this.refresh(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            long now = System.currentTimeMillis();
            Iterable $this$filter$iv = stations;
            int $i$f$filter = 0;
            Iterable $i$f$update = $this$filter$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterTo = 0;

            for (Object element$iv$iv : $i$f$update) {
               DesktopRadioStation it = (DesktopRadioStation)element$iv$iv;
               int var14/* $VF was: $i$a$-filter-DesktopRadioNowPlaying$refresh$due$1 */ = 0;
               Long var10001 = asked.get(it.getId());
               if (now - (var10001 != null ? var10001 : 0L) >= 60000L) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            final List due = (List)destination$iv$iv;
            if (due.isEmpty()) {
               return Unit.INSTANCE;
            }

            $this$filter$iv = due;
            $i$f$filter = 0;

            for (Object element$iv : $this$filter$iv) {
               DesktopRadioStation it = (DesktopRadioStation)element$iv;
               int var32/* $VF was: $i$a$-forEach-DesktopRadioNowPlaying$refresh$2 */ = 0;
               asked.put(it.getId(), Boxing.boxLong(now));
            }

            CoroutineContext var34 = Dispatchers.getIO();
            Function2 var35 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     Object var10000;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var10000 = (Function2)(
                              new Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object>(null) {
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
                                 int label;

                                 // $VF: Irreducible bytecode was duplicated to produce valid code
                                 @Override
                                 public final Object invokeSuspend(Object $result) {
                                    CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                                    Object var23 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    Iterable $this$mapNotNull$iv;
                                    int $i$f$mapNotNull;
                                    Iterable $this$mapNotNullTo$iv$iv;
                                    Collection destination$iv$iv;
                                    int $i$f$mapNotNullTo;
                                    Iterable $this$forEach$iv$iv$iv;
                                    int $i$f$forEach;
                                    Iterator station;
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure($result);
                                          $this$mapNotNull$iv = due;
                                          $i$f$mapNotNull = 0;
                                          $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                                          destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapNotNull$iv, 10));
                                          $i$f$mapNotNullTo = 0;

                                          for (Object item$iv$iv : $this$mapNotNullTo$iv$iv) {
                                             final DesktopRadioStation var31 = (DesktopRadioStation)item$iv$iv;
                                             Collection var22 = destination$iv$iv;
                                             int var32/* $VF was: $i$a$-map-DesktopRadioNowPlaying$refresh$read$1$1$1 */ = 0;
                                             var22.add(
                                                TuplesKt.to(
                                                   var31.getId(),
                                                   BuildersKt.async$default(
                                                      $this$coroutineScope,
                                                      null,
                                                      null,
                                                      (Function2)(
                                                         new Function2<CoroutineScope, Continuation<? super String>, Object>(null) {
                                                            int label;

                                                            @Override
                                                            public final Object invokeSuspend(Object $result) {
                                                               CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                                                               IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                               switch (this.label) {
                                                                  case 0:
                                                                     ResultKt.throwOnFailure($result);
                                                                     DesktopRadioStation var4 = var31;

                                                                     Object $this$invokeSuspend_u24lambda_u240x;
                                                                     try {
                                                                        int var6/* $VF was: $i$a$-runCatching-DesktopRadioNowPlaying$refresh$read$1$1$1$1$1 */ = 0;
                                                                        $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(
                                                                           DesktopRadioNowPlaying.INSTANCE.readLine(var4)
                                                                        );
                                                                     } catch (Throwable var7) {
                                                                        $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(
                                                                           ResultKt.createFailure(var7)
                                                                        );
                                                                     }

                                                                     Object var3x = $this$invokeSuspend_u24lambda_u240x;
                                                                     return Result.isFailure_impl/* $VF was: isFailure-impl */(var3x) ? null : var3x;
                                                                  default:
                                                                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                               }
                                                            }

                                                            @Override
                                                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                               Function2 var3 = new <anonymous constructor>($completion);
                                                               var3.L$0 = value;
                                                               return (Continuation<Unit>)var3;
                                                            }

                                                            public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                                                               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                                            }
                                                         }
                                                      ),
                                                      3,
                                                      null
                                                   )
                                                )
                                             );
                                          }

                                          $this$mapNotNull$iv = (Iterable & List)destination$iv$iv;
                                          $i$f$mapNotNull = 0;
                                          $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                                          destination$iv$iv = new ArrayList();
                                          $i$f$mapNotNullTo = 0;
                                          $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                          $i$f$forEach = 0;
                                          station = $this$forEach$iv$iv$iv.iterator();
                                          break;
                                       case 1:
                                          int var15/* $VF was: $i$a$-mapNotNull-DesktopRadioNowPlaying$refresh$read$1$1$2 */ = this.I$4;
                                          int var13/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = this.I$3;
                                          $i$f$forEach = this.I$2;
                                          $i$f$mapNotNullTo = this.I$1;
                                          $i$f$mapNotNull = this.I$0;
                                          Deferred deferred = (Deferred)this.L$9;
                                          String id = (String)this.L$8;
                                          Object element$iv$iv = this.L$7;
                                          Object element$iv$iv$iv = this.L$6;
                                          station = (Iterator)this.L$5;
                                          $this$forEach$iv$iv$iv = (Iterable)this.L$4;
                                          destination$iv$iv = (Collection)this.L$3;
                                          $this$mapNotNullTo$iv$iv = (Iterable)this.L$2;
                                          $this$mapNotNull$iv = (Iterable)this.L$1;
                                          ResultKt.throwOnFailure($result);
                                          String var10000 = (String)$result;
                                          Pair var43;
                                          if ((String)$result != null) {
                                             String it = var10000;
                                             boolean var19 = false;
                                             var43 = TuplesKt.to(id, it);
                                          } else {
                                             var43 = null;
                                          }

                                          if (var43 != null) {
                                             Pair it$iv$iv = var43;
                                             boolean var21 = false;
                                             destination$iv$iv.add(it$iv$iv);
                                          }
                                          break;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    while (station.hasNext()) {
                                       Object element$iv$iv$iv = station.next();
                                       Object element$iv$iv = element$iv$iv$iv;
                                       int var35/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                                       Pair var14 = (Pair)element$iv$iv;
                                       int var36/* $VF was: $i$a$-mapNotNull-DesktopRadioNowPlaying$refresh$read$1$1$2 */ = 0;
                                       String id = (String)var14.component1();
                                       Deferred deferred = (Deferred)var14.component2();
                                       this.L$0 = SpillingKt.nullOutSpilledVariable($this$coroutineScope);
                                       this.L$1 = SpillingKt.nullOutSpilledVariable($this$mapNotNull$iv);
                                       this.L$2 = SpillingKt.nullOutSpilledVariable($this$mapNotNullTo$iv$iv);
                                       this.L$3 = destination$iv$iv;
                                       this.L$4 = SpillingKt.nullOutSpilledVariable($this$forEach$iv$iv$iv);
                                       this.L$5 = station;
                                       this.L$6 = SpillingKt.nullOutSpilledVariable(element$iv$iv$iv);
                                       this.L$7 = SpillingKt.nullOutSpilledVariable(element$iv$iv);
                                       this.L$8 = id;
                                       this.L$9 = SpillingKt.nullOutSpilledVariable(deferred);
                                       this.I$0 = $i$f$mapNotNull;
                                       this.I$1 = $i$f$mapNotNullTo;
                                       this.I$2 = $i$f$forEach;
                                       this.I$3 = var35/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */;
                                       this.I$4 = var36/* $VF was: $i$a$-mapNotNull-DesktopRadioNowPlaying$refresh$read$1$1$2 */;
                                       this.label = 1;
                                       String var44 = (String)deferred.await(this);
                                       if (var44 == var23) {
                                          return var23;
                                       }

                                       var44 = var44;
                                       Pair var46;
                                       if (var44 != null) {
                                          String it = var44;
                                          int var40/* $VF was: $i$a$-let-DesktopRadioNowPlaying$refresh$read$1$1$2$1 */ = 0;
                                          var46 = TuplesKt.to(id, it);
                                       } else {
                                          var46 = null;
                                       }

                                       if (var46 != null) {
                                          Object it$iv$iv = var46;
                                          int var42/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                          destination$iv$iv.add(it$iv$iv);
                                       }
                                    }

                                    return (List)destination$iv$iv;
                                 }

                                 @Override
                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    Function2 var3 = new <anonymous constructor>($completion);
                                    var3.L$0 = value;
                                    return (Continuation<Unit>)var3;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super List<Pair<String, String>>> p2) {
                                    return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                 }
                              }
                           );
                           Continuation var10001 = this;
                           this.label = 1;
                           var10000 = (Function2)CoroutineScopeKt.coroutineScope(var10000, var10001);
                           if (var10000 == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           var10000 = (Function2)$result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return var10000;
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                     return new <anonymous constructor>($completionx);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super List<Pair<String, String>>> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(stations);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(due);
            $continuation.J$0 = now;
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var34, var35, $continuation);
            if (var10000 == var17) {
               return var17;
            }
            break;
         }
         case 1: {
            long now = $continuation.J$0;
            List due = (List)$continuation.L$1;
            stations = (List)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Map read = MapsKt.toMap((Iterable)var10000);
      if (!read.isEmpty()) {
         MutableStateFlow $this$update$iv = _lines;
         int $i$f$update = 0;

         Object prevValue$iv;
         Object nextValue$iv;
         do {
            prevValue$iv = $this$update$iv.getValue();
            nextValue$iv = (Map)prevValue$iv;
            int var33/* $VF was: $i$a$-update-DesktopRadioNowPlaying$refresh$3 */ = 0;
            nextValue$iv = MapsKt.plus((Map)nextValue$iv, read);
         } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
      }

      return Unit.INSTANCE;
   }

   private final String readLine(DesktopRadioStation station) {
      String url = station.getStreamUrl();
      if (!StringsKt.contains$default(url, "radiotime.com", false, 2, null)) {
         return this.streamLine(url);
      }

      String var14;
      label34: {
         var14 = this.text(url);
         if (var14 != null) {
            Sequence var12 = StringsKt.lineSequence(var14);
            if (var12 != null) {
               Sequence var13 = SequencesKt.map(var12, <unrepresentable>.INSTANCE);
               if (var13 != null) {
                  Sequence $this$firstOrNull$iv = var13;
                  int $i$f$firstOrNull = 0;
                  Iterator var8 = $this$firstOrNull$iv.iterator();

                  while (true) {
                     if (!var8.hasNext()) {
                        var14 = null;
                        break;
                     }

                     Object element$iv = var8.next();
                     String it = (String)element$iv;
                     int var11/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$readLine$tuned$2 */ = 0;
                     if (StringsKt.startsWith$default(it, "http", false, 2, null)) {
                        var14 = (String)element$iv;
                        break;
                     }
                  }

                  var14 = var14;
                  break label34;
               }
            }
         }

         var14 = null;
      }

      String tuned = var14;
      if (tuned != null) {
         String p0 = tuned;
         int var5/* $VF was: $i$a$-let-DesktopRadioNowPlaying$readLine$1 */ = 0;
         var14 = this.streamLine(p0);
      } else {
         var14 = null;
      }

      return var14;
   }

   private final String streamLine(String url) {
      String var10000;
      if (!StringsKt.contains$default(url, "/hls", false, 2, null)
         && !StringsKt.contains$default(url, "playlist", false, 2, null)
         && !StringsKt.endsWith$default(url, ".m3u8", false, 2, null)) {
         var10000 = this.icyTitleOf(url);
         if (var10000 == null) {
            var10000 = this.hlsLine(url);
         }
      } else {
         var10000 = this.hlsLine(url);
      }

      return var10000;
   }

   private final String hlsLine(String url) {
      ObjectRef target = new ObjectRef();
      target.element = (T)url;
      byte var3 = 3;

      for (int it = 0; it < var3; it++) {
         int var6/* $VF was: $i$a$-repeat-DesktopRadioNowPlaying$hlsLine$1 */ = 0;
         String var10000 = INSTANCE.text((String)target.element);
         if (var10000 == null) {
            return null;
         }

         String text = var10000;
         if (!StringsKt.contains$default(text, "#EXTM3U", false, 2, null)) {
            Sequence var21 = SequencesKt.map(StringsKt.lineSequence(text), <unrepresentable>.INSTANCE);
            ObjectRef var22 = target;
            int $i$f$firstOrNull = 0;
            Iterator var30 = var21.iterator();

            while (true) {
               if (var30.hasNext()) {
                  Object element$iv = var30.next();
                  String itx = (String)element$iv;
                  int var49/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$hlsLine$1$2 */ = 0;
                  if (!StringsKt.startsWith$default(itx, "http", false, 2, null)) {
                     continue;
                  }

                  var10000 = (String)element$iv;
                  break;
               }

               var10000 = null;
               break;
            }

            String var10001 = var10000;
            if (var10000 == null) {
               return null;
            }

            var22.element = (T)var10001;
         } else {
            Iterable $this$map$iv = StringsKt.lines(text);
            int $i$f$map = 0;
            Iterable $this$firstOrNull$iv = $this$map$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : $this$firstOrNull$iv) {
               String itx = (String)item$iv$iv;
               Collection var9 = destination$iv$iv;
               int var17/* $VF was: $i$a$-map-DesktopRadioNowPlaying$hlsLine$1$lines$1 */ = 0;
               var9.add(StringsKt.trim(itx).toString());
            }

            $this$map$iv = (Iterable & List)destination$iv$iv;
            $i$f$map = 0;
            $this$firstOrNull$iv = $this$map$iv;
            destination$iv$iv = new ArrayList();
            $i$f$mapTo = 0;

            for (Object element$iv$iv : $this$firstOrNull$iv) {
               String p0 = (String)element$iv$iv;
               int var57/* $VF was: $i$a$-filter-DesktopRadioNowPlaying$hlsLine$1$lines$2 */ = 0;
               if (p0.length() > 0) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List lines = (List)destination$iv$iv;
            Iterable $this$firstOrNull$ivx = lines;
            int $i$f$firstOrNull = 0;
            Iterator var32 = $this$firstOrNull$ivx.iterator();

            while (true) {
               if (var32.hasNext()) {
                  Object element$iv = var32.next();
                  String itx = (String)element$iv;
                  int var51/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$hlsLine$1$extInf$1 */ = 0;
                  if (!StringsKt.startsWith$default(itx, "#EXTINF", false, 2, null)) {
                     continue;
                  }

                  var10000 = (String)element$iv;
                  break;
               }

               var10000 = null;
               break;
            }

            String extInf = var10000;
            if (extInf != null) {
               var10000 = INSTANCE.extInfTitle$desktopApp(extInf);
               if (var10000 != null) {
                  String itx = var10000;
                  $i$f$mapTo = 0;
                  return itx;
               }

               $this$firstOrNull$iv = lines;
               int $i$f$firstOrNullx = 0;
               Iterator var41 = $this$firstOrNull$iv.iterator();

               while (true) {
                  if (var41.hasNext()) {
                     Object element$iv = var41.next();
                     String itx = (String)element$iv;
                     int var56/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$hlsLine$1$4 */ = 0;
                     if (StringsKt.startsWith$default(itx, "#", false, 2, null)) {
                        continue;
                     }

                     var10000 = (String)element$iv;
                     break;
                  }

                  var10000 = null;
                  break;
               }

               var10000 = var10000;
               if (var10000 != null) {
                  String itx = var10000;
                  $i$f$mapTo = 0;
                  var10000 = INSTANCE.segmentLine(INSTANCE.absolute((String)target.element, itx));
               } else {
                  var10000 = null;
               }

               return var10000;
            }

            destination$iv$iv = lines;
            $i$f$mapTo = 0;
            Iterator var47 = destination$iv$iv.iterator();

            while (true) {
               if (var47.hasNext()) {
                  Object element$iv = var47.next();
                  String itx = (String)element$iv;
                  int var58/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$hlsLine$1$next$1 */ = 0;
                  if (StringsKt.startsWith$default(itx, "#", false, 2, null)) {
                     continue;
                  }

                  var10000 = (String)element$iv;
                  break;
               }

               var10000 = null;
               break;
            }

            var10000 = var10000;
            if (var10000 == null) {
               return null;
            }

            String next = var10000;
            target.element = (T)INSTANCE.absolute((String)target.element, next);
         }
      }

      return null;
   }

   private final String segmentLine(String url) {
      DesktopRadioNowPlaying.Read var10000 = this.read(url, MapsKt.emptyMap(), 32000);
      if (var10000 != null) {
         byte[] var4 = var10000.getBytes();
         if (var4 != null) {
            byte[] p0 = var4;
            int var3/* $VF was: $i$a$-let-DesktopRadioNowPlaying$segmentLine$1 */ = 0;
            return this.id3Line$desktopApp(p0);
         }
      }

      return null;
   }

   private final String icyTitleOf(String url) {
      Map headers = MapsKt.mapOf(TuplesKt.to("Icy-MetaData", "1"));
      DesktopRadioNowPlaying.Read var10000 = this.read(url, headers, 16);
      if (var10000 != null) {
         Map var11 = var10000.getHeaders();
         if (var11 != null) {
            String var12 = (String)var11.get("icy-metaint");
            if (var12 != null) {
               Integer var13 = StringsKt.toIntOrNull(var12);
               if (var13 != null) {
                  int metaint = var13;
                  if (metaint <= 0) {
                     return null;
                  }

                  var10000 = this.read(url, headers, metaint * 4 + 1344 + 64);
                  if (var10000 != null) {
                     byte[] var15 = var10000.getBytes();
                     if (var15 != null) {
                        byte[] body = var15;
                        Iterable $this$firstOrNull$iv = this.icyTitles$desktopApp(body, metaint);
                        int $i$f$firstOrNull = 0;
                        Iterator var7 = $this$firstOrNull$iv.iterator();

                        while (true) {
                           if (var7.hasNext()) {
                              Object element$iv = var7.next();
                              String it = (String)element$iv;
                              int var10/* $VF was: $i$a$-firstOrNull-DesktopRadioNowPlaying$icyTitleOf$1 */ = 0;
                              if (it == null) {
                                 continue;
                              }

                              var16 = element$iv;
                              break;
                           }

                           var16 = null;
                           break;
                        }

                        return (String)var16;
                     }
                  }

                  return null;
               }
            }
         }
      }

      return null;
   }

   @Nullable
   public final String extInfTitle$desktopApp(@NotNull String line) {
      Intrinsics.checkNotNullParameter(line, "line");
      String performer = StringsKt.trim(StringsKt.substringAfter(line, ',', "")).toString();
      String it = performer;
      int var6/* $VF was: $i$a$-takeIf-DesktopRadioNowPlaying$extInfTitle$local$1 */ = 0;
      String var10000 = it.length() > 0 ? performer : null;
      if (var10000 == null) {
         return null;
      }

      String local = var10000;
      if (!StringsKt.contains$default(local, '=', false, 2, null)) {
         return local;
      }

      Sequence var14 = Regex.findAll$default(new Regex("([\\w-]+)=\"([^\"]*)\""), local, 0, 2, null);
      int $i$f$associate = 0;
      Sequence var20 = var14;
      Map destination$iv$iv = new LinkedHashMap();
      int $i$f$associateTo = 0;

      for (Object element$iv$iv : var20) {
         Map var11 = destination$iv$iv;
         MatchResult itx = (MatchResult)element$iv$iv;
         int var13/* $VF was: $i$a$-associate-DesktopRadioNowPlaying$extInfTitle$attributes$1 */ = 0;
         var10000 = itx.getGroupValues().get(1).toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         Pair var26 = TuplesKt.to(var10000, StringsKt.trim(itx.getGroupValues().get(2)).toString());
         var11.put(var26.getFirst(), var26.getSecond());
      }

      Map var15 = destination$iv$iv;
      int $i$f$filterValues = 0;
      LinkedHashMap result$iv = new LinkedHashMap();

      for (Entry entry$iv : var15.entrySet()) {
         String itx = (String)entry$iv.getValue();
         int var25/* $VF was: $i$a$-filterValues-DesktopRadioNowPlaying$extInfTitle$attributes$2 */ = 0;
         if (itx.length() > 0) {
            result$iv.put(entry$iv.getKey(), entry$iv.getValue());
         }
      }

      Map attributes = result$iv;
      performer = (String)attributes.get("title");
      it = (String)attributes.get("artist");
      if (performer != null && it != null) {
         var10000 = performer + " — " + it;
      } else {
         var10000 = performer;
         if (performer == null) {
            var10000 = it;
         }
      }

      return var10000;
   }

   @NotNull
   public final List<String> icyTitles$desktopApp(@NotNull byte[] bytes, int metaint) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      ArrayList out = new ArrayList(4);
      int at = 0;
      at = metaint;
      byte var5 = 4;

      for (int it = 0; it < var5; it++) {
         int var8/* $VF was: $i$a$-repeat-DesktopRadioNowPlaying$icyTitles$1 */ = 0;
         if (at < 0 || at >= bytes.length) {
            return out;
         }

         int pad = (bytes[at] & 255) * 16;
         String var10000;
         if (pad != 0 && at + 1 < bytes.length) {
            int var10 = at + 1;
            int var11 = Math.min(pad, bytes.length - at - 1);
            Charset var15 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            Charset var12 = var15;
            var10000 = new String(bytes, var10, var11, var12);
         } else {
            var10000 = "";
         }

         String block = var10000;
         out.add(INSTANCE.streamTitle$desktopApp(block));
         at += 1 + pad + metaint;
      }

      return out;
   }

   @Nullable
   public final String streamTitle$desktopApp(@NotNull String block) {
      Intrinsics.checkNotNullParameter(block, "block");
      String var2 = StringsKt.replace$default(
         StringsKt.replace$default(
            StringsKt.trim(StringsKt.substringBefore$default(StringsKt.substringAfter(block, "StreamTitle='", ""), "'", null, 2, null)).toString(),
            "&#39;",
            "'",
            false,
            4,
            null
         ),
         "&amp;",
         "&",
         false,
         4,
         null
      );
      String it = var2;
      int var4/* $VF was: $i$a$-takeIf-DesktopRadioNowPlaying$streamTitle$1 */ = 0;
      return it.length() > 0 ? var2 : null;
   }

   @Nullable
   public final String id3Line$desktopApp(@NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      String var10000 = this.id3Text(bytes, "TIT2");
      if (var10000 == null) {
         return null;
      }

      String title = var10000;
      String artist = this.id3Text(bytes, "TPE1");
      CharSequence var4 = artist;
      return var4 == null || StringsKt.isBlank(var4) ? title : artist + " — " + title;
   }

   private final String id3Text(byte[] bytes, String id) {
      String at = id;
      Charset var10000 = StandardCharsets.US_ASCII;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.US_ASCII, "US_ASCII");
      byte[] var9 = at.getBytes(var10000);
      Intrinsics.checkNotNullExpressionValue(var9, "getBytes(...)");
      byte[] name = var9;

      for (int atx = this.indexOf(bytes, name, 0); atx >= 0; atx = this.indexOf(bytes, name, atx + name.length)) {
         String var5 = this.frameText(bytes, atx + name.length);
         if (var5 != null) {
            String it = var5;
            int var7/* $VF was: $i$a$-let-DesktopRadioNowPlaying$id3Text$1 */ = 0;
            return it;
         }
      }

      return null;
   }

   private final String frameText(byte[] bytes, int at) {
      if (at + 7 > bytes.length) {
         return null;
      }

      if (bytes[at + 4] == 0 && bytes[at + 5] == 0) {
         int size = this.frameSize(bytes, at);
         int encoding = bytes[at + 6] & 255;
         if (size >= 2 && encoding <= 3) {
            int from = at + 7;
            int to = Math.min(from + size - 1, bytes.length);
            if (to <= from) {
               return null;
            }

            Charset var10000;
            switch (encoding) {
               case 0:
                  var10000 = StandardCharsets.ISO_8859_1;
                  Intrinsics.checkNotNullExpressionValue(StandardCharsets.ISO_8859_1, "ISO_8859_1");
                  break;
               case 1:
               default:
                  var10000 = Charsets.UTF_16;
                  break;
               case 2:
                  var10000 = Charsets.UTF_16LE;
                  break;
               case 3:
                  var10000 = Charsets.UTF_8;
            }

            Charset charset = var10000;
            String var12 = new String(bytes, from, to - from, charset);
            char[] var8 = new char[]{'\u0000', ' '};
            String var11 = StringsKt.trimEnd(var12, var8);
            String p0 = var11;
            int var10/* $VF was: $i$a$-takeIf-DesktopRadioNowPlaying$frameText$1 */ = 0;
            return this.readsAsTitle(p0) ? var11 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private final int frameSize(byte[] bytes, int at) {
      int a = bytes[at] & 255;
      int b = bytes[at + 1] & 255;
      int c = bytes[at + 2] & 255;
      int d = bytes[at + 3] & 255;
      return (a | b | c | d) < 128 ? a << 21 | b << 14 | c << 7 | d : a << 24 | b << 16 | c << 8 | d;
   }

   private final boolean readsAsTitle(String text) {
      if (text.length() >= 2) {
         CharSequence $this$any$iv = text;
         int $i$f$any = 0;
         int var4 = 0;

         boolean var10000;
         while (true) {
            if (var4 >= $this$any$iv.length()) {
               var10000 = false;
               break;
            }

            char element$iv = $this$any$iv.charAt(var4);
            char p0 = element$iv;
            int var7/* $VF was: $i$a$-any-DesktopRadioNowPlaying$readsAsTitle$1 */ = 0;
            if (Character.isLetterOrDigit(p0)) {
               var10000 = true;
               break;
            }

            var4++;
         }

         if (var10000) {
            $this$any$iv = text;
            $i$f$any = 0;

            label39: {
               for (int var11 = 0; var11 < $this$any$iv.length(); var11++) {
                  char element$iv = $this$any$iv.charAt(var11);
                  char it = element$iv;
                  int var14/* $VF was: $i$a$-none-DesktopRadioNowPlaying$readsAsTitle$2 */ = 0;
                  char var8 = it;
                  if (1 <= var8 ? var8 < ' ' : false) {
                     var10000 = false;
                     break label39;
                  }
               }

               var10000 = true;
            }

            if (var10000) {
               return true;
            }
         }
      }

      return false;
   }

   private final int indexOf(byte[] bytes, byte[] pattern, int from) {
      int i = from;
      int var5 = bytes.length - pattern.length;
      if (i <= var5) {
         label25:
         while (true) {
            int j = 0;

            for (int var7 = pattern.length; j < var7; j++) {
               if (bytes[i + j] != pattern[j]) {
                  if (i == var5) {
                     return -1;
                  }

                  i++;
                  continue label25;
               }
            }

            return i;
         }
      } else {
         return -1;
      }
   }

   private final String text(String url) {
      DesktopRadioNowPlaying.Read var10000 = this.read(url, MapsKt.emptyMap(), 64000);
      if (var10000 != null) {
         byte[] var4 = var10000.getBytes();
         if (var4 != null) {
            byte[] var2 = var4;
            Charset var6 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            Charset var3 = var6;
            return new String(var2, var3);
         }
      }

      return null;
   }

   private final DesktopRadioNowPlaying.Read read(String url, Map<String, String> headers, int cap) {
      DesktopRadioNowPlaying var4 = this;

      DesktopRadioNowPlaying $this$read_u24lambda_u240;
      try {
         $this$read_u24lambda_u240 = var4;
         int var6/* $VF was: $i$a$-runCatching-DesktopRadioNowPlaying$read$1 */ = 0;
         Builder response = HttpRequest.newBuilder(URI.create(url))
            .timeout(Duration.ofSeconds(12L))
            .header("User-Agent", "BitChord-Desktop/1.8 (https://github.com/jackychan4891/BitChord-PC-Continued)")
            .header("Accept", "*/*");
         Builder builder = response;
         int var9/* $VF was: $i$a$-also-DesktopRadioNowPlaying$read$1$request$1 */ = 0;
         Map $this$forEach$iv = headers;
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry $i$f$associateTo = element$iv;
            int var15/* $VF was: $i$a$-forEach-DesktopRadioNowPlaying$read$1$request$1$1 */ = 0;
            String name = (String)$i$f$associateTo.getKey();
            String value = (String)$i$f$associateTo.getValue();
            builder.header(name, value);
         }

         HttpRequest request = response.GET().build();
         HttpResponse responsex = client.sendAsync(request, BodyHandlers.ofInputStream()).get(15L, TimeUnit.SECONDS);
         int var35 = responsex.statusCode();
         if (200 <= var35 ? var35 >= 300 : true) {
            return null;
         }

         Iterable var37 = responsex.headers().map().entrySet();
         int $i$f$associate = 0;
         $i$f$forEach = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var37, 10)), 16);
         Iterable var42 = var37;
         Map destination$iv$iv = new LinkedHashMap($i$f$forEach);
         int $i$f$associateTo = 0;

         for (Object element$iv$iv : var42) {
            Map var50 = destination$iv$iv;
            Entry var19 = (Entry)element$iv$iv;
            int var20/* $VF was: $i$a$-associate-DesktopRadioNowPlaying$read$1$sent$1 */ = 0;
            String name = (String)var19.getKey();
            List values = (List)var19.getValue();
            Intrinsics.checkNotNull(name);
            String var10000 = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            Intrinsics.checkNotNull(values);
            String var10001 = CollectionsKt.firstOrNull(values);
            if (var10001 == null) {
               var10001 = "";
            }

            Pair var51 = TuplesKt.to(var10000, var10001);
            var50.put(var51.getFirst(), var51.getSecond());
         }

         Map sent = destination$iv$iv;
         Closeable var39 = (Closeable)responsex.body();
         Map var23 = sent;
         Throwable var41 = null;

         try {
            InputStream it = (InputStream)var39;
            int var46/* $VF was: $i$a$-use-DesktopRadioNowPlaying$read$1$1 */ = 0;
            var44 = it.readNBytes(cap);
         } catch (Throwable var29) {
            var41 = var29;
            throw var29;
         } finally {
            CloseableKt.closeFinally(var39, var41);
         }

         Intrinsics.checkNotNullExpressionValue(var44, "use(...)");
         byte[] var24 = var44;
         Map var25 = var23;
         $this$read_u24lambda_u240 = (DesktopRadioNowPlaying)Result.constructor_impl/* $VF was: constructor-impl */(
            new DesktopRadioNowPlaying.Read(var25, var24)
         );
      } catch (Throwable var31) {
         $this$read_u24lambda_u240 = (DesktopRadioNowPlaying)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var31));
      }

      Object var32 = $this$read_u24lambda_u240;
      return (DesktopRadioNowPlaying.Read)(Result.isFailure_impl/* $VF was: isFailure-impl */(var32) ? null : var32);
   }

   private final String absolute(String base, String ref) {
      DesktopRadioNowPlaying var3 = this;

      DesktopRadioNowPlaying $this$absolute_u24lambda_u240;
      try {
         $this$absolute_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopRadioNowPlaying$absolute$1 */ = 0;
         $this$absolute_u24lambda_u240 = (DesktopRadioNowPlaying)Result.constructor_impl/* $VF was: constructor-impl */(
            URI.create(base).resolve(ref).toString()
         );
      } catch (Throwable var6) {
         $this$absolute_u24lambda_u240 = (DesktopRadioNowPlaying)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var6));
      }

      Object var7 = $this$absolute_u24lambda_u240;
      return (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var7) ? ref : var7);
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopRadioNowPlaying$Read;",
            "",
            "headers",
            "",
            "",
            "bytes",
            "",
            "<init>",
            "(Ljava/util/Map;[B)V",
            "getHeaders",
            "()Ljava/util/Map;",
            "getBytes",
            "()[B",
            "desktopApp"
      }
   )
   private static final class Read {
      @NotNull
      private final Map<String, String> headers;
      @NotNull
      private final byte[] bytes;

      public Read(@NotNull Map<String, String> headers, @NotNull byte[] bytes) {
         Intrinsics.checkNotNullParameter(headers, "headers");
         Intrinsics.checkNotNullParameter(bytes, "bytes");
         super();
         this.headers = headers;
         this.bytes = bytes;
      }

      @NotNull
      public final Map<String, String> getHeaders() {
         return this.headers;
      }

      @NotNull
      public final byte[] getBytes() {
         return this.bytes;
      }
   }
}
