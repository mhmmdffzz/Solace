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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "",
         "id",
         "",
         "title",
         "artworkUrl",
         "streamUrl",
         "transport",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getId",
         "()Ljava/lang/String;",
         "getTitle",
         "getArtworkUrl",
         "getStreamUrl",
         "getTransport",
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
public final class DesktopRadioStation {
   @NotNull
   private final String id;
   @NotNull
   private final String title;
   @Nullable
   private final String artworkUrl;
   @NotNull
   private final String streamUrl;
   @Nullable
   private final String transport;
   public static final int $stable;

   public DesktopRadioStation(@NotNull String id, @NotNull String title, @Nullable String artworkUrl, @NotNull String streamUrl, @Nullable String transport) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
      super();
      this.id = id;
      this.title = title;
      this.artworkUrl = artworkUrl;
      this.streamUrl = streamUrl;
      this.transport = transport;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getArtworkUrl() {
      return this.artworkUrl;
   }

   @NotNull
   public final String getStreamUrl() {
      return this.streamUrl;
   }

   @Nullable
   public final String getTransport() {
      return this.transport;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @Nullable
   public final String component3() {
      return this.artworkUrl;
   }

   @NotNull
   public final String component4() {
      return this.streamUrl;
   }

   @Nullable
   public final String component5() {
      return this.transport;
   }

   @NotNull
   public final DesktopRadioStation copy(
      @NotNull String id, @NotNull String title, @Nullable String artworkUrl, @NotNull String streamUrl, @Nullable String transport
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
      return new DesktopRadioStation(id, title, artworkUrl, streamUrl, transport);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopRadioStation(id="
         + this.id
         + ", title="
         + this.title
         + ", artworkUrl="
         + this.artworkUrl
         + ", streamUrl="
         + this.streamUrl
         + ", transport="
         + this.transport
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.title.hashCode();
      result = result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
      result = result * 31 + this.streamUrl.hashCode();
      return result * 31 + (this.transport == null ? 0 : this.transport.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopRadioStation var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.streamUrl, var2.streamUrl) ? false : Intrinsics.areEqual(this.transport, var2.transport);
      }
   }
}
