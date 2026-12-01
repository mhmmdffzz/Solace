package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 12\u00020\u0001:\u000201B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J;\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010$\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\fHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u00062",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;",
         "",
         "album",
         "",
         "encryptedMediaUrl",
         "duration",
         "has320",
         "artistMap",
         "Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;)V",
         "seen0",
         "",
         "serializationConstructorMarker",
         "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
         "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
         "getAlbum",
         "()Ljava/lang/String;",
         "getEncryptedMediaUrl$annotations",
         "()V",
         "getEncryptedMediaUrl",
         "getDuration",
         "getHas320$annotations",
         "getHas320",
         "getArtistMap",
         "()Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;",
         "supports320",
         "",
         "getSupports320",
         "()Z",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "write$Self",
         "",
         "self",
         "output",
         "Lkotlinx/serialization/encoding/CompositeEncoder;",
         "serialDesc",
         "Lkotlinx/serialization/descriptors/SerialDescriptor;",
         "write$Self$desktopApp",
         "$serializer",
         "Companion",
         "desktopApp"
   }
)
final class DesktopSaavnMoreInfo {
   @NotNull
   public static final DesktopSaavnMoreInfo.Companion Companion = new DesktopSaavnMoreInfo.Companion(null);
   @NotNull
   private final String album;
   @NotNull
   private final String encryptedMediaUrl;
   @NotNull
   private final String duration;
   @NotNull
   private final String has320;
   @NotNull
   private final DesktopSaavnArtistMap artistMap;

   public DesktopSaavnMoreInfo(
      @NotNull String album, @NotNull String encryptedMediaUrl, @NotNull String duration, @NotNull String has320, @NotNull DesktopSaavnArtistMap artistMap
   ) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(encryptedMediaUrl, "encryptedMediaUrl");
      Intrinsics.checkNotNullParameter(duration, "duration");
      Intrinsics.checkNotNullParameter(has320, "has320");
      Intrinsics.checkNotNullParameter(artistMap, "artistMap");
      super();
      this.album = album;
      this.encryptedMediaUrl = encryptedMediaUrl;
      this.duration = duration;
      this.has320 = has320;
      this.artistMap = artistMap;
   }

   @NotNull
   public final String getAlbum() {
      return this.album;
   }

   @NotNull
   public final String getEncryptedMediaUrl() {
      return this.encryptedMediaUrl;
   }

   @NotNull
   public final String getDuration() {
      return this.duration;
   }

   @NotNull
   public final String getHas320() {
      return this.has320;
   }

   @NotNull
   public final DesktopSaavnArtistMap getArtistMap() {
      return this.artistMap;
   }

   public final boolean getSupports320() {
      return StringsKt.equals(this.has320, "true", true);
   }

   @NotNull
   public final String component1() {
      return this.album;
   }

   @NotNull
   public final String component2() {
      return this.encryptedMediaUrl;
   }

   @NotNull
   public final String component3() {
      return this.duration;
   }

   @NotNull
   public final String component4() {
      return this.has320;
   }

   @NotNull
   public final DesktopSaavnArtistMap component5() {
      return this.artistMap;
   }

   @NotNull
   public final DesktopSaavnMoreInfo copy(
      @NotNull String album, @NotNull String encryptedMediaUrl, @NotNull String duration, @NotNull String has320, @NotNull DesktopSaavnArtistMap artistMap
   ) {
      Intrinsics.checkNotNullParameter(album, "album");
      Intrinsics.checkNotNullParameter(encryptedMediaUrl, "encryptedMediaUrl");
      Intrinsics.checkNotNullParameter(duration, "duration");
      Intrinsics.checkNotNullParameter(has320, "has320");
      Intrinsics.checkNotNullParameter(artistMap, "artistMap");
      return new DesktopSaavnMoreInfo(album, encryptedMediaUrl, duration, has320, artistMap);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSaavnMoreInfo(album="
         + this.album
         + ", encryptedMediaUrl="
         + this.encryptedMediaUrl
         + ", duration="
         + this.duration
         + ", has320="
         + this.has320
         + ", artistMap="
         + this.artistMap
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.album.hashCode();
      result = result * 31 + this.encryptedMediaUrl.hashCode();
      result = result * 31 + this.duration.hashCode();
      result = result * 31 + this.has320.hashCode();
      return result * 31 + this.artistMap.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopSaavnMoreInfo var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.album, var2.album)) {
         return false;
      } else if (!Intrinsics.areEqual(this.encryptedMediaUrl, var2.encryptedMediaUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duration, var2.duration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.has320, var2.has320) ? false : Intrinsics.areEqual(this.artistMap, var2.artistMap);
      }
   }

   public DesktopSaavnMoreInfo() {
      this(null, null, null, null, null, 31, null);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo$Companion;",
            "",
            "<init>",
            "()V",
            "serializer",
            "Lkotlinx/serialization/KSerializer;",
            "Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final KSerializer<DesktopSaavnMoreInfo> serializer() {
         return DesktopSaavnMoreInfo.$serializer.INSTANCE;
      }
   }
}
