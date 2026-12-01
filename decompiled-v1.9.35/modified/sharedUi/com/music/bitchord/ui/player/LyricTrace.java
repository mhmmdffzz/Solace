package com.music.bitchord.ui.player;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f",
   d2 = {
         "Lcom/music/bitchord/ui/player/LyricTrace;",
         "",
         "<init>",
         "()V",
         "sink",
         "Lkotlin/Function1;",
         "",
         "",
         "getSink",
         "()Lkotlin/jvm/functions/Function1;",
         "setSink",
         "(Lkotlin/jvm/functions/Function1;)V",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 0)
public final class LyricTrace {
   @NotNull
   public static final LyricTrace INSTANCE = new LyricTrace();
   @Nullable
   private static Function1<? super String, Unit> sink;
   public static final int $stable = 8;

   private LyricTrace() {
   }

   @Nullable
   public final Function1<String, Unit> getSink() {
      return sink;
   }

   public final void setSink(@Nullable Function1<? super String, Unit> var1) {
      sink = var1/* $VF was: <set-?> */;
   }
}
