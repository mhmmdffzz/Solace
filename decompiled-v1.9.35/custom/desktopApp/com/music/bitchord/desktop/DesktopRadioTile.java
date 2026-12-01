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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioTile;",
         "",
         "key",
         "",
         "title",
         "subtitle",
         "artworkUrl",
         "playing",
         "",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V",
         "getKey",
         "()Ljava/lang/String;",
         "getTitle",
         "getSubtitle",
         "getArtworkUrl",
         "getPlaying",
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
         "",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopRadioTile {
   @NotNull
   private final String key;
   @NotNull
   private final String title;
   @Nullable
   private final String subtitle;
   @Nullable
   private final String artworkUrl;
   private final boolean playing;
   public static final int $stable;

   public DesktopRadioTile(@NotNull String key, @NotNull String title, @Nullable String subtitle, @Nullable String artworkUrl, boolean playing) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(title, "title");
      super();
      this.key = key;
      this.title = title;
      this.subtitle = subtitle;
      this.artworkUrl = artworkUrl;
      this.playing = playing;
   }

   @NotNull
   public final String getKey() {
      return this.key;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getSubtitle() {
      return this.subtitle;
   }

   @Nullable
   public final String getArtworkUrl() {
      return this.artworkUrl;
   }

   public final boolean getPlaying() {
      return this.playing;
   }

   @NotNull
   public final String component1() {
      return this.key;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @Nullable
   public final String component3() {
      return this.subtitle;
   }

   @Nullable
   public final String component4() {
      return this.artworkUrl;
   }

   public final boolean component5() {
      return this.playing;
   }

   @NotNull
   public final DesktopRadioTile copy(@NotNull String key, @NotNull String title, @Nullable String subtitle, @Nullable String artworkUrl, boolean playing) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(title, "title");
      return new DesktopRadioTile(key, title, subtitle, artworkUrl, playing);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopRadioTile(key="
         + this.key
         + ", title="
         + this.title
         + ", subtitle="
         + this.subtitle
         + ", artworkUrl="
         + this.artworkUrl
         + ", playing="
         + this.playing
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.key.hashCode();
      result = result * 31 + this.title.hashCode();
      result = result * 31 + (this.subtitle == null ? 0 : this.subtitle.hashCode());
      result = result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
      return result * 31 + Boolean.hashCode(this.playing);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopRadioTile var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.key, var2.key)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.subtitle, var2.subtitle)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl) ? false : this.playing == var2.playing;
      }
   }
}
