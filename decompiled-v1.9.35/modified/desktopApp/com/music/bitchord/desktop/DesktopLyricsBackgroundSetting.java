package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLyricsBackgroundSetting;",
         "",
         "<init>",
         "()V",
         "KEY",
         "",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "getPersistence",
         "()Lcom/music/bitchord/desktop/DesktopPersistence;",
         "persistence$delegate",
         "Lkotlin/Lazy;",
         "enabled",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "getEnabled",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "set",
         "",
         "value",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
public final class DesktopLyricsBackgroundSetting {
   @NotNull
   public static final DesktopLyricsBackgroundSetting INSTANCE = new DesktopLyricsBackgroundSetting();
   @NotNull
   private static final String KEY = "lyrics_background";
   @NotNull
   private static final Lazy persistence$delegate = LazyKt.lazy(DesktopLyricsBackgroundSetting::persistence_delegate$lambda$0);
   @NotNull
   private static final MutableStateFlow<Boolean> enabled = StateFlowKt.MutableStateFlow(INSTANCE.getPersistence().boolean("lyrics_background", false));
   public static final int $stable = 8;

   private DesktopLyricsBackgroundSetting() {
   }

   private final DesktopPersistence getPersistence() {
      Lazy var1 = persistence$delegate;
      return (DesktopPersistence)var1.getValue();
   }

   @NotNull
   public final MutableStateFlow<Boolean> getEnabled() {
      return enabled;
   }

   public final void set(boolean value) {
      this.getPersistence().saveBoolean("lyrics_background", value);
      enabled.setValue(value);
   }

   private static final DesktopPersistence persistence_delegate$lambda$0() {
      return new DesktopPersistence();
   }
}
