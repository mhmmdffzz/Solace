package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.Song;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Base64.Encoder;
import java.util.Map.Entry;
import java.util.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014J\u0014\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0014J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u001a\u001a\u00020\rH\u0002J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\u0014\u0010\u001e\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\u0014\u0010!\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0002\b#J\u001b\u0010$\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0002\b%J\u0019\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0'H\u0000¢\u0006\u0002\b(J!\u0010)\u001a\u00020\u000f2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0'H\u0000¢\u0006\u0002\b+J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\u0014\u0010-\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0014J\u0014\u00100\u001a\u00020\u000f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0014J\u0016\u00101\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00103\u001a\u000202J\u0016\u00104\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00105\u001a\u000202J\u0016\u00106\u001a\u0002072\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00103\u001a\u000207J\u0016\u00108\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00105\u001a\u000207J\u0016\u00109\u001a\u00020:2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00103\u001a\u00020:J\u0016\u0010;\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00105\u001a\u00020:J\u000e\u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020\rJ\u0016\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\r2\u0006\u0010?\u001a\u000202J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u0014H\u0000¢\u0006\u0002\bBJ\u001b\u0010C\u001a\u00020\u000f2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u0014H\u0000¢\u0006\u0002\bEJ\r\u0010F\u001a\u00020GH\u0000¢\u0006\u0002\bHJ\u0015\u0010I\u001a\u00020\u000f2\u0006\u00105\u001a\u00020GH\u0000¢\u0006\u0002\bJJ\u0018\u0010K\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u00103\u001a\u00020\rJ\u0016\u0010L\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ\u0006\u0010M\u001a\u00020\rJ\u000e\u0010N\u001a\b\u0012\u0004\u0012\u00020A0\u0014H\u0002J\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u001e\u0010P\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014H\u0002J\u0016\u0010Q\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u001e\u0010R\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0002J\u0010\u0010T\u001a\u00020\r2\u0006\u0010U\u001a\u00020\u001dH\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010\u001d2\u0006\u00105\u001a\u00020\rH\u0002J\u0012\u0010W\u001a\u0004\u0018\u00010/2\u0006\u00105\u001a\u00020\rH\u0002J\u0010\u0010X\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002J\u0010\u0010Y\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006[",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "",
         "<init>",
         "()V",
         "preferences",
         "Ljava/util/prefs/Preferences;",
         "kotlin.jvm.PlatformType",
         "getPreferences$desktopApp",
         "()Ljava/util/prefs/Preferences;",
         "sourceJson",
         "Lkotlinx/serialization/json/Json;",
         "likedIds",
         "",
         "",
         "saveLikedIds",
         "",
         "ids",
         "dislikedIds",
         "saveDislikedIds",
         "lyricsSourceOrder",
         "",
         "saveLyricsSourceOrder",
         "names",
         "lyricsEnabledSources",
         "saveLyricsEnabledSources",
         "readNames",
         "key",
         "UNSET",
         "history",
         "Lcom/music/bitchord/data/model/Song;",
         "saveHistory",
         "songs",
         "queue",
         "saveQueue",
         "originalVersionIds",
         "originalVersionIds$desktopApp",
         "saveOriginalVersionIds",
         "saveOriginalVersionIds$desktopApp",
         "sourcePins",
         "",
         "sourcePins$desktopApp",
         "saveSourcePins",
         "pins",
         "saveSourcePins$desktopApp",
         "downloads",
         "saveDownloads",
         "playlists",
         "Lcom/music/bitchord/desktop/DesktopPlaylist;",
         "savePlaylists",
         "boolean",
         "",
         "default",
         "saveBoolean",
         "value",
         "int",
         "",
         "saveInt",
         "float",
         "",
         "saveFloat",
         "sourceEnabled",
         "sourceId",
         "saveSourceEnabled",
         "enabled",
         "sourceConfigs",
         "Lcom/music/bitchord/desktop/DesktopSourceConfig;",
         "sourceConfigs$desktopApp",
         "saveSourceConfigs",
         "configs",
         "saveSourceConfigs$desktopApp",
         "audioQuality",
         "Lcom/music/bitchord/desktop/DesktopAudioQuality;",
         "audioQuality$desktopApp",
         "saveAudioQuality",
         "saveAudioQuality$desktopApp",
         "string",
         "saveString",
         "moduleIndexUrl",
         "migrateLegacySources",
         "readSongs",
         "writeSongs",
         "readLines",
         "writeLines",
         "lines",
         "encodeSong",
         "song",
         "decodeSong",
         "decodePlaylist",
         "encode",
         "decode",
         "Companion",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopPersistence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPersistence.kt\ncom/music/bitchord/desktop/DesktopPersistence\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,364:1\n1739#2:365\n1814#2,3:366\n1739#2:369\n1814#2,3:370\n777#2:373\n873#2,2:374\n832#2:376\n862#2,2:377\n1739#2:379\n1814#2,3:380\n777#2:383\n873#2,2:384\n1795#2,10:386\n2068#2:396\n2069#2:398\n1805#2:399\n1795#2,10:404\n2068#2:414\n2069#2:416\n1805#2:417\n1739#2:418\n1814#2,3:419\n832#2:424\n862#2,2:425\n2945#2,3:427\n2945#2,3:430\n1739#2:433\n1814#2,3:434\n1739#2:437\n1814#2,3:438\n296#2,2:442\n1795#2,10:444\n2068#2:454\n2069#2:456\n1805#2:457\n1739#2:458\n1814#2,3:459\n777#2:462\n873#2,2:463\n1739#2:465\n1814#2,3:466\n777#2:470\n873#2,2:471\n1795#2,10:473\n2068#2:483\n2069#2:485\n1805#2:486\n1#3:397\n1#3:415\n1#3:422\n1#3:455\n1#3:469\n1#3:484\n1#3:487\n129#4:400\n158#4,3:401\n222#5:423\n205#5:441\n*S KotlinDebug\n*F\n+ 1 DesktopPersistence.kt\ncom/music/bitchord/desktop/DesktopPersistence\n*L\n42#1:365\n42#1:366,3\n45#1:369\n45#1:370,3\n45#1:373\n45#1:374,2\n47#1:376\n47#1:377,2\n61#1:379\n61#1:380,3\n61#1:383\n61#1:384,2\n83#1:386,10\n83#1:396\n83#1:398\n83#1:399\n97#1:404,10\n97#1:414\n97#1:416\n97#1:417\n99#1:418\n99#1:419,3\n143#1:424\n143#1:425,2\n145#1:427,3\n154#1:430,3\n161#1:433\n161#1:434,3\n174#1:437\n174#1:438,3\n217#1:442,2\n233#1:444,10\n233#1:454\n233#1:456\n233#1:457\n236#1:458\n236#1:459,3\n241#1:462\n241#1:463,2\n268#1:465\n268#1:466,3\n298#1:470\n298#1:471,2\n298#1:473,10\n298#1:483\n298#1:485\n298#1:486\n83#1:397\n97#1:415\n233#1:455\n298#1:484\n91#1:400\n91#1:401,3\n130#1:423\n181#1:441\n*E\n"
)
public final class DesktopPersistence {
   @NotNull
   private static final DesktopPersistence.Companion Companion = new DesktopPersistence.Companion(null);
   private final Preferences preferences = Preferences.userRoot().node("com.music.bitchord.desktop");
   @NotNull
   private final Json sourceJson = JsonKt.Json$default(null, DesktopPersistence::sourceJson$lambda$0, 1, null);
   @NotNull
   private final String UNSET = "\u0000unset";
   public static final int $stable = 8;
   @Deprecated
   @NotNull
   public static final String KEY_LIKED_IDS = "liked_ids";
   @Deprecated
   @NotNull
   public static final String KEY_DISLIKED_IDS = "disliked_ids";
   @Deprecated
   @NotNull
   public static final String KEY_HISTORY = "history";
   @Deprecated
   @NotNull
   public static final String KEY_QUEUE = "queue";
   @Deprecated
   @NotNull
   public static final String KEY_DOWNLOADS = "downloads";
   @Deprecated
   @NotNull
   public static final String KEY_PLAYLISTS = "playlists";
   @Deprecated
   @NotNull
   public static final String KEY_MODULE_INDEX_URL = "module_index_url";
   @NotNull
   private static final String KEY_ORIGINAL_VERSIONS = "original_versions";
   @NotNull
   private static final String KEY_SOURCE_PINS = "source_pins";
   @NotNull
   private static final String KEY_AUDIO_QUALITY = "audio_quality";
   @NotNull
   private static final String KEY_AUDIO_QUALITY_RUNGS = "audio_quality_rungs";
   @Deprecated
   @NotNull
   public static final String KEY_SOURCE_CONFIGS = "source_configs";
   @Deprecated
   @NotNull
   public static final String KEY_SOURCE_CONFIGS_PROTECTED = "source_configs_dpapi_v1";
   @Deprecated
   public static final int MAX_HISTORY = 100;
   @Deprecated
   public static final int MAX_QUEUE = 200;
   @Deprecated
   @NotNull
   public static final String DELIMITER = "|";
   @Deprecated
   @NotNull
   public static final String PLAYLIST_DELIMITER = "#";
   @Deprecated
   @NotNull
   public static final String SONG_DELIMITER = ";";

   public final Preferences getPreferences$desktopApp() {
      return this.preferences;
   }

   @NotNull
   public final Set<String> likedIds() {
      return CollectionsKt.toSet(this.readLines("liked_ids"));
   }

   public final void saveLikedIds(@NotNull Set<String> ids) {
      Intrinsics.checkNotNullParameter(ids, "ids");
      this.writeLines("liked_ids", CollectionsKt.toList(ids));
   }

   @NotNull
   public final Set<String> dislikedIds() {
      return CollectionsKt.toSet(this.readLines("disliked_ids"));
   }

   public final void saveDislikedIds(@NotNull Set<String> ids) {
      Intrinsics.checkNotNullParameter(ids, "ids");
      this.writeLines("disliked_ids", CollectionsKt.toList(ids));
   }

   @NotNull
   public final List<String> lyricsSourceOrder() {
      return DesktopLyricsClient.INSTANCE.orderFor$desktopApp(this.readNames("lyrics_source_order"));
   }

   public final void saveLyricsSourceOrder(@NotNull List<String> names) {
      Intrinsics.checkNotNullParameter(names, "names");
      this.saveString("lyrics_source_order", CollectionsKt.joinToString$default(names, ",", null, null, 0, null, null, 62, null));
   }

   @NotNull
   public final Set<String> lyricsEnabledSources() {
      Iterable $this$map$iv = DesktopLyricsClient.INSTANCE.getSources$desktopApp();
      int $i$f$map = 0;
      Iterable $this$map$ivx = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$map$ivx) {
         DesktopLyricsClient.Source $i$f$filterNotTo = (DesktopLyricsClient.Source)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopPersistence$lyricsEnabledSources$known$1 */ = 0;
         var14.add($i$f$filterNotTo.getName());
      }

      List known = (List)destination$iv$iv;
      String stored = this.string("lyrics_sources", this.UNSET);
      if (Intrinsics.areEqual(stored, this.UNSET)) {
         return CollectionsKt.toSet(known);
      }

      CharSequence var10000 = stored;
      char[] var17 = new char[]{','};
      $this$map$ivx = StringsKt.split$default(var10000, var17, false, 0, 6, null);
      int $i$f$mapx = 0;
      Iterable var24 = $this$map$ivx;
      var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
      int $i$f$mapTox = 0;

      for (Object item$iv$iv : var24) {
         String element$iv$iv = (String)item$iv$iv;
         Collection var43 = destination$iv$ivx;
         int var12/* $VF was: $i$a$-map-DesktopPersistence$lyricsEnabledSources$ticked$1 */ = 0;
         var43.add(StringsKt.trim(element$iv$iv).toString());
      }

      $this$map$ivx = (Iterable & List)destination$iv$ivx;
      int $i$f$filter = 0;
      Iterable var25 = $this$map$ivx;
      destination$iv$ivx = new ArrayList();
      $i$f$mapTox = 0;

      for (Object element$iv$iv : var25) {
         String p0 = (String)element$iv$iv;
         int var41/* $VF was: $i$a$-filter-DesktopPersistence$lyricsEnabledSources$ticked$2 */ = 0;
         if (!StringsKt.isBlank(p0)) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      Set ticked = CollectionsKt.toSet((Iterable & List)destination$iv$ivx);
      $this$map$ivx = CollectionsKt.toSet(this.readNames("lyrics_sources_seen"));
      Iterable var23 = known;
      Set var44 = ticked;
      $i$f$mapTo = 0;
      destination$iv$ivx = var23;
      var destination$iv$ivxx = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : destination$iv$ivx) {
         String it = (String)element$iv$iv;
         int var13/* $VF was: $i$a$-filterNot-DesktopPersistence$lyricsEnabledSources$1 */ = 0;
         if (!$this$map$ivx.contains(it)) {
            destination$iv$ivxx.add(element$iv$iv);
         }
      }

      return SetsKt.plus(var44, destination$iv$ivxx);
   }

   public final void saveLyricsEnabledSources(@NotNull Set<String> names) {
      Intrinsics.checkNotNullParameter(names, "names");
      this.saveString("lyrics_sources", CollectionsKt.joinToString$default(names, ",", null, null, 0, null, null, 62, null));
      this.saveString(
         "lyrics_sources_seen",
         CollectionsKt.joinToString$default(
            DesktopLyricsClient.INSTANCE.getSources$desktopApp(), ",", null, null, 0, null, DesktopPersistence::saveLyricsEnabledSources$lambda$0, 30, null
         )
      );
   }

   private final List<String> readNames(String key) {
      CharSequence var10000 = this.string(key, "");
      char[] $this$filter$iv = new char[]{','};
      Iterable $this$map$iv = StringsKt.split$default(var10000, $this$filter$iv, false, 0, 6, null);
      int $i$f$map = 0;
      Iterable $this$filterTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         String p0 = (String)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopPersistence$readNames$1 */ = 0;
         var11.add(StringsKt.trim(p0).toString());
      }

      var var13 = (Iterable & List)destination$iv$iv;
      $i$f$map = 0;
      $this$filterTo$iv$iv = var13;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String p0 = (String)element$iv$iv;
         int var21/* $VF was: $i$a$-filter-DesktopPersistence$readNames$2 */ = 0;
         if (!StringsKt.isBlank(p0)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   @NotNull
   public final List<Song> history() {
      return this.readSongs("history");
   }

   public final void saveHistory(@NotNull List<Song> songs) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      this.writeSongs("history", CollectionsKt.take(songs, 100));
   }

   @NotNull
   public final List<Song> queue() {
      return this.readSongs("queue");
   }

   public final void saveQueue(@NotNull List<Song> songs) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      this.writeSongs("queue", CollectionsKt.take(songs, 200));
   }

   @NotNull
   public final Set<String> originalVersionIds$desktopApp() {
      return CollectionsKt.toSet(this.readLines("original_versions"));
   }

   public final void saveOriginalVersionIds$desktopApp(@NotNull Set<String> ids) {
      Intrinsics.checkNotNullParameter(ids, "ids");
      this.writeLines("original_versions", CollectionsKt.toList(ids));
   }

   @NotNull
   public final Map<String, String> sourcePins$desktopApp() {
      Iterable $this$mapNotNull$iv = this.readLines("source_pins");
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var11/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String line = (String)element$iv$iv;
         int var13/* $VF was: $i$a$-mapNotNull-DesktopPersistence$sourcePins$1 */ = 0;
         String videoId = StringsKt.substringBefore(line, '\t', "");
         String sourceId = StringsKt.substringAfter(line, '\t', "");
         Pair var10000 = !StringsKt.isBlank(videoId) && !StringsKt.isBlank(sourceId) ? TuplesKt.to(videoId, sourceId) : null;
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var17/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return MapsKt.toMap(destination$iv$iv);
   }

   public final void saveSourcePins$desktopApp(@NotNull Map<String, String> pins) {
      Intrinsics.checkNotNullParameter(pins, "pins");
      Map $this$map$iv = pins;
      String var14 = "source_pins";
      DesktopPersistence var13 = this;
      int $i$f$map = 0;
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());
      int $i$f$mapTo = 0;

      for (Entry item$iv$iv : $this$mapTo$iv$iv.entrySet()) {
         Entry var9 = item$iv$iv;
         Collection var15 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopPersistence$saveSourcePins$1 */ = 0;
         String videoId = (String)var9.getKey();
         String sourceId = (String)var9.getValue();
         var15.add(videoId + "\t" + sourceId);
      }

      List var16 = (List)destination$iv$iv;
      var13.writeLines(var14, var16);
   }

   @NotNull
   public final List<Song> downloads() {
      return this.readSongs("downloads");
   }

   public final void saveDownloads(@NotNull List<Song> songs) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      this.writeSongs("downloads", songs);
   }

   @NotNull
   public final List<DesktopPlaylist> playlists() {
      Iterable $this$mapNotNull$iv = this.readLines("playlists");
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var11/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String p0 = (String)element$iv$iv;
         int var13/* $VF was: $i$a$-mapNotNull-DesktopPersistence$playlists$1 */ = 0;
         DesktopPlaylist var10000 = this.decodePlaylist(p0);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var15/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<DesktopPlaylist>)destination$iv$iv;
   }

   public final void savePlaylists(@NotNull List<DesktopPlaylist> playlists) {
      Intrinsics.checkNotNullParameter(playlists, "playlists");
      Iterable $this$map$iv = playlists;
      String var12 = "playlists";
      DesktopPersistence var11 = this;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         DesktopPlaylist p0 = (DesktopPlaylist)item$iv$iv;
         Collection var13 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-DesktopPersistence$savePlaylists$1 */ = 0;
         var13.add(DesktopPersistenceKt.access$toPreferenceLine(p0));
      }

      List var14 = (List)destination$iv$iv;
      var11.writeLines(var12, var14);
   }

   public final boolean boolean(@NotNull String key, boolean var2) {
      Intrinsics.checkNotNullParameter(key, "key");
      return this.preferences.getBoolean(key, default);
   }

   public final void saveBoolean(@NotNull String key, boolean value) {
      Intrinsics.checkNotNullParameter(key, "key");
      this.preferences.putBoolean(key, value);
   }

   public final int int(@NotNull String key, int var2) {
      Intrinsics.checkNotNullParameter(key, "key");
      return this.preferences.getInt(key, default);
   }

   public final void saveInt(@NotNull String key, int value) {
      Intrinsics.checkNotNullParameter(key, "key");
      this.preferences.putInt(key, value);
   }

   public final float float(@NotNull String key, float var2) {
      Intrinsics.checkNotNullParameter(key, "key");
      return this.preferences.getFloat(key, default);
   }

   public final void saveFloat(@NotNull String key, float value) {
      Intrinsics.checkNotNullParameter(key, "key");
      this.preferences.putFloat(key, value);
   }

   public final boolean sourceEnabled(@NotNull String sourceId) {
      Intrinsics.checkNotNullParameter(sourceId, "sourceId");
      return this.boolean("source_" + sourceId + "_enabled", true);
   }

   public final void saveSourceEnabled(@NotNull String sourceId, boolean enabled) {
      Intrinsics.checkNotNullParameter(sourceId, "sourceId");
      this.saveBoolean("source_" + sourceId + "_enabled", enabled);
   }

   @NotNull
   public final List<DesktopSourceConfig> sourceConfigs$desktopApp() {
      String protected;
      String var69;
      DesktopPreferenceChunks var10000 = DesktopPreferenceChunks.INSTANCE;
      Preferences var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      protected = var10000.read(var10001, "source_configs_dpapi_v1");
      DesktopPreferenceChunks var68 = DesktopPreferenceChunks.INSTANCE;
      var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      String legacy = var68.read(var10001, "source_configs");
      label171:
      if (protected != null) {
         DesktopPersistence initial = this;

         DesktopPersistence $this$sourceConfigs_u24lambda_u240;
         try {
            $this$sourceConfigs_u24lambda_u240 = initial;
            int var7/* $VF was: $i$a$-runCatching-DesktopPersistence$sourceConfigs$raw$1 */ = 0;
            $this$sourceConfigs_u24lambda_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(
               Base64.getDecoder().decode(protected)
            );
         } catch (Throwable var19) {
            $this$sourceConfigs_u24lambda_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var19));
         }

         byte[] var21 = (byte[])$this$sourceConfigs_u24lambda_u240;
         byte[] stored = Result.isFailure_impl/* $VF was: isFailure-impl */(var21) ? null : var21;
         if (stored != null) {
            $this$sourceConfigs_u24lambda_u240 = stored;
            DesktopWindowsCrypto var31 = DesktopWindowsCrypto.INSTANCE;
            byte[] p0 = (byte[])$this$sourceConfigs_u24lambda_u240;
            int var9/* $VF was: $i$a$-let-DesktopPersistence$sourceConfigs$raw$2 */ = 0;
            var21 = var31.unprotect(p0);
            if (var21 != null) {
               $this$sourceConfigs_u24lambda_u240 = var21;
               Charset var70 = StandardCharsets.UTF_8;
               Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
               Charset var32 = var70;
               var69 = new String((byte[])$this$sourceConfigs_u24lambda_u240, var32);
               break label171;
            }
         }

         var69 = null;
      } else {
         var69 = legacy;
      }

      String raw = var69;
      List var71;
      if (raw != null) {
         String it = raw;
         int var33/* $VF was: $i$a$-let-DesktopPersistence$sourceConfigs$stored$1 */ = 0;
         DesktopPersistence var37 = this;

         DesktopPersistence $this$sourceConfigs_u24lambda_u241_u240;
         try {
            $this$sourceConfigs_u24lambda_u241_u240 = var37;
            int var10/* $VF was: $i$a$-runCatching-DesktopPersistence$sourceConfigs$stored$1$1 */ = 0;
            Json destination$iv$iv = $this$sourceConfigs_u24lambda_u241_u240.sourceJson;
            String string$iv = it;
            int $i$f$decodeFromString = 0;
            destination$iv$iv.getSerializersModule();
            $this$sourceConfigs_u24lambda_u241_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(
               destination$iv$iv.decodeFromString(new ArrayListSerializer<>(DesktopSourceConfig.Companion.serializer()), string$iv)
            );
         } catch (Throwable var18) {
            $this$sourceConfigs_u24lambda_u241_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var18));
         }

         Object var38 = $this$sourceConfigs_u24lambda_u241_u240;
         var71 = (List)(Result.isFailure_impl/* $VF was: isFailure-impl */(var38) ? null : var38);
      } else {
         var71 = null;
      }

      List stored = var71;
      if ((raw != null || protected != null) && stored == null) {
         DesktopTrackLog.INSTANCE.log("stored sources could not be read; leaving them untouched");
         DesktopSourceConfig[] var24 = new DesktopSourceConfig[]{
            new DesktopSourceConfig("jiosaavn", DesktopSourceKind.JIOSAAVN, null, null, this.sourceEnabled("jiosaavn"), false, 44, null),
            new DesktopSourceConfig("youtube", DesktopSourceKind.YOUTUBE, null, null, false, false, 60, null)
         };
         return CollectionsKt.listOf(var24);
      }

      List var72 = stored;
      if (stored == null) {
         var72 = this.migrateLegacySources();
      }

      List withBuiltIns = var72;
      int $i$f$filterNot = 0;
      List $this$sourceConfigs_u24lambda_u243 = withBuiltIns;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : $this$sourceConfigs_u24lambda_u243) {
         DesktopSourceConfig it = (DesktopSourceConfig)element$iv$iv;
         int var14/* $VF was: $i$a$-filterNot-DesktopPersistence$sourceConfigs$initial$1 */ = 0;
         if (it.getKind() != DesktopSourceKind.MODULE) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List initial = (List)destination$iv$iv;
      List var35 = CollectionsKt.toMutableList(initial);
      $this$sourceConfigs_u24lambda_u243 = var35;
      int var45/* $VF was: $i$a$-apply-DesktopPersistence$sourceConfigs$withBuiltIns$1 */ = 0;
      var $this$none$iv = $this$sourceConfigs_u24lambda_u243;
      int $i$f$none = 0;
      boolean var73;
      if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
         var73 = true;
      } else {
         label187: {
            for (Object element$iv : $this$none$iv) {
               DesktopSourceConfig it = (DesktopSourceConfig)element$iv;
               int var15/* $VF was: $i$a$-none-DesktopPersistence$sourceConfigs$withBuiltIns$1$1 */ = 0;
               if (it.getKind() == DesktopSourceKind.JIOSAAVN) {
                  var73 = false;
                  break label187;
               }
            }

            var73 = true;
         }
      }

      if (var73) {
         $this$sourceConfigs_u24lambda_u243.add(
            new DesktopSourceConfig("jiosaavn", DesktopSourceKind.JIOSAAVN, null, null, this.sourceEnabled("jiosaavn"), false, 44, null)
         );
      }

      var $this$none$ivx = $this$sourceConfigs_u24lambda_u243;
      $i$f$none = 0;
      boolean var74;
      if ($this$none$ivx instanceof Collection && ((Collection)$this$none$ivx).isEmpty()) {
         var74 = true;
      } else {
         label188: {
            for (Object element$iv : $this$none$ivx) {
               DesktopSourceConfig it = (DesktopSourceConfig)element$iv;
               int var66/* $VF was: $i$a$-none-DesktopPersistence$sourceConfigs$withBuiltIns$1$2 */ = 0;
               if (it.getKind() == DesktopSourceKind.YOUTUBE) {
                  var74 = false;
                  break label188;
               }
            }

            var74 = true;
         }
      }

      if (var74) {
         $this$sourceConfigs_u24lambda_u243.add(new DesktopSourceConfig("youtube", DesktopSourceKind.YOUTUBE, null, null, false, false, 60, null));
      }

      withBuiltIns = var35;
      Iterable $this$map$iv = withBuiltIns;
      int $i$f$map = 0;
      Iterable var50 = $this$map$iv;
      var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var50) {
         DesktopSourceConfig var67 = (DesktopSourceConfig)item$iv$iv;
         Collection var17 = destination$iv$ivx;
         int var16/* $VF was: $i$a$-map-DesktopPersistence$sourceConfigs$normalized$1 */ = 0;
         var17.add(
            var67.getKind() == DesktopSourceKind.YOUTUBE && !var67.getEnabled()
               ? DesktopSourceConfig.copy$default(var67, null, null, null, null, true, false, 47, null)
               : var67
         );
      }

      List normalized = DesktopSourceConfigKt.inSourceOrder((List<DesktopSourceConfig>)destination$iv$ivx);
      if (stored == null || !Intrinsics.areEqual(normalized, stored) || DesktopPlatform.INSTANCE.isWindows() && protected == null) {
         this.saveSourceConfigs$desktopApp(normalized);
         if (DesktopPlatform.INSTANCE.isWindows() && stored == null) {
            DesktopPreferenceChunks var75 = DesktopPreferenceChunks.INSTANCE;
            var10001 = this.preferences;
            Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
            var75.remove(var10001, "module_index_url");
         }
      }

      return normalized;
   }

   public final void saveSourceConfigs$desktopApp(@NotNull List<DesktopSourceConfig> configs) {
      Intrinsics.checkNotNullParameter(configs, "configs");
      Iterable $this$map$iv = configs;
      int $i$f$map = 0;
      Iterable value$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : value$iv) {
         DesktopSourceConfig config = (DesktopSourceConfig)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int var11/* $VF was: $i$a$-map-DesktopPersistence$saveSourceConfigs$normalized$1 */ = 0;
         var12.add(
            config.getKind() == DesktopSourceKind.ADDON
               ? DesktopSourceConfig.copy$default(
                  config, null, null, null, DesktopAddonClient.Companion.normalizeBase(config.getBaseUrl()), false, false, 55, null
               )
               : config
         );
      }

      List normalized = (List)destination$iv$iv;
      Json var14 = this.sourceJson;
      Object value$ivx = normalized;
      int $i$f$encodeToString = 0;
      var14.getSerializersModule();
      String raw = var14.encodeToString(new ArrayListSerializer<>(DesktopSourceConfig.Companion.serializer()), (List<? extends DesktopSourceConfig>)value$ivx);
      if (DesktopPlatform.INSTANCE.isWindows()) {
         DesktopWindowsCrypto var10000 = DesktopWindowsCrypto.INSTANCE;
         String var18 = raw;
         Charset var10001 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         byte[] var23 = var18.getBytes(var10001);
         Intrinsics.checkNotNullExpressionValue(var23, "getBytes(...)");
         byte[] var19 = var10000.protect(var23);
         if (var19 == null) {
            throw new IllegalStateException("Windows could not protect the configured source credentials".toString());
         }

         byte[] sealed = var19;
         DesktopPreferenceChunks var20 = DesktopPreferenceChunks.INSTANCE;
         Preferences var24 = this.preferences;
         Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
         String var10003 = Base64.getEncoder().encodeToString(sealed);
         Intrinsics.checkNotNullExpressionValue(var10003, "encodeToString(...)");
         var20.write(var24, "source_configs_dpapi_v1", var10003);
         DesktopPreferenceChunks var21 = DesktopPreferenceChunks.INSTANCE;
         Preferences var25 = this.preferences;
         Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
         var21.remove(var25, "source_configs");
      } else {
         DesktopPreferenceChunks var22 = DesktopPreferenceChunks.INSTANCE;
         Preferences var26 = this.preferences;
         Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
         var22.write(var26, "source_configs", raw);
      }
   }

   @NotNull
   public final DesktopAudioQuality audioQuality$desktopApp() {
      return DesktopAudioQuality.Companion.stored(this.preferences.get("audio_quality", null), this.preferences.getBoolean("audio_quality_rungs", false));
   }

   public final void saveAudioQuality$desktopApp(@NotNull DesktopAudioQuality value) {
      Intrinsics.checkNotNullParameter(value, "value");
      this.preferences.put("audio_quality", value.name());
      this.preferences.putBoolean("audio_quality_rungs", true);
      DesktopPersistence var2 = this;

      try {
         DesktopPersistence $this$saveAudioQuality_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopPersistence$saveAudioQuality$1 */ = 0;
         $this$saveAudioQuality_u24lambda_u240.preferences.flush();
         $this$saveAudioQuality_u24lambda_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object $this$saveAudioQuality_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var5));
      }
   }

   @NotNull
   public final String string(@NotNull String key, @NotNull String var2) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(default, "default");
      DesktopPreferenceChunks var10000 = DesktopPreferenceChunks.INSTANCE;
      Preferences var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      String var3 = var10000.read(var10001, key);
      if (var3 == null) {
         var3 = default;
      }

      return var3;
   }

   public final void saveString(@NotNull String key, @NotNull String value) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(value, "value");
      DesktopPreferenceChunks var10000 = DesktopPreferenceChunks.INSTANCE;
      Preferences var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      var10000.write(var10001, key, value);
   }

   @NotNull
   public final String moduleIndexUrl() {
      Iterable $this$firstOrNull$iv = this.sourceConfigs$desktopApp();
      int $i$f$firstOrNull = 0;
      Iterator var3 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var3.hasNext()) {
            Object element$iv = var3.next();
            DesktopSourceConfig it = (DesktopSourceConfig)element$iv;
            int var6/* $VF was: $i$a$-firstOrNull-DesktopPersistence$moduleIndexUrl$1 */ = 0;
            if (it.getKind() != DesktopSourceKind.CUSTOM_MODULE) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      String var7 = (DesktopSourceConfig)var10000 != null ? ((DesktopSourceConfig)var10000).getBaseUrl() : null;
      if (var7 == null) {
         var7 = "";
      }

      return var7;
   }

   private final List<DesktopSourceConfig> migrateLegacySources() {
      String legacyUrl = StringsKt.trim(string$default(this, "module_index_url", null, 2, null)).toString();
      return StringsKt.isBlank(legacyUrl)
         ? CollectionsKt.emptyList()
         : CollectionsKt.listOf(
            new DesktopSourceConfig("custom-module", DesktopSourceKind.CUSTOM_MODULE, null, legacyUrl, this.sourceEnabled("module"), false, 36, null)
         );
   }

   private final List<Song> readSongs(String key) {
      Iterable $this$mapNotNull$iv = this.readLines(key);
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var12/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String p0 = (String)element$iv$iv;
         int var14/* $VF was: $i$a$-mapNotNull-DesktopPersistence$readSongs$1 */ = 0;
         Song var10000 = this.decodeSong(p0);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var16/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<Song>)destination$iv$iv;
   }

   private final void writeSongs(String key, List<Song> songs) {
      Iterable $this$map$iv = songs;
      String var13 = key;
      DesktopPersistence var12 = this;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Song p0 = (Song)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int var11/* $VF was: $i$a$-map-DesktopPersistence$writeSongs$1 */ = 0;
         var14.add(this.encodeSong(p0));
      }

      List var15 = (List)destination$iv$iv;
      var12.writeLines(var13, var15);
   }

   private final List<String> readLines(String key) {
      DesktopPreferenceChunks var10000 = DesktopPreferenceChunks.INSTANCE;
      Preferences var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      String var12 = var10000.read(var10001, key);
      if (var12 == null) {
         var12 = "";
      }

      CharSequence var13 = var12;
      char[] $this$filter$iv = new char[]{'\n'};
      Iterable var11 = StringsKt.split$default(var13, $this$filter$iv, false, 0, 6, null);
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = var11;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String p0 = (String)element$iv$iv;
         int var10/* $VF was: $i$a$-filter-DesktopPersistence$readLines$1 */ = 0;
         if (!StringsKt.isBlank(p0)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<String>)destination$iv$iv;
   }

   private final void writeLines(String key, List<String> lines) {
      DesktopPreferenceChunks var10000 = DesktopPreferenceChunks.INSTANCE;
      Preferences var10001 = this.preferences;
      Intrinsics.checkNotNullExpressionValue(this.preferences, "preferences");
      var10000.write(var10001, key, CollectionsKt.joinToString$default(lines, "\n", null, null, 0, null, null, 62, null));
   }

   private final String encodeSong(Song song) {
      String[] var2 = new String[18];
      var2[0] = song.getVideoId();
      var2[1] = song.getTitle();
      var2[2] = song.getArtist();
      String var10002 = song.getThumbnailUrl();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[3] = var10002;
      var10002 = song.getDurationText();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[4] = var10002;
      var10002 = song.getArtistId();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[5] = var10002;
      var10002 = song.getAlbumId();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[6] = var10002;
      var10002 = song.getAlbumName();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[7] = var10002;
      var10002 = song.getLocalUri();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[8] = var10002;
      var10002 = song.getLocalPath();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[9] = var10002;
      var2[10] = String.valueOf(song.isVideo());
      var2[11] = String.valueOf(song.isVideoOrigin());
      var10002 = song.getSetVideoId();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[12] = var10002;
      var2[13] = String.valueOf(song.getFromAutoplay());
      Long var10 = song.getLocalDateAddedSeconds();
      var10002 = var10 != null ? String.valueOf(var10.longValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var2[14] = var10002;
      Long var12 = song.getLocalDateModifiedSeconds();
      var10002 = var12 != null ? String.valueOf(var12.longValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var2[15] = var10002;
      var10002 = song.getSourceQuality();
      if (var10002 == null) {
         var10002 = "";
      }

      var2[16] = var10002;
      Boolean var15 = song.isExplicit();
      var10002 = var15 != null ? String.valueOf(var15.booleanValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var2[17] = var10002;
      return CollectionsKt.joinToString$default(CollectionsKt.listOf(var2), "|", null, null, 0, null, (Function1)(new Function1<String, String>(this) {
         public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((DesktopPersistence)this.receiver).encode(p0);
         }
      }), 30, null);
   }

   private final Song decodeSong(String value) {
      String var10000 = value;
      String[] isVideo = new String[]{"|"};
      Iterable $this$map$iv = StringsKt.split$default(var10000, isVideo, false, 0, 6, null);
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         String var10 = (String)item$iv$iv;
         Collection var23 = destination$iv$iv;
         int var11/* $VF was: $i$a$-map-DesktopPersistence$decodeSong$fields$1 */ = 0;
         var23.add(this.decode(var10));
      }

      List fields = (List)destination$iv$iv;
      if (fields.size() >= 10 && !StringsKt.isBlank((CharSequence)fields.get(0))) {
         label106: {
            var10000 = CollectionsKt.getOrNull(fields, 10);
            if (var10000 != null) {
               Boolean var51 = StringsKt.toBooleanStrictOrNull(var10000);
               if (var51 != null) {
                  var52 = var51;
                  break label106;
               }
            }

            var52 = false;
         }

         boolean isVideox = var52;
         String var26 = (String)fields.get(0);
         String var27 = (String)fields.get(1);
         String var28 = (String)fields.get(2);
         String var30 = (CharSequence)fields.get(3);
         if (StringsKt.isBlank(var30)) {
            int var32/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$1 */ = 0;
            var10000 = null;
         } else {
            var10000 = var30;
         }

         String var29 = var10000;
         String var33 = (CharSequence)fields.get(4);
         if (StringsKt.isBlank(var33)) {
            int var35/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$2 */ = 0;
            var10000 = null;
         } else {
            var10000 = var33;
         }

         var30 = var10000;
         String var36 = (CharSequence)fields.get(5);
         if (StringsKt.isBlank(var36)) {
            int var38/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$3 */ = 0;
            var10000 = null;
         } else {
            var10000 = var36;
         }

         var33 = var10000;
         String var39 = (CharSequence)fields.get(6);
         if (StringsKt.isBlank(var39)) {
            int var12/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$4 */ = 0;
            var10000 = null;
         } else {
            var10000 = var39;
         }

         var36 = var10000;
         String var41 = (CharSequence)fields.get(7);
         if (StringsKt.isBlank(var41)) {
            int var13/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$5 */ = 0;
            var10000 = null;
         } else {
            var10000 = var41;
         }

         var39 = var10000;
         String var43 = (CharSequence)fields.get(8);
         if (StringsKt.isBlank(var43)) {
            int var14/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$6 */ = 0;
            var10000 = null;
         } else {
            var10000 = var43;
         }

         var41 = var10000;
         CharSequence var45 = (CharSequence)fields.get(9);
         if (StringsKt.isBlank(var45)) {
            int var15/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$7 */ = 0;
            var10000 = null;
         } else {
            var10000 = var45;
         }

         label100: {
            var43 = var10000;
            var10000 = CollectionsKt.getOrNull(fields, 11);
            if (var10000 != null) {
               Boolean var61 = StringsKt.toBooleanStrictOrNull(var10000);
               if (var61 != null) {
                  var62 = var61;
                  break label100;
               }
            }

            var62 = isVideox;
         }

         boolean var46 = var62;
         var10000 = CollectionsKt.getOrNull(fields, 12);
         if (var10000 != null) {
            CharSequence var17 = var10000;
            if (StringsKt.isBlank(var17)) {
               int var18/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$8 */ = 0;
               var10000 = null;
            } else {
               var10000 = var17;
            }

            var10000 = var10000;
         } else {
            var10000 = null;
         }

         String var47;
         label94: {
            var47 = var10000;
            var10000 = CollectionsKt.getOrNull(fields, 13);
            if (var10000 != null) {
               Boolean var67 = StringsKt.toBooleanStrictOrNull(var10000);
               if (var67 != null) {
                  var68 = var67;
                  break label94;
               }
            }

            var68 = false;
         }

         boolean var16 = var68;
         var10000 = CollectionsKt.getOrNull(fields, 14);
         Long var48 = var10000 != null ? StringsKt.toLongOrNull(var10000) : null;
         var10000 = CollectionsKt.getOrNull(fields, 15);
         Long var49 = var10000 != null ? StringsKt.toLongOrNull(var10000) : null;
         var10000 = CollectionsKt.getOrNull(fields, 16);
         if (var10000 != null) {
            CharSequence var21 = var10000;
            if (StringsKt.isBlank(var21)) {
               int var22/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodeSong$9 */ = 0;
               var10000 = null;
            } else {
               var10000 = var21;
            }

            var10000 = var10000;
         } else {
            var10000 = null;
         }

         String var19 = var10000;
         var10000 = CollectionsKt.getOrNull(fields, 17);
         Boolean var20 = var10000 != null ? StringsKt.toBooleanStrictOrNull(var10000) : null;
         return new Song(
            var26,
            var27,
            var28,
            var29,
            var30,
            var33,
            null,
            var36,
            var39,
            isVideox,
            var46,
            var47,
            var16,
            null,
            var41,
            null,
            var43,
            var48,
            var49,
            var19,
            var20,
            null,
            null,
            null,
            14721088,
            null
         );
      } else {
         return null;
      }
   }

   private final DesktopPlaylist decodePlaylist(String value) {
      CharSequence var10000 = value;
      String[] id = new String[]{"#"};
      List fields = StringsKt.split$default(var10000, id, false, 0, 6, null);
      if (fields.size() < 3) {
         return null;
      }

      var title = this.decode((String)fields.get(0));
      if (StringsKt.isBlank(title)) {
         int var24/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodePlaylist$id$1 */ = 0;
         return null;
      }

      String idx = title;
      var songs = this.decode((String)fields.get(1));
      if (StringsKt.isBlank(songs)) {
         int var27/* $VF was: $i$a$-ifBlank-DesktopPersistence$decodePlaylist$title$1 */ = 0;
         return null;
      }

      title = songs;
      var10000 = (CharSequence)fields.get(2);
      String[] $this$mapNotNull$iv = new String[]{";"};
      Iterable $this$filter$iv = StringsKt.split$default(var10000, $this$mapNotNull$iv, false, 0, 6, null);
      int $i$f$filter = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapNotNullTo$iv$iv) {
         String p0 = (String)element$iv$iv;
         int var14/* $VF was: $i$a$-filter-DesktopPersistence$decodePlaylist$songs$1 */ = 0;
         if (!StringsKt.isBlank(p0)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var var26 = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapNotNullTo$iv$iv = var26;
      destination$iv$iv = new ArrayList();
      $i$f$filterTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var16/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String p0 = (String)element$iv$iv;
         int var18/* $VF was: $i$a$-mapNotNull-DesktopPersistence$decodePlaylist$songs$2 */ = 0;
         Song var37 = this.decodeSong(p0);
         if (var37 != null) {
            Object it$iv$iv = var37;
            int var20/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      List songsx = (List)destination$iv$iv;
      return new DesktopPlaylist(idx, title, songsx);
   }

   private final String encode(String value) {
      Encoder var10000 = Base64.getUrlEncoder().withoutPadding();
      String var2 = value;
      Charset var10001 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var4 = var2.getBytes(var10001);
      Intrinsics.checkNotNullExpressionValue(var4, "getBytes(...)");
      String var3 = var10000.encodeToString(var4);
      Intrinsics.checkNotNullExpressionValue(var3, "encodeToString(...)");
      return var3;
   }

   private final String decode(String value) {
      DesktopPersistence var2 = this;

      DesktopPersistence $this$decode_u24lambda_u240;
      try {
         $this$decode_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopPersistence$decode$1 */ = 0;
         byte[] var10000 = Base64.getUrlDecoder().decode(value);
         Intrinsics.checkNotNullExpressionValue(var10000, "decode(...)");
         byte[] var5 = var10000;
         Charset var11 = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
         Charset var6 = var11;
         $this$decode_u24lambda_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(new String(var5, var6));
      } catch (Throwable var7) {
         $this$decode_u24lambda_u240 = (DesktopPersistence)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      Object var8 = $this$decode_u24lambda_u240;
      $this$decode_u24lambda_u240 = "";
      return (String)(Result.isFailure_impl/* $VF was: isFailure-impl */(var8) ? $this$decode_u24lambda_u240 : var8);
   }

   private static final Unit sourceJson$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      $this$Json.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   private static final CharSequence saveLyricsEnabledSources$lambda$0(DesktopLyricsClient.Source it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getName();
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopPersistence$Companion;",
            "",
            "<init>",
            "()V",
            "KEY_LIKED_IDS",
            "",
            "KEY_DISLIKED_IDS",
            "KEY_HISTORY",
            "KEY_QUEUE",
            "KEY_DOWNLOADS",
            "KEY_PLAYLISTS",
            "KEY_MODULE_INDEX_URL",
            "KEY_ORIGINAL_VERSIONS",
            "KEY_SOURCE_PINS",
            "KEY_AUDIO_QUALITY",
            "KEY_AUDIO_QUALITY_RUNGS",
            "KEY_SOURCE_CONFIGS",
            "KEY_SOURCE_CONFIGS_PROTECTED",
            "MAX_HISTORY",
            "",
            "MAX_QUEUE",
            "DELIMITER",
            "PLAYLIST_DELIMITER",
            "SONG_DELIMITER",
            "desktopApp"
      }
   )
   private static final class Companion {
      private Companion() {
      }
   }
}
