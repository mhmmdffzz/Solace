package com.music.bitchord.desktop;

import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.ui.player.AudioOutputKind;
import com.music.bitchord.ui.player.OutputFormatUi;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\t",
   d2 = {
         "kindOf",
         "Lcom/music/bitchord/ui/player/AudioOutputKind;",
         "name",
         "",
         "toOutputFormat",
         "Lcom/music/bitchord/ui/player/OutputFormatUi;",
         "Lcom/music/bitchord/desktop/DesktopAudioPipeline;",
         "lyricsSourceNamed",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "desktopApp"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopPlayerHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerHost.kt\ncom/music/bitchord/desktop/DesktopPlayerHostKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n1#2:278\n296#3,2:279\n296#3,2:281\n*S KotlinDebug\n*F\n+ 1 DesktopPlayerHost.kt\ncom/music/bitchord/desktop/DesktopPlayerHostKt\n*L\n275#1:279,2\n276#1:281,2\n*E\n"
)
public final class DesktopPlayerHostKt {
   private static final AudioOutputKind kindOf(String name) {
      String var2 = name;
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var3 = var2.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
      String n = var3;
      return StringsKt.contains$default(n, "bluetooth", false, 2, null)
            || StringsKt.contains$default(n, "airpods", false, 2, null)
            || StringsKt.contains$default(n, "buds", false, 2, null)
         ? AudioOutputKind.BLUETOOTH
         : (
            StringsKt.contains$default(n, "usb", false, 2, null) || StringsKt.contains$default(n, "dac", false, 2, null)
               ? AudioOutputKind.USB
               : (
                  !StringsKt.contains$default(n, "hdmi", false, 2, null)
                        && !StringsKt.contains$default(n, "display", false, 2, null)
                        && !StringsKt.contains$default(n, "nvidia", false, 2, null)
                     ? (
                        !StringsKt.contains$default(n, "headphone", false, 2, null) && !StringsKt.contains$default(n, "headset", false, 2, null)
                           ? AudioOutputKind.OTHER
                           : AudioOutputKind.WIRED
                     )
                     : AudioOutputKind.HDMI
               )
         );
   }

   private static final OutputFormatUi toOutputFormat(DesktopAudioPipeline $this$toOutputFormat) {
      String depth;
      String var10000;
      label50: {
         depth = Intrinsics.areEqual($this$toOutputFormat.getOutputIsFloat(), true)
            ? "32-bit float"
            : ($this$toOutputFormat.getOutputBytesPerSample() != null ? $this$toOutputFormat.getOutputBytesPerSample() * 8 + "-bit PCM" : null);
         Integer var3 = $this$toOutputFormat.getOutputSampleRateHz();
         if (var3 != null) {
            Integer var5 = var3;
            int it = var5.intValue();
            int var7/* $VF was: $i$a$-takeIf-DesktopPlayerHostKt$toOutputFormat$rate$1 */ = 0;
            Integer var4 = it > 0 ? var5 : null;
            if (var4 != null) {
               it = var4.intValue();
               var7/* $VF was: $i$a$-takeIf-DesktopPlayerHostKt$toOutputFormat$rate$1 */ = 0;
               String var8 = "%.1f";
               Locale var9 = Locale.ROOT;
               Object[] var10 = new Object[]{it / 1000.0F};
               var10 = var10;
               var10000 = String.format(var9, var8, Arrays.copyOf(var10, var10.length));
               Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
               var10000 = StringsKt.removeSuffix(var10000, ".0") + " kHz";
               break label50;
            }
         }

         var10000 = null;
      }

      boolean var18;
      String var10002;
      label44: {
         String rate = var10000;
         var16 = new OutputFormatUi;
         String[] var11 = new String[]{depth, rate};
         var10002 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var11), " · ", null, null, 0, null, null, 62, null);
         if (!Intrinsics.areEqual($this$toOutputFormat.getOutputIsFloat(), true)) {
            Integer var10003 = $this$toOutputFormat.getOutputBytesPerSample();
            if ((var10003 != null ? var10003 : 2) <= 2) {
               Integer var17 = $this$toOutputFormat.getOutputSampleRateHz();
               if ((var17 != null ? var17 : 0) <= 48000) {
                  var18 = false;
                  break label44;
               }
            }
         }

         var18 = true;
      }

      var16./* $VF: Unable to resugar constructor */<init>(var10002, var18);
      return var16;
   }

   @Nullable
   public static final LyricsSource lyricsSourceNamed(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      Iterable $this$firstOrNull$iv = LyricsSource.getEntries();
      int $i$f$firstOrNull = 0;
      Iterator var3 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var3.hasNext()) {
            Object element$iv = var3.next();
            LyricsSource it = (LyricsSource)element$iv;
            int var6/* $VF was: $i$a$-firstOrNull-DesktopPlayerHostKt$lyricsSourceNamed$1 */ = 0;
            if (!StringsKt.equals(it.getLabel(), name, true)) {
               continue;
            }

            var10000 = (LyricsSource)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 == null) {
         $this$firstOrNull$iv = LyricsSource.getEntries();
         $i$f$firstOrNull = 0;
         var3 = $this$firstOrNull$iv.iterator();

         while (true) {
            if (!var3.hasNext()) {
               var10000 = null;
               break;
            }

            Object element$iv = var3.next();
            LyricsSource it = (LyricsSource)element$iv;
            int var12/* $VF was: $i$a$-firstOrNull-DesktopPlayerHostKt$lyricsSourceNamed$2 */ = 0;
            if (StringsKt.equals(it.name(), StringsKt.replace$default(name, ' ', '_', false, 4, null), true)) {
               var10000 = (LyricsSource)element$iv;
               break;
            }
         }

         var10000 = var10000;
      }

      return var10000;
   }
}
