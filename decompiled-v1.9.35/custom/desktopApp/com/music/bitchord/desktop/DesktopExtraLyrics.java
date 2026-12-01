package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.KaraokeLrc;
import com.music.bitchord.data.lyrics.LrcLib;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricsHttpKt;
import com.music.bitchord.data.lyrics.ProviderLyrics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.HttpUrl.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002/0B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0018J8\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010\u001aJ.\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\u0006\u0010#\u001a\u00020\u0016H\u0002J(\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u00052\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u000e\u0010.\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000¨\u00061",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopExtraLyrics;",
         "",
         "<init>",
         "()V",
         "BETTER_LYRICS_TTML",
         "",
         "NETEASE",
         "sources",
         "",
         "Lcom/music/bitchord/desktop/DesktopLyricsClient$Source;",
         "getSources$desktopApp",
         "()Ljava/util/List;",
         "names",
         "",
         "getNames$desktopApp",
         "()Ljava/util/Set;",
         "lyrics",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "name",
         "title",
         "artist",
         "durationMs",
         "",
         "album",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "betterLyricsTtml",
         "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "netease",
         "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "searchSongId",
         "query",
         "seconds",
         "",
         "(Ljava/lang/String;I)Ljava/lang/Long;",
         "songLyrics",
         "songId",
         "http",
         "Lokhttp3/OkHttpClient;",
         "getHttp",
         "()Lokhttp3/OkHttpClient;",
         "http$delegate",
         "Lkotlin/Lazy;",
         "get",
         "url",
         "headers",
         "",
         "SEARCH_DURATION_TOLERANCE_SECONDS",
         "SearchResponse",
         "LyricResponse",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopExtraLyrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopExtraLyrics.kt\ncom/music/bitchord/desktop/DesktopExtraLyrics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,186:1\n1#2:187\n222#3:188\n222#3:206\n777#4:189\n873#4,2:190\n2622#4,14:192\n1960#4,3:207\n1739#4:212\n1814#4,3:213\n221#5,2:210\n*S KotlinDebug\n*F\n+ 1 DesktopExtraLyrics.kt\ncom/music/bitchord/desktop/DesktopExtraLyrics\n*L\n109#1:188\n137#1:206\n113#1:189\n113#1:190,2\n114#1:192,14\n140#1:207,3\n49#1:212\n49#1:213,3\n162#1:210,2\n*E\n"
)
public final class DesktopExtraLyrics {
   @NotNull
   public static final DesktopExtraLyrics INSTANCE = new DesktopExtraLyrics();
   @NotNull
   public static final String BETTER_LYRICS_TTML = "BetterLyrics Syllable";
   @NotNull
   public static final String NETEASE = "NetEase (YRC)";
   @NotNull
   private static final List<DesktopLyricsClient.Source> sources;
   @NotNull
   private static final Set<String> names;
   @NotNull
   private static final Lazy http$delegate;
   private static final int SEARCH_DURATION_TOLERANCE_SECONDS = 8;
   public static final int $stable;

   private DesktopExtraLyrics() {
   }

   @NotNull
   public final List<DesktopLyricsClient.Source> getSources$desktopApp() {
      return sources;
   }

   @NotNull
   public final Set<String> getNames$desktopApp() {
      return names;
   }

   @Nullable
   public final Object lyrics(
      @NotNull String name,
      @NotNull String title,
      @NotNull String artist,
      long durationMs,
      @Nullable String album,
      @NotNull Continuation<? super List<LyricLine>> $completion
   ) {
      String var8 = name;
      if (Intrinsics.areEqual(var8, "BetterLyrics Syllable")) {
         return this.betterLyricsTtml(title, artist, durationMs, album, $completion);
      } else {
         return Intrinsics.areEqual(var8, "NetEase (YRC)") ? this.netease(title, artist, durationMs, $completion) : null;
      }
   }

   private final Object betterLyricsTtml(
      final String title, final String artist, final long durationMs, final String album, Continuation<? super List<LyricLine>> $completion
   ) {
      return BuildersKt.withContext(
         Dispatchers.getIO(),
         (Function2)(
            new Function2<CoroutineScope, Continuation<? super List<? extends LyricLine>>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Builder var3 = HttpUrl.Companion
                           .get("https://lyrics-api.boidu.dev/ttml/getLyrics")
                           .newBuilder()
                           .addQueryParameter("s", title)
                           .addQueryParameter("a", artist);
                        long var4 = durationMs;
                        String var6 = album;
                        Builder $this$invokeSuspend_u24lambda_u240 = var3;
                        int var8/* $VF was: $i$a$-apply-DesktopExtraLyrics$betterLyricsTtml$2$url$1 */ = 0;
                        long seconds = var4 / 1000;
                        if (seconds > 0L) {
                           $this$invokeSuspend_u24lambda_u240.addQueryParameter("d", String.valueOf(seconds));
                        }

                        CharSequence var11 = var6;
                        if (var11 != null && !StringsKt.isBlank(var11)) {
                           $this$invokeSuspend_u24lambda_u240.addQueryParameter("al", var6);
                        }

                        HttpUrl url = var3.build();
                        String var10000 = DesktopExtraLyrics.INSTANCE.get(url.toString(), null);
                        List var13;
                        if (var10000 != null) {
                           String it = var10000;
                           int var12/* $VF was: $i$a$-let-DesktopExtraLyrics$betterLyricsTtml$2$1 */ = 0;
                           var13 = ProviderLyrics.INSTANCE.parse(it);
                        } else {
                           var13 = null;
                        }

                        return var13;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return new <anonymous constructor>($completionx);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super List<LyricLine>> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   private final Object netease(final String title, final String artist, final long durationMs, Continuation<? super List<LyricLine>> $completion) {
      return BuildersKt.withContext(
         Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super List<? extends LyricLine>>, Object>(null) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     int seconds = (int)(durationMs / 1000);
                     Long var10000 = DesktopExtraLyrics.INSTANCE.searchSongId(StringsKt.trim(title + " " + artist).toString(), seconds);
                     if (var10000 != null) {
                        long id = var10000;
                        return DesktopExtraLyrics.INSTANCE.songLyrics(id);
                     }

                     return null;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            @Override
            public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
               return new <anonymous constructor>((long)$completionx);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<LyricLine>> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }), $completion
      );
   }

   private final Long searchSongId(String query, int seconds) {
      HttpUrl url = HttpUrl.Companion
         .get("http://music.163.com/api/search/get/")
         .newBuilder()
         .addQueryParameter("s", query)
         .addQueryParameter("type", "1")
         .addQueryParameter("offset", "0")
         .addQueryParameter("limit", "5")
         .build();
      String var10001 = url.toString();
      Pair[] var6 = new Pair[]{TuplesKt.to("User-Agent", "NeteaseMusic/9.0.0 (iPhone; iOS 16.0; Scale/3.00)"), TuplesKt.to("Referer", "http://music.163.com/")};
      String var10000 = this.get(var10001, MapsKt.mapOf(var6));
      if (var10000 == null) {
         return null;
      }

      String body = var10000;
      DesktopExtraLyrics $this$minByOrNull$iv = this;

      DesktopExtraLyrics $this$searchSongId_u24lambda_u240;
      try {
         $this$searchSongId_u24lambda_u240 = $this$minByOrNull$iv;
         int var9/* $VF was: $i$a$-runCatching-DesktopExtraLyrics$searchSongId$songs$1 */ = 0;
         Json minElem$iv = LyricsHttpKt.getLyricsJson();
         String string$iv = body;
         int $i$f$decodeFromString = 0;
         minElem$iv.getSerializersModule();
         $this$searchSongId_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(
            minElem$iv.decodeFromString(DesktopExtraLyrics.SearchResponse.Companion.serializer(), string$iv)
         );
      } catch (Throwable var18) {
         $this$searchSongId_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var18));
      }

      label78: {
         Object var20 = $this$searchSongId_u24lambda_u240;
         DesktopExtraLyrics.SearchResponse var19 = (DesktopExtraLyrics.SearchResponse)(Result.isFailure_impl/* $VF was: isFailure-impl */(var20) ? null : var20);
         if (var19 != null) {
            DesktopExtraLyrics.SearchResponse.SearchResult var21 = var19.getResult();
            if (var21 != null) {
               var40 = var21.getSongs();
               break label78;
            }
         }

         var40 = null;
      }

      if (var40 == null) {
         var40 = CollectionsKt.emptyList();
      }

      List songs = var40;
      if (songs.isEmpty()) {
         return null;
      }

      DesktopExtraLyrics.SearchResponse.Song var42;
      if (seconds > 0) {
         Iterable $this$filter$iv = songs;
         $this$searchSongId_u24lambda_u240 = 0;
         Iterable var27 = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : var27) {
            DesktopExtraLyrics.SearchResponse.Song it = (DesktopExtraLyrics.SearchResponse.Song)element$iv$iv;
            int var17/* $VF was: $i$a$-filter-DesktopExtraLyrics$searchSongId$1 */ = 0;
            if (Math.abs(it.getDuration() / 1000 - seconds) <= 8L) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         var var23 = (Iterable & List)destination$iv$iv;
         $this$searchSongId_u24lambda_u240 = 0;
         Iterator iterator$iv = var23.iterator();
         Object var41;
         if (!iterator$iv.hasNext()) {
            var41 = null;
         } else {
            Object minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
               var41 = minElem$iv;
            } else {
               DesktopExtraLyrics.SearchResponse.Song it = (DesktopExtraLyrics.SearchResponse.Song)minElem$iv;
               int var35/* $VF was: $i$a$-minByOrNull-DesktopExtraLyrics$searchSongId$2 */ = 0;
               long minValue$iv = Math.abs(it.getDuration() / 1000 - seconds);

               do {
                  Object e$iv = iterator$iv.next();
                  DesktopExtraLyrics.SearchResponse.Song itx = (DesktopExtraLyrics.SearchResponse.Song)e$iv;
                  int var39/* $VF was: $i$a$-minByOrNull-DesktopExtraLyrics$searchSongId$2x */ = 0;
                  long v$iv = Math.abs(itx.getDuration() / 1000 - seconds);
                  if (minValue$iv > v$iv) {
                     minElem$iv = e$iv;
                     minValue$iv = v$iv;
                  }
               } while (iterator$iv.hasNext());

               var41 = minElem$iv;
            }
         }

         var42 = (DesktopExtraLyrics.SearchResponse.Song)var41;
         if ((DesktopExtraLyrics.SearchResponse.Song)var41 == null) {
            var42 = CollectionsKt.first(songs);
         }
      } else {
         var42 = CollectionsKt.first(songs);
      }

      return var42.getId();
   }

   private final List<LyricLine> songLyrics(long songId) {
      HttpUrl url = HttpUrl.Companion
         .get("https://music.163.com/api/song/lyric")
         .newBuilder()
         .addQueryParameter("id", String.valueOf(songId))
         .addQueryParameter("lv", "1")
         .addQueryParameter("tv", "1")
         .addQueryParameter("rv", "1")
         .addQueryParameter("yv", "1")
         .build();
      String var10001 = url.toString();
      Pair[] var6 = new Pair[]{TuplesKt.to("User-Agent", "Mozilla/5.0"), TuplesKt.to("Referer", "https://music.163.com")};
      String var10000 = this.get(var10001, MapsKt.mapOf(var6));
      if (var10000 == null) {
         return null;
      }

      String body = var10000;
      DesktopExtraLyrics var7 = this;

      DesktopExtraLyrics $this$songLyrics_u24lambda_u240;
      try {
         $this$songLyrics_u24lambda_u240 = var7;
         int var9/* $VF was: $i$a$-runCatching-DesktopExtraLyrics$songLyrics$response$1 */ = 0;
         Json this_$iv = LyricsHttpKt.getLyricsJson();
         String string$iv = body;
         int $i$f$decodeFromString = 0;
         this_$iv.getSerializersModule();
         $this$songLyrics_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(
            this_$iv.decodeFromString(DesktopExtraLyrics.LyricResponse.Companion.serializer(), string$iv)
         );
      } catch (Throwable var20) {
         $this$songLyrics_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var20));
      }

      Object var21 = $this$songLyrics_u24lambda_u240;
      DesktopExtraLyrics.LyricResponse var34 = (DesktopExtraLyrics.LyricResponse)(Result.isFailure_impl/* $VF was: isFailure-impl */(var21) ? null : var21);
      if (var34 == null) {
         return null;
      }

      DesktopExtraLyrics.LyricResponse response = var34;
      DesktopExtraLyrics.LyricResponse.Document var35 = response.getYrc();
      if (var35 != null) {
         var10000 = var35.getLyric();
         if (var10000 != null) {
            var10000 = StringsKt.trim(var10000).toString();
            if (var10000 != null) {
               String var23 = var10000;
               String it = var23;
               int var29/* $VF was: $i$a$-takeIf-DesktopExtraLyrics$songLyrics$1 */ = 0;
               var10000 = it.length() > 0 ? var23 : null;
               if (var10000 != null) {
                  it = var10000;
                  var29/* $VF was: $i$a$-takeIf-DesktopExtraLyrics$songLyrics$1 */ = 0;
                  List parsed = KaraokeLrc.INSTANCE.parse(it);
                  var $this$any$iv = parsed;
                  int $i$f$any = 0;
                  boolean var39;
                  if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                     var39 = false;
                  } else {
                     Iterator var16 = $this$any$iv.iterator();

                     while (true) {
                        if (!var16.hasNext()) {
                           var39 = false;
                           break;
                        }

                        Object element$iv = var16.next();
                        LyricLine p0 = (LyricLine)element$iv;
                        int var19/* $VF was: $i$a$-any-DesktopExtraLyrics$songLyrics$2$1 */ = 0;
                        if (p0.isWordSynced()) {
                           var39 = true;
                           break;
                        }
                     }
                  }

                  if (var39) {
                     return parsed;
                  }
               }
            }
         }
      }

      DesktopExtraLyrics.LyricResponse.Document var40 = response.getLrc();
      if (var40 != null) {
         var10000 = var40.getLyric();
         if (var10000 != null) {
            var10000 = StringsKt.trim(var10000).toString();
            if (var10000 != null) {
               String var24 = var10000;
               String it = var24;
               int var31/* $VF was: $i$a$-takeIf-DesktopExtraLyrics$songLyrics$3 */ = 0;
               var10000 = it.length() > 0 ? var24 : null;
               if (var10000 != null) {
                  it = var10000;
                  var31/* $VF was: $i$a$-takeIf-DesktopExtraLyrics$songLyrics$3 */ = 0;
                  List parsed = LrcLib.INSTANCE.parseLrc(it);
                  if (!parsed.isEmpty()) {
                     return parsed;
                  }
               }
            }
         }
      }

      return null;
   }

   private final OkHttpClient getHttp() {
      Lazy var1 = http$delegate;
      return (OkHttpClient)var1.getValue();
   }

   private final String get(String url, Map<String, String> headers) {
      DesktopExtraLyrics var3 = this;

      DesktopExtraLyrics $this$get_u24lambda_u240;
      try {
         $this$get_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopExtraLyrics$get$1 */ = 0;
         okhttp3.Request.Builder var6 = new okhttp3.Request.Builder().url(url);
         okhttp3.Request.Builder $this$get_u24lambda_u240_u240 = var6;
         int var8/* $VF was: $i$a$-apply-DesktopExtraLyrics$get$1$request$1 */ = 0;
         if (headers != null) {
            Map $this$forEach$iv = headers;
            int $i$f$forEach = 0;

            for (Entry element$iv : $this$forEach$iv.entrySet()) {
               Entry var13 = element$iv;
               int var14/* $VF was: $i$a$-forEach-DesktopExtraLyrics$get$1$request$1$1 */ = 0;
               String name = (String)var13.getKey();
               String value = (String)var13.getValue();
               $this$get_u24lambda_u240_u240.header(name, value);
            }
         }

         Request request = var6.build();
         var var26 = $this$get_u24lambda_u240.getHttp().newCall(request).execute();
         Throwable var27 = null;

         try {
            Response response = var26;
            int var30/* $VF was: $i$a$-use-DesktopExtraLyrics$get$1$1 */ = 0;
            String var31;
            if (response.isSuccessful()) {
               ResponseBody var10000 = response.body();
               var31 = var10000 != null ? var10000.string() : null;
            } else {
               var31 = null;
            }

            var29 = var31;
         } catch (Throwable var21) {
            var27 = var21;
            throw var21;
         } finally {
            CloseableKt.closeFinally(var26, var27);
         }

         $this$get_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(var29);
      } catch (Throwable var23) {
         $this$get_u24lambda_u240 = (DesktopExtraLyrics)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var23));
      }

      Object var24 = $this$get_u24lambda_u240;
      return (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var24) ? null : var24);
   }

   private static final OkHttpClient http_delegate$lambda$0() {
      return new okhttp3.OkHttpClient.Builder().callTimeout(6L, TimeUnit.SECONDS).connectTimeout(3L, TimeUnit.SECONDS).build();
   }

   static {
      DesktopLyricsClient.Source[] $this$map$iv = new DesktopLyricsClient.Source[]{
         new DesktopLyricsClient.Source("BetterLyrics Syllable", "Apple Music syllable-level timing, straight from the TTML", true, "BetterLyrics"),
         new DesktopLyricsClient.Source("NetEase (YRC)", "Syllable and word-by-word timing from NetEase's YRC", true, "BetterLyrics Syllable")
      };
      sources = CollectionsKt.listOf($this$map$iv);
      Iterable $this$map$ivx = sources;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$ivx;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         DesktopLyricsClient.Source it = (DesktopLyricsClient.Source)item$iv$iv;
         Collection var9 = destination$iv$iv;
         int var8/* $VF was: $i$a$-map-DesktopExtraLyrics$names$1 */ = 0;
         var9.add(it.getName());
      }

      names = CollectionsKt.toSet(destination$iv$iv);
      http$delegate = LazyKt.lazy(DesktopExtraLyrics::http_delegate$lambda$0);
      $stable = 8;
   }

   @Serializable
   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0083\b\u0018\u0000 \"2\u00020\u0001:\u0003 !\"B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006#",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse;",
            "",
            "yrc",
            "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;",
            "lrc",
            "<init>",
            "(Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;)V",
            "seen0",
            "",
            "serializationConstructorMarker",
            "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
            "(ILcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
            "getYrc",
            "()Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;",
            "getLrc",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "",
            "write$Self",
            "",
            "self",
            "output",
            "Lkotlinx/serialization/encoding/CompositeEncoder;",
            "serialDesc",
            "Lkotlinx/serialization/descriptors/SerialDescriptor;",
            "write$Self$desktopApp",
            "Document",
            "$serializer",
            "Companion",
            "desktopApp"
      }
   )
   private static final class LyricResponse {
      @NotNull
      public static final DesktopExtraLyrics.LyricResponse.Companion Companion = new DesktopExtraLyrics.LyricResponse.Companion(null);
      @Nullable
      private final DesktopExtraLyrics.LyricResponse.Document yrc;
      @Nullable
      private final DesktopExtraLyrics.LyricResponse.Document lrc;

      public LyricResponse(@Nullable DesktopExtraLyrics.LyricResponse.Document yrc, @Nullable DesktopExtraLyrics.LyricResponse.Document lrc) {
         this.yrc = yrc;
         this.lrc = lrc;
      }

      @Nullable
      public final DesktopExtraLyrics.LyricResponse.Document getYrc() {
         return this.yrc;
      }

      @Nullable
      public final DesktopExtraLyrics.LyricResponse.Document getLrc() {
         return this.lrc;
      }

      @Nullable
      public final DesktopExtraLyrics.LyricResponse.Document component1() {
         return this.yrc;
      }

      @Nullable
      public final DesktopExtraLyrics.LyricResponse.Document component2() {
         return this.lrc;
      }

      @NotNull
      public final DesktopExtraLyrics.LyricResponse copy(
         @Nullable DesktopExtraLyrics.LyricResponse.Document yrc, @Nullable DesktopExtraLyrics.LyricResponse.Document lrc
      ) {
         return new DesktopExtraLyrics.LyricResponse(yrc, lrc);
      }

      @NotNull
      @Override
      public String toString() {
         return "LyricResponse(yrc=" + this.yrc + ", lrc=" + this.lrc + ")";
      }

      @Override
      public int hashCode() {
         int result = this.yrc == null ? 0 : this.yrc.hashCode();
         return result * 31 + (this.lrc == null ? 0 : this.lrc.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopExtraLyrics.LyricResponse var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.yrc, var2.yrc) ? false : Intrinsics.areEqual(this.lrc, var2.lrc);
         }
      }

      public LyricResponse() {
         this(null, null, 3, null);
      }

      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
         d2 = {
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Companion;",
               "",
               "<init>",
               "()V",
               "serializer",
               "Lkotlinx/serialization/KSerializer;",
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse;",
               "desktopApp"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @NotNull
         public final KSerializer<DesktopExtraLyrics.LyricResponse> serializer() {
            return DesktopExtraLyrics.LyricResponse.$serializer.INSTANCE;
         }
      }

      @Serializable
      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e",
         d2 = {
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;",
               "",
               "lyric",
               "",
               "<init>",
               "(Ljava/lang/String;)V",
               "seen0",
               "",
               "serializationConstructorMarker",
               "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
               "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
               "getLyric",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "hashCode",
               "toString",
               "write$Self",
               "",
               "self",
               "output",
               "Lkotlinx/serialization/encoding/CompositeEncoder;",
               "serialDesc",
               "Lkotlinx/serialization/descriptors/SerialDescriptor;",
               "write$Self$desktopApp",
               "$serializer",
               "Companion",
               "desktopApp"
         }
      )
      @StabilityInferred(parameters = 1)
      public static final class Document {
         @NotNull
         public static final DesktopExtraLyrics.LyricResponse.Document.Companion Companion = new DesktopExtraLyrics.LyricResponse.Document.Companion(null);
         @NotNull
         private final String lyric;
         public static final int $stable;

         public Document(@NotNull String lyric) {
            Intrinsics.checkNotNullParameter(lyric, "lyric");
            super();
            this.lyric = lyric;
         }

         @NotNull
         public final String getLyric() {
            return this.lyric;
         }

         @NotNull
         public final String component1() {
            return this.lyric;
         }

         @NotNull
         public final DesktopExtraLyrics.LyricResponse.Document copy(@NotNull String lyric) {
            Intrinsics.checkNotNullParameter(lyric, "lyric");
            return new DesktopExtraLyrics.LyricResponse.Document(lyric);
         }

         @NotNull
         @Override
         public String toString() {
            return "Document(lyric=" + this.lyric + ")";
         }

         @Override
         public int hashCode() {
            return this.lyric.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof DesktopExtraLyrics.LyricResponse.Document var2) ? false : Intrinsics.areEqual(this.lyric, var2.lyric);
            }
         }

         public Document() {
            this(null, 1, null);
         }

         @Metadata(
            mv = {2, 3, 0},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
            d2 = {
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document$Companion;",
                  "",
                  "<init>",
                  "()V",
                  "serializer",
                  "Lkotlinx/serialization/KSerializer;",
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$LyricResponse$Document;",
                  "desktopApp"
            }
         )
         public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final KSerializer<DesktopExtraLyrics.LyricResponse.Document> serializer() {
               return DesktopExtraLyrics.LyricResponse.Document.$serializer.INSTANCE;
            }
         }
      }
   }

   @Serializable
   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0083\b\u0018\u0000  2\u00020\u0001:\u0004\u001d\u001e\u001f B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006!",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse;",
            "",
            "result",
            "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;",
            "<init>",
            "(Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;)V",
            "seen0",
            "",
            "serializationConstructorMarker",
            "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
            "(ILcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
            "getResult",
            "()Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "",
            "write$Self",
            "",
            "self",
            "output",
            "Lkotlinx/serialization/encoding/CompositeEncoder;",
            "serialDesc",
            "Lkotlinx/serialization/descriptors/SerialDescriptor;",
            "write$Self$desktopApp",
            "SearchResult",
            "Song",
            "$serializer",
            "Companion",
            "desktopApp"
      }
   )
   private static final class SearchResponse {
      @NotNull
      public static final DesktopExtraLyrics.SearchResponse.Companion Companion = new DesktopExtraLyrics.SearchResponse.Companion(null);
      @Nullable
      private final DesktopExtraLyrics.SearchResponse.SearchResult result;

      public SearchResponse(@Nullable DesktopExtraLyrics.SearchResponse.SearchResult result) {
         this.result = result;
      }

      @Nullable
      public final DesktopExtraLyrics.SearchResponse.SearchResult getResult() {
         return this.result;
      }

      @Nullable
      public final DesktopExtraLyrics.SearchResponse.SearchResult component1() {
         return this.result;
      }

      @NotNull
      public final DesktopExtraLyrics.SearchResponse copy(@Nullable DesktopExtraLyrics.SearchResponse.SearchResult result) {
         return new DesktopExtraLyrics.SearchResponse(result);
      }

      @NotNull
      @Override
      public String toString() {
         return "SearchResponse(result=" + this.result + ")";
      }

      @Override
      public int hashCode() {
         return this.result == null ? 0 : this.result.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof DesktopExtraLyrics.SearchResponse var2) ? false : Intrinsics.areEqual(this.result, var2.result);
         }
      }

      public SearchResponse() {
         this(null, 1, null);
      }

      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
         d2 = {
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$Companion;",
               "",
               "<init>",
               "()V",
               "serializer",
               "Lkotlinx/serialization/KSerializer;",
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse;",
               "desktopApp"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @NotNull
         public final KSerializer<DesktopExtraLyrics.SearchResponse> serializer() {
            return DesktopExtraLyrics.SearchResponse.$serializer.INSTANCE;
         }
      }

      @Serializable
      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006 ",
         d2 = {
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;",
               "",
               "songs",
               "",
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$Song;",
               "<init>",
               "(Ljava/util/List;)V",
               "seen0",
               "",
               "serializationConstructorMarker",
               "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
               "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
               "getSongs",
               "()Ljava/util/List;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "hashCode",
               "toString",
               "",
               "write$Self",
               "",
               "self",
               "output",
               "Lkotlinx/serialization/encoding/CompositeEncoder;",
               "serialDesc",
               "Lkotlinx/serialization/descriptors/SerialDescriptor;",
               "write$Self$desktopApp",
               "$serializer",
               "Companion",
               "desktopApp"
         }
      )
      @StabilityInferred(parameters = 0)
      public static final class SearchResult {
         @NotNull
         public static final DesktopExtraLyrics.SearchResponse.SearchResult.Companion Companion = new DesktopExtraLyrics.SearchResponse.SearchResult.Companion(
            null
         );
         @NotNull
         private final List<DesktopExtraLyrics.SearchResponse.Song> songs;
         public static final int $stable = 8;
         @JvmField
         @NotNull
         private static final Lazy<KSerializer<Object>>[] $childSerializers;

         public SearchResult(@NotNull List<DesktopExtraLyrics.SearchResponse.Song> songs) {
            Intrinsics.checkNotNullParameter(songs, "songs");
            super();
            this.songs = songs;
         }

         @NotNull
         public final List<DesktopExtraLyrics.SearchResponse.Song> getSongs() {
            return this.songs;
         }

         @NotNull
         public final List<DesktopExtraLyrics.SearchResponse.Song> component1() {
            return this.songs;
         }

         @NotNull
         public final DesktopExtraLyrics.SearchResponse.SearchResult copy(@NotNull List<DesktopExtraLyrics.SearchResponse.Song> songs) {
            Intrinsics.checkNotNullParameter(songs, "songs");
            return new DesktopExtraLyrics.SearchResponse.SearchResult(songs);
         }

         @NotNull
         @Override
         public String toString() {
            return "SearchResult(songs=" + this.songs + ")";
         }

         @Override
         public int hashCode() {
            return this.songs.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof DesktopExtraLyrics.SearchResponse.SearchResult var2) ? false : Intrinsics.areEqual(this.songs, var2.songs);
            }
         }

         public SearchResult() {
            this(null, 1, null);
         }

         static {
            Lazy[] var0 = new Lazy[]{
               LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(DesktopExtraLyrics.SearchResponse.Song.$serializer.INSTANCE))
            };
            $childSerializers = var0;
         }

         @Metadata(
            mv = {2, 3, 0},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
            d2 = {
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult$Companion;",
                  "",
                  "<init>",
                  "()V",
                  "serializer",
                  "Lkotlinx/serialization/KSerializer;",
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$SearchResult;",
                  "desktopApp"
            }
         )
         public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final KSerializer<DesktopExtraLyrics.SearchResponse.SearchResult> serializer() {
               return DesktopExtraLyrics.SearchResponse.SearchResult.$serializer.INSTANCE;
            }
         }
      }

      @Serializable
      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\"",
         d2 = {
               "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$Song;",
               "",
               "id",
               "",
               "duration",
               "<init>",
               "(JJ)V",
               "seen0",
               "",
               "serializationConstructorMarker",
               "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
               "(IJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V",
               "getId",
               "()J",
               "getDuration",
               "component1",
               "component2",
               "copy",
               "equals",
               "",
               "other",
               "hashCode",
               "toString",
               "",
               "write$Self",
               "",
               "self",
               "output",
               "Lkotlinx/serialization/encoding/CompositeEncoder;",
               "serialDesc",
               "Lkotlinx/serialization/descriptors/SerialDescriptor;",
               "write$Self$desktopApp",
               "$serializer",
               "Companion",
               "desktopApp"
         }
      )
      @StabilityInferred(parameters = 1)
      public static final class Song {
         @NotNull
         public static final DesktopExtraLyrics.SearchResponse.Song.Companion Companion = new DesktopExtraLyrics.SearchResponse.Song.Companion(null);
         private final long id;
         private final long duration;
         public static final int $stable;

         public Song(long id, long duration) {
            this.id = id;
            this.duration = duration;
         }

         public final long getId() {
            return this.id;
         }

         public final long getDuration() {
            return this.duration;
         }

         public final long component1() {
            return this.id;
         }

         public final long component2() {
            return this.duration;
         }

         @NotNull
         public final DesktopExtraLyrics.SearchResponse.Song copy(long id, long duration) {
            return new DesktopExtraLyrics.SearchResponse.Song(id, duration);
         }

         @NotNull
         @Override
         public String toString() {
            return "Song(id=" + this.id + ", duration=" + this.duration + ")";
         }

         @Override
         public int hashCode() {
            int result = Long.hashCode(this.id);
            return result * 31 + Long.hashCode(this.duration);
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof DesktopExtraLyrics.SearchResponse.Song var2)) {
               return false;
            } else {
               return this.id != var2.id ? false : this.duration == var2.duration;
            }
         }

         @Metadata(
            mv = {2, 3, 0},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
            d2 = {
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$Song$Companion;",
                  "",
                  "<init>",
                  "()V",
                  "serializer",
                  "Lkotlinx/serialization/KSerializer;",
                  "Lcom/music/bitchord/desktop/DesktopExtraLyrics$SearchResponse$Song;",
                  "desktopApp"
            }
         )
         public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final KSerializer<DesktopExtraLyrics.SearchResponse.Song> serializer() {
               return DesktopExtraLyrics.SearchResponse.Song.$serializer.INSTANCE;
            }
         }
      }
   }
}
