package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0016\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSearchTermHistory;",
         "",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "_recent",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "",
         "recent",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getRecent",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "record",
         "",
         "term",
         "remove",
         "clear",
         "save",
         "value",
         "load",
         "KEY",
         "MAX",
         "",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopAppleSearchUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleSearchUi.kt\ncom/music/bitchord/desktop/DesktopSearchTermHistory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,450:1\n832#2:451\n862#2,2:452\n832#2:454\n862#2,2:455\n*S KotlinDebug\n*F\n+ 1 DesktopAppleSearchUi.kt\ncom/music/bitchord/desktop/DesktopSearchTermHistory\n*L\n96#1:451\n96#1:452,2\n99#1:454\n99#1:455,2\n*E\n"
)
public final class DesktopSearchTermHistory {
   @NotNull
   public static final DesktopSearchTermHistory INSTANCE = new DesktopSearchTermHistory();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final MutableStateFlow<List<String>> _recent = StateFlowKt.MutableStateFlow(INSTANCE.load());
   @NotNull
   private static final StateFlow<List<String>> recent = _recent;
   @NotNull
   private static final String KEY = "search_terms";
   private static final int MAX = 12;
   public static final int $stable = 8;

   private DesktopSearchTermHistory() {
   }

   @NotNull
   public final StateFlow<List<String>> getRecent() {
      return recent;
   }

   public final void record(@NotNull String term) {
      Intrinsics.checkNotNullParameter(term, "term");
      String clean = StringsKt.trim(term).toString();
      if (clean.length() != 0) {
         Collection var10001 = CollectionsKt.listOf(clean);
         Iterable $this$filterNot$iv = _recent.getValue();
         Collection var13 = var10001;
         DesktopSearchTermHistory var12 = this;
         int $i$f$filterNot = 0;
         Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterNotTo = 0;

         for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            String it = (String)element$iv$iv;
            int var11/* $VF was: $i$a$-filterNot-DesktopSearchTermHistory$record$1 */ = 0;
            if (!StringsKt.equals(it, clean, true)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List var14 = (List)destination$iv$iv;
         var12.save(CollectionsKt.take(CollectionsKt.plus(var13, var14), 12));
      }
   }

   public final void remove(@NotNull String term) {
      Intrinsics.checkNotNullParameter(term, "term");
      Iterable $this$filterNot$iv = _recent.getValue();
      DesktopSearchTermHistory var11 = this;
      int $i$f$filterNot = 0;
      Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
         String it = (String)element$iv$iv;
         int var10/* $VF was: $i$a$-filterNot-DesktopSearchTermHistory$remove$1 */ = 0;
         if (!Intrinsics.areEqual(it, term)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var11.save((List<String>)destination$iv$iv);
   }

   public final void clear() {
      this.save(CollectionsKt.emptyList());
   }

   private final void save(List<String> value) {
      _recent.setValue(value);
      persistence.saveString("search_terms", CollectionsKt.joinToString$default(value, "\n", null, null, 0, null, null, 62, null));
   }

   private final List<String> load() {
      return SequencesKt.toList(
         SequencesKt.take(
            SequencesKt.filter(
               SequencesKt.map(StringsKt.lineSequence(persistence.string("search_terms", "")), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE
            ),
            12
         )
      );
   }
}
