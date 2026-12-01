package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.MoodGenre;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.SearchResult.TopTrack;
import com.music.bitchord.data.model.SearchResult.Track;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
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
   d1 = "\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003\u0013\u0016\u0019\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\\B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ3\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00052\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002J\u001c\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)H\u0086@¢\u0006\u0004\b,\u0010-J,\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b0\u00101J\u0012\u00108\u001a\u0004\u0018\u0001032\u0006\u0010'\u001a\u00020\u0005H\u0002J$\u00109\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0018\u00010:2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u001e\u0010;\u001a\u00020 2\u0006\u0010'\u001a\u00020\u00052\f\u0010<\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020>0*2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020+0*J,\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0*0)2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b@\u00101J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020B0)2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0004\bC\u0010DJ\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020B0*2\u0006\u0010F\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010GJ\u0014\u0010H\u001a\u00020I*\u00020B2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0014\u0010J\u001a\u00020I*\u00020B2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J#\u0010K\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u0005H\u0000¢\u0006\u0002\bNJ\u001c\u0010O\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020IH\u0002J\u0010\u0010R\u001a\u00020I2\u0006\u0010/\u001a\u00020\u0005H\u0002J\u0010\u0010T\u001a\u00020I2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0016\u0010U\u001a\u0004\u0018\u00010\u0005*\u00020P2\u0006\u0010V\u001a\u00020\u0005H\u0002J\u0016\u0010W\u001a\u0004\u0018\u00010P*\u00020P2\u0006\u0010V\u001a\u00020\u0005H\u0002J\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0**\u00020P2\u0006\u0010V\u001a\u00020\u0005H\u0002J\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050**\u00020P2\u0006\u0010V\u001a\u00020\u0005H\u0002J\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00050**\u00020P2\u0006\u0010V\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient;",
         "",
         "<init>",
         "()V",
         "PAGE_PREFIX",
         "",
         "SONG_PREFIX",
         "RADIO_PREFIX",
         "MOOD_PREFIX",
         "ARTWORK_PX",
         "",
         "NEW_URL",
         "DAY_MILLIS",
         "",
         "dayStartUtc",
         "now",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "cache",
         "com/music/bitchord/desktop/DesktopAppleBrowseClient$cache$1",
         "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$cache$1;",
         "resolved",
         "com/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1",
         "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1;",
         "details",
         "com/music/bitchord/desktop/DesktopAppleBrowseClient$details$1",
         "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$details$1;",
         "trackDetail",
         "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$TrackDetail;",
         "item",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "rememberDetail",
         "",
         "browseId",
         "album",
         "albumUrl",
         "durationMs",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V",
         "absolutePageUrl",
         "url",
         "newPage",
         "Lkotlin/Result;",
         "",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "newPage-IoAF18A",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "page",
         "title",
         "page-0E7RQCE",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "pagesDirectory",
         "Ljava/nio/file/Path;",
         "getPagesDirectory",
         "()Ljava/nio/file/Path;",
         "pagesDirectory$delegate",
         "Lkotlin/Lazy;",
         "pageFile",
         "readDisk",
         "Lkotlin/Pair;",
         "writeDisk",
         "shelves",
         "categories",
         "Lcom/music/bitchord/data/model/MoodGenre;",
         "releaseTracks",
         "releaseTracks-0E7RQCE",
         "resolveSong",
         "Lcom/music/bitchord/data/model/Song;",
         "resolveSong-gIAlu-s",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sourceSongs",
         "term",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "isExactMatchFor",
         "",
         "isNearMatchFor",
         "parse",
         "html",
         "pageTitle",
         "parse$desktopApp",
         "parseItem",
         "Lkotlinx/serialization/json/JsonObject;",
         "liveGrid",
         "isAppleExclusive",
         "APPLE_EXCLUSIVE_MARKERS",
         "validPageUrl",
         "text",
         "key",
         "obj",
         "array",
         "Lkotlinx/serialization/json/JsonElement;",
         "links",
         "names",
         "TrackDetail",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopAppleBrowseClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleBrowseClient.kt\ncom/music/bitchord/desktop/DesktopAppleBrowseClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,427:1\n1#2:428\n1#2:451\n1#2:454\n1#2:479\n1#2:508\n1#2:528\n1#2:555\n1#2:566\n1#2:580\n1#2:594\n1#2:611\n1#2:625\n1795#3,10:429\n2068#3:439\n1795#3,10:440\n2068#3:450\n2069#3:452\n1805#3:453\n2069#3:455\n1805#3:456\n2068#3:459\n2069#3:463\n777#3:465\n873#3,2:466\n1795#3,10:468\n2068#3:478\n2069#3:480\n1805#3:481\n1544#3:482\n1633#3,5:483\n777#3:488\n873#3,2:489\n296#3,2:491\n296#3,2:493\n296#3,2:495\n1795#3,10:497\n2068#3:507\n2069#3:509\n1805#3:510\n1939#3,2:511\n1960#3,3:513\n1941#3:516\n1795#3,10:517\n2068#3:527\n2069#3:529\n1805#3:530\n296#3,2:531\n1795#3,10:533\n2068#3:543\n1795#3,10:544\n2068#3:554\n2069#3:556\n1805#3:557\n1849#3,8:558\n2069#3:567\n1805#3:568\n1795#3,10:569\n2068#3:579\n2069#3:581\n1805#3:582\n1795#3,10:583\n2068#3:593\n2069#3:595\n1805#3:596\n1960#3,3:597\n1795#3,10:600\n2068#3:610\n2069#3:612\n1805#3:613\n1795#3,10:614\n2068#3:624\n2069#3:626\n1805#3:627\n2068#3,2:628\n52#4,2:457\n29#4,3:460\n54#4:464\n*S KotlinDebug\n*F\n+ 1 DesktopAppleBrowseClient.kt\ncom/music/bitchord/desktop/DesktopAppleBrowseClient\n*L\n138#1:451\n136#1:454\n204#1:479\n251#1:508\n285#1:528\n293#1:555\n287#1:566\n337#1:580\n338#1:594\n382#1:611\n385#1:625\n136#1:429,10\n136#1:439\n138#1:440,10\n138#1:450\n138#1:452\n138#1:453\n136#1:455\n136#1:456\n172#1:459\n172#1:463\n203#1:465\n203#1:466,2\n204#1:468,10\n204#1:478\n204#1:480\n204#1:481\n223#1:482\n223#1:483,5\n223#1:488\n223#1:489,2\n238#1:491,2\n239#1:493,2\n241#1:495,2\n251#1:497,10\n251#1:507\n251#1:509\n251#1:510\n272#1:511,2\n272#1:513,3\n272#1:516\n285#1:517,10\n285#1:527\n285#1:529\n285#1:530\n286#1:531,2\n287#1:533,10\n287#1:543\n293#1:544,10\n293#1:554\n293#1:556\n293#1:557\n294#1:558,8\n287#1:567\n287#1:568\n337#1:569,10\n337#1:579\n337#1:581\n337#1:582\n338#1:583,10\n338#1:593\n338#1:595\n338#1:596\n357#1:597,3\n382#1:600,10\n382#1:610\n382#1:612\n382#1:613\n385#1:614,10\n385#1:624\n385#1:626\n385#1:627\n181#1:628,2\n171#1:457,2\n174#1:460,3\n171#1:464\n*E\n"
)
public final class DesktopAppleBrowseClient {
   @NotNull
   public static final DesktopAppleBrowseClient INSTANCE = new DesktopAppleBrowseClient();
   @NotNull
   public static final String PAGE_PREFIX = "apple-page:";
   @NotNull
   public static final String SONG_PREFIX = "apple-song:";
   @NotNull
   public static final String RADIO_PREFIX = "apple-radio:";
   @NotNull
   public static final String MOOD_PREFIX = "apple-mood:";
   private static final int ARTWORK_PX = 400;
   @NotNull
   private static final String NEW_URL = "https://music.apple.com/gb/new";
   private static final long DAY_MILLIS = 86400000L;
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopAppleBrowseClient::json$lambda$0, 1, null);
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, Pair<? extends Long, ? extends List<? extends HomeShelf>>>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, Pair<Long, List<HomeShelf>>> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 32;
      }
   };
   @NotNull
   private static final <unrepresentable> resolved = new LinkedHashMap<String, Song>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, Song> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 128;
      }
   };
   @NotNull
   private static final <unrepresentable> details = new LinkedHashMap<String, DesktopAppleBrowseClient.TrackDetail>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, DesktopAppleBrowseClient.TrackDetail> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 1024;
      }
   };
   @NotNull
   private static final Lazy pagesDirectory$delegate = LazyKt.lazy(DesktopAppleBrowseClient::pagesDirectory_delegate$lambda$0);
   @NotNull
   private static final List<String> APPLE_EXCLUSIVE_MARKERS;
   public static final int $stable = 8;

   private DesktopAppleBrowseClient() {
   }

   private final long dayStartUtc(long now) {
      return now - now % 86400000L;
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final DesktopAppleBrowseClient.TrackDetail trackDetail(@NotNull ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      synchronized (details) {
         int var3/* $VF was: $i$a$-synchronized-DesktopAppleBrowseClient$trackDetail$1 */ = 0;
         var var10000 = details;
         String var10001 = item.getBrowseId();
         if (var10001 == null) {
            var10001 = "";
         }

         return (DesktopAppleBrowseClient.TrackDetail)var10000.get((Object)var10001);
      }
   }

   // $VF: Extended synchronized range to monitorexit
   private final void rememberDetail(String browseId, String album, String albumUrl, Long durationMs) {
      if (album != null || albumUrl != null || durationMs != null) {
         synchronized (details) {
            int var6/* $VF was: $i$a$-synchronized-DesktopAppleBrowseClient$rememberDetail$1 */ = 0;
            details.put(browseId, new DesktopAppleBrowseClient.TrackDetail(album, albumUrl, durationMs));
            Unit var9 = Unit.INSTANCE;
         }
      }
   }

   private final String absolutePageUrl(String url) {
      String var2 = StringsKt.startsWith$default(url, "/", false, 2, null) ? "https://music.apple.com" + url : url;
      String p0 = var2;
      int var4/* $VF was: $i$a$-takeIf-DesktopAppleBrowseClient$absolutePageUrl$1 */ = 0;
      return this.validPageUrl(p0) ? var2 : null;
   }

   @Nullable
   public final Object newPage_IoAF18A/* $VF was: newPage-IoAF18A */(@NotNull Continuation<? super Result<? extends List<HomeShelf>>> $completion) {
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
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopAppleBrowseClient.this.newPage_IoAF18A/* $VF was: newPage-IoAF18A */(this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.label = 1;
            var10000 = this.page_0E7RQCE/* $VF was: page-0E7RQCE */("https://music.apple.com/gb/new", "New", $continuation);
            if (var10000 == var4) {
               return var4;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = ((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return var10000;
   }

   @Nullable
   public final Object page_0E7RQCE/* $VF was: page-0E7RQCE */(
      @NotNull final String url, @NotNull final String title, @NotNull Continuation<? super Result<? extends List<HomeShelf>>> $completion
   ) {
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
            Object L$1;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopAppleBrowseClient.this.page_0E7RQCE/* $VF was: page-0E7RQCE */(null, null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CoroutineContext var9 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends HomeShelf>>>, Object>(null) {
                  int label;

                  // $VF: Extended synchronized range to monitorexit
                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           long now = System.currentTimeMillis();
                           var failure = DesktopAppleBrowseClient.cache;
                           String var7 = url;
                           Pair var10000;
                           synchronized (failure) {
                              int var9/* $VF was: $i$a$-synchronized-DesktopAppleBrowseClient$page$2$kept$1 */ = 0;
                              Pair var30 = (Pair)DesktopAppleBrowseClient.cache.get((Object)var7);
                              var10000 = var30;
                           }

                           if (var10000 == null) {
                              var10000 = DesktopAppleBrowseClient.INSTANCE.readDisk(url);
                              if (var10000 != null) {
                                 Pair var23 = var10000;
                                 String var26 = url;
                                 Pair entry = var23;
                                 int var10/* $VF was: $i$a$-also-DesktopAppleBrowseClient$page$2$kept$2 */ = 0;
                                 synchronized (DesktopAppleBrowseClient.cache) {
                                    int var12/* $VF was: $i$a$-synchronized-DesktopAppleBrowseClient$page$2$kept$2$1 */ = 0;
                                    DesktopAppleBrowseClient.cache.put(var26, entry);
                                    Unit var35 = Unit.INSTANCE;
                                 }

                                 var10000 = var23;
                              } else {
                                 var10000 = null;
                              }
                           }

                           Pair kept = var10000;
                           if (kept != null && ((Number)kept.getFirst()).longValue() >= DesktopAppleBrowseClient.INSTANCE.dayStartUtc(now)) {
                              return Result.box_impl/* $VF was: box-impl */(Result.constructor_impl/* $VF was: constructor-impl */(kept.getSecond()));
                           } else {
                              String html;
                              try {
                                 if (!DesktopAppleBrowseClient.INSTANCE.validPageUrl(url)) {
                                    int var21/* $VF was: $i$a$-check-DesktopAppleBrowseClient$page$2$1 */ = 0;
                                    String var22 = "Invalid Apple Music page";
                                    throw new IllegalStateException(var22.toString());
                                 }

                                 String var37 = DesktopCanvasSourcesKt.canvasGet$default(url, null, 2, null);
                                 if (var37 == null) {
                                    var7 = "Could not load Apple Music";
                                    throw new IllegalStateException(var7.toString());
                                 }

                                 html = var37;
                                 List shelves = DesktopAppleBrowseClient.INSTANCE.parse$desktopApp(html, title);
                                 if (shelves.isEmpty()) {
                                    int var28/* $VF was: $i$a$-check-DesktopAppleBrowseClient$page$2$2 */ = 0;
                                    String var29 = "No music found on this Apple Music page";
                                    throw new IllegalStateException(var29.toString());
                                 }

                                 var var24 = DesktopAppleBrowseClient.cache;
                                 String var27 = url;
                                 synchronized (var24) {
                                    int var33/* $VF was: $i$a$-synchronized-DesktopAppleBrowseClient$page$2$3 */ = 0;
                                    DesktopAppleBrowseClient.cache.put(var27, TuplesKt.to(Boxing.boxLong(now), shelves));
                                    Unit var34 = Unit.INSTANCE;
                                 }

                                 DesktopAppleBrowseClient.INSTANCE.writeDisk(url, shelves);
                                 html = (String)Result.constructor_impl/* $VF was: constructor-impl */(shelves);
                              } catch (CancellationException cancelled) {
                                 throw cancelled;
                              } catch (Exception failure) {
                                 html = (String)(kept != null
                                    ? Result.constructor_impl/* $VF was: constructor-impl */(kept.getSecond())
                                    : Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(failure)));
                              }

                              return Result.box_impl/* $VF was: box-impl */(html);
                           }
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                     return new <anonymous constructor>($completionx);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Result<? extends List<HomeShelf>>> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(url);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(title);
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var9, var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            title = (String)$continuation.L$1;
            url = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return ((Result)var10000).unbox_impl/* $VF was: unbox-impl */();
   }

   private final Path getPagesDirectory() {
      Lazy var1 = pagesDirectory$delegate;
      Object var10000 = var1.getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (Path)var10000;
   }

   private final Path pageFile(String url) {
      DesktopAppleBrowseClient var2 = this;

      DesktopAppleBrowseClient $this$pageFile_u24lambda_u240;
      try {
         $this$pageFile_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopAppleBrowseClient$pageFile$1 */ = 0;
         MessageDigest var10000 = MessageDigest.getInstance("SHA-256");
         String var5 = url;
         Charset var10001 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         byte[] var11 = var5.getBytes(var10001);
         Intrinsics.checkNotNullExpressionValue(var11, "getBytes(...)");
         byte[] var10 = var10000.digest(var11);
         Intrinsics.checkNotNullExpressionValue(var10, "digest(...)");
         String digest = ArraysKt.joinToString$default((byte[])var10, "", null, null, 0, null, DesktopAppleBrowseClient::pageFile$lambda$0$0, 30, null);
         $this$pageFile_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(
            $this$pageFile_u24lambda_u240.getPagesDirectory().resolve(digest + ".v5.json")
         );
      } catch (Throwable var7) {
         $this$pageFile_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      Object var8 = $this$pageFile_u24lambda_u240;
      return (Path)(Result.isFailure_impl/* $VF was: isFailure-impl */(var8) ? null : var8);
   }

   private final Pair<Long, List<HomeShelf>> readDisk(String url) {
      DesktopAppleBrowseClient var2 = this;

      DesktopAppleBrowseClient $this$readDisk_u24lambda_u240;
      try {
         $this$readDisk_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopAppleBrowseClient$readDisk$1 */ = 0;
         Path var10000 = $this$readDisk_u24lambda_u240.pageFile(url);
         Pair var56;
         if (var10000 == null) {
            var56 = null;
         } else {
            Path file = var10000;
            long stamp = Files.getLastModifiedTime(file).toMillis();
            Json var49 = json;
            String var10001 = Files.readString(file, StandardCharsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var10001, "readString(...)");
            JsonElement shelves = var49.parseToJsonElement(var10001);
            JsonArray root = shelves instanceof JsonArray ? (JsonArray)shelves : null;
            List var50 = root;
            if (root == null) {
               var50 = CollectionsKt.emptyList();
            }

            Iterable $this$mapNotNull$iv = var50;
            int $i$f$mapNotNull = 0;
            Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            int $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               Object element$iv$iv = element$iv$iv$iv;
               int var20/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
               JsonElement element = (JsonElement)element$iv$iv;
               int var22/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$readDisk$1$shelves$1 */ = 0;
               JsonObject var51 = element instanceof JsonObject ? (JsonObject)element : null;
               HomeShelf var52;
               if ((element instanceof JsonObject ? (JsonObject)element : null) == null) {
                  var52 = null;
               } else {
                  JsonObject shelf = var51;
                  Iterable $this$mapNotNull$ivx = $this$readDisk_u24lambda_u240.array(shelf, "items");
                  int $i$f$mapNotNullx = 0;
                  Iterable $this$mapNotNullTo$iv$ivx = $this$mapNotNull$ivx;
                  var destination$iv$ivx = new ArrayList();
                  int $i$f$mapNotNullTox = 0;
                  Iterable $this$forEach$iv$iv$ivx = $this$mapNotNullTo$iv$ivx;
                  int $i$f$forEachx = 0;

                  for (Object element$iv$iv$ivx : $this$forEach$iv$iv$ivx) {
                     Object element$iv$ivx = element$iv$iv$ivx;
                     int var34/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$ivx */ = 0;
                     JsonElement row = (JsonElement)element$iv$ivx;
                     int var36/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$readDisk$1$shelves$1$items$1 */ = 0;
                     JsonObject var53 = row instanceof JsonObject ? (JsonObject)row : null;
                     ShelfItem var54;
                     if ((row instanceof JsonObject ? (JsonObject)row : null) == null) {
                        var54 = null;
                     } else {
                        JsonObject entry = var53;
                        String var55 = $this$readDisk_u24lambda_u240.text(entry, "browseId");
                        if (var55 == null) {
                           var55 = "";
                        }

                        String browseId = var55;
                        String var10002 = $this$readDisk_u24lambda_u240.text(entry, "album");
                        String var10003 = $this$readDisk_u24lambda_u240.text(entry, "albumUrl");
                        Object var39 = entry.get((Object)"durationMs");
                        $this$readDisk_u24lambda_u240.rememberDetail(
                           browseId,
                           var10002,
                           var10003,
                           (var39 instanceof JsonPrimitive ? (JsonPrimitive)var39 : null) != null
                              ? JsonElementKt.getLongOrNull(var39 instanceof JsonPrimitive ? (JsonPrimitive)var39 : null)
                              : null
                        );
                        var54 = new ShelfItem;
                        var10002 = $this$readDisk_u24lambda_u240.text(entry, "title");
                        if (var10002 == null) {
                           var10002 = "";
                        }

                        var10003 = $this$readDisk_u24lambda_u240.text(entry, "subtitle");
                        if (var10003 == null) {
                           var10003 = "";
                        }

                        var54./* $VF: Unable to resugar constructor */<init>(
                           var10002,
                           var10003,
                           $this$readDisk_u24lambda_u240.text(entry, "thumbnailUrl"),
                           $this$readDisk_u24lambda_u240.text(entry, "videoId"),
                           browseId
                        );
                     }

                     if (var54 != null) {
                        Object it$iv$iv = var54;
                        int var41/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                        destination$iv$ivx.add(it$iv$iv);
                     }
                  }

                  List items = (List)destination$iv$ivx;
                  if (items.isEmpty()) {
                     var52 = null;
                  } else {
                     var52 = new HomeShelf;
                     String var58 = $this$readDisk_u24lambda_u240.text(shelf, "title");
                     if (var58 == null) {
                        var58 = "";
                     }

                     String var10004 = $this$readDisk_u24lambda_u240.text(shelf, "subtitle");
                     if (var10004 == null) {
                        var10004 = "";
                     }

                     String var10005 = $this$readDisk_u24lambda_u240.text(shelf, "moreBrowseId");
                     String var10007 = $this$readDisk_u24lambda_u240.text(shelf, "layout");
                     if (var10007 == null) {
                        var10007 = "";
                     }

                     int var61;
                     label109: {
                        String var10008 = $this$readDisk_u24lambda_u240.text(shelf, "rows");
                        if (var10008 != null) {
                           Integer var60 = StringsKt.toIntOrNull(var10008);
                           if (var60 != null) {
                              var61 = var60;
                              break label109;
                           }
                        }

                        var61 = 1;
                     }

                     var52./* $VF: Unable to resugar constructor */<init>(var58, items, var10004, var10005, null, var10007, var61, 16, null);
                  }
               }

               if (var52 != null) {
                  Object it$iv$iv = var52;
                  int var44/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            List shelvesx = (List)destination$iv$iv;
            var56 = shelvesx.isEmpty() ? null : TuplesKt.to(stamp, shelvesx);
         }

         $this$readDisk_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(var56);
      } catch (Throwable var45) {
         $this$readDisk_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var45));
      }

      Object var46 = $this$readDisk_u24lambda_u240;
      return (Pair<Long, List<HomeShelf>>)(Result.isFailure_impl/* $VF was: isFailure-impl */(var46) ? null : var46);
   }

   private final void writeDisk(String url, List<HomeShelf> shelves) {
      Path var10000 = this.pageFile(url);
      if (var10000 != null) {
         Path file = var10000;
         DesktopAppleBrowseClient var4 = this;

         try {
            DesktopAppleBrowseClient $this$writeDisk_u24lambda_u240 = var4;
            int var6/* $VF was: $i$a$-runCatching-DesktopAppleBrowseClient$writeDisk$1 */ = 0;
            int $i$f$buildJsonArray = 0;
            JsonArrayBuilder builder$iv = new JsonArrayBuilder();
            JsonArrayBuilder $this$writeDisk_u24lambda_u240_u240 = builder$iv;
            int var10/* $VF was: $i$a$-buildJsonArray-DesktopAppleBrowseClient$writeDisk$1$root$1 */ = 0;
            Iterable $this$forEach$iv = shelves;
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               HomeShelf shelf = (HomeShelf)element$iv;
               int var16/* $VF was: $i$a$-forEach-DesktopAppleBrowseClient$writeDisk$1$root$1$1 */ = 0;
               int $i$f$buildJsonObject = 0;
               JsonObjectBuilder builder$ivx = new JsonObjectBuilder();
               JsonObjectBuilder $this$writeDisk_u24lambda_u240_u240_u240_u240 = builder$ivx;
               JsonArrayBuilder var20 = $this$writeDisk_u24lambda_u240_u240;
               int var21/* $VF was: $i$a$-buildJsonObject-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1 */ = 0;
               JsonElementBuildersKt.put($this$writeDisk_u24lambda_u240_u240_u240_u240, "title", shelf.getTitle());
               JsonElementBuildersKt.put($this$writeDisk_u24lambda_u240_u240_u240_u240, "subtitle", shelf.getSubtitle());
               JsonElementBuildersKt.put($this$writeDisk_u24lambda_u240_u240_u240_u240, "rows", shelf.getRows());
               String var28 = shelf.getMoreBrowseId();
               if (var28 != null) {
                  String it = var28;
                  int var23/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$1 */ = 0;
                  JsonElementBuildersKt.put($this$writeDisk_u24lambda_u240_u240_u240_u240, "moreBrowseId", it);
               }

               if (!StringsKt.isBlank(shelf.getLayout())) {
                  JsonElementBuildersKt.put($this$writeDisk_u24lambda_u240_u240_u240_u240, "layout", shelf.getLayout());
               }

               JsonElementBuildersKt.putJsonArray($this$writeDisk_u24lambda_u240_u240_u240_u240, "items", DesktopAppleBrowseClient::writeDisk$lambda$0$0$0$0$1);
               var20.add(builder$ivx.build());
            }

            JsonArray root = builder$iv.build();
            Object var27 = Result.constructor_impl/* $VF was: constructor-impl */(Files.writeString(file, root.toString(), StandardCharsets.UTF_8));
         } catch (Throwable var25) {
            Object $this$writeDisk_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var25));
         }
      }
   }

   @NotNull
   public final List<MoodGenre> categories(@NotNull List<HomeShelf> shelves) {
      Intrinsics.checkNotNullParameter(shelves, "shelves");
      Iterable $this$filter$iv = shelves;
      int $i$f$filter = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapNotNullTo$iv$iv) {
         HomeShelf it = (HomeShelf)element$iv$iv;
         int var10/* $VF was: $i$a$-filter-DesktopAppleBrowseClient$categories$1 */ = 0;
         if (DesktopAppleBrowseClientKt.isAppleChartShelf(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapNotNullTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList();
      $i$f$filterTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var12/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         HomeShelf shelf = (HomeShelf)element$iv$iv;
         int var14/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$categories$2 */ = 0;
         String var10000 = shelf.getMoreBrowseId();
         MoodGenre var28;
         if (var10000 == null) {
            var28 = null;
         } else {
            String id = var10000;
            String var16 = shelf.getTitle();
            String var10002 = Intrinsics.areEqual(var16, "Daily Top 100")
               ? "Charts"
               : (Intrinsics.areEqual(var16, "Trending Songs") ? "Trending" : shelf.getTitle());
            ShelfItem var10005 = CollectionsKt.firstOrNull(shelf.getItems());
            var28 = new MoodGenre(var10002, id, null, var10005 != null ? var10005.getThumbnailUrl() : null, null, 16, null);
         }

         if (var28 != null) {
            Object it$iv$iv = var28;
            int var18/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<MoodGenre>)destination$iv$iv;
   }

   @Nullable
   public final Object releaseTracks_0E7RQCE/* $VF was: releaseTracks-0E7RQCE */(
      @NotNull String url, @NotNull String title, @NotNull Continuation<? super Result<? extends List<ShelfItem>>> $completion
   ) {
      Continuation $continuation;
      label45: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label45;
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
               Object var10000 = DesktopAppleBrowseClient.this.releaseTracks_0E7RQCE/* $VF was: releaseTracks-0E7RQCE */(null, null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(url);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(title);
            $continuation.label = 1;
            var10000 = this.page_0E7RQCE/* $VF was: page-0E7RQCE */(url, title, $continuation);
            if (var10000 == var18) {
               return var18;
            }
            break;
         case 1:
            title = (String)$continuation.L$1;
            url = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = ((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object var4 = var10000;
      if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var4)) {
         List shelves = (List)var4;
         int var6/* $VF was: $i$a$-map-DesktopAppleBrowseClient$releaseTracks$2 */ = 0;
         Iterable $this$flatMap$iv = shelves;
         int $i$f$flatMap = 0;
         Iterable $this$filterTo$iv$iv = $this$flatMap$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$flatMapTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            HomeShelf it = (HomeShelf)element$iv$iv;
            int var15/* $VF was: $i$a$-flatMap-DesktopAppleBrowseClient$releaseTracks$2$1 */ = 0;
            Iterable list$iv$iv = it.getItems();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
         }

         $this$flatMap$iv = (Iterable & List)destination$iv$iv;
         $i$f$flatMap = 0;
         $this$filterTo$iv$iv = $this$flatMap$iv;
         destination$iv$iv = new ArrayList();
         $i$f$flatMapTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ShelfItem it = (ShelfItem)element$iv$iv;
            int var30/* $VF was: $i$a$-filter-DesktopAppleBrowseClient$releaseTracks$2$2 */ = 0;
            if (DesktopAppleBrowseClientKt.isAppleSong(it)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         var10000 = Result.constructor_impl/* $VF was: constructor-impl */((List)destination$iv$iv);
      } else {
         var10000 = Result.constructor_impl/* $VF was: constructor-impl */(var4);
      }

      return var10000;
   }

   @Nullable
   public final Object resolveSong_gIAlu_s/* $VF was: resolveSong-gIAlu-s */(@NotNull ShelfItem param1, @NotNull Continuation<? super Result<Song>> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
      //   at java.base/java.util.Objects.checkIndex(Unknown Source)
      //   at java.base/java.util.ArrayList.remove(Unknown Source)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1
      // 004: ifeq 027
      // 007: aload 2
      // 008: checkcast com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1
      // 00b: astore 20
      // 00d: aload 20
      // 00f: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 20
      // 01a: dup
      // 01b: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 024: goto 032
      // 027: new com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 2
      // 02d: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.<init> (Lcom/music/bitchord/desktop/DesktopAppleBrowseClient;Lkotlin/coroutines/Continuation;)V
      // 030: astore 20
      // 032: aload 20
      // 034: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.result Ljava/lang/Object;
      // 037: astore 19
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 21
      // 03e: aload 20
      // 040: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 043: tableswitch 802 0 2 25 187 507
      // 05c: aload 19
      // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 061: aload 1
      // 062: invokevirtual com/music/bitchord/data/model/ShelfItem.getBrowseId ()Ljava/lang/String;
      // 065: dup
      // 066: ifnonnull 06c
      // 069: pop
      // 06a: ldc ""
      // 06c: astore 3
      // 06d: getstatic com/music/bitchord/desktop/DesktopAppleBrowseClient.resolved Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1;
      // 070: astore 5
      // 072: aload 5
      // 074: monitorenter
      // 075: nop
      // 076: bipush 0
      // 077: istore 6
      // 079: getstatic com/music/bitchord/desktop/DesktopAppleBrowseClient.resolved Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1;
      // 07c: aload 3
      // 07d: invokevirtual com/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 080: checkcast com/music/bitchord/data/model/Song
      // 083: dup
      // 084: ifnull 09d
      // 087: astore 7
      // 089: bipush 0
      // 08a: istore 8
      // 08c: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 08f: pop
      // 090: aload 7
      // 092: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 095: astore 9
      // 097: aload 5
      // 099: monitorexit
      // 09a: aload 9
      // 09c: areturn
      // 09d: pop
      // 09e: aconst_null
      // 09f: astore 6
      // 0a1: aload 5
      // 0a3: monitorexit
      // 0a4: goto 0af
      // 0a7: astore 7
      // 0a9: aload 5
      // 0ab: monitorexit
      // 0ac: aload 7
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: astore 4
      // 0b2: nop
      // 0b3: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0b6: pop
      // 0b7: aload 4
      // 0b9: checkcast com/music/bitchord/desktop/DesktopAppleBrowseClient
      // 0bc: astore 5
      // 0be: bipush 0
      // 0bf: istore 6
      // 0c1: aload 5
      // 0c3: aload 1
      // 0c4: invokevirtual com/music/bitchord/data/model/ShelfItem.getTitle ()Ljava/lang/String;
      // 0c7: aload 1
      // 0c8: invokevirtual com/music/bitchord/data/model/ShelfItem.getSubtitle ()Ljava/lang/String;
      // 0cb: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 0d0: aload 20
      // 0d2: aload 20
      // 0d4: aload 1
      // 0d5: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$0 Ljava/lang/Object;
      // 0d8: aload 20
      // 0da: aload 3
      // 0db: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$1 Ljava/lang/Object;
      // 0de: aload 20
      // 0e0: aload 5
      // 0e2: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$2 Ljava/lang/Object;
      // 0e5: aload 20
      // 0e7: iload 6
      // 0e9: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.I$0 I
      // 0ec: aload 20
      // 0ee: bipush 1
      // 0ef: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 0f2: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.sourceSongs (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0f5: dup
      // 0f6: aload 21
      // 0f8: if_acmpne 129
      // 0fb: aload 21
      // 0fd: areturn
      // 0fe: aload 20
      // 100: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.I$0 I
      // 103: istore 6
      // 105: aload 20
      // 107: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$2 Ljava/lang/Object;
      // 10a: checkcast com/music/bitchord/desktop/DesktopAppleBrowseClient
      // 10d: astore 5
      // 10f: aload 20
      // 111: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$1 Ljava/lang/Object;
      // 114: checkcast java/lang/String
      // 117: astore 3
      // 118: aload 20
      // 11a: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$0 Ljava/lang/Object;
      // 11d: checkcast com/music/bitchord/data/model/ShelfItem
      // 120: astore 1
      // 121: nop
      // 122: aload 19
      // 124: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 127: aload 19
      // 129: checkcast java/util/List
      // 12c: astore 7
      // 12e: aload 7
      // 130: checkcast java/lang/Iterable
      // 133: astore 8
      // 135: bipush 0
      // 136: istore 9
      // 138: aload 8
      // 13a: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 13f: astore 10
      // 141: aload 10
      // 143: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 148: ifeq 16e
      // 14b: aload 10
      // 14d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 152: astore 11
      // 154: aload 11
      // 156: checkcast com/music/bitchord/data/model/Song
      // 159: astore 12
      // 15b: bipush 0
      // 15c: istore 13
      // 15e: aload 5
      // 160: aload 12
      // 162: aload 1
      // 163: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.isExactMatchFor (Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/data/model/ShelfItem;)Z
      // 166: ifeq 141
      // 169: aload 11
      // 16b: goto 16f
      // 16e: aconst_null
      // 16f: checkcast com/music/bitchord/data/model/Song
      // 172: dup
      // 173: ifnonnull 2e6
      // 176: pop
      // 177: aload 7
      // 179: checkcast java/lang/Iterable
      // 17c: astore 9
      // 17e: bipush 0
      // 17f: istore 10
      // 181: aload 9
      // 183: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 188: astore 11
      // 18a: aload 11
      // 18c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 191: ifeq 1b7
      // 194: aload 11
      // 196: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 19b: astore 12
      // 19d: aload 12
      // 19f: checkcast com/music/bitchord/data/model/Song
      // 1a2: astore 13
      // 1a4: bipush 0
      // 1a5: istore 15
      // 1a7: aload 5
      // 1a9: aload 13
      // 1ab: aload 1
      // 1ac: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.isNearMatchFor (Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/data/model/ShelfItem;)Z
      // 1af: ifeq 18a
      // 1b2: aload 12
      // 1b4: goto 1b8
      // 1b7: aconst_null
      // 1b8: checkcast com/music/bitchord/data/model/Song
      // 1bb: dup
      // 1bc: ifnonnull 2e6
      // 1bf: pop
      // 1c0: aload 5
      // 1c2: aload 1
      // 1c3: invokevirtual com/music/bitchord/data/model/ShelfItem.getTitle ()Ljava/lang/String;
      // 1c6: bipush 40
      // 1c8: aconst_null
      // 1c9: bipush 2
      // 1ca: aconst_null
      // 1cb: invokestatic kotlin/text/StringsKt.substringBefore$default (Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
      // 1ce: bipush 91
      // 1d0: aconst_null
      // 1d1: bipush 2
      // 1d2: aconst_null
      // 1d3: invokestatic kotlin/text/StringsKt.substringBefore$default (Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
      // 1d6: checkcast java/lang/CharSequence
      // 1d9: invokestatic kotlin/text/StringsKt.trim (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
      // 1dc: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 1df: checkcast java/lang/CharSequence
      // 1e2: astore 10
      // 1e4: aload 10
      // 1e6: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 1e9: ifeq 1fb
      // 1ec: astore 16
      // 1ee: bipush 0
      // 1ef: istore 11
      // 1f1: aload 1
      // 1f2: invokevirtual com/music/bitchord/data/model/ShelfItem.getTitle ()Ljava/lang/String;
      // 1f5: aload 16
      // 1f7: swap
      // 1f8: goto 1fd
      // 1fb: aload 10
      // 1fd: aload 1
      // 1fe: invokevirtual com/music/bitchord/data/model/ShelfItem.getSubtitle ()Ljava/lang/String;
      // 201: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 206: aload 20
      // 208: aload 20
      // 20a: aload 1
      // 20b: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$0 Ljava/lang/Object;
      // 20e: aload 20
      // 210: aload 3
      // 211: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$1 Ljava/lang/Object;
      // 214: aload 20
      // 216: aload 5
      // 218: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$2 Ljava/lang/Object;
      // 21b: aload 20
      // 21d: aload 7
      // 21f: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 222: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$3 Ljava/lang/Object;
      // 225: aload 20
      // 227: iload 6
      // 229: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.I$0 I
      // 22c: aload 20
      // 22e: bipush 2
      // 22f: putfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.label I
      // 232: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.sourceSongs (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 235: dup
      // 236: aload 21
      // 238: if_acmpne 273
      // 23b: aload 21
      // 23d: areturn
      // 23e: aload 20
      // 240: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.I$0 I
      // 243: istore 6
      // 245: aload 20
      // 247: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$3 Ljava/lang/Object;
      // 24a: checkcast java/util/List
      // 24d: astore 7
      // 24f: aload 20
      // 251: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$2 Ljava/lang/Object;
      // 254: checkcast com/music/bitchord/desktop/DesktopAppleBrowseClient
      // 257: astore 5
      // 259: aload 20
      // 25b: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$1 Ljava/lang/Object;
      // 25e: checkcast java/lang/String
      // 261: astore 3
      // 262: aload 20
      // 264: getfield com/music/bitchord/desktop/DesktopAppleBrowseClient$resolveSong$1.L$0 Ljava/lang/Object;
      // 267: checkcast com/music/bitchord/data/model/ShelfItem
      // 26a: astore 1
      // 26b: nop
      // 26c: aload 19
      // 26e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 271: aload 19
      // 273: checkcast java/lang/Iterable
      // 276: astore 10
      // 278: nop
      // 279: bipush 0
      // 27a: istore 11
      // 27c: aload 10
      // 27e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 283: astore 12
      // 285: aload 12
      // 287: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 28c: ifeq 2c5
      // 28f: aload 12
      // 291: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 296: astore 13
      // 298: aload 13
      // 29a: checkcast com/music/bitchord/data/model/Song
      // 29d: astore 15
      // 29f: bipush 0
      // 2a0: istore 17
      // 2a2: aload 5
      // 2a4: aload 15
      // 2a6: aload 1
      // 2a7: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.isExactMatchFor (Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/data/model/ShelfItem;)Z
      // 2aa: ifne 2b8
      // 2ad: aload 5
      // 2af: aload 15
      // 2b1: aload 1
      // 2b2: invokespecial com/music/bitchord/desktop/DesktopAppleBrowseClient.isNearMatchFor (Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/data/model/ShelfItem;)Z
      // 2b5: ifeq 2bc
      // 2b8: bipush 1
      // 2b9: goto 2bd
      // 2bc: bipush 0
      // 2bd: ifeq 285
      // 2c0: aload 13
      // 2c2: goto 2c6
      // 2c5: aconst_null
      // 2c6: checkcast com/music/bitchord/data/model/Song
      // 2c9: dup
      // 2ca: ifnonnull 2e6
      // 2cd: pop
      // 2ce: new java/lang/IllegalStateException
      // 2d1: dup
      // 2d2: aload 1
      // 2d3: invokevirtual com/music/bitchord/data/model/ShelfItem.getTitle ()Ljava/lang/String;
      // 2d6: aload 1
      // 2d7: invokevirtual com/music/bitchord/data/model/ShelfItem.getSubtitle ()Ljava/lang/String;
      // 2da: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 by \u0001 is not available from the current music source" ]
      // 2df: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 2e2: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2e5: athrow
      // 2e6: astore 18
      // 2e8: aload 18
      // 2ea: aconst_null
      // 2eb: aconst_null
      // 2ec: aconst_null
      // 2ed: aload 1
      // 2ee: invokevirtual com/music/bitchord/data/model/ShelfItem.getThumbnailUrl ()Ljava/lang/String;
      // 2f1: dup
      // 2f2: ifnonnull 2fb
      // 2f5: pop
      // 2f6: aload 18
      // 2f8: invokevirtual com/music/bitchord/data/model/Song.getThumbnailUrl ()Ljava/lang/String;
      // 2fb: aconst_null
      // 2fc: aconst_null
      // 2fd: aconst_null
      // 2fe: aconst_null
      // 2ff: aconst_null
      // 300: bipush 0
      // 301: bipush 0
      // 302: aconst_null
      // 303: aconst_null
      // 304: aconst_null
      // 305: aconst_null
      // 306: aconst_null
      // 307: aconst_null
      // 308: aconst_null
      // 309: aconst_null
      // 30a: aconst_null
      // 30b: aconst_null
      // 30c: aconst_null
      // 30d: aconst_null
      // 30e: aconst_null
      // 30f: aconst_null
      // 310: ldc_w 33554423
      // 313: aconst_null
      // 314: invokestatic com/music/bitchord/data/model/Song.copy$default (Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/music/bitchord/data/model/QueueTier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/music/bitchord/data/model/PlaybackSourceType;Ljava/lang/String;ILjava/lang/Object;)Lcom/music/bitchord/data/model/Song;
      // 317: astore 14
      // 319: getstatic com/music/bitchord/desktop/DesktopAppleBrowseClient.resolved Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1;
      // 31c: astore 9
      // 31e: aload 9
      // 320: monitorenter
      // 321: nop
      // 322: bipush 0
      // 323: istore 10
      // 325: getstatic com/music/bitchord/desktop/DesktopAppleBrowseClient.resolved Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$resolved$1;
      // 328: checkcast java/util/Map
      // 32b: aload 3
      // 32c: aload 14
      // 32e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 333: pop
      // 334: nop
      // 335: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 338: astore 10
      // 33a: aload 9
      // 33c: monitorexit
      // 33d: goto 348
      // 340: astore 11
      // 342: aload 9
      // 344: monitorexit
      // 345: aload 11
      // 347: athrow
      // 348: aload 14
      // 34a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 34d: astore 5
      // 34f: goto 362
      // 352: astore 6
      // 354: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 357: pop
      // 358: aload 6
      // 35a: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 35d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 360: astore 5
      // 362: aload 5
      // 364: areturn
      // 365: new java/lang/IllegalStateException
      // 368: dup
      // 369: ldc "call to 'resume' before 'invoke' with coroutine"
      // 36b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 36e: athrow
      // try (45 -> 62): 72 null
      // try (66 -> 69): 72 null
      // try (72 -> 73): 72 null
      // try (371 -> 383): 386 null
      // try (386 -> 387): 386 null
      // try (79 -> 110): 395 java/lang/Throwable
      // try (130 -> 252): 395 java/lang/Throwable
      // try (276 -> 394): 395 java/lang/Throwable
   }

   private final Object sourceSongs(String term, Continuation<? super List<Song>> $completion) {
      Continuation $continuation;
      label45: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label45;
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
               return DesktopAppleBrowseClient.this.sourceSongs(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var21 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = DesktopSearchClient.INSTANCE;
            String var10001 = StringsKt.trim(term).toString();
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(term);
            $continuation.label = 1;
            var10000 = (DesktopSearchClient)DesktopSearchClient.search_0E7RQCE$default/* $VF was: search-0E7RQCE$default */(
               var10000, var10001, null, $continuation, 2, null
            );
            if (var10000 == var21) {
               return var21;
            }
            break;
         case 1:
            term = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopSearchClient)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Iterable $this$mapNotNull$iv = var10000;
      List $i$f$mapNotNull = CollectionsKt.emptyList();
      $this$mapNotNull$iv = Result.isFailure_impl/* $VF was: isFailure-impl */($this$mapNotNull$iv) ? $i$f$mapNotNull : $this$mapNotNull$iv;
      int $i$f$mapNotNullx = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var13/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         SearchResult row = (SearchResult)element$iv$iv;
         int var15/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$sourceSongs$2 */ = 0;
         SearchResult var16 = row;
         Song var26 = var16 instanceof Track ? ((Track)row).getSong() : (var16 instanceof TopTrack ? ((TopTrack)row).getSong() : null);
         if (var26 != null) {
            Object it$iv$iv = var26;
            int var18/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List)destination$iv$iv;
   }

   private final boolean isExactMatchFor(Song $this$isExactMatchFor, ShelfItem item) {
      return new DesktopCanvasArtwork(
            "",
            null,
            DesktopCanvasKt.cleanedForCanvas($this$isExactMatchFor.getTitle()),
            DesktopCanvasKt.cleanedForCanvas($this$isExactMatchFor.getArtist()),
            null,
            null,
            50,
            null
         )
         .matches(DesktopCanvasKt.cleanedForCanvas(item.getTitle()), DesktopCanvasKt.cleanedForCanvas(item.getSubtitle()), null);
   }

   private final boolean isNearMatchFor(Song $this$isNearMatchFor, ShelfItem item) {
      List wanted = DesktopCanvasSourcesKt.splitCanvasArtists(DesktopCanvasKt.cleanedForCanvas(item.getSubtitle()));
      List ours = DesktopCanvasSourcesKt.splitCanvasArtists(DesktopCanvasKt.cleanedForCanvas($this$isNearMatchFor.getArtist()));
      if (!wanted.isEmpty() && !ours.isEmpty()) {
         var $this$all$iv = wanted;
         int $i$f$all = 0;
         boolean var21;
         if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            var21 = true;
         } else {
            Iterator var7 = $this$all$iv.iterator();

            while (true) {
               if (!var7.hasNext()) {
                  var21 = true;
                  break;
               }

               Object element$iv = var7.next();
               String want = (String)element$iv;
               int var10/* $VF was: $i$a$-all-DesktopAppleBrowseClient$isNearMatchFor$1 */ = 0;
               var $this$any$iv = ours;
               int $i$f$any = 0;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var21 = false;
               } else {
                  Iterator var13 = $this$any$iv.iterator();

                  while (true) {
                     if (!var13.hasNext()) {
                        var21 = false;
                        break;
                     }

                     Object element$ivx = var13.next();
                     String it = (String)element$ivx;
                     int var16/* $VF was: $i$a$-any-DesktopAppleBrowseClient$isNearMatchFor$1$1 */ = 0;
                     if (Intrinsics.areEqual(it, want)) {
                        var21 = true;
                        break;
                     }
                  }
               }

               if (!var21) {
                  var21 = false;
                  break;
               }
            }
         }

         if (var21) {
            String wantTitle = DesktopCanvasSourcesKt.normalizeForCanvasMatch(DesktopCanvasKt.cleanedForCanvas(item.getTitle()));
            String ourTitle = DesktopCanvasSourcesKt.normalizeForCanvasMatch(DesktopCanvasKt.cleanedForCanvas($this$isNearMatchFor.getTitle()));
            if (!StringsKt.isBlank(wantTitle) && !StringsKt.isBlank(ourTitle)) {
               String short = wantTitle.length() <= ourTitle.length() ? wantTitle : ourTitle;
               String long = wantTitle.length() <= ourTitle.length() ? ourTitle : wantTitle;
               return StringsKt.startsWith$default(long, short + " ", false, 2, null);
            }

            return false;
         }
      }

      return false;
   }

   @NotNull
   public final List<HomeShelf> parse$desktopApp(@NotNull String html, @NotNull String pageTitle) {
      Intrinsics.checkNotNullParameter(html, "html");
      Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
      MatchResult root = Regex.find$default(new Regex("<script\\b[^>]*id=[\"']serialized-server-data[\"'][^>]*>([\\s\\S]*?)</script>"), html, 0, 2, null);
      if (root != null) {
         List page = root.getGroupValues();
         if (page != null) {
            String $this$mapNotNull$iv = (String)page.get(1);
            if ($this$mapNotNull$iv != null) {
               String body = $this$mapNotNull$iv;
               JsonElement var56 = json.parseToJsonElement(body);
               JsonObject var10000 = var56 instanceof JsonObject ? (JsonObject)var56 : null;
               if ((var56 instanceof JsonObject ? (JsonObject)var56 : null) == null) {
                  return CollectionsKt.emptyList();
               }

               JsonObject rootx = var10000;
               Iterable $this$mapNotNull$ivx = this.array(rootx, "data");
               int $i$f$mapNotNull = 0;
               Collection destination$iv$iv = $this$mapNotNull$ivx;
               var destination$iv$ivx = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = destination$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var17/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  JsonElement it = (JsonElement)element$iv$iv;
                  int var19/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$parse$page$1 */ = 0;
                  var10000 = (it instanceof JsonObject ? (JsonObject)it : null) != null
                     ? INSTANCE.obj(it instanceof JsonObject ? (JsonObject)it : null, "data")
                     : null;
                  if (var10000 != null) {
                     Object it$iv$iv = var10000;
                     int var21/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                     destination$iv$ivx.add(it$iv$iv);
                  }
               }

               $this$mapNotNull$ivx = (Iterable & List)destination$iv$ivx;
               $i$f$mapNotNull = 0;
               Iterator var62 = $this$mapNotNull$ivx.iterator();

               while (true) {
                  if (var62.hasNext()) {
                     Object element$iv = var62.next();
                     JsonObject it = (JsonObject)element$iv;
                     int var68/* $VF was: $i$a$-firstOrNull-DesktopAppleBrowseClient$parse$page$2 */ = 0;
                     if (!(it.get((Object)"sections") instanceof JsonArray)) {
                        continue;
                     }

                     var10000 = (JsonObject)element$iv;
                     break;
                  }

                  var10000 = null;
                  break;
               }

               var10000 = var10000;
               if (var10000 == null) {
                  return CollectionsKt.emptyList();
               }

               JsonObject pagex = var10000;
               Iterable $this$mapNotNull$ivxx = this.array(pagex, "sections");
               int $i$f$mapNotNullx = 0;
               Iterable var61 = $this$mapNotNull$ivxx;
               destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTox = 0;
               Iterable $this$forEach$iv$iv$ivx = var61;
               int $i$f$forEachx = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$ivx) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var73/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  JsonElement element = (JsonElement)element$iv$iv;
                  int var75/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$parse$1 */ = 0;
                  var10000 = element instanceof JsonObject ? (JsonObject)element : null;
                  HomeShelf var109;
                  if ((element instanceof JsonObject ? (JsonObject)element : null) == null) {
                     var109 = null;
                  } else {
                     JsonObject section = var10000;
                     String layout = INSTANCE.text(section, "itemKind");
                     JsonObject heading = new String[]{
                        "flowcaseLockup", "squareLockup", "trackLockup", "liveRadioGridLockup", "horizontalLockup", "verticalVideoLockup"
                     };
                     if (!CollectionsKt.contains(SetsKt.setOf(heading), layout)) {
                        var109 = null;
                     } else {
                        label149: {
                           var10000 = INSTANCE.obj(section, "header");
                           if (var10000 != null) {
                              var10000 = INSTANCE.obj(var10000, "item");
                              if (var10000 != null) {
                                 var10000 = INSTANCE.obj(var10000, "titleLink");
                                 break label149;
                              }
                           }

                           var10000 = null;
                        }

                        label144: {
                           heading = var10000;
                           if (heading != null) {
                              var106 = INSTANCE.text(heading, "title");
                              if (var106 != null) {
                                 break label144;
                              }
                           }

                           var106 = pageTitle;
                        }

                        String title = var106;
                        Iterable $this$mapNotNull$ivxxx = INSTANCE.array(section, "items");
                        int $i$f$mapNotNullxx = 0;
                        HashSet set$iv = $this$mapNotNull$ivxxx;
                        var destination$iv$ivxx = new ArrayList();
                        int $i$f$mapNotNullToxx = 0;
                        Iterable $this$forEach$iv$iv$ivxx = set$iv;
                        int $i$f$forEachxx = 0;

                        for (Object element$iv$iv$ivx : $this$forEach$iv$iv$ivxx) {
                           Object element$iv$ivx = element$iv$iv$ivx;
                           int var33/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$ivx */ = 0;
                           JsonElement it = (JsonElement)element$iv$ivx;
                           int var35/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$parse$1$items$1 */ = 0;
                           ShelfItem var107 = INSTANCE.parseItem(
                              it instanceof JsonObject ? (JsonObject)it : null, Intrinsics.areEqual(layout, "liveRadioGridLockup")
                           );
                           if (var107 != null) {
                              Object it$iv$iv = var107;
                              int var37/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                              destination$iv$ivxx.add(it$iv$iv);
                           }
                        }

                        $this$mapNotNull$ivxxx = (Iterable & List)destination$iv$ivxx;
                        $i$f$mapNotNullxx = 0;
                        set$iv = new HashSet();
                        destination$iv$ivxx = new ArrayList();

                        for (Object e$iv : $this$mapNotNull$ivxxx) {
                           ShelfItem it = (ShelfItem)e$iv;
                           int var94/* $VF was: $i$a$-distinctBy-DesktopAppleBrowseClient$parse$1$items$2 */ = 0;
                           Object key$iv = it.getBrowseId();
                           if (set$iv.add(key$iv)) {
                              destination$iv$ivxx.add(e$iv);
                           }
                        }

                        List items = (List)destination$iv$ivxx;
                        if (items.isEmpty()) {
                           var109 = null;
                        } else {
                           String var111;
                           List var10001;
                           Object var10002;
                           label126: {
                              var108 = title;
                              var10001 = items;
                              var10002 = null;
                              if (heading != null) {
                                 var111 = INSTANCE.text(heading, "url");
                                 if (var111 != null) {
                                    String var83 = var111;
                                    DesktopAppleBrowseClient var85 = INSTANCE;
                                    String var88 = var83;
                                    Object var39 = null;
                                    List var40 = items;
                                    String var41 = title;
                                    int var91/* $VF was: $i$a$-takeIf-DesktopAppleBrowseClient$parse$1$1 */ = 0;
                                    boolean var42 = var85.validPageUrl(var88);
                                    var108 = var41;
                                    var10001 = var40;
                                    var10002 = var39;
                                    var111 = var42 ? var83 : null;
                                    if ((var42 ? var83 : null) != null) {
                                       String var86 = var111;
                                       var39 = var39;
                                       var40 = var40;
                                       var41 = var41;
                                       $i$f$mapNotNullToxx = 0;
                                       String var98 = "apple-page:" + var86;
                                       var108 = var41;
                                       var10001 = var40;
                                       var10002 = var39;
                                       var111 = var98;
                                       break label126;
                                    }
                                 }
                              }

                              var111 = null;
                           }

                           String var10005 = layout;
                           if (layout == null) {
                              var10005 = "";
                           }

                           int var115;
                           label118: {
                              JsonObject var10006 = INSTANCE.obj(section, "presentation");
                              if (var10006 != null) {
                                 JsonObject var112 = INSTANCE.obj(var10006, "layout");
                                 if (var112 != null) {
                                    String var113 = INSTANCE.text(var112, "numberOfRows");
                                    if (var113 != null) {
                                       Integer var114 = StringsKt.toIntOrNull(var113);
                                       if (var114 != null) {
                                          var115 = var114;
                                          break label118;
                                       }
                                    }
                                 }
                              }

                              var115 = 1;
                           }

                           Object var45 = null;
                           byte var46 = 20;
                           int var47 = var115;
                           String var48 = var10005;
                           Object var49 = null;
                           String var50 = var111;
                           Object var51 = var10002;
                           List var52 = var10001;
                           String var53 = var108;
                           var109 = new HomeShelf(var53, var52, (String)var51, var50, (String)var49, var48, var47, var46, (DefaultConstructorMarker)var45);
                        }
                     }
                  }

                  if (var109 != null) {
                     Object it$iv$iv = var109;
                     int var44/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               return (List<HomeShelf>)destination$iv$iv;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private final ShelfItem parseItem(JsonObject item, boolean liveGrid) {
      if (item == null) {
         return null;
      }

      JsonObject var10000 = this.obj(item, "contentDescriptor");
      if (var10000 == null) {
         return null;
      }

      JsonObject descriptor = var10000;
      String kind = this.text(descriptor, "kind");
      String[] url = new String[]{"song", "album", "playlist", "radioStation", "curator"};
      if (!CollectionsKt.contains(SetsKt.setOf(url), kind)) {
         return null;
      }

      if (Intrinsics.areEqual(kind, "radioStation") && !liveGrid) {
         var10000 = this.obj(item, "radioStation");
         if (!Intrinsics.areEqual(var10000 != null ? this.text(var10000, "isLiveRadio") : null, "true")) {
            return null;
         }
      }

      String var65 = this.text(descriptor, "url");
      if (var65 != null) {
         String prefix = var65;
         String p0 = prefix;
         int var10/* $VF was: $i$a$-takeIf-DesktopAppleBrowseClient$parseItem$url$1 */ = 0;
         String var66 = this.validPageUrl(p0) ? prefix : null;
         if (var66 != null) {
            String urlx = var66;
            String var67 = this.text(item, "title");
            if (var67 == null) {
               var67 = CollectionsKt.firstOrNull(this.links(item, "titleLinks"));
               if (var67 == null) {
                  var67 = this.text(item, "accessibilityLabel");
                  if (var67 == null) {
                     return null;
                  }
               }
            }

            String title = var67;
            if (!Intrinsics.areEqual(kind, "radioStation") && this.isAppleExclusive(title)) {
               return null;
            }

            CharSequence var32 = CollectionsKt.joinToString$default(this.links(item, "subtitleLinks"), ", ", null, null, 0, null, null, 62, null);
            CharSequence var70;
            if (StringsKt.isBlank(var32)) {
               int var34/* $VF was: $i$a$-ifBlank-DesktopAppleBrowseClient$parseItem$artist$1 */ = 0;
               String var68 = INSTANCE.text(item, "subtitle");
               if (var68 == null) {
                  var68 = "";
               }

               CharSequence var37 = var68;
               CharSequence var69;
               if (StringsKt.isBlank(var37)) {
                  int var11/* $VF was: $i$a$-ifBlank-DesktopAppleBrowseClient$parseItem$artist$1$1 */ = 0;
                  var69 = INSTANCE.text(item, "artistName");
                  if (var69 == null) {
                     var69 = "";
                  }
               } else {
                  var69 = var37;
               }

               var70 = (String)var69;
            } else {
               var70 = var32;
            }

            label136: {
               String artist = (String)var70;
               p0 = kind;
               String prefixx = Intrinsics.areEqual(p0, "song") ? "apple-song:" : (Intrinsics.areEqual(p0, "radioStation") ? "apple-radio:" : "apple-page:");
               p0 = prefixx + urlx;
               caption = Intrinsics.areEqual(prefixx, "apple-radio:") ? "Live Radio · Free" : artist;
               JsonObject albumUrl = this.obj(item, "artwork");
               if (albumUrl != null) {
                  JsonObject $this$mapNotNull$iv = this.obj(albumUrl, "dictionary");
                  if ($this$mapNotNull$iv != null) {
                     String var14 = this.text($this$mapNotNull$iv, "url");
                     if (var14 != null) {
                        String $this$mapNotNullTo$iv$iv = StringsKt.replace$default(var14, "{w}", "400", false, 4, null);
                        if ($this$mapNotNullTo$iv$iv != null) {
                           String destination$iv$iv = StringsKt.replace$default($this$mapNotNullTo$iv$iv, "{h}", "400", false, 4, null);
                           if (destination$iv$iv != null) {
                              String $i$f$mapNotNullTo = StringsKt.replace$default(destination$iv$iv, "{c}", "bb", false, 4, null);
                              if ($i$f$mapNotNullTo != null) {
                                 var71 = StringsKt.replace$default($i$f$mapNotNullTo, "{f}", "jpg", false, 4, null);
                                 break label136;
                              }
                           }
                        }
                     }
                  }
               }

               var71 = null;
            }

            String artwork = var71;
            Iterable var41 = this.array(item, "tertiaryLinks");
            int $i$f$mapNotNull = 0;
            Iterable var48 = var41;
            var destination$iv$iv = new ArrayList();
            int $i$f$mapNotNullTo = 0;
            Iterable $this$forEach$iv$iv$iv = var48;
            int $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               Object element$iv$iv = element$iv$iv$iv;
               int var23/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
               JsonElement it = (JsonElement)element$iv$iv;
               int var25/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$parseItem$albumUrl$1 */ = 0;
               String var72 = (it instanceof JsonObject ? (JsonObject)it : null) != null
                  ? INSTANCE.text(it instanceof JsonObject ? (JsonObject)it : null, "url")
                  : null;
               if (var72 != null) {
                  Object it$iv$iv = var72;
                  int var27/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            var41 = (Iterable & List)destination$iv$iv;
            $i$f$mapNotNull = 0;
            var48 = var41;
            destination$iv$iv = new ArrayList();
            $i$f$mapNotNullTo = 0;
            $this$forEach$iv$iv$iv = var48;
            $i$f$forEach = 0;

            for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
               Object element$iv$iv = element$iv$iv$iv;
               int var59/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
               String p0x = (String)element$iv$iv;
               int var61/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$parseItem$albumUrl$2 */ = 0;
               String var73 = this.absolutePageUrl(p0x);
               if (var73 != null) {
                  Object it$iv$iv = var73;
                  int var63/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                  destination$iv$iv.add(it$iv$iv);
               }
            }

            String albumUrl = CollectionsKt.firstOrNull((List<? extends String>)destination$iv$iv);
            DesktopAppleBrowseClient var74 = this;
            String var10001 = p0;
            CharSequence var43 = CollectionsKt.joinToString$default(this.names(item, "tertiaryLinks"), ", ", null, null, 0, null, null, 62, null);
            CharSequence var10002;
            if (StringsKt.isBlank(var43)) {
               String var29 = p0;
               DesktopAppleBrowseClient var28 = this;
               $i$f$mapNotNull = 0;
               Object var30 = null;
               var74 = var28;
               var10001 = var29;
               var10002 = (String)var30;
            } else {
               var10002 = var43;
            }

            var10002 = var10002;
            Object var47 = item.get((Object)"duration");
            var74.rememberDetail(
               var10001,
               var10002,
               albumUrl,
               (var47 instanceof JsonPrimitive ? (JsonPrimitive)var47 : null) != null
                  ? JsonElementKt.getLongOrNull(var47 instanceof JsonPrimitive ? (JsonPrimitive)var47 : null)
                  : null
            );
            return new ShelfItem(title, caption, artwork, null, p0);
         }
      }

      return null;
   }

   private final boolean isAppleExclusive(String title) {
      String name = StringsKt.trim(title).toString();
      if (StringsKt.equals(name, "Sessions", true)) {
         return true;
      }

      var $this$any$iv = APPLE_EXCLUSIVE_MARKERS;
      int $i$f$any = 0;
      boolean var10000;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var10000 = false;
      } else {
         Iterator var5 = $this$any$iv.iterator();

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false;
               break;
            }

            Object element$iv = var5.next();
            String it = (String)element$iv;
            int var8/* $VF was: $i$a$-any-DesktopAppleBrowseClient$isAppleExclusive$1 */ = 0;
            if (StringsKt.contains(name, it, true)) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000;
   }

   private final boolean validPageUrl(String url) {
      DesktopAppleBrowseClient var2 = this;

      DesktopAppleBrowseClient $this$validPageUrl_u24lambda_u240;
      try {
         $this$validPageUrl_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopAppleBrowseClient$validPageUrl$1 */ = 0;
         URI uri = new URI(url);
         $this$validPageUrl_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(
            Intrinsics.areEqual(uri.getScheme(), "https")
               && Intrinsics.areEqual(uri.getHost(), "music.apple.com")
               && uri.getUserInfo() == null
               && uri.getPort() == -1
         );
      } catch (Throwable var6) {
         $this$validPageUrl_u24lambda_u240 = (DesktopAppleBrowseClient)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var6));
      }

      Object var7 = $this$validPageUrl_u24lambda_u240;
      $this$validPageUrl_u24lambda_u240 = false;
      return (Boolean)(Result.isFailure_impl/* $VF was: isFailure-impl */(var7) ? $this$validPageUrl_u24lambda_u240 : var7);
   }

   private final String text(JsonObject $this$text, String key) {
      Object var3 = $this$text.get((Object)key);
      return (var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null
         ? JsonElementKt.getContentOrNull(var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null)
         : null;
   }

   private final JsonObject obj(JsonObject $this$obj, String key) {
      Object var3 = $this$obj.get((Object)key);
      return var3 instanceof JsonObject ? (JsonObject)var3 : null;
   }

   private final List<JsonElement> array(JsonObject $this$array, String key) {
      Object var3 = $this$array.get((Object)key);
      List var10000 = var3 instanceof JsonArray ? (JsonArray)var3 : null;
      if ((var3 instanceof JsonArray ? (JsonArray)var3 : null) == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   private final List<String> links(JsonObject $this$links, String key) {
      Iterable $this$mapNotNull$iv = this.array($this$links, key);
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var13/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         JsonElement it = (JsonElement)element$iv$iv;
         int var15/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$links$1 */ = 0;
         String var10000 = (it instanceof JsonObject ? (JsonObject)it : null) != null
            ? INSTANCE.text(it instanceof JsonObject ? (JsonObject)it : null, "title")
            : null;
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var17/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   private final List<String> names(JsonObject $this$names, String key) {
      Iterable $this$mapNotNull$iv = this.array($this$names, key);
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var13/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         JsonElement row = (JsonElement)element$iv$iv;
         int var15/* $VF was: $i$a$-mapNotNull-DesktopAppleBrowseClient$names$1 */ = 0;
         JsonElement var16 = row;
         String var10000 = var16 instanceof JsonPrimitive
            ? JsonElementKt.getContentOrNull((JsonPrimitive)row)
            : (var16 instanceof JsonObject ? INSTANCE.text((JsonObject)row, "title") : null);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var18/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }

   private static final Path pagesDirectory_delegate$lambda$0() {
      String var13;
      label30: {
         var13 = System.getenv("XDG_CACHE_HOME");
         if (var13 != null) {
            String var3 = var13;
            String p0 = var3;
            int var5/* $VF was: $i$a$-takeIf-DesktopAppleBrowseClient$pagesDirectory$2$state$1 */ = 0;
            var13 = !StringsKt.isBlank(p0) ? var3 : null;
            if (var13 != null) {
               break label30;
            }
         }

         var13 = System.getProperty("user.home") + "/.cache";
      }

      String state = var13;
      String[] var1 = new String[]{"bitchord", "apple-pages"};
      Path var8 = Path.of(state, var1);
      Path it = var8;
      int var9/* $VF was: $i$a$-also-DesktopAppleBrowseClient$pagesDirectory$2$1 */ = 0;
      DesktopAppleBrowseClient $this$pagesDirectory_delegate_u24lambda_u240_u240_u240 = INSTANCE;

      try {
         int var6/* $VF was: $i$a$-runCatching-DesktopAppleBrowseClient$pagesDirectory$2$1$1 */ = 0;
         Object var12 = Result.constructor_impl/* $VF was: constructor-impl */(Files.createDirectories(it));
      } catch (Throwable var7) {
         Object var11 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      return var8;
   }

   private static final CharSequence pageFile$lambda$0$0(byte var0) {
      String var1 = "%02x";
      Object[] var2 = new Object[]{byte};
      var2 = var2;
      String var10000 = String.format(var1, Arrays.copyOf(var2, var2.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   private static final Unit writeDisk$lambda$0$0$0$0$1$0$0(ShelfItem $item, DesktopAppleBrowseClient $this_runCatching, JsonObjectBuilder $this$addJsonObject) {
      Intrinsics.checkNotNullParameter($this$addJsonObject, "$this$addJsonObject");
      JsonElementBuildersKt.put($this$addJsonObject, "title", $item.getTitle());
      JsonElementBuildersKt.put($this$addJsonObject, "subtitle", $item.getSubtitle());
      String var10000 = $item.getThumbnailUrl();
      if (var10000 != null) {
         String it = var10000;
         int var5/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$1 */ = 0;
         JsonElementBuildersKt.put($this$addJsonObject, "thumbnailUrl", it);
      }

      var10000 = $item.getVideoId();
      if (var10000 != null) {
         String it = var10000;
         int var10/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$2 */ = 0;
         JsonElementBuildersKt.put($this$addJsonObject, "videoId", it);
      }

      var10000 = $item.getBrowseId();
      if (var10000 != null) {
         String it = var10000;
         int var11/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$3 */ = 0;
         JsonElementBuildersKt.put($this$addJsonObject, "browseId", it);
      }

      DesktopAppleBrowseClient.TrackDetail detail = $this_runCatching.trackDetail($item);
      if (detail != null) {
         var10000 = detail.getAlbum();
         if (var10000 != null) {
            String it = var10000;
            int var6/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$4 */ = 0;
            JsonElementBuildersKt.put($this$addJsonObject, "album", it);
         }
      }

      if (detail != null) {
         var10000 = detail.getAlbumUrl();
         if (var10000 != null) {
            String it = var10000;
            int var15/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$5 */ = 0;
            JsonElementBuildersKt.put($this$addJsonObject, "albumUrl", it);
         }
      }

      if (detail != null) {
         Long var20 = detail.getDurationMs();
         if (var20 != null) {
            long it = var20.longValue();
            int var7/* $VF was: $i$a$-let-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1$1$6 */ = 0;
            JsonElementBuildersKt.put($this$addJsonObject, "durationMs", it);
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit writeDisk$lambda$0$0$0$0$1(HomeShelf $shelf, DesktopAppleBrowseClient $this_runCatching, JsonArrayBuilder $this$putJsonArray) {
      Intrinsics.checkNotNullParameter($this$putJsonArray, "$this$putJsonArray");
      Iterable $this$forEach$iv = $shelf.getItems();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         ShelfItem item = (ShelfItem)element$iv;
         int var8/* $VF was: $i$a$-forEach-DesktopAppleBrowseClient$writeDisk$1$root$1$1$1$2$1 */ = 0;
         JsonElementBuildersKt.addJsonObject($this$putJsonArray, DesktopAppleBrowseClient::writeDisk$lambda$0$0$0$0$1$0$0);
      }

      return Unit.INSTANCE;
   }

   static {
      String[] var0 = new String[]{
         "Apple Music Sessions",
         "Apple Music Home Session",
         "Apple Music Live",
         "Apple Music Studios",
         "Apple Music Nashville Sessions",
         "Live from Apple Music",
         "Live at Apple Music",
         "Music Room",
         "DJ Mix"
      };
      APPLE_EXCLUSIVE_MARKERS = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$TrackDetail;",
            "",
            "album",
            "",
            "albumUrl",
            "durationMs",
            "",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V",
            "getAlbum",
            "()Ljava/lang/String;",
            "getAlbumUrl",
            "getDurationMs",
            "()Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "component1",
            "component2",
            "component3",
            "copy",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/music/bitchord/desktop/DesktopAppleBrowseClient$TrackDetail;",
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
   public static final class TrackDetail {
      @Nullable
      private final String album;
      @Nullable
      private final String albumUrl;
      @Nullable
      private final Long durationMs;
      public static final int $stable;

      public TrackDetail(@Nullable String album, @Nullable String albumUrl, @Nullable Long durationMs) {
         this.album = album;
         this.albumUrl = albumUrl;
         this.durationMs = durationMs;
      }

      @Nullable
      public final String getAlbum() {
         return this.album;
      }

      @Nullable
      public final String getAlbumUrl() {
         return this.albumUrl;
      }

      @Nullable
      public final Long getDurationMs() {
         return this.durationMs;
      }

      @Nullable
      public final String component1() {
         return this.album;
      }

      @Nullable
      public final String component2() {
         return this.albumUrl;
      }

      @Nullable
      public final Long component3() {
         return this.durationMs;
      }

      @NotNull
      public final DesktopAppleBrowseClient.TrackDetail copy(@Nullable String album, @Nullable String albumUrl, @Nullable Long durationMs) {
         return new DesktopAppleBrowseClient.TrackDetail(album, albumUrl, durationMs);
      }

      @NotNull
      @Override
      public String toString() {
         return "TrackDetail(album=" + this.album + ", albumUrl=" + this.albumUrl + ", durationMs=" + this.durationMs + ")";
      }

      @Override
      public int hashCode() {
         int result = this.album == null ? 0 : this.album.hashCode();
         result = result * 31 + (this.albumUrl == null ? 0 : this.albumUrl.hashCode());
         return result * 31 + (this.durationMs == null ? 0 : this.durationMs.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopAppleBrowseClient.TrackDetail var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.album, var2.album)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.albumUrl, var2.albumUrl) ? false : Intrinsics.areEqual(this.durationMs, var2.durationMs);
         }
      }
   }
}
