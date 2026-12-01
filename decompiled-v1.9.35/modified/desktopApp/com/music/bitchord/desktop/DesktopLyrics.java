package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.lyrics.LyricLine;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLyrics;",
         "",
         "source",
         "",
         "lines",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "<init>",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getSource",
         "()Ljava/lang/String;",
         "getLines",
         "()Ljava/util/List;",
         "plainText",
         "getPlainText",
         "wordSynced",
         "",
         "getWordSynced",
         "()Z",
         "component1",
         "component2",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopLyricsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLyricsClient.kt\ncom/music/bitchord/desktop/DesktopLyrics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1960#2,3:207\n*S KotlinDebug\n*F\n+ 1 DesktopLyricsClient.kt\ncom/music/bitchord/desktop/DesktopLyrics\n*L\n14#1:207,3\n*E\n"
)
public final class DesktopLyrics {
   @NotNull
   private final String source;
   @NotNull
   private final List<LyricLine> lines;
   public static final int $stable = 8;

   public DesktopLyrics(@NotNull String source, @NotNull List<LyricLine> lines) {
      Intrinsics.checkNotNullParameter(source, "source");
      Intrinsics.checkNotNullParameter(lines, "lines");
      super();
      this.source = source;
      this.lines = lines;
   }

   @NotNull
   public final String getSource() {
      return this.source;
   }

   @NotNull
   public final List<LyricLine> getLines() {
      return this.lines;
   }

   @NotNull
   public final String getPlainText() {
      return CollectionsKt.joinToString$default(this.lines, "\n", null, null, 0, null, DesktopLyrics::_get_plainText_$lambda$0, 30, null);
   }

   public final boolean getWordSynced() {
      var $this$any$iv = this.lines;
      int $i$f$any = 0;
      boolean var10000;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var10000 = false;
      } else {
         Iterator var3 = $this$any$iv.iterator();

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false;
               break;
            }

            Object element$iv = var3.next();
            LyricLine p0 = (LyricLine)element$iv;
            int var6/* $VF was: $i$a$-any-DesktopLyrics$wordSynced$1 */ = 0;
            if (p0.isWordSynced()) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000;
   }

   @NotNull
   public final String component1() {
      return this.source;
   }

   @NotNull
   public final List<LyricLine> component2() {
      return this.lines;
   }

   @NotNull
   public final DesktopLyrics copy(@NotNull String source, @NotNull List<LyricLine> lines) {
      Intrinsics.checkNotNullParameter(source, "source");
      Intrinsics.checkNotNullParameter(lines, "lines");
      return new DesktopLyrics(source, lines);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopLyrics(source=" + this.source + ", lines=" + this.lines + ")";
   }

   @Override
   public int hashCode() {
      int result = this.source.hashCode();
      return result * 31 + this.lines.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopLyrics var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.source, var2.source) ? false : Intrinsics.areEqual(this.lines, var2.lines);
      }
   }

   private static final CharSequence _get_plainText_$lambda$0(LyricLine it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getText();
   }
}
