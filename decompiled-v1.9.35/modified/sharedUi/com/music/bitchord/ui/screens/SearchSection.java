package com.music.bitchord.ui.screens;

import com.music.bitchord.data.model.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016",
   d2 = {
         "Lcom/music/bitchord/ui/screens/SearchSection;",
         "",
         "title",
         "",
         "rows",
         "",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "<init>",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getRows",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "sharedUi"
   }
)
final class SearchSection {
   @Nullable
   private final String title;
   @NotNull
   private final List<SearchResult> rows;

   public SearchSection(@Nullable String title, @NotNull List<? extends SearchResult> rows) {
      Intrinsics.checkNotNullParameter(rows, "rows");
      super();
      this.title = title;
      this.rows = rows;
   }

   @Nullable
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final List<SearchResult> getRows() {
      return this.rows;
   }

   @Nullable
   public final String component1() {
      return this.title;
   }

   @NotNull
   public final List<SearchResult> component2() {
      return this.rows;
   }

   @NotNull
   public final SearchSection copy(@Nullable String title, @NotNull List<? extends SearchResult> rows) {
      Intrinsics.checkNotNullParameter(rows, "rows");
      return new SearchSection(title, rows);
   }

   @NotNull
   @Override
   public String toString() {
      return "SearchSection(title=" + this.title + ", rows=" + this.rows + ")";
   }

   @Override
   public int hashCode() {
      int result = this.title == null ? 0 : this.title.hashCode();
      return result * 31 + this.rows.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SearchSection var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.title, var2.title) ? false : Intrinsics.areEqual(this.rows, var2.rows);
      }
   }
}
