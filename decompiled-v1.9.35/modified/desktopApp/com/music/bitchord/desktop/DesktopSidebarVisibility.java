package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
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
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000bJ\u0016\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000bJ\u0006\u0010\u001e\u001a\u00020\u0017J\u001c\u0010\u001f\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010!\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006#",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSidebarVisibility;",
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
         "",
         "_hidden",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "hidden",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getHidden",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "_collapsed",
         "",
         "collapsed",
         "getCollapsed",
         "setCollapsed",
         "",
         "value",
         "isHidden",
         "key",
         "hide",
         "label",
         "show",
         "showAll",
         "save",
         "load",
         "KEY",
         "KEY_COLLAPSED",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSharedPages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopSidebarVisibility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n1#2:380\n*E\n"
)
public final class DesktopSidebarVisibility {
   @NotNull
   public static final DesktopSidebarVisibility INSTANCE = new DesktopSidebarVisibility();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopSidebarVisibility::json$lambda$0, 1, null);
   @NotNull
   private static final KSerializer<Map<String, String>> serializer = BuiltinSerializersKt.MapSerializer(
      BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE)
   );
   @NotNull
   private static final MutableStateFlow<Map<String, String>> _hidden = StateFlowKt.MutableStateFlow(INSTANCE.load());
   @NotNull
   private static final StateFlow<Map<String, String>> hidden = _hidden;
   @NotNull
   private static final MutableStateFlow<Boolean> _collapsed = StateFlowKt.MutableStateFlow(persistence.boolean("sidebar_collapsed", false));
   @NotNull
   private static final StateFlow<Boolean> collapsed = _collapsed;
   @NotNull
   private static final String KEY = "sidebar_hidden";
   @NotNull
   private static final String KEY_COLLAPSED = "sidebar_collapsed";
   public static final int $stable = 8;

   private DesktopSidebarVisibility() {
   }

   @NotNull
   public final StateFlow<Map<String, String>> getHidden() {
      return hidden;
   }

   @NotNull
   public final StateFlow<Boolean> getCollapsed() {
      return collapsed;
   }

   public final void setCollapsed(boolean value) {
      if (_collapsed.getValue() != value) {
         _collapsed.setValue(value);
         persistence.saveBoolean("sidebar_collapsed", value);
      }
   }

   public final boolean isHidden(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      return _hidden.getValue().containsKey(key);
   }

   public final void hide(@NotNull String key, @NotNull String label) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(label, "label");
      if (!StringsKt.isBlank(key)) {
         this.save(MapsKt.plus(_hidden.getValue(), TuplesKt.to(key, label)));
      }
   }

   public final void show(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      this.save(MapsKt.minus(_hidden.getValue(), key));
   }

   public final void showAll() {
      this.save(MapsKt.emptyMap());
   }

   private final void save(Map<String, String> value) {
      _hidden.setValue(value);
      persistence.saveString("sidebar_hidden", json.encodeToString(serializer, value));
   }

   private final Map<String, String> load() {
      DesktopSidebarVisibility var1 = this;

      DesktopSidebarVisibility $this$load_u24lambda_u240;
      try {
         $this$load_u24lambda_u240 = var1;
         int var3/* $VF was: $i$a$-runCatching-DesktopSidebarVisibility$load$1 */ = 0;
         $this$load_u24lambda_u240 = (DesktopSidebarVisibility)Result.constructor_impl/* $VF was: constructor-impl */(
            json.decodeFromString(serializer, persistence.string("sidebar_hidden", "{}"))
         );
      } catch (Throwable var4) {
         $this$load_u24lambda_u240 = (DesktopSidebarVisibility)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var4));
      }

      Object var5 = $this$load_u24lambda_u240;
      $this$load_u24lambda_u240 = MapsKt.emptyMap();
      return (Map<String, String>)(Result.isFailure_impl/* $VF was: isFailure-impl */(var5) ? $this$load_u24lambda_u240 : var5);
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }
}
