package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002@AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0005J.\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J \u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J=\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020\"H\u0000¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0005H\u0000¢\u0006\u0002\b)J&\u0010+\u001a\b\u0012\u0004\u0012\u00020,0&2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\u001fJ\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002010&2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050&J\u001a\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u00108\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\n\u00109\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010\u001a2\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0017\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\"2\u0006\u0010;\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000205X\u0082T¢\u0006\u0002\n\u0000¨\u0006B",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas;",
         "",
         "<init>",
         "()V",
         "AMP",
         "",
         "WEB_PLAYER",
         "storefront",
         "getStorefront",
         "()Ljava/lang/String;",
         "storefront$delegate",
         "Lkotlin/Lazy;",
         "search",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "title",
         "artist",
         "album",
         "searchAlbum",
         "record",
         "id",
         "fetchAlbum",
         "albumId",
         "bearer",
         "songTitle",
         "songArtist",
         "song",
         "Lkotlinx/serialization/json/JsonObject;",
         "motionUrls",
         "Lkotlin/Pair;",
         "video",
         "MIN_SCORE",
         "",
         "score",
         "albumIsSelf",
         "",
         "score$desktopApp",
         "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Integer;",
         "EDITION_WORDS",
         "",
         "isCompilation",
         "name",
         "isCompilation$desktopApp",
         "COMPILATION_MARKERS",
         "searchPages",
         "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$PageHit;",
         "term",
         "type",
         "limit",
         "moodStations",
         "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$MoodStation;",
         "ids",
         "cachedToken",
         "tokenExpiresAtMs",
         "",
         "retryTokenAfterMs",
         "get",
         "url",
         "token",
         "payload",
         "jwt",
         "expiry",
         "(Ljava/lang/String;)Ljava/lang/Long;",
         "isWebPlayerToken",
         "TOKEN_RETRY_MS",
         "PageHit",
         "MoodStation",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopAppleMusicCanvas\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,720:1\n1795#2,10:721\n2068#2:731\n2069#2:734\n1805#2:735\n1233#2:736\n1795#2,10:737\n2068#2:747\n2069#2:749\n1805#2:750\n1233#2:751\n296#2,2:754\n1939#2,2:756\n1960#2,3:758\n1941#2:761\n1960#2,3:762\n1795#2,10:765\n2068#2:775\n2069#2:777\n1805#2:778\n1795#2,10:779\n2068#2:789\n2069#2:791\n1805#2:792\n296#2,2:793\n1#3:732\n1#3:733\n1#3:748\n1#3:776\n1#3:790\n1088#4,2:752\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasSources.kt\ncom/music/bitchord/desktop/DesktopAppleMusicCanvas\n*L\n169#1:721,10\n169#1:731\n169#1:734\n169#1:735\n172#1:736\n212#1:737,10\n212#1:747\n212#1:749\n212#1:750\n215#1:751\n311#1:754,2\n340#1:756,2\n340#1:758,3\n340#1:761\n376#1:762,3\n414#1:765,10\n414#1:775\n414#1:777\n414#1:778\n463#1:779,10\n463#1:789\n463#1:791\n463#1:792\n518#1:793,2\n169#1:733\n212#1:748\n414#1:776\n463#1:790\n296#1:752,2\n*E\n"
)
public final class DesktopAppleMusicCanvas {
   @NotNull
   public static final DesktopAppleMusicCanvas INSTANCE = new DesktopAppleMusicCanvas();
   @NotNull
   private static final String AMP = "https://amp-api.music.apple.com/v1/catalog";
   @NotNull
   private static final String WEB_PLAYER = "https://music.apple.com/us/browse";
   @NotNull
   private static final Lazy storefront$delegate = LazyKt.lazy(DesktopAppleMusicCanvas::storefront_delegate$lambda$0);
   private static final int MIN_SCORE = 12;
   @NotNull
   private static final List<String> EDITION_WORDS;
   @NotNull
   private static final List<String> COMPILATION_MARKERS;
   @Nullable
   private static volatile String cachedToken;
   private static volatile long tokenExpiresAtMs;
   private static volatile long retryTokenAfterMs;
   private static final long TOKEN_RETRY_MS = 1800000L;
   public static final int $stable = 8;

   private DesktopAppleMusicCanvas() {
   }

   private final String getStorefront() {
      Lazy var1 = storefront$delegate;
      return (String)var1.getValue();
   }

   @Nullable
   public final DesktopCanvasArtwork search(@NotNull String title, @NotNull String artist, @Nullable String album) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      String var10000 = this.token();
      if (var10000 == null) {
         return null;
      }

      String bearer = var10000;
      StringBuilder url = new StringBuilder();
      StringBuilder $this$search_u24lambda_u240 = url;
      int var8/* $VF was: $i$a$-buildString-DesktopAppleMusicCanvas$search$term$1 */ = 0;
      if (!StringsKt.contains(title, artist, true)) {
         $this$search_u24lambda_u240.append(artist).append(' ');
      }

      $this$search_u24lambda_u240.append(title);
      CharSequence $this$sortedByDescending$iv = album;
      if ($this$sortedByDescending$iv != null && !StringsKt.isBlank($this$sortedByDescending$iv) && !StringsKt.contains(title, album, true)) {
         $this$search_u24lambda_u240.append(' ').append(album);
      }

      String term = url.toString();
      var10000 = "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/search";
      Pair[] var28 = new Pair[]{
         TuplesKt.to("term", term),
         TuplesKt.to("types", "songs"),
         TuplesKt.to("limit", "10"),
         TuplesKt.to("extend", "editorialVideo"),
         TuplesKt.to("include", "albums")
      };
      String urlx = DesktopCanvasSourcesKt.access$query(var10000, CollectionsKt.listOf(var28));
      JsonObject var30 = DesktopCanvasSourcesKt.access$parse(this.get(urlx, bearer));
      if (var30 != null) {
         JsonElement var32 = (JsonElement)var30.get((Object)"results");
         if (var32 != null) {
            JsonObject $i$f$sortedByDescending = JsonElementKt.getJsonObject(var32);
            if ($i$f$sortedByDescending != null) {
               JsonElement value = (JsonElement)$i$f$sortedByDescending.get((Object)"songs");
               if (value != null) {
                  JsonObject song = JsonElementKt.getJsonObject(value);
                  if (song != null) {
                     JsonObject attributes = (JsonElement)song.get((Object)"data");
                     if (attributes != null) {
                        JsonArray songName = JsonElementKt.getJsonArray(attributes);
                        if (songName != null) {
                           JsonArray hits = songName;
                           Iterable var33 = hits;
                           boolean var36 = false;
                           Iterable var39 = var33;
                           var var41 = new ArrayList();
                           boolean var43 = false;
                           songName = var39;
                           boolean songArtist = false;

                           for (Object element$iv$iv$iv : songName) {
                              Object element$iv$iv = element$iv$iv$iv;
                              int var19/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                              JsonElement hit = (JsonElement)element$iv$iv;
                              int var21/* $VF was: $i$a$-mapNotNull-DesktopAppleMusicCanvas$search$ranked$1 */ = 0;
                              JsonObject var59 = hit instanceof JsonObject ? (JsonObject)hit : null;
                              Pair var60;
                              if ((hit instanceof JsonObject ? (JsonObject)hit : null) == null) {
                                 var60 = null;
                              } else {
                                 JsonObject songx = var59;
                                 Integer var61 = score$desktopApp$default(INSTANCE, songx, title, artist, album, false, 16, null);
                                 if (var61 != null) {
                                    int it = var61.intValue();
                                    int var24/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$search$ranked$1$1 */ = 0;
                                    var60 = TuplesKt.to(it, songx);
                                 } else {
                                    var60 = null;
                                 }
                              }

                              if (var60 != null) {
                                 Object it$iv$iv = var60;
                                 int var26/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                 var41.add(it$iv$iv);
                              }
                           }

                           var var34 = var41;
                           int $i$f$sortedByDescendingx = 0;

                           for (Pair var38 : CollectionsKt.sortedWith(var34, new DesktopAppleMusicCanvas$search$$inlined$sortedByDescending$1())) {
                              int valuex = ((Number)var38.component1()).intValue();
                              song = (JsonObject)var38.component2();
                              if (valuex < 12) {
                                 break;
                              }

                              JsonElement var62 = (JsonElement)song.get((Object)"attributes");
                              if (var62 != null) {
                                 JsonObject var63 = JsonElementKt.getJsonObject(var62);
                                 if (var63 != null) {
                                    attributes = var63;
                                    String songNamex = DesktopCanvasSourcesKt.access$text(attributes, "name");
                                    String songArtistx = DesktopCanvasSourcesKt.access$text(attributes, "artistName");
                                    JsonElement var64 = (JsonElement)attributes.get((Object)"editorialVideo");
                                    if (var64 != null) {
                                       JsonObject var65 = JsonElementKt.getJsonObject(var64);
                                       if (var65 != null) {
                                          JsonObject video = var65;
                                          int var52/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$search$1 */ = 0;
                                          Pair var66 = INSTANCE.motionUrls(video);
                                          if (var66 != null) {
                                             Pair var54 = var66;
                                             int var55/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$search$1$1 */ = 0;
                                             String primary = (String)var54.component1();
                                             String alternate = (String)var54.component2();
                                             return new DesktopCanvasArtwork(
                                                primary,
                                                alternate,
                                                songNamex,
                                                songArtistx,
                                                DesktopCanvasSourcesKt.access$text(attributes, "albumName"),
                                                null,
                                                32,
                                                null
                                             );
                                          }
                                       }
                                    }

                                    var10000 = this.albumId(song);
                                    if (var10000 != null) {
                                       String albumId = var10000;
                                       DesktopCanvasArtwork var49 = this.fetchAlbum(albumId, bearer, songNamex, songArtistx);
                                       if (var49 != null) {
                                          DesktopCanvasArtwork it = var49;
                                          int var53/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$search$2 */ = 0;
                                          return it;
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
         }
      }

      return null;
   }

   @Nullable
   public final DesktopCanvasArtwork searchAlbum(@NotNull String album, @NotNull String artist) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(artist, "artist");
      String var10000 = this.token();
      if (var10000 == null) {
         return null;
      }

      String bearer = var10000;
      String term = StringsKt.contains(album, artist, true) ? album : artist + " " + album;
      var10000 = "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/search";
      Pair[] hits = new Pair[]{TuplesKt.to("term", term), TuplesKt.to("types", "albums"), TuplesKt.to("limit", "10"), TuplesKt.to("extend", "editorialVideo")};
      String url = DesktopCanvasSourcesKt.access$query(var10000, CollectionsKt.listOf(hits));
      JsonObject ranked = DesktopCanvasSourcesKt.access$parse(this.get(url, bearer));
      if (ranked != null) {
         JsonElement $this$sortedByDescending$iv = (JsonElement)ranked.get((Object)"results");
         if ($this$sortedByDescending$iv != null) {
            JsonObject $i$f$sortedByDescending = JsonElementKt.getJsonObject($this$sortedByDescending$iv);
            if ($i$f$sortedByDescending != null) {
               JsonElement value = (JsonElement)$i$f$sortedByDescending.get((Object)"albums");
               if (value != null) {
                  JsonObject record = JsonElementKt.getJsonObject(value);
                  if (record != null) {
                     JsonObject attributes = (JsonElement)record.get((Object)"data");
                     if (attributes != null) {
                        JsonArray name = JsonElementKt.getJsonArray(attributes);
                        if (name != null) {
                           JsonArray hitsx = name;
                           Iterable var28 = hitsx;
                           boolean var31 = false;
                           Iterable var34 = var28;
                           var var36 = new ArrayList();
                           boolean var38 = false;
                           name = var34;
                           boolean video = false;

                           for (Object element$iv$iv$iv : name) {
                              Object element$iv$iv = element$iv$iv$iv;
                              int var18/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                              JsonElement hit = (JsonElement)element$iv$iv;
                              int var20/* $VF was: $i$a$-mapNotNull-DesktopAppleMusicCanvas$searchAlbum$ranked$1 */ = 0;
                              JsonObject var47 = hit instanceof JsonObject ? (JsonObject)hit : null;
                              Pair var48;
                              if ((hit instanceof JsonObject ? (JsonObject)hit : null) == null) {
                                 var48 = null;
                              } else {
                                 JsonObject recordx = var47;
                                 Integer var49 = INSTANCE.score$desktopApp(recordx, album, artist, album, true);
                                 if (var49 != null) {
                                    int it = var49.intValue();
                                    int var23/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$searchAlbum$ranked$1$1 */ = 0;
                                    var48 = TuplesKt.to(it, recordx);
                                 } else {
                                    var48 = null;
                                 }
                              }

                              if (var48 != null) {
                                 Object it$iv$iv = var48;
                                 int var25/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                 var36.add(it$iv$iv);
                              }
                           }

                           var var29 = var36;
                           int $i$f$sortedByDescendingx = 0;

                           for (Pair var33 : CollectionsKt.sortedWith(var29, new DesktopAppleMusicCanvas$searchAlbum$$inlined$sortedByDescending$1())) {
                              int valuex = ((Number)var33.component1()).intValue();
                              record = (JsonObject)var33.component2();
                              if (valuex < 12) {
                                 break;
                              }

                              JsonElement var50 = (JsonElement)record.get((Object)"attributes");
                              if (var50 != null) {
                                 JsonObject var51 = JsonElementKt.getJsonObject(var50);
                                 if (var51 != null) {
                                    attributes = var51;
                                    String namex = DesktopCanvasSourcesKt.access$text(attributes, "name");
                                    if (namex == null || !this.isCompilation$desktopApp(namex)) {
                                       JsonElement var52 = (JsonElement)attributes.get((Object)"editorialVideo");
                                       if (var52 != null) {
                                          JsonObject var53 = JsonElementKt.getJsonObject(var52);
                                          if (var53 != null) {
                                             JsonObject videox = var53;
                                             Pair var54 = this.motionUrls(videox);
                                             if (var54 != null) {
                                                Pair var43 = var54;
                                                String primary = (String)var43.component1();
                                                String alternate = (String)var43.component2();
                                                return new DesktopCanvasArtwork(
                                                   primary,
                                                   alternate,
                                                   namex,
                                                   DesktopCanvasSourcesKt.access$text(attributes, "artistName"),
                                                   namex,
                                                   null,
                                                   32,
                                                   null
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
         }
      }

      return null;
   }

   @Nullable
   public final DesktopCanvasArtwork record(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      String page = StringsKt.substringBefore$default(id, '?', null, 2, null);
      String clean = StringsKt.removePrefix(
         !StringsKt.startsWith$default(page, "pl.", false, 2, null) && !StringsKt.startsWith$default(page, "PL.", false, 2, null)
            ? StringsKt.substringBefore$default(page, '-', null, 2, null)
            : page,
         "id"
      );
      if (StringsKt.isBlank(clean)) {
         return null;
      }

      String kind = !StringsKt.startsWith$default(clean, "pl.", false, 2, null) && !StringsKt.startsWith$default(clean, "PL.", false, 2, null)
         ? "albums"
         : "playlists";
      String var10000 = this.token();
      if (var10000 == null) {
         return null;
      }

      String bearer = var10000;
      String url = DesktopCanvasSourcesKt.access$query(
         "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/" + kind + "/" + clean,
         CollectionsKt.listOf(TuplesKt.to("extend", "editorialVideo"))
      );
      JsonObject video = DesktopCanvasSourcesKt.access$parse(this.get(url, bearer));
      if (video != null) {
         JsonElement var9 = (JsonElement)video.get((Object)"data");
         if (var9 != null) {
            JsonArray primary = JsonElementKt.getJsonArray(var9);
            if (primary != null) {
               JsonElement alternate = CollectionsKt.firstOrNull(primary);
               if (alternate != null) {
                  JsonObject name = JsonElementKt.getJsonObject(alternate);
                  if (name != null) {
                     JsonElement var13 = (JsonElement)name.get((Object)"attributes");
                     if (var13 != null) {
                        JsonObject var14 = JsonElementKt.getJsonObject(var13);
                        if (var14 != null) {
                           JsonObject attributes = var14;
                           JsonElement var20 = (JsonElement)attributes.get((Object)"editorialVideo");
                           if (var20 != null) {
                              JsonObject var21 = JsonElementKt.getJsonObject(var20);
                              if (var21 != null) {
                                 video = var21;
                                 Pair var22 = this.motionUrls(video);
                                 if (var22 == null) {
                                    return null;
                                 }

                                 Pair var16 = var22;
                                 String primaryx = (String)var16.component1();
                                 String alternatex = (String)var16.component2();
                                 String namex = DesktopCanvasSourcesKt.access$text(attributes, "name");
                                 DesktopCanvasArtwork var23 = new DesktopCanvasArtwork;
                                 String var10005 = DesktopCanvasSourcesKt.access$text(attributes, "artistName");
                                 if (var10005 == null) {
                                    var10005 = DesktopCanvasSourcesKt.access$text(attributes, "curatorName");
                                 }

                                 var23./* $VF: Unable to resugar constructor */<init>(primaryx, alternatex, namex, var10005, namex, null, 32, null);
                                 return var23;
                              }
                           }

                           return null;
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private final DesktopCanvasArtwork fetchAlbum(String albumId, String bearer, String songTitle, String songArtist) {
      String url = DesktopCanvasSourcesKt.access$query(
         "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/albums/" + albumId,
         CollectionsKt.listOf(TuplesKt.to("extend", "editorialVideo"))
      );
      JsonObject attributes = DesktopCanvasSourcesKt.access$parse(this.get(url, bearer));
      if (attributes != null) {
         JsonElement albumName = (JsonElement)attributes.get((Object)"data");
         if (albumName != null) {
            JsonArray video = JsonElementKt.getJsonArray(albumName);
            if (video != null) {
               JsonElement var10 = CollectionsKt.firstOrNull(video);
               if (var10 != null) {
                  JsonObject primary = JsonElementKt.getJsonObject(var10);
                  if (primary != null) {
                     JsonObject album = primary;
                     JsonObject var10000 = (JsonElement)album.get((Object)"attributes");
                     if (var10000 != null) {
                        var10000 = JsonElementKt.getJsonObject(var10000);
                        if (var10000 != null) {
                           attributes = var10000;
                           String var19 = DesktopCanvasSourcesKt.access$text(attributes, "name");
                           if (var19 == null) {
                              var19 = "";
                           }

                           String albumNamex = var19;
                           if (this.isCompilation$desktopApp(albumNamex)) {
                              return null;
                           }

                           var10000 = (JsonElement)attributes.get((Object)"editorialVideo");
                           if (var10000 != null) {
                              var10000 = JsonElementKt.getJsonObject(var10000);
                              if (var10000 != null) {
                                 JsonObject videox = var10000;
                                 Pair var22 = this.motionUrls(videox);
                                 if (var22 == null) {
                                    return null;
                                 }

                                 Pair var16 = var22;
                                 String primaryx = (String)var16.component1();
                                 String alternate = (String)var16.component2();
                                 DesktopCanvasArtwork var23 = new DesktopCanvasArtwork;
                                 String var10005 = songArtist;
                                 if (songArtist == null) {
                                    var10005 = DesktopCanvasSourcesKt.access$text(attributes, "artistName");
                                 }

                                 var23./* $VF: Unable to resugar constructor */<init>(primaryx, alternate, songTitle, var10005, albumNamex, null, 32, null);
                                 return var23;
                              }
                           }

                           return null;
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

   private final String albumId(JsonObject song) {
      JsonElement url = (JsonElement)song.get((Object)"relationships");
      if (url != null) {
         JsonObject var3 = JsonElementKt.getJsonObject(url);
         if (var3 != null) {
            JsonElement it = (JsonElement)var3.get((Object)"albums");
            if (it != null) {
               JsonObject var5 = JsonElementKt.getJsonObject(it);
               if (var5 != null) {
                  JsonElement $this$all$iv = (JsonElement)var5.get((Object)"data");
                  if ($this$all$iv != null) {
                     JsonArray $i$f$all = JsonElementKt.getJsonArray($this$all$iv);
                     if ($i$f$all != null) {
                        JsonElement var8 = CollectionsKt.firstOrNull($i$f$all);
                        if (var8 != null) {
                           JsonObject element$iv = JsonElementKt.getJsonObject(var8);
                           if (element$iv != null) {
                              String p0 = DesktopCanvasSourcesKt.access$text(element$iv, "id");
                              if (p0 != null) {
                                 String itx = p0;
                                 int var13/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$albumId$1 */ = 0;
                                 String var14 = itx;
                                 String id = var14;
                                 int var16/* $VF was: $i$a$-takeUnless-DesktopAppleMusicCanvas$albumId$1$1 */ = 0;
                                 return !StringsKt.startsWith$default(id, "pl.", false, 2, null) ? var14 : null;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      JsonObject var10000 = (JsonElement)song.get((Object)"attributes");
      if (var10000 != null) {
         var10000 = JsonElementKt.getJsonObject(var10000);
         if (var10000 != null) {
            String var27 = DesktopCanvasSourcesKt.access$text(var10000, "url");
            if (var27 != null) {
               String urlx = var27;
               String var18 = StringsKt.substringAfterLast$default(
                  StringsKt.substringBefore$default(StringsKt.substringAfter(urlx, "/album/", ""), "?", null, 2, null), "/", null, 2, null
               );
               String it = var18;
               int var20/* $VF was: $i$a$-takeIf-DesktopAppleMusicCanvas$albumId$2 */ = 0;
               if (!StringsKt.isBlank(it)) {
                  CharSequence $this$all$iv = it;
                  int $i$f$all = 0;
                  int var23 = 0;

                  while (true) {
                     if (var23 >= $this$all$iv.length()) {
                        var28 = true;
                        break;
                     }

                     char element$iv = $this$all$iv.charAt(var23);
                     char p0 = element$iv;
                     int var11/* $VF was: $i$a$-all-DesktopAppleMusicCanvas$albumId$2$1 */ = 0;
                     if (!Character.isDigit(p0)) {
                        var28 = false;
                        break;
                     }

                     var23++;
                  }

                  if (var28) {
                     return true ? var18 : null;
                  }
               }

               return false ? var18 : null;
            }
         }
      }

      return null;
   }

   private final Pair<String, String> motionUrls(JsonObject video) {
      String var10000 = motionUrls$link(video, "motionDetailSquare");
      if (var10000 == null) {
         var10000 = motionUrls$link(video, "motionSquareVideo1x1");
      }

      String square = var10000;
      String raw = motionUrls$link(video, "motionDetailRaw");
      var10000 = motionUrls$link(video, "motionDetailTall");
      if (var10000 == null) {
         var10000 = motionUrls$link(video, "motionTallVideo3x4");
      }

      String tall = var10000;
      var10000 = square;
      if (square == null) {
         var10000 = raw;
         if (raw == null) {
            var10000 = tall;
            if (tall == null) {
               return null;
            }
         }
      }

      String primary = var10000;
      String[] $this$firstOrNull$iv = new String[]{square, raw, tall};
      Iterable $this$firstOrNull$ivx = CollectionsKt.listOfNotNull($this$firstOrNull$iv);
      int $i$f$firstOrNull = 0;
      Iterator var9 = $this$firstOrNull$ivx.iterator();

      while (true) {
         if (var9.hasNext()) {
            Object element$iv = var9.next();
            String it = (String)element$iv;
            int var12/* $VF was: $i$a$-firstOrNull-DesktopAppleMusicCanvas$motionUrls$alternate$1 */ = 0;
            if (Intrinsics.areEqual(it, primary)) {
               continue;
            }

            var10000 = (String)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      String alternate = var10000;
      return TuplesKt.to(primary, alternate);
   }

   @Nullable
   public final Integer score$desktopApp(@NotNull JsonObject song, @NotNull String title, @NotNull String artist, @Nullable String album, boolean albumIsSelf) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      JsonObject var10000 = (JsonElement)song.get((Object)"attributes");
      if (var10000 != null) {
         var10000 = JsonElementKt.getJsonObject(var10000);
         if (var10000 != null) {
            JsonObject attributes = var10000;
            String var36 = DesktopCanvasSourcesKt.access$text(attributes, "name");
            if (var36 == null) {
               var36 = "";
            }

            String hitName = var36;
            String var37 = DesktopCanvasSourcesKt.access$text(attributes, "artistName");
            if (var37 == null) {
               var37 = "";
            }

            String hitArtist = var37;
            String var38;
            if (albumIsSelf) {
               var38 = hitName;
            } else {
               var38 = DesktopCanvasSourcesKt.access$text(attributes, "albumName");
               if (var38 == null) {
                  var38 = "";
               }
            }

            String hitAlbum = var38;
            if (!this.isCompilation$desktopApp(hitName) && !this.isCompilation$desktopApp(hitAlbum)) {
               List wanted = DesktopCanvasSourcesKt.splitCanvasArtists(artist);
               List credited = DesktopCanvasSourcesKt.splitCanvasArtists(hitArtist);
               if (!wanted.isEmpty() && !credited.isEmpty()) {
                  var $this$all$iv = wanted;
                  int $i$f$all = 0;
                  boolean var40;
                  if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                     var40 = true;
                  } else {
                     Iterator hitTitle = $this$all$iv.iterator();

                     while (true) {
                        if (!hitTitle.hasNext()) {
                           var40 = true;
                           break;
                        }

                        Object element$iv = hitTitle.next();
                        String want = (String)element$iv;
                        int var17/* $VF was: $i$a$-all-DesktopAppleMusicCanvas$score$1 */ = 0;
                        var $this$any$iv = credited;
                        int $i$f$any = 0;
                        boolean var39;
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                           var39 = false;
                        } else {
                           Iterator var20 = $this$any$iv.iterator();

                           while (true) {
                              if (!var20.hasNext()) {
                                 var39 = false;
                                 break;
                              }

                              Object element$ivx = var20.next();
                              String it = (String)element$ivx;
                              int var23/* $VF was: $i$a$-any-DesktopAppleMusicCanvas$score$1$1 */ = 0;
                              if (Intrinsics.areEqual(it, want)) {
                                 var39 = true;
                                 break;
                              }
                           }
                        }

                        if (!var39) {
                           var40 = false;
                           break;
                        }
                     }
                  }

                  if (!var40) {
                     return null;
                  }

                  int score = 10;
                  String wantTitle = DesktopCanvasSourcesKt.normalizeForCanvasMatch(title);
                  String hitTitle = DesktopCanvasSourcesKt.normalizeForCanvasMatch(hitName);
                  int var25 = score
                     + (
                        Intrinsics.areEqual(hitTitle, wantTitle)
                           ? 15
                           : (
                              !StringsKt.contains$default(hitTitle, wantTitle, false, 2, null)
                                    && !StringsKt.contains$default(wantTitle, hitTitle, false, 2, null)
                                 ? -10
                                 : 7
                           )
                     );
                  String wantAlbum = album;
                  if (wantAlbum != null && !StringsKt.isBlank(wantAlbum) && !StringsKt.isBlank(hitAlbum)) {
                     wantAlbum = DesktopCanvasSourcesKt.normalizeForCanvasMatch(album);
                     String gotAlbum = DesktopCanvasSourcesKt.normalizeForCanvasMatch(hitAlbum);
                     var25 += Intrinsics.areEqual(gotAlbum, wantAlbum)
                        ? 20
                        : (
                           !StringsKt.contains$default(gotAlbum, wantAlbum, false, 2, null) && !StringsKt.contains$default(wantAlbum, gotAlbum, false, 2, null)
                              ? 0
                              : 10
                        );
                  }

                  for (String word : EDITION_WORDS) {
                     boolean inWanted = StringsKt.contains(title, word, true);
                     boolean inHit = StringsKt.contains(hitName, word, true);
                     if (inWanted && inHit) {
                        var25 += 5;
                     } else if (inHit) {
                        var25 -= 3;
                     }
                  }

                  return var25;
               }

               return null;
            }

            return null;
         }
      }

      return null;
   }

   public final boolean isCompilation$desktopApp(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      String $this$any$iv = name;
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var10 = $this$any$iv.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var10, "toLowerCase(...)");
      String lower = var10;
      var $this$any$ivx = COMPILATION_MARKERS;
      int $i$f$any = 0;
      boolean var11;
      if ($this$any$ivx instanceof Collection && ((Collection)$this$any$ivx).isEmpty()) {
         var11 = false;
      } else {
         Iterator var5 = $this$any$ivx.iterator();

         while (true) {
            if (!var5.hasNext()) {
               var11 = false;
               break;
            }

            Object element$iv = var5.next();
            String it = (String)element$iv;
            int var8/* $VF was: $i$a$-any-DesktopAppleMusicCanvas$isCompilation$1 */ = 0;
            if (StringsKt.contains$default(lower, it, false, 2, null)) {
               var11 = true;
               break;
            }
         }
      }

      return var11;
   }

   @NotNull
   public final List<DesktopAppleMusicCanvas.PageHit> searchPages(@NotNull String term, @NotNull String type, int limit) {
      Intrinsics.checkNotNullParameter(term, "term");
      Intrinsics.checkNotNullParameter(type, "type");
      if (StringsKt.isBlank(term)) {
         return CollectionsKt.emptyList();
      }

      String var10000 = this.token();
      if (var10000 == null) {
         return CollectionsKt.emptyList();
      }

      String bearer = var10000;
      var10000 = "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/search";
      Pair[] hits = new Pair[]{TuplesKt.to("term", term), TuplesKt.to("types", type), TuplesKt.to("limit", String.valueOf(limit))};
      String url = DesktopCanvasSourcesKt.access$query(var10000, CollectionsKt.listOf(hits));
      JsonObject $this$mapNotNull$iv = DesktopCanvasSourcesKt.access$parse(this.get(url, bearer));
      if ($this$mapNotNull$iv != null) {
         JsonElement $i$f$mapNotNull = (JsonElement)$this$mapNotNull$iv.get((Object)"results");
         if ($i$f$mapNotNull != null) {
            JsonObject $this$mapNotNullTo$iv$iv = JsonElementKt.getJsonObject($i$f$mapNotNull);
            if ($this$mapNotNullTo$iv$iv != null) {
               JsonElement destination$iv$iv = (JsonElement)$this$mapNotNullTo$iv$iv.get((Object)type);
               if (destination$iv$iv != null) {
                  JsonObject $i$f$mapNotNullTo = JsonElementKt.getJsonObject(destination$iv$iv);
                  if ($i$f$mapNotNullTo != null) {
                     JsonElement $this$forEach$iv$iv$iv = (JsonElement)$i$f$mapNotNullTo.get((Object)"data");
                     if ($this$forEach$iv$iv$iv != null) {
                        JsonArray $i$f$forEach = JsonElementKt.getJsonArray($this$forEach$iv$iv$iv);
                        if ($i$f$forEach != null) {
                           JsonArray hitsx = $i$f$forEach;
                           Iterable var34 = hitsx;
                           boolean var35 = false;
                           Iterable var36 = var34;
                           var var37 = new ArrayList();
                           boolean var38 = false;
                           Iterable var39 = var36;
                           boolean var40 = false;

                           for (Object element$iv$iv$iv : var39) {
                              Object element$iv$iv = element$iv$iv$iv;
                              int var17/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                              JsonElement hit = (JsonElement)element$iv$iv;
                              int var19/* $VF was: $i$a$-mapNotNull-DesktopAppleMusicCanvas$searchPages$1 */ = 0;
                              JsonObject var42 = hit instanceof JsonObject ? (JsonObject)hit : null;
                              DesktopAppleMusicCanvas.PageHit var43;
                              if ((hit instanceof JsonObject ? (JsonObject)hit : null) == null) {
                                 var43 = null;
                              } else {
                                 label79: {
                                    JsonObject record = var42;
                                    JsonElement var44 = (JsonElement)record.get((Object)"attributes");
                                    if (var44 != null) {
                                       JsonObject var45 = JsonElementKt.getJsonObject(var44);
                                       if (var45 != null) {
                                          JsonObject attributes = var45;
                                          var10000 = DesktopCanvasSourcesKt.access$text(attributes, "name");
                                          if (var10000 == null) {
                                             var43 = null;
                                          } else {
                                             String title = var10000;
                                             var10000 = DesktopCanvasSourcesKt.access$text(attributes, "url");
                                             if (var10000 == null) {
                                                var43 = null;
                                             } else {
                                                String pageUrl = var10000;
                                                if (!StringsKt.startsWith$default(pageUrl, "https://music.apple.com/", false, 2, null)) {
                                                   var43 = null;
                                                } else {
                                                   label71: {
                                                      JsonElement var24 = (JsonElement)attributes.get((Object)"artwork");
                                                      if (var24 != null) {
                                                         JsonObject var25 = JsonElementKt.getJsonObject(var24);
                                                         if (var25 != null) {
                                                            String var26 = DesktopCanvasSourcesKt.access$text(var25, "url");
                                                            if (var26 != null) {
                                                               String var27 = StringsKt.replace$default(var26, "{w}", "400", false, 4, null);
                                                               if (var27 != null) {
                                                                  String var28 = StringsKt.replace$default(var27, "{h}", "400", false, 4, null);
                                                                  if (var28 != null) {
                                                                     String var29 = StringsKt.replace$default(var28, "{c}", "bb", false, 4, null);
                                                                     if (var29 != null) {
                                                                        var10000 = StringsKt.replace$default(var29, "{f}", "jpg", false, 4, null);
                                                                        break label71;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var10000 = null;
                                                   }

                                                   String artwork = var10000;
                                                   var43 = new DesktopAppleMusicCanvas.PageHit;
                                                   String var10003 = DesktopCanvasSourcesKt.access$text(attributes, "curatorName");
                                                   if (var10003 == null) {
                                                      var10003 = DesktopCanvasSourcesKt.access$text(attributes, "artistName");
                                                      if (var10003 == null) {
                                                         var10003 = "";
                                                      }
                                                   }

                                                   String var10006 = DesktopCanvasSourcesKt.access$text(attributes, "releaseDate");
                                                   if (var10006 == null) {
                                                      var10006 = "";
                                                   }

                                                   var43./* $VF: Unable to resugar constructor */<init>(title, var10003, artwork, pageUrl, var10006);
                                                }
                                             }
                                          }
                                          break label79;
                                       }
                                    }

                                    var43 = null;
                                 }
                              }

                              if (var43 != null) {
                                 Object it$iv$iv = var43;
                                 int var32/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                                 var37.add(it$iv$iv);
                              }
                           }

                           return var37;
                        }
                     }
                  }
               }
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   @NotNull
   public final List<DesktopAppleMusicCanvas.MoodStation> moodStations(@NotNull List<String> ids) {
      Intrinsics.checkNotNullParameter(ids, "ids");
      if (ids.isEmpty()) {
         return CollectionsKt.emptyList();
      }

      String var10000 = this.token();
      if (var10000 == null) {
         return CollectionsKt.emptyList();
      }

      String bearer = var10000;
      var10000 = "https://amp-api.music.apple.com/v1/catalog/" + this.getStorefront() + "/stations";
      Pair[] records = new Pair[]{
         TuplesKt.to("ids", CollectionsKt.joinToString$default(ids, ",", null, null, 0, null, null, 62, null)), TuplesKt.to("extend", "editorialVideo")
      };
      String url = DesktopCanvasSourcesKt.access$query(var10000, CollectionsKt.listOf(records));
      JsonObject var46 = DesktopCanvasSourcesKt.access$parse(this.get(url, bearer));
      if (var46 != null) {
         JsonElement var47 = (JsonElement)var46.get((Object)"data");
         if (var47 != null) {
            JsonArray var48 = JsonElementKt.getJsonArray(var47);
            if (var48 != null) {
               JsonArray recordsx = var48;
               Iterable $this$mapNotNull$iv = recordsx;
               int $i$f$mapNotNull = 0;
               Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$mapNotNullTo = 0;
               Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
               int $i$f$forEach = 0;

               for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
                  Object element$iv$iv = element$iv$iv$iv;
                  int var15/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
                  JsonElement row = (JsonElement)element$iv$iv;
                  int var17/* $VF was: $i$a$-mapNotNull-DesktopAppleMusicCanvas$moodStations$1 */ = 0;
                  JsonObject var49 = row instanceof JsonObject ? (JsonObject)row : null;
                  DesktopAppleMusicCanvas.MoodStation var50;
                  if ((row instanceof JsonObject ? (JsonObject)row : null) == null) {
                     var50 = null;
                  } else {
                     label95: {
                        JsonObject record = var49;
                        JsonElement var51 = (JsonElement)record.get((Object)"attributes");
                        if (var51 != null) {
                           JsonObject var52 = JsonElementKt.getJsonObject(var51);
                           if (var52 != null) {
                              JsonObject attributes = var52;
                              var10000 = DesktopCanvasSourcesKt.access$text(attributes, "name");
                              if (var10000 == null) {
                                 var50 = null;
                              } else {
                                 String title = var10000;
                                 var10000 = DesktopCanvasSourcesKt.access$text(attributes, "url");
                                 if (var10000 == null) {
                                    var50 = null;
                                 } else {
                                    String pageUrl = var10000;
                                    if (!StringsKt.startsWith$default(pageUrl, "https://music.apple.com/", false, 2, null)) {
                                       var50 = null;
                                    } else {
                                       String var10001;
                                       label111: {
                                          JsonElement var55 = (JsonElement)attributes.get((Object)"editorialNotes");
                                          JsonObject notes = var55 != null ? JsonElementKt.getJsonObject(var55) : null;
                                          var10000 = title;
                                          if (notes != null) {
                                             var10001 = DesktopCanvasSourcesKt.access$text(notes, "short");
                                             if (var10001 != null) {
                                                break label111;
                                             }
                                          }

                                          var10001 = notes != null ? DesktopCanvasSourcesKt.access$text(notes, "standard") : null;
                                          if (var10001 == null) {
                                             var10001 = "";
                                          }
                                       }

                                       String var10002;
                                       label81: {
                                          JsonElement var23 = (JsonElement)attributes.get((Object)"artwork");
                                          if (var23 != null) {
                                             JsonObject var24 = JsonElementKt.getJsonObject(var23);
                                             if (var24 != null) {
                                                String var25 = DesktopCanvasSourcesKt.access$text(var24, "url");
                                                if (var25 != null) {
                                                   String var26 = StringsKt.replace$default(var25, "{w}", "400", false, 4, null);
                                                   if (var26 != null) {
                                                      String var27 = StringsKt.replace$default(var26, "{h}", "400", false, 4, null);
                                                      if (var27 != null) {
                                                         String p0 = StringsKt.replace$default(var27, "{c}", "bb", false, 4, null);
                                                         if (p0 != null) {
                                                            var10002 = StringsKt.replace$default(p0, "{f}", "jpg", false, 4, null);
                                                            break label81;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          var10002 = null;
                                       }

                                       String var58;
                                       label72: {
                                          JsonElement var10003 = (JsonElement)attributes.get((Object)"editorialVideo");
                                          if (var10003 != null) {
                                             JsonObject var57 = JsonElementKt.getJsonObject(var10003);
                                             if (var57 != null) {
                                                JsonObject var42 = var57;
                                                DesktopAppleMusicCanvas var43 = INSTANCE;
                                                JsonObject var44 = var42;
                                                String var29 = var10002;
                                                String var30 = var10001;
                                                String var31 = title;
                                                int var32/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$moodStations$1$1 */ = 0;
                                                Pair var33 = var43.motionUrls(var44);
                                                var10000 = var31;
                                                var10001 = var30;
                                                var10002 = var29;
                                                if (var33 != null) {
                                                   var58 = (String)var33.getFirst();
                                                   break label72;
                                                }
                                             }
                                          }

                                          var58 = null;
                                       }

                                       String var36 = pageUrl;
                                       String var37 = var58;
                                       String var38 = var10002;
                                       String var39 = var10001;
                                       String var40 = var10000;
                                       var50 = new DesktopAppleMusicCanvas.MoodStation(var40, var39, var38, var37, var36);
                                    }
                                 }
                              }
                              break label95;
                           }
                        }

                        var50 = null;
                     }
                  }

                  if (var50 != null) {
                     Object it$iv$iv = var50;
                     int var35/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
                     destination$iv$iv.add(it$iv$iv);
                  }
               }

               return (List<DesktopAppleMusicCanvas.MoodStation>)destination$iv$iv;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private final String get(String url, String bearer) {
      Pair[] var3 = new Pair[]{
         TuplesKt.to("Authorization", "Bearer " + bearer), TuplesKt.to("Origin", "https://music.apple.com"), TuplesKt.to("Referer", "https://music.apple.com/")
      };
      return DesktopCanvasSourcesKt.canvasGet(url, MapsKt.mapOf(var3));
   }

   private final synchronized String token() {
      long now = System.currentTimeMillis();
      if (cachedToken != null) {
         String it = cachedToken;
         int var6/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$token$1 */ = 0;
         if (now < tokenExpiresAtMs - 60000) {
            return it;
         }
      }

      if (now < retryTokenAfterMs) {
         return null;
      }

      String html = DesktopCanvasSourcesKt.canvasGet$default("https://music.apple.com/us/browse", null, 2, null);
      List var10000;
      if (html != null) {
         String it = html;
         int var7/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$token$scripts$1 */ = 0;
         var10000 = SequencesKt.toList(
            SequencesKt.distinct(
               SequencesKt.map(Regex.findAll$default(new Regex("/assets/index(?:-legacy)?[~-][A-Za-z0-9_-]+\\.js"), it, 0, 2, null), <unrepresentable>.INSTANCE)
            )
         );
      } else {
         var10000 = null;
      }

      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      for (String path : var10000) {
         String var22 = DesktopCanvasSourcesKt.canvasGet$default("https://music.apple.com" + path, null, 2, null);
         if (var22 != null) {
            String script = var22;
            List candidates = SequencesKt.toList(
               SequencesKt.filter(
                  SequencesKt.mapNotNull(
                     SequencesKt.distinct(
                        SequencesKt.map(
                           Regex.findAll$default(new Regex("ey[A-Za-z0-9_-]+\\.ey[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+"), script, 0, 2, null),
                           <unrepresentable>.INSTANCE
                        )
                     ),
                     DesktopAppleMusicCanvas::token$lambda$2
                  ),
                  DesktopAppleMusicCanvas::token$lambda$3
               )
            );
            if (!candidates.isEmpty()) {
               Iterable $this$firstOrNull$iv = candidates;
               int $i$f$firstOrNull = 0;
               Iterator var13 = $this$firstOrNull$iv.iterator();

               while (true) {
                  if (var13.hasNext()) {
                     Object element$iv = var13.next();
                     Pair it = (Pair)element$iv;
                     int var16/* $VF was: $i$a$-firstOrNull-DesktopAppleMusicCanvas$token$2 */ = 0;
                     if (!INSTANCE.isWebPlayerToken((String)it.getFirst())) {
                        continue;
                     }

                     var23 = element$iv;
                     break;
                  }

                  var23 = null;
                  break;
               }

               Pair var24 = (Pair)var23;
               if ((Pair)var23 == null) {
                  var24 = CollectionsKt.first(candidates);
               }

               Pair var9 = var24;
               String jwt = (String)var9.component1();
               long expiresAt = ((Number)var9.component2()).longValue();
               cachedToken = jwt;
               tokenExpiresAtMs = expiresAt;
               return jwt;
            }
         }
      }

      retryTokenAfterMs = now + 1800000L;
      DesktopTrackLog.INSTANCE.log("canvas: could not read Apple Music's web player token");
      return null;
   }

   private final JsonObject payload(String jwt) {
      DesktopAppleMusicCanvas var2 = this;

      DesktopAppleMusicCanvas $this$payload_u24lambda_u240;
      try {
         $this$payload_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopAppleMusicCanvas$payload$1 */ = 0;
         String var10000 = jwt;
         char[] var5 = new char[]{'.'};
         var10000 = CollectionsKt.getOrNull(StringsKt.split$default(var10000, var5, false, 0, 6, null), 1);
         if (var10000 == null) {
            return null;
         }

         String body = var10000;
         byte[] decoded = Base64.getUrlDecoder().decode(StringsKt.padEnd(body, (body.length() + 3) / 4 * 4, '='));
         Json var14 = DesktopCanvasSourcesKt.access$getCanvasJson$p();
         Intrinsics.checkNotNull(decoded);
         byte[] var12 = decoded;
         Charset var10001 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         Charset var8 = var10001;
         $this$payload_u24lambda_u240 = (DesktopAppleMusicCanvas)Result.constructor_impl/* $VF was: constructor-impl */(
            JsonElementKt.getJsonObject(var14.parseToJsonElement(new String(var12, var8)))
         );
      } catch (Throwable var9) {
         $this$payload_u24lambda_u240 = (DesktopAppleMusicCanvas)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
      }

      Object var10 = $this$payload_u24lambda_u240;
      return (JsonObject)(Result.isFailure_impl/* $VF was: isFailure-impl */(var10) ? null : var10);
   }

   private final Long expiry(String jwt) {
      JsonObject var10000 = this.payload(jwt);
      if (var10000 != null) {
         JsonPrimitive var2 = (JsonElement)var10000.get((Object)"exp");
         if (var2 != null) {
            var2 = JsonElementKt.getJsonPrimitive(var2);
            if (var2 != null) {
               String var4 = JsonElementKt.getContentOrNull(var2);
               if (var4 != null) {
                  Long var5 = StringsKt.toLongOrNull(var4);
                  if (var5 != null) {
                     return var5 * 1000;
                  }
               }
            }
         }
      }

      return null;
   }

   private final boolean isWebPlayerToken(String jwt) {
      boolean var3;
      label38: {
         JsonObject var10000 = this.payload(jwt);
         if (var10000 != null) {
            String var2 = DesktopCanvasSourcesKt.access$text(var10000, "root_https_origin");
            if (var2 != null) {
               var3 = StringsKt.contains$default(var2, "music.apple.com", false, 2, null);
               break label38;
            }
         }

         var3 = false;
      }

      if (!var3) {
         label30: {
            JsonObject var4 = this.payload(jwt);
            if (var4 != null) {
               JsonElement var5 = (JsonElement)var4.get((Object)"root_https_origin");
               if (var5 != null) {
                  String var6 = var5.toString();
                  if (var6 != null) {
                     var3 = StringsKt.contains$default(var6, "music.apple.com", false, 2, null);
                     break label30;
                  }
               }
            }

            var3 = false;
         }

         if (!var3) {
            return false;
         }
      }

      return true;
   }

   private static final String storefront_delegate$lambda$0() {
      String var0 = Locale.getDefault().getCountry();
      String it = var0;
      int var2/* $VF was: $i$a$-takeIf-DesktopAppleMusicCanvas$storefront$2$1 */ = 0;
      String var10000 = it.length() == 2 ? var0 : null;
      if (var10000 != null) {
         it = var10000;
         Locale var4 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         var10000 = it.toLowerCase(var4);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         if (var10000 != null) {
            return var10000;
         }
      }

      return "us";
   }

   private static final String motionUrls$link(JsonObject $video, String key) {
      JsonElement var2 = (JsonElement)$video.get((Object)key);
      if (var2 != null) {
         JsonObject var3 = JsonElementKt.getJsonObject(var2);
         if (var3 != null) {
            JsonObject asset = var3;
            int var7/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$motionUrls$link$1 */ = 0;
            String var10000 = DesktopCanvasSourcesKt.access$text(asset, "video");
            if (var10000 == null) {
               var10000 = DesktopCanvasSourcesKt.access$text(asset, "videoUrl");
               if (var10000 == null) {
                  var10000 = DesktopCanvasSourcesKt.access$text(asset, "hlsUrl");
                  if (var10000 == null) {
                     var10000 = DesktopCanvasSourcesKt.access$text(asset, "url");
                  }
               }
            }

            String var4 = var10000;
            if (var4 != null) {
               String var5 = var4;
               String it = var5;
               var7/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$motionUrls$link$1 */ = 0;
               return !StringsKt.isBlank(it) ? var5 : null;
            }
         }
      }

      return null;
   }

   private static final Pair token$lambda$2(String jwt) {
      Intrinsics.checkNotNullParameter(jwt, "jwt");
      Long var10000 = INSTANCE.expiry(jwt);
      Pair var4;
      if (var10000 != null) {
         long it = var10000.longValue();
         int var3/* $VF was: $i$a$-let-DesktopAppleMusicCanvas$token$candidates$2$1 */ = 0;
         var4 = TuplesKt.to(jwt, it);
      } else {
         var4 = null;
      }

      return var4;
   }

   private static final boolean token$lambda$3(long $now, Pair it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return ((Number)it.getSecond()).longValue() > $now;
   }

   static {
      String[] var0 = new String[]{"deluxe", "expanded", "remastered", "remix", "version", "edit", "mix", "bonus"};
      EDITION_WORDS = CollectionsKt.listOf(var0);
      var0 = new String[]{"playlist", "set list", "essentials", "dj mix", "mixed", "apple music", "today's hits", "session"};
      COMPILATION_MARKERS = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$MoodStation;",
            "",
            "title",
            "",
            "blurb",
            "artworkUrl",
            "motionUrl",
            "url",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
            "getTitle",
            "()Ljava/lang/String;",
            "getBlurb",
            "getArtworkUrl",
            "getMotionUrl",
            "getUrl",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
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
   public static final class MoodStation {
      @NotNull
      private final String title;
      @NotNull
      private final String blurb;
      @Nullable
      private final String artworkUrl;
      @Nullable
      private final String motionUrl;
      @NotNull
      private final String url;
      public static final int $stable;

      public MoodStation(@NotNull String title, @NotNull String blurb, @Nullable String artworkUrl, @Nullable String motionUrl, @NotNull String url) {
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(blurb, "blurb");
         Intrinsics.checkNotNullParameter(url, "url");
         super();
         this.title = title;
         this.blurb = blurb;
         this.artworkUrl = artworkUrl;
         this.motionUrl = motionUrl;
         this.url = url;
      }

      @NotNull
      public final String getTitle() {
         return this.title;
      }

      @NotNull
      public final String getBlurb() {
         return this.blurb;
      }

      @Nullable
      public final String getArtworkUrl() {
         return this.artworkUrl;
      }

      @Nullable
      public final String getMotionUrl() {
         return this.motionUrl;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      @NotNull
      public final String component1() {
         return this.title;
      }

      @NotNull
      public final String component2() {
         return this.blurb;
      }

      @Nullable
      public final String component3() {
         return this.artworkUrl;
      }

      @Nullable
      public final String component4() {
         return this.motionUrl;
      }

      @NotNull
      public final String component5() {
         return this.url;
      }

      @NotNull
      public final DesktopAppleMusicCanvas.MoodStation copy(
         @NotNull String title, @NotNull String blurb, @Nullable String artworkUrl, @Nullable String motionUrl, @NotNull String url
      ) {
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(blurb, "blurb");
         Intrinsics.checkNotNullParameter(url, "url");
         return new DesktopAppleMusicCanvas.MoodStation(title, blurb, artworkUrl, motionUrl, url);
      }

      @NotNull
      @Override
      public String toString() {
         return "MoodStation(title="
            + this.title
            + ", blurb="
            + this.blurb
            + ", artworkUrl="
            + this.artworkUrl
            + ", motionUrl="
            + this.motionUrl
            + ", url="
            + this.url
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.title.hashCode();
         result = result * 31 + this.blurb.hashCode();
         result = result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
         result = result * 31 + (this.motionUrl == null ? 0 : this.motionUrl.hashCode());
         return result * 31 + this.url.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopAppleMusicCanvas.MoodStation var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual(this.blurb, var2.blurb)) {
            return false;
         } else if (!Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.motionUrl, var2.motionUrl) ? false : Intrinsics.areEqual(this.url, var2.url);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$PageHit;",
            "",
            "title",
            "",
            "subtitle",
            "artworkUrl",
            "url",
            "releaseDate",
            "<init>",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
            "getTitle",
            "()Ljava/lang/String;",
            "getSubtitle",
            "getArtworkUrl",
            "getUrl",
            "getReleaseDate",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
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
   public static final class PageHit {
      @NotNull
      private final String title;
      @NotNull
      private final String subtitle;
      @Nullable
      private final String artworkUrl;
      @NotNull
      private final String url;
      @NotNull
      private final String releaseDate;
      public static final int $stable;

      public PageHit(@NotNull String title, @NotNull String subtitle, @Nullable String artworkUrl, @NotNull String url, @NotNull String releaseDate) {
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(subtitle, "subtitle");
         Intrinsics.checkNotNullParameter(url, "url");
         Intrinsics.checkNotNullParameter(releaseDate, "releaseDate");
         super();
         this.title = title;
         this.subtitle = subtitle;
         this.artworkUrl = artworkUrl;
         this.url = url;
         this.releaseDate = releaseDate;
      }

      @NotNull
      public final String getTitle() {
         return this.title;
      }

      @NotNull
      public final String getSubtitle() {
         return this.subtitle;
      }

      @Nullable
      public final String getArtworkUrl() {
         return this.artworkUrl;
      }

      @NotNull
      public final String getUrl() {
         return this.url;
      }

      @NotNull
      public final String getReleaseDate() {
         return this.releaseDate;
      }

      @NotNull
      public final String component1() {
         return this.title;
      }

      @NotNull
      public final String component2() {
         return this.subtitle;
      }

      @Nullable
      public final String component3() {
         return this.artworkUrl;
      }

      @NotNull
      public final String component4() {
         return this.url;
      }

      @NotNull
      public final String component5() {
         return this.releaseDate;
      }

      @NotNull
      public final DesktopAppleMusicCanvas.PageHit copy(
         @NotNull String title, @NotNull String subtitle, @Nullable String artworkUrl, @NotNull String url, @NotNull String releaseDate
      ) {
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(subtitle, "subtitle");
         Intrinsics.checkNotNullParameter(url, "url");
         Intrinsics.checkNotNullParameter(releaseDate, "releaseDate");
         return new DesktopAppleMusicCanvas.PageHit(title, subtitle, artworkUrl, url, releaseDate);
      }

      @NotNull
      @Override
      public String toString() {
         return "PageHit(title="
            + this.title
            + ", subtitle="
            + this.subtitle
            + ", artworkUrl="
            + this.artworkUrl
            + ", url="
            + this.url
            + ", releaseDate="
            + this.releaseDate
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.title.hashCode();
         result = result * 31 + this.subtitle.hashCode();
         result = result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
         result = result * 31 + this.url.hashCode();
         return result * 31 + this.releaseDate.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DesktopAppleMusicCanvas.PageHit var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subtitle, var2.subtitle)) {
            return false;
         } else if (!Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.url, var2.url) ? false : Intrinsics.areEqual(this.releaseDate, var2.releaseDate);
         }
      }
   }
}
