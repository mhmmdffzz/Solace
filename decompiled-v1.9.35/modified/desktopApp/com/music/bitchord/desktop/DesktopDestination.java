package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0014",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopDestination;",
         "",
         "id",
         "",
         "key",
         "english",
         "<init>",
         "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getId",
         "()Ljava/lang/String;",
         "LISTEN_NOW",
         "EXPLORE",
         "LIBRARY",
         "SEARCH",
         "HISTORY",
         "DOWNLOADS",
         "LOCAL_MUSIC",
         "SETTINGS",
         "label",
         "getLabel",
         "desktopApp"
   }
)
public enum DesktopDestination {
   LISTEN_NOW("listen-now", "d_home", "Home"),
   EXPLORE("explore", "d_new", "New"),
   LIBRARY("library", "library", "Library"),
   SEARCH("search", "search", "Search"),
   HISTORY("history", "d_recently_played", "Recently Played"),
   DOWNLOADS("downloads", "downloads", "Downloads"),
   LOCAL_MUSIC("local-music", "local_music", "Local Music"),
   SETTINGS("settings", "settings", "Settings");

   @NotNull
   private final String id;
   @NotNull
   private final String key;
   @NotNull
   private final String english;

   DesktopDestination(String id, String key, String english) {
      this.id = id;
      this.key = key;
      this.english = english;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getLabel() {
      return DesktopStrings.INSTANCE.get(this.key, this.english);
   }

   @NotNull
   public static EnumEntries<DesktopDestination> getEntries() {
      return $ENTRIES;
   }
}
