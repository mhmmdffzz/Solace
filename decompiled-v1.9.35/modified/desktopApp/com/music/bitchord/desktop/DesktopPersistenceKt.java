package com.music.bitchord.desktop;

import com.music.bitchord.data.model.Song;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Base64.Encoder;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003",
   d2 = {"toPreferenceLine", "", "Lcom/music/bitchord/desktop/DesktopPlaylist;", "desktopApp"}
)
public final class DesktopPersistenceKt {
   private static final String toPreferenceLine(DesktopPlaylist $this$toPreferenceLine) {
      String[] var1 = new String[3];
      Encoder var10002 = Base64.getUrlEncoder().withoutPadding();
      String var2 = $this$toPreferenceLine.getId();
      Charset var10003 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var5 = var2.getBytes(var10003);
      Intrinsics.checkNotNullExpressionValue(var5, "getBytes(...)");
      var1[0] = var10002.encodeToString(var5);
      var10002 = Base64.getUrlEncoder().withoutPadding();
      var2 = $this$toPreferenceLine.getTitle();
      var10003 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var7 = var2.getBytes(var10003);
      Intrinsics.checkNotNullExpressionValue(var7, "getBytes(...)");
      var1[1] = var10002.encodeToString(var7);
      var1[2] = CollectionsKt.joinToString$default(
         $this$toPreferenceLine.getSongs(), ";", null, null, 0, null, DesktopPersistenceKt::toPreferenceLine$lambda$0, 30, null
      );
      return CollectionsKt.joinToString$default(CollectionsKt.listOf(var1), "#", null, null, 0, null, null, 62, null);
   }

   private static final CharSequence toPreferenceLine$lambda$0$0(String field) {
      Intrinsics.checkNotNullParameter(field, "field");
      Encoder var10000 = Base64.getUrlEncoder().withoutPadding();
      String var1 = field;
      Charset var10001 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var3 = var1.getBytes(var10001);
      Intrinsics.checkNotNullExpressionValue(var3, "getBytes(...)");
      String var2 = var10000.encodeToString(var3);
      Intrinsics.checkNotNullExpressionValue(var2, "encodeToString(...)");
      return var2;
   }

   private static final CharSequence toPreferenceLine$lambda$0(Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      String[] var1 = new String[18];
      var1[0] = song.getVideoId();
      var1[1] = song.getTitle();
      var1[2] = song.getArtist();
      String var10002 = song.getThumbnailUrl();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[3] = var10002;
      var10002 = song.getDurationText();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[4] = var10002;
      var10002 = song.getArtistId();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[5] = var10002;
      var10002 = song.getAlbumId();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[6] = var10002;
      var10002 = song.getAlbumName();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[7] = var10002;
      var10002 = song.getLocalUri();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[8] = var10002;
      var10002 = song.getLocalPath();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[9] = var10002;
      var1[10] = String.valueOf(song.isVideo());
      var1[11] = String.valueOf(song.isVideoOrigin());
      var10002 = song.getSetVideoId();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[12] = var10002;
      var1[13] = String.valueOf(song.getFromAutoplay());
      Long var9 = song.getLocalDateAddedSeconds();
      var10002 = var9 != null ? String.valueOf(var9.longValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var1[14] = var10002;
      Long var11 = song.getLocalDateModifiedSeconds();
      var10002 = var11 != null ? String.valueOf(var11.longValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var1[15] = var10002;
      var10002 = song.getSourceQuality();
      if (var10002 == null) {
         var10002 = "";
      }

      var1[16] = var10002;
      Boolean var14 = song.isExplicit();
      var10002 = var14 != null ? String.valueOf(var14.booleanValue()) : null;
      if (var10002 == null) {
         var10002 = "";
      }

      var1[17] = var10002;
      return CollectionsKt.joinToString$default(
         CollectionsKt.listOf(var1), "|", null, null, 0, null, DesktopPersistenceKt::toPreferenceLine$lambda$0$0, 30, null
      );
   }
}
