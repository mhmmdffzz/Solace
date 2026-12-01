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
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 02\u00020\u0001:\u0002/0B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\fHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u00061",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSaavnSong;",
         "",
         "id",
         "",
         "title",
         "image",
         "explicitContent",
         "moreInfo",
         "Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;)V",
         "seen0",
         "",
         "serializationConstructorMarker",
         "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
         "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
         "getId",
         "()Ljava/lang/String;",
         "getTitle",
         "getImage",
         "getExplicitContent$annotations",
         "()V",
         "getExplicitContent",
         "getMoreInfo$annotations",
         "getMoreInfo",
         "()Lcom/music/bitchord/desktop/DesktopSaavnMoreInfo;",
         "isExplicit",
         "",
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
final class DesktopSaavnSong {
   @NotNull
   public static final DesktopSaavnSong.Companion Companion = new DesktopSaavnSong.Companion(null);
   @NotNull
   private final String id;
   @NotNull
   private final String title;
   @NotNull
   private final String image;
   @NotNull
   private final String explicitContent;
   @NotNull
   private final DesktopSaavnMoreInfo moreInfo;

   public DesktopSaavnSong(
      @NotNull String id, @NotNull String title, @NotNull String image, @NotNull String explicitContent, @NotNull DesktopSaavnMoreInfo moreInfo
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(image, "image");
      Intrinsics.checkNotNullParameter(explicitContent, "explicitContent");
      Intrinsics.checkNotNullParameter(moreInfo, "moreInfo");
      super();
      this.id = id;
      this.title = title;
      this.image = image;
      this.explicitContent = explicitContent;
      this.moreInfo = moreInfo;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getImage() {
      return this.image;
   }

   @NotNull
   public final String getExplicitContent() {
      return this.explicitContent;
   }

   @NotNull
   public final DesktopSaavnMoreInfo getMoreInfo() {
      return this.moreInfo;
   }

   public final boolean isExplicit() {
      return Intrinsics.areEqual(this.explicitContent, "1") || StringsKt.equals(this.explicitContent, "true", true);
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @NotNull
   public final String component3() {
      return this.image;
   }

   @NotNull
   public final String component4() {
      return this.explicitContent;
   }

   @NotNull
   public final DesktopSaavnMoreInfo component5() {
      return this.moreInfo;
   }

   @NotNull
   public final DesktopSaavnSong copy(
      @NotNull String id, @NotNull String title, @NotNull String image, @NotNull String explicitContent, @NotNull DesktopSaavnMoreInfo moreInfo
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(image, "image");
      Intrinsics.checkNotNullParameter(explicitContent, "explicitContent");
      Intrinsics.checkNotNullParameter(moreInfo, "moreInfo");
      return new DesktopSaavnSong(id, title, image, explicitContent, moreInfo);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSaavnSong(id="
         + this.id
         + ", title="
         + this.title
         + ", image="
         + this.image
         + ", explicitContent="
         + this.explicitContent
         + ", moreInfo="
         + this.moreInfo
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.title.hashCode();
      result = result * 31 + this.image.hashCode();
      result = result * 31 + this.explicitContent.hashCode();
      return result * 31 + this.moreInfo.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopSaavnSong var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.image, var2.image)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.explicitContent, var2.explicitContent) ? false : Intrinsics.areEqual(this.moreInfo, var2.moreInfo);
      }
   }

   public DesktopSaavnSong() {
      this(null, null, null, null, null, 31, null);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSaavnSong$Companion;",
            "",
            "<init>",
            "()V",
            "serializer",
            "Lkotlinx/serialization/KSerializer;",
            "Lcom/music/bitchord/desktop/DesktopSaavnSong;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final KSerializer<DesktopSaavnSong> serializer() {
         return DesktopSaavnSong.$serializer.INSTANCE;
      }
   }
}
