package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.SearchHistoryEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0013J\u0016\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSearchHistory;",
         "",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "serializer",
         "Lkotlinx/serialization/KSerializer;",
         "",
         "Lcom/music/bitchord/data/model/SearchHistoryEntity;",
         "_recent",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "recent",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getRecent",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "record",
         "",
         "entity",
         "remove",
         "id",
         "",
         "clear",
         "save",
         "value",
         "load",
         "KEY",
         "MAX_ENTRIES",
         "",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSharedPages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopSearchHistory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n832#2:380\n862#2,2:381\n832#2:383\n862#2,2:384\n1#3:386\n*S KotlinDebug\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopSearchHistory\n*L\n122#1:380\n122#1:381,2\n125#1:383\n125#1:384,2\n*E\n"
)
public final class DesktopSearchHistory {
   @NotNull
   public static final DesktopSearchHistory INSTANCE = new DesktopSearchHistory();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopSearchHistory::json$lambda$0, 1, null);
   @NotNull
   private static final KSerializer<List<SearchHistoryEntity>> serializer = BuiltinSerializersKt.ListSerializer(SearchHistoryEntity.Companion.serializer());
   @NotNull
   private static final MutableStateFlow<List<SearchHistoryEntity>> _recent = StateFlowKt.MutableStateFlow(INSTANCE.load());
   @NotNull
   private static final StateFlow<List<SearchHistoryEntity>> recent = _recent;
   @NotNull
   private static final String KEY = "search_entities";
   private static final int MAX_ENTRIES = 20;
   public static final int $stable = 8;

   private DesktopSearchHistory() {
   }

   @NotNull
   public final StateFlow<List<SearchHistoryEntity>> getRecent() {
      return recent;
   }

   public final void record(@NotNull SearchHistoryEntity entity) {
      Intrinsics.checkNotNullParameter(entity, "entity");
      if (!StringsKt.isBlank(entity.getId())) {
         Collection var10001 = CollectionsKt.listOf(entity);
         Iterable $this$filterNot$iv = _recent.getValue();
         Collection var12 = var10001;
         DesktopSearchHistory var11 = this;
         int $i$f$filterNot = 0;
         Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterNotTo = 0;

         for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            SearchHistoryEntity it = (SearchHistoryEntity)element$iv$iv;
            int var10/* $VF was: $i$a$-filterNot-DesktopSearchHistory$record$1 */ = 0;
            if (!Intrinsics.areEqual(it.getId(), entity.getId())) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List var13 = (List)destination$iv$iv;
         var11.save(CollectionsKt.take(CollectionsKt.plus(var12, var13), 20));
      }
   }

   public final void remove(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Iterable $this$filterNot$iv = _recent.getValue();
      DesktopSearchHistory var11 = this;
      int $i$f$filterNot = 0;
      Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
         SearchHistoryEntity it = (SearchHistoryEntity)element$iv$iv;
         int var10/* $VF was: $i$a$-filterNot-DesktopSearchHistory$remove$1 */ = 0;
         if (!Intrinsics.areEqual(it.getId(), id)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var11.save((List<SearchHistoryEntity>)destination$iv$iv);
   }

   public final void clear() {
      this.save(CollectionsKt.emptyList());
   }

   private final void save(List<SearchHistoryEntity> value) {
      _recent.setValue(value);
      persistence.saveString("search_entities", json.encodeToString(serializer, value));
   }

   private final List<SearchHistoryEntity> load() {
      DesktopSearchHistory var1 = this;

      DesktopSearchHistory $this$load_u24lambda_u240;
      try {
         $this$load_u24lambda_u240 = var1;
         int var3/* $VF was: $i$a$-runCatching-DesktopSearchHistory$load$1 */ = 0;
         $this$load_u24lambda_u240 = (DesktopSearchHistory)Result.constructor_impl/* $VF was: constructor-impl */(
            json.decodeFromString(serializer, persistence.string("search_entities", "[]"))
         );
      } catch (Throwable var4) {
         $this$load_u24lambda_u240 = (DesktopSearchHistory)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var4));
      }

      Object var5 = $this$load_u24lambda_u240;
      $this$load_u24lambda_u240 = CollectionsKt.emptyList();
      return (List<SearchHistoryEntity>)(Result.isFailure_impl/* $VF was: isFailure-impl */(var5) ? $this$load_u24lambda_u240 : var5);
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }
}
