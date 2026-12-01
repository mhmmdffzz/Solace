package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery.Answer;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery.QueryHashes;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery.Answer.Failed;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery.Answer.Found;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery.Answer.NoCanvas;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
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
   d1 = "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u000267B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J,\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0015\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0005H\u0000¢\u0006\u0002\b%J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010)\u001a\u00020$H\u0000¢\u0006\u0002\b*J\u0012\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020$H\u0002J\u001c\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050-2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001a\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J*\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0018\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005030'H\u0002J\u0016\u00104\u001a\u0004\u0018\u00010\u0005*\u00020/2\u0006\u00105\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSpotifyCanvas;",
         "",
         "<init>",
         "()V",
         "SEARCH_URL",
         "",
         "ALBUM_TRACKS_URL",
         "CANVAS_URL",
         "SPOTIFY_APP_UA",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "CANVAS_URL_REGEX",
         "Lkotlin/text/Regex;",
         "http",
         "Ljava/net/http/HttpClient;",
         "search",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "title",
         "artist",
         "album",
         "searchAlbum",
         "searchTrack",
         "Lcom/music/bitchord/desktop/DesktopSpotifyCanvas$TrackHit;",
         "token",
         "firstTrackUri",
         "albumId",
         "queryHashes",
         "Lcom/music/bitchord/data/canvas/SpotifyCanvasQuery$QueryHashes;",
         "fetchCanvasUrl",
         "trackUri",
         "fetchCanvasViaPathfinder",
         "Lcom/music/bitchord/data/canvas/SpotifyCanvasQuery$Answer;",
         "isRetry",
         "",
         "fetchCanvasViaCanvaz",
         "encodeCanvasRequest",
         "",
         "encodeCanvasRequest$desktopApp",
         "decodeCanvasResponse",
         "",
         "Lcom/music/bitchord/desktop/DesktopSpotifyCanvas$CanvasHit;",
         "bytes",
         "decodeCanvasResponse$desktopApp",
         "decodeCanvas",
         "authHeaders",
         "",
         "get",
         "Lkotlinx/serialization/json/JsonObject;",
         "url",
         "base",
         "params",
         "Lkotlin/Pair;",
         "text",
         "key",
         "TrackHit",
         "CanvasHit",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSpotifyCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyCanvas\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,599:1\n1795#2,10:600\n2068#2:610\n2069#2:612\n1805#2:613\n1795#2,10:615\n2068#2:625\n2069#2:627\n1805#2:628\n296#2,2:634\n1#3:611\n1#3:614\n1#3:626\n1#3:629\n221#4,2:630\n221#4,2:632\n*S KotlinDebug\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyCanvas\n*L\n83#1:600,10\n83#1:610\n83#1:612\n83#1:613\n109#1:615,10\n109#1:625\n109#1:627\n109#1:628\n197#1:634,2\n83#1:611\n109#1:626\n157#1:630,2\n185#1:632,2\n*E\n"
)
public final class DesktopSpotifyCanvas {
   @NotNull
   public static final DesktopSpotifyCanvas INSTANCE = new DesktopSpotifyCanvas();
   @NotNull
   private static final String SEARCH_URL = "https://api.spotify.com/v1/search";
   @NotNull
   private static final String ALBUM_TRACKS_URL = "https://api.spotify.com/v1/albums";
   @NotNull
   private static final String CANVAS_URL = "https://spclient.wg.spotify.com/canvaz-cache/v0/canvases";
   @NotNull
   private static final String SPOTIFY_APP_UA = "Spotify/9.0.34.593 iOS/18.4 (iPhone15,3)";
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopSpotifyCanvas::json$lambda$0, 1, null);
   @NotNull
   private static final Regex CANVAS_URL_REGEX = new Regex("https://[^\"'\\s\\x00-\\x1F]+\\.cnvs\\.mp4");
   @NotNull
   private static final HttpClient http;
   @NotNull
   private static final QueryHashes queryHashes = new QueryHashes(DesktopSpotifyCanvas::queryHashes$lambda$0, null, 0, 6, null);
   public static final int $stable = 8;

   private DesktopSpotifyCanvas() {
   }

   @Nullable
   public final DesktopCanvasArtwork search(@NotNull String title, @NotNull String artist, @Nullable String album) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      String var10000 = DesktopSpotifyToken.INSTANCE.accessToken();
      if (var10000 == null) {
         return null;
      }

      String token = var10000;
      DesktopSpotifyCanvas.TrackHit var7 = this.searchTrack(title, artist, album, token);
      if (var7 == null) {
         return null;
      }

      DesktopSpotifyCanvas.TrackHit hit = var7;
      var10000 = this.fetchCanvasUrl(hit.getUri(), token);
      if (var10000 == null) {
         return null;
      }

      String canvasUrl = var10000;
      return new DesktopCanvasArtwork(canvasUrl, null, hit.getTitle(), hit.getArtist(), hit.getAlbum(), DesktopCanvasSource.SPOTIFY, 2, null);
   }

   @Nullable
   public final DesktopCanvasArtwork searchAlbum(@NotNull String album, @NotNull String artist) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(artist, "artist");
      String var10000 = DesktopSpotifyToken.INSTANCE.accessToken();
      if (var10000 == null) {
         return null;
      }

      String token = var10000;
      Pair[] item = new Pair[]{TuplesKt.to("q", album + " " + artist), TuplesKt.to("type", "album"), TuplesKt.to("limit", "10")};
      JsonObject var5 = this.get(this.url("https://api.spotify.com/v1/search", CollectionsKt.listOf(item)), token);
      if (var5 != null) {
         JsonElement var40 = (JsonElement)var5.get((Object)"albums");
         if (var40 != null) {
            JsonObject record = JsonElementKt.getJsonObject(var40);
            if (record != null) {
               JsonElement recordTitle = (JsonElement)record.get((Object)"items");
               if (recordTitle != null) {
                  JsonArray artists = JsonElementKt.getJsonArray(recordTitle);
                  if (artists != null) {
                     for (JsonElement itemx : artists) {
                        JsonObject var50 = itemx instanceof JsonObject ? (JsonObject)itemx : null;
                        if ((itemx instanceof JsonObject ? (JsonObject)itemx : null) != null) {
                           record = var50;
                           var10000 = this.text(record, "name");
                           if (var10000 != null) {
                              label75: {
                                 recordTitle = var10000;
                                 JsonElement albumId = (JsonElement)record.get((Object)"artists");
                                 if (albumId != null) {
                                    JsonArray trackUri = JsonElementKt.getJsonArray(albumId);
                                    if (trackUri != null) {
                                       Iterable canvasUrl = trackUri;
                                       int $i$f$mapNotNull = 0;
                                       Iterable var14 = canvasUrl;
                                       var destination$iv$iv = new ArrayList();
                                       int $i$f$mapNotNullTo = 0;
                                       Iterable $this$forEach$iv$iv$iv = var14;
                                       int $i$f$forEach = 0;

                                       for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                                          Object element$iv$iv = element$iv$iv$iv;
                                          int var22/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                                          JsonElement it = (JsonElement)element$iv$iv;
                                          int var24/* $VF was: $i$a$-mapNotNull-DesktopSpotifyCanvas$searchAlbum$artists$1 */ = 0;
                                          var10000 = INSTANCE.text(JsonElementKt.getJsonObject(it), "name");
                                          if (var10000 != null) {
                                             Object it$iv$iv = var10000;
                                             int var26/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                             destination$iv$iv.add(it$iv$iv);
                                          }
                                       }

                                       var52 = (List)destination$iv$iv;
                                       break label75;
                                    }
                                 }

                                 var52 = null;
                              }

                              if (var52 == null) {
                                 var52 = CollectionsKt.emptyList();
                              }

                              List artistsx = var52;
                              if (DesktopCanvasSourcesKt.canvasMatches(recordTitle, artistsx, album, artist)) {
                                 var10000 = this.text(record, "id");
                                 if (var10000 != null) {
                                    String albumId = var10000;
                                    var10000 = this.firstTrackUri(albumId, token);
                                    if (var10000 != null) {
                                       String trackUri = var10000;
                                       var10000 = this.fetchCanvasUrl(trackUri, token);
                                       if (var10000 != null) {
                                          String canvasUrl = var10000;
                                          var10000 = canvasUrl;
                                          Object var10001 = null;
                                          String var10002 = recordTitle;
                                          CharSequence var48 = CollectionsKt.joinToString$default(artistsx, ", ", null, null, 0, null, null, 62, null);
                                          CharSequence var10003;
                                          if (StringsKt.isBlank(var48)) {
                                             String var29 = recordTitle;
                                             Object var28 = null;
                                             String var27 = canvasUrl;
                                             int var49/* $VF was: $i$a$-ifBlank-DesktopSpotifyCanvas$searchAlbum$1 */ = 0;
                                             Object var30 = null;
                                             var10000 = var27;
                                             var10001 = var28;
                                             var10002 = var29;
                                             var10003 = (String)var30;
                                          } else {
                                             var10003 = var48;
                                          }

                                          var10003 = var10003;
                                          Object var31 = null;
                                          byte var32 = 2;
                                          DesktopCanvasSource var33 = DesktopCanvasSource.SPOTIFY;
                                          String var34 = recordTitle;
                                          String var35 = var10003;
                                          String var36 = var10002;
                                          Object var37 = var10001;
                                          String var38 = var10000;
                                          return new DesktopCanvasArtwork(
                                             var38, (String)var37, var36, var35, var34, var33, var32, (DefaultConstructorMarker)var31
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

   private final DesktopSpotifyCanvas.TrackHit searchTrack(String title, String artist, String album, String token) {
      String[] items = new String[]{title, artist, album};
      String query = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(items), " ", null, null, 0, null, null, 62, null);
      Pair[] item = new Pair[]{TuplesKt.to("q", query), TuplesKt.to("type", "track"), TuplesKt.to("limit", "10")};
      JsonObject var7 = this.get(this.url("https://api.spotify.com/v1/search", CollectionsKt.listOf(item)), token);
      if (var7 != null) {
         JsonElement var38 = (JsonElement)var7.get((Object)"tracks");
         if (var38 != null) {
            JsonObject track = JsonElementKt.getJsonObject(var38);
            if (track != null) {
               JsonElement trackTitle = (JsonElement)track.get((Object)"items");
               if (trackTitle != null) {
                  JsonArray artists = JsonElementKt.getJsonArray(trackTitle);
                  if (artists != null) {
                     for (JsonElement itemx : artists) {
                        JsonObject var10000 = itemx instanceof JsonObject ? (JsonObject)itemx : null;
                        if ((itemx instanceof JsonObject ? (JsonObject)itemx : null) != null) {
                           track = var10000;
                           String var46 = this.text(track, "name");
                           if (var46 != null) {
                              label75: {
                                 trackTitle = var46;
                                 JsonElement uri = (JsonElement)track.get((Object)"artists");
                                 if (uri != null) {
                                    JsonArray var13 = JsonElementKt.getJsonArray(uri);
                                    if (var13 != null) {
                                       Iterable var14 = var13;
                                       int $i$f$mapNotNull = 0;
                                       Iterable $this$mapNotNullTo$iv$iv = var14;
                                       var destination$iv$iv = new ArrayList();
                                       int $i$f$mapNotNullTo = 0;
                                       Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                       int $i$f$forEach = 0;

                                       for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                                          Object element$iv$iv = element$iv$iv$iv;
                                          int var24/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                                          JsonElement it = (JsonElement)element$iv$iv;
                                          int var26/* $VF was: $i$a$-mapNotNull-DesktopSpotifyCanvas$searchTrack$artists$1 */ = 0;
                                          String var48 = INSTANCE.text(JsonElementKt.getJsonObject(it), "name");
                                          if (var48 != null) {
                                             Object it$iv$iv = var48;
                                             int var28/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                             destination$iv$iv.add(it$iv$iv);
                                          }
                                       }

                                       var47 = (List)destination$iv$iv;
                                       break label75;
                                    }
                                 }

                                 var47 = null;
                              }

                              if (var47 == null) {
                                 var47 = CollectionsKt.emptyList();
                              }

                              List artistsx = var47;
                              if (DesktopCanvasSourcesKt.canvasMatches(trackTitle, artistsx, title, artist)) {
                                 String var49 = this.text(track, "uri");
                                 if (var49 != null) {
                                    String uri = var49;
                                    String var50 = uri;
                                    String var10001 = trackTitle;
                                    CharSequence var44 = CollectionsKt.joinToString$default(artistsx, ", ", null, null, 0, null, null, 62, null);
                                    CharSequence var10002;
                                    if (StringsKt.isBlank(var44)) {
                                       String var30 = trackTitle;
                                       String var29 = uri;
                                       int var45/* $VF was: $i$a$-ifBlank-DesktopSpotifyCanvas$searchTrack$1 */ = 0;
                                       String var31 = artist;
                                       var50 = var29;
                                       var10001 = var30;
                                       var10002 = var31;
                                    } else {
                                       var10002 = var44;
                                    }

                                    String var53;
                                    label54: {
                                       var10002 = var10002;
                                       JsonElement var10003 = (JsonElement)track.get((Object)"album");
                                       if (var10003 != null) {
                                          JsonObject var52 = JsonElementKt.getJsonObject(var10003);
                                          if (var52 != null) {
                                             var53 = this.text(var52, "name");
                                             break label54;
                                          }
                                       }

                                       var53 = null;
                                    }

                                    String var32 = var53;
                                    String var33 = var10002;
                                    String var34 = var10001;
                                    String var35 = var50;
                                    return new DesktopSpotifyCanvas.TrackHit(var35, var34, var33, var32);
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

   private final String firstTrackUri(String albumId, String token) {
      JsonObject var3 = this.get(this.url("https://api.spotify.com/v1/albums/" + albumId + "/tracks", CollectionsKt.listOf(TuplesKt.to("limit", "1"))), token);
      if (var3 != null) {
         JsonElement var4 = (JsonElement)var3.get((Object)"items");
         if (var4 != null) {
            JsonArray var5 = JsonElementKt.getJsonArray(var4);
            if (var5 != null) {
               JsonElement var6 = CollectionsKt.firstOrNull(var5);
               if (var6 != null) {
                  JsonObject var7 = JsonElementKt.getJsonObject(var6);
                  if (var7 != null) {
                     return this.text(var7, "uri");
                  }
               }
            }
         }
      }

      return null;
   }

   private final String fetchCanvasUrl(String trackUri, String token) {
      Answer answer = fetchCanvasViaPathfinder$default(this, trackUri, token, false, 4, null);
      String var10000;
      if (answer instanceof Found) {
         var10000 = ((Found)answer).getUrl();
      } else if (answer instanceof NoCanvas) {
         DesktopTrackLog.INSTANCE.log("canvas: Pathfinder has no playable canvas (" + ((NoCanvas)answer).getDetail() + "); trying canvaz-cache");
         var10000 = this.fetchCanvasViaCanvaz(trackUri, token);
      } else {
         if (!(answer instanceof Failed)) {
            throw new NoWhenBranchMatchedException();
         }

         DesktopTrackLog.INSTANCE.log("canvas: Spotify's canvas query failed (" + ((Failed)answer).getReason() + "); trying canvaz-cache");
         var10000 = this.fetchCanvasViaCanvaz(trackUri, token);
      }

      return var10000;
   }

   private final Answer fetchCanvasViaPathfinder(String trackUri, String token, boolean isRetry) {
      String hash = queryHashes.canvasHash(isRetry);
      DesktopSpotifyCanvas answer = this;

      DesktopSpotifyCanvas $this$fetchCanvasViaPathfinder_u24lambda_u240;
      try {
         $this$fetchCanvasViaPathfinder_u24lambda_u240 = answer;
         int var8/* $VF was: $i$a$-runCatching-DesktopSpotifyCanvas$fetchCanvasViaPathfinder$response$1 */ = 0;
         Builder builder = HttpRequest.newBuilder(URI.create("https://api-partner.spotify.com/pathfinder/v2/query"))
            .timeout(Duration.ofSeconds(15L))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .header("Accept-Language", "en")
            .header("App-platform", "WebPlayer")
            .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36");
         Map $this$forEach$iv = $this$fetchCanvasViaPathfinder_u24lambda_u240.authHeaders(token);
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var14 = element$iv;
            int var15/* $VF was: $i$a$-forEach-DesktopSpotifyCanvas$fetchCanvasViaPathfinder$response$1$1 */ = 0;
            String name = (String)var14.getKey();
            String value = (String)var14.getValue();
            builder.header(name, value);
         }

         $this$fetchCanvasViaPathfinder_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(
            http.send(builder.POST(BodyPublishers.ofString(SpotifyCanvasQuery.INSTANCE.requestBody(trackUri, hash))).build(), BodyHandlers.ofString())
         );
      } catch (Throwable var18) {
         $this$fetchCanvasViaPathfinder_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(
            ResultKt.createFailure(var18)
         );
      }

      Object var19 = $this$fetchCanvasViaPathfinder_u24lambda_u240;
      Throwable var10000 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var19);
      if (var10000 == null) {
         HttpResponse response = (HttpResponse)var19;
         int var20 = response.statusCode();
         if (200 <= var20 ? var20 >= 300 : true) {
            return new Failed("http " + response.statusCode(), false, 2, null);
         }

         SpotifyCanvasQuery var25 = SpotifyCanvasQuery.INSTANCE;
         Object var10001 = response.body();
         Intrinsics.checkNotNullExpressionValue(var10001, "body(...)");
         Answer answerx = var25.parse((String)var10001);
         return answerx instanceof Failed && ((Failed)answerx).getStaleHash() && !isRetry ? this.fetchCanvasViaPathfinder(trackUri, token, true) : answerx;
      } else {
         Throwable it = var10000;
         int var24/* $VF was: $i$a$-getOrElse-DesktopSpotifyCanvas$fetchCanvasViaPathfinder$response$2 */ = 0;
         return new Failed("request threw: " + it.getMessage(), false, 2, null);
      }
   }

   private final String fetchCanvasViaCanvaz(String trackUri, String token) {
      DesktopSpotifyCanvas var5 = this;

      DesktopSpotifyCanvas $this$fetchCanvasViaCanvaz_u24lambda_u240;
      try {
         $this$fetchCanvasViaCanvaz_u24lambda_u240 = var5;
         int var7/* $VF was: $i$a$-runCatching-DesktopSpotifyCanvas$fetchCanvasViaCanvaz$bytes$1 */ = 0;
         Builder builder = HttpRequest.newBuilder(URI.create("https://spclient.wg.spotify.com/canvaz-cache/v0/canvases"))
            .timeout(Duration.ofSeconds(15L))
            .header("Accept", "application/protobuf")
            .header("Content-Type", "application/protobuf")
            .header("Accept-Language", "en")
            .header("User-Agent", "Spotify/9.0.34.593 iOS/18.4 (iPhone15,3)");
         Map $this$forEach$iv = $this$fetchCanvasViaCanvaz_u24lambda_u240.authHeaders(token);
         int $i$f$forEach = 0;

         for (Entry element$iv : $this$forEach$iv.entrySet()) {
            Entry var13 = element$iv;
            int var14/* $VF was: $i$a$-forEach-DesktopSpotifyCanvas$fetchCanvasViaCanvaz$bytes$1$1 */ = 0;
            String name = (String)var13.getKey();
            String value = (String)var13.getValue();
            builder.header(name, value);
         }

         HttpResponse response = http.send(
            builder.POST(BodyPublishers.ofByteArray($this$fetchCanvasViaCanvaz_u24lambda_u240.encodeCanvasRequest$desktopApp(trackUri))).build(),
            BodyHandlers.ofByteArray()
         );
         $i$f$forEach = response.statusCode();
         $this$fetchCanvasViaCanvaz_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(
            (200 <= $i$f$forEach ? $i$f$forEach < 300 : false) ? (byte[])response.body() : null
         );
      } catch (Throwable var17) {
         $this$fetchCanvasViaCanvaz_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var17));
      }

      Object var18 = $this$fetchCanvasViaCanvaz_u24lambda_u240;
      byte[] var10000 = (byte[])(Result.isFailure_impl/* $VF was: isFailure-impl */(var18) ? null : var18);
      if (var10000 == null) {
         return null;
      }

      byte[] bytes = var10000;
      List hits = this.decodeCanvasResponse$desktopApp(bytes);
      Iterable $this$firstOrNull$iv = hits;
      int $i$f$firstOrNull = 0;
      Iterator var26 = $this$firstOrNull$iv.iterator();

      while (true) {
         if (var26.hasNext()) {
            Object element$iv = var26.next();
            DesktopSpotifyCanvas.CanvasHit it = (DesktopSpotifyCanvas.CanvasHit)element$iv;
            int var35/* $VF was: $i$a$-firstOrNull-DesktopSpotifyCanvas$fetchCanvasViaCanvaz$1 */ = 0;
            if (!Intrinsics.areEqual(it.getTrackUri(), trackUri)) {
               continue;
            }

            var36 = element$iv;
            break;
         }

         var36 = null;
         break;
      }

      DesktopSpotifyCanvas.CanvasHit var19 = (DesktopSpotifyCanvas.CanvasHit)var36;
      if (var19 != null) {
         String var23 = var19.getUrl();
         if (var23 != null) {
            String it = var23;
            int var32/* $VF was: $i$a$-let-DesktopSpotifyCanvas$fetchCanvasViaCanvaz$2 */ = 0;
            return it;
         }
      }

      var19 = CollectionsKt.firstOrNull(hits);
      if (var19 != null) {
         String var24 = var19.getUrl();
         if (var24 != null) {
            String it = var24;
            int var31/* $VF was: $i$a$-let-DesktopSpotifyCanvas$fetchCanvasViaCanvaz$3 */ = 0;
            return it;
         }
      }

      MatchResult var37 = Regex.find$default(CANVAS_URL_REGEX, new String(bytes, Charsets.ISO_8859_1), 0, 2, null);
      return var37 != null ? var37.getValue() : null;
   }

   @NotNull
   public final byte[] encodeCanvasRequest$desktopApp(@NotNull String trackUri) {
      Intrinsics.checkNotNullParameter(trackUri, "trackUri");
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      ByteArrayOutputStream $this$encodeCanvasRequest_u24lambda_u240 = var3;
      int var5/* $VF was: $i$a$-apply-DesktopSpotifyCanvas$encodeCanvasRequest$track$1 */ = 0;
      byte[] var10002 = trackUri.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10002, "getBytes(...)");
      DesktopSpotifyCanvasKt.access$writeLengthDelimited($this$encodeCanvasRequest_u24lambda_u240, 1, var10002);
      ByteArrayOutputStream track = var3;
      $this$encodeCanvasRequest_u24lambda_u240 = new ByteArrayOutputStream();
      ByteArrayOutputStream $this$encodeCanvasRequest_u24lambda_u241 = $this$encodeCanvasRequest_u24lambda_u240;
      int var6/* $VF was: $i$a$-apply-DesktopSpotifyCanvas$encodeCanvasRequest$1 */ = 0;
      var10002 = track.toByteArray();
      Intrinsics.checkNotNullExpressionValue(var10002, "toByteArray(...)");
      DesktopSpotifyCanvasKt.access$writeLengthDelimited($this$encodeCanvasRequest_u24lambda_u241, 1, var10002);
      byte[] var10000 = $this$encodeCanvasRequest_u24lambda_u240.toByteArray();
      Intrinsics.checkNotNullExpressionValue(var10000, "toByteArray(...)");
      return var10000;
   }

   @NotNull
   public final List<DesktopSpotifyCanvas.CanvasHit> decodeCanvasResponse$desktopApp(@NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      DesktopSpotifyCanvas var2 = this;

      DesktopSpotifyCanvas $this$decodeCanvasResponse_u24lambda_u240;
      try {
         $this$decodeCanvasResponse_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopSpotifyCanvas$decodeCanvasResponse$1 */ = 0;
         List hits = new ArrayList();
         ProtoReader reader = new ProtoReader(bytes);

         while (reader.hasMore()) {
            Integer var10000 = reader.readTag();
            if (var10000 == null) {
               break;
            }

            int tag = var10000;
            if (tag >> 3 == 1 && (tag & 7) == 2) {
               DesktopSpotifyCanvas.CanvasHit var14 = $this$decodeCanvasResponse_u24lambda_u240.decodeCanvas(reader.readBytes());
               if (var14 != null) {
                  DesktopSpotifyCanvas.CanvasHit p0 = var14;
                  int var9/* $VF was: $i$a$-let-DesktopSpotifyCanvas$decodeCanvasResponse$1$1 */ = 0;
                  hits.add(p0);
               }
            } else {
               reader.skip(tag);
            }
         }

         $this$decodeCanvasResponse_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(hits);
      } catch (Throwable var10) {
         $this$decodeCanvasResponse_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var10));
      }

      Object var11 = $this$decodeCanvasResponse_u24lambda_u240;
      Object var15;
      if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var11) == null) {
         var15 = var11;
      } else {
         int var13/* $VF was: $i$a$-getOrElse-DesktopSpotifyCanvas$decodeCanvasResponse$2 */ = 0;
         var15 = CollectionsKt.emptyList();
      }

      return (List<DesktopSpotifyCanvas.CanvasHit>)var15;
   }

   private final DesktopSpotifyCanvas.CanvasHit decodeCanvas(byte[] bytes) {
      DesktopSpotifyCanvas var2 = this;

      DesktopSpotifyCanvas $this$decodeCanvas_u24lambda_u240;
      try {
         $this$decodeCanvas_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopSpotifyCanvas$decodeCanvas$1 */ = 0;
         String url = null;
         Object trackUri = null;
         ProtoReader reader = new ProtoReader(bytes);

         while (reader.hasMore()) {
            Integer var10000 = reader.readTag();
            if (var10000 == null) {
               break;
            }

            int tag = var10000;
            if (tag >> 3 == 2 && (tag & 7) == 2) {
               byte[] var15 = reader.readBytes();
               Charset var19 = StandardCharsets.UTF_8;
               Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
               Charset var16 = var19;
               url = new String(var15, var16);
            } else if (tag >> 3 == 5 && (tag & 7) == 2) {
               byte[] var9 = reader.readBytes();
               Charset var18 = StandardCharsets.UTF_8;
               Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
               Charset it = var18;
               trackUri = new String(var9, it);
            } else {
               reader.skip(tag);
            }
         }

         DesktopSpotifyCanvas.CanvasHit var20;
         if (url != null) {
            String it = url;
            int var11/* $VF was: $i$a$-let-DesktopSpotifyCanvas$decodeCanvas$1$1 */ = 0;
            var20 = new DesktopSpotifyCanvas.CanvasHit(it, (String)trackUri);
         } else {
            var20 = null;
         }

         $this$decodeCanvas_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(var20);
      } catch (Throwable var12) {
         $this$decodeCanvas_u24lambda_u240 = (DesktopSpotifyCanvas)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var12));
      }

      Object var13 = $this$decodeCanvas_u24lambda_u240;
      return (DesktopSpotifyCanvas.CanvasHit)(Result.isFailure_impl/* $VF was: isFailure-impl */(var13) ? null : var13);
   }

   private final Map<String, String> authHeaders(String token) {
      Map var2 = MapsKt.createMapBuilder();
      Map $this$authHeaders_u24lambda_u240 = var2;
      int var4/* $VF was: $i$a$-buildMap-DesktopSpotifyCanvas$authHeaders$1 */ = 0;
      $this$authHeaders_u24lambda_u240.put("Authorization", "Bearer " + token);
      String var10000 = DesktopSpotifyToken.INSTANCE.clientToken();
      if (var10000 != null) {
         String it = var10000;
         int var6/* $VF was: $i$a$-let-DesktopSpotifyCanvas$authHeaders$1$1 */ = 0;
         $this$authHeaders_u24lambda_u240.put("Client-Token", it);
      }

      return MapsKt.build(var2);
   }

   private final JsonObject get(String url, String token) {
      String var3 = DesktopCanvasSourcesKt.canvasGet(url, this.authHeaders(token));
      JsonObject var10000;
      if (var3 != null) {
         String it = var3;
         int var5/* $VF was: $i$a$-let-DesktopSpotifyCanvas$get$1 */ = 0;
         DesktopSpotifyCanvas $this$get_u24lambda_u240_u240 = INSTANCE;

         Object $this$get_u24lambda_u240_u240x;
         try {
            int var8/* $VF was: $i$a$-runCatching-DesktopSpotifyCanvas$get$1$1 */ = 0;
            $this$get_u24lambda_u240_u240x = Result.constructor_impl/* $VF was: constructor-impl */(JsonElementKt.getJsonObject(json.parseToJsonElement(it)));
         } catch (Throwable var9) {
            $this$get_u24lambda_u240_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
         }

         Object var10 = $this$get_u24lambda_u240_u240x;
         var10000 = (JsonObject)(Result.isFailure_impl/* $VF was: isFailure-impl */(var10) ? null : var10);
      } else {
         var10000 = null;
      }

      return var10000;
   }

   private final String url(String base, List<Pair<String, String>> params) {
      return CollectionsKt.joinToString$default(params, "&", base + "?", null, 0, null, DesktopSpotifyCanvas::url$lambda$0, 28, null);
   }

   private final String text(JsonObject $this$text, String key) {
      Object var3 = $this$text.get((Object)key);
      JsonPrimitive var10000 = var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null;
      if ((var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null) {
         JsonPrimitive var4 = var10000;
         JsonPrimitive it = var4;
         int var6/* $VF was: $i$a$-takeUnless-DesktopSpotifyCanvas$text$1 */ = 0;
         var10000 = !(it instanceof JsonNull) ? var4 : null;
         if ((!(it instanceof JsonNull) ? var4 : null) != null) {
            return JsonElementKt.getContentOrNull(var10000);
         }
      }

      return null;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setLenient(true);
      return Unit.INSTANCE;
   }

   private static final String queryHashes$lambda$0(String url) {
      Intrinsics.checkNotNullParameter(url, "url");
      return DesktopCanvasSourcesKt.canvasGet$default(url, null, 2, null);
   }

   private static final CharSequence url$lambda$0(Pair var0) {
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      String name = (String)var0.component1();
      String value = (String)var0.component2();
      return name + "=" + URLEncoder.encode(value, StandardCharsets.UTF_8);
   }

   static {
      HttpClient var10000 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NORMAL).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      http = var10000;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSpotifyCanvas$CanvasHit;",
            "",
            "url",
            "",
            "trackUri",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            "getUrl",
            "()Ljava/lang/String;",
            "getTrackUri",
            "component1",
            "component2",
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
   @StabilityInferred(parameters = 1)
   public static final class CanvasHit {
      @NotNull
      private final String url;
      @Nullable
      private final String trackUri;
      public static final int $stable;

      public CanvasHit(@NotNull String url, @Nullable String trackUri) {
         Intrinsics.checkNotNullParameter(url, "url");
         super();
         this.url = url;
         this.trackUri = trackUri;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      @Nullable
      public final String getTrackUri() {
         return this.trackUri;
      }

      @NotNull
      public final String component1() {
         return this.url;
      }

      @Nullable
      public final String component2() {
         return this.trackUri;
      }

      @NotNull
      public final DesktopSpotifyCanvas.CanvasHit copy(@NotNull String url, @Nullable String trackUri) {
         Intrinsics.checkNotNullParameter(url, "url");
         return new DesktopSpotifyCanvas.CanvasHit(url, trackUri);
      }

      @NotNull
      @Override
      public String toString() {
         return "CanvasHit(url=" + this.url + ", trackUri=" + this.trackUri + ")";
      }

      @Override
      public int hashCode() {
         int result = this.url.hashCode();
         return result * 31 + (this.trackUri == null ? 0 : this.trackUri.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopSpotifyCanvas.CanvasHit var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.url, var2.url) ? false : Intrinsics.areEqual(this.trackUri, var2.trackUri);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSpotifyCanvas$TrackHit;",
            "",
            "uri",
            "",
            "title",
            "artist",
            "album",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
            "getUri",
            "()Ljava/lang/String;",
            "getTitle",
            "getArtist",
            "getAlbum",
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
   private static final class TrackHit {
      @NotNull
      private final String uri;
      @NotNull
      private final String title;
      @NotNull
      private final String artist;
      @Nullable
      private final String album;

      public TrackHit(@NotNull String uri, @NotNull String title, @NotNull String artist, @Nullable String album) {
         Intrinsics.checkNotNullParameter(uri, "uri");
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(artist, "artist");
         super();
         this.uri = uri;
         this.title = title;
         this.artist = artist;
         this.album = album;
      }

      @NotNull
      public final String getUri() {
         return this.uri;
      }

      @NotNull
      public final String getTitle() {
         return this.title;
      }

      @NotNull
      public final String getArtist() {
         return this.artist;
      }

      @Nullable
      public final String getAlbum() {
         return this.album;
      }

      @NotNull
      public final String component1() {
         return this.uri;
      }

      @NotNull
      public final String component2() {
         return this.title;
      }

      @NotNull
      public final String component3() {
         return this.artist;
      }

      @Nullable
      public final String component4() {
         return this.album;
      }

      @NotNull
      public final DesktopSpotifyCanvas.TrackHit copy(@NotNull String uri, @NotNull String title, @NotNull String artist, @Nullable String album) {
         Intrinsics.checkNotNullParameter(uri, "uri");
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(artist, "artist");
         return new DesktopSpotifyCanvas.TrackHit(uri, title, artist, album);
      }

      @NotNull
      @Override
      public String toString() {
         return "TrackHit(uri=" + this.uri + ", title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ")";
      }

      @Override
      public int hashCode() {
         int result = this.uri.hashCode();
         result = result * 31 + this.title.hashCode();
         result = result * 31 + this.artist.hashCode();
         return result * 31 + (this.album == null ? 0 : this.album.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopSpotifyCanvas.TrackHit var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.uri, var2.uri)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.artist, var2.artist) ? false : Intrinsics.areEqual(this.album, var2.album);
         }
      }
   }
}
