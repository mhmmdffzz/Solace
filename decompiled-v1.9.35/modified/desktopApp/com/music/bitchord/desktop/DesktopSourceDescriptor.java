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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0014\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006(",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSourceDescriptor;",
         "",
         "id",
         "",
         "name",
         "detail",
         "kind",
         "Lcom/music/bitchord/desktop/DesktopSourceKind;",
         "configured",
         "",
         "enabled",
         "supportsLossless",
         "skippedByQuality",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopSourceKind;ZZZZ)V",
         "getId",
         "()Ljava/lang/String;",
         "getName",
         "getDetail",
         "getKind",
         "()Lcom/music/bitchord/desktop/DesktopSourceKind;",
         "getConfigured",
         "()Z",
         "getEnabled",
         "getSupportsLossless",
         "getSkippedByQuality",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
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
public final class DesktopSourceDescriptor {
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String detail;
   @NotNull
   private final DesktopSourceKind kind;
   private final boolean configured;
   private final boolean enabled;
   private final boolean supportsLossless;
   private final boolean skippedByQuality;
   public static final int $stable;

   public DesktopSourceDescriptor(
      @NotNull String id,
      @NotNull String name,
      @NotNull String detail,
      @NotNull DesktopSourceKind kind,
      boolean configured,
      boolean enabled,
      boolean supportsLossless,
      boolean skippedByQuality
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(detail, "detail");
      Intrinsics.checkNotNullParameter(kind, "kind");
      super();
      this.id = id;
      this.name = name;
      this.detail = detail;
      this.kind = kind;
      this.configured = configured;
      this.enabled = enabled;
      this.supportsLossless = supportsLossless;
      this.skippedByQuality = skippedByQuality;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getDetail() {
      return this.detail;
   }

   @NotNull
   public final DesktopSourceKind getKind() {
      return this.kind;
   }

   public final boolean getConfigured() {
      return this.configured;
   }

   public final boolean getEnabled() {
      return this.enabled;
   }

   public final boolean getSupportsLossless() {
      return this.supportsLossless;
   }

   public final boolean getSkippedByQuality() {
      return this.skippedByQuality;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.detail;
   }

   @NotNull
   public final DesktopSourceKind component4() {
      return this.kind;
   }

   public final boolean component5() {
      return this.configured;
   }

   public final boolean component6() {
      return this.enabled;
   }

   public final boolean component7() {
      return this.supportsLossless;
   }

   public final boolean component8() {
      return this.skippedByQuality;
   }

   @NotNull
   public final DesktopSourceDescriptor copy(
      @NotNull String id,
      @NotNull String name,
      @NotNull String detail,
      @NotNull DesktopSourceKind kind,
      boolean configured,
      boolean enabled,
      boolean supportsLossless,
      boolean skippedByQuality
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(detail, "detail");
      Intrinsics.checkNotNullParameter(kind, "kind");
      return new DesktopSourceDescriptor(id, name, detail, kind, configured, enabled, supportsLossless, skippedByQuality);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSourceDescriptor(id="
         + this.id
         + ", name="
         + this.name
         + ", detail="
         + this.detail
         + ", kind="
         + this.kind
         + ", configured="
         + this.configured
         + ", enabled="
         + this.enabled
         + ", supportsLossless="
         + this.supportsLossless
         + ", skippedByQuality="
         + this.skippedByQuality
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.detail.hashCode();
      result = result * 31 + this.kind.hashCode();
      result = result * 31 + Boolean.hashCode(this.configured);
      result = result * 31 + Boolean.hashCode(this.enabled);
      result = result * 31 + Boolean.hashCode(this.supportsLossless);
      return result * 31 + Boolean.hashCode(this.skippedByQuality);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopSourceDescriptor var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.detail, var2.detail)) {
         return false;
      } else if (this.kind != var2.kind) {
         return false;
      } else if (this.configured != var2.configured) {
         return false;
      } else if (this.enabled != var2.enabled) {
         return false;
      } else {
         return this.supportsLossless != var2.supportsLossless ? false : this.skippedByQuality == var2.skippedByQuality;
      }
   }
}
