package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.SearchFilter;
import com.music.bitchord.data.model.SearchResult;
import com.music.bitchord.data.model.Song;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ@\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tJ\u0006\u0010!\u001a\u00020\u0015J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\b\u0010\u001d\u001a\u0004\u0018\u00010$J\u000e\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u000fJ\u000e\u0010'\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010(\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006)",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopMusicSources;",
         "",
         "<init>",
         "()V",
         "search",
         "Lkotlin/Result;",
         "",
         "Lcom/music/bitchord/data/model/SearchResult;",
         "query",
         "",
         "filter",
         "Lcom/music/bitchord/data/model/SearchFilter;",
         "search-0E7RQCE",
         "(Ljava/lang/String;Lcom/music/bitchord/data/model/SearchFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "resolve",
         "Lcom/music/bitchord/desktop/DesktopStream;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "qualityOverride",
         "excludedSourceId",
         "forDownload",
         "",
         "resolve-yxL6bBk",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "resolveLive",
         "Lcom/music/bitchord/desktop/DesktopLiveResolution;",
         "resolveLive-BWLJW6A",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "upgradeFor",
         "playing",
         "(Lcom/music/bitchord/data/model/Song;Lcom/music/bitchord/desktop/DesktopStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "ceiling",
         "Lcom/music/bitchord/desktop/DesktopAudioQuality;",
         "wantsAtmos",
         "worthSwapping",
         "candidate",
         "Lcom/music/bitchord/desktop/DesktopStreamFormat;",
         "sourceNameFor",
         "stream",
         "hasYouTubeOriginal",
         "mayServeFromAddon",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopMusicSources {
   @NotNull
   public static final DesktopMusicSources INSTANCE = new DesktopMusicSources();
   public static final int $stable;

   private DesktopMusicSources() {
   }

   @Nullable
   public final Object search_0E7RQCE/* $VF was: search-0E7RQCE */(
      @NotNull String query, @NotNull SearchFilter filter, @NotNull Continuation<? super Result<? extends List<? extends SearchResult>>> $completion
   ) {
      Continuation $continuation;
      label20: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopMusicSources.this.search_0E7RQCE/* $VF was: search-0E7RQCE */(null, null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = DesktopSourceRegistry.INSTANCE;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(query);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(filter);
            $continuation.label = 1;
            var10000 = (DesktopSourceRegistry)var10000.search_0E7RQCE/* $VF was: search-0E7RQCE */(query, filter, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            filter = (SearchFilter)$continuation.L$1;
            query = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopSourceRegistry)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return var10000;
   }

   @Nullable
   public final Object resolve_yxL6bBk/* $VF was: resolve-yxL6bBk */(
      @NotNull Song song,
      @Nullable String qualityOverride,
      @Nullable String excludedSourceId,
      boolean forDownload,
      @NotNull Continuation<? super Result<DesktopStream>> $completion
   ) {
      Continuation $continuation;
      label25: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopMusicSources.this.resolve_yxL6bBk/* $VF was: resolve-yxL6bBk */(null, null, null, false, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = DesktopSourceRegistry.INSTANCE;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(song);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(qualityOverride);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(excludedSourceId);
            $continuation.Z$0 = forDownload;
            $continuation.label = 1;
            var10000 = (DesktopSourceRegistry)var10000.resolve_yxL6bBk/* $VF was: resolve-yxL6bBk */(
               song, qualityOverride, excludedSourceId, forDownload, $continuation
            );
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            forDownload = $continuation.Z$0;
            excludedSourceId = (String)$continuation.L$2;
            qualityOverride = (String)$continuation.L$1;
            song = (Song)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopSourceRegistry)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return var10000;
   }

   @Nullable
   public final Object resolveLive_BWLJW6A/* $VF was: resolveLive-BWLJW6A */(
      @NotNull Song song,
      @Nullable String qualityOverride,
      @Nullable String excludedSourceId,
      @NotNull Continuation<? super Result<DesktopLiveResolution>> $completion
   ) {
      Continuation $continuation;
      label20: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               Object var10000 = DesktopMusicSources.this.resolveLive_BWLJW6A/* $VF was: resolveLive-BWLJW6A */(null, null, null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = DesktopSourceRegistry.INSTANCE;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(song);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(qualityOverride);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(excludedSourceId);
            $continuation.label = 1;
            var10000 = (DesktopSourceRegistry)var10000.resolveLive_BWLJW6A/* $VF was: resolveLive-BWLJW6A */(
               song, qualityOverride, excludedSourceId, $continuation
            );
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            excludedSourceId = (String)$continuation.L$2;
            qualityOverride = (String)$continuation.L$1;
            song = (Song)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopSourceRegistry)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return var10000;
   }

   @Nullable
   public final Object upgradeFor(@NotNull Song song, @Nullable DesktopStream playing, @NotNull Continuation<? super DesktopStream> $completion) {
      return DesktopSourceRegistry.upgradeFor$default(DesktopSourceRegistry.INSTANCE, song, playing, null, $completion, 4, null);
   }

   @NotNull
   public final DesktopAudioQuality ceiling(@Nullable String qualityOverride) {
      return DesktopSourceRegistry.INSTANCE.ceiling$desktopApp(qualityOverride);
   }

   public final boolean wantsAtmos() {
      return DesktopSourceRegistry.INSTANCE.wantsAtmos$desktopApp();
   }

   public final boolean worthSwapping(@NotNull DesktopStreamFormat candidate, @Nullable DesktopStreamFormat playing) {
      Intrinsics.checkNotNullParameter(candidate, "candidate");
      return DesktopSourceRegistry.INSTANCE.worthSwapping$desktopApp(candidate, playing);
   }

   @NotNull
   public final String sourceNameFor(@NotNull DesktopStream stream) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      return DesktopSourceRegistry.INSTANCE.sourceNameFor$desktopApp(stream);
   }

   public final boolean hasYouTubeOriginal(@NotNull Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      return DesktopSourceRegistry.INSTANCE.hasYouTubeOriginal(song);
   }

   public final boolean mayServeFromAddon(@NotNull Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      return DesktopSourceRegistry.INSTANCE.mayServeFromAddon(song);
   }
}
