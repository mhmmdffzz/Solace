package com.music.bitchord.ui.screens;

import androidx.compose.ui.graphics.ColorFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f",
   d2 = {
         "Lcom/music/bitchord/ui/screens/MoodTone;",
         "",
         "stripe",
         "Landroidx/compose/ui/graphics/Color;",
         "placeholder",
         "duotone",
         "Landroidx/compose/ui/graphics/ColorFilter;",
         "<init>",
         "(JJLandroidx/compose/ui/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getStripe-0d7_KjU",
         "()J",
         "J",
         "getPlaceholder-0d7_KjU",
         "getDuotone",
         "()Landroidx/compose/ui/graphics/ColorFilter;",
         "sharedUi"
   }
)
final class MoodTone {
   private final long stripe;
   private final long placeholder;
   @NotNull
   private final ColorFilter duotone;

   private MoodTone(long stripe, long placeholder, ColorFilter duotone) {
      Intrinsics.checkNotNullParameter(duotone, "duotone");
      super();
      this.stripe = stripe;
      this.placeholder = placeholder;
      this.duotone = duotone;
   }

   public final long getStripe_0d7_KjU/* $VF was: getStripe-0d7_KjU */() {
      return this.stripe;
   }

   public final long getPlaceholder_0d7_KjU/* $VF was: getPlaceholder-0d7_KjU */() {
      return this.placeholder;
   }

   @NotNull
   public final ColorFilter getDuotone() {
      return this.duotone;
   }
}
