package com.music.bitchord.data.innertube;

import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.InnerTubeLogEvent;
import com.metrolist.innertubex.InnerTubeLogLevel;
import com.metrolist.innertubex.InnerTubeLogger;
import com.metrolist.innertubex.cipher.PlayerConfigRepository;
import com.metrolist.innertubex.cipher.RemotePlayerConfigStore;
import com.metrolist.innertubex.cipher.YouTubeCipherService;
import com.metrolist.innertubex.extraction.AudioQuality;
import com.metrolist.innertubex.extraction.ContentHints;
import com.metrolist.innertubex.extraction.ExtractedStream;
import com.metrolist.innertubex.extraction.InnerTubeExtractor;
import com.metrolist.innertubex.extraction.PlaybackNonceKt;
import com.metrolist.innertubex.extraction.PoTokenResult;
import com.metrolist.innertubex.extraction.TokenProvider;
import com.metrolist.innertubex.extraction.TokenProviderCapabilities;
import com.metrolist.innertubex.extraction.YtConfigParserImpl;
import com.metrolist.innertubex.models.YouTubeLocale;
import com.music.bitchord.data.Http;
import com.music.bitchord.data.MonotonicClock;
import com.music.bitchord.data.TrackLog;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.api.ClientPluginInstance;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000f*\u0002$+\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002QRB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u001a\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0002J:\u0010;\u001a\u0004\u0018\u0001092\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>2\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@2\b\b\u0002\u0010A\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010BJ\u001c\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010D2\u0006\u0010E\u001a\u00020\u0005J\u0010\u0010F\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020\u0005J\u0016\u0010G\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005J\u0006\u0010I\u001a\u00020\u0018J\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050@2\u0006\u0010<\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020908X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010:\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0808X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020>X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020>X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020>X\u0082T¢\u0006\u0002\n\u0000¨\u0006S",
   d2 = {
         "Lcom/music/bitchord/data/innertube/InnerTubeXResolver;",
         "",
         "<init>",
         "()V",
         "TAG",
         "",
         "debugLogging",
         "",
         "getDebugLogging",
         "()Z",
         "setDebugLogging",
         "(Z)V",
         "autoPrewarm",
         "getAutoPrewarm",
         "setAutoPrewarm",
         "prefs",
         "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$ConfigStore;",
         "poTokens",
         "Lcom/metrolist/innertubex/extraction/TokenProvider;",
         "playerDir",
         "Ljava/io/File;",
         "warmup",
         "Lkotlinx/coroutines/Job;",
         "init",
         "",
         "filesDir",
         "store",
         "poTokenProvider",
         "warm",
         "delayMs",
         "",
         "readPlayer",
         "key",
         "writePlayer",
         "value",
         "tokenProvider",
         "com/music/bitchord/data/innertube/InnerTubeXResolver$tokenProvider$1",
         "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$tokenProvider$1;",
         "http",
         "Lio/ktor/client/HttpClient;",
         "logger",
         "Lcom/metrolist/innertubex/InnerTubeLogger;",
         "repository",
         "com/music/bitchord/data/innertube/InnerTubeXResolver$repository$1",
         "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$repository$1;",
         "innerTube",
         "Lcom/metrolist/innertubex/InnerTube;",
         "remoteStore",
         "Lcom/metrolist/innertubex/cipher/RemotePlayerConfigStore;",
         "cipherService",
         "Lcom/metrolist/innertubex/cipher/YouTubeCipherService;",
         "extractor",
         "Lcom/metrolist/innertubex/extraction/InnerTubeExtractor;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "minted",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$Extracted;",
         "excluded",
         "extract",
         "videoId",
         "maxKbps",
         "",
         "skipClients",
         "",
         "requireM4a",
         "(Ljava/lang/String;ILjava/util/Set;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "headersFor",
         "",
         "url",
         "onRefused",
         "exclude",
         "profileId",
         "onSessionChanged",
         "excludedFor",
         "PLAYER_CONFIG_URL",
         "LOW_KBPS",
         "EXCLUDE_MS",
         "MAX_REMEMBERED",
         "WARM_DELAY_MS",
         "KEPT_PLAYERS",
         "Extracted",
         "ConfigStore",
         "shared"
   }
)
@SourceDebugExtension(
   "SMAP\nInnerTubeXResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerTubeXResolver.kt\ncom/music/bitchord/data/innertube/InnerTubeXResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,307:1\n1#2:308\n1#2:317\n3938#3:309\n4474#3,2:310\n1233#4:312\n2068#4,2:313\n113#5,2:315\n*S KotlinDebug\n*F\n+ 1 InnerTubeXResolver.kt\ncom/music/bitchord/data/innertube/InnerTubeXResolver\n*L\n281#1:317\n142#1:309\n142#1:310,2\n142#1:312\n143#1:313,2\n281#1:315,2\n*E\n"
)
public final class InnerTubeXResolver {
   @NotNull
   public static final InnerTubeXResolver INSTANCE = new InnerTubeXResolver();
   @NotNull
   private static final String TAG = "BitChord";
   private static volatile boolean debugLogging;
   private static volatile boolean autoPrewarm = true;
   @Nullable
   private static InnerTubeXResolver.ConfigStore prefs;
   @Nullable
   private static TokenProvider poTokens;
   @Nullable
   private static File playerDir;
   @Nullable
   private static Job warmup;
   @NotNull
   private static final <unrepresentable> tokenProvider = new TokenProvider() {
      @Override
      public TokenProviderCapabilities getCapabilities() {
         TokenProvider var10000 = InnerTubeXResolver.poTokens;
         if (var10000 != null) {
            TokenProviderCapabilities var1 = var10000.getCapabilities();
            if (var1 != null) {
               return var1;
            }
         }

         return new TokenProviderCapabilities(SetsKt.emptySet(), false);
      }

      @Override
      public Object getPoToken(String videoId, String visitorData, String cookie, Continuation<? super PoTokenResult> $completion) {
         TokenProvider var10000 = InnerTubeXResolver.poTokens;
         return var10000 != null ? var10000.getPoToken(videoId, visitorData, cookie, $completion) : null;
      }

      @Override
      public Object close(Continuation<? super Unit> $completion) {
         TokenProvider var10000 = InnerTubeXResolver.poTokens;
         if (var10000 != null) {
            Object var2 = var10000.close($completion);
            return var2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var2 : Unit.INSTANCE;
         } else {
            return Unit.INSTANCE;
         }
      }
   };
   @NotNull
   private static final HttpClient http = HttpClientKt.HttpClient(OkHttp.INSTANCE, InnerTubeXResolver::http$lambda$0);
   @NotNull
   private static final InnerTubeLogger logger = InnerTubeXResolver::logger$lambda$0;
   @NotNull
   private static final <unrepresentable> repository = new PlayerConfigRepository() {
      private final String sourceUrl = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json";
      private final String defaultSourceUrl = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json";

      @Override
      public boolean getEnabled() {
         return InnerTubeXResolver.prefs != null;
      }

      @Override
      public String getSourceUrl() {
         return this.sourceUrl;
      }

      @Override
      public String getDefaultSourceUrl() {
         return this.defaultSourceUrl;
      }

      @Override
      public String getCachedJson() {
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         String var1 = var10000 != null ? var10000.getString("json") : null;
         if (var1 == null) {
            var1 = "";
         }

         return var1;
      }

      @Override
      public void setCachedJson(String value) {
         Intrinsics.checkNotNullParameter(value, "value");
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         if (var10000 != null) {
            var10000.putString("json", value);
         }
      }

      @Override
      public long getCachedAtMs() {
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         if (var10000 != null) {
            Long var1 = var10000.getLong("cached_at_ms");
            if (var1 != null) {
               return var1;
            }
         }

         return 0L;
      }

      @Override
      public void setCachedAtMs(long value) {
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         if (var10000 != null) {
            var10000.putLong("cached_at_ms", value);
         }
      }

      @Override
      public String getCachedSourceUrl() {
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         String var1 = var10000 != null ? var10000.getString("source_url") : null;
         if (var1 == null) {
            var1 = "";
         }

         return var1;
      }

      @Override
      public void setCachedSourceUrl(String value) {
         Intrinsics.checkNotNullParameter(value, "value");
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         if (var10000 != null) {
            var10000.putString("source_url", value);
         }
      }

      @Override
      public String getCachedEtag() {
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         String var1 = var10000 != null ? var10000.getString("etag") : null;
         if (var1 == null) {
            var1 = "";
         }

         return var1;
      }

      @Override
      public void setCachedEtag(String value) {
         Intrinsics.checkNotNullParameter(value, "value");
         InnerTubeXResolver.ConfigStore var10000 = InnerTubeXResolver.prefs;
         if (var10000 != null) {
            var10000.putString("etag", value);
         }
      }
   };
   @NotNull
   private static final InnerTube innerTube = new InnerTube(http, null, logger, 2, null);
   @NotNull
   private static final RemotePlayerConfigStore remoteStore = new RemotePlayerConfigStore(http, repository, logger);
   @NotNull
   private static final YouTubeCipherService cipherService = new YouTubeCipherService(http, remoteStore, logger);
   @NotNull
   private static final InnerTubeExtractor extractor = new InnerTubeExtractor(
      new YtConfigParserImpl(http, innerTube, remoteStore, logger), cipherService, innerTube, null, tokenProvider, null, logger, 40, null
   );
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));
   @NotNull
   private static final ConcurrentHashMap<String, InnerTubeXResolver.Extracted> minted = new ConcurrentHashMap<>();
   @NotNull
   private static final ConcurrentHashMap<String, ConcurrentHashMap<String, Long>> excluded = new ConcurrentHashMap<>();
   @NotNull
   private static final String PLAYER_CONFIG_URL = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json";
   private static final int LOW_KBPS = 64;
   private static final long EXCLUDE_MS = 600000L;
   private static final int MAX_REMEMBERED = 64;
   private static final long WARM_DELAY_MS = 2000L;
   private static final int KEPT_PLAYERS = 3;

   private InnerTubeXResolver() {
   }

   public final boolean getDebugLogging() {
      return debugLogging;
   }

   public final void setDebugLogging(boolean var1) {
      debugLogging = var1/* $VF was: <set-?> */;
   }

   public final boolean getAutoPrewarm() {
      return autoPrewarm;
   }

   public final void setAutoPrewarm(boolean var1) {
      autoPrewarm = var1/* $VF was: <set-?> */;
   }

   public final void init(@NotNull File filesDir, @NotNull InnerTubeXResolver.ConfigStore store, @Nullable TokenProvider poTokenProvider) {
      Intrinsics.checkNotNullParameter(filesDir, "filesDir");
      Intrinsics.checkNotNullParameter(store, "store");
      prefs = store;
      poTokens = poTokenProvider;
      File var4 = new File(filesDir, "innertubex_players");
      File $this$init_u24lambda_u240 = var4;
      int var6/* $VF was: $i$a$-apply-InnerTubeXResolver$init$1 */ = 0;
      $this$init_u24lambda_u240.mkdirs();
      playerDir = var4;
      BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  YouTubeCipherService var10000 = InnerTubeXResolver.cipherService;
                  Function2 var10001 = (Function2)(new Function2<String, Continuation<? super String>, Object>(InnerTubeXResolver.INSTANCE) {
                     public final Object invoke(String p0, Continuation<? super String> $completionx) {
                        return <unrepresentable>.invokeSuspend$readPlayer((InnerTubeXResolver)this.receiver, p0, $completionx);
                     }
                  });
                  Function3 var10002 = (Function3)(new Function3<String, String, Continuation<? super Unit>, Object>(InnerTubeXResolver.INSTANCE) {
                     public final Object invoke(String p0, String p1, Continuation<? super Unit> $completionx) {
                        return <unrepresentable>.invokeSuspend$writePlayer((InnerTubeXResolver)this.receiver, p0, p1, $completionx);
                     }
                  });
                  Continuation var10003 = this;
                  this.label = 1;
                  if (var10000.setPreprocessedPlayerCache(var10001, var10002, var10003) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            if (InnerTubeXResolver.INSTANCE.getAutoPrewarm()) {
               InnerTubeXResolver.INSTANCE.warm(2000L);
            }

            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return new <anonymous constructor>($completion);
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
   }

   private final void warm(final long delayMs) {
      if (warmup != null) {
         Job.cancel$default(warmup, (CancellationException)null, 1, null);
      }

      warmup = BuildersKt.launch$default(
         scope,
         null,
         null,
         (Function2)(
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               Object L$2;
               long J$0;
               int I$0;
               int label;

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               @Override
               public final Object invokeSuspend(Object $result) {
                  long start;
                  CoroutineScope $this$invokeSuspend_u24lambda_u240;
                  label70: {
                     label74: {
                        CoroutineScope $this$launch;
                        InnerTube var8;
                        Object var9;
                        int var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */;
                        Object var10000;
                        label75: {
                           $this$launch = (CoroutineScope)this.L$0;
                           var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 long var29 = delayMs;
                                 Continuation var10001 = this;
                                 this.L$0 = $this$launch;
                                 this.label = 1;
                                 if (DelayKt.delay(var29, var10001) == var9) {
                                    return var9;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              case 2:
                                 var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */ = this.I$0;
                                 start = this.J$0;
                                 var8 = (InnerTube)this.L$2;
                                 $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$1;

                                 try {
                                    ResultKt.throwOnFailure($result);
                                    var10000 = $result;
                                    break label75;
                                 } catch (Throwable var13) {
                                    $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                                       ResultKt.createFailure(var13)
                                    );
                                    break label70;
                                 }
                              case 3:
                                 var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */ = this.I$0;
                                 start = this.J$0;
                                 $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$1;

                                 try {
                                    ResultKt.throwOnFailure($result);
                                    break label74;
                                 } catch (Throwable var14) {
                                    $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                                       ResultKt.createFailure(var14)
                                    );
                                    break label70;
                                 }
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           start = MonotonicClock.INSTANCE.getNowMs().invoke().longValue();
                           CoroutineScope var5 = $this$launch;

                           try {
                              $this$invokeSuspend_u24lambda_u240 = var5;
                              var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */ = 0;
                              InnerTubeXResolver.innerTube.setCookie(Innertube.INSTANCE.getCookie());
                              var8 = InnerTubeXResolver.innerTube;
                              Innertube var30 = Innertube.INSTANCE;
                              this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                              this.L$1 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                              this.L$2 = var8;
                              this.J$0 = start;
                              this.I$0 = var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */;
                              this.label = 2;
                              var10000 = Innertube.ensureVisitorData$default(var30, false, this, 1, null);
                           } catch (Throwable var12) {
                              $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                                 ResultKt.createFailure(var12)
                              );
                              break label70;
                           }

                           if (var10000 == var9) {
                              return var9;
                           }
                        }

                        try {
                           var8.setVisitorData((String)var10000);
                           InnerTubeXResolver.innerTube.setLocale(new YouTubeLocale("US", Innertube.INSTANCE.getCurrentLanguage()));
                           InnerTubeExtractor var31 = InnerTubeXResolver.extractor;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                           this.L$1 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                           this.L$2 = null;
                           this.J$0 = start;
                           this.I$0 = var23/* $VF was: $i$a$-runCatching-InnerTubeXResolver$warm$1$1 */;
                           this.label = 3;
                           var10000 = var31.prewarm(this);
                        } catch (Throwable var11) {
                           $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                              ResultKt.createFailure(var11)
                           );
                           break label70;
                        }

                        if (var10000 == var9) {
                           return var9;
                        }
                     }

                     try {
                        $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                     } catch (Throwable var10) {
                        $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                           ResultKt.createFailure(var10)
                        );
                     }
                  }

                  Object var15 = $this$invokeSuspend_u24lambda_u240;
                  Throwable var33 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var15);
                  if (var33 != null) {
                     $this$invokeSuspend_u24lambda_u240 = var33;
                     Throwable it = $this$invokeSuspend_u24lambda_u240;
                     int var27/* $VF was: $i$a$-onFailure-InnerTubeXResolver$warm$1$2 */ = 0;
                     if (it instanceof CancellationException) {
                        throw it;
                     }
                  }

                  var15 = var15;
                  var33 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var15);
                  if (var33 != null) {
                     $this$invokeSuspend_u24lambda_u240 = var33;
                     Throwable it = $this$invokeSuspend_u24lambda_u240;
                     int var28/* $VF was: $i$a$-onFailure-InnerTubeXResolver$warm$1$3 */ = 0;
                     TrackLog.w$default(TrackLog.INSTANCE, "BitChord", "InnerTubeX warm-up failed: " + it.getMessage(), null, 4, null);
                  }

                  var15 = var15;
                  if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var15)) {
                     $this$invokeSuspend_u24lambda_u240 = (Unit)var15;
                     int var26/* $VF was: $i$a$-onSuccess-InnerTubeXResolver$warm$1$4 */ = 0;
                     TrackLog.d$default(
                        TrackLog.INSTANCE,
                        "BitChord",
                        "InnerTubeX warmed in " + (MonotonicClock.INSTANCE.getNowMs().invoke().longValue() - start) + "ms",
                        null,
                        4,
                        null
                     );
                  }

                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>((long)$completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         3,
         null
      );
   }

   private final String readPlayer(String key) {
      if (playerDir != null) {
         File it = playerDir;
         int var3/* $VF was: $i$a$-let-InnerTubeXResolver$readPlayer$1 */ = 0;
         it = new File(it, key);
         File itx = it;
         int var4/* $VF was: $i$a$-takeIf-InnerTubeXResolver$readPlayer$2 */ = 0;
         File var10000 = itx.isFile() ? it : null;
         if (var10000 != null) {
            return FilesKt.readText$default(var10000, null, 1, null);
         }
      }

      return null;
   }

   private final void writePlayer(String key, String value) {
      if (playerDir != null) {
         File dir = playerDir;
         File file = new File(dir, key);
         if (value == null) {
            file.delete();
         } else {
            File tmp = new File(dir, key + ".tmp");
            FilesKt.writeText$default(tmp, value, null, 2, null);
            tmp.renameTo(file);
            File[] var6 = dir.listFiles();
            if (var6 != null) {
               Object[] $this$filter$iv = var6;
               int $i$f$filter = 0;
               Object[] $this$forEach$iv = $this$filter$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$filterTo = 0;
               int element$iv = 0;

               for (int it = $this$forEach$iv.length; element$iv < it; element$iv++) {
                  Object element$iv$iv = $this$forEach$iv[element$iv];
                  File itx = (File)element$iv$iv;
                  int var16/* $VF was: $i$a$-filter-InnerTubeXResolver$writePlayer$1 */ = 0;
                  String var10000 = itx.getName();
                  Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
                  if (!StringsKt.endsWith$default(var10000, ".tmp", false, 2, null)) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               var $this$sortedByDescending$iv = (Iterable & List)destination$iv$iv;
               int $i$f$sortedByDescending = 0;
               List var17 = CollectionsKt.sortedWith($this$sortedByDescending$iv, new InnerTubeXResolver$writePlayer$$inlined$sortedByDescending$1());
               if (var17 != null) {
                  List var19 = CollectionsKt.drop(var17, 3);
                  if (var19 != null) {
                     Iterable var21 = var19;
                     int $i$f$forEach = 0;

                     for (Object element$ivx : var21) {
                        File it = (File)element$ivx;
                        int var26/* $VF was: $i$a$-forEach-InnerTubeXResolver$writePlayer$3 */ = 0;
                        it.delete();
                     }
                  }
               }
            }
         }
      }
   }

   @Nullable
   public final Object extract(
      @NotNull String videoId,
      int maxKbps,
      @NotNull Set<String> skipClients,
      boolean requireM4a,
      @NotNull Continuation<? super InnerTubeXResolver.Extracted> $completion
   ) {
      Continuation $continuation;
      label78: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label78;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            int I$0;
            boolean Z$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return InnerTubeXResolver.this.extract(null, 0, null, false, this);
            }
         };
      }

      Object var10000;
      label82: {
         Object $result = $continuation.result;
         Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         InnerTube var10;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               innerTube.setCookie(Innertube.INSTANCE.getCookie());
               var10 = innerTube;
               Innertube var20 = Innertube.INSTANCE;
               $continuation.L$0 = videoId;
               $continuation.L$1 = skipClients;
               $continuation.L$2 = var10;
               $continuation.I$0 = maxKbps;
               $continuation.Z$0 = requireM4a;
               $continuation.label = 1;
               var10000 = Innertube.ensureVisitorData$default(var20, false, $continuation, 1, null);
               if (var10000 == var13) {
                  return var13;
               }
               break;
            case 1:
               requireM4a = $continuation.Z$0;
               maxKbps = $continuation.I$0;
               var10 = (InnerTube)$continuation.L$2;
               skipClients = (Set)$continuation.L$1;
               videoId = (String)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            case 2:
               requireM4a = $continuation.Z$0;
               maxKbps = $continuation.I$0;
               skipClients = (Set)$continuation.L$1;
               videoId = (String)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = (ExtractedStream)$result;
               break label82;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var10.setVisitorData((String)var10000);
         innerTube.setLocale(new YouTubeLocale("US", Innertube.INSTANCE.getCurrentLanguage()));
         InnerTubeExtractor var21 = extractor;
         ContentHints var10002 = new ContentHints(null, null, null, null, null, null, null, false, null, false, null, 2047, null)
            .withStreamCapabilities(false, false, true);
         Set var10003 = SetsKt.plus(this.excludedFor(videoId), skipClients);
         AudioQuality var10004 = requireM4a ? AudioQuality.MP4 : (maxKbps <= 64 ? AudioQuality.LOW : AudioQuality.AUTO);
         String var10005 = PlaybackNonceKt.generateClientPlaybackNonce();
         $continuation.L$0 = videoId;
         $continuation.L$1 = SpillingKt.nullOutSpilledVariable(skipClients);
         $continuation.L$2 = null;
         $continuation.I$0 = maxKbps;
         $continuation.Z$0 = requireM4a;
         $continuation.label = 2;
         var10000 = (ExtractedStream)var21.extract(videoId, var10002, var10003, var10004, var10005, $continuation);
         if (var10000 == var13) {
            return var13;
         }
      }

      var10000 = var10000;
      if (var10000 == null) {
         return null;
      }

      ExtractedStream stream = var10000;
      if (stream.getSabrBootstrap() != null) {
         int var17/* $VF was: $i$a$-check-InnerTubeXResolver$extract$2 */ = 0;
         String var18 = "SABR is not supported by this playback engine";
         throw new IllegalStateException(var18.toString());
      }

      String var23 = stream.getMimeType();
      if (var23 == null) {
         var23 = "";
      }

      String mime = var23;
      String var24 = stream.getAudioUrl();
      Integer var25 = stream.getBitrate();
      int var26 = (var25 != null ? var25 : 0) / 1000;
      CharSequence var9 = stream.getCodecs();
      InnerTubeXResolver.Extracted extracted = new InnerTubeXResolver.Extracted(
         videoId,
         var24,
         var26,
         var9 == null || StringsKt.isBlank(var9) ? mime : mime + "; codecs=\"" + stream.getCodecs() + "\"",
         stream.getLoudnessDb(),
         stream.getClientName(),
         stream.getProfileId(),
         stream.getHeaders()
      );
      if (minted.size() >= 64) {
         minted.clear();
      }

      minted.put(extracted.getUrl(), extracted);
      return extracted;
   }

   @Nullable
   public final Map<String, String> headersFor(@NotNull String url) {
      Intrinsics.checkNotNullParameter(url, "url");
      InnerTubeXResolver.Extracted var10000 = minted.get(url);
      return var10000 != null ? var10000.getHeaders() : null;
   }

   @Nullable
   public final String onRefused(@NotNull String url) {
      Intrinsics.checkNotNullParameter(url, "url");
      InnerTubeXResolver.Extracted var10000 = minted.remove(url);
      if (var10000 == null) {
         return null;
      }

      InnerTubeXResolver.Extracted refused = var10000;
      this.exclude(refused.getVideoId(), refused.getProfileId());
      BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         Object L$1;
         int I$0;
         int label;

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         @Override
         public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope)this.L$0;
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000x;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  CoroutineScope var3x = $this$launch;

                  try {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = var3x;
                     int var15/* $VF was: $i$a$-runCatching-InnerTubeXResolver$onRefused$1$1 */ = 0;
                     YouTubeCipherService var16 = InnerTubeXResolver.cipherService;
                     this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                     this.L$1 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                     this.I$0 = var15/* $VF was: $i$a$-runCatching-InnerTubeXResolver$onRefused$1$1 */;
                     this.label = 1;
                     var10000x = var16.refreshAfterStreamRejection(this);
                  } catch (Throwable var8) {
                     Object var11 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
                     return Unit.INSTANCE;
                  }

                  if (var10000x == var6) {
                     return var6;
                  }
                  break;
               case 1:
                  int var5/* $VF was: $i$a$-runCatching-InnerTubeXResolver$onRefused$1$1 */ = this.I$0;
                  CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$1;

                  try {
                     ResultKt.throwOnFailure($result);
                     var10000x = $result;
                     break;
                  } catch (Throwable var9) {
                     $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
                     return Unit.INSTANCE;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               Object var14 = Result.constructor_impl/* $VF was: constructor-impl */(Boxing.boxBoolean((Boolean)var10000x));
            } catch (Throwable var7) {
               Object var13 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
            }

            return Unit.INSTANCE;
         }

         @Override
         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation<Unit>)var3;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }), 3, null);
      return refused.getVideoId();
   }

   public final void exclude(@NotNull String videoId, @NotNull String profileId) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      Intrinsics.checkNotNullParameter(profileId, "profileId");
      TrackLog.INSTANCE.w("BitChord", "InnerTubeX: " + profileId + " refused " + videoId + "; skipping it for this track", videoId);
      ConcurrentMap $this$getOrPut$iv = excluded;
      Object key$iv = videoId;
      int $i$f$getOrPut = 0;
      Object var10000 = $this$getOrPut$iv.get(key$iv);
      if (var10000 == null) {
         int var7/* $VF was: $i$a$-getOrPut-InnerTubeXResolver$exclude$1 */ = 0;
         Object default$iv = new ConcurrentHashMap();
         int var9/* $VF was: $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv */ = 0;
         var10000 = $this$getOrPut$iv.putIfAbsent(key$iv, default$iv);
         if (var10000 == null) {
            var10000 = default$iv;
         }
      }

      Intrinsics.checkNotNullExpressionValue(var10000, "getOrPut(...)");
      Map var3 = (Map)var10000;
      Long var10 = MonotonicClock.INSTANCE.getNowMs().invoke().longValue() + 600000L;
      var3.put(profileId, var10);
   }

   public final void onSessionChanged() {
      excluded.clear();
      minted.clear();
      if (prefs != null && autoPrewarm) {
         this.warm(0L);
      }
   }

   private final Set<String> excludedFor(String videoId) {
      ConcurrentHashMap var10000 = excluded.get(videoId);
      if (var10000 == null) {
         return SetsKt.emptySet();
      }

      ConcurrentHashMap entries = var10000;
      long now = MonotonicClock.INSTANCE.getNowMs().invoke().longValue();
      Set var5 = entries.entrySet();
      Intrinsics.checkNotNullExpressionValue(var5, "<get-entries>(...)");
      CollectionsKt.removeAll((Iterable<? extends Entry>)var5, InnerTubeXResolver::excludedFor$lambda$0);
      Set var6 = entries.keySet();
      Intrinsics.checkNotNullExpressionValue(var6, "<get-keys>(...)");
      return CollectionsKt.toSet(var6);
   }

   private static final Unit http$lambda$0$1$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setExplicitNulls(false);
      $this$Json.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0$0(OkHttpConfig $this$engine) {
      Intrinsics.checkNotNullParameter($this$engine, "$this$engine");
      $this$engine.setPreconfigured(Http.INSTANCE.getClient());
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0$1(ContentNegotiationConfig $this$install) {
      Intrinsics.checkNotNullParameter($this$install, "$this$install");
      JsonSupportKt.json$default($this$install, JsonKt.Json$default(null, InnerTubeXResolver::http$lambda$0$1$0, 1, null), null, 2, null);
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0$2(HttpTimeoutConfig $this$install) {
      Intrinsics.checkNotNullParameter($this$install, "$this$install");
      $this$install.setRequestTimeoutMillis(30000L);
      $this$install.setConnectTimeoutMillis(15000L);
      $this$install.setSocketTimeoutMillis(20000L);
      return Unit.INSTANCE;
   }

   private static final Unit http$lambda$0(HttpClientConfig $this$HttpClient) {
      Intrinsics.checkNotNullParameter($this$HttpClient, "$this$HttpClient");
      $this$HttpClient.engine(InnerTubeXResolver::http$lambda$0$0);
      $this$HttpClient.install(
         (HttpClientPlugin<? extends ContentNegotiationConfig, ClientPluginInstance<ContentNegotiationConfig>>)ContentNegotiationKt.getContentNegotiation(),
         InnerTubeXResolver::http$lambda$0$1
      );
      $this$HttpClient.install(
         (HttpClientPlugin<? extends HttpTimeoutConfig, ClientPluginInstance<HttpTimeoutConfig>>)HttpTimeoutKt.getHttpTimeout(),
         InnerTubeXResolver::http$lambda$0$2
      );
      $this$HttpClient.setExpectSuccess(false);
      return Unit.INSTANCE;
   }

   private static final CharSequence logger$lambda$0$0(Entry it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getKey() + "=" + it.getValue();
   }

   private static final void logger$lambda$0(InnerTubeLogEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getLevel() != InnerTubeLogLevel.DEBUG || debugLogging) {
         String details = event.getDetails().isEmpty()
            ? ""
            : CollectionsKt.joinToString$default(event.getDetails().entrySet(), null, " [", "]", 0, null, InnerTubeXResolver::logger$lambda$0$0, 25, null);
         String line = "ITX " + event.getTag() + ": " + event.getMessage() + details;
         if (event.getLevel() != InnerTubeLogLevel.INFO && event.getLevel() != InnerTubeLogLevel.DEBUG) {
            TrackLog.w$default(TrackLog.INSTANCE, "BitChord", line, null, 4, null);
         } else {
            TrackLog.d$default(TrackLog.INSTANCE, "BitChord", line, null, 4, null);
         }
      }
   }

   private static final boolean excludedFor$lambda$0(long $now, Entry it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return ((Number)it.getValue()).longValue() <= $now;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&¨\u0006\fÀ\u0006\u0003",
      d2 = {
            "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$ConfigStore;",
            "",
            "getString",
            "",
            "key",
            "getLong",
            "",
            "(Ljava/lang/String;)Ljava/lang/Long;",
            "putString",
            "",
            "value",
            "putLong",
            "shared"
      }
   )
   public interface ConfigStore {
      @Nullable
      String getString(@NotNull String var1);

      @Nullable
      Long getLong(@NotNull String var1);

      void putString(@NotNull String var1, @NotNull String var2);

      void putLong(@NotNull String var1, long var2);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0010\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d",
      d2 = {
            "Lcom/music/bitchord/data/innertube/InnerTubeXResolver$Extracted;",
            "",
            "videoId",
            "",
            "url",
            "kbps",
            "",
            "mimeType",
            "loudnessDb",
            "",
            "clientName",
            "profileId",
            "headers",
            "",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V",
            "getVideoId",
            "()Ljava/lang/String;",
            "getUrl",
            "getKbps",
            "()I",
            "getMimeType",
            "getLoudnessDb",
            "()Ljava/lang/Double;",
            "Ljava/lang/Double;",
            "getClientName",
            "getProfileId",
            "getHeaders",
            "()Ljava/util/Map;",
            "shared"
      }
   )
   public static final class Extracted {
      @NotNull
      private final String videoId;
      @NotNull
      private final String url;
      private final int kbps;
      @NotNull
      private final String mimeType;
      @Nullable
      private final Double loudnessDb;
      @NotNull
      private final String clientName;
      @NotNull
      private final String profileId;
      @NotNull
      private final Map<String, String> headers;

      public Extracted(
         @NotNull String videoId,
         @NotNull String url,
         int kbps,
         @NotNull String mimeType,
         @Nullable Double loudnessDb,
         @NotNull String clientName,
         @NotNull String profileId,
         @NotNull Map<String, String> headers
      ) {
         Intrinsics.checkNotNullParameter(videoId, "videoId");
         Intrinsics.checkNotNullParameter(url, "url");
         Intrinsics.checkNotNullParameter(mimeType, "mimeType");
         Intrinsics.checkNotNullParameter(clientName, "clientName");
         Intrinsics.checkNotNullParameter(profileId, "profileId");
         Intrinsics.checkNotNullParameter(headers, "headers");
         super();
         this.videoId = videoId;
         this.url = url;
         this.kbps = kbps;
         this.mimeType = mimeType;
         this.loudnessDb = loudnessDb;
         this.clientName = clientName;
         this.profileId = profileId;
         this.headers = headers;
      }

      @NotNull
      public final String getVideoId() {
         return this.videoId;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      public final int getKbps() {
         return this.kbps;
      }

      @NotNull
      public final String getMimeType() {
         return this.mimeType;
      }

      @Nullable
      public final Double getLoudnessDb() {
         return this.loudnessDb;
      }

      @NotNull
      public final String getClientName() {
         return this.clientName;
      }

      @NotNull
      public final String getProfileId() {
         return this.profileId;
      }

      @NotNull
      public final Map<String, String> getHeaders() {
         return this.headers;
      }
   }
}
