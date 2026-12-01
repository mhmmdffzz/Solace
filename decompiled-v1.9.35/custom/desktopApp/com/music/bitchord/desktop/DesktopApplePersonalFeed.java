package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.ShelfItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0086@¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0086@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0014J\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0005H\u0002J*\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010(\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u000e0*H\u0002J\f\u0010+\u001a\u00020,*\u00020\u0005H\u0002J\u0014\u0010-\u001a\u00020,*\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopApplePersonalFeed;",
         "",
         "<init>",
         "()V",
         "PICKS_LAYOUT",
         "",
         "MOODS_LAYOUT",
         "ARTISTS",
         "",
         "ARTISTS_WITH_NEW_RELEASES",
         "CACHE_TTL_MS",
         "",
         "MAX_CACHED_KEYS",
         "MOOD_STATIONS",
         "",
         "cache",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "Lcom/music/bitchord/desktop/DesktopApplePersonalFeed$Entry;",
         "motion",
         "picks",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "artists",
         "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "moods",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "motionFor",
         "item",
         "playlistFor",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "curated",
         "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$PageHit;",
         "mood",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "essential",
         "artist",
         "newestRelease",
         "tile",
         "hit",
         "kicker",
         "cached",
         "key",
         "load",
         "Lkotlin/Function0;",
         "containsVariousArtists",
         "",
         "matchesArtist",
         "Entry",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopApplePersonalFeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopApplePersonalFeed.kt\ncom/music/bitchord/desktop/DesktopApplePersonalFeed\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1739#2:248\n1814#2,3:249\n777#2:252\n873#2,2:253\n1849#2,8:255\n2077#2,2:263\n2079#2:266\n1849#2,8:267\n1739#2:275\n1814#2,3:276\n777#2:279\n873#2,2:280\n296#2,2:282\n296#2,2:284\n296#2,2:286\n296#2,2:288\n777#2:290\n873#2,2:291\n832#2:293\n862#2,2:294\n777#2:296\n873#2,2:297\n2198#2,14:299\n1#3:265\n*S KotlinDebug\n*F\n+ 1 DesktopApplePersonalFeed.kt\ncom/music/bitchord/desktop/DesktopApplePersonalFeed\n*L\n84#1:248\n84#1:249,3\n85#1:252\n85#1:253,2\n86#1:255,8\n99#1:263,2\n99#1:266\n105#1:267,8\n113#1:275\n113#1:276,3\n169#1:279\n169#1:280,2\n171#1:282,2\n172#1:284,2\n174#1:286,2\n190#1:288,2\n198#1:290\n198#1:291,2\n199#1:293\n199#1:294,2\n200#1:296\n200#1:297,2\n200#1:299,14\n*E\n"
)
public final class DesktopApplePersonalFeed {
   @NotNull
   public static final DesktopApplePersonalFeed INSTANCE = new DesktopApplePersonalFeed();
   @NotNull
   public static final String PICKS_LAYOUT = "portraitLockup";
   @NotNull
   public static final String MOODS_LAYOUT = "moodLockup";
   private static final int ARTISTS = 6;
   private static final int ARTISTS_WITH_NEW_RELEASES = 3;
   private static final long CACHE_TTL_MS = 10800000L;
   private static final int MAX_CACHED_KEYS = 96;
   @NotNull
   private static final List<String> MOOD_STATIONS;
   @NotNull
   private static final ConcurrentHashMap<String, DesktopApplePersonalFeed.Entry> cache = new ConcurrentHashMap<>();
   @NotNull
   private static final ConcurrentHashMap<String, String> motion = new ConcurrentHashMap<>();
   public static final int $stable = 8;

   private DesktopApplePersonalFeed() {
   }

   @Nullable
   public final Object picks(@NotNull List<String> artists, @NotNull Continuation<? super List<ShelfItem>> $completion) {
      Continuation $continuation;
      label102: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label102;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopApplePersonalFeed.this.picks(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var24 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      final List names;
      final ObjectRef essentials;
      final ObjectRef newest;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            final List withAlbums = artists;
            int $i$f$map = 0;
            Iterable var33 = withAlbums;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(withAlbums, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : var33) {
               String $i$f$forEachIndexed = (String)item$iv$iv;
               Collection var21 = destination$iv$iv;
               int var12/* $VF was: $i$a$-map-DesktopApplePersonalFeed$picks$names$1 */ = 0;
               var21.add(StringsKt.trim($i$f$forEachIndexed).toString());
            }

            withAlbums = (Iterable & List)destination$iv$iv;
            int $i$f$filter = 0;
            Iterable var34 = withAlbums;
            destination$iv$iv = new ArrayList();
            $i$f$mapTo = 0;

            for (Object element$iv$iv : var34) {
               String it = (String)element$iv$iv;
               int var57/* $VF was: $i$a$-filter-DesktopApplePersonalFeed$picks$names$2 */ = 0;
               if (it.length() > 0 && !INSTANCE.containsVariousArtists(it)) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            withAlbums = (Iterable & List)destination$iv$iv;
            int $i$f$distinctBy = 0;
            HashSet set$iv = new HashSet();
            destination$iv$iv = new ArrayList();

            for (Object e$iv : withAlbums) {
               String it = (String)e$iv;
               int var54/* $VF was: $i$a$-distinctBy-DesktopApplePersonalFeed$picks$names$3 */ = 0;
               String var58 = it;
               Locale var10000 = Locale.ROOT;
               Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
               String var66 = var58.toLowerCase(var10000);
               Intrinsics.checkNotNullExpressionValue(var66, "toLowerCase(...)");
               Object key$iv = var66;
               if (set$iv.add(key$iv)) {
                  destination$iv$iv.add(e$iv);
               }
            }

            names = CollectionsKt.take((Iterable & List)destination$iv$iv, 6);
            if (names.isEmpty()) {
               return CollectionsKt.emptyList();
            }

            withAlbums = CollectionsKt.take(names, 3);
            essentials = new ObjectRef();
            newest = new ObjectRef();
            Function2 var67 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null)// $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1592)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1891)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:2029)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1619)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1739)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1584)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:145)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:379)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:408)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:770)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:736)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:621)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:200)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:184)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
   
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(artists);
            $continuation.L$1 = names;
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(withAlbums);
            $continuation.L$3 = essentials;
            $continuation.L$4 = newest;
            $continuation.label = 1;
            if (CoroutineScopeKt.coroutineScope(var67, $continuation) == var24) {
               return var24;
            }
            break;
         }
         case 1: {
            newest = (ObjectRef)$continuation.L$4;
            essentials = (ObjectRef)$continuation.L$3;
            List withAlbums = (List)$continuation.L$2;
            names = (List)$continuation.L$1;
            artists = (List)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      List var38 = CollectionsKt.createListBuilder();
      List $this$picks_u24lambda_u243 = var38;
      int var46/* $VF was: $i$a$-buildList-DesktopApplePersonalFeed$picks$3 */ = 0;
      Iterable $this$forEachIndexed$iv = names;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int var15 = index$iv++;
         if (var15 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         String name = (String)item$iv;
         int index = var15;
         int var18/* $VF was: $i$a$-forEachIndexed-DesktopApplePersonalFeed$picks$3$1 */ = 0;
         DesktopAppleMusicCanvas.PageHit var69 = (DesktopAppleMusicCanvas.PageHit)((List)essentials.element).get(index);
         if (var69 != null) {
            DesktopAppleMusicCanvas.PageHit it = var69;
            int var20/* $VF was: $i$a$-let-DesktopApplePersonalFeed$picks$3$1$1 */ = 0;
            Boxing.boxBoolean($this$picks_u24lambda_u243.add(INSTANCE.tile(it, DesktopStrings.INSTANCE.get("d_made_for_you", "Made for You"))));
         }

         if (index < ((List)newest.element).size()) {
            var69 = (DesktopAppleMusicCanvas.PageHit)((List)newest.element).get(index);
            if (var69 != null) {
               DesktopAppleMusicCanvas.PageHit it = var69;
               int var65/* $VF was: $i$a$-let-DesktopApplePersonalFeed$picks$3$1$2 */ = 0;
               $this$picks_u24lambda_u243.add(INSTANCE.tile(it, DesktopStrings.INSTANCE.get("d_new_release", "New Release")));
            }
         }
      }

      Iterable var39 = CollectionsKt.build(var38);
      int $i$f$distinctBy = 0;
      HashSet set$iv = new HashSet();
      $this$forEachIndexed$iv = new ArrayList();

      for (Object e$iv : var39) {
         ShelfItem it = (ShelfItem)e$iv;
         int var63/* $VF was: $i$a$-distinctBy-DesktopApplePersonalFeed$picks$4 */ = 0;
         Object key$iv = it.getBrowseId();
         if (set$iv.add(key$iv)) {
            $this$forEachIndexed$iv.add(e$iv);
         }
      }

      return (List)$this$forEachIndexed$iv;
   }

   @Nullable
   public final Object moods(@NotNull Continuation<? super List<ShelfItem>> $completion) {
      Continuation $continuation;
      label41: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label41;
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
               return DesktopApplePersonalFeed.this.moods(this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var19 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CoroutineContext var21 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super List<? extends DesktopAppleMusicCanvas.MoodStation>>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);

                           Object $this$invokeSuspend_u24lambda_u240x;
                           try {
                              int var5/* $VF was: $i$a$-runCatching-DesktopApplePersonalFeed$moods$stations$1$1 */ = 0;
                              $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(
                                 DesktopAppleMusicCanvas.INSTANCE.moodStations(DesktopApplePersonalFeed.MOOD_STATIONS)
                              );
                           } catch (Throwable var6) {
                              $this$invokeSuspend_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var6));
                           }

                           Object var3x = $this$invokeSuspend_u24lambda_u240x;
                           $this$invokeSuspend_u24lambda_u240x = CollectionsKt.emptyList();
                           return Result.isFailure_impl/* $VF was: isFailure-impl */(var3x) ? $this$invokeSuspend_u24lambda_u240x : var3x;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                     Function2 var3 = new <anonymous constructor>($completionx);
                     var3.L$0 = value;
                     return (Continuation<Unit>)var3;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super List<DesktopAppleMusicCanvas.MoodStation>> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var21, var10001, $continuation);
            if (var10000 == var19) {
               return var19;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         case 2:
            List items = (List)$continuation.L$1;
            List stations = (List)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return items;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      List stations = (List)var10000;
      Iterable $this$map$iv = stations;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         DesktopAppleMusicCanvas.MoodStation station = (DesktopAppleMusicCanvas.MoodStation)item$iv$iv;
         Collection var16 = destination$iv$iv;
         int var12/* $VF was: $i$a$-map-DesktopApplePersonalFeed$moods$items$1 */ = 0;
         String browseId = "apple-mood:" + station.getUrl();
         String var22 = station.getMotionUrl();
         if (var22 != null) {
            String it = var22;
            int var15/* $VF was: $i$a$-let-DesktopApplePersonalFeed$moods$items$1$1 */ = 0;
            motion.put(browseId, it);
         }

         var16.add(new ShelfItem(station.getTitle(), station.getBlurb(), station.getArtworkUrl(), null, browseId));
      }

      final List items = (List)destination$iv$iv;
      Function2 var23 = (Function2)(
         new Function2<CoroutineScope, Continuation<? super List<? extends Deferred<? extends Result<? extends DesktopAppleMusicCanvas.PageHit>>>>, Object>(
            null
         ) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Iterable $this$map$iv = items;
                     int $i$f$map = 0;
                     Iterable $this$mapTo$iv$iv = $this$map$iv;
                     var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                     int $i$f$mapTo = 0;

                     for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        final ShelfItem it = (ShelfItem)item$iv$iv;
                        Collection var12 = destination$iv$iv;
                        int var11/* $VF was: $i$a$-map-DesktopApplePersonalFeed$moods$2$1 */ = 0;
                        var12.add(
                           BuildersKt.async$default(
                              $this$coroutineScope,
                              Dispatchers.getIO(),
                              null,
                              (Function2)(
                                 new Function2<CoroutineScope, Continuation<? super Result<? extends DesktopAppleMusicCanvas.PageHit>>, Object>(null) {
                                    Object L$1;
                                    int I$0;
                                    int label;

                                    // $VF: Handled exception range with multiple entry points by splitting it
                                    // $VF: Duplicated exception handlers to handle obfuscated exceptions
                                    @Override
                                    public final Object invokeSuspend(Object $result) {
                                       CoroutineScope $this$async = (CoroutineScope)this.L$0;
                                       Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       Object var10000;
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             CoroutineScope var3x = $this$async;
                                             ShelfItem var4 = it;

                                             try {
                                                CoroutineScope $this$invokeSuspend_u24lambda_u240 = var3x;
                                                int var13/* $VF was: $i$a$-runCatching-DesktopApplePersonalFeed$moods$2$1$1$1 */ = 0;
                                                DesktopApplePersonalFeed var14 = DesktopApplePersonalFeed.INSTANCE;
                                                String var10001 = var4.getTitle();
                                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$async);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                                                this.I$0 = var13/* $VF was: $i$a$-runCatching-DesktopApplePersonalFeed$moods$2$1$1$1 */;
                                                this.label = 1;
                                                var10000 = var14.curated(var10001, this);
                                             } catch (Throwable var9) {
                                                Object var15 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
                                                return Result.box_impl/* $VF was: box-impl */(var15);
                                             }

                                             if (var10000 == var7) {
                                                return var7;
                                             }
                                             break;
                                          case 1:
                                             int var6/* $VF was: $i$a$-runCatching-DesktopApplePersonalFeed$moods$2$1$1$1 */ = this.I$0;
                                             CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$1;

                                             try {
                                                ResultKt.throwOnFailure($result);
                                                var10000 = $result;
                                                break;
                                             } catch (Throwable var10) {
                                                Object var11 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var10));
                                                return Result.box_impl/* $VF was: box-impl */(var11);
                                             }
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       Object var16;
                                       try {
                                          var16 = Result.constructor_impl/* $VF was: constructor-impl */((DesktopAppleMusicCanvas.PageHit)var10000);
                                       } catch (Throwable var8) {
                                          var16 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
                                       }

                                       return Result.box_impl/* $VF was: box-impl */(var16);
                                    }

                                    @Override
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       Function2 var3 = new <anonymous constructor>($completion);
                                       var3.L$0 = value;
                                       return (Continuation<Unit>)var3;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Result<DesktopAppleMusicCanvas.PageHit>> p2) {
                                       return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                 }
                              ),
                              2,
                              null
                           )
                        );
                     }

                     return (List)destination$iv$iv;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            @Override
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               Function2 var3 = new <anonymous constructor>($completion);
               var3.L$0 = value;
               return (Continuation<Unit>)var3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<? extends Deferred<Result<DesktopAppleMusicCanvas.PageHit>>>> p2) {
               return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      );
      $continuation.L$0 = SpillingKt.nullOutSpilledVariable(stations);
      $continuation.L$1 = items;
      $continuation.label = 2;
      return CoroutineScopeKt.coroutineScope(var23, $continuation) == var19 ? var19 : items;
   }

   @Nullable
   public final String motionFor(@NotNull ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      String var10000 = item.getBrowseId();
      if (var10000 != null) {
         String var2 = var10000;
         ConcurrentHashMap var3 = motion;
         String p0 = var2;
         int var5/* $VF was: $i$a$-let-DesktopApplePersonalFeed$motionFor$1 */ = 0;
         var10000 = (String)var3.get(p0);
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @Nullable
   public final Object playlistFor(@NotNull ShelfItem item, @NotNull Continuation<? super ShelfItem> $completion) {
      Continuation $continuation;
      label24: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopApplePersonalFeed.this.playlistFor(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            String var10001 = item.getTitle();
            $continuation.L$0 = item;
            $continuation.label = 1;
            var10000 = (DesktopAppleMusicCanvas.PageHit)this.curated(var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            item = (ShelfItem)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (DesktopAppleMusicCanvas.PageHit)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var10000 = var10000;
      if (var10000 == null) {
         return null;
      }

      DesktopAppleMusicCanvas.PageHit pick = var10000;
      return new ShelfItem(item.getTitle(), pick.getSubtitle(), pick.getArtworkUrl(), null, "apple-page:" + pick.getUrl());
   }

   private final Object curated(String mood, Continuation<? super DesktopAppleMusicCanvas.PageHit> $completion) {
      Continuation $continuation;
      label80: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label80;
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
               return DesktopApplePersonalFeed.this.curated(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      final String name;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            name = StringsKt.trim(mood).toString();
            if (StringsKt.isBlank(name)) {
               return null;
            }

            CoroutineContext var40 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super List<? extends DesktopAppleMusicCanvas.PageHit>>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           return DesktopApplePersonalFeed.INSTANCE.cached("mood:" + name, <unrepresentable>::invokeSuspend$lambda$0);
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                     return new <anonymous constructor>($completionx);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super List<DesktopAppleMusicCanvas.PageHit>> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }

                  private static final List invokeSuspend$lambda$0(String $name) {
                     return DesktopAppleMusicCanvas.INSTANCE.searchPages($name, "playlists", 10);
                  }
               }
            );
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(mood);
            $continuation.L$1 = name;
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var40, var10001, $continuation);
            if (var10000 == var18) {
               return var18;
            }
            break;
         case 1:
            name = (String)$continuation.L$1;
            mood = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      List hits = (List)var10000;
      Iterable $this$filter$iv = hits;
      int $i$f$filter = 0;
      Iterable $this$firstOrNull$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$firstOrNull$iv) {
         DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv$iv;
         int var14/* $VF was: $i$a$-filter-DesktopApplePersonalFeed$curated$apple$1 */ = 0;
         if (StringsKt.startsWith(it.getSubtitle(), "Apple Music", true)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List apple = (List)destination$iv$iv;
      String var21 = name;
      Locale var41 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var42 = var21.toLowerCase(var41);
      Intrinsics.checkNotNullExpressionValue(var42, "toLowerCase(...)");
      String wanted = "apple music " + var42;
      $this$firstOrNull$iv = apple;
      int $i$f$firstOrNull = 0;
      Iterator var25 = $this$firstOrNull$iv.iterator();

      while (true) {
         if (var25.hasNext()) {
            Object element$iv = var25.next();
            DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv;
            int var34/* $VF was: $i$a$-firstOrNull-DesktopApplePersonalFeed$curated$2 */ = 0;
            String var37 = StringsKt.trim(it.getSubtitle()).toString();
            var41 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var45 = var37.toLowerCase(var41);
            Intrinsics.checkNotNullExpressionValue(var45, "toLowerCase(...)");
            if (!Intrinsics.areEqual(var45, wanted)) {
               continue;
            }

            var43 = element$iv;
            break;
         }

         var43 = null;
         break;
      }

      DesktopAppleMusicCanvas.PageHit var46 = (DesktopAppleMusicCanvas.PageHit)var43;
      if ((DesktopAppleMusicCanvas.PageHit)var43 == null) {
         Iterable $this$firstOrNull$ivx = apple;
         $i$f$filterTo = 0;
         Iterator var29 = $this$firstOrNull$ivx.iterator();

         while (true) {
            if (!var29.hasNext()) {
               var47 = null;
               break;
            }

            Object element$iv = var29.next();
            DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv;
            int var38/* $VF was: $i$a$-firstOrNull-DesktopApplePersonalFeed$curated$3 */ = 0;
            if (StringsKt.contains(it.getTitle(), name, true)) {
               var47 = element$iv;
               break;
            }
         }

         var46 = (DesktopAppleMusicCanvas.PageHit)var47;
         if ((DesktopAppleMusicCanvas.PageHit)var47 == null) {
            var46 = CollectionsKt.firstOrNull(apple);
            if (var46 == null) {
               Iterable $this$firstOrNull$ivxx = hits;
               int $i$f$firstOrNullx = 0;
               Iterator var33 = $this$firstOrNull$ivxx.iterator();

               while (true) {
                  if (!var33.hasNext()) {
                     var48 = null;
                     break;
                  }

                  Object element$iv = var33.next();
                  DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv;
                  int var15/* $VF was: $i$a$-firstOrNull-DesktopApplePersonalFeed$curated$4 */ = 0;
                  if (StringsKt.contains(it.getTitle(), name, true)) {
                     var48 = element$iv;
                     break;
                  }
               }

               var46 = (DesktopAppleMusicCanvas.PageHit)var48;
            }
         }
      }

      return var46;
   }

   private final DesktopAppleMusicCanvas.PageHit essential(String artist) {
      List hits = this.cached("pl:" + artist, DesktopApplePersonalFeed::essential$lambda$0);
      String $this$firstOrNull$iv = artist;
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var12 = $this$firstOrNull$iv.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var12, "toLowerCase(...)");
      String wanted = StringsKt.trim(var12).toString();
      Iterable $this$firstOrNull$ivx = hits;
      int $i$f$firstOrNull = 0;
      Iterator var6 = $this$firstOrNull$ivx.iterator();

      while (true) {
         if (var6.hasNext()) {
            Object element$iv = var6.next();
            DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv;
            int var9/* $VF was: $i$a$-firstOrNull-DesktopApplePersonalFeed$essential$1 */ = 0;
            String var10 = it.getTitle();
            var10000 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var15 = var10.toLowerCase(var10000);
            Intrinsics.checkNotNullExpressionValue(var15, "toLowerCase(...)");
            if (!StringsKt.startsWith$default(var15, wanted + " essentials", false, 2, null)) {
               continue;
            }

            var13 = element$iv;
            break;
         }

         var13 = null;
         break;
      }

      return (DesktopAppleMusicCanvas.PageHit)var13;
   }

   private final DesktopAppleMusicCanvas.PageHit newestRelease(String artist) {
      List hits = this.cached("al:" + artist, DesktopApplePersonalFeed::newestRelease$lambda$0);
      Iterable $this$filter$iv = hits;
      int $i$f$filter = 0;
      Iterable $this$filter$ivx = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filter$ivx) {
         DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv$iv;
         int var12/* $VF was: $i$a$-filter-DesktopApplePersonalFeed$newestRelease$own$1 */ = 0;
         if (!StringsKt.isBlank(it.getSubtitle()) && INSTANCE.matchesArtist(it.getSubtitle(), artist)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List own = (List)destination$iv$iv;
      Collection var16 = own;
      Collection var10000;
      if (var16.isEmpty()) {
         int var18/* $VF was: $i$a$-ifEmpty-DesktopApplePersonalFeed$newestRelease$of$1 */ = 0;
         var10000 = hits;
      } else {
         var10000 = var16;
      }

      Iterable var17 = var10000;
      int $i$f$filterNot = 0;
      Iterable var22 = var17;
      var destination$iv$ivx = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : var22) {
         DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv$iv;
         int var13/* $VF was: $i$a$-filterNot-DesktopApplePersonalFeed$newestRelease$of$2 */ = 0;
         if (!DesktopAppleMusicCanvas.INSTANCE.isCompilation$desktopApp(it.getTitle())) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      $this$filter$iv = (List)destination$iv$ivx;
      $this$filter$ivx = $this$filter$iv;
      int $i$f$filterx = 0;
      Iterable var26 = $this$filter$ivx;
      var destination$iv$ivxx = new ArrayList();
      int $i$f$filterTox = 0;

      for (Object element$iv$iv : var26) {
         DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)element$iv$iv;
         int var14/* $VF was: $i$a$-filter-DesktopApplePersonalFeed$newestRelease$1 */ = 0;
         if (!StringsKt.isBlank(it.getReleaseDate())) {
            destination$iv$ivxx.add(element$iv$iv);
         }
      }

      $this$filter$ivx = (Iterable & List)destination$iv$ivxx;
      int $i$f$maxByOrNull = 0;
      Iterator iterator$iv = $this$filter$ivx.iterator();
      Object var45;
      if (!iterator$iv.hasNext()) {
         var45 = null;
      } else {
         Object maxElem$iv = iterator$iv.next();
         if (!iterator$iv.hasNext()) {
            var45 = (DesktopAppleMusicCanvas.PageHit)maxElem$iv;
         } else {
            DesktopAppleMusicCanvas.PageHit it = (DesktopAppleMusicCanvas.PageHit)maxElem$iv;
            int var37/* $VF was: $i$a$-maxByOrNull-DesktopApplePersonalFeed$newestRelease$2 */ = 0;
            Comparable maxValue$iv = it.getReleaseDate();

            do {
               Object e$iv = iterator$iv.next();
               DesktopAppleMusicCanvas.PageHit itx = (DesktopAppleMusicCanvas.PageHit)e$iv;
               int var44/* $VF was: $i$a$-maxByOrNull-DesktopApplePersonalFeed$newestRelease$2x */ = 0;
               Comparable v$iv = itx.getReleaseDate();
               if (maxValue$iv.compareTo(v$iv) < 0) {
                  maxElem$iv = e$iv;
                  maxValue$iv = v$iv;
               }
            } while (iterator$iv.hasNext());

            var45 = (DesktopAppleMusicCanvas.PageHit)maxElem$iv;
         }
      }

      var45 = var45;
      if (var45 == null) {
         var45 = CollectionsKt.firstOrNull($this$filter$iv);
      }

      return var45;
   }

   private final ShelfItem tile(DesktopAppleMusicCanvas.PageHit hit, String kicker) {
      return new ShelfItem(hit.getTitle(), kicker, hit.getArtworkUrl(), null, "apple-page:" + hit.getUrl());
   }

   private final List<DesktopAppleMusicCanvas.PageHit> cached(String key, Function0<? extends List<DesktopAppleMusicCanvas.PageHit>> load) {
      long now = System.currentTimeMillis();
      DesktopApplePersonalFeed.Entry hits = cache.get(key);
      if (hits != null) {
         DesktopApplePersonalFeed.Entry var7 = hits;
         DesktopApplePersonalFeed.Entry it = var7;
         int var9/* $VF was: $i$a$-takeIf-DesktopApplePersonalFeed$cached$1 */ = 0;
         DesktopApplePersonalFeed.Entry var6 = it.getExpiresAtMs() > now ? var7 : null;
         if (var6 != null) {
            it = var6;
            var9/* $VF was: $i$a$-takeIf-DesktopApplePersonalFeed$cached$1 */ = 0;
            return it.getHits();
         }
      }

      List hitsx = (List)load.invoke();
      if (cache.size() > 96) {
         cache.clear();
      }

      if (!hitsx.isEmpty()) {
         cache.put(key, new DesktopApplePersonalFeed.Entry(hitsx, now + 10800000L));
      }

      return hitsx;
   }

   private final boolean containsVariousArtists(String $this$containsVariousArtists) {
      if (!Intrinsics.areEqual($this$containsVariousArtists, "Various Artists")) {
         String var2 = $this$containsVariousArtists;
         Locale var10000 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         String var3 = var2.toLowerCase(var10000);
         Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
         if (!Intrinsics.areEqual(var3, "various artists")) {
            return false;
         }
      }

      return true;
   }

   private final boolean matchesArtist(String $this$matchesArtist, String artist) {
      String right = StringsKt.trim($this$matchesArtist).toString();
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var7 = right.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var7, "toLowerCase(...)");
      String left = var7;
      String var5 = StringsKt.trim(artist).toString();
      var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var9 = var5.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var9, "toLowerCase(...)");
      right = var9;
      return Intrinsics.areEqual(left, right)
         || StringsKt.contains$default(left, right, false, 2, null)
         || StringsKt.contains$default(right, left, false, 2, null);
   }

   private static final List essential$lambda$0(String $artist) {
      return DesktopAppleMusicCanvas.INSTANCE.searchPages($artist + " Essentials", "playlists", 8);
   }

   private static final List newestRelease$lambda$0(String $artist) {
      return DesktopAppleMusicCanvas.INSTANCE.searchPages($artist, "albums", 12);
   }

   static {
      String[] var0 = new String[]{"ra.q-MLzEBw", "ra.q-MKvEBw", "ra.q-MMLEBw", "ra.q-MI4G", "ra.q-MK3VCQ", "ra.q-MNDEBw", "ra.q-MO3UCQ"};
      MOOD_STATIONS = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopApplePersonalFeed$Entry;",
            "",
            "hits",
            "",
            "Lcom/music/bitchord/desktop/DesktopAppleMusicCanvas$PageHit;",
            "expiresAtMs",
            "",
            "<init>",
            "(Ljava/util/List;J)V",
            "getHits",
            "()Ljava/util/List;",
            "getExpiresAtMs",
            "()J",
            "desktopApp"
      }
   )
   private static final class Entry {
      @NotNull
      private final List<DesktopAppleMusicCanvas.PageHit> hits;
      private final long expiresAtMs;

      public Entry(@NotNull List<DesktopAppleMusicCanvas.PageHit> hits, long expiresAtMs) {
         Intrinsics.checkNotNullParameter(hits, "hits");
         super();
         this.hits = hits;
         this.expiresAtMs = expiresAtMs;
      }

      @NotNull
      public final List<DesktopAppleMusicCanvas.PageHit> getHits() {
         return this.hits;
      }

      public final long getExpiresAtMs() {
         return this.expiresAtMs;
      }
   }
}
