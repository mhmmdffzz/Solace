package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopCommunityCanvas;",
         "",
         "<init>",
         "()V",
         "MANIFEST",
         "",
         "TTL_MS",
         "",
         "entries",
         "",
         "Lcom/music/bitchord/desktop/DesktopCommunityCanvas$Entry;",
         "fetchedAtMs",
         "search",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "title",
         "artist",
         "album",
         "searchAlbum",
         "manifest",
         "Entry",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopCommunityCanvas\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,720:1\n1#2:721\n1#2:737\n296#3,2:722\n296#3,2:724\n1795#3,10:726\n2068#3:736\n2069#3:738\n1805#3:739\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopCommunityCanvas\n*L\n705#1:737\n667#1:722,2\n685#1:724,2\n705#1:726,10\n705#1:736\n705#1:738\n705#1:739\n*E\n"
)
public final class DesktopCommunityCanvas {
   @NotNull
   public static final DesktopCommunityCanvas INSTANCE = new DesktopCommunityCanvas();
   @NotNull
   private static final String MANIFEST = "https://vivimusicanvas.mkmdevilmi.workers.dev/canvas.json";
   private static final long TTL_MS = 1800000L;
   @NotNull
   private static volatile List<DesktopCommunityCanvas.Entry> entries = CollectionsKt.emptyList();
   private static volatile long fetchedAtMs;
   public static final int $stable = 8;

   private DesktopCommunityCanvas() {
   }

   @Nullable
   public final DesktopCanvasArtwork search(@NotNull String title, @NotNull String artist, @Nullable String album) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      var wantTitle = this.manifest();
      if (wantTitle.isEmpty()) {
         int var34/* $VF was: $i$a$-ifEmpty-DesktopCommunityCanvas$search$index$1 */ = 0;
         return null;
      }

      List index = (List)wantTitle;
      String wantTitlex = DesktopCanvasSourcesKt.normalizeForCanvasMatch(title);
      String wantArtist = DesktopCanvasSourcesKt.normalizeForCanvasMatch(artist);
      String wantAlbum = album != null ? DesktopCanvasSourcesKt.normalizeForCanvasMatch(album) : null;
      Iterable $this$firstOrNull$iv = index;
      int $i$f$firstOrNull = 0;
      Iterator var12 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var12.hasNext()) {
            Object element$iv;
            label79: {
               label78: {
                  element$iv = var12.next();
                  DesktopCommunityCanvas.Entry entry = (DesktopCommunityCanvas.Entry)element$iv;
                  int var15/* $VF was: $i$a$-firstOrNull-DesktopCommunityCanvas$search$hit$1 */ = 0;
                  String song = DesktopCanvasSourcesKt.normalizeForCanvasMatch(entry.getSong());
                  String credited = DesktopCanvasSourcesKt.normalizeForCanvasMatch(entry.getArtist());
                  String listed = DesktopCanvasSourcesKt.normalizeForCanvasMatch(entry.getAlbum());
                  if (!StringsKt.isBlank(song)
                     && (StringsKt.contains$default(wantTitlex, song, false, 2, null) || StringsKt.contains$default(song, wantTitlex, false, 2, null))
                     && !StringsKt.isBlank(credited)
                     && (StringsKt.contains$default(wantArtist, credited, false, 2, null) || StringsKt.contains$default(credited, wantArtist, false, 2, null))) {
                     if (StringsKt.isBlank(listed)) {
                        break label78;
                     }

                     CharSequence var19 = wantAlbum;
                     if (var19 == null || StringsKt.isBlank(var19) || Intrinsics.areEqual(listed, wantAlbum)) {
                        break label78;
                     }
                  }

                  var36 = false;
                  break label79;
               }

               var36 = true;
            }

            if (!var36) {
               continue;
            }

            var10000 = (DesktopCommunityCanvas.Entry)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 == null) {
         return null;
      }

      DesktopCommunityCanvas.Entry hit = var10000;
      String var38 = hit.getUrl();
      Object var10001 = null;
      String var10002 = hit.getSong();
      String var10003 = hit.getArtist();
      CharSequence var9 = hit.getAlbum();
      CharSequence var10004;
      if (StringsKt.isBlank(var9)) {
         String var23 = var10003;
         String var22 = var10002;
         Object var21 = null;
         String var20 = var38;
         int var35/* $VF was: $i$a$-ifBlank-DesktopCommunityCanvas$search$1 */ = 0;
         Object var24 = null;
         var38 = var20;
         var10001 = var21;
         var10002 = var22;
         var10003 = var23;
         var10004 = (String)var24;
      } else {
         var10004 = var9;
      }

      var10004 = var10004;
      Object var25 = null;
      byte var26 = 32;
      Object var27 = null;
      String var28 = var10004;
      String var29 = var10003;
      String var30 = var10002;
      Object var31 = var10001;
      String var32 = var38;
      return new DesktopCanvasArtwork(var32, (String)var31, var30, var29, var28, (DesktopCanvasSource)var27, var26, (DefaultConstructorMarker)var25);
   }

   @Nullable
   public final DesktopCanvasArtwork searchAlbum(@NotNull String album, @NotNull String artist) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(artist, "artist");
      var wantAlbum = this.manifest();
      if (wantAlbum.isEmpty()) {
         int var16/* $VF was: $i$a$-ifEmpty-DesktopCommunityCanvas$searchAlbum$index$1 */ = 0;
         return null;
      }

      List index = (List)wantAlbum;
      String wantAlbumx = DesktopCanvasSourcesKt.normalizeForCanvasMatch(album);
      String wantArtist = DesktopCanvasSourcesKt.normalizeForCanvasMatch(artist);
      if (StringsKt.isBlank(wantAlbumx)) {
         return null;
      }

      Iterable $this$firstOrNull$iv = index;
      int $i$f$firstOrNull = 0;
      Iterator var9 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (!var9.hasNext()) {
            var10000 = null;
            break;
         }

         Object element$iv = var9.next();
         DesktopCommunityCanvas.Entry entry = (DesktopCommunityCanvas.Entry)element$iv;
         int var12/* $VF was: $i$a$-firstOrNull-DesktopCommunityCanvas$searchAlbum$hit$1 */ = 0;
         String listed = DesktopCanvasSourcesKt.normalizeForCanvasMatch(entry.getAlbum());
         String credited = DesktopCanvasSourcesKt.normalizeForCanvasMatch(entry.getArtist());
         if (Intrinsics.areEqual(listed, wantAlbumx)
            && !StringsKt.isBlank(credited)
            && (StringsKt.contains$default(wantArtist, credited, false, 2, null) || StringsKt.contains$default(credited, wantArtist, false, 2, null))) {
            var10000 = (DesktopCommunityCanvas.Entry)element$iv;
            break;
         }
      }

      var10000 = var10000;
      if (var10000 == null) {
         return null;
      }

      DesktopCommunityCanvas.Entry hit = var10000;
      return new DesktopCanvasArtwork(hit.getUrl(), null, hit.getAlbum(), hit.getArtist(), hit.getAlbum(), null, 32, null);
   }

   private final synchronized List<DesktopCommunityCanvas.Entry> manifest() {
      long now = System.currentTimeMillis();
      if (!entries.isEmpty() && now - fetchedAtMs < 1800000L) {
         return entries;
      }

      String body = DesktopCanvasSourcesKt.canvasGet$default("https://vivimusicanvas.mkmdevilmi.workers.dev/canvas.json", null, 2, null);
      if (body == null) {
         fetchedAtMs = now;
         return entries;
      }

      DesktopCommunityCanvas var5 = this;

      DesktopCommunityCanvas $this$manifest_u24lambda_u240;
      try {
         Iterable var35;
         label79: {
            $this$manifest_u24lambda_u240 = var5;
            int var7/* $VF was: $i$a$-runCatching-DesktopCommunityCanvas$manifest$parsed$1 */ = 0;
            JsonObject var10000 = DesktopCanvasSourcesKt.access$parse(body);
            if (var10000 != null) {
               JsonElement var33 = (JsonElement)var10000.get((Object)"items");
               if (var33 != null) {
                  var35 = JsonElementKt.getJsonArray(var33);
                  if (var35 != null) {
                     Iterable $this$mapNotNull$iv = var35;
                     int $i$f$mapNotNull = 0;
                     Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                     var destination$iv$iv = new ArrayList();
                     int $i$f$mapNotNullTo = 0;
                     Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                     int $i$f$forEach = 0;

                     for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                        Object element$iv$iv = element$iv$iv$iv;
                        int var18/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                        JsonElement item = (JsonElement)element$iv$iv;
                        int var20/* $VF was: $i$a$-mapNotNull-DesktopCommunityCanvas$manifest$parsed$1$1 */ = 0;
                        JsonObject value = JsonElementKt.getJsonObject(item);
                        String var36 = DesktopCanvasSourcesKt.access$text(value, "song");
                        DesktopCommunityCanvas.Entry var37;
                        if (var36 == null) {
                           var37 = null;
                        } else {
                           String var10001 = DesktopCanvasSourcesKt.access$text(value, "artist");
                           if (var10001 == null) {
                              Object var22 = null;
                              var37 = (DesktopCommunityCanvas.Entry)var22;
                           } else {
                              String var10002 = DesktopCanvasSourcesKt.access$text(value, "album");
                              if (var10002 == null) {
                                 var10002 = "";
                              }

                              String var10003 = DesktopCanvasSourcesKt.access$text(value, "url");
                              if (var10003 == null) {
                                 Object var32 = null;
                                 var37 = (DesktopCommunityCanvas.Entry)var32;
                              } else {
                                 String var25 = var10003;
                                 String var26 = var10002;
                                 String var27 = var10001;
                                 String var28 = var36;
                                 var37 = new DesktopCommunityCanvas.Entry(var28, var27, var26, var25);
                              }
                           }
                        }

                        if (var37 != null) {
                           Object it$iv$iv = var37;
                           int var24/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                           destination$iv$iv.add(it$iv$iv);
                        }
                     }

                     var35 = (List)destination$iv$iv;
                     break label79;
                  }
               }
            }

            var35 = null;
         }

         $this$manifest_u24lambda_u240 = (DesktopCommunityCanvas)Result.constructor_impl/* $VF was: constructor-impl */(var35);
      } catch (Throwable var29) {
         $this$manifest_u24lambda_u240 = (DesktopCommunityCanvas)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var29));
      }

      Object var30 = $this$manifest_u24lambda_u240;
      List var38 = (List)(Result.isFailure_impl/* $VF was: isFailure-impl */(var30) ? null : var30);
      if (var38 == null) {
         var38 = CollectionsKt.emptyList();
      }

      List parsed = var38;
      if (!parsed.isEmpty()) {
         entries = parsed;
      }

      fetchedAtMs = now;
      return entries;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopCommunityCanvas$Entry;",
            "",
            "song",
            "",
            "artist",
            "album",
            "url",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
            "getSong",
            "()Ljava/lang/String;",
            "getArtist",
            "getAlbum",
            "getUrl",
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
   private static final class Entry {
      @NotNull
      private final String song;
      @NotNull
      private final String artist;
      @NotNull
      private final String album;
      @NotNull
      private final String url;

      public Entry(@NotNull String song, @NotNull String artist, @NotNull String album, @NotNull String url) {
         Intrinsics.checkNotNullParameter(song, "song");
         Intrinsics.checkNotNullParameter(artist, "artist");
         Intrinsics.checkNotNullParameter(album, "album");
         Intrinsics.checkNotNullParameter(url, "url");
         super();
         this.song = song;
         this.artist = artist;
         this.album = album;
         this.url = url;
      }

      @NotNull
      public final String getSong() {
         return this.song;
      }

      @NotNull
      public final String getArtist() {
         return this.artist;
      }

      @NotNull
      public final String getAlbum() {
         return this.album;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      @NotNull
      public final String component1() {
         return this.song;
      }

      @NotNull
      public final String component2() {
         return this.artist;
      }

      @NotNull
      public final String component3() {
         return this.album;
      }

      @NotNull
      public final String component4() {
         return this.url;
      }

      @NotNull
      public final DesktopCommunityCanvas.Entry copy(@NotNull String song, @NotNull String artist, @NotNull String album, @NotNull String url) {
         Intrinsics.checkNotNullParameter(song, "song");
         Intrinsics.checkNotNullParameter(artist, "artist");
         Intrinsics.checkNotNullParameter(album, "album");
         Intrinsics.checkNotNullParameter(url, "url");
         return new DesktopCommunityCanvas.Entry(song, artist, album, url);
      }

      @NotNull
      @Override
      public String toString() {
         return "Entry(song=" + this.song + ", artist=" + this.artist + ", album=" + this.album + ", url=" + this.url + ")";
      }

      @Override
      public int hashCode() {
         int result = this.song.hashCode();
         result = result * 31 + this.artist.hashCode();
         result = result * 31 + this.album.hashCode();
         return result * 31 + this.url.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopCommunityCanvas.Entry var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.song, var2.song)) {
            return false;
         } else if (!Intrinsics.areEqual(this.artist, var2.artist)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.album, var2.album) ? false : Intrinsics.areEqual(this.url, var2.url);
         }
      }
   }
}
