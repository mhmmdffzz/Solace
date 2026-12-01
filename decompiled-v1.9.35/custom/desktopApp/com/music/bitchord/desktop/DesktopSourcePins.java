package com.music.bitchord.desktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000fJ\b\u0010\u0016\u001a\u00020\u0013H\u0002R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSourcePins;",
         "",
         "<init>",
         "()V",
         "<set-?>",
         "",
         "revision",
         "getRevision",
         "()I",
         "setRevision",
         "(I)V",
         "revision$delegate",
         "Landroidx/compose/runtime/MutableState;",
         "pins",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "",
         "of",
         "videoId",
         "pin",
         "",
         "sourceId",
         "clear",
         "persist",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSourcePins.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSourcePins.kt\ncom/music/bitchord/desktop/DesktopSourcePins\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,51:1\n85#2:52\n117#2,2:53\n*S KotlinDebug\n*F\n+ 1 DesktopSourcePins.kt\ncom/music/bitchord/desktop/DesktopSourcePins\n*L\n23#1:52\n23#1:53,2\n*E\n"
)
public final class DesktopSourcePins {
   @NotNull
   public static final DesktopSourcePins INSTANCE = new DesktopSourcePins();
   @NotNull
   private static final MutableState revision$delegate = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
   @NotNull
   private static final ConcurrentHashMap<String, String> pins;
   public static final int $stable = 8;

   private DesktopSourcePins() {
   }

   private final int getRevision() {
      State $this$getValue$iv = revision$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private final void setRevision(int var1) {
      MutableState $this$setValue$iv = revision$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @Nullable
   public final String of(@NotNull String videoId) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      this.getRevision();
      return StringsKt.isBlank(videoId) ? null : pins.get(videoId);
   }

   public final void pin(@NotNull String videoId, @NotNull String sourceId) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      Intrinsics.checkNotNullParameter(sourceId, "sourceId");
      if (!StringsKt.isBlank(videoId) && !Intrinsics.areEqual(pins.put(videoId, sourceId), sourceId)) {
         int var3 = this.getRevision();
         this.setRevision(var3 + 1);
         this.persist();
      }
   }

   public final void clear(@NotNull String videoId) {
      Intrinsics.checkNotNullParameter(videoId, "videoId");
      if (pins.remove(videoId) != null) {
         int var2 = this.getRevision();
         this.setRevision(var2 + 1);
         this.persist();
      }
   }

   private final void persist() {
      new DesktopPersistence().saveSourcePins$desktopApp(MapsKt.toMap(pins));
   }

   static {
      ConcurrentHashMap var0 = new ConcurrentHashMap();
      ConcurrentHashMap $this$pins_u24lambda_u240 = var0;
      int var2/* $VF was: $i$a$-apply-DesktopSourcePins$pins$1 */ = 0;
      $this$pins_u24lambda_u240.putAll(new DesktopPersistence().sourcePins$desktopApp());
      pins = var0;
   }
}
