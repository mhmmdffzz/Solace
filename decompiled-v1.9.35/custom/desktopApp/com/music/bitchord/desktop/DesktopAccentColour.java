package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u000f",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAccentColour;",
         "",
         "key",
         "",
         "label",
         "colour",
         "Landroidx/compose/ui/graphics/Color;",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getKey",
         "()Ljava/lang/String;",
         "getLabel",
         "getColour-0d7_KjU",
         "()J",
         "J",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopAccentColour {
   @NotNull
   private final String key;
   @NotNull
   private final String label;
   private final long colour;
   public static final int $stable;

   private DesktopAccentColour(String key, String label, long colour) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(label, "label");
      super();
      this.key = key;
      this.label = label;
      this.colour = colour;
   }

   @NotNull
   public final String getKey() {
      return this.key;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   public final long getColour_0d7_KjU/* $VF was: getColour-0d7_KjU */() {
      return this.colour;
   }
}
