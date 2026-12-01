package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\u0000J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRepeatMode;",
         "",
         "<init>",
         "(Ljava/lang/String;I)V",
         "OFF",
         "ALL",
         "ONE",
         "next",
         "label",
         "",
         "menuLabel",
         "desktopApp"
   }
)
public enum DesktopRepeatMode {
   OFF,
   ALL,
   ONE;

   @NotNull
   public final DesktopRepeatMode next() {
      return switch (this) {
         case OFF -> ALL;
         case ALL -> ONE;
         case ONE -> OFF;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final String label() {
      return switch (this) {
         case OFF -> DesktopStrings.INSTANCE.get("d_off", "Off");
         case ALL -> DesktopStrings.INSTANCE.get("d_all", "All");
         case ONE -> DesktopStrings.INSTANCE.get("d_one", "One");
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final String menuLabel() {
      return switch (this) {
         case OFF -> DesktopStrings.INSTANCE.get("repeat_off", "Repeat off");
         case ALL -> DesktopStrings.INSTANCE.get("repeat_all", "Repeat all");
         case ONE -> DesktopStrings.INSTANCE.get("repeat_one", "Repeat one");
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public static EnumEntries<DesktopRepeatMode> getEntries() {
      return $ENTRIES;
   }
}
