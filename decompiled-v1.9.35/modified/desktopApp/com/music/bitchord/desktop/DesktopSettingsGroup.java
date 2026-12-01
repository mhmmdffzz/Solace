package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSettingsGroup;",
         "",
         "page",
         "Lcom/music/bitchord/desktop/DesktopSettingsPage;",
         "<init>",
         "(Ljava/lang/String;ILcom/music/bitchord/desktop/DesktopSettingsPage;)V",
         "getPage",
         "()Lcom/music/bitchord/desktop/DesktopSettingsPage;",
         "PLAYBACK",
         "AUDIO",
         "APPEARANCE",
         "LYRICS",
         "LOCAL_MUSIC",
         "SOURCES",
         "STORAGE",
         "ACCOUNT",
         "GENERAL",
         "desktopApp"
   }
)
enum DesktopSettingsGroup {
   PLAYBACK(DesktopSettingsPage.PLAYBACK),
   AUDIO(DesktopSettingsPage.AUDIO),
   APPEARANCE(DesktopSettingsPage.APPEARANCE),
   LYRICS(DesktopSettingsPage.LYRICS),
   LOCAL_MUSIC(DesktopSettingsPage.SOURCES),
   SOURCES(DesktopSettingsPage.SOURCES),
   STORAGE(DesktopSettingsPage.STORAGE),
   ACCOUNT(DesktopSettingsPage.ACCOUNT),
   GENERAL(DesktopSettingsPage.GENERAL);

   @NotNull
   private final DesktopSettingsPage page;

   DesktopSettingsGroup(DesktopSettingsPage page) {
      this.page = page;
   }

   @NotNull
   public final DesktopSettingsPage getPage() {
      return this.page;
   }

   @NotNull
   public static EnumEntries<DesktopSettingsGroup> getEntries() {
      return $ENTRIES;
   }
}
