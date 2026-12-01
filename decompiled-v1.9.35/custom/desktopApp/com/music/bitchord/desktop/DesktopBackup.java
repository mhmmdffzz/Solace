package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopBackup;",
         "",
         "<init>",
         "()V",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "SECRET_KEY_PARTS",
         "",
         "",
         "STAMP",
         "Ljava/time/format/DateTimeFormatter;",
         "kotlin.jvm.PlatformType",
         "export",
         "Ljava/io/File;",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopBackup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopBackup.kt\ncom/music/bitchord/desktop/DesktopBackup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,89:1\n832#2:90\n862#2:91\n1960#2,3:92\n863#2:95\n1795#2,10:96\n2068#2:106\n2069#2:109\n1805#2:110\n1#3:107\n1#3:108\n29#4,3:111\n*S KotlinDebug\n*F\n+ 1 DesktopBackup.kt\ncom/music/bitchord/desktop/DesktopBackup\n*L\n50#1:90\n50#1:91\n50#1:92,3\n50#1:95\n51#1:96,10\n51#1:106\n51#1:109\n51#1:110\n51#1:108\n55#1:111,3\n*E\n"
)
public final class DesktopBackup {
   @NotNull
   public static final DesktopBackup INSTANCE = new DesktopBackup();
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopBackup::json$lambda$0, 1, null);
   @NotNull
   private static final List<String> SECRET_KEY_PARTS;
   private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmm");
   public static final int $stable = 8;

   private DesktopBackup() {
   }

   @NotNull
   public final File export() {
      Preferences preferences = new DesktopPersistence().getPreferences$desktopApp();
      String[] var10000 = preferences.keys();
      Intrinsics.checkNotNullExpressionValue(var10000, "keys(...)");
      Iterable document = ArraysKt.sorted(var10000);
      int $i$f$filterNot = 0;
      Iterable file = document;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : file) {
         String key = (String)element$iv$iv;
         int var11/* $VF was: $i$a$-filterNot-DesktopBackup$export$settings$1 */ = 0;
         var $this$any$iv = SECRET_KEY_PARTS;
         int $i$f$any = 0;
         boolean var48;
         if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            var48 = false;
         } else {
            Iterator keyx = $this$any$iv.iterator();

            while (true) {
               if (!keyx.hasNext()) {
                  var48 = false;
                  break;
               }

               Object element$iv = keyx.next();
               String it = (String)element$iv;
               int var17/* $VF was: $i$a$-any-DesktopBackup$export$settings$1$1 */ = 0;
               String it$iv$iv = key;
               Locale var46 = Locale.ROOT;
               Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
               String var47 = it$iv$iv.toLowerCase(var46);
               Intrinsics.checkNotNullExpressionValue(var47, "toLowerCase(...)");
               if (StringsKt.contains$default(var47, it, false, 2, null)) {
                  var48 = true;
                  break;
               }
            }
         }

         if (!var48) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      document = (Iterable & List)destination$iv$iv;
      $i$f$filterNot = 0;
      file = document;
      destination$iv$iv = new ArrayList();
      $i$f$filterNotTo = 0;
      Iterable $this$forEach$iv$iv$iv = file;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var40/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String key = (String)element$iv$iv;
         int var42/* $VF was: $i$a$-mapNotNull-DesktopBackup$export$settings$2 */ = 0;
         String var49 = preferences.get(key, null);
         Pair var50;
         if (var49 != null) {
            String value = var49;
            int var44/* $VF was: $i$a$-let-DesktopBackup$export$settings$2$1 */ = 0;
            var50 = TuplesKt.to(key, JsonElementKt.JsonPrimitive(value));
         } else {
            var50 = null;
         }

         if (var50 != null) {
            Object it$iv$iv = var50;
            int var19/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      Map settings = MapsKt.toMap((Iterable & List)destination$iv$iv);
      $i$f$filterNot = 0;
      JsonObjectBuilder builder$iv = new JsonObjectBuilder();
      JsonObjectBuilder $this$export_u24lambda_u242 = builder$iv;
      $i$f$filterNotTo = 0;
      JsonElementBuildersKt.put($this$export_u24lambda_u242, "app", "BitChord");
      JsonElementBuildersKt.put($this$export_u24lambda_u242, "format", 1);
      JsonElementBuildersKt.put($this$export_u24lambda_u242, "exportedAt", Instant.now().toString());
      $this$export_u24lambda_u242.put("settings", new JsonObject(settings));
      JsonObject documentx = builder$iv.build();
      File var30 = new File(System.getProperty("user.home"), "Downloads");
      File it = var30;
      int var35/* $VF was: $i$a$-takeIf-DesktopBackup$export$directory$1 */ = 0;
      File var51 = it.isDirectory() ? var30 : null;
      if (var51 == null) {
         var51 = new File(System.getProperty("user.home"));
      }

      File directory = var51;
      File filex = new File(directory, "BitChord-settings-" + Instant.now().atZone(ZoneId.systemDefault()).format(STAMP) + ".json");
      FilesKt.writeText$default(filex, json.encodeToString(JsonObject.Companion.serializer(), documentx), null, 2, null);
      return filex;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setPrettyPrint(true);
      return Unit.INSTANCE;
   }

   static {
      String[] var0 = new String[]{"token", "secret", "password", "cookie", "session", "credential", "api_key", "apikey", "auth", "account", "sp_dc"};
      SECRET_KEY_PARTS = CollectionsKt.listOf(var0);
   }
}
