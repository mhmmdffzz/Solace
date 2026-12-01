package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006",
   d2 = {"Lcom/music/bitchord/desktop/DesktopEqualizerMode;", "", "<init>", "(Ljava/lang/String;I)V", "DYNAMIC", "MANUAL", "desktopApp"}
)
public enum DesktopEqualizerMode {
   DYNAMIC,
   MANUAL;

   @NotNull
   public static EnumEntries<DesktopEqualizerMode> getEntries() {
      return $ENTRIES;
   }
}
