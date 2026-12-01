package com.music.bitchord.desktop;

import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.MoodGenre;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003JY\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u00062",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopNavEntry;",
         "",
         "destination",
         "Lcom/music/bitchord/desktop/DesktopDestination;",
         "artist",
         "Lcom/music/bitchord/desktop/DesktopArtistTarget;",
         "collection",
         "Lcom/music/bitchord/desktop/DesktopCollection;",
         "mood",
         "Lcom/music/bitchord/data/model/MoodGenre;",
         "showAll",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "replay",
         "",
         "settings",
         "Lcom/music/bitchord/desktop/DesktopSettingsPage;",
         "<init>",
         "(Lcom/music/bitchord/desktop/DesktopDestination;Lcom/music/bitchord/desktop/DesktopArtistTarget;Lcom/music/bitchord/desktop/DesktopCollection;Lcom/music/bitchord/data/model/MoodGenre;Lcom/music/bitchord/data/model/HomeShelf;ZLcom/music/bitchord/desktop/DesktopSettingsPage;)V",
         "getDestination",
         "()Lcom/music/bitchord/desktop/DesktopDestination;",
         "getArtist",
         "()Lcom/music/bitchord/desktop/DesktopArtistTarget;",
         "getCollection",
         "()Lcom/music/bitchord/desktop/DesktopCollection;",
         "getMood",
         "()Lcom/music/bitchord/data/model/MoodGenre;",
         "getShowAll",
         "()Lcom/music/bitchord/data/model/HomeShelf;",
         "getReplay",
         "()Z",
         "getSettings",
         "()Lcom/music/bitchord/desktop/DesktopSettingsPage;",
         "key",
         "",
         "getKey",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "desktopApp"
   }
)
final class DesktopNavEntry {
   @NotNull
   private final DesktopDestination destination;
   @Nullable
   private final DesktopArtistTarget artist;
   @Nullable
   private final DesktopCollection collection;
   @Nullable
   private final MoodGenre mood;
   @Nullable
   private final HomeShelf showAll;
   private final boolean replay;
   @Nullable
   private final DesktopSettingsPage settings;

   public DesktopNavEntry(
      @NotNull DesktopDestination destination,
      @Nullable DesktopArtistTarget artist,
      @Nullable DesktopCollection collection,
      @Nullable MoodGenre mood,
      @Nullable HomeShelf showAll,
      boolean replay,
      @Nullable DesktopSettingsPage settings
   ) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      super();
      this.destination = destination;
      this.artist = artist;
      this.collection = collection;
      this.mood = mood;
      this.showAll = showAll;
      this.replay = replay;
      this.settings = settings;
   }

   @NotNull
   public final DesktopDestination getDestination() {
      return this.destination;
   }

   @Nullable
   public final DesktopArtistTarget getArtist() {
      return this.artist;
   }

   @Nullable
   public final DesktopCollection getCollection() {
      return this.collection;
   }

   @Nullable
   public final MoodGenre getMood() {
      return this.mood;
   }

   @Nullable
   public final HomeShelf getShowAll() {
      return this.showAll;
   }

   public final boolean getReplay() {
      return this.replay;
   }

   @Nullable
   public final DesktopSettingsPage getSettings() {
      return this.settings;
   }

   @NotNull
   public final List<Object> getKey() {
      Object[] var1 = new Object[]{
         this.destination,
         this.artist != null ? this.artist.getBrowseId() : null,
         this.collection != null ? this.collection.getBrowseId() : null,
         this.mood != null ? this.mood.getBrowseId() : null,
         this.mood != null ? this.mood.getParams() : null,
         this.showAll != null ? this.showAll.getTitle() : null,
         this.replay,
         this.settings
      };
      return CollectionsKt.listOf(var1);
   }

   @NotNull
   public final DesktopDestination component1() {
      return this.destination;
   }

   @Nullable
   public final DesktopArtistTarget component2() {
      return this.artist;
   }

   @Nullable
   public final DesktopCollection component3() {
      return this.collection;
   }

   @Nullable
   public final MoodGenre component4() {
      return this.mood;
   }

   @Nullable
   public final HomeShelf component5() {
      return this.showAll;
   }

   public final boolean component6() {
      return this.replay;
   }

   @Nullable
   public final DesktopSettingsPage component7() {
      return this.settings;
   }

   @NotNull
   public final DesktopNavEntry copy(
      @NotNull DesktopDestination destination,
      @Nullable DesktopArtistTarget artist,
      @Nullable DesktopCollection collection,
      @Nullable MoodGenre mood,
      @Nullable HomeShelf showAll,
      boolean replay,
      @Nullable DesktopSettingsPage settings
   ) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      return new DesktopNavEntry(destination, artist, collection, mood, showAll, replay, settings);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopNavEntry(destination="
         + this.destination
         + ", artist="
         + this.artist
         + ", collection="
         + this.collection
         + ", mood="
         + this.mood
         + ", showAll="
         + this.showAll
         + ", replay="
         + this.replay
         + ", settings="
         + this.settings
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.destination.hashCode();
      result = result * 31 + (this.artist == null ? 0 : this.artist.hashCode());
      result = result * 31 + (this.collection == null ? 0 : this.collection.hashCode());
      result = result * 31 + (this.mood == null ? 0 : this.mood.hashCode());
      result = result * 31 + (this.showAll == null ? 0 : this.showAll.hashCode());
      result = result * 31 + Boolean.hashCode(this.replay);
      return result * 31 + (this.settings == null ? 0 : this.settings.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopNavEntry var2)) {
         return false;
      } else if (this.destination != var2.destination) {
         return false;
      } else if (!Intrinsics.areEqual(this.artist, var2.artist)) {
         return false;
      } else if (!Intrinsics.areEqual(this.collection, var2.collection)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mood, var2.mood)) {
         return false;
      } else if (!Intrinsics.areEqual(this.showAll, var2.showAll)) {
         return false;
      } else {
         return this.replay != var2.replay ? false : this.settings == var2.settings;
      }
   }
}
