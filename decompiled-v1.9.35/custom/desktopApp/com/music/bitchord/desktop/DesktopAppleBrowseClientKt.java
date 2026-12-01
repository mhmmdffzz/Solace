package com.music.bitchord.desktop;

import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.ShelfItem;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0004H\u0000¨\u0006\u000b",
   d2 = {
         "isAppleSong",
         "",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "isAppleRadioShelf",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "isSongLine",
         "isAppleChartShelf",
         "isApplePlaylistTile",
         "isAppleMoodTile",
         "isApplePlaylistShelf",
         "isSourcePlaylistShelf",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAppleBrowseClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleBrowseClient.kt\ncom/music/bitchord/desktop/DesktopAppleBrowseClientKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,427:1\n1939#2,3:428\n1987#2,4:431\n1987#2,4:435\n*S KotlinDebug\n*F\n+ 1 DesktopAppleBrowseClient.kt\ncom/music/bitchord/desktop/DesktopAppleBrowseClientKt\n*L\n402#1:428,3\n422#1:431,4\n426#1:435,4\n*E\n"
)
public final class DesktopAppleBrowseClientKt {
   public static final boolean isAppleSong(@NotNull ShelfItem $this$isAppleSong) {
      Intrinsics.checkNotNullParameter($this$isAppleSong, "<this>");
      String var10000 = $this$isAppleSong.getBrowseId();
      return var10000 != null ? StringsKt.startsWith$default(var10000, "apple-song:", false, 2, null) : false;
   }

   public static final boolean isAppleRadioShelf(@NotNull HomeShelf $this$isAppleRadioShelf) {
      Intrinsics.checkNotNullParameter($this$isAppleRadioShelf, "<this>");
      if (!$this$isAppleRadioShelf.getItems().isEmpty()) {
         var $this$all$iv = $this$isAppleRadioShelf.getItems();
         int $i$f$all = 0;
         boolean var7;
         if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            var7 = true;
         } else {
            label52: {
               for (Object element$iv : $this$all$iv) {
                  ShelfItem it = (ShelfItem)element$iv;
                  int var6/* $VF was: $i$a$-all-DesktopAppleBrowseClientKt$isAppleRadioShelf$1 */ = 0;
                  String var10000 = it.getBrowseId();
                  if (var10000 != null ? !StringsKt.startsWith$default(var10000, "apple-radio:", false, 2, null) : true) {
                     var7 = false;
                     break label52;
                  }
               }

               var7 = true;
            }
         }

         if (var7) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isSongLine(@NotNull ShelfItem $this$isSongLine) {
      Intrinsics.checkNotNullParameter($this$isSongLine, "<this>");
      if (!isAppleSong($this$isSongLine)) {
         CharSequence var1 = $this$isSongLine.getVideoId();
         if (var1 != null && !StringsKt.isBlank(var1)) {
            var1 = $this$isSongLine.getBrowseId();
            if (var1 == null || StringsKt.isBlank(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static final boolean isAppleChartShelf(@NotNull HomeShelf $this$isAppleChartShelf) {
      Intrinsics.checkNotNullParameter($this$isAppleChartShelf, "<this>");
      return StringsKt.contains($this$isAppleChartShelf.getTitle(), "trend", true)
         || StringsKt.contains($this$isAppleChartShelf.getTitle(), "chart", true)
         || StringsKt.contains($this$isAppleChartShelf.getTitle(), "top 100", true)
         || StringsKt.contains($this$isAppleChartShelf.getTitle(), "viral", true);
   }

   public static final boolean isApplePlaylistTile(@NotNull ShelfItem $this$isApplePlaylistTile) {
      Intrinsics.checkNotNullParameter($this$isApplePlaylistTile, "<this>");
      String var10000 = $this$isApplePlaylistTile.getBrowseId();
      if (var10000 != null ? StringsKt.startsWith$default(var10000, "apple-page:", false, 2, null) : false) {
         var10000 = $this$isApplePlaylistTile.getBrowseId();
         if (var10000 == null) {
            var10000 = "";
         }

         if (StringsKt.contains$default(var10000, "/playlist/", false, 2, null)) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isAppleMoodTile(@NotNull ShelfItem $this$isAppleMoodTile) {
      Intrinsics.checkNotNullParameter($this$isAppleMoodTile, "<this>");
      String var10000 = $this$isAppleMoodTile.getBrowseId();
      return var10000 != null ? StringsKt.startsWith$default(var10000, "apple-mood:", false, 2, null) : false;
   }

   public static final boolean isApplePlaylistShelf(@NotNull HomeShelf $this$isApplePlaylistShelf) {
      Intrinsics.checkNotNullParameter($this$isApplePlaylistShelf, "<this>");
      if (!isAppleChartShelf($this$isApplePlaylistShelf) && $this$isApplePlaylistShelf.getItems().size() >= 6) {
         var $this$count$iv = $this$isApplePlaylistShelf.getItems();
         int $i$f$count = 0;
         int var10000;
         if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            var10000 = 0;
         } else {
            int count$iv = 0;

            for (Object element$iv : $this$count$iv) {
               ShelfItem it = (ShelfItem)element$iv;
               int var7/* $VF was: $i$a$-count-DesktopAppleBrowseClientKt$isApplePlaylistShelf$1 */ = 0;
               if (isApplePlaylistTile(it)) {
                  if (++count$iv < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            var10000 = count$iv;
         }

         if (var10000 * 2 >= $this$isApplePlaylistShelf.getItems().size()) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isSourcePlaylistShelf(@NotNull HomeShelf $this$isSourcePlaylistShelf) {
      Intrinsics.checkNotNullParameter($this$isSourcePlaylistShelf, "<this>");
      if ($this$isSourcePlaylistShelf.getItems().size() >= 4) {
         var $this$count$iv = $this$isSourcePlaylistShelf.getItems();
         int $i$f$count = 0;
         int var8;
         if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            var8 = 0;
         } else {
            int count$iv = 0;

            for (Object element$iv : $this$count$iv) {
               ShelfItem it = (ShelfItem)element$iv;
               int var7/* $VF was: $i$a$-count-DesktopAppleBrowseClientKt$isSourcePlaylistShelf$1 */ = 0;
               String var10000 = it.getBrowseId();
               if (var10000 != null ? StringsKt.startsWith$default(var10000, "VL", false, 2, null) : false) {
                  if (++count$iv < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            var8 = count$iv;
         }

         if (var8 * 2 >= $this$isSourcePlaylistShelf.getItems().size()) {
            return true;
         }
      }

      return false;
   }
}
