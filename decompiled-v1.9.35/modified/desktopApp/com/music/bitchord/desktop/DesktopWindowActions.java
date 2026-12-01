package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopWindowActions;",
         "",
         "minimize",
         "Lkotlin/Function0;",
         "",
         "toggleMaximize",
         "close",
         "<init>",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
         "getMinimize",
         "()Lkotlin/jvm/functions/Function0;",
         "getToggleMaximize",
         "getClose",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopWindowActions {
   @NotNull
   private final Function0<Unit> minimize;
   @NotNull
   private final Function0<Unit> toggleMaximize;
   @NotNull
   private final Function0<Unit> close;
   public static final int $stable;

   public DesktopWindowActions(@NotNull Function0<Unit> minimize, @NotNull Function0<Unit> toggleMaximize, @NotNull Function0<Unit> close) {
      Intrinsics.checkNotNullParameter(minimize, "minimize");
      Intrinsics.checkNotNullParameter(toggleMaximize, "toggleMaximize");
      Intrinsics.checkNotNullParameter(close, "close");
      super();
      this.minimize = minimize;
      this.toggleMaximize = toggleMaximize;
      this.close = close;
   }

   @NotNull
   public final Function0<Unit> getMinimize() {
      return this.minimize;
   }

   @NotNull
   public final Function0<Unit> getToggleMaximize() {
      return this.toggleMaximize;
   }

   @NotNull
   public final Function0<Unit> getClose() {
      return this.close;
   }
}
