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
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006 ",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSaavnSearchResponse;",
         "",
         "results",
         "",
         "Lcom/music/bitchord/desktop/DesktopSaavnSong;",
         "<init>",
         "(Ljava/util/List;)V",
         "seen0",
         "",
         "serializationConstructorMarker",
         "Lkotlinx/serialization/internal/SerializationConstructorMarker;",
         "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V",
         "getResults",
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
final class DesktopSaavnSearchResponse {
   @NotNull
   public static final DesktopSaavnSearchResponse.Companion Companion = new DesktopSaavnSearchResponse.Companion(null);
   @NotNull
   private final List<DesktopSaavnSong> results;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] $childSerializers;

   public DesktopSaavnSearchResponse(@NotNull List<DesktopSaavnSong> results) {
      Intrinsics.checkNotNullParameter(results, "results");
      super();
      this.results = results;
   }

   @NotNull
   public final List<DesktopSaavnSong> getResults() {
      return this.results;
   }

   @NotNull
   public final List<DesktopSaavnSong> component1() {
      return this.results;
   }

   @NotNull
   public final DesktopSaavnSearchResponse copy(@NotNull List<DesktopSaavnSong> results) {
      Intrinsics.checkNotNullParameter(results, "results");
      return new DesktopSaavnSearchResponse(results);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSaavnSearchResponse(results=" + this.results + ")";
   }

   @Override
   public int hashCode() {
      return this.results.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof DesktopSaavnSearchResponse var2) ? false : Intrinsics.areEqual(this.results, var2.results);
      }
   }

   public DesktopSaavnSearchResponse() {
      this(null, 1, null);
   }

   static {
      Lazy[] var0 = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(DesktopSaavnSong.$serializer.INSTANCE))};
      $childSerializers = var0;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopSaavnSearchResponse$Companion;",
            "",
            "<init>",
            "()V",
            "serializer",
            "Lkotlinx/serialization/KSerializer;",
            "Lcom/music/bitchord/desktop/DesktopSaavnSearchResponse;",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final KSerializer<DesktopSaavnSearchResponse> serializer() {
         return DesktopSaavnSearchResponse.$serializer.INSTANCE;
      }
   }
}
