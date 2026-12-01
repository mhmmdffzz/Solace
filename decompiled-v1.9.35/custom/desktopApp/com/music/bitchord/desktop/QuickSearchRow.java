package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.BrowseItem;
import com.music.bitchord.data.model.SearchHistoryEntity;
import com.music.bitchord.data.model.Song;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0004\u000e\u000f\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016À\u0006\u0003",
   d2 = {
         "Lcom/music/bitchord/desktop/QuickSearchRow;",
         "",
         "key",
         "",
         "getKey",
         "()Ljava/lang/String;",
         "title",
         "getTitle",
         "subtitle",
         "getSubtitle",
         "artworkUrl",
         "getArtworkUrl",
         "kind",
         "getKind",
         "Track",
         "Browse",
         "Recent",
         "SearchAll",
         "Lcom/music/bitchord/desktop/QuickSearchRow$Browse;",
         "Lcom/music/bitchord/desktop/QuickSearchRow$Recent;",
         "Lcom/music/bitchord/desktop/QuickSearchRow$SearchAll;",
         "Lcom/music/bitchord/desktop/QuickSearchRow$Track;",
         "desktopApp"
   }
)
sealed interface QuickSearchRow permits QuickSearchRow.Browse, QuickSearchRow.Recent, QuickSearchRow.SearchAll, QuickSearchRow.Track {
   @NotNull
   String getKey();

   @NotNull
   String getTitle();

   @Nullable
   String getSubtitle();

   @Nullable
   String getArtworkUrl();

   @Nullable
   String getKind();

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d",
      d2 = {
            "Lcom/music/bitchord/desktop/QuickSearchRow$Browse;",
            "Lcom/music/bitchord/desktop/QuickSearchRow;",
            "item",
            "Lcom/music/bitchord/data/model/BrowseItem;",
            "<init>",
            "(Lcom/music/bitchord/data/model/BrowseItem;)V",
            "getItem",
            "()Lcom/music/bitchord/data/model/BrowseItem;",
            "key",
            "",
            "getKey",
            "()Ljava/lang/String;",
            "title",
            "getTitle",
            "subtitle",
            "getSubtitle",
            "artworkUrl",
            "getArtworkUrl",
            "kind",
            "getKind",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 0)
   final class Browse implements QuickSearchRow {
      @NotNull
      private final BrowseItem item;
      @NotNull
      private final String key;
      @NotNull
      private final String title;
      @NotNull
      private final String subtitle;
      @Nullable
      private final String artworkUrl;
      @Nullable
      private final String kind;
      public static final int $stable = 8;

      public Browse(@NotNull BrowseItem item) {
         Intrinsics.checkNotNullParameter(item, "item");
         super();
         this.item = item;
         this.key = "browse:" + this.item.getBrowseId();
         this.title = this.item.getTitle();
         this.subtitle = this.item.getSubtitle();
         this.artworkUrl = this.item.getThumbnailUrl();

         this.kind = switch (this.item.getType()) {
            case ALBUM -> DesktopStrings.INSTANCE.get("quick_search_album", "Album");
            case ARTIST -> DesktopStrings.INSTANCE.get("quick_search_artist", "Artist");
            case PLAYLIST -> DesktopStrings.INSTANCE.get("quick_search_playlist", "Playlist");
            case OTHER -> null;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      @NotNull
      public final BrowseItem getItem() {
         return this.item;
      }

      @NotNull
      @Override
      public String getKey() {
         return this.key;
      }

      @NotNull
      @Override
      public String getTitle() {
         return this.title;
      }

      @NotNull
      @Override
      public String getSubtitle() {
         return this.subtitle;
      }

      @Nullable
      @Override
      public String getArtworkUrl() {
         return this.artworkUrl;
      }

      @Nullable
      @Override
      public String getKind() {
         return this.kind;
      }

      @NotNull
      public final BrowseItem component1() {
         return this.item;
      }

      @NotNull
      public final QuickSearchRow.Browse copy(@NotNull BrowseItem item) {
         Intrinsics.checkNotNullParameter(item, "item");
         return new QuickSearchRow.Browse(item);
      }

      @NotNull
      @Override
      public String toString() {
         return "Browse(item=" + this.item + ")";
      }

      @Override
      public int hashCode() {
         return this.item.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof QuickSearchRow.Browse var2) ? false : Intrinsics.areEqual(this.item, var2.item);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f",
      d2 = {
            "Lcom/music/bitchord/desktop/QuickSearchRow$Recent;",
            "Lcom/music/bitchord/desktop/QuickSearchRow;",
            "entity",
            "Lcom/music/bitchord/data/model/SearchHistoryEntity;",
            "<init>",
            "(Lcom/music/bitchord/data/model/SearchHistoryEntity;)V",
            "getEntity",
            "()Lcom/music/bitchord/data/model/SearchHistoryEntity;",
            "key",
            "",
            "getKey",
            "()Ljava/lang/String;",
            "title",
            "getTitle",
            "subtitle",
            "getSubtitle",
            "artworkUrl",
            "getArtworkUrl",
            "kind",
            "",
            "getKind",
            "()Ljava/lang/Void;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 0)
   final class Recent implements QuickSearchRow {
      @NotNull
      private final SearchHistoryEntity entity;
      @NotNull
      private final String key;
      @NotNull
      private final String title;
      @NotNull
      private final String subtitle;
      @Nullable
      private final String artworkUrl;
      @Nullable
      private final Void kind;
      public static final int $stable = 8;

      public Recent(@NotNull SearchHistoryEntity entity) {
         Intrinsics.checkNotNullParameter(entity, "entity");
         super();
         this.entity = entity;
         this.key = "recent:" + this.entity.getId();
         this.title = this.entity.getTitle();
         this.subtitle = this.entity.getSubtitle();
         this.artworkUrl = this.entity.getArtworkUrl();
      }

      @NotNull
      public final SearchHistoryEntity getEntity() {
         return this.entity;
      }

      @NotNull
      @Override
      public String getKey() {
         return this.key;
      }

      @NotNull
      @Override
      public String getTitle() {
         return this.title;
      }

      @NotNull
      @Override
      public String getSubtitle() {
         return this.subtitle;
      }

      @Nullable
      @Override
      public String getArtworkUrl() {
         return this.artworkUrl;
      }

      @Nullable
      public Void getKind() {
         return this.kind;
      }

      @NotNull
      public final SearchHistoryEntity component1() {
         return this.entity;
      }

      @NotNull
      public final QuickSearchRow.Recent copy(@NotNull SearchHistoryEntity entity) {
         Intrinsics.checkNotNullParameter(entity, "entity");
         return new QuickSearchRow.Recent(entity);
      }

      @NotNull
      @Override
      public String toString() {
         return "Recent(entity=" + this.entity + ")";
      }

      @Override
      public int hashCode() {
         return this.entity.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof QuickSearchRow.Recent var2) ? false : Intrinsics.areEqual(this.entity, var2.entity);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001d",
      d2 = {
            "Lcom/music/bitchord/desktop/QuickSearchRow$SearchAll;",
            "Lcom/music/bitchord/desktop/QuickSearchRow;",
            "term",
            "",
            "<init>",
            "(Ljava/lang/String;)V",
            "getTerm",
            "()Ljava/lang/String;",
            "key",
            "getKey",
            "title",
            "getTitle",
            "subtitle",
            "",
            "getSubtitle",
            "()Ljava/lang/Void;",
            "artworkUrl",
            "getArtworkUrl",
            "kind",
            "getKind",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 0)
   final class SearchAll implements QuickSearchRow {
      @NotNull
      private final String term;
      @NotNull
      private final String key;
      @NotNull
      private final String title;
      @Nullable
      private final Void subtitle;
      @Nullable
      private final Void artworkUrl;
      @Nullable
      private final Void kind;
      public static final int $stable = 8;

      public SearchAll(@NotNull String term) {
         Intrinsics.checkNotNullParameter(term, "term");
         super();
         this.term = term;
         this.key = "search-all";
         this.title = this.term;
      }

      @NotNull
      public final String getTerm() {
         return this.term;
      }

      @NotNull
      @Override
      public String getKey() {
         return this.key;
      }

      @NotNull
      @Override
      public String getTitle() {
         return this.title;
      }

      @Nullable
      public Void getSubtitle() {
         return this.subtitle;
      }

      @Nullable
      public Void getArtworkUrl() {
         return this.artworkUrl;
      }

      @Nullable
      public Void getKind() {
         return this.kind;
      }

      @NotNull
      public final String component1() {
         return this.term;
      }

      @NotNull
      public final QuickSearchRow.SearchAll copy(@NotNull String term) {
         Intrinsics.checkNotNullParameter(term, "term");
         return new QuickSearchRow.SearchAll(term);
      }

      @NotNull
      @Override
      public String toString() {
         return "SearchAll(term=" + this.term + ")";
      }

      @Override
      public int hashCode() {
         return this.term.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof QuickSearchRow.SearchAll var2) ? false : Intrinsics.areEqual(this.term, var2.term);
         }
      }
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d",
      d2 = {
            "Lcom/music/bitchord/desktop/QuickSearchRow$Track;",
            "Lcom/music/bitchord/desktop/QuickSearchRow;",
            "song",
            "Lcom/music/bitchord/data/model/Song;",
            "<init>",
            "(Lcom/music/bitchord/data/model/Song;)V",
            "getSong",
            "()Lcom/music/bitchord/data/model/Song;",
            "key",
            "",
            "getKey",
            "()Ljava/lang/String;",
            "title",
            "getTitle",
            "subtitle",
            "getSubtitle",
            "artworkUrl",
            "getArtworkUrl",
            "kind",
            "getKind",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "desktopApp"
      }
   )
   @StabilityInferred(parameters = 0)
   final class Track implements QuickSearchRow {
      @NotNull
      private final Song song;
      @NotNull
      private final String key;
      @NotNull
      private final String title;
      @NotNull
      private final String subtitle;
      @Nullable
      private final String artworkUrl;
      @NotNull
      private final String kind;
      public static final int $stable = 8;

      public Track(@NotNull Song song) {
         Intrinsics.checkNotNullParameter(song, "song");
         super();
         this.song = song;
         this.key = "track:" + this.song.getVideoId();
         this.title = this.song.getTitle();
         this.subtitle = this.song.getArtist();
         this.artworkUrl = this.song.getThumbnailUrl();
         this.kind = DesktopStrings.INSTANCE.get("quick_search_song", "Song");
      }

      @NotNull
      public final Song getSong() {
         return this.song;
      }

      @NotNull
      @Override
      public String getKey() {
         return this.key;
      }

      @NotNull
      @Override
      public String getTitle() {
         return this.title;
      }

      @NotNull
      @Override
      public String getSubtitle() {
         return this.subtitle;
      }

      @Nullable
      @Override
      public String getArtworkUrl() {
         return this.artworkUrl;
      }

      @NotNull
      @Override
      public String getKind() {
         return this.kind;
      }

      @NotNull
      public final Song component1() {
         return this.song;
      }

      @NotNull
      public final QuickSearchRow.Track copy(@NotNull Song song) {
         Intrinsics.checkNotNullParameter(song, "song");
         return new QuickSearchRow.Track(song);
      }

      @NotNull
      @Override
      public String toString() {
         return "Track(song=" + this.song + ")";
      }

      @Override
      public int hashCode() {
         return this.song.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof QuickSearchRow.Track var2) ? false : Intrinsics.areEqual(this.song, var2.song);
         }
      }
   }
}
