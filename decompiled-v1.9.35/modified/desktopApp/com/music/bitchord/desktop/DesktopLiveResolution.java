package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLiveResolution;",
         "",
         "stream",
         "Lcom/music/bitchord/desktop/DesktopStream;",
         "pendingSubstitute",
         "Lkotlinx/coroutines/Deferred;",
         "<init>",
         "(Lcom/music/bitchord/desktop/DesktopStream;Lkotlinx/coroutines/Deferred;)V",
         "getStream",
         "()Lcom/music/bitchord/desktop/DesktopStream;",
         "getPendingSubstitute",
         "()Lkotlinx/coroutines/Deferred;",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
public final class DesktopLiveResolution {
   @NotNull
   private final DesktopStream stream;
   @Nullable
   private final Deferred<DesktopStream> pendingSubstitute;
   public static final int $stable = 8;

   public DesktopLiveResolution(@NotNull DesktopStream stream, @Nullable Deferred<DesktopStream> pendingSubstitute) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      super();
      this.stream = stream;
      this.pendingSubstitute = pendingSubstitute;
   }

   @NotNull
   public final DesktopStream getStream() {
      return this.stream;
   }

   @Nullable
   public final Deferred<DesktopStream> getPendingSubstitute() {
      return this.pendingSubstitute;
   }
}
