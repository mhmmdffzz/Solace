package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0088\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u000bHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013¨\u00064",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
         "",
         "heroUrl",
         "",
         "portraitUrl",
         "wideVideoUrl",
         "squareVideoUrl",
         "logoUrl",
         "logoAspect",
         "",
         "background",
         "",
         "accent",
         "keyColor",
         "bio",
         "pageUrl",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FIILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V",
         "getHeroUrl",
         "()Ljava/lang/String;",
         "getPortraitUrl",
         "getWideVideoUrl",
         "getSquareVideoUrl",
         "getLogoUrl",
         "getLogoAspect",
         "()F",
         "getBackground",
         "()I",
         "getAccent",
         "getKeyColor",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getBio",
         "getPageUrl",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "component10",
         "component11",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FIILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopAppleArtistArt {
   @NotNull
   private final String heroUrl;
   @Nullable
   private final String portraitUrl;
   @Nullable
   private final String wideVideoUrl;
   @Nullable
   private final String squareVideoUrl;
   @Nullable
   private final String logoUrl;
   private final float logoAspect;
   private final int background;
   private final int accent;
   @Nullable
   private final Integer keyColor;
   @Nullable
   private final String bio;
   @NotNull
   private final String pageUrl;
   public static final int $stable;

   public DesktopAppleArtistArt(
      @NotNull String heroUrl,
      @Nullable String portraitUrl,
      @Nullable String wideVideoUrl,
      @Nullable String squareVideoUrl,
      @Nullable String logoUrl,
      float logoAspect,
      int background,
      int accent,
      @Nullable Integer keyColor,
      @Nullable String bio,
      @NotNull String pageUrl
   ) {
      Intrinsics.checkNotNullParameter(heroUrl, "heroUrl");
      Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
      super();
      this.heroUrl = heroUrl;
      this.portraitUrl = portraitUrl;
      this.wideVideoUrl = wideVideoUrl;
      this.squareVideoUrl = squareVideoUrl;
      this.logoUrl = logoUrl;
      this.logoAspect = logoAspect;
      this.background = background;
      this.accent = accent;
      this.keyColor = keyColor;
      this.bio = bio;
      this.pageUrl = pageUrl;
   }

   @NotNull
   public final String getHeroUrl() {
      return this.heroUrl;
   }

   @Nullable
   public final String getPortraitUrl() {
      return this.portraitUrl;
   }

   @Nullable
   public final String getWideVideoUrl() {
      return this.wideVideoUrl;
   }

   @Nullable
   public final String getSquareVideoUrl() {
      return this.squareVideoUrl;
   }

   @Nullable
   public final String getLogoUrl() {
      return this.logoUrl;
   }

   public final float getLogoAspect() {
      return this.logoAspect;
   }

   public final int getBackground() {
      return this.background;
   }

   public final int getAccent() {
      return this.accent;
   }

   @Nullable
   public final Integer getKeyColor() {
      return this.keyColor;
   }

   @Nullable
   public final String getBio() {
      return this.bio;
   }

   @NotNull
   public final String getPageUrl() {
      return this.pageUrl;
   }

   @NotNull
   public final String component1() {
      return this.heroUrl;
   }

   @Nullable
   public final String component2() {
      return this.portraitUrl;
   }

   @Nullable
   public final String component3() {
      return this.wideVideoUrl;
   }

   @Nullable
   public final String component4() {
      return this.squareVideoUrl;
   }

   @Nullable
   public final String component5() {
      return this.logoUrl;
   }

   public final float component6() {
      return this.logoAspect;
   }

   public final int component7() {
      return this.background;
   }

   public final int component8() {
      return this.accent;
   }

   @Nullable
   public final Integer component9() {
      return this.keyColor;
   }

   @Nullable
   public final String component10() {
      return this.bio;
   }

   @NotNull
   public final String component11() {
      return this.pageUrl;
   }

   @NotNull
   public final DesktopAppleArtistArt copy(
      @NotNull String heroUrl,
      @Nullable String portraitUrl,
      @Nullable String wideVideoUrl,
      @Nullable String squareVideoUrl,
      @Nullable String logoUrl,
      float logoAspect,
      int background,
      int accent,
      @Nullable Integer keyColor,
      @Nullable String bio,
      @NotNull String pageUrl
   ) {
      Intrinsics.checkNotNullParameter(heroUrl, "heroUrl");
      Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
      return new DesktopAppleArtistArt(heroUrl, portraitUrl, wideVideoUrl, squareVideoUrl, logoUrl, logoAspect, background, accent, keyColor, bio, pageUrl);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopAppleArtistArt(heroUrl="
         + this.heroUrl
         + ", portraitUrl="
         + this.portraitUrl
         + ", wideVideoUrl="
         + this.wideVideoUrl
         + ", squareVideoUrl="
         + this.squareVideoUrl
         + ", logoUrl="
         + this.logoUrl
         + ", logoAspect="
         + this.logoAspect
         + ", background="
         + this.background
         + ", accent="
         + this.accent
         + ", keyColor="
         + this.keyColor
         + ", bio="
         + this.bio
         + ", pageUrl="
         + this.pageUrl
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.heroUrl.hashCode();
      result = result * 31 + (this.portraitUrl == null ? 0 : this.portraitUrl.hashCode());
      result = result * 31 + (this.wideVideoUrl == null ? 0 : this.wideVideoUrl.hashCode());
      result = result * 31 + (this.squareVideoUrl == null ? 0 : this.squareVideoUrl.hashCode());
      result = result * 31 + (this.logoUrl == null ? 0 : this.logoUrl.hashCode());
      result = result * 31 + Float.hashCode(this.logoAspect);
      result = result * 31 + Integer.hashCode(this.background);
      result = result * 31 + Integer.hashCode(this.accent);
      result = result * 31 + (this.keyColor == null ? 0 : this.keyColor.hashCode());
      result = result * 31 + (this.bio == null ? 0 : this.bio.hashCode());
      return result * 31 + this.pageUrl.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopAppleArtistArt var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.heroUrl, var2.heroUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.portraitUrl, var2.portraitUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.wideVideoUrl, var2.wideVideoUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.squareVideoUrl, var2.squareVideoUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.logoUrl, var2.logoUrl)) {
         return false;
      } else if (Float.compare(this.logoAspect, var2.logoAspect) != 0) {
         return false;
      } else if (this.background != var2.background) {
         return false;
      } else if (this.accent != var2.accent) {
         return false;
      } else if (!Intrinsics.areEqual(this.keyColor, var2.keyColor)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bio, var2.bio) ? false : Intrinsics.areEqual(this.pageUrl, var2.pageUrl);
      }
   }
}
