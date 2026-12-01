package com.music.bitchord.desktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\"\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010#\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006$",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAccentSettings;",
         "",
         "<init>",
         "()V",
         "SONG",
         "",
         "colours",
         "",
         "Lcom/music/bitchord/desktop/DesktopAccentColour;",
         "getColours",
         "()Ljava/util/List;",
         "_choice",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "choice",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getChoice",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "<set-?>",
         "Landroidx/compose/ui/graphics/Color;",
         "current",
         "getCurrent-0d7_KjU",
         "()J",
         "setCurrent-8_81llA",
         "(J)V",
         "current$delegate",
         "Landroidx/compose/runtime/MutableState;",
         "setChoice",
         "",
         "key",
         "colourFor",
         "colourFor-vNxB06k",
         "(Ljava/lang/String;)J",
         "showSongColour",
         "colour",
         "showSongColour-8_81llA$desktopApp",
         "KEY_ACCENT",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopAccent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAccent.kt\ncom/music/bitchord/desktop/DesktopAccentSettings\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n85#2:128\n117#2,2:129\n296#3,2:131\n296#3,2:133\n*S KotlinDebug\n*F\n+ 1 DesktopAccent.kt\ncom/music/bitchord/desktop/DesktopAccentSettings\n*L\n57#1:128\n57#1:129,2\n61#1:131,2\n71#1:133,2\n*E\n"
)
public final class DesktopAccentSettings {
   @NotNull
   public static final DesktopAccentSettings INSTANCE = new DesktopAccentSettings();
   @NotNull
   public static final String SONG = "song";
   @NotNull
   private static final List<DesktopAccentColour> colours;
   @NotNull
   private static final MutableStateFlow<String> _choice;
   @NotNull
   private static final StateFlow<String> choice;
   @NotNull
   private static final MutableState current$delegate;
   @NotNull
   public static final String KEY_ACCENT = "accent_colour";
   public static final int $stable = 8;

   private DesktopAccentSettings() {
   }

   @NotNull
   public final List<DesktopAccentColour> getColours() {
      return colours;
   }

   @NotNull
   public final StateFlow<String> getChoice() {
      return choice;
   }

   public final long getCurrent_0d7_KjU/* $VF was: getCurrent-0d7_KjU */() {
      State $this$getValue$iv = current$delegate;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private final void setCurrent_8_81llA/* $VF was: setCurrent-8_81llA */(long var1) {
      MutableState $this$setValue$iv = current$delegate;
      Object property$iv = null;
      Object value$iv = Color.box_impl/* $VF was: box-impl */(var1/* $VF was: <set-?> */);
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   public final void setChoice(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      String var10000;
      if (Intrinsics.areEqual(key, "song")) {
         var10000 = "song";
      } else {
         label33: {
            Iterable $this$firstOrNull$iv = colours;
            int $i$f$firstOrNull = 0;
            Iterator var5 = $this$firstOrNull$iv.iterator();

            while (true) {
               if (!var5.hasNext()) {
                  var9 = null;
                  break;
               }

               Object element$iv = var5.next();
               DesktopAccentColour it = (DesktopAccentColour)element$iv;
               int var8/* $VF was: $i$a$-firstOrNull-DesktopAccentSettings$setChoice$choice$1 */ = 0;
               if (Intrinsics.areEqual(it.getKey(), key)) {
                  var9 = element$iv;
                  break;
               }
            }

            DesktopAccentColour var10 = (DesktopAccentColour)var9;
            if ((DesktopAccentColour)var9 != null) {
               var10000 = var10.getKey();
               if (var10000 != null) {
                  break label33;
               }
            }

            var10000 = CollectionsKt.first(colours).getKey();
         }
      }

      String choice = var10000;
      new DesktopPersistence().saveString("accent_colour", choice);
      _choice.setValue(choice);
      if (!Intrinsics.areEqual(choice, "song")) {
         this.setCurrent_8_81llA/* $VF was: setCurrent-8_81llA */(this.colourFor_vNxB06k/* $VF was: colourFor-vNxB06k */(choice));
      }
   }

   public final long colourFor_vNxB06k/* $VF was: colourFor-vNxB06k */(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      Iterable $this$firstOrNull$iv = colours;
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            DesktopAccentColour it = (DesktopAccentColour)element$iv;
            int var7/* $VF was: $i$a$-firstOrNull-DesktopAccentSettings$colourFor$1 */ = 0;
            if (!Intrinsics.areEqual(it.getKey(), key)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (DesktopAccentColour)var10000 != null
         ? ((DesktopAccentColour)var10000).getColour_0d7_KjU/* $VF was: getColour-0d7_KjU */()
         : CollectionsKt.first(colours).getColour_0d7_KjU/* $VF was: getColour-0d7_KjU */();
   }

   public final void showSongColour_8_81llA$desktopApp/* $VF was: showSongColour-8_81llA$desktopApp */(long colour) {
      if (Intrinsics.areEqual(_choice.getValue(), "song")) {
         this.setCurrent_8_81llA/* $VF was: setCurrent-8_81llA */(colour);
      }
   }

   static {
      DesktopAccentColour[] var0 = new DesktopAccentColour[]{
         new DesktopAccentColour("pink", "Pink", DesktopAccentKt.getDesktopAccentDefault(), null),
         new DesktopAccentColour("orange", "Orange", ColorKt.Color(4294942474L), null),
         new DesktopAccentColour("yellow", "Yellow", ColorKt.Color(4294956554L), null),
         new DesktopAccentColour("green", "Green", ColorKt.Color(4281389400L), null),
         new DesktopAccentColour("teal", "Teal", ColorKt.Color(4284797695L), null),
         new DesktopAccentColour("blue", "Blue", ColorKt.Color(4278879487L), null),
         new DesktopAccentColour("purple", "Purple", ColorKt.Color(4290730738L), null)
      };
      colours = CollectionsKt.listOf(var0);
      _choice = StateFlowKt.MutableStateFlow(new DesktopPersistence().string("accent_colour", CollectionsKt.first(colours).getKey()));
      choice = _choice;
      current$delegate = SnapshotStateKt.mutableStateOf$default(
         Color.box_impl/* $VF was: box-impl */(INSTANCE.colourFor_vNxB06k/* $VF was: colourFor-vNxB06k */(_choice.getValue())), null, 2, null
      );
   }
}
