package com.music.bitchord.ui.player;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020'¢\u0006\u0004\b-\u0010.R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u0010\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0004\n\u0002\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u00102\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR\u001a\u00105\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010>\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=¨\u0006A",
   d2 = {
         "Lcom/music/bitchord/ui/player/DockFrame;",
         "",
         "<init>",
         "()V",
         "<set-?>",
         "Landroidx/compose/ui/geometry/Offset;",
         "anchor",
         "getAnchor-_m7T9-E",
         "()Landroidx/compose/ui/geometry/Offset;",
         "setAnchor-_kEHs6E",
         "(Landroidx/compose/ui/geometry/Offset;)V",
         "anchor$delegate",
         "Landroidx/compose/runtime/MutableState;",
         "anchorFor",
         "Landroidx/compose/ui/unit/IntSize;",
         "getAnchorFor-YbymL2g",
         "()J",
         "setAnchorFor-ozmzZPI",
         "(J)V",
         "J",
         "miniInBox",
         "Landroidx/compose/ui/geometry/Rect;",
         "getMiniInBox",
         "()Landroidx/compose/ui/geometry/Rect;",
         "setMiniInBox",
         "(Landroidx/compose/ui/geometry/Rect;)V",
         "offset",
         "",
         "getOffset",
         "()F",
         "setOffset",
         "(F)V",
         "ride",
         "getRide",
         "setRide",
         "sleeve",
         "getSleeve",
         "setSleeve",
         "cornerRadius",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "corner",
         "Landroidx/compose/ui/graphics/Shape;",
         "cornerShape",
         "radius",
         "cornerShape-0680j_4",
         "(F)Landroidx/compose/ui/graphics/Shape;",
         "portalLeft",
         "getPortalLeft",
         "setPortalLeft",
         "portalTop",
         "getPortalTop",
         "setPortalTop",
         "portalScale",
         "getPortalScale",
         "setPortalScale",
         "host",
         "Landroidx/compose/ui/layout/LayoutCoordinates;",
         "getHost",
         "()Landroidx/compose/ui/layout/LayoutCoordinates;",
         "setHost",
         "(Landroidx/compose/ui/layout/LayoutCoordinates;)V",
         "landscapeArt",
         "getLandscapeArt",
         "setLandscapeArt",
         "sharedUi"
   }
)
@SourceDebugExtension(
   "SMAP\nNowPlayingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NowPlayingScreen.kt\ncom/music/bitchord/ui/player/DockFrame\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3875:1\n85#2:3876\n117#2,2:3877\n*S KotlinDebug\n*F\n+ 1 NowPlayingScreen.kt\ncom/music/bitchord/ui/player/DockFrame\n*L\n409#1:3876\n409#1:3877,2\n*E\n"
)
final class DockFrame {
   @NotNull
   private final MutableState anchor$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
   private long anchorFor = IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */();
   @Nullable
   private Rect miniInBox;
   private float offset;
   private float ride;
   @NotNull
   private Rect sleeve = Rect.Companion.getZero();
   private float cornerRadius = Dp.Companion.getUnspecified_D9Ej5fM/* $VF was: getUnspecified-D9Ej5fM */();
   @NotNull
   private Shape corner = RectangleShapeKt.getRectangleShape();
   private float portalLeft;
   private float portalTop;
   private float portalScale = 1.0F;
   @Nullable
   private LayoutCoordinates host;
   @Nullable
   private LayoutCoordinates landscapeArt;

   public DockFrame() {
   }

   @Nullable
   public final Offset getAnchor__m7T9_E/* $VF was: getAnchor-_m7T9-E */() {
      State $this$getValue$iv = this.anchor$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Offset)$this$getValue$iv.getValue();
   }

   public final void setAnchor__kEHs6E/* $VF was: setAnchor-_kEHs6E */(@Nullable Offset var1) {
      MutableState $this$setValue$iv = this.anchor$delegate;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   public final long getAnchorFor_YbymL2g/* $VF was: getAnchorFor-YbymL2g */() {
      return this.anchorFor;
   }

   public final void setAnchorFor_ozmzZPI/* $VF was: setAnchorFor-ozmzZPI */(long var1) {
      this.anchorFor = var1/* $VF was: <set-?> */;
   }

   @Nullable
   public final Rect getMiniInBox() {
      return this.miniInBox;
   }

   public final void setMiniInBox(@Nullable Rect var1) {
      this.miniInBox = var1/* $VF was: <set-?> */;
   }

   public final float getOffset() {
      return this.offset;
   }

   public final void setOffset(float var1) {
      this.offset = var1/* $VF was: <set-?> */;
   }

   public final float getRide() {
      return this.ride;
   }

   public final void setRide(float var1) {
      this.ride = var1/* $VF was: <set-?> */;
   }

   @NotNull
   public final Rect getSleeve() {
      return this.sleeve;
   }

   public final void setSleeve(@NotNull Rect var1) {
      Intrinsics.checkNotNullParameter(var1/* $VF was: <set-?> */, "<set-?>");
      this.sleeve = var1/* $VF was: <set-?> */;
   }

   @NotNull
   public final Shape cornerShape_0680j_4/* $VF was: cornerShape-0680j_4 */(float radius) {
      if (!Dp.equals_impl0/* $VF was: equals-impl0 */(radius, this.cornerRadius)) {
         this.cornerRadius = radius;
         this.corner = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(radius);
      }

      return this.corner;
   }

   public final float getPortalLeft() {
      return this.portalLeft;
   }

   public final void setPortalLeft(float var1) {
      this.portalLeft = var1/* $VF was: <set-?> */;
   }

   public final float getPortalTop() {
      return this.portalTop;
   }

   public final void setPortalTop(float var1) {
      this.portalTop = var1/* $VF was: <set-?> */;
   }

   public final float getPortalScale() {
      return this.portalScale;
   }

   public final void setPortalScale(float var1) {
      this.portalScale = var1/* $VF was: <set-?> */;
   }

   @Nullable
   public final LayoutCoordinates getHost() {
      return this.host;
   }

   public final void setHost(@Nullable LayoutCoordinates var1) {
      this.host = var1/* $VF was: <set-?> */;
   }

   @Nullable
   public final LayoutCoordinates getLandscapeArt() {
      return this.landscapeArt;
   }

   public final void setLandscapeArt(@Nullable LayoutCoordinates var1) {
      this.landscapeArt = var1/* $VF was: <set-?> */;
   }
}
