package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.BackgroundVocalsKt;
import com.music.bitchord.data.lyrics.LrcLib;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricsRepository;
import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.model.Song;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u001d\bÇ\u0002\u0018\u00002\u00020\u0001:\u000223B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0000¢\u0006\u0002\b\u0014J/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0000¢\u0006\u0002\b\u0019Jt\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010&\u001a\u00020'2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0018\u00010)2\u001c\b\u0002\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+\u0018\u00010-H\u0086@¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e¨\u00064",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLyricsClient;",
         "",
         "<init>",
         "()V",
         "CACHE_TTL_MS",
         "",
         "KEY_SYNCED_LYRICS",
         "",
         "KEY_PRIORITIZE_SYLLABLES",
         "KEY_LYRICS_BLUR",
         "KEY_LYRICS_SOURCES",
         "KEY_LYRICS_SOURCES_SEEN",
         "KEY_LYRICS_ORDER",
         "sources",
         "",
         "Lcom/music/bitchord/desktop/DesktopLyricsClient$Source;",
         "getSources$desktopApp",
         "()Ljava/util/List;",
         "orderFor",
         "saved",
         "orderFor$desktopApp",
         "enabledSources",
         "order",
         "enabled",
         "",
         "enabledSources$desktopApp",
         "CACHE_ENTRIES",
         "",
         "cache",
         "com/music/bitchord/desktop/DesktopLyricsClient$cache$1",
         "Lcom/music/bitchord/desktop/DesktopLyricsClient$cache$1;",
         "lookup",
         "Lkotlin/Result;",
         "Lcom/music/bitchord/desktop/DesktopLyrics;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "durationMs",
         "only",
         "force",
         "",
         "onSourceStarted",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "",
         "onSourceResult",
         "Lkotlin/Function2;",
         "lookup-bMdYcbs",
         "(Lcom/music/bitchord/data/model/Song;JLjava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "embedded",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "Source",
         "Cached",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopLyricsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLyricsClient.kt\ncom/music/bitchord/desktop/DesktopLyricsClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1739#2:207\n1814#2,3:208\n777#2:211\n873#2,2:212\n2077#2,2:214\n546#2,6:216\n2079#2:223\n777#2:224\n873#2,2:225\n1795#2,10:227\n2068#2:237\n2069#2:239\n1805#2:240\n1960#2,3:241\n1739#2:244\n1814#2,3:245\n2068#2:248\n363#2,7:249\n2069#2:256\n1#3:222\n1#3:238\n*S KotlinDebug\n*F\n+ 1 DesktopLyricsClient.kt\ncom/music/bitchord/desktop/DesktopLyricsClient\n*L\n69#1:207\n69#1:208,3\n70#1:211\n70#1:212,2\n71#1:214,2\n73#1:216,6\n71#1:223\n81#1:224\n81#1:225,2\n133#1:227,10\n133#1:237\n133#1:239\n133#1:240\n203#1:241,3\n55#1:244\n55#1:245,3\n56#1:248\n57#1:249,7\n56#1:256\n133#1:238\n*E\n"
)
public final class DesktopLyricsClient {
   @NotNull
   public static final DesktopLyricsClient INSTANCE = new DesktopLyricsClient();
   private static final long CACHE_TTL_MS = 43200000L;
   @NotNull
   public static final String KEY_SYNCED_LYRICS = "synced_lyrics";
   @NotNull
   public static final String KEY_PRIORITIZE_SYLLABLES = "prioritize_syllable_lyrics";
   @NotNull
   public static final String KEY_LYRICS_BLUR = "lyrics_blur";
   @NotNull
   public static final String KEY_LYRICS_SOURCES = "lyrics_sources";
   @NotNull
   public static final String KEY_LYRICS_SOURCES_SEEN = "lyrics_sources_seen";
   @NotNull
   public static final String KEY_LYRICS_ORDER = "lyrics_source_order";
   @NotNull
   private static final List<DesktopLyricsClient.Source> sources;
   private static final int CACHE_ENTRIES = 300;
   @NotNull
   private static final <unrepresentable> cache;
   public static final int $stable;

   private DesktopLyricsClient() {
   }

   @NotNull
   public final List<DesktopLyricsClient.Source> getSources$desktopApp() {
      return sources;
   }

   @NotNull
   public final List<String> orderFor$desktopApp(@NotNull List<String> saved) {
      Intrinsics.checkNotNullParameter(saved, "saved");
      Iterable $this$map$iv = sources;
      int $i$f$map = 0;
      Iterable $i$f$forEachIndexed = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $i$f$forEachIndexed) {
         DesktopLyricsClient.Source name = (DesktopLyricsClient.Source)item$iv$iv;
         Collection var21 = destination$iv$iv;
         int var11/* $VF was: $i$a$-map-DesktopLyricsClient$orderFor$known$1 */ = 0;
         var21.add(name.getName());
      }

      List known = (List)destination$iv$iv;
      Iterable $this$filter$iv = saved;
      int $i$f$filter = 0;
      Iterable var27 = $this$filter$iv;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var27) {
         String it = (String)element$iv$iv;
         int var12/* $VF was: $i$a$-filter-DesktopLyricsClient$orderFor$out$1 */ = 0;
         if (known.contains(it)) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      $this$map$iv = CollectionsKt.toMutableList(CollectionsKt.distinct((Iterable & List)destination$iv$ivx));
      Iterable $this$forEachIndexed$iv = known;
      int $i$f$forEachIndexedx = 0;
      int index$iv = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int var34 = index$iv++;
         if (var34 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         String var36 = (String)item$iv;
         int index = var34;
         int var39/* $VF was: $i$a$-forEachIndexed-DesktopLyricsClient$orderFor$1 */ = 0;
         if (!$this$map$iv.contains(var36)) {
            List $this$lastOrNull$iv = known.subList(0, index);
            int $i$f$lastOrNull = 0;
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());

            Object var42;
            while (true) {
               if (iterator$iv.hasPrevious()) {
                  Object element$iv = iterator$iv.previous();
                  String it = (String)element$iv;
                  int var18/* $VF was: $i$a$-lastOrNull-DesktopLyricsClient$orderFor$1$before$1 */ = 0;
                  if (!$this$map$iv.contains(it)) {
                     continue;
                  }

                  var42 = element$iv;
                  break;
               }

               var42 = null;
               break;
            }

            String before = (String)var42;
            List var43 = $this$map$iv;
            int var44;
            if (before != null) {
               String var40 = before;
               List var20 = $this$map$iv;
               int var41/* $VF was: $i$a$-let-DesktopLyricsClient$orderFor$1$1 */ = 0;
               Integer var10001 = $this$map$iv.indexOf(var40) + 1;
               var43 = var20;
               var44 = var10001.intValue();
            } else {
               var44 = 0;
            }

            var43.add(var44, var36);
         }
      }

      return $this$map$iv;
   }

   @NotNull
   public final List<String> enabledSources$desktopApp(@NotNull List<String> order, @NotNull Set<String> enabled) {
      Intrinsics.checkNotNullParameter(order, "order");
      Intrinsics.checkNotNullParameter(enabled, "enabled");
      Iterable $this$filter$iv = order;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String it = (String)element$iv$iv;
         int var11/* $VF was: $i$a$-filter-DesktopLyricsClient$enabledSources$1 */ = 0;
         if (enabled.contains(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object lookup_bMdYcbs/* $VF was: lookup-bMdYcbs */(
      @NotNull Song song,
      long durationMs,
      @Nullable String only,
      boolean force,
      @Nullable Function1<? super LyricsSource, Unit> onSourceStarted,
      @Nullable Function2<? super String, ? super Boolean, Unit> onSourceResult,
      @NotNull Continuation<? super Result<DesktopLyrics>> $completion
   ) {
      Continuation $continuation;
      label218: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label218;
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
            Object L$9;
            Object L$10;
            Object L$11;
            Object L$12;
            long J$0;
            boolean Z$0;
            int I$0;
            int I$1;
            int I$2;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopLyricsClient.this.lookup_bMdYcbs/* $VF was: lookup-bMdYcbs */(null, 0L, null, false, null, null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      String cacheKey;
      LyricsRepository var83;
      label243: {
         DesktopPersistence persistence;
         List configured;
         List asked;
         List sharedAsked;
         List embedded;
         com.music.bitchord.data.lyrics.LyricsRepository.Result found;
         DesktopLyrics answer;
         int beat;
         int index;
         int var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */;
         Object var30;
         label222: {
            Object $result = $continuation.result;
            var30 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  persistence = new DesktopPersistence();
                  if (!persistence.boolean("synced_lyrics", true)) {
                     return Result.constructor_impl/* $VF was: constructor-impl */(
                        ResultKt.createFailure(new IllegalStateException("Synced lyrics are switched off"))
                     );
                  }

                  configured = this.enabledSources$desktopApp(persistence.lyricsSourceOrder(), persistence.lyricsEnabledSources());
                  if (only != null) {
                     String it = only;
                     int var15/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$asked$1 */ = 0;
                     var83 = CollectionsKt.listOf(it);
                     if (var83 == null) {
                        var83 = configured;
                     }
                  } else {
                     var83 = configured;
                  }

                  asked = (List)var83;
                  if (asked.isEmpty()) {
                     return Result.constructor_impl/* $VF was: constructor-impl */(
                        ResultKt.createFailure(new IllegalStateException("No lyrics sources are enabled"))
                     );
                  }

                  Iterable $this$mapNotNull$iv = asked;
                  int $i$f$mapNotNull = 0;
                  Iterable var37 = $this$mapNotNull$iv;
                  var destination$iv$iv = new ArrayList();
                  int $i$f$mapNotNullTo = 0;
                  Iterable $this$forEach$iv$iv$iv = var37;
                  index = 0;

                  for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                     Object element$iv$iv = element$iv$iv$iv;
                     int var66/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                     String p0 = (String)element$iv$iv;
                     int var25/* $VF was: $i$a$-mapNotNull-DesktopLyricsClient$lookup$sharedAsked$1 */ = 0;
                     var83 = DesktopPlayerHostKt.lyricsSourceNamed(p0);
                     if (var83 != null) {
                        Object it$iv$iv = var83;
                        int var27/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                        destination$iv$iv.add(it$iv$iv);
                     }
                  }

                  sharedAsked = (List)destination$iv$iv;
                  var83 = song.getVideoId();
                  String var10002 = song.getTitle();
                  String var10003 = song.getArtist();
                  String var10004 = only;
                  if (only == null) {
                     var10004 = "";
                  }

                  cacheKey = var83 + "|" + durationMs + "|" + var10002 + "|" + var10003 + "|" + var10004;
                  if (!force) {
                     synchronized (cache) {
                        int var44/* $VF was: $i$a$-synchronized-DesktopLyricsClient$lookup$2 */ = 0;
                        DesktopLyricsClient.Cached var45 = (DesktopLyricsClient.Cached)cache.get((Object)cacheKey);
                        var83 = var45;
                     }

                     DesktopLyricsClient.Cached var36 = (DesktopLyricsClient.Cached)var83;
                     if (var36 != null) {
                        DesktopLyricsClient.Cached var42 = var36;
                        DesktopLyricsClient.Cached it = var42;
                        beat = 0;
                        DesktopLyricsClient.Cached var38 = System.currentTimeMillis() - it.getCreatedAt() < 43200000L ? var42 : null;
                        if (var38 != null) {
                           DesktopLyricsClient.Cached itx = var38;
                           beat = 0;
                           return itx.getResult_d1pmJ48/* $VF was: getResult-d1pmJ48 */();
                        }
                     }
                  }

                  embedded = only == null ? (!force ? this.embedded(song) : null) : null;
                  if (embedded != null) {
                     var83 = (LyricsRepository)Result.constructor_impl/* $VF was: constructor-impl */(new DesktopLyrics("Downloaded", embedded));
                     break label243;
                  }

                  if (sharedAsked.isEmpty()) {
                     var83 = null;
                  } else {
                     var83 = LyricsRepository.INSTANCE;
                     String var10001 = song.getVideoId();
                     var10002 = song.getTitle();
                     var10003 = song.getArtist();
                     String var10005 = song.getAlbumName();
                     Set var10006 = CollectionsKt.toSet(sharedAsked);
                     boolean var10008 = persistence.boolean("prioritize_syllable_lyrics", false);
                     Function2 var10012 = DesktopLyricsClient::lookup_bMdYcbs$lambda$4;
                     $continuation.L$0 = song;
                     $continuation.L$1 = SpillingKt.nullOutSpilledVariable(only);
                     $continuation.L$2 = SpillingKt.nullOutSpilledVariable(onSourceStarted);
                     $continuation.L$3 = onSourceResult;
                     $continuation.L$4 = SpillingKt.nullOutSpilledVariable(persistence);
                     $continuation.L$5 = SpillingKt.nullOutSpilledVariable(configured);
                     $continuation.L$6 = asked;
                     $continuation.L$7 = SpillingKt.nullOutSpilledVariable(sharedAsked);
                     $continuation.L$8 = cacheKey;
                     $continuation.L$9 = SpillingKt.nullOutSpilledVariable(embedded);
                     $continuation.J$0 = durationMs;
                     $continuation.Z$0 = force;
                     $continuation.label = 1;
                     Object var77 = LyricsRepository.lyrics$default(
                        var83,
                        var10001,
                        var10002,
                        var10003,
                        durationMs,
                        var10005,
                        var10006,
                        sharedAsked,
                        var10008,
                        null,
                        force,
                        onSourceStarted,
                        var10012,
                        null,
                        $continuation,
                        4352,
                        null
                     );
                     if (var77 == var30) {
                        return var30;
                     }

                     var83 = (com.music.bitchord.data.lyrics.LyricsRepository.Result)var77;
                  }
                  break;
               case 1:
                  force = $continuation.Z$0;
                  durationMs = $continuation.J$0;
                  embedded = (List)$continuation.L$9;
                  cacheKey = (String)$continuation.L$8;
                  sharedAsked = (List)$continuation.L$7;
                  asked = (List)$continuation.L$6;
                  configured = (List)$continuation.L$5;
                  persistence = (DesktopPersistence)$continuation.L$4;
                  onSourceResult = (Function2)$continuation.L$3;
                  onSourceStarted = (Function1)$continuation.L$2;
                  only = (String)$continuation.L$1;
                  song = (Song)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var83 = (com.music.bitchord.data.lyrics.LyricsRepository.Result)$result;
                  break;
               case 2:
                  var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */ = $continuation.I$2;
                  index = $continuation.I$1;
                  beat = $continuation.I$0;
                  force = $continuation.Z$0;
                  durationMs = $continuation.J$0;
                  String name = (String)$continuation.L$12;
                  answer = (DesktopLyrics)$continuation.L$11;
                  found = (com.music.bitchord.data.lyrics.LyricsRepository.Result)$continuation.L$10;
                  embedded = (List)$continuation.L$9;
                  cacheKey = (String)$continuation.L$8;
                  sharedAsked = (List)$continuation.L$7;
                  asked = (List)$continuation.L$6;
                  configured = (List)$continuation.L$5;
                  persistence = (DesktopPersistence)$continuation.L$4;
                  onSourceResult = (Function2)$continuation.L$3;
                  onSourceStarted = (Function1)$continuation.L$2;
                  only = (String)$continuation.L$1;
                  song = (Song)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  List it = (List)$result;
                  if (onSourceResult != null) {
                     onSourceResult.invoke(name, Boxing.boxBoolean(it != null));
                  }

                  DesktopLyrics var23 = answer;
                  if (it != null) {
                     if (var23 != null) {
                        if (index < asked.indexOf(var23.getSource())) {
                           answer = new DesktopLyrics(name, it);
                           index++;
                        } else {
                           index++;
                        }
                     } else {
                        answer = new DesktopLyrics(name, it);
                        index++;
                     }
                  } else {
                     index++;
                  }
                  break label222;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            found = (com.music.bitchord.data.lyrics.LyricsRepository.Result)var83;
            DesktopLyrics var78;
            if (found != null) {
               com.music.bitchord.data.lyrics.LyricsRepository.Result it = found;
               var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */ = 0;
               var78 = new DesktopLyrics(it.getSource().getLabel(), it.getLines());
            } else {
               var78 = null;
            }

            label142: {
               answer = var78;
               if (answer != null) {
                  DesktopLyrics it = answer;
                  int var67/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$beat$1 */ = 0;
                  Integer var63 = Boxing.boxInt(asked.indexOf(it.getSource()));
                  var67/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$beat$1 */ = var63.intValue();
                  int var71/* $VF was: $i$a$-takeIf-DesktopLyricsClient$lookup$result$beat$2 */ = 0;
                  Integer var79 = var67/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$beat$1 */ >= 0 ? var63 : null;
                  if ((var67/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$beat$1 */ >= 0 ? var63 : null) != null) {
                     var80 = var79;
                     break label142;
                  }
               }

               var80 = asked.size();
            }

            beat = var80;
            if (force) {
               beat = asked.size();
            }

            index = 0;
            var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */ = beat;
         }

         while (index < var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */) {
            String name = (String)asked.get(index);
            if (DesktopExtraLyrics.INSTANCE.getNames$desktopApp().contains(name)) {
               DesktopExtraLyrics var81 = DesktopExtraLyrics.INSTANCE;
               String var85 = song.getTitle();
               String var87 = song.getArtist();
               String var88 = song.getAlbumName();
               $continuation.L$0 = song;
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(only);
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(onSourceStarted);
               $continuation.L$3 = onSourceResult;
               $continuation.L$4 = SpillingKt.nullOutSpilledVariable(persistence);
               $continuation.L$5 = SpillingKt.nullOutSpilledVariable(configured);
               $continuation.L$6 = asked;
               $continuation.L$7 = SpillingKt.nullOutSpilledVariable(sharedAsked);
               $continuation.L$8 = cacheKey;
               $continuation.L$9 = SpillingKt.nullOutSpilledVariable(embedded);
               $continuation.L$10 = SpillingKt.nullOutSpilledVariable(found);
               $continuation.L$11 = answer;
               $continuation.L$12 = name;
               $continuation.J$0 = durationMs;
               $continuation.Z$0 = force;
               $continuation.I$0 = beat;
               $continuation.I$1 = index;
               $continuation.I$2 = var20/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$answer$1 */;
               $continuation.label = 2;
               Object var82 = var81.lyrics(name, var85, var87, durationMs, var88, $continuation);
               if (var82 == var30) {
                  return var30;
               }

               List lines = (List)var82;
               if (onSourceResult != null) {
                  onSourceResult.invoke(name, Boxing.boxBoolean(lines != null));
               }

               DesktopLyrics held = answer;
               if (lines != null) {
                  if (held != null) {
                     if (index < asked.indexOf(held.getSource())) {
                        answer = new DesktopLyrics(name, lines);
                        index++;
                     } else {
                        index++;
                     }
                  } else {
                     answer = new DesktopLyrics(name, lines);
                     index++;
                  }
               } else {
                  index++;
               }
            } else {
               index++;
            }
         }

         if (answer != null) {
            DesktopLyrics it = answer;
            int var70/* $VF was: $i$a$-let-DesktopLyricsClient$lookup$result$1 */ = 0;
            var83 = (LyricsRepository)Result.constructor_impl/* $VF was: constructor-impl */(it);
         } else {
            var83 = (LyricsRepository)Result.constructor_impl/* $VF was: constructor-impl */(
               ResultKt.createFailure(new IllegalStateException("Lyrics unavailable"))
            );
         }
      }

      Object result = var83;
      synchronized (cache) {
         int var51/* $VF was: $i$a$-synchronized-DesktopLyricsClient$lookup$5 */ = 0;
         cache.put(cacheKey, new DesktopLyricsClient.Cached(System.currentTimeMillis(), result));
         Unit var52 = Unit.INSTANCE;
         return result;
      }
   }

   private final List<LyricLine> embedded(Song song) {
      Path var27;
      label88: {
         String var10000 = song.getLocalPath();
         if (var10000 != null) {
            String it = var10000;
            int var6/* $VF was: $i$a$-let-DesktopLyricsClient$embedded$path$1 */ = 0;
            DesktopLyricsClient $this$embedded_u24lambda_u240_u240 = INSTANCE;

            Object $i$f$any;
            try {
               int var9/* $VF was: $i$a$-runCatching-DesktopLyricsClient$embedded$path$1$1 */ = 0;
               $i$f$any = Result.constructor_impl/* $VF was: constructor-impl */(Paths.get(it));
            } catch (Throwable var14) {
               $i$f$any = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var14));
            }

            Object var17 = $i$f$any;
            var27 = (Path)(Result.isFailure_impl/* $VF was: isFailure-impl */(var17) ? null : var17);
            if (var27 != null) {
               break label88;
            }
         }

         String var28 = song.getLocalUri();
         if (var28 != null) {
            String it = var28;
            int var20/* $VF was: $i$a$-let-DesktopLyricsClient$embedded$path$2 */ = 0;
            DesktopLyricsClient $this$embedded_u24lambda_u241_u240 = INSTANCE;

            Object element$iv;
            try {
               int var11/* $VF was: $i$a$-runCatching-DesktopLyricsClient$embedded$path$2$1 */ = 0;
               element$iv = Result.constructor_impl/* $VF was: constructor-impl */(Paths.get(new URI(it)));
            } catch (Throwable var13) {
               element$iv = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
            }

            Object var23 = element$iv;
            var27 = (Path)(Result.isFailure_impl/* $VF was: isFailure-impl */(var23) ? null : var23);
         } else {
            var27 = null;
         }

         if (var27 == null) {
            return null;
         }
      }

      Path path = var27;
      String var29 = DesktopEmbeddedLyrics.INSTANCE.read(path);
      if (var29 == null) {
         return null;
      }

      String raw = var29;
      List var4 = LrcLib.INSTANCE.parseLrc(raw);
      List lines = var4;
      int var16/* $VF was: $i$a$-takeIf-DesktopLyricsClient$embedded$1 */ = 0;
      var $this$any$iv = lines;
      int $i$f$any = 0;
      boolean var30;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var30 = false;
      } else {
         for (Object element$iv : $this$any$iv) {
            LyricLine it = (LyricLine)element$iv;
            int var12/* $VF was: $i$a$-any-DesktopLyricsClient$embedded$1$1 */ = 0;
            if (!StringsKt.isBlank(it.getText())) {
               return (true ? var4 : null) != null ? BackgroundVocalsKt.withBackgroundVocals(true ? var4 : null) : null;
            }
         }

         var30 = false;
      }

      return (var30 ? var4 : null) != null ? BackgroundVocalsKt.withBackgroundVocals(var30 ? var4 : null) : null;
   }

   private static final Unit lookup_bMdYcbs$lambda$4(
      Function2 $onSourceResult, LyricsSource source, com.music.bitchord.data.lyrics.LyricsRepository.Result result
   ) {
      Intrinsics.checkNotNullParameter(source, "source");
      if ($onSourceResult != null) {
         $onSourceResult.invoke(source.getLabel(), result != null);
      }

      return Unit.INSTANCE;
   }

   static {
      DesktopLyricsClient $this$sources_u24lambda_u240 = INSTANCE;
      int var1/* $VF was: $i$a$-run-DesktopLyricsClient$sources$1 */ = 0;
      Iterable $this$map$iv = LyricsSource.Companion.getOffered();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         LyricsSource var9 = (LyricsSource)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int var11/* $VF was: $i$a$-map-DesktopLyricsClient$sources$1$out$1 */ = 0;
         var10.add(new DesktopLyricsClient.Source(var9.getLabel(), var9.getDetail(), var9.getWordSynced(), null, 8, null));
      }

      List out = CollectionsKt.toMutableList((Collection & List)destination$iv$iv);
      $this$map$iv = DesktopExtraLyrics.INSTANCE.getSources$desktopApp();
      $i$f$map = 0;

      for (Object element$iv : $this$map$iv) {
         DesktopLyricsClient.Source extra = (DesktopLyricsClient.Source)element$iv;
         int var25/* $VF was: $i$a$-forEach-DesktopLyricsClient$sources$1$1 */ = 0;
         String var10000 = extra.getAfter();
         int var29;
         if (var10000 == null) {
            var29 = -1;
         } else {
            String wanted = var10000;
            int var27/* $VF was: $i$a$-let-DesktopLyricsClient$sources$1$1$anchor$1 */ = 0;
            List $this$indexOfFirst$iv = out;
            int $i$f$indexOfFirst = 0;
            int index$iv = 0;
            Iterator var15 = $this$indexOfFirst$iv.iterator();

            while (true) {
               if (!var15.hasNext()) {
                  var29 = -1;
                  break;
               }

               Object item$iv = var15.next();
               DesktopLyricsClient.Source it = (DesktopLyricsClient.Source)item$iv;
               int var18/* $VF was: $i$a$-indexOfFirst-DesktopLyricsClient$sources$1$1$anchor$1$1 */ = 0;
               if (Intrinsics.areEqual(it.getName(), wanted)) {
                  var29 = index$iv;
                  break;
               }

               index$iv++;
            }
         }

         int anchor = var29;
         out.add(anchor + 1, extra);
      }

      sources = out;
      cache = new LinkedHashMap<String, DesktopLyricsClient.Cached>() {
         @Override
         protected boolean removeEldestEntry(Entry<String, DesktopLyricsClient.Cached> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            return this.size() > 300;
         }
      };
      $stable = 8;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopLyricsClient$Cached;",
            "",
            "createdAt",
            "",
            "result",
            "Lkotlin/Result;",
            "Lcom/music/bitchord/desktop/DesktopLyrics;",
            "<init>",
            "(JLjava/lang/Object;)V",
            "getCreatedAt",
            "()J",
            "getResult-d1pmJ48",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "desktopApp"
      }
   )
   private static final class Cached {
      private final long createdAt;
      @NotNull
      private final Object result;

      public Cached(long createdAt, @NotNull Object result) {
         this.createdAt = createdAt;
         this.result = result;
      }

      public final long getCreatedAt() {
         return this.createdAt;
      }

      @NotNull
      public final Object getResult_d1pmJ48/* $VF was: getResult-d1pmJ48 */() {
         return this.result;
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopLyricsClient$Source;",
            "",
            "name",
            "",
            "detail",
            "wordSynced",
            "",
            "after",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V",
            "getName",
            "()Ljava/lang/String;",
            "getDetail",
            "getWordSynced",
            "()Z",
            "getAfter",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 1)
   public static final class Source {
      @NotNull
      private final String name;
      @NotNull
      private final String detail;
      private final boolean wordSynced;
      @Nullable
      private final String after;
      public static final int $stable;

      public Source(@NotNull String name, @NotNull String detail, boolean wordSynced, @Nullable String after) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(detail, "detail");
         super();
         this.name = name;
         this.detail = detail;
         this.wordSynced = wordSynced;
         this.after = after;
      }

      @NotNull
      public final String getName() {
         return this.name;
      }

      @NotNull
      public final String getDetail() {
         return this.detail;
      }

      public final boolean getWordSynced() {
         return this.wordSynced;
      }

      @Nullable
      public final String getAfter() {
         return this.after;
      }

      @NotNull
      public final String component1() {
         return this.name;
      }

      @NotNull
      public final String component2() {
         return this.detail;
      }

      public final boolean component3() {
         return this.wordSynced;
      }

      @Nullable
      public final String component4() {
         return this.after;
      }

      @NotNull
      public final DesktopLyricsClient.Source copy(@NotNull String name, @NotNull String detail, boolean wordSynced, @Nullable String after) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(detail, "detail");
         return new DesktopLyricsClient.Source(name, detail, wordSynced, after);
      }

      @NotNull
      @Override
      public String toString() {
         return "Source(name=" + this.name + ", detail=" + this.detail + ", wordSynced=" + this.wordSynced + ", after=" + this.after + ")";
      }

      @Override
      public int hashCode() {
         int result = this.name.hashCode();
         result = result * 31 + this.detail.hashCode();
         result = result * 31 + Boolean.hashCode(this.wordSynced);
         return result * 31 + (this.after == null ? 0 : this.after.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopLyricsClient.Source var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.detail, var2.detail)) {
            return false;
         } else {
            return this.wordSynced != var2.wordSynced ? false : Intrinsics.areEqual(this.after, var2.after);
         }
      }
   }
}
