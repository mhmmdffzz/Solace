package com.music.bitchord.desktop;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\"",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;",
         "",
         "primaryArtists",
         "",
         "Lcom/music/bitchord/desktop/DesktopSaavnArtist;",
         "<init>",
         "(Ljava/util/List;)V",
         "seen0",
         "",
         "serializationConstructorMarker",
         "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
         "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
         "getPrimaryArtists$annotations",
         "()V",
         "getPrimaryArtists",
         "()Ljava/util/List;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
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
final class DesktopSaavnArtistMap {
   @NotNull
   public static final DesktopSaavnArtistMap.Companion Companion = new DesktopSaavnArtistMap.Companion(null);
   @NotNull
   private final List<DesktopSaavnArtist> primaryArtists;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] $childSerializers;

   public DesktopSaavnArtistMap(@NotNull List<DesktopSaavnArtist> primaryArtists) {
      Intrinsics.checkNotNullParameter(primaryArtists, "primaryArtists");
      super();
      this.primaryArtists = primaryArtists;
   }

   @NotNull
   public final List<DesktopSaavnArtist> getPrimaryArtists() {
      return this.primaryArtists;
   }

   @NotNull
   public final List<DesktopSaavnArtist> component1() {
      return this.primaryArtists;
   }

   @NotNull
   public final DesktopSaavnArtistMap copy(@NotNull List<DesktopSaavnArtist> primaryArtists) {
      Intrinsics.checkNotNullParameter(primaryArtists, "primaryArtists");
      return new DesktopSaavnArtistMap(primaryArtists);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSaavnArtistMap(primaryArtists=" + this.primaryArtists + ")";
   }

   @Override
   public int hashCode() {
      return this.primaryArtists.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof DesktopSaavnArtistMap var2) ? false : Intrinsics.areEqual(this.primaryArtists, var2.primaryArtists);
      }
   }

   public DesktopSaavnArtistMap() {
      this(null, 1, null);
   }

   static {
      Lazy[] var0 = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(DesktopSaavnArtist.$serializer.INSTANCE))};
      $childSerializers = var0;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSaavnArtistMap$Companion;",
            "",
            "<init>",
            "()V",
            "serializer",
            "Lkotlinx/serialization/KSerializer;",
            "Lcom/music/bitchord/desktop/DesktopSaavnArtistMap;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final KSerializer<DesktopSaavnArtistMap> serializer() {
         return DesktopSaavnArtistMap.$serializer.INSTANCE;
      }
   }
}
