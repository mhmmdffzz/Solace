package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSaavnArtist;",
         "",
         "name",
         "",
         "<init>",
         "(Ljava/lang/String;)V",
         "seen0",
         "",
         "serializationConstructorMarker",
         "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
         "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
         "getName",
         "()Ljava/lang/String;",
         "component1",
         "copy",
         "equals",
         "",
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
final class DesktopSaavnArtist {
   @NotNull
   public static final DesktopSaavnArtist.Companion Companion = new DesktopSaavnArtist.Companion(null);
   @NotNull
   private final String name;

   public DesktopSaavnArtist(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      super();
      this.name = name;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final DesktopSaavnArtist copy(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return new DesktopSaavnArtist(name);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSaavnArtist(name=" + this.name + ")";
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof DesktopSaavnArtist var2) ? false : Intrinsics.areEqual(this.name, var2.name);
      }
   }

   public DesktopSaavnArtist() {
      this(null, 1, null);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSaavnArtist$Companion;",
            "",
            "<init>",
            "()V",
            "serializer",
            "Lkotlinx/serialization/KSerializer;",
            "Lcom/music/bitchord/desktop/DesktopSaavnArtist;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final KSerializer<DesktopSaavnArtist> serializer() {
         return DesktopSaavnArtist.$serializer.INSTANCE;
      }
   }
}
