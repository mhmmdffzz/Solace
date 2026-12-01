package com.music.bitchord.desktop;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000*\f\b\u0002\u0010\u0006\"\u00020\u00072\u00020\u0007¨\u0006\b",
   d2 = {"selectCanvasVariant", "", "masterUrl", "manifest", "maxEdge", "", "DoublePointer", "Lorg/bytedeco/javacpp/DoublePointer;", "desktopApp"}
)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasDecoder.kt\ncom/music/bitchord/desktop/DesktopCanvasDecoderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1759#2:260\n1770#2:261\n2077#2,2:262\n2079#2:266\n1771#2:267\n777#2:268\n873#2,2:269\n777#2:271\n873#2,2:272\n2198#2,14:274\n1#3:264\n1#3:265\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasDecoder.kt\ncom/music/bitchord/desktop/DesktopCanvasDecoderKt\n*L\n242#1:260\n242#1:261\n242#1:262,2\n242#1:266\n242#1:267\n253#1:268\n253#1:269,2\n254#1:271\n254#1:272,2\n255#1:274,14\n242#1:265\n*E\n"
)
public final class DesktopCanvasDecoderKt {
   @Nullable
   public static final String selectCanvasVariant(@NotNull String masterUrl, @NotNull String manifest, int maxEdge) {
      Intrinsics.checkNotNullParameter(masterUrl, "masterUrl");
      Intrinsics.checkNotNullParameter(manifest, "manifest");
      List lines = SequencesKt.toList(
         SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(manifest), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE)
      );
      Iterable $this$mapIndexedNotNull$iv = lines;
      int $i$f$mapIndexedNotNull = 0;
      Iterable var7 = $this$mapIndexedNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapIndexedNotNullTo = 0;
      Iterable $this$forEachIndexed$iv$iv$iv = var7;
      int $i$f$forEachIndexed = 0;
      int index$iv$iv$iv = 0;

      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000%\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J6\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e",
         d2 = {
               "com/music/bitchord/desktop/DesktopCanvasDecoderKt$selectCanvasVariant$Variant",
               "",
               "url",
               "",
               "edge",
               "",
               "bandwidth",
               "",
               "avc",
               "",
               "<init>",
               "(Ljava/lang/String;IJZ)V",
               "getUrl",
               "()Ljava/lang/String;",
               "getEdge",
               "()I",
               "getBandwidth",
               "()J",
               "getAvc",
               "()Z",
               "component1",
               "component2",
               "component3",
               "component4",
               "copy",
               "(Ljava/lang/String;IJZ)Lcom/music/bitchord/desktop/DesktopCanvasDecoderKt$selectCanvasVariant$Variant;",
               "equals",
               "other",
               "hashCode",
               "toString",
               "desktopApp"
         }
      )
      final class Variant {
         private final String url;
         private final int edge;
         private final long bandwidth;
         private final boolean avc;

         public Variant(String url, int edge, long bandwidth, boolean avc) {
            Intrinsics.checkNotNullParameter(url, "url");
            super();
            this.url = url;
            this.edge = edge;
            this.bandwidth = bandwidth;
            this.avc = avc;
         }

         public final String getUrl() {
            return this.url;
         }

         public final int getEdge() {
            return this.edge;
         }

         public final long getBandwidth() {
            return this.bandwidth;
         }

         public final boolean getAvc() {
            return this.avc;
         }

         public final String component1() {
            return this.url;
         }

         public final int component2() {
            return this.edge;
         }

         public final long component3() {
            return this.bandwidth;
         }

         public final boolean component4() {
            return this.avc;
         }

         public final Variant copy(String url, int edge, long bandwidth, boolean avc) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Variant(url, edge, bandwidth, avc);
         }

         @Override
         public String toString() {
            return "Variant(url=" + this.url + ", edge=" + this.edge + ", bandwidth=" + this.bandwidth + ", avc=" + this.avc + ")";
         }

         @Override
         public int hashCode() {
            int result = this.url.hashCode();
            result = result * 31 + Integer.hashCode(this.edge);
            result = result * 31 + Long.hashCode(this.bandwidth);
            return result * 31 + Boolean.hashCode(this.avc);
         }

         @Override
         public boolean equals(Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof Variant var2)) {
               return false;
            } else if (!Intrinsics.areEqual(this.url, var2.url)) {
               return false;
            } else if (this.edge != var2.edge) {
               return false;
            } else {
               return this.bandwidth != var2.bandwidth ? false : this.avc == var2.avc;
            }
         }
      }

      for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
         int var15 = index$iv$iv$iv++;
         if (var15 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Object var16 = item$iv$iv$iv;
         int index$iv$iv = var15;
         int var18/* $VF was: $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv */ = 0;
         String line = (String)var16;
         int index = index$iv$iv;
         int var21/* $VF was: $i$a$-mapIndexedNotNull-DesktopCanvasDecoderKt$selectCanvasVariant$variants$1 */ = 0;
         Variant var73;
         if (!StringsKt.startsWith$default(line, "#EXT-X-STREAM-INF:", false, 2, null)) {
            var73 = null;
         } else {
            MatchResult var74 = Regex.find$default(new Regex("RESOLUTION=(\\d+)x(\\d+)"), line, 0, 2, null);
            if (var74 == null) {
               var73 = null;
            } else {
               label135: {
                  MatchResult resolution = var74;
                  String var75 = CollectionsKt.getOrNull(lines, index + 1);
                  if (var75 != null) {
                     String var23 = var75;
                     String it = var23;
                     int var25/* $VF was: $i$a$-takeUnless-DesktopCanvasDecoderKt$selectCanvasVariant$variants$1$path$1 */ = 0;
                     String var76 = !StringsKt.startsWith$default(it, '#', false, 2, null) ? var23 : null;
                     if (var76 != null) {
                        String path = var76;

                        try {
                           int var69/* $VF was: $i$a$-runCatching-DesktopCanvasDecoderKt$selectCanvasVariant$variants$1$uri$1 */ = 0;
                           var68 = Result.constructor_impl/* $VF was: constructor-impl */(new URI(masterUrl).resolve(path));
                        } catch (Throwable var33) {
                           var68 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var33));
                        }

                        Object var70 = var68;
                        URI var77 = (URI)(Result.isFailure_impl/* $VF was: isFailure-impl */(var70) ? null : var70);
                        if (var77 == null) {
                           var73 = null;
                        } else {
                           URI uri = var77;
                           String[] edge = new String[]{"https", "http"};
                           if (SetsKt.setOf(edge).contains(uri.getScheme()) && uri.getHost() != null && uri.getUserInfo() == null) {
                              label122: {
                                 edge = Math.max(Integer.parseInt(resolution.getGroupValues().get(1)), Integer.parseInt(resolution.getGroupValues().get(2)));
                                 MatchResult var78 = Regex.find$default(
                                    new Regex("(?:^|,)BANDWIDTH=(\\d+)"), StringsKt.substringAfter$default(line, ':', null, 2, null), 0, 2, null
                                 );
                                 if (var78 != null) {
                                    List var79 = var78.getGroupValues();
                                    if (var79 != null) {
                                       String var80 = (String)var79.get(1);
                                       if (var80 != null) {
                                          Long var81 = StringsKt.toLongOrNull(var80);
                                          if (var81 != null) {
                                             var82 = var81;
                                             break label122;
                                          }
                                       }
                                    }
                                 }

                                 var82 = Long.MAX_VALUE;
                              }

                              long bandwidth = var82;
                              boolean avc = new Regex("CODECS=\"[^\"]*avc1[^\"]*\"").containsMatchIn(line);
                              String var10002 = uri.toString();
                              Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                              var73 = new Variant(var10002, edge, bandwidth, avc);
                           } else {
                              var73 = null;
                           }
                        }
                        break label135;
                     }
                  }

                  var73 = null;
               }
            }
         }

         if (var73 != null) {
            Object it$iv$iv = var73;
            int var32/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      List variants = (List)destination$iv$iv;
      Iterable $this$filter$iv = variants;
      int $i$f$filter = 0;
      Iterable $this$filter$ivx = $this$filter$iv;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filter$ivx) {
         Variant it = (Variant)element$iv$iv;
         int var61/* $VF was: $i$a$-filter-DesktopCanvasDecoderKt$selectCanvasVariant$supported$1 */ = 0;
         if (it.getAvc()) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      var var36 = (Collection & List)destination$iv$ivx;
      Collection var83;
      if (var36.isEmpty()) {
         int var39/* $VF was: $i$a$-ifEmpty-DesktopCanvasDecoderKt$selectCanvasVariant$supported$2 */ = 0;
         var83 = variants;
      } else {
         var83 = var36;
      }

      $this$mapIndexedNotNull$iv = (List)var83;
      $this$filter$ivx = $this$mapIndexedNotNull$iv;
      $i$f$mapIndexedNotNullTo = 0;
      $this$forEachIndexed$iv$iv$iv = $this$filter$ivx;
      var destination$iv$ivxx = new ArrayList();
      index$iv$iv$iv = 0;

      for (Object element$iv$iv : $this$forEachIndexed$iv$iv$iv) {
         Variant it = (Variant)element$iv$iv;
         int var67/* $VF was: $i$a$-filter-DesktopCanvasDecoderKt$selectCanvasVariant$1 */ = 0;
         if (it.getEdge() >= maxEdge) {
            destination$iv$ivxx.add(element$iv$iv);
         }
      }

      var var84 = (Iterable & List)destination$iv$ivxx;
      Comparator var42 = new DesktopCanvasDecoderKt$selectCanvasVariant$$inlined$compareBy$1();
      Variant var85 = CollectionsKt.minWithOrNull(var84, new DesktopCanvasDecoderKt$selectCanvasVariant$$inlined$thenBy$1<>(var42));
      if (var85 == null) {
         $this$filter$ivx = $this$mapIndexedNotNull$iv;
         $i$f$mapIndexedNotNullTo = 0;
         Iterator iterator$iv = $this$filter$ivx.iterator();
         Object var86;
         if (!iterator$iv.hasNext()) {
            var86 = null;
         } else {
            Object maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
               var86 = maxElem$iv;
            } else {
               Variant it = (Variant)maxElem$iv;
               int var59/* $VF was: $i$a$-maxByOrNull-DesktopCanvasDecoderKt$selectCanvasVariant$4 */ = 0;
               index$iv$iv$iv = it.getEdge();

               do {
                  Object e$iv = iterator$iv.next();
                  Variant itx = (Variant)e$iv;
                  int var66/* $VF was: $i$a$-maxByOrNull-DesktopCanvasDecoderKt$selectCanvasVariant$4x */ = 0;
                  int v$iv = itx.getEdge();
                  if (index$iv$iv$iv < v$iv) {
                     maxElem$iv = e$iv;
                     index$iv$iv$iv = v$iv;
                  }
               } while (iterator$iv.hasNext());

               var86 = maxElem$iv;
            }
         }

         var85 = (Variant)var86;
      }

      Variant var37 = var85;
      return var37 != null ? var37.getUrl() : null;
   }
}
