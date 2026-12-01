package com.music.bitchord.desktop;

import java.util.Comparator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012",
   d2 = {
         "signatureEndpoint",
         "",
         "raw",
         "SIGNATURE_URL",
         "Lkotlin/text/Regex;",
         "signatureRequestUrl",
         "endpoint",
         "encodedName",
         "pickSignatureUrl",
         "root",
         "Lkotlinx/serialization/json/JsonObject;",
         "wikimediaSvgRaster",
         "url",
         "text",
         "key",
         "int",
         "",
         "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopArtistSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopArtistSignatures.kt\ncom/music/bitchord/desktop/DesktopArtistSignaturesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"
)
public final class DesktopArtistSignaturesKt {
   @NotNull
   private static final Regex SIGNATURE_URL = new Regex("https?://[^\\s<>\"'\\\\]+");

   @NotNull
   public static final String signatureEndpoint(@NotNull String raw) {
      String var3;
      label16: {
         Intrinsics.checkNotNullParameter(raw, "raw");
         MatchResult var10000 = Regex.find$default(SIGNATURE_URL, raw, 0, 2, null);
         if (var10000 != null) {
            var3 = var10000.getValue();
            if (var3 != null) {
               char[] var1 = new char[]{'/', '.', ',', ';', ':'};
               var3 = StringsKt.trimEnd(var3, var1);
               break label16;
            }
         }

         var3 = null;
      }

      if (var3 == null) {
         var3 = "";
      }

      return var3;
   }

   @NotNull
   public static final String signatureRequestUrl(@NotNull String endpoint, @NotNull String encodedName) {
      Intrinsics.checkNotNullParameter(endpoint, "endpoint");
      Intrinsics.checkNotNullParameter(encodedName, "encodedName");
      String var10000 = StringsKt.substringBefore$default(StringsKt.substringAfter(endpoint, "://", ""), '?', null, 2, null);
      char[] var3 = new char[]{'/'};
      String path = StringsKt.trimEnd(var10000, var3);
      if (StringsKt.contains$default(endpoint, "{artist}", false, 2, null)) {
         var10000 = StringsKt.replace$default(endpoint, "{artist}", encodedName, false, 4, null);
      } else if (!StringsKt.contains$default(path, '/', false, 2, null)) {
         var3 = new char[]{'/'};
         var10000 = StringsKt.trimEnd(endpoint, var3) + "/v1/signatures?artist=" + encodedName + "&type=handwritten";
      } else {
         var10000 = endpoint + (StringsKt.contains$default(endpoint, '?', false, 2, null) ? "&" : "?") + "artist=" + encodedName + "&type=handwritten";
      }

      return var10000;
   }

   @Nullable
   public static final String pickSignatureUrl(@NotNull JsonObject root) {
      Intrinsics.checkNotNullParameter(root, "root");
      Object var3 = root.get((Object)"signatures");
      JsonArray var10000 = var3 instanceof JsonArray ? (JsonArray)var3 : null;
      if ((var3 instanceof JsonArray ? (JsonArray)var3 : null) == null) {
         return null;
      }

      JsonArray signatures = var10000;
      Sequence var5 = SequencesKt.mapNotNull(
         SequencesKt.mapNotNull(CollectionsKt.asSequence(signatures), DesktopArtistSignaturesKt::pickSignatureUrl$lambda$0),
         DesktopArtistSignaturesKt::pickSignatureUrl$lambda$1
      );
      Comparator var4 = new DesktopArtistSignaturesKt$pickSignatureUrl$$inlined$compareByDescending$1();
      Triple var2 = SequencesKt.firstOrNull(SequencesKt.sortedWith(var5, new DesktopArtistSignaturesKt$pickSignatureUrl$$inlined$thenByDescending$1<>(var4)));
      return var2 != null ? (String)var2.getThird() : null;
   }

   @Nullable
   public static final String wikimediaSvgRaster(@NotNull String url) {
      Intrinsics.checkNotNullParameter(url, "url");
      String path = StringsKt.substringBefore$default(url, '?', null, 2, null);
      String prefix = "https://upload.wikimedia.org/wikipedia/commons/";
      if (StringsKt.startsWith$default(path, prefix, false, 2, null) && !StringsKt.startsWith$default(path, prefix + "thumb/", false, 2, null)) {
         String file = StringsKt.substringAfterLast$default(path, '/', null, 2, null);
         return prefix + "thumb/" + StringsKt.removePrefix(path, prefix) + "/960px-" + file + ".png";
      } else {
         return null;
      }
   }

   private static final String text(JsonObject $this$text, String key) {
      Object var2 = $this$text.get((Object)key);
      return (var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null) != null
         ? JsonElementKt.getContentOrNull(var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null)
         : null;
   }

   private static final Integer int(JsonObject $this$int, String key) {
      Object var2 = $this$int.get((Object)key);
      return (var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null) != null
         ? JsonElementKt.getIntOrNull(var2 instanceof JsonPrimitive ? (JsonPrimitive)var2 : null)
         : null;
   }

   private static final JsonObject pickSignatureUrl$lambda$0(JsonElement it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it instanceof JsonObject ? (JsonObject)it : null;
   }

   private static final Triple pickSignatureUrl$lambda$1(JsonObject signature) {
      Intrinsics.checkNotNullParameter(signature, "signature");
      Object format = signature.get((Object)"asset");
      JsonObject var10000 = format instanceof JsonObject ? (JsonObject)format : null;
      if ((format instanceof JsonObject ? (JsonObject)format : null) == null) {
         return null;
      }

      JsonObject asset = var10000;
      String var21 = text(asset, "url");
      if (var21 != null) {
         String licenseScore = var21;
         String it = licenseScore;
         int var7/* $VF was: $i$a$-takeIf-DesktopArtistSignaturesKt$pickSignatureUrl$2$url$1 */ = 0;
         String var22 = StringsKt.startsWith$default(it, "https://", false, 2, null) ? licenseScore : null;
         if (var22 != null) {
            String url = var22;
            String var23 = text(asset, "format");
            String var25;
            if (var23 != null) {
               licenseScore = var23;
               Locale var24 = Locale.ROOT;
               Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
               var25 = licenseScore.toLowerCase(var24);
               Intrinsics.checkNotNullExpressionValue(var25, "toLowerCase(...)");
            } else {
               var25 = null;
            }

            String formatx = var25;
            licenseScore = formatx;
            byte var26;
            if (Intrinsics.areEqual(licenseScore, "svg")) {
               var26 = 2;
            } else {
               if (!Intrinsics.areEqual(licenseScore, "png")) {
                  return null;
               }

               var26 = 1;
            }

            int formatScore;
            label95: {
               formatScore = var26;
               Object height = signature.get((Object)"license");
               it = (height instanceof JsonObject ? (JsonObject)height : null) != null
                  ? text(height instanceof JsonObject ? (JsonObject)height : null, "status")
                  : null;
               licenseScore = Intrinsics.areEqual(it, "known") ? 2 : (Intrinsics.areEqual(it, "requires_review") ? 1 : 0);
               String var18 = text(signature, "verification");
               if (var18 != null) {
                  switch (var18.hashCode()) {
                     case -1994383672:
                        if (var18.equals("verified")) {
                           var27 = 2;
                           break label95;
                        }
                        break;
                     case -468155295:
                        if (var18.equals("unverified")) {
                           var27 = 1;
                           break label95;
                        }
                        break;
                     case -22302528:
                        if (var18.equals("artist_verified")) {
                           var27 = 3;
                           break label95;
                        }
                  }
               }

               var27 = 0;
            }

            int verification = var27;
            Integer var28 = int(asset, "width");
            var7/* $VF was: $i$a$-takeIf-DesktopArtistSignaturesKt$pickSignatureUrl$2$url$1 */ = var28 != null ? var28 : 0;
            Integer var29 = int(asset, "height");
            int height = var29 != null ? var29 : 0;
            int panoramic = height > 0 && (float)var7/* $VF was: $i$a$-takeIf-DesktopArtistSignaturesKt$pickSignatureUrl$2$url$1 */ / height >= 1.4F ? 1 : 0;
            int score = licenseScore * 1000 + formatScore * 100 + verification * 10 + panoramic;
            String var30;
            if (Intrinsics.areEqual(formatx, "svg")) {
               var30 = wikimediaSvgRaster(url);
               if (var30 == null) {
                  return null;
               }
            } else {
               var30 = StringsKt.substringBefore$default(url, '?', null, 2, null);
            }

            String raster = var30;
            return new Triple<>(score, (long)var7/* $VF was: $i$a$-takeIf-DesktopArtistSignaturesKt$pickSignatureUrl$2$url$1 */ * height, raster);
         }
      }

      return null;
   }
}
