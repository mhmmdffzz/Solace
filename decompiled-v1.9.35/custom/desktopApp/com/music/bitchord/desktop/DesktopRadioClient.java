package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.ShelfItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0019R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioClient;",
         "",
         "<init>",
         "()V",
         "appleStations",
         "",
         "",
         "isStation",
         "",
         "item",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "station",
         "Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "keyOf",
         "playableStations",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "shelf",
         "resolveStream",
         "Lkotlin/Result;",
         "Lcom/music/bitchord/desktop/DesktopStream;",
         "resolveStream-IoAF18A",
         "(Lcom/music/bitchord/desktop/DesktopRadioStation;)Ljava/lang/Object;",
         "parseTuneResponse",
         "stationId",
         "body",
         "parseTuneResponse$desktopApp",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopRadioClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRadioClient.kt\ncom/music/bitchord/desktop/DesktopRadioClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,79:1\n777#2:80\n873#2,2:81\n1#3:83\n184#4,2:84\n*S KotlinDebug\n*F\n+ 1 DesktopRadioClient.kt\ncom/music/bitchord/desktop/DesktopRadioClient\n*L\n58#1:80\n58#1:81,2\n70#1:84,2\n*E\n"
)
public final class DesktopRadioClient {
   @NotNull
   public static final DesktopRadioClient INSTANCE = new DesktopRadioClient();
   @NotNull
   private static final Map<String, String> appleStations;
   public static final int $stable = 8;

   private DesktopRadioClient() {
   }

   public final boolean isStation(@NotNull ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      String var10000 = item.getBrowseId();
      return var10000 != null ? StringsKt.startsWith$default(var10000, "apple-radio:", false, 2, null) : false;
   }

   @Nullable
   public final DesktopRadioStation station(@NotNull ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      String var10000 = item.getBrowseId();
      if (var10000 == null) {
         return null;
      }

      String browseId = var10000;
      if (!StringsKt.startsWith$default(browseId, "apple-radio:", false, 2, null)) {
         return null;
      }

      String url = StringsKt.removePrefix(browseId, "apple-radio:");
      DesktopRadioClient id = this;

      DesktopRadioClient $this$station_u24lambda_u240;
      try {
         $this$station_u24lambda_u240 = id;
         int var7/* $VF was: $i$a$-runCatching-DesktopRadioClient$station$valid$1 */ = 0;
         URI uri = new URI(url);
         $this$station_u24lambda_u240 = (DesktopRadioClient)Result.constructor_impl/* $VF was: constructor-impl */(
            Intrinsics.areEqual(uri.getScheme(), "https")
               && Intrinsics.areEqual(uri.getHost(), "music.apple.com")
               && uri.getUserInfo() == null
               && uri.getPort() == -1
         );
      } catch (Throwable var9) {
         $this$station_u24lambda_u240 = (DesktopRadioClient)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
      }

      Object var10 = $this$station_u24lambda_u240;
      $this$station_u24lambda_u240 = false;
      boolean valid = (Boolean)(Result.isFailure_impl/* $VF was: isFailure-impl */(var10) ? $this$station_u24lambda_u240 : var10);
      if (!valid) {
         return null;
      }

      var10000 = new URI(url).getPath();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPath(...)");
      String idx = StringsKt.substringAfterLast$default(var10000, '/', null, 2, null);
      var10000 = appleStations.get(idx);
      if (var10000 == null) {
         return null;
      }

      String tuneId = var10000;
      return new DesktopRadioStation(idx, item.getTitle(), item.getThumbnailUrl(), "https://opml.radiotime.com/tune.ashx?id=" + tuneId + "&formats=hls", "hls");
   }

   @NotNull
   public final String keyOf(@NotNull ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      DesktopRadioStation var10000 = this.station(item);
      if (var10000 != null) {
         String var2 = var10000.getId();
         if (var2 != null) {
            return var2;
         }
      }

      String var3 = item.getBrowseId();
      if (var3 == null) {
         var3 = "";
      }

      return var3;
   }

   @Nullable
   public final HomeShelf playableStations(@NotNull HomeShelf shelf) {
      Intrinsics.checkNotNullParameter(shelf, "shelf");
      Iterable $this$filter$iv = shelf.getItems();
      Object var12 = null;
      HomeShelf var11 = shelf;
      int $i$f$filter = 0;
      Iterable var4 = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var4) {
         ShelfItem item = (ShelfItem)element$iv$iv;
         int var10/* $VF was: $i$a$-filter-DesktopRadioClient$playableStations$1 */ = 0;
         if (INSTANCE.station(item) != null && !DesktopRadioVisibility.INSTANCE.isHidden(INSTANCE.keyOf(item))) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List var13 = (List)destination$iv$iv;
      HomeShelf var14 = HomeShelf.copy$default(var11, (String)var12, var13, null, null, null, null, 0, 125, null);
      HomeShelf it = var14;
      int var16/* $VF was: $i$a$-takeIf-DesktopRadioClient$playableStations$2 */ = 0;
      return !it.getItems().isEmpty() ? var14 : null;
   }

   @NotNull
   public final Object resolveStream_IoAF18A/* $VF was: resolveStream-IoAF18A */(@NotNull DesktopRadioStation station) {
      Intrinsics.checkNotNullParameter(station, "station");
      DesktopRadioClient var2 = this;

      DesktopRadioClient $this$resolveStream_IoAF18A_u24lambda_u240;
      try {
         $this$resolveStream_IoAF18A_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopRadioClient$resolveStream$1 */ = 0;
         String var10000 = appleStations.get(station.getId());
         if (var10000 == null) {
            throw new IllegalStateException("This station needs the Apple Music player".toString());
         }

         String tuneId = var10000;
         var10000 = DesktopCanvasSourcesKt.canvasGet$default("https://opml.radiotime.com/tune.ashx?id=" + tuneId + "&formats=hls", null, 2, null);
         if (var10000 == null) {
            throw new IllegalStateException("Could not connect to the live station".toString());
         }

         String body = var10000;
         $this$resolveStream_IoAF18A_u24lambda_u240 = (DesktopRadioClient)Result.constructor_impl/* $VF was: constructor-impl */(
            new DesktopStream(
               $this$resolveStream_IoAF18A_u24lambda_u240.parseTuneResponse$desktopApp(station.getId(), body),
               null,
               null,
               null,
               false,
               "hls",
               null,
               false,
               222,
               null
            )
         );
      } catch (Throwable var7) {
         $this$resolveStream_IoAF18A_u24lambda_u240 = (DesktopRadioClient)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      return $this$resolveStream_IoAF18A_u24lambda_u240;
   }

   @NotNull
   public final String parseTuneResponse$desktopApp(@NotNull String stationId, @NotNull String body) {
      Intrinsics.checkNotNullParameter(stationId, "stationId");
      Intrinsics.checkNotNullParameter(body, "body");
      String expectedPath = "/3p-tune-in/tune_in/" + StringsKt.removePrefix(stationId, "ra.") + "-ts/index-ts.m3u8";
      Sequence $this$firstOrNull$iv = SequencesKt.map(StringsKt.lineSequence(body), <unrepresentable>.INSTANCE);
      int $i$f$firstOrNull = 0;
      Iterator var6 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var6.hasNext()) {
            Object element$iv = var6.next();
            String line = (String)element$iv;
            int var9/* $VF was: $i$a$-firstOrNull-DesktopRadioClient$parseTuneResponse$2 */ = 0;
            DesktopRadioClient $this$parseTuneResponse_u24lambda_u240_u240 = INSTANCE;

            Object $this$parseTuneResponse_u24lambda_u240_u240x;
            try {
               int var12/* $VF was: $i$a$-runCatching-DesktopRadioClient$parseTuneResponse$2$1 */ = 0;
               URI uri = new URI(line);
               $this$parseTuneResponse_u24lambda_u240_u240x = (Boolean)Result.constructor_impl/* $VF was: constructor-impl */(
                  Intrinsics.areEqual(uri.getScheme(), "https")
                     && Intrinsics.areEqual(uri.getHost(), "itsliveradio.apple.com")
                     && uri.getUserInfo() == null
                     && uri.getPort() == -1
                     && Intrinsics.areEqual(uri.getPath(), expectedPath)
               );
            } catch (Throwable var14) {
               $this$parseTuneResponse_u24lambda_u240_u240x = (Boolean)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var14));
            }

            Object var15 = $this$parseTuneResponse_u24lambda_u240_u240x;
            $this$parseTuneResponse_u24lambda_u240_u240x = false;
            if (!(Boolean)(Result.isFailure_impl/* $VF was: isFailure-impl */(var15) ? $this$parseTuneResponse_u24lambda_u240_u240x : var15)) {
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
         throw new IllegalStateException("No public Apple radio stream is currently available".toString());
      } else {
         return var10000;
      }
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to("ra.978194965", "s345732"),
         TuplesKt.to("ra.1498155548", "s345724"),
         TuplesKt.to("ra.1498157166", "s345725"),
         TuplesKt.to("ra.1740613864", "s345727"),
         TuplesKt.to("ra.1740613859", "s345726"),
         TuplesKt.to("ra.1740614260", "s345733")
      };
      appleStations = MapsKt.mapOf(var0);
   }
}
