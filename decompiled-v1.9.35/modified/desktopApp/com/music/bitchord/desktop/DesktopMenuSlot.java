package com.music.bitchord.desktop;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010&\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u0015¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020\u000eR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013RE\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u00152\u0013\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b#\u0010%¨\u0006)",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopMenuSlot;",
         "",
         "<init>",
         "()V",
         "<set-?>",
         "Landroidx/compose/ui/unit/IntRect;",
         "anchor",
         "getAnchor",
         "()Landroidx/compose/ui/unit/IntRect;",
         "setAnchor",
         "(Landroidx/compose/ui/unit/IntRect;)V",
         "anchor$delegate",
         "Landroidx/compose/runtime/MutableState;",
         "Lkotlin/Function0;",
         "",
         "onDismiss",
         "getOnDismiss",
         "()Lkotlin/jvm/functions/Function0;",
         "setOnDismiss",
         "(Lkotlin/jvm/functions/Function0;)V",
         "onDismiss$delegate",
         "Landroidx/compose/runtime/Composable;",
         "draw",
         "getDraw",
         "()Lkotlin/jvm/functions/Function2;",
         "setDraw",
         "(Lkotlin/jvm/functions/Function2;)V",
         "draw$delegate",
         "",
         "opening",
         "getOpening",
         "()I",
         "setOpening",
         "(I)V",
         "opening$delegate",
         "isOpen",
         "",
         "()Z",
         "open",
         "(Landroidx/compose/ui/unit/IntRect;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V",
         "close",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
@SourceDebugExtension(
   "SMAP\nDesktopSongMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSongMenuUi.kt\ncom/music/bitchord/desktop/DesktopMenuSlot\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,957:1\n85#2:958\n117#2,2:959\n85#2:961\n117#2,2:962\n85#2:964\n117#2,2:965\n85#2:967\n117#2,2:968\n*S KotlinDebug\n*F\n+ 1 DesktopSongMenuUi.kt\ncom/music/bitchord/desktop/DesktopMenuSlot\n*L\n701#1:958\n701#1:959,2\n703#1:961\n703#1:962,2\n705#1:964\n705#1:965,2\n709#1:967\n709#1:968,2\n*E\n"
)
public final class DesktopMenuSlot {
   @NotNull
   private final MutableState anchor$delegate = SnapshotStateKt.mutableStateOf$default(IntRect.Companion.getZero(), null, 2, null);
   @NotNull
   private final MutableState onDismiss$delegate = SnapshotStateKt.mutableStateOf$default(DesktopMenuSlot::onDismiss_delegate$lambda$0, null, 2, null);
   @NotNull
   private final MutableState draw$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
   @NotNull
   private final MutableState opening$delegate = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
   public static final int $stable;

   @NotNull
   public final IntRect getAnchor() {
      State $this$getValue$iv = this.anchor$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (IntRect)$this$getValue$iv.getValue();
   }

   private final void setAnchor(IntRect var1) {
      MutableState $this$setValue$iv = this.anchor$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @NotNull
   public final Function0<Unit> getOnDismiss() {
      State $this$getValue$iv = this.onDismiss$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private final void setOnDismiss(Function0<Unit> var1) {
      MutableState $this$setValue$iv = this.onDismiss$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @Nullable
   public final Function2<Composer, Integer, Unit> getDraw() {
      State $this$getValue$iv = this.draw$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function2<Composer, Integer, Unit>)$this$getValue$iv.getValue();
   }

   private final void setDraw(Function2<? super Composer, ? super Integer, Unit> var1) {
      MutableState $this$setValue$iv = this.draw$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   public final int getOpening() {
      State $this$getValue$iv = this.opening$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private final void setOpening(int var1) {
      MutableState $this$setValue$iv = this.opening$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   public final boolean isOpen() {
      return this.getDraw() != null;
   }

   public final void open(@NotNull IntRect anchor, @NotNull Function0<Unit> onDismiss, @NotNull Function2<? super Composer, ? super Integer, Unit> draw) {
      Intrinsics.checkNotNullParameter(anchor, "anchor");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      Intrinsics.checkNotNullParameter(draw, "draw");
      if (this.getDraw() == null) {
         int var4 = this.getOpening();
         this.setOpening(var4 + 1);
      }

      this.setAnchor(anchor);
      this.setOnDismiss(onDismiss);
      this.setDraw(draw);
   }

   public final void close() {
      this.setDraw(null);
   }

   private static final Unit onDismiss_delegate$lambda$0() {
      return Unit.INSTANCE;
   }
}
