package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.BrowseItem;
import com.music.bitchord.data.model.BrowseType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000f",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopApplePageSearch;",
         "",
         "<init>",
         "()V",
         "CACHE_MILLIS",
         "",
         "cache",
         "com/music/bitchord/desktop/DesktopApplePageSearch$cache$1",
         "Lcom/music/bitchord/desktop/DesktopApplePageSearch$cache$1;",
         "playlists",
         "",
         "Lcom/music/bitchord/data/model/BrowseItem;",
         "term",
         "",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
public final class DesktopApplePageSearch {
   @NotNull
   public static final DesktopApplePageSearch INSTANCE = new DesktopApplePageSearch();
   private static final long CACHE_MILLIS = 600000L;
   @NotNull
   private static final <unrepresentable> cache = new LinkedHashMap<String, Pair<? extends Long, ? extends List<? extends BrowseItem>>>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, Pair<Long, List<BrowseItem>>> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 16;
      }
   };
   public static final int $stable = 8;

   private DesktopApplePageSearch() {
   }

   @Nullable
   public final Object playlists(@NotNull final String term, @NotNull Continuation<? super List<BrowseItem>> $completion) {
      return BuildersKt.withContext(
         Dispatchers.getIO(),
         (Function2)(
            new Function2<CoroutineScope, Continuation<? super List<? extends BrowseItem>>, Object>(null) {
               int label;

               // $VF: Extended synchronized range to monitorexit
               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        String var10000 = StringsKt.trim(term).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
                        String key = var10000;
                        if (StringsKt.isBlank(key)) {
                           return CollectionsKt.emptyList();
                        } else {
                           long now = System.currentTimeMillis();
                           Pair var37;
                           synchronized (DesktopApplePageSearch.cache) {
                              int var8/* $VF was: $i$a$-synchronized-DesktopApplePageSearch$playlists$2$1 */ = 0;
                              Pair var23 = (Pair)DesktopApplePageSearch.cache.get((Object)key);
                              var37 = var23;
                           }

                           if (var37 != null) {
                              Pair var19 = var37;
                              int var24/* $VF was: $i$a$-let-DesktopApplePageSearch$playlists$2$2 */ = 0;
                              long at = ((Number)var19.component1()).longValue();
                              List rows = (List)var19.component2();
                              if (now - at < 600000L) {
                                 return rows;
                              }
                           }

                           Iterable $this$map$iv = DesktopAppleMusicCanvas.INSTANCE.searchPages(key, "playlists", 12);
                           int $i$f$filterNot = 0;
                           Iterable var25 = $this$map$iv;
                           var destination$iv$iv = new ArrayList();
                           int $i$f$filterNotTo = 0;

                           for (Object element$iv$iv : var25) {
                              DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv$iv;
                              int var14/* $VF was: $i$a$-filterNot-DesktopApplePageSearch$playlists$2$rows$1 */ = 0;
                              if (!StringsKt.contains(it.getTitle(), "video essentials", true)) {
                                 destination$iv$iv.add(element$iv$iv);
                              }
                           }

                           $this$map$iv = (Iterable & List)destination$iv$iv;
                           $i$f$filterNot = 0;
                           var25 = $this$map$iv;
                           destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                           $i$f$filterNotTo = 0;

                           for (Object item$iv$iv : var25) {
                              DesktopAppleMusicCanvas.PageHit var35 = (DesktopAppleMusicCanvas.PageHit)item$iv$iv;
                              Collection var15 = destination$iv$iv;
                              int var36/* $VF was: $i$a$-map-DesktopApplePageSearch$playlists$2$rows$2 */ = 0;
                              var15.add(
                                 new BrowseItem(
                                    "apple-page:" + var35.getUrl(), var35.getTitle(), var35.getSubtitle(), var35.getArtworkUrl(), BrowseType.PLAYLIST
                                 )
                              );
                           }

                           List rows = (List)destination$iv$iv;
                           synchronized (DesktopApplePageSearch.cache) {
                              int var27/* $VF was: $i$a$-synchronized-DesktopApplePageSearch$playlists$2$3 */ = 0;
                              DesktopApplePageSearch.cache.put(key, TuplesKt.to(Boxing.boxLong(now), rows));
                              Unit var28 = Unit.INSTANCE;
                              return rows;
                           }
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return new <anonymous constructor>($completionx);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super List<BrowseItem>> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }
}
