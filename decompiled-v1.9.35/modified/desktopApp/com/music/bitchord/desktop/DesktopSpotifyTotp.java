package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.canvas.SpotifyCanvasQuery;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007J#\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002J\f\u0010\u0010\u001a\u00020\t*\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSpotifyTotp;",
         "",
         "<init>",
         "()V",
         "SECRET_DECL",
         "Lkotlin/text/Regex;",
         "entry",
         "Lkotlin/Pair;",
         "",
         "",
         "entries",
         "bundle",
         "",
         "entries$desktopApp",
         "unquote",
         "literal",
         "folded",
         "MAX_SCRIPTS",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSpotifyCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyTotp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,599:1\n1#2:600\n1647#3,14:601\n1000#4:615\n1033#4,4:616\n*S KotlinDebug\n*F\n+ 1 DesktopSpotifyCanvas.kt\ncom/music/bitchord/desktop/DesktopSpotifyTotp\n*L\n587#1:601,14\n595#1:615\n595#1:616,4\n*E\n"
)
public final class DesktopSpotifyTotp {
   @NotNull
   public static final DesktopSpotifyTotp INSTANCE = new DesktopSpotifyTotp();
   @NotNull
   private static final Regex SECRET_DECL = new Regex("secret:('(?:[^'\\\\]|\\\\.)*'|\"(?:[^\"\\\\]|\\\\.)*\"),version:(\\d+)");
   private static final int MAX_SCRIPTS = 8;
   public static final int $stable = 8;

   private DesktopSpotifyTotp() {
   }

   @Nullable
   public final Pair<Integer, int[]> entry() {
      String var10000 = DesktopCanvasSourcesKt.canvasGet$default("https://open.spotify.com/", null, 2, null);
      if (var10000 == null) {
         return null;
      }

      String html = var10000;

      for (String script : CollectionsKt.take(SpotifyCanvasQuery.INSTANCE.webPlayerScripts(html), 8)) {
         var10000 = DesktopCanvasSourcesKt.canvasGet$default(script, null, 2, null);
         if (var10000 != null) {
            String body = var10000;
            Pair var5 = this.entries$desktopApp(body);
            if (var5 != null) {
               Pair it = var5;
               int var7/* $VF was: $i$a$-let-DesktopSpotifyTotp$entry$1 */ = 0;
               return it;
            }
         }
      }

      return null;
   }

   @Nullable
   public final Pair<Integer, int[]> entries$desktopApp(@NotNull String bundle) {
      Intrinsics.checkNotNullParameter(bundle, "bundle");
      Sequence $this$maxByOrNull$iv = SequencesKt.mapNotNull(Regex.findAll$default(SECRET_DECL, bundle, 0, 2, null), DesktopSpotifyTotp::entries$lambda$0);
      int $i$f$maxByOrNull = 0;
      Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
      Object var10000;
      if (!iterator$iv.hasNext()) {
         var10000 = null;
      } else {
         Object maxElem$iv = iterator$iv.next();
         if (!iterator$iv.hasNext()) {
            var10000 = maxElem$iv;
         } else {
            Pair it = (Pair)maxElem$iv;
            int var7/* $VF was: $i$a$-maxByOrNull-DesktopSpotifyTotp$entries$2 */ = 0;
            int maxValue$iv = ((Number)it.getFirst()).intValue();

            do {
               Object e$iv = iterator$iv.next();
               Pair itx = (Pair)e$iv;
               int var9/* $VF was: $i$a$-maxByOrNull-DesktopSpotifyTotp$entries$2x */ = 0;
               int v$iv = ((Number)itx.getFirst()).intValue();
               if (maxValue$iv < v$iv) {
                  maxElem$iv = e$iv;
                  maxValue$iv = v$iv;
               }
            } while (iterator$iv.hasNext());

            var10000 = maxElem$iv;
         }
      }

      return (Pair<Integer, int[]>)var10000;
   }

   private final String unquote(String literal) {
      String var10000 = literal.substring(1, literal.length() - 1);
      Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
      CharSequence var2 = var10000;
      Regex var3 = new Regex("\\\\(.)");
      Function1 var4 = DesktopSpotifyTotp::unquote$lambda$0;
      return var3.replace(var2, var4);
   }

   private final int[] folded(String $this$folded) {
      CharSequence $this$mapIndexed$iv = $this$folded;
      int $i$f$mapIndexed = 0;
      CharSequence $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
      var destination$iv$iv = new ArrayList($this$mapIndexed$iv.length());
      int $i$f$mapIndexedTo = 0;
      int index$iv$iv = 0;

      for (int var8 = 0; var8 < $this$mapIndexedTo$iv$iv.length(); var8++) {
         char item$iv$iv = $this$mapIndexedTo$iv$iv.charAt(var8);
         int var10001 = index$iv$iv++;
         char var10 = item$iv$iv;
         int index = var10001;
         Collection var13 = destination$iv$iv;
         int var12/* $VF was: $i$a$-mapIndexed-DesktopSpotifyTotp$folded$1 */ = 0;
         var13.add(var10 ^ index % 33 + 9);
      }

      return CollectionsKt.toIntArray(destination$iv$iv);
   }

   private static final Pair entries$lambda$0(MatchResult match) {
      Intrinsics.checkNotNullParameter(match, "match");
      Integer var10000 = StringsKt.toIntOrNull(match.getGroupValues().get(2));
      if (var10000 != null) {
         int version = var10000;
         return TuplesKt.to(version, INSTANCE.folded(INSTANCE.unquote(match.getGroupValues().get(1))));
      } else {
         return null;
      }
   }

   private static final CharSequence unquote$lambda$0(MatchResult match) {
      Intrinsics.checkNotNullParameter(match, "match");
      return match.getGroupValues().get(1);
   }
}
