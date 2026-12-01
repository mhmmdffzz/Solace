package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopTidalCanvas;",
         "",
         "<init>",
         "()V",
         "SEARCH",
         "",
         "EMBED_TOKEN",
         "countryCode",
         "getCountryCode",
         "()Ljava/lang/String;",
         "countryCode$delegate",
         "Lkotlin/Lazy;",
         "search",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "title",
         "artist",
         "album",
         "searchAlbum",
         "request",
         "Lkotlinx/serialization/json/JsonObject;",
         "term",
         "types",
         "coverUrl",
         "id",
         "coverUrl$desktopApp",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopTidalCanvas\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,720:1\n1795#2,10:721\n2068#2:731\n2069#2:733\n1805#2:734\n1795#2,10:736\n2068#2:746\n2069#2:748\n1805#2:749\n1#3:732\n1#3:735\n1#3:747\n1#3:750\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopTidalCanvas\n*L\n576#1:721,10\n576#1:731\n576#1:733\n576#1:734\n600#1:736,10\n600#1:746\n600#1:748\n600#1:749\n576#1:732\n600#1:747\n*E\n"
)
public final class DesktopTidalCanvas {
   @NotNull
   public static final DesktopTidalCanvas INSTANCE = new DesktopTidalCanvas();
   @NotNull
   private static final String SEARCH = "https://api.tidal.com/v1/search";
   @NotNull
   private static final String EMBED_TOKEN = "vNVdglQOjFJJGG2U";
   @NotNull
   private static final Lazy countryCode$delegate = LazyKt.lazy(DesktopTidalCanvas::countryCode_delegate$lambda$0);
   public static final int $stable = 8;

   private DesktopTidalCanvas() {
   }

   private final String getCountryCode() {
      Lazy var1 = countryCode$delegate;
      return (String)var1.getValue();
   }

   @Nullable
   public final DesktopCanvasArtwork search(@NotNull String title, @NotNull String artist, @Nullable String album) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      CharSequence items = album;
      String term = items == null || StringsKt.isBlank(items) ? artist + " " + title : album + " " + artist + " " + title;
      JsonObject var10000 = this.request(term, "TRACKS");
      if (var10000 != null) {
         JsonObject var47 = (JsonElement)var10000.get((Object)"tracks");
         if (var47 != null) {
            var47 = JsonElementKt.getJsonObject(var47);
            if (var47 != null) {
               var47 = (JsonElement)var47.get((Object)"items");
               if (var47 != null) {
                  var47 = JsonElementKt.getJsonArray(var47);
                  if (var47 != null) {
                     for (JsonElement item : var47) {
                        var47 = item instanceof JsonObject ? (JsonObject)item : null;
                        if ((item instanceof JsonObject ? (JsonObject)item : null) != null) {
                           JsonObject track = var47;
                           String var52 = DesktopCanvasSourcesKt.access$text(track, "title");
                           if (var52 != null) {
                              String trackTitle;
                              label82: {
                                 trackTitle = var52;
                                 JsonElement albumObj = (JsonElement)track.get((Object)"artists");
                                 if (albumObj != null) {
                                    JsonArray videoUrl = JsonElementKt.getJsonArray(albumObj);
                                    if (videoUrl != null) {
                                       Iterable $this$mapNotNull$iv = videoUrl;
                                       int $i$f$mapNotNull = 0;
                                       Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                                       var destination$iv$iv = new ArrayList();
                                       int $i$f$mapNotNullTo = 0;
                                       Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                       int $i$f$forEach = 0;

                                       for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                                          Object element$iv$iv = element$iv$iv$iv;
                                          int var23/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                                          JsonElement it = (JsonElement)element$iv$iv;
                                          int var25/* $VF was: $i$a$-mapNotNull-DesktopTidalCanvas$search$artists$1 */ = 0;
                                          String var54 = DesktopCanvasSourcesKt.access$text(JsonElementKt.getJsonObject(it), "name");
                                          if (var54 != null) {
                                             Object it$iv$iv = var54;
                                             int var27/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                             destination$iv$iv.add(it$iv$iv);
                                          }
                                       }

                                       var53 = (List)destination$iv$iv;
                                       break label82;
                                    }
                                 }

                                 var53 = null;
                              }

                              if (var53 == null) {
                                 var53 = CollectionsKt.emptyList();
                              }

                              List artists = var53;
                              if (DesktopCanvasSourcesKt.canvasMatches(trackTitle, artists, title, artist)) {
                                 var47 = (JsonElement)track.get((Object)"album");
                                 JsonObject albumObj = var47 != null ? JsonElementKt.getJsonObject(var47) : null;
                                 if (albumObj != null) {
                                    String var56 = DesktopCanvasSourcesKt.access$text(albumObj, "videoCover");
                                    if (var56 != null) {
                                       String p0 = var56;
                                       int var46/* $VF was: $i$a$-let-DesktopTidalCanvas$search$videoUrl$1 */ = 0;
                                       String var57 = this.coverUrl$desktopApp(p0);
                                       if (var57 != null) {
                                          String videoUrl = var57;
                                          String var58 = videoUrl;
                                          Object var10001 = null;
                                          String var10002 = trackTitle;
                                          CharSequence var43 = CollectionsKt.joinToString$default(artists, ", ", null, null, 0, null, null, 62, null);
                                          CharSequence var10003;
                                          if (StringsKt.isBlank(var43)) {
                                             String var30 = trackTitle;
                                             Object var29 = null;
                                             String var28 = videoUrl;
                                             int var44/* $VF was: $i$a$-ifBlank-DesktopTidalCanvas$search$1 */ = 0;
                                             Object var31 = null;
                                             var58 = var28;
                                             var10001 = var29;
                                             var10002 = var30;
                                             var10003 = (String)var31;
                                          } else {
                                             var10003 = var43;
                                          }

                                          var10003 = var10003;
                                          String var10004 = DesktopCanvasSourcesKt.access$text(albumObj, "title");
                                          Object var32 = null;
                                          byte var33 = 34;
                                          Object var34 = null;
                                          String var35 = var10004;
                                          String var36 = var10003;
                                          String var37 = var10002;
                                          Object var38 = var10001;
                                          String var39 = var58;
                                          return new DesktopCanvasArtwork(
                                             var39, (String)var38, var37, var36, var35, (DesktopCanvasSource)var34, var33, (DefaultConstructorMarker)var32
                                          );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     return null;
                  }
               }
            }
         }
      }

      return null;
   }

   @Nullable
   public final DesktopCanvasArtwork searchAlbum(@NotNull String album, @NotNull String artist) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(artist, "artist");
      JsonObject var10000 = this.request(album + " " + artist, "ALBUMS");
      if (var10000 != null) {
         JsonArray var43 = (JsonElement)var10000.get((Object)"albums");
         if (var43 != null) {
            var43 = JsonElementKt.getJsonObject(var43);
            if (var43 != null) {
               var43 = (JsonElement)var43.get((Object)"items");
               if (var43 != null) {
                  var43 = JsonElementKt.getJsonArray(var43);
                  if (var43 != null) {
                     for (JsonElement item : var43) {
                        JsonObject var47 = item instanceof JsonObject ? (JsonObject)item : null;
                        if ((item instanceof JsonObject ? (JsonObject)item : null) != null) {
                           JsonObject record = var47;
                           String var48 = DesktopCanvasSourcesKt.access$text(record, "title");
                           if (var48 != null) {
                              String recordTitle;
                              label67: {
                                 recordTitle = var48;
                                 JsonElement videoUrl = (JsonElement)record.get((Object)"artists");
                                 if (videoUrl != null) {
                                    JsonArray var10 = JsonElementKt.getJsonArray(videoUrl);
                                    if (var10 != null) {
                                       Iterable var11 = var10;
                                       int $i$f$mapNotNull = 0;
                                       Iterable p0 = var11;
                                       var destination$iv$iv = new ArrayList();
                                       int $i$f$mapNotNullTo = 0;
                                       Iterable $this$forEach$iv$iv$iv = p0;
                                       int $i$f$forEach = 0;

                                       for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                                          Object element$iv$iv = element$iv$iv$iv;
                                          int var21/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                                          JsonElement it = (JsonElement)element$iv$iv;
                                          int var23/* $VF was: $i$a$-mapNotNull-DesktopTidalCanvas$searchAlbum$artists$1 */ = 0;
                                          String var50 = DesktopCanvasSourcesKt.access$text(JsonElementKt.getJsonObject(it), "name");
                                          if (var50 != null) {
                                             Object it$iv$iv = var50;
                                             int var25/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                             destination$iv$iv.add(it$iv$iv);
                                          }
                                       }

                                       var49 = (List)destination$iv$iv;
                                       break label67;
                                    }
                                 }

                                 var49 = null;
                              }

                              if (var49 == null) {
                                 var49 = CollectionsKt.emptyList();
                              }

                              List artists = var49;
                              if (DesktopCanvasSourcesKt.canvasMatches(recordTitle, artists, album, artist)) {
                                 String var51 = DesktopCanvasSourcesKt.access$text(record, "videoCover");
                                 if (var51 != null) {
                                    String p0 = var51;
                                    int var42/* $VF was: $i$a$-let-DesktopTidalCanvas$searchAlbum$videoUrl$1 */ = 0;
                                    String var52 = this.coverUrl$desktopApp(p0);
                                    if (var52 != null) {
                                       String videoUrl = var52;
                                       String var53 = videoUrl;
                                       Object var10001 = null;
                                       String var10002 = recordTitle;
                                       CharSequence var39 = CollectionsKt.joinToString$default(artists, ", ", null, null, 0, null, null, 62, null);
                                       CharSequence var10003;
                                       if (StringsKt.isBlank(var39)) {
                                          String var28 = recordTitle;
                                          Object var27 = null;
                                          String var26 = videoUrl;
                                          int var40/* $VF was: $i$a$-ifBlank-DesktopTidalCanvas$searchAlbum$1 */ = 0;
                                          Object var29 = null;
                                          var53 = var26;
                                          var10001 = var27;
                                          var10002 = var28;
                                          var10003 = (String)var29;
                                       } else {
                                          var10003 = var39;
                                       }

                                       var10003 = var10003;
                                       Object var30 = null;
                                       byte var31 = 34;
                                       Object var32 = null;
                                       String var33 = recordTitle;
                                       String var34 = var10003;
                                       String var35 = var10002;
                                       Object var36 = var10001;
                                       String var37 = var53;
                                       return new DesktopCanvasArtwork(
                                          var37, (String)var36, var35, var34, var33, (DesktopCanvasSource)var32, var31, (DefaultConstructorMarker)var30
                                       );
                                    }
                                 }
                              }
                           }
                        }
                     }

                     return null;
                  }
               }
            }
         }
      }

      return null;
   }

   private final JsonObject request(String term, String types) {
      Pair[] var3 = new Pair[]{
         TuplesKt.to("query", term), TuplesKt.to("limit", "10"), TuplesKt.to("types", types), TuplesKt.to("countryCode", this.getCountryCode())
      };
      return DesktopCanvasSourcesKt.access$parse(
         DesktopCanvasSourcesKt.canvasGet(
            DesktopCanvasSourcesKt.access$query("https://api.tidal.com/v1/search", CollectionsKt.listOf(var3)),
            MapsKt.mapOf(TuplesKt.to("X-Tidal-Token", "vNVdglQOjFJJGG2U"))
         )
      );
   }

   @Nullable
   public final String coverUrl$desktopApp(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      CharSequence var10000 = id;
      String[] var3 = new String[]{"-"};
      List parts = StringsKt.split$default(var10000, var3, false, 0, 6, null);
      return parts.size() != 5
         ? null
         : "https://resources.tidal.com/videos/" + CollectionsKt.joinToString$default(parts, "/", null, null, 0, null, null, 62, null) + "/1280x1280.mp4";
   }

   private static final String countryCode_delegate$lambda$0() {
      String var0 = Locale.getDefault().getCountry();
      String it = var0;
      int var2/* $VF was: $i$a$-takeIf-DesktopTidalCanvas$countryCode$2$1 */ = 0;
      String var10000 = it.length() == 2 ? var0 : null;
      if (var10000 != null) {
         it = var10000;
         Locale var4 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         var10000 = it.toUpperCase(var4);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         if (var10000 != null) {
            return var10000;
         }
      }

      return "US";
   }
}
