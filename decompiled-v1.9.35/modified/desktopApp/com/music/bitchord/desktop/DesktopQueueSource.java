package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.PlaybackSourceType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopQueueSource;",
         "",
         "title",
         "",
         "type",
         "Lcom/music/bitchord/data/model/PlaybackSourceType;",
         "id",
         "<init>",
         "(Ljava/lang/String;Lcom/music/bitchord/data/model/PlaybackSourceType;Ljava/lang/String;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/music/bitchord/data/model/PlaybackSourceType;",
         "getId",
         "component1",
         "component2",
         "component3",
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
public final class DesktopQueueSource {
   @NotNull
   private final String title;
   @NotNull
   private final PlaybackSourceType type;
   @Nullable
   private final String id;
   public static final int $stable;

   public DesktopQueueSource(@NotNull String title, @NotNull PlaybackSourceType type, @Nullable String id) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(type, "type");
      super();
      this.title = title;
      this.type = type;
      this.id = id;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final PlaybackSourceType getType() {
      return this.type;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String component1() {
      return this.title;
   }

   @NotNull
   public final PlaybackSourceType component2() {
      return this.type;
   }

   @Nullable
   public final String component3() {
      return this.id;
   }

   @NotNull
   public final DesktopQueueSource copy(@NotNull String title, @NotNull PlaybackSourceType type, @Nullable String id) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(type, "type");
      return new DesktopQueueSource(title, type, id);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopQueueSource(title=" + this.title + ", type=" + this.type + ", id=" + this.id + ")";
   }

   @Override
   public int hashCode() {
      int result = this.title.hashCode();
      result = result * 31 + this.type.hashCode();
      return result * 31 + (this.id == null ? 0 : this.id.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopQueueSource var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else {
         return this.type != var2.type ? false : Intrinsics.areEqual(this.id, var2.id);
      }
   }
}
