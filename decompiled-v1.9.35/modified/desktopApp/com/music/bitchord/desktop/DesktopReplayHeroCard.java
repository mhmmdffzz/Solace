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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopReplayHeroCard;",
         "",
         "label",
         "",
         "value",
         "detail",
         "artworkUrl",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getLabel",
         "()Ljava/lang/String;",
         "getValue",
         "getDetail",
         "getArtworkUrl",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class DesktopReplayHeroCard {
   @NotNull
   private final String label;
   @NotNull
   private final String value;
   @Nullable
   private final String detail;
   @Nullable
   private final String artworkUrl;
   public static final int $stable;

   public DesktopReplayHeroCard(@NotNull String label, @NotNull String value, @Nullable String detail, @Nullable String artworkUrl) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(value, "value");
      super();
      this.label = label;
      this.value = value;
      this.detail = detail;
      this.artworkUrl = artworkUrl;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   @NotNull
   public final String getValue() {
      return this.value;
   }

   @Nullable
   public final String getDetail() {
      return this.detail;
   }

   @Nullable
   public final String getArtworkUrl() {
      return this.artworkUrl;
   }

   @NotNull
   public final String component1() {
      return this.label;
   }

   @NotNull
   public final String component2() {
      return this.value;
   }

   @Nullable
   public final String component3() {
      return this.detail;
   }

   @Nullable
   public final String component4() {
      return this.artworkUrl;
   }

   @NotNull
   public final DesktopReplayHeroCard copy(@NotNull String label, @NotNull String value, @Nullable String detail, @Nullable String artworkUrl) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(value, "value");
      return new DesktopReplayHeroCard(label, value, detail, artworkUrl);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopReplayHeroCard(label=" + this.label + ", value=" + this.value + ", detail=" + this.detail + ", artworkUrl=" + this.artworkUrl + ")";
   }

   @Override
   public int hashCode() {
      int result = this.label.hashCode();
      result = result * 31 + this.value.hashCode();
      result = result * 31 + (this.detail == null ? 0 : this.detail.hashCode());
      return result * 31 + (this.artworkUrl == null ? 0 : this.artworkUrl.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopReplayHeroCard var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.label, var2.label)) {
         return false;
      } else if (!Intrinsics.areEqual(this.value, var2.value)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.detail, var2.detail) ? false : Intrinsics.areEqual(this.artworkUrl, var2.artworkUrl);
      }
   }
}
